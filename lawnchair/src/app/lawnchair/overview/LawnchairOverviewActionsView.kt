package app.lawnchair.overview

import android.content.Context
import android.content.res.ColorStateList
import android.graphics.Color
import android.graphics.drawable.Drawable
import android.graphics.drawable.GradientDrawable
import android.util.AttributeSet
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Space
import androidx.core.view.ViewCompat
import androidx.core.view.isVisible
import app.lawnchair.preferences.PreferenceManager
import app.lawnchair.preferences2.PreferenceManager2
import app.lawnchair.theme.color.ColorOption
import app.lawnchair.util.isOnePlusStock
import com.android.launcher3.R
import com.android.launcher3.icons.ThemedIconDrawable
import com.android.quickstep.views.OverviewActionsView
import com.patrykmichalik.opto.core.firstBlocking

class LawnchairOverviewActionsView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null,
    defStyleAttr: Int = 0,
) : OverviewActionsView<TaskOverlayFactoryImpl.OverlayUICallbacks>(context, attrs, defStyleAttr) {

    private val prefs = PreferenceManager.getInstance(context)
    private lateinit var container: LinearLayout
    private lateinit var screenshotAction: Button
    private lateinit var shareAction: Button
    private lateinit var lensAction: Button
    private lateinit var clearAllAction: Button
    private lateinit var lockedAction: Button
    private val defaultBackgrounds = mutableMapOf<Button, Drawable?>()
    private val defaultTextColors = mutableMapOf<Button, ColorStateList?>()
    private val defaultStartDrawables = mutableMapOf<Button, Drawable?>()

    override fun onFinishInflate() {
        super.onFinishInflate()

        container = ViewCompat.requireViewById(this, R.id.action_buttons)
        clearAllAction = ViewCompat.requireViewById(this, R.id.action_clear_all)
        shareAction = ViewCompat.requireViewById(this, R.id.action_share)
        lensAction = ViewCompat.requireViewById(this, R.id.action_lens)
        screenshotAction = ViewCompat.requireViewById(this, R.id.action_screenshot)
        lockedAction = ViewCompat.requireViewById(this, R.id.action_locked)
        listOf(screenshotAction, shareAction, lensAction, clearAllAction, lockedAction).forEach {
            defaultBackgrounds[it] = it.background
            defaultTextColors[it] = it.textColors
            defaultStartDrawables[it] = it.compoundDrawablesRelative.firstOrNull()
        }

        shareAction.setOnClickListener { mCallbacks?.onShare() }
        lensAction.setOnClickListener { mCallbacks?.onLens() }

        prefs.recentsActionClearAll.subscribeChanges(this, ::updateVisibilities)
        prefs.recentsActionLens.subscribeChanges(this, ::updateVisibilities)
        prefs.recentsActionScreenshot.subscribeChanges(this, ::updateVisibilities)
        prefs.recentsActionShare.subscribeChanges(this, ::updateVisibilities)
        prefs.recentsActionLocked.subscribeChanges(this, ::updateVisibilities)
        prefs.recentActionOrder.subscribeChanges(this, ::updateVisibilities)
        prefs.recentsClearAllMaterialYou.subscribeChanges(this) { updateActionsStyle() }
        prefs.recentsClearAllPillRadius.subscribeChanges(this) { updateActionsStyle() }
        prefs.recentsClearAllShowIcon.subscribeChanges(this) { updateActionsStyle() }
        prefs.recentsClearAllIconBackground.subscribeChanges(this) { updateActionsStyle() }

        updateVisibilities()
    }

    private fun updateVisibilities() {
        val order = prefs.recentActionOrder.get().split(",").map { it.toInt() }

        val buttonMap = mutableMapOf<Int, View>()
        if (prefs.recentsActionScreenshot.get() && !isOnePlusStock) {
            buttonMap[0] = screenshotAction
        }
        if (prefs.recentsActionShare.get()) {
            buttonMap[1] = shareAction
        }
        if (prefs.recentsActionLens.get() && isLensAvailable()) {
            buttonMap[2] = lensAction
        }
        if (prefs.recentsActionLocked.get()) {
            buttonMap[3] = lockedAction
        }
        if (prefs.recentsActionClearAll.get()) {
            buttonMap[4] = clearAllAction
        }

        val buttonsInOrder = order.mapNotNull { buttonMap[it] }

        container.removeAllViews()
        container.addView(createSpace())
        buttonsInOrder.forEach { view ->
            view.isVisible = true
            container.addView(view)
            container.addView(createSpace())
        }
        updateActionsStyle()
    }

    private fun updateActionsStyle() {
        val materialYou = prefs.recentsClearAllMaterialYou.get()
        val radiusPx = prefs.dpToPx(prefs.recentsClearAllPillRadius.get()).toFloat()
        val buttons = listOf(screenshotAction, shareAction, lensAction, clearAllAction, lockedAction)

        if (prefs.recentsClearAllShowIcon.get()) {
            buttons.forEach { button ->
                button.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    defaultStartDrawables[button],
                    null,
                    null,
                    null,
                )
            }
        } else {
            buttons.forEach { button ->
                button.setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, null, null)
            }
        }

        if (!materialYou) {
            buttons.forEach { button ->
                button.background = defaultBackgrounds[button]
                button.setTextColor(defaultTextColors[button])
                button.compoundDrawableTintList = defaultTextColors[button]
            }
            return
        }

        val accentOption = PreferenceManager2.getInstance(context).accentColor.firstBlocking()
        val themedColors = ThemedIconDrawable.getColors(context)
        val pillColor = when {
            accentOption !is ColorOption.SystemAccent -> accentOption.colorPreferenceEntry.lightColor(context)
            prefs.recentsClearAllIconBackground.get() -> themedColors[0]
            else -> themedColors[1]
        }
        val red = Color.red(pillColor)
        val green = Color.green(pillColor)
        val blue = Color.blue(pillColor)
        val luminance = (red * 0.299 + green * 0.587 + blue * 0.114).toInt()
        val textColor = if (luminance < 128) Color.WHITE else Color.BLACK
        buttons.forEach { button ->
            button.background = GradientDrawable().apply {
                shape = GradientDrawable.RECTANGLE
                cornerRadius = radiusPx
                setColor(pillColor)
            }
            button.setTextColor(textColor)
            button.compoundDrawableTintList = ColorStateList.valueOf(textColor)
        }
    }

    private fun isLensAvailable(): Boolean {
        val lensIntent = context.packageManager.getLaunchIntentForPackage("com.google.ar.lens")
        return lensIntent != null
    }

    private fun createSpace(): View {
        return Space(context).apply {
            layoutParams = LinearLayout.LayoutParams(0, 1).apply { weight = 1f }
        }
    }

    override fun setClearAllClickListener(clearAllClickListener: OnClickListener?) {
        clearAllAction.setOnClickListener(clearAllClickListener)
    }
}

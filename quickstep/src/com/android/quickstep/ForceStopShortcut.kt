package com.android.quickstep

import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Toast
import com.android.launcher3.R
import com.android.launcher3.model.data.ItemInfo
import com.android.systemui.shared.recents.model.Task
import com.android.launcher3.popup.SystemShortcut
import com.android.quickstep.views.RecentsViewContainer
import com.android.quickstep.views.TaskView
import java.io.DataOutputStream

class ForceStopShortcut(
    container: RecentsViewContainer,
    itemInfo: ItemInfo,
    originalView: View,
    private val task: Task,
) : SystemShortcut<RecentsViewContainer>(
    R.drawable.ic_force_stop,
    R.string.task_force_stop,
    container,
    itemInfo,
    originalView,
) {

    override fun onClick(view: View) {
        val context = view.context
        dismissTaskMenuView()
        val taskView = mOriginalView as TaskView
        val packageName = task.topComponent.packageName
        Thread {
            val success = runSuForceStop(packageName)
            Handler(Looper.getMainLooper()).post {
                val message = if (success) {
                    context.getString(R.string.force_stop_success)
                } else {
                    context.getString(R.string.force_stop_no_root)
                }
                Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
                if (success) {
                    taskView.recentsView?.dismissTask(taskView, true, false)
                }
            }
        }.start()
    }

    private fun runSuForceStop(packageName: String): Boolean = try {
        val process = Runtime.getRuntime().exec("su")
        val outputStream = DataOutputStream(process.outputStream)
        outputStream.writeBytes("am force-stop $packageName\n")
        outputStream.flush()
        outputStream.close()
        process.waitFor() == 0
    } catch (e: Exception) {
        false
    }
}

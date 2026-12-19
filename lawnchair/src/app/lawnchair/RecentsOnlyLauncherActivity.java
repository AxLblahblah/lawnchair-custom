package app.lawnchair;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.android.launcher3.LauncherState;
import com.android.quickstep.OverviewComponentObserver;
import com.android.quickstep.views.RecentsView;

public final class RecentsOnlyLauncherActivity extends LawnchairLauncher {
    private static final String TAG = "RecentsOnlyLauncher";

    private boolean mHomeStarted;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        showRecentsOnly();
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        showRecentsOnly();
    }

    private void showRecentsOnly() {
        getStateManager().goToState(LauncherState.OVERVIEW, false);
        getWorkspace().setVisibility(View.GONE);
        getHotseat().setVisibility(View.GONE);
    }

    public void startDefaultHome() {
        if (mHomeStarted) {
            return;
        }
        mHomeStarted = true;
        RecentsView recentsView = getOverviewPanel();
        recentsView.finishRecentsAnimation(true, null);
        OverviewComponentObserver.startHomeIntentSafely(this, null, TAG);
        finish();
    }

    @Override
    public void onBackPressed() {
        startDefaultHome();
    }

    @Override
    public void returnToHomescreen() {
        startDefaultHome();
    }

    @Override
    public boolean shouldAnimateStateChange() {
        return false;
    }
}

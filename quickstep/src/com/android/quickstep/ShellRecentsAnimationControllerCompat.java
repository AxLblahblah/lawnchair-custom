/*
 * Copyright (C) 2024 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.quickstep;

import android.os.RemoteException;
import android.util.Log;
import android.view.SurfaceControl;
import android.window.PictureInPictureSurfaceTransaction;
import android.window.TaskSnapshot;

import com.android.internal.os.IResultReceiver;
import com.android.systemui.shared.recents.model.ThumbnailData;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.android.systemui.shared.system.RecentsAnimationControllerCompat;
import com.android.wm.shell.recents.IRecentsAnimationController;

/**
 * RecentsAnimationControllerCompat backed by the Android 15 QPR2 / LineageOS 22.2 shell controller
 * interface (com.android.wm.shell.recents.IRecentsAnimationController), whose method set is
 * smaller than the legacy android.view controller and uses different transaction codes.
 */
public class ShellRecentsAnimationControllerCompat extends RecentsAnimationControllerCompat {

    private static final String TAG = "ShellRecentsCtrlCompat";

    private final IRecentsAnimationController mShellController;

    public ShellRecentsAnimationControllerCompat(IRecentsAnimationController shellController) {
        mShellController = shellController;
    }

    @Override
    public ThumbnailData screenshotTask(int taskId) {
        try {
            final TaskSnapshot snapshot = mShellController.screenshotTask(taskId);
            if (snapshot != null) {
                return ThumbnailData.fromSnapshot(snapshot);
            }
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to screenshot task", e);
        }
        return new ThumbnailData();
    }

    @Override
    public void setInputConsumerEnabled(boolean enabled) {
        try {
            mShellController.setInputConsumerEnabled(enabled);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to set input consumer enabled state", e);
        }
    }

    @Override
    public void setAnimationTargetsBehindSystemBars(boolean behindSystemBars) {
        // No equivalent on the shell controller; targets are always behind the system bars there.
    }

    @Override
    public void setFinishTaskTransaction(int taskId,
            PictureInPictureSurfaceTransaction finishTransaction, SurfaceControl overlay) {
        try {
            mShellController.setFinishTaskTransaction(taskId, finishTransaction, overlay);
        } catch (RemoteException e) {
            Log.d(TAG, "Failed to set finish task transaction", e);
        }
    }

    @Override
    public void finish(boolean toHome, boolean sendUserLeaveHint, IResultReceiver finishCb) {
        try {
            mShellController.finish(toHome, sendUserLeaveHint, finishCb);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to finish recents animation", e);
            try {
                if (finishCb != null) {
                    finishCb.send(0, null);
                }
            } catch (Exception ex) {
                // Local call, can ignore
            }
        }
    }

    @Override
    public void setDeferCancelUntilNextTransition(boolean defer, boolean screenshot) {
        // No equivalent on the shell controller.
    }

    @Override
    public void cleanupScreenshot() {
        // No equivalent on the shell controller.
    }

    @Override
    public void setWillFinishToHome(boolean willFinishToHome) {
        try {
            mShellController.setWillFinishToHome(willFinishToHome);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to set overview reached state", e);
        }
    }

    @Override
    public boolean removeTask(int taskId) {
        try {
            ActivityManagerWrapper.getInstance().removeTask(taskId);
            return true;
        } catch (Throwable t) {
            Log.e(TAG, "Failed to remove remote animation target", t);
            return false;
        }
    }

    @Override
    public void detachNavigationBarFromApp(boolean moveHomeToTop) {
        try {
            mShellController.detachNavigationBarFromApp(moveHomeToTop);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to detach the navigation bar from app", e);
        }
    }

    @Override
    public void animateNavigationBarToApp(long duration) {
        // No equivalent on the shell controller.
    }
}

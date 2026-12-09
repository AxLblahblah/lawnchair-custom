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

import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Log;
import android.view.RemoteAnimationTarget;
import android.window.TaskSnapshot;

import com.android.systemui.shared.recents.model.ThumbnailData;
import com.android.systemui.shared.system.RecentsAnimationListener;
import com.android.wm.shell.recents.IRecentsAnimationController;
import com.android.wm.shell.recents.IRecentsAnimationRunner;

/**
 * Recents animation runner matching the Android 15 QPR2 / LineageOS 22.2 shell interface
 * (com.android.wm.shell.recents.IRecentsAnimationRunner). On these frameworks the shell calls
 * back the launcher through this interface instead of android.view.IRecentsAnimationRunner,
 * so the legacy runner binder would be rejected with an interface descriptor mismatch and the
 * recents animation would never start.
 */
public class ShellRecentsAnimationRunner extends IRecentsAnimationRunner.Stub {

    private static final String TAG = "ShellRecentsRunner";

    private final RecentsAnimationListener mListener;

    public ShellRecentsAnimationRunner(RecentsAnimationListener listener) {
        mListener = listener;
    }

    @Override
    public void onAnimationStart(IRecentsAnimationController controller,
            RemoteAnimationTarget[] apps, RemoteAnimationTarget[] wallpapers,
            Rect homeContentInsets, Rect minimizedHomeBounds, Bundle extras) {
        Log.d(TAG, "onAnimationStart");
        if (extras != null) {
            extras.setClassLoader(getClass().getClassLoader());
        }
        mListener.onAnimationStart(new ShellRecentsAnimationControllerCompat(controller), apps,
                wallpapers, homeContentInsets, minimizedHomeBounds, extras);
    }

    @Override
    public void onAnimationCanceled(int[] taskIds, TaskSnapshot[] taskSnapshots) {
        Log.d(TAG, "onAnimationCanceled");
        mListener.onAnimationCanceled(ThumbnailData.wrap(taskIds, taskSnapshots));
    }

    @Override
    public void onTasksAppeared(RemoteAnimationTarget[] apps) {
        try {
            mListener.onTasksAppeared(apps);
        } catch (RemoteException e) {
            Log.e(TAG, "Failed to handle onTasksAppeared", e);
        }
    }
}

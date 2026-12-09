/*
 * Copyright (C) 2018 The Android Open Source Project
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

package com.android.wm.shell.recents;

import android.graphics.Rect;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.RemoteAnimationTarget;
import android.window.TaskSnapshot;

/**
 * Hand-written Java translation of the Android 15 QPR2 / LineageOS 22.2 AIDL interface
 * com.android.wm.shell.recents.IRecentsAnimationRunner, shaped exactly like aidl-generated
 * code (the AIDL compiler cannot resolve the hidden framework parcelables used here).
 */
public interface IRecentsAnimationRunner extends IInterface {

    void onAnimationCanceled(int[] taskIds, TaskSnapshot[] taskSnapshots)
            throws RemoteException;
    void onAnimationStart(IRecentsAnimationController controller, RemoteAnimationTarget[] apps,
            RemoteAnimationTarget[] wallpapers, Rect homeContentInsets, Rect minimizedHomeBounds,
            Bundle extras) throws RemoteException;
    void onTasksAppeared(RemoteAnimationTarget[] app) throws RemoteException;

    /** Local-side IPC implementation stub class. */
    public static abstract class Stub extends Binder implements IRecentsAnimationRunner {
        private static final String DESCRIPTOR =
                "com.android.wm.shell.recents.IRecentsAnimationRunner";

        // LineageOS 22.2 QPR2 builds an extra leading method into this interface, shifting the
        // AOSP codes 0/1/2 up by one.
        static final int TRANSACTION_onAnimationCanceled = (IBinder.FIRST_CALL_TRANSACTION + 1);
        static final int TRANSACTION_onAnimationStart = (IBinder.FIRST_CALL_TRANSACTION + 2);
        static final int TRANSACTION_onTasksAppeared = (IBinder.FIRST_CALL_TRANSACTION + 3);

        public Stub() {
            this.attachInterface(this, DESCRIPTOR);
        }

        public static IRecentsAnimationRunner asInterface(IBinder obj) {
            if ((obj == null)) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (((iin != null) && (iin instanceof IRecentsAnimationRunner))) {
                return ((IRecentsAnimationRunner) iin);
            }
            return new IRecentsAnimationRunner.Stub.Proxy(obj);
        }

        @Override public IBinder asBinder() {
            return this;
        }

        @Override public boolean onTransact(int code, Parcel data, Parcel reply, int flags)
                throws RemoteException {
            String descriptor = DESCRIPTOR;
            switch (code) {
                case INTERFACE_TRANSACTION: {
                    reply.writeString(descriptor);
                    return true;
                }
                case TRANSACTION_onAnimationCanceled: {
                    data.enforceInterface(descriptor);
                    int[] _arg0;
                    _arg0 = data.createIntArray();
                    TaskSnapshot[] _arg1;
                    _arg1 = data.createTypedArray(TaskSnapshot.CREATOR);
                    this.onAnimationCanceled(_arg0, _arg1);
                    return true;
                }
                case TRANSACTION_onAnimationStart: {
                    data.enforceInterface(descriptor);
                    IRecentsAnimationController _arg0;
                    _arg0 = IRecentsAnimationController.Stub.asInterface(data.readStrongBinder());
                    RemoteAnimationTarget[] _arg1;
                    _arg1 = data.createTypedArray(RemoteAnimationTarget.CREATOR);
                    RemoteAnimationTarget[] _arg2;
                    _arg2 = data.createTypedArray(RemoteAnimationTarget.CREATOR);
                    Rect _arg3;
                    _arg3 = data.readTypedObject(Rect.CREATOR);
                    Rect _arg4;
                    _arg4 = data.readTypedObject(Rect.CREATOR);
                    Bundle _arg5;
                    _arg5 = data.readTypedObject(Bundle.CREATOR);
                    this.onAnimationStart(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5);
                    return true;
                }
                case TRANSACTION_onTasksAppeared: {
                    data.enforceInterface(descriptor);
                    RemoteAnimationTarget[] _arg0;
                    _arg0 = data.createTypedArray(RemoteAnimationTarget.CREATOR);
                    this.onTasksAppeared(_arg0);
                    return true;
                }
                default: {
                    return super.onTransact(code, data, reply, flags);
                }
            }
        }

        private static class Proxy implements IRecentsAnimationRunner {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                mRemote = remote;
            }

            @Override public IBinder asBinder() {
                return mRemote;
            }

            public String getInterfaceDescriptor() {
                return DESCRIPTOR;
            }

            @Override public void onAnimationCanceled(int[] taskIds, TaskSnapshot[] taskSnapshots)
                    throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeIntArray(taskIds);
                    _data.writeTypedArray(taskSnapshots, 0);
                    mRemote.transact(Stub.TRANSACTION_onAnimationCanceled, _data, null,
                            IBinder.FLAG_ONEWAY);
                } finally {
                    _data.recycle();
                }
            }

            @Override public void onAnimationStart(IRecentsAnimationController controller,
                    RemoteAnimationTarget[] apps, RemoteAnimationTarget[] wallpapers,
                    Rect homeContentInsets, Rect minimizedHomeBounds, Bundle extras)
                    throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeStrongInterface(controller);
                    _data.writeTypedArray(apps, 0);
                    _data.writeTypedArray(wallpapers, 0);
                    _data.writeTypedObject(homeContentInsets, 0);
                    _data.writeTypedObject(minimizedHomeBounds, 0);
                    _data.writeBundle(extras);
                    mRemote.transact(Stub.TRANSACTION_onAnimationStart, _data, null,
                            IBinder.FLAG_ONEWAY);
                } finally {
                    _data.recycle();
                }
            }

            @Override public void onTasksAppeared(RemoteAnimationTarget[] app)
                    throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedArray(app, 0);
                    mRemote.transact(Stub.TRANSACTION_onTasksAppeared, _data, null,
                            IBinder.FLAG_ONEWAY);
                } finally {
                    _data.recycle();
                }
            }
        }
    }
}

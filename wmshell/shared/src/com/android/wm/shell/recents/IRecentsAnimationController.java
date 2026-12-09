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

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.view.RemoteAnimationTarget;
import android.view.SurfaceControl;
import android.window.PictureInPictureSurfaceTransaction;
import android.window.TaskSnapshot;
import android.window.WindowAnimationState;

import com.android.internal.os.IResultReceiver;

/**
 * Hand-written Java translation of the Android 15 QPR2 / LineageOS 22.2 AIDL interface
 * com.android.wm.shell.recents.IRecentsAnimationController, shaped exactly like
 * aidl-generated code (the AIDL compiler cannot resolve the hidden framework parcelables
 * used here).
 */
public interface IRecentsAnimationController extends IInterface {

    TaskSnapshot screenshotTask(int taskId) throws RemoteException;
    void setFinishTaskTransaction(int taskId,
            PictureInPictureSurfaceTransaction finishTransaction,
            SurfaceControl overlay) throws RemoteException;
    void finish(boolean moveHomeToTop, boolean sendUserLeaveHint, IResultReceiver finishCb)
            throws RemoteException;
    void setInputConsumerEnabled(boolean enabled) throws RemoteException;
    void setWillFinishToHome(boolean willFinishToHome) throws RemoteException;
    void detachNavigationBarFromApp(boolean moveHomeToTop) throws RemoteException;
    void handOffAnimation(RemoteAnimationTarget[] targets, WindowAnimationState[] states)
            throws RemoteException;

    /** Local-side IPC implementation stub class. */
    public static abstract class Stub extends Binder implements IRecentsAnimationController {
        private static final String DESCRIPTOR =
                "com.android.wm.shell.recents.IRecentsAnimationController";

        static final int TRANSACTION_screenshotTask = (IBinder.FIRST_CALL_TRANSACTION + 0);
        static final int TRANSACTION_setFinishTaskTransaction =
                (IBinder.FIRST_CALL_TRANSACTION + 1);
        static final int TRANSACTION_finish = (IBinder.FIRST_CALL_TRANSACTION + 2);
        static final int TRANSACTION_setInputConsumerEnabled =
                (IBinder.FIRST_CALL_TRANSACTION + 3);
        static final int TRANSACTION_setWillFinishToHome = (IBinder.FIRST_CALL_TRANSACTION + 4);
        static final int TRANSACTION_detachNavigationBarFromApp =
                (IBinder.FIRST_CALL_TRANSACTION + 5);
        static final int TRANSACTION_handOffAnimation = (IBinder.FIRST_CALL_TRANSACTION + 6);

        public Stub() {
            this.attachInterface(this, DESCRIPTOR);
        }

        public static IRecentsAnimationController asInterface(IBinder obj) {
            if ((obj == null)) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (((iin != null) && (iin instanceof IRecentsAnimationController))) {
                return ((IRecentsAnimationController) iin);
            }
            return new IRecentsAnimationController.Stub.Proxy(obj);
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
                case TRANSACTION_screenshotTask: {
                    data.enforceInterface(descriptor);
                    int _arg0;
                    _arg0 = data.readInt();
                    TaskSnapshot _result = this.screenshotTask(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, Parcelable.PARCELABLE_WRITE_RETURN_VALUE);
                    break;
                }
                case TRANSACTION_setFinishTaskTransaction: {
                    data.enforceInterface(descriptor);
                    int _arg0;
                    _arg0 = data.readInt();
                    PictureInPictureSurfaceTransaction _arg1;
                    _arg1 = data.readTypedObject(PictureInPictureSurfaceTransaction.CREATOR);
                    SurfaceControl _arg2;
                    _arg2 = data.readTypedObject(SurfaceControl.CREATOR);
                    this.setFinishTaskTransaction(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    break;
                }
                case TRANSACTION_finish: {
                    data.enforceInterface(descriptor);
                    boolean _arg0;
                    _arg0 = (0 != data.readInt());
                    boolean _arg1;
                    _arg1 = (0 != data.readInt());
                    IResultReceiver _arg2;
                    _arg2 = IResultReceiver.Stub.asInterface(data.readStrongBinder());
                    this.finish(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    break;
                }
                case TRANSACTION_setInputConsumerEnabled: {
                    data.enforceInterface(descriptor);
                    boolean _arg0;
                    _arg0 = (0 != data.readInt());
                    this.setInputConsumerEnabled(_arg0);
                    reply.writeNoException();
                    break;
                }
                case TRANSACTION_setWillFinishToHome: {
                    data.enforceInterface(descriptor);
                    boolean _arg0;
                    _arg0 = (0 != data.readInt());
                    this.setWillFinishToHome(_arg0);
                    reply.writeNoException();
                    break;
                }
                case TRANSACTION_detachNavigationBarFromApp: {
                    data.enforceInterface(descriptor);
                    boolean _arg0;
                    _arg0 = (0 != data.readInt());
                    this.detachNavigationBarFromApp(_arg0);
                    reply.writeNoException();
                    break;
                }
                case TRANSACTION_handOffAnimation: {
                    data.enforceInterface(descriptor);
                    RemoteAnimationTarget[] _arg0;
                    _arg0 = data.createTypedArray(RemoteAnimationTarget.CREATOR);
                    WindowAnimationState[] _arg1;
                    _arg1 = data.createTypedArray(WindowAnimationState.CREATOR);
                    this.handOffAnimation(_arg0, _arg1);
                    return true;
                }
                default: {
                    return super.onTransact(code, data, reply, flags);
                }
            }
            return true;
        }

        private static class Proxy implements IRecentsAnimationController {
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

            @Override public TaskSnapshot screenshotTask(int taskId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                TaskSnapshot _result;
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(taskId);
                    boolean _status = mRemote.transact(Stub.TRANSACTION_screenshotTask, _data,
                            _reply, 0);
                    _reply.readException();
                    _result = _reply.readTypedObject(TaskSnapshot.CREATOR);
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
                return _result;
            }

            @Override public void setFinishTaskTransaction(int taskId,
                    PictureInPictureSurfaceTransaction finishTransaction, SurfaceControl overlay)
                    throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(taskId);
                    _data.writeTypedObject(finishTransaction, 0);
                    _data.writeTypedObject(overlay, 0);
                    mRemote.transact(Stub.TRANSACTION_setFinishTaskTransaction, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override public void finish(boolean moveHomeToTop, boolean sendUserLeaveHint,
                    IResultReceiver finishCb) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(((moveHomeToTop) ? (1) : (0)));
                    _data.writeInt(((sendUserLeaveHint) ? (1) : (0)));
                    _data.writeStrongInterface(finishCb);
                    mRemote.transact(Stub.TRANSACTION_finish, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override public void setInputConsumerEnabled(boolean enabled)
                    throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(((enabled) ? (1) : (0)));
                    mRemote.transact(Stub.TRANSACTION_setInputConsumerEnabled, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override public void setWillFinishToHome(boolean willFinishToHome)
                    throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(((willFinishToHome) ? (1) : (0)));
                    mRemote.transact(Stub.TRANSACTION_setWillFinishToHome, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override public void detachNavigationBarFromApp(boolean moveHomeToTop)
                    throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(((moveHomeToTop) ? (1) : (0)));
                    mRemote.transact(Stub.TRANSACTION_detachNavigationBarFromApp, _data, _reply,
                            0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override public void handOffAnimation(RemoteAnimationTarget[] targets,
                    WindowAnimationState[] states) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedArray(targets, 0);
                    _data.writeTypedArray(states, 0);
                    mRemote.transact(Stub.TRANSACTION_handOffAnimation, _data, null,
                            IBinder.FLAG_ONEWAY);
                } finally {
                    _data.recycle();
                }
            }
        }
    }
}

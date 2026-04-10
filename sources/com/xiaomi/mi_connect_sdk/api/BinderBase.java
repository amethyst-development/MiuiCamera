package com.xiaomi.mi_connect_sdk.api;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import com.xiaomi.mi_connect_service.IMiConnect;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BinderBase {
    private static final String TAG = "IDMBinderBase";
    private static volatile boolean sIsBinding = false;
    private static volatile boolean sPendingUnbind = false;
    public static IMiConnect sService = null;
    protected static int sServiceApiVersion = -1;
    private final Context mContext;
    private volatile boolean mIsBound = false;
    protected MiAppCallback mMiAppCallback;
    protected IMiConnect mService;
    private static final Object sServiceLock = new Object();
    private static final Object sSetLock = new Object();
    private static final Set<BinderBase> sMiConnectApiSet = Collections.newSetFromMap(new ConcurrentHashMap());
    private static final ServiceConnection mConnection = new ServiceConnection() { // from class: com.xiaomi.mi_connect_sdk.api.BinderBase.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            IMiConnect iMiConnectAsInterface;
            int code;
            Log.d(BinderBase.TAG, "onServiceConnected");
            if (BinderBase.sPendingUnbind) {
                Log.e(BinderBase.TAG, "onServiceConnected: isPendingUnbind, unbindAll");
                BinderBase.unbindAll();
                return;
            }
            synchronized (BinderBase.sServiceLock) {
                iMiConnectAsInterface = IMiConnect.Stub.asInterface(iBinder);
                BinderBase.sService = iMiConnectAsInterface;
            }
            try {
                BinderBase.sServiceApiVersion = iMiConnectAsInterface.getServiceApiVersion();
                Log.d(BinderBase.TAG, "get service api version: " + BinderBase.sServiceApiVersion);
                code = 0;
            } catch (RemoteException e) {
                Log.e(BinderBase.TAG, e.getMessage(), e);
                code = ResultCode.SERVICE_ERROR.getCode();
            }
            if (BinderBase.sServiceApiVersion == -1) {
                code = ResultCode.PERMISSION_DENNY.getCode();
            }
            for (BinderBase binderBase : BinderBase.sMiConnectApiSet) {
                if (code != 0) {
                    binderBase.mMiAppCallback.onServiceError(code);
                } else if (binderBase.isVersionSatisfied()) {
                    binderBase.mService = BinderBase.sService;
                    binderBase.onServiceConnected();
                    binderBase.mMiAppCallback.onServiceBind();
                    binderBase.mIsBound = true;
                } else {
                    BinderBase.sMiConnectApiSet.remove(binderBase);
                    binderBase.mMiAppCallback.onServiceError(ResultCode.SERVICE_API_VERSION_TOO_LOW.getCode());
                }
            }
            boolean unused = BinderBase.sIsBinding = false;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            Log.d(BinderBase.TAG, "onServiceDisconnected");
            BinderBase.unbindAll();
        }
    };

    public BinderBase(Context context, MiAppCallback miAppCallback) {
        Log.d(TAG, "Build Version: 2.12.126");
        if (context == null) {
            throw new IllegalArgumentException("context should not be null");
        }
        this.mContext = context.getApplicationContext();
        this.mMiAppCallback = miAppCallback;
    }

    private static boolean serviceAvailableInner() {
        boolean z4;
        synchronized (sServiceLock) {
            try {
                IMiConnect iMiConnect = sService;
                z4 = iMiConnect != null && iMiConnect.asBinder().isBinderAlive();
            } finally {
            }
        }
        return z4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void unbindAll() {
        HashSet hashSet;
        sPendingUnbind = true;
        synchronized (sSetLock) {
            try {
                Set<BinderBase> set = sMiConnectApiSet;
                hashSet = new HashSet(set);
                Context context = hashSet.iterator().hasNext() ? ((BinderBase) hashSet.iterator().next()).mContext : null;
                set.clear();
                if (serviceAvailableInner() && context != null) {
                    context.unbindService(mConnection);
                }
                synchronized (sServiceLock) {
                    sService = null;
                }
                sIsBinding = false;
                sPendingUnbind = false;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ((BinderBase) it.next()).mMiAppCallback.onServiceUnbind();
        }
    }

    public void bindService() {
        synchronized (sSetLock) {
            sMiConnectApiSet.add(this);
        }
        Log.d(TAG, "bindService: sIsBinding = " + sIsBinding + ", sIsPendingUnbind = " + sPendingUnbind + "mIsBound = " + this.mIsBound);
        if (!serviceAvailableInner()) {
            if (sIsBinding) {
                return;
            }
            sIsBinding = true;
            Intent intent = new Intent();
            intent.setAction("com.xiaomi.mi_connect_service.MiConnectService");
            intent.setComponent(new ComponentName("com.xiaomi.mi_connect_service", "com.xiaomi.mi_connect_service.MiConnectService"));
            try {
                Log.d(TAG, "bindService: try start service...");
                this.mContext.startService(intent);
            } catch (SecurityException e) {
                Log.e(TAG, e.getMessage(), e);
                this.mMiAppCallback.onServiceError(ResultCode.SERVICE_NOT_INIT_YET.getCode());
            }
            if (this.mContext.bindService(intent, mConnection, 1)) {
                return;
            }
            Log.e(TAG, "bindService: bind failed");
            this.mMiAppCallback.onServiceError(ResultCode.BIND_SERVICE_FAILED.getCode());
            sIsBinding = false;
            return;
        }
        Log.d(TAG, "bindService: binder already connected, start check aidl version...");
        if (sServiceApiVersion == -1) {
            try {
                sServiceApiVersion = sService.getServiceApiVersion();
                Log.e(TAG, "Checking sServiceApiVersion = " + sServiceApiVersion);
            } catch (RemoteException e2) {
                Log.e(TAG, e2.getMessage(), e2);
                this.mMiAppCallback.onServiceError(ResultCode.SERVICE_ERROR.getCode());
                return;
            }
        }
        if (!isVersionSatisfied()) {
            this.mMiAppCallback.onServiceError(ResultCode.SERVICE_API_VERSION_TOO_LOW.getCode());
            return;
        }
        Log.d(TAG, "bindService: aidl version satisfied, start callback...");
        this.mService = sService;
        onServiceConnected();
        this.mMiAppCallback.onServiceBind();
        this.mIsBound = true;
    }

    public void destroy() {
        doDestroy();
        unbindService();
    }

    public void doDestroy() {
    }

    public abstract int getMinVersion();

    public void init() {
        bindService();
    }

    public boolean isVersionSatisfied() {
        boolean z4 = sServiceApiVersion >= getMinVersion();
        if (!z4) {
            Log.e(TAG, "Service Api version too low:\n   required min version: " + getMinVersion() + "\n   current version: " + sServiceApiVersion);
        }
        return z4;
    }

    public void onServiceConnected() {
    }

    public boolean serviceAvailable() {
        boolean z4 = serviceAvailableInner() && this.mService != null;
        if (!z4) {
            Log.e(TAG, "serviceAvailable: mi_connect_service currently unavailable");
        }
        return z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void unbindService() {
        if (this.mIsBound) {
            Log.d(TAG, "Do unbind service");
            unbindService(this);
            this.mIsBound = false;
        }
    }

    private static void unbindService(BinderBase binderBase) {
        synchronized (sSetLock) {
            try {
                Set<BinderBase> set = sMiConnectApiSet;
                set.remove(binderBase);
                binderBase.mService = null;
                if (set.isEmpty()) {
                    if (serviceAvailableInner()) {
                        sPendingUnbind = true;
                        binderBase.mContext.unbindService(mConnection);
                    }
                    synchronized (sServiceLock) {
                        sService = null;
                    }
                    sIsBinding = false;
                    sPendingUnbind = false;
                    Log.d(TAG, "all connection unbind, unbind the binder");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        binderBase.mMiAppCallback.onServiceUnbind();
    }
}

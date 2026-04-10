package com.iqiyi.android.qigsaw.core.splitinstall;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class SplitInstallSessionManagerImpl implements SplitInstallSessionManager {
    private final Context mContext;
    private final String mPackageName;
    private final SparseArray<SplitInstallInternalSessionState> mActiveSessionStates = new SparseArray<>();
    private final Object mLock = new Object();

    public SplitInstallSessionManagerImpl(Context context) {
        this.mContext = context;
        this.mPackageName = context.getPackageName();
    }

    private static <C> List<C> asList(SparseArray<C> sparseArray) {
        ArrayList arrayList = new ArrayList(sparseArray.size());
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            arrayList.add(sparseArray.valueAt(i10));
        }
        return arrayList;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallSessionManager
    public void changeSessionState(int i10, int i11) {
        synchronized (this.mLock) {
            try {
                SplitInstallInternalSessionState splitInstallInternalSessionState = this.mActiveSessionStates.get(i10);
                if (splitInstallInternalSessionState != null) {
                    splitInstallInternalSessionState.setStatus(i11);
                    if (i11 == 7 || i11 == 6 || i11 == 10) {
                        removeSessionState(i10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallSessionManager
    public void emitSessionState(SplitInstallInternalSessionState splitInstallInternalSessionState) {
        Bundle bundleTransform2Bundle = SplitInstallInternalSessionState.transform2Bundle(splitInstallInternalSessionState);
        Intent intent = new Intent();
        intent.putExtra("session_state", bundleTransform2Bundle);
        intent.setPackage(this.mPackageName);
        intent.setAction("com.iqiyi.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService");
        this.mContext.sendBroadcast(intent);
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallSessionManager
    public SplitInstallInternalSessionState getSessionState(int i10) {
        SplitInstallInternalSessionState splitInstallInternalSessionState;
        synchronized (this.mLock) {
            splitInstallInternalSessionState = this.mActiveSessionStates.get(i10);
        }
        return splitInstallInternalSessionState;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallSessionManager
    public List<SplitInstallInternalSessionState> getSessionStates() {
        List<SplitInstallInternalSessionState> listAsList;
        synchronized (this.mLock) {
            listAsList = asList(this.mActiveSessionStates);
        }
        return listAsList;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallSessionManager
    public boolean isActiveSessionsLimitExceeded() {
        synchronized (this.mLock) {
        }
        return false;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallSessionManager
    public boolean isIncompatibleWithExistingSession(List<String> list) {
        boolean z4;
        synchronized (this.mLock) {
            try {
                List<SplitInstallInternalSessionState> sessionStates = getSessionStates();
                z4 = false;
                for (int i10 = 0; i10 < sessionStates.size(); i10++) {
                    SplitInstallInternalSessionState splitInstallInternalSessionState = sessionStates.get(i10);
                    Iterator<String> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (splitInstallInternalSessionState.moduleNames().contains(it.next())) {
                                z4 = true;
                                break;
                            }
                            if (z4) {
                                break;
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z4;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallSessionManager
    public void removeSessionState(int i10) {
        synchronized (this.mLock) {
            if (i10 != 0) {
                try {
                    this.mActiveSessionStates.remove(i10);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstallSessionManager
    public void setSessionState(int i10, SplitInstallInternalSessionState splitInstallInternalSessionState) {
        synchronized (this.mLock) {
            if (i10 != 0) {
                try {
                    if (this.mActiveSessionStates.get(i10) == null) {
                        this.mActiveSessionStates.put(i10, splitInstallInternalSessionState);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}

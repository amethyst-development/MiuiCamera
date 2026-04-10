package com.iqiyi.android.qigsaw.core.splitinstall;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
interface SplitInstallSessionManager {
    void changeSessionState(int i10, int i11);

    void emitSessionState(SplitInstallInternalSessionState splitInstallInternalSessionState);

    SplitInstallInternalSessionState getSessionState(int i10);

    List<SplitInstallInternalSessionState> getSessionStates();

    boolean isActiveSessionsLimitExceeded();

    boolean isIncompatibleWithExistingSession(List<String> list);

    void removeSessionState(int i10);

    void setSessionState(int i10, SplitInstallInternalSessionState splitInstallInternalSessionState);
}

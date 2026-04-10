package com.google.android.play.core.splitinstall.protocol;

import android.os.Bundle;
import android.os.IInterface;
import androidx.annotation.RestrictTo;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public interface ISplitInstallServiceCallbackProxy extends IInterface {
    void onCancelInstall(int i10, Bundle bundle);

    void onCompleteInstall(int i10);

    void onDeferredInstall(Bundle bundle);

    void onDeferredUninstall(Bundle bundle);

    void onError(Bundle bundle);

    void onGetSession(int i10, Bundle bundle);

    void onGetSessionStates(List<Bundle> list);

    void onStartInstall(int i10, Bundle bundle);
}

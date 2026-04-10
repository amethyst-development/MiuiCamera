package com.google.android.play.core.splitinstall.protocol;

import android.os.IBinder;
import android.os.IInterface;
import androidx.annotation.RestrictTo;
import com.google.android.binder.BinderWrapper;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class ISplitInstallServiceHolder extends BinderWrapper implements ISplitInstallServiceProxy {
    public ISplitInstallServiceHolder(String str) {
        super(str);
    }

    public static ISplitInstallServiceProxy queryLocalInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallService");
        return iInterfaceQueryLocalInterface instanceof ISplitInstallServiceProxy ? (ISplitInstallServiceProxy) iInterfaceQueryLocalInterface : new ISplitInstallServiceImpl(iBinder);
    }
}

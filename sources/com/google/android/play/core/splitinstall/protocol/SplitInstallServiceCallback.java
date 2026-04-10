package com.google.android.play.core.splitinstall.protocol;

import android.os.Bundle;
import android.os.Parcel;
import androidx.annotation.RestrictTo;
import com.google.android.binder.BinderWrapper;
import com.google.android.binder.ParcelHelper;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public abstract class SplitInstallServiceCallback extends BinderWrapper implements ISplitInstallServiceCallbackProxy {
    public SplitInstallServiceCallback() {
        super("com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallServiceCallback");
    }

    @Override // com.google.android.binder.BinderWrapper
    public final boolean dispatchTransact(int i10, Parcel parcel) {
        switch (i10) {
            case 1:
                onStartInstall(parcel.readInt(), (Bundle) ParcelHelper.createFromParcel(parcel, Bundle.CREATOR));
                return true;
            case 2:
                int i11 = parcel.readInt();
                ParcelHelper.createFromParcel(parcel, Bundle.CREATOR);
                onCompleteInstall(i11);
                return true;
            case 3:
                onCancelInstall(parcel.readInt(), (Bundle) ParcelHelper.createFromParcel(parcel, Bundle.CREATOR));
                return true;
            case 4:
                onGetSession(parcel.readInt(), (Bundle) ParcelHelper.createFromParcel(parcel, Bundle.CREATOR));
                return true;
            case 5:
                onDeferredUninstall((Bundle) ParcelHelper.createFromParcel(parcel, Bundle.CREATOR));
                return true;
            case 6:
                onDeferredInstall((Bundle) ParcelHelper.createFromParcel(parcel, Bundle.CREATOR));
                return true;
            case 7:
                onGetSessionStates(parcel.createTypedArrayList(Bundle.CREATOR));
                return true;
            case 8:
                onError((Bundle) ParcelHelper.createFromParcel(parcel, Bundle.CREATOR));
                return true;
            default:
                return false;
        }
    }
}

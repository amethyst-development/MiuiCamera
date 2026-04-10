package com.google.android.play.core.splitinstall.protocol;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.RestrictTo;
import com.google.android.binder.IInterfaceProxy;
import com.google.android.binder.ParcelHelper;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class ISplitInstallServiceImpl extends IInterfaceProxy implements ISplitInstallServiceProxy {
    public ISplitInstallServiceImpl(IBinder iBinder) {
        super(iBinder, "com.iqiyi.android.qigsaw.core.splitinstall.protocol.ISplitInstallService");
    }

    @Override // com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy
    public void cancelInstall(String str, int i10, Bundle bundle, ISplitInstallServiceCallbackProxy iSplitInstallServiceCallbackProxy) throws RemoteException {
        Parcel parcelObtainData = obtainData();
        parcelObtainData.writeString(str);
        parcelObtainData.writeInt(i10);
        ParcelHelper.writeToParcel(parcelObtainData, bundle);
        ParcelHelper.writeStrongBinder(parcelObtainData, iSplitInstallServiceCallbackProxy);
        transact(2, parcelObtainData);
    }

    @Override // com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy
    public void deferredInstall(String str, List<Bundle> list, Bundle bundle, ISplitInstallServiceCallbackProxy iSplitInstallServiceCallbackProxy) throws RemoteException {
        Parcel parcelObtainData = obtainData();
        parcelObtainData.writeString(str);
        parcelObtainData.writeTypedList(list);
        ParcelHelper.writeToParcel(parcelObtainData, bundle);
        ParcelHelper.writeStrongBinder(parcelObtainData, iSplitInstallServiceCallbackProxy);
        transact(5, parcelObtainData);
    }

    @Override // com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy
    public void deferredUninstall(String str, List<Bundle> list, Bundle bundle, ISplitInstallServiceCallbackProxy iSplitInstallServiceCallbackProxy) throws RemoteException {
        Parcel parcelObtainData = obtainData();
        parcelObtainData.writeString(str);
        parcelObtainData.writeTypedList(list);
        ParcelHelper.writeToParcel(parcelObtainData, bundle);
        ParcelHelper.writeStrongBinder(parcelObtainData, iSplitInstallServiceCallbackProxy);
        transact(6, parcelObtainData);
    }

    @Override // com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy
    public void getSessionState(String str, int i10, ISplitInstallServiceCallbackProxy iSplitInstallServiceCallbackProxy) throws RemoteException {
        Parcel parcelObtainData = obtainData();
        parcelObtainData.writeString(str);
        parcelObtainData.writeInt(i10);
        ParcelHelper.writeStrongBinder(parcelObtainData, iSplitInstallServiceCallbackProxy);
        transact(3, parcelObtainData);
    }

    @Override // com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy
    public void getSessionStates(String str, ISplitInstallServiceCallbackProxy iSplitInstallServiceCallbackProxy) throws RemoteException {
        Parcel parcelObtainData = obtainData();
        parcelObtainData.writeString(str);
        ParcelHelper.writeStrongBinder(parcelObtainData, iSplitInstallServiceCallbackProxy);
        transact(4, parcelObtainData);
    }

    @Override // com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy
    public final void startInstall(String str, List<Bundle> list, Bundle bundle, ISplitInstallServiceCallbackProxy iSplitInstallServiceCallbackProxy) throws RemoteException {
        Parcel parcelObtainData = obtainData();
        parcelObtainData.writeString(str);
        parcelObtainData.writeTypedList(list);
        ParcelHelper.writeToParcel(parcelObtainData, bundle);
        ParcelHelper.writeStrongBinder(parcelObtainData, iSplitInstallServiceCallbackProxy);
        transact(1, parcelObtainData);
    }
}

package com.google.android.play.core.splitinstall;

import android.os.IBinder;
import androidx.annotation.RestrictTo;
import com.google.android.play.core.remote.IRemote;
import com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceHolder;
import com.google.android.play.core.splitinstall.protocol.ISplitInstallServiceProxy;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class SplitRemoteImpl implements IRemote<ISplitInstallServiceProxy> {
    static final IRemote sInstance = new SplitRemoteImpl();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: asInterface(Landroid/os/IBinder;)Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.play.core.remote.IRemote
    public ISplitInstallServiceProxy asInterface(IBinder iBinder) {
        return ISplitInstallServiceHolder.queryLocalInterface(iBinder);
    }
}

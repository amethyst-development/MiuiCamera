package jc;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import jc.AbstractServiceC2814a;
import mc.C2974a;

/* JADX INFO: loaded from: classes5.dex */
public abstract class h extends Binder implements IInterface {
    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) {
        if (i10 != 1) {
            if (i10 != 1598968902) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            parcel2.writeString("com.xiaomi.continuity.IStaticConfigService");
            return true;
        }
        parcel.enforceInterface("com.xiaomi.continuity.IStaticConfigService");
        Intent intent = parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null;
        AbstractServiceC2814a.BinderC0316a binderC0316a = (AbstractServiceC2814a.BinderC0316a) this;
        C2974a.c("ContinuityListenerService", "onNotify:" + intent, new Object[0]);
        intent.setExtrasClassLoader(AbstractServiceC2814a.this.getClassLoader());
        binderC0316a.f23059a.post(new i1.f(binderC0316a, intent));
        parcel2.writeNoException();
        return true;
    }
}

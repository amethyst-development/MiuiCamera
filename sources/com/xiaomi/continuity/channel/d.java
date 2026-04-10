package com.xiaomi.continuity.channel;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes5.dex */
public abstract class d extends Binder implements IInterface {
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
            parcel2.writeString("com.xiaomi.continuity.channel.ISendResultCallback");
            return true;
        }
        parcel.enforceInterface("com.xiaomi.continuity.channel.ISendResultCallback");
        f fVar = (f) this;
        fVar.b.execute(new e(fVar, parcel.readInt(), parcel.readString()));
        return true;
    }
}

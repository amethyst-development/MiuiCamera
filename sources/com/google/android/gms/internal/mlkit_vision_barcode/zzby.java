package com.google.android.gms.internal.mlkit_vision_barcode;

import A.P;
import A.Q;

/* JADX INFO: loaded from: classes3.dex */
final class zzby {
    public static int zza(int i10, String str) {
        if (i10 >= 0) {
            return i10;
        }
        throw new IllegalArgumentException(P.c(i10, str, " cannot be negative but was: "));
    }

    public static void zzb(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 == null) {
            throw new NullPointerException(Q.e("null value in entry: ", obj.toString(), "=null"));
        }
    }
}

package com.google.barhopper.deeplearning;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzfn;

/* JADX INFO: loaded from: classes3.dex */
public final class zzz extends zzeh implements zzfn {
    private static final zzz zzb;

    static {
        zzz zzzVar = new zzz();
        zzb = zzzVar;
        zzeh.zzV(zzz.class, zzzVar);
    }

    private zzz() {
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzeh
    public final Object zzg(int i10, Object obj, Object obj2) {
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        zzx zzxVar = null;
        if (i11 == 2) {
            return zzeh.zzS(zzb, "\u0001\u0000", null);
        }
        if (i11 == 3) {
            return new zzz();
        }
        if (i11 == 4) {
            return new zzy(zzxVar);
        }
        if (i11 != 5) {
            return null;
        }
        return zzb;
    }
}

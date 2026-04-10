package com.google.android.gms.internal.mlkit_vision_barcode;

import A.C0644w3;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
final class zzcj {
    public static int zza(int i10) {
        return (i10 + 1) * (i10 < 32 ? 4 : 2);
    }

    public static int zzb(@CheckForNull Object obj, @CheckForNull Object obj2, int i10, Object obj3, int[] iArr, Object[] objArr, @CheckForNull Object[] objArr2) {
        int i11;
        int i12;
        int iZza = zzck.zza(obj);
        int i13 = iZza & i10;
        int iZzc = zzc(obj3, i13);
        if (iZzc != 0) {
            int i14 = ~i10;
            int i15 = iZza & i14;
            int i16 = -1;
            while (true) {
                i11 = iZzc - 1;
                int i17 = iArr[i11];
                i12 = i17 & i10;
                if ((i17 & i14) != i15 || !zzax.zza(obj, objArr[i11]) || (objArr2 != null && !zzax.zza(obj2, objArr2[i11]))) {
                    if (i12 == 0) {
                        break;
                    }
                    i16 = i11;
                    iZzc = i12;
                } else {
                    break;
                }
            }
            if (i16 == -1) {
                zze(obj3, i13, i12);
            } else {
                iArr[i16] = (iArr[i16] & i14) | (i12 & i10);
            }
            return i11;
        }
        return -1;
    }

    public static int zzc(Object obj, int i10) {
        return obj instanceof byte[] ? ((byte[]) obj)[i10] & 255 : obj instanceof short[] ? (char) ((short[]) obj)[i10] : ((int[]) obj)[i10];
    }

    public static Object zzd(int i10) {
        if (i10 < 2 || i10 > 1073741824 || Integer.highestOneBit(i10) != i10) {
            throw new IllegalArgumentException(C0644w3.i("must be power of 2 between 2^1 and 2^30: ", i10));
        }
        return i10 <= 256 ? new byte[i10] : i10 <= 65536 ? new short[i10] : new int[i10];
    }

    public static void zze(Object obj, int i10, int i11) {
        if (obj instanceof byte[]) {
            ((byte[]) obj)[i10] = (byte) i11;
        } else if (obj instanceof short[]) {
            ((short[]) obj)[i10] = (short) i11;
        } else {
            ((int[]) obj)[i10] = i11;
        }
    }
}

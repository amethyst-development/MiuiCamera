package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.common.base.Ascii;
import okio.Utf8;

/* JADX INFO: loaded from: classes3.dex */
final class zzha {
    public static /* bridge */ /* synthetic */ void zza(byte b, byte b4, byte b10, byte b11, char[] cArr, int i10) throws zzer {
        if (!zze(b4)) {
            if ((((b4 + 112) + (b << Ascii.FS)) >> 30) == 0 && !zze(b10) && !zze(b11)) {
                int i11 = ((b & 7) << 18) | ((b4 & Utf8.REPLACEMENT_BYTE) << 12) | ((b10 & Utf8.REPLACEMENT_BYTE) << 6) | (b11 & Utf8.REPLACEMENT_BYTE);
                cArr[i10] = (char) ((i11 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                cArr[i10 + 1] = (char) ((i11 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                return;
            }
        }
        throw new zzer("Protocol message had invalid UTF-8.");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0016 A[PHI: r2
      0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* bridge */ /* synthetic */ void zzb(byte b, byte b4, byte b10, char[] cArr, int i10) throws zzer {
        if (!zze(b4)) {
            if (b != -32) {
                if (b != -19) {
                    if (!zze(b10)) {
                        cArr[i10] = (char) (((b & 15) << 12) | ((b4 & Utf8.REPLACEMENT_BYTE) << 6) | (b10 & Utf8.REPLACEMENT_BYTE));
                        return;
                    }
                } else if (b4 < -96) {
                    b = -19;
                    if (!zze(b10)) {
                    }
                }
            } else if (b4 >= -96) {
                b = -32;
                if (b != -19) {
                }
            }
        }
        throw new zzer("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void zzc(byte b, byte b4, char[] cArr, int i10) throws zzer {
        if (b < -62 || zze(b4)) {
            throw new zzer("Protocol message had invalid UTF-8.");
        }
        cArr[i10] = (char) (((b & 31) << 6) | (b4 & Utf8.REPLACEMENT_BYTE));
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: ?: TERNARY null = ((r0v0 byte) >= (0 byte)) ? true : false */
    public static /* bridge */ /* synthetic */ boolean zzd(byte b) {
        return b >= 0;
    }

    private static boolean zze(byte b) {
        return b > -65;
    }
}

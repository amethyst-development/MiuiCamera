package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import com.google.common.base.Ascii;

/* JADX INFO: loaded from: classes3.dex */
final class zzhc extends zzhb {
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0080, code lost:
    
        if (r12[r13] <= (-65)) goto L11;
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzhb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(int i10, byte[] bArr, int i11, int i12) {
        int i13;
        int i14;
        if (i10 != 0) {
            if (i11 >= i12) {
                return i10;
            }
            byte b = (byte) i10;
            if (b < -32) {
                if (b >= -62) {
                    i14 = i11 + 1;
                }
                return -1;
            }
            int i15 = ~(i10 >> 8);
            if (b < -16) {
                byte b4 = (byte) i15;
                if (b4 == 0) {
                    int i16 = i11 + 1;
                    byte b10 = bArr[i11];
                    if (i16 >= i12) {
                        return zzhe.zzh(b, b10);
                    }
                    i11 = i16;
                    b4 = b10;
                }
                if (b4 <= -65 && ((b != -32 || b4 >= -96) && (b != -19 || b4 < -96))) {
                    i14 = i11 + 1;
                }
                return -1;
            }
            byte b11 = (byte) i15;
            if (b11 == 0) {
                int i17 = i11 + 1;
                b11 = bArr[i11];
                if (i17 >= i12) {
                    return zzhe.zzh(b, b11);
                }
                i11 = i17;
                i13 = 0;
            } else {
                i13 = i10 >> 16;
            }
            if (i13 == 0) {
                int i18 = i11 + 1;
                byte b12 = bArr[i11];
                if (i18 >= i12) {
                    return zzhe.zzi(b, b11, b12);
                }
                i11 = i18;
                i13 = b12;
            }
            if (b11 <= -65) {
                if ((((b11 + 112) + (b << Ascii.FS)) >> 30) == 0 && i13 <= -65) {
                    i14 = i11 + 1;
                }
            }
            return -1;
            i11 = i14;
        }
        while (i11 < i12 && bArr[i11] >= 0) {
            i11++;
        }
        if (i11 >= i12) {
            return 0;
        }
        while (i11 < i12) {
            int i19 = i11 + 1;
            byte b13 = bArr[i11];
            if (b13 < 0) {
                if (b13 < -32) {
                    if (i19 >= i12) {
                        return b13;
                    }
                    if (b13 >= -62) {
                        i11 += 2;
                        if (bArr[i19] > -65) {
                        }
                    }
                    return -1;
                }
                if (b13 < -16) {
                    if (i19 >= i12 - 1) {
                        return zzhe.zzc(bArr, i19, i12);
                    }
                    int i20 = i11 + 2;
                    byte b14 = bArr[i19];
                    if (b14 <= -65 && ((b13 != -32 || b14 >= -96) && (b13 != -19 || b14 < -96))) {
                        i11 += 3;
                        if (bArr[i20] > -65) {
                        }
                    }
                    return -1;
                }
                if (i19 >= i12 - 2) {
                    return zzhe.zzc(bArr, i19, i12);
                }
                int i21 = i11 + 2;
                byte b15 = bArr[i19];
                if (b15 <= -65) {
                    if ((((b15 + 112) + (b13 << Ascii.FS)) >> 30) == 0) {
                        int i22 = i11 + 3;
                        if (bArr[i21] <= -65) {
                            i11 += 4;
                            if (bArr[i22] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i11 = i19;
        }
        return 0;
    }
}

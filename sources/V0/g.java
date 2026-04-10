package V0;

import A.C0589l2;
import A.C0644w3;
import Jg.i;
import V1.A;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.hardware.HardwareBuffer;
import android.util.Size;
import com.android.camera.effect.renders.C1472a;
import com.android.camera.effect.renders.p;
import com.android.camera.log.Log;
import com.xiaomi.gl.texture.CameraNativeTool;
import com.xiaomi.milab.filtersdk.CandySDK;
import f6.n;
import java.io.ByteArrayOutputStream;
import l4.C2877d;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e f8904a;

    /* JADX WARN: Removed duplicated region for block: B:40:0x01c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Rect a(Size size, ec.c cVar, ec.c cVar2, int i10, boolean z4, boolean z7) {
        boolean z10;
        int[] iArr;
        int[] iArr2;
        char c6;
        char c10;
        Rect rectI;
        int[] iArr3;
        int iAbs = Math.abs(size.getWidth() - size.getHeight());
        if (z7) {
            int width = size.getWidth();
            int height = size.getHeight();
            if (cVar != null) {
                boolean z11 = cVar.d;
                iArr3 = new int[]{cVar.d(), cVar.a(), cVar.b(), cVar.c()};
                StringBuilder sb2 = new StringBuilder("deviceWaterMarkLocation: rotation = ");
                sb2.append(i10);
                sb2.append(", isLTR = ");
                sb2.append(z11);
                sb2.append(", watermarkWestCoastRange = ");
                Log.d("WaterMarkUtil", A.g(sb2, iArr3), new Object[0]);
            } else {
                iArr3 = null;
            }
            int[] iArr4 = new int[4];
            if (i10 != 0) {
                if (i10 != 90) {
                    if (i10 != 180) {
                        if (i10 == 270 && iArr3 != null) {
                            iArr4[0] = iArr3[3];
                            int i11 = iArr3[0];
                            iArr4[1] = (height / 2) - (i11 / 2);
                            iArr4[2] = iArr3[1];
                            iArr4[3] = i11;
                        }
                    } else if (iArr3 != null) {
                        iArr4[0] = (width / 2) - (iArr3[0] / 2);
                        iArr4[1] = iArr3[3];
                        iArr4[2] = iArr3[0];
                        iArr4[3] = iArr3[1];
                    }
                } else if (iArr3 != null) {
                    iArr4[0] = (width - iArr3[1]) - iArr3[3];
                    int i12 = iArr3[0];
                    iArr4[1] = (height / 2) - (i12 / 2);
                    iArr4[2] = iArr3[1];
                    iArr4[3] = i12;
                }
            } else if (iArr3 != null) {
                iArr4[0] = (width / 2) - (iArr3[0] / 2);
                iArr4[1] = (height - iArr3[1]) - iArr3[3];
                iArr4[2] = iArr3[0];
                iArr4[3] = iArr3[1];
            }
            Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkWestCoastRange before watermarkRange = "), iArr4), new Object[0]);
            int i13 = iArr4[2];
            int i14 = iArr4[3];
            int i15 = (i13 / 4) * 4;
            iArr4[2] = i15;
            int i16 = (i14 / 4) * 4;
            iArr4[3] = i16;
            int i17 = i15 + 4;
            iArr4[2] = i17;
            int i18 = i16 + 4;
            iArr4[3] = i18;
            iArr4[0] = iArr4[0] - ((i17 - i13) / 2);
            iArr4[1] = iArr4[1] - ((i18 - i14) / 2);
            D5.f.a(width, height, iArr4);
            iArr4[0] = (iArr4[0] / 2) * 2;
            iArr4[1] = (iArr4[1] / 2) * 2;
            Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkWestCoastRange after watermarkRange = "), iArr4), new Object[0]);
            rectI = Ec.a.i(iArr4);
        } else {
            int width2 = size.getWidth();
            int height2 = size.getHeight();
            if (cVar != null) {
                z10 = cVar.d;
                iArr = new int[]{cVar.d(), cVar.a(), cVar.b(), cVar.c()};
                StringBuilder sb3 = new StringBuilder("deviceWaterMarkLocation: rotation = ");
                sb3.append(i10);
                sb3.append(", isLTR = ");
                sb3.append(z10);
                sb3.append(", watermarkRange = ");
                Log.d("WaterMarkUtil", A.g(sb3, iArr), new Object[0]);
            } else {
                z10 = false;
                iArr = null;
            }
            if (cVar2 != null) {
                z10 = cVar2.d;
                iArr2 = new int[]{cVar2.d(), cVar2.a(), cVar2.b(), cVar2.c()};
                StringBuilder sb4 = new StringBuilder("timeWaterMarkLocation: rotation = ");
                sb4.append(i10);
                sb4.append(", isLTR = ");
                sb4.append(z10);
                sb4.append(", watermarkRange = ");
                Log.d("WaterMarkUtil", A.g(sb4, iArr2), new Object[0]);
            } else {
                iArr2 = null;
            }
            int[] iArr5 = new int[4];
            if (i10 != 0) {
                if (i10 == 90) {
                    c6 = 3;
                    if (iArr != null && iArr2 != null) {
                        iArr5[0] = width2 - Math.max(iArr[1] + iArr[3], iArr2[1] + iArr2[3]);
                        iArr5[1] = iArr2[2];
                        iArr5[2] = Math.max(iArr[1] + iArr[3], iArr2[1] + iArr2[3]) - Math.min(iArr[3], iArr2[3]);
                        iArr5[3] = (height2 - iArr[2]) - iArr2[2];
                    } else if (iArr != null) {
                        iArr5[0] = (width2 - iArr[1]) - iArr[3];
                        int i19 = iArr[0];
                        int i20 = iArr[2];
                        iArr5[1] = (height2 - i19) - i20;
                        if (!z10) {
                            iArr5[1] = i20;
                        }
                        iArr5[2] = iArr[1];
                        c6 = 3;
                        iArr5[3] = i19;
                    } else if (iArr2 != null) {
                        iArr5[0] = (width2 - iArr2[1]) - iArr2[3];
                        int i21 = iArr2[2];
                        iArr5[1] = i21;
                        if (!z10) {
                            iArr5[1] = (height2 - iArr2[0]) - i21;
                        }
                        iArr5[2] = iArr2[1];
                        c6 = 3;
                        iArr5[3] = iArr2[0];
                    }
                } else if (i10 != 180) {
                    if (i10 != 270) {
                        c10 = 3;
                    } else if (iArr == null || iArr2 == null) {
                        c6 = 3;
                        if (iArr != null) {
                            iArr5[0] = iArr[3];
                            int i22 = iArr[2];
                            iArr5[1] = i22;
                            if (!z10) {
                                iArr5[1] = (height2 - iArr[0]) - i22;
                            }
                            iArr5[2] = iArr[1];
                            c6 = 3;
                            iArr5[3] = iArr[0];
                        } else if (iArr2 != null) {
                            iArr5[0] = iArr2[3];
                            int i23 = iArr2[0];
                            int i24 = iArr2[2];
                            iArr5[1] = (height2 - i23) - i24;
                            if (!z10) {
                                iArr5[1] = i24;
                            }
                            iArr5[2] = iArr2[1];
                            c10 = 3;
                            iArr5[3] = i23;
                        }
                    } else {
                        c6 = 3;
                        iArr5[0] = Math.min(iArr[3], iArr2[3]);
                        iArr5[1] = iArr[2];
                        iArr5[2] = Math.max(iArr[1] + iArr[3], iArr2[1] + iArr2[3]) - Math.min(iArr[3], iArr2[3]);
                        iArr5[3] = (height2 - iArr[2]) - iArr2[2];
                    }
                    Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange before watermarkRange = "), iArr5), new Object[0]);
                    int i25 = iArr5[2];
                    int i26 = iArr5[c10];
                    int i27 = (i25 / 4) * 4;
                    iArr5[2] = i27;
                    int i28 = (i26 / 4) * 4;
                    iArr5[c10] = i28;
                    int i29 = i27 + 4;
                    iArr5[2] = i29;
                    int i30 = i28 + 4;
                    iArr5[c10] = i30;
                    iArr5[0] = iArr5[0] - ((i29 - i25) / 2);
                    iArr5[1] = iArr5[1] - ((i30 - i26) / 2);
                    D5.f.a(width2, height2, iArr5);
                    iArr5[0] = (iArr5[0] / 2) * 2;
                    iArr5[1] = (iArr5[1] / 2) * 2;
                    Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange after watermarkRange = "), iArr5), new Object[0]);
                    rectI = Ec.a.i(iArr5);
                } else {
                    c10 = 3;
                    if (iArr != null && iArr2 != null) {
                        iArr5[0] = iArr2[2];
                        iArr5[1] = Math.min(iArr[3], iArr2[3]);
                        iArr5[2] = (width2 - iArr[2]) - iArr2[2];
                        iArr5[3] = Math.max(iArr[1] + iArr[3], iArr2[1] + iArr2[3]) - Math.min(iArr[3], iArr2[3]);
                    } else if (iArr != null) {
                        int i31 = width2 - iArr[0];
                        int i32 = iArr[2];
                        iArr5[0] = i31 - i32;
                        if (!z10) {
                            iArr5[0] = i32;
                        }
                        iArr5[1] = iArr[3];
                        iArr5[2] = iArr[0];
                        iArr5[3] = iArr[1];
                        c10 = 3;
                    } else {
                        if (iArr2 != null) {
                            int i33 = iArr2[2];
                            iArr5[0] = i33;
                            if (!z10) {
                                iArr5[0] = (width2 - iArr2[0]) - i33;
                            }
                            c6 = 3;
                            iArr5[1] = iArr2[3];
                            iArr5[2] = iArr2[0];
                            iArr5[3] = iArr2[1];
                        }
                        c10 = 3;
                    }
                    Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange before watermarkRange = "), iArr5), new Object[0]);
                    int i252 = iArr5[2];
                    int i262 = iArr5[c10];
                    int i272 = (i252 / 4) * 4;
                    iArr5[2] = i272;
                    int i282 = (i262 / 4) * 4;
                    iArr5[c10] = i282;
                    int i292 = i272 + 4;
                    iArr5[2] = i292;
                    int i302 = i282 + 4;
                    iArr5[c10] = i302;
                    iArr5[0] = iArr5[0] - ((i292 - i252) / 2);
                    iArr5[1] = iArr5[1] - ((i302 - i262) / 2);
                    D5.f.a(width2, height2, iArr5);
                    iArr5[0] = (iArr5[0] / 2) * 2;
                    iArr5[1] = (iArr5[1] / 2) * 2;
                    Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange after watermarkRange = "), iArr5), new Object[0]);
                    rectI = Ec.a.i(iArr5);
                }
                c10 = c6;
                Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange before watermarkRange = "), iArr5), new Object[0]);
                int i2522 = iArr5[2];
                int i2622 = iArr5[c10];
                int i2722 = (i2522 / 4) * 4;
                iArr5[2] = i2722;
                int i2822 = (i2622 / 4) * 4;
                iArr5[c10] = i2822;
                int i2922 = i2722 + 4;
                iArr5[2] = i2922;
                int i3022 = i2822 + 4;
                iArr5[c10] = i3022;
                iArr5[0] = iArr5[0] - ((i2922 - i2522) / 2);
                iArr5[1] = iArr5[1] - ((i3022 - i2622) / 2);
                D5.f.a(width2, height2, iArr5);
                iArr5[0] = (iArr5[0] / 2) * 2;
                iArr5[1] = (iArr5[1] / 2) * 2;
                Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange after watermarkRange = "), iArr5), new Object[0]);
                rectI = Ec.a.i(iArr5);
            } else {
                c6 = 3;
                if (iArr != null && iArr2 != null) {
                    iArr5[0] = iArr[2];
                    iArr5[1] = height2 - Math.max(iArr[1] + iArr[3], iArr2[1] + iArr2[3]);
                    iArr5[2] = (width2 - iArr[2]) - iArr2[2];
                    iArr5[3] = Math.max(iArr[1] + iArr[3], iArr2[1] + iArr2[3]) - Math.min(iArr[3], iArr2[3]);
                } else if (iArr != null) {
                    int i34 = iArr[2];
                    iArr5[0] = i34;
                    if (!z10) {
                        iArr5[0] = (width2 - iArr[0]) - i34;
                    }
                    c6 = 3;
                    iArr5[1] = (height2 - iArr[1]) - iArr[3];
                    iArr5[2] = iArr[0];
                    iArr5[3] = iArr[1];
                } else {
                    if (iArr2 != null) {
                        int i35 = width2 - iArr2[0];
                        int i36 = iArr2[2];
                        iArr5[0] = i35 - i36;
                        if (!z10) {
                            iArr5[0] = i36;
                        }
                        c10 = 3;
                        iArr5[1] = (height2 - iArr2[1]) - iArr2[3];
                        iArr5[2] = iArr2[0];
                        iArr5[3] = iArr2[1];
                    }
                    Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange before watermarkRange = "), iArr5), new Object[0]);
                    int i25222 = iArr5[2];
                    int i26222 = iArr5[c10];
                    int i27222 = (i25222 / 4) * 4;
                    iArr5[2] = i27222;
                    int i28222 = (i26222 / 4) * 4;
                    iArr5[c10] = i28222;
                    int i29222 = i27222 + 4;
                    iArr5[2] = i29222;
                    int i30222 = i28222 + 4;
                    iArr5[c10] = i30222;
                    iArr5[0] = iArr5[0] - ((i29222 - i25222) / 2);
                    iArr5[1] = iArr5[1] - ((i30222 - i26222) / 2);
                    D5.f.a(width2, height2, iArr5);
                    iArr5[0] = (iArr5[0] / 2) * 2;
                    iArr5[1] = (iArr5[1] / 2) * 2;
                    Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange after watermarkRange = "), iArr5), new Object[0]);
                    rectI = Ec.a.i(iArr5);
                }
                c10 = c6;
                Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange before watermarkRange = "), iArr5), new Object[0]);
                int i252222 = iArr5[2];
                int i262222 = iArr5[c10];
                int i272222 = (i252222 / 4) * 4;
                iArr5[2] = i272222;
                int i282222 = (i262222 / 4) * 4;
                iArr5[c10] = i282222;
                int i292222 = i272222 + 4;
                iArr5[2] = i292222;
                int i302222 = i282222 + 4;
                iArr5[c10] = i302222;
                iArr5[0] = iArr5[0] - ((i292222 - i252222) / 2);
                iArr5[1] = iArr5[1] - ((i302222 - i262222) / 2);
                D5.f.a(width2, height2, iArr5);
                iArr5[0] = (iArr5[0] / 2) * 2;
                iArr5[1] = (iArr5[1] / 2) * 2;
                Log.d("WaterMarkUtil", A.g(new StringBuilder("getWatermarkRange after watermarkRange = "), iArr5), new Object[0]);
                rectI = Ec.a.i(iArr5);
            }
        }
        if (z4) {
            if (i10 == 0 || i10 == 90) {
                rectI.offset((-iAbs) / 2, 0);
            } else if (i10 == 180 || i10 == 270) {
                rectI.offset(iAbs / 2, 0);
            }
        }
        return rectI;
    }

    public static void b(e eVar) {
        Size size;
        Size size2 = eVar.f8878h;
        if (size2 == null || size2.getWidth() == 0 || eVar.f8878h.getHeight() == 0 || (size = eVar.f8877g) == null || size.getWidth() == 0 || eVar.f8877g.getHeight() == 0) {
            return;
        }
        Math.min(eVar.f8878h.getWidth(), eVar.f8878h.getHeight());
        Math.min(eVar.f8877g.getWidth(), eVar.f8877g.getHeight());
    }

    public static void c(e eVar, p pVar, Rect rect) {
        int i10;
        byte[] byteArray;
        if (pVar != null) {
            StringBuilder sb2 = new StringBuilder("CropEffect;x=");
            Bitmap bitmapJ = ((n) pVar.f()).j();
            sb2.append((((double) rect.left) * 1.0d) / ((double) eVar.f8877g.getWidth()));
            sb2.append(";y=");
            sb2.append((((double) rect.top) * 1.0d) / ((double) eVar.f8877g.getHeight()));
            sb2.append(";w=");
            sb2.append((((double) rect.width()) * 1.0d) / ((double) eVar.f8877g.getWidth()));
            sb2.append(";h=");
            sb2.append((((double) rect.height()) * 1.0d) / ((double) eVar.f8877g.getHeight()));
            sb2.append(";@WatermarkEffect");
            if (eVar.d) {
                i10 = 9;
            } else {
                boolean z4 = C3593b.f29847h;
                C3593b.C0436b.f29857a.e.getClass();
                i10 = 10;
            }
            CandySDK candySDK = new CandySDK(i10);
            candySDK.a(sb2.toString());
            candySDK.h(360 - eVar.f8880j, bitmapJ);
            candySDK.c(eVar.f8875c, new float[]{rect.left, rect.top, rect.width(), rect.height()});
            candySDK.e();
            if (pVar instanceof C1472a) {
                return;
            }
            byte[] bArr = pVar.f21669f;
            if (bArr == null || bArr.length == 0) {
                n nVar = (n) pVar.f();
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
                Bitmap bitmapJ2 = nVar.j();
                if (bitmapJ2 == null || bitmapJ2.isRecycled()) {
                    byteArray = null;
                } else {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmapJ2.compress(compressFormat, 100, byteArrayOutputStream);
                    byteArray = byteArrayOutputStream.toByteArray();
                }
                StringBuilder sb3 = new StringBuilder("drawWaterMark, waterMarkPngData: ");
                sb3.append(byteArray);
                sb3.append(", length: ");
                sb3.append(byteArray == null ? 0 : byteArray.length);
                Log.d("WaterMarkProcessor", sb3.toString(), new Object[0]);
                pVar.f21669f = byteArray;
            }
        }
    }

    public final void d(Rect rect) {
        e eVar = this.f8904a;
        f fVar = eVar.b;
        if (!fVar.b) {
            boolean z4 = fVar.f8901s;
            HardwareBuffer hardwareBuffer = eVar.f8875c;
            int i10 = eVar.f8882l;
            if (i10 <= 0 || i10 > 97) {
                i10 = 97;
            }
            int i11 = CameraNativeTool.f18696a;
            fVar.f8893k = CameraNativeTool.compressHardwareBuffer(hardwareBuffer, new int[]{rect.left, rect.top, rect.right, rect.bottom}, eVar.d, i10, false);
            if (z4) {
                f fVar2 = eVar.b;
                byte[] bArrE = fVar2.f8893k;
                byte[] bArrK = i.k();
                if (bArrK == null) {
                    Log.d("WaterMarkProcessor", "updateICC: icc data is null", new Object[0]);
                } else {
                    C2877d.a aVarI = C2877d.i(bArrE);
                    aVarI.f23537l = bArrK;
                    bArrE = aVarI.e();
                }
                fVar2.f8893k = bArrE;
            }
        }
        Size size = eVar.f8877g;
        int iAbs = Math.abs(size.getWidth() - size.getHeight());
        if (eVar.a()) {
            rect.offset((-iAbs) / 2, 0);
        }
        int width = size.getWidth();
        int height = size.getHeight();
        int width2 = eVar.f8878h.getWidth();
        int height2 = eVar.f8878h.getHeight();
        if (!C3594c.f29863i || (width != width2 && height != height2)) {
            if (width2 < height2) {
                height2 = width2;
                width2 = height2;
            }
            float f10 = height2 / height;
            if (Math.abs((width2 / width) - f10) < 0.02d || width2 == height2) {
                rect = Ec.a.p(rect, f10);
            } else {
                Log.e("WaterMarkProcessor", C0644w3.k(C0589l2.b(width2, height2, "origin w:", " origin h:", " image w:"), width, " image h:", height, " in different ratio"), new Object[0]);
                rect = null;
            }
        }
        eVar.b.f8894l = rect;
    }
}

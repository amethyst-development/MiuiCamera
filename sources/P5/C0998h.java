package P5;

import A.C0576j;
import A.C0597n0;
import A.C0644w3;
import Xb.C1113c;
import android.graphics.Rect;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.params.StreamConfigurationMap;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.text.TextUtils;
import android.util.Range;
import android.util.Rational;
import android.util.Size;
import android.util.SizeF;
import androidx.core.view.ViewCompat;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.engine.CameraOperationMode;
import d6.C2215h;
import d6.C2217j;
import defpackage.C0491;
import e6.C2260d;
import j6.C2801f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.IntPredicate;
import java.util.stream.Collectors;
import mb.C2973a;
import w7.C3593b;
import w7.C3594c;
import w9.C3596a;

/* JADX INFO: renamed from: P5.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0998h {
    public static float A(C0996g c0996g) {
        if (c0996g == null) {
            return 0.0f;
        }
        if (c0996g.f7246a0 == null) {
            Float f10 = (Float) c0996g.d.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
            c0996g.f7246a0 = Float.valueOf(f10 != null ? f10.floatValue() : 0.0f);
        }
        return c0996g.f7246a0.floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0(int i10, int i11, C0996g c0996g) {
        int i12;
        if (c0996g == null) {
            return false;
        }
        if (i10 != 0) {
            switch (i11) {
                case 100:
                    i12 = 1;
                    break;
                case 101:
                    i12 = 2;
                    break;
                case 102:
                    i12 = 4;
                    break;
                case 103:
                    i12 = 8;
                    break;
            }
        } else if (i11 != 201) {
            switch (i11) {
                case 1:
                    i12 = 256;
                    break;
                case 2:
                    i12 = 512;
                    break;
                case 3:
                    i12 = 2048;
                    break;
                case 4:
                    i12 = 4096;
                    break;
                case 5:
                    i12 = 8192;
                    break;
                case 6:
                    i12 = 16384;
                    break;
                case 7:
                    i12 = 1024;
                    break;
                case 8:
                    i12 = 65536;
                    break;
                case 9:
                    i12 = 32768;
                    break;
                case 10:
                    i12 = 131072;
                    break;
                case 11:
                    i12 = 262144;
                    break;
                case 12:
                    i12 = 4194304;
                    break;
                default:
                    i12 = 0;
                    break;
            }
        } else {
            i12 = 16;
        }
        return (i12 & c0996g.i()) != 0;
    }

    public static boolean A1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        return c0996g.p0();
    }

    public static boolean A2(C0996g c0996g) {
        if (c0996g != null) {
            if (c0996g.f7239Z0 == null) {
                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21024d4;
                Integer num = c0996g.B0(j10.b()) ? (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
                c0996g.f7239Z0 = Integer.valueOf(num != null ? num.intValue() : -1);
            }
            if (c0996g.f7239Z0.intValue() == 3) {
                return true;
            }
        }
        return false;
    }

    public static boolean A3(C0996g c0996g, Size size) {
        List<Size> listB0;
        if (c0996g == null || (listB0 = c0996g.b0(32, CameraOperationMode.SESSION_OPERATION_MODE_NORMAL_ULTRA_PIXEL_PHOTOGRAPHY)) == null || listB0.isEmpty()) {
            return false;
        }
        for (Size size2 : listB0) {
            if (size2.getWidth() >= size.getWidth() && size2.getHeight() >= size.getHeight()) {
                Log.d("CameraCapabilities", C0644w3.j("isUltraPixelRawPhotographySupported size:", size2), new Object[0]);
                return true;
            }
        }
        return false;
    }

    public static float[] B(C0996g c0996g) {
        if (c0996g == null) {
            return new float[0];
        }
        if (c0996g.f7366q3 == null) {
            d6.J<CameraCharacteristics.Key<float[]>> j10 = C2215h.f20987W1;
            if (c0996g.B0(j10.b())) {
                float[] fArr = (float[]) d6.K.g(c0996g.d, j10, 47806);
                Log.d("CameraCapabilities", A.O.d(new StringBuilder("getOpticalUIZoomRange -> "), fArr), new Object[0]);
                if (fArr == null || fArr.length == 0) {
                    c0996g.f7366q3 = new float[0];
                } else {
                    c0996g.f7366q3 = fArr;
                }
            } else {
                c0996g.f7366q3 = new float[0];
            }
        }
        return c0996g.f7366q3;
    }

    public static boolean B0(C0996g c0996g) {
        if (c0996g != null) {
            if (c0996g.f7238Z == null) {
                c0996g.f7238Z = Boolean.valueOf(C1113c.d(c0996g.Y(), 1));
            }
            if (c0996g.f7238Z.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean B1(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21221E.b());
    }

    public static boolean B2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7419x4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21089p3;
            if (c0996g.B0(j10.b()) && C3594c.f29863i) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7419x4 = Boolean.valueOf(num != null && num.intValue() == 2);
            } else {
                c0996g.f7419x4 = Boolean.FALSE;
            }
        }
        return c0996g.f7419x4.booleanValue();
    }

    public static boolean B3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7283f4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20993X2;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7283f4 = Boolean.valueOf((num == null || (num.intValue() & 4) == 0) ? false : true);
            } else {
                c0996g.f7283f4 = Boolean.FALSE;
            }
        }
        return c0996g.f7283f4.booleanValue();
    }

    public static int C(C0996g c0996g) {
        if (c0996g.f7249a3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20886B1;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7249a3 = Integer.valueOf(num != null ? num.intValue() : -1);
            } else {
                c0996g.f7249a3 = -1;
            }
        }
        return c0996g.f7249a3.intValue();
    }

    public static boolean C0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.z4 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21023d3;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 47806);
                c0996g.z4 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.z4 = Boolean.FALSE;
            }
        }
        return c0996g.z4.booleanValue();
    }

    public static boolean C1(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21212C0.b());
    }

    public static boolean C2(C0996g c0996g) {
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.m() && c0996g != null) {
            if (c0996g.f7113H1 == null) {
                c0996g.f7113H1 = Boolean.valueOf(C1113c.d((int[]) c0996g.d.get(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES), 3));
            }
            if (c0996g.f7113H1.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean C3(C0996g c0996g) {
        return (c0996g == null || (c0996g.e0() & 4096) == 0) ? false : true;
    }

    public static Size D(C0996g c0996g, String str, int i10) {
        String strI;
        Size[] sizeArrC = C0996g.c(c0996g.D(i10));
        if (sizeArrC != null && sizeArrC.length >= 3) {
            Size sizeE0 = C0996g.E0(str, sizeArrC);
            if (sizeE0 != null) {
                return sizeE0;
            }
            Log.d("CameraCapabilities", "not supported master size in portrait, ratio ".concat(str), new Object[0]);
            return sizeE0;
        }
        if (sizeArrC == null) {
            Locale locale = Locale.ENGLISH;
            strI = "got null 1X master optimal size";
        } else {
            Locale locale2 = Locale.ENGLISH;
            strI = C0644w3.i("got invalid 1X master optimal size with length = ", sizeArrC.length);
        }
        Log.w("CameraCapabilities", strI, new Object[0]);
        return null;
    }

    public static boolean D0(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.I.t1.b());
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean D1(int i10, int i11, C0996g c0996g) {
        boolean z4 = true;
        Integer[] numArrF0 = c0996g.f0();
        int i12 = 0;
        if (numArrF0.length != 0) {
            int i13 = i10 | i11;
            for (Integer num : numArrF0) {
                if ((num.intValue() & ViewCompat.MEASURED_SIZE_MASK) == i13) {
                    break;
                }
            }
            z4 = false;
        } else {
            if (i10 == 768256 && i11 == 24) {
                boolean z7 = C3593b.f29847h;
                return !androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.e.o2(), Locale.ENGLISH, ":", "24FPS");
            }
            CameraCharacteristics cameraCharacteristics = c0996g.d;
            if (i10 == 768256 && i11 == 30) {
                boolean z10 = C3593b.f29847h;
                if (androidx.concurrent.futures.a.j(C3593b.C0436b.f29857a.e.o2(), Locale.ENGLISH, ":", "30FPS")) {
                    z4 = false;
                } else {
                    if (c0996g.f7158N2 == null) {
                        c0996g.f7158N2 = 30;
                        d6.J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f21016c1;
                        if (c0996g.B0(j10.b())) {
                            Integer[] numArr = (Integer[]) d6.K.g(cameraCharacteristics, j10, 47806);
                            if (numArr == null) {
                                Log.w("CameraCapabilities", "get8KMaxFps.support is null", new Object[0]);
                            } else if (numArr.length % 4 == 0) {
                                int i14 = 0;
                                while (true) {
                                    if (i14 >= numArr.length) {
                                        break;
                                    }
                                    if (numArr[i14].intValue() == 7680 && numArr[i14 + 1].intValue() == 4320) {
                                        c0996g.f7158N2 = numArr[i14 + 2];
                                        break;
                                    }
                                    i14 += 4;
                                }
                            } else {
                                Log.e("CameraCapabilities", "get8KMaxFps.support.length % 4 != 0", new Object[0]);
                            }
                        }
                    }
                    if (c0996g.f7158N2.intValue() <= 24) {
                    }
                }
            } else {
                if (i10 == 2048 && i11 == 24) {
                    if (c0996g.f7172P2 == null) {
                        c0996g.f7172P2 = Boolean.FALSE;
                        d6.J<CameraCharacteristics.Key<Integer[]>> j11 = C2215h.f21016c1;
                        if (c0996g.B0(j11.b())) {
                            Integer[] numArr2 = (Integer[]) d6.K.g(cameraCharacteristics, j11, 47806);
                            if (numArr2 == null) {
                                Log.w("CameraCapabilities", "support4K24Fps.support is null", new Object[0]);
                            } else if (numArr2.length % 4 == 0) {
                                while (true) {
                                    if (i12 >= numArr2.length) {
                                        break;
                                    }
                                    if (numArr2[i12].intValue() == 3840 && numArr2[i12 + 1].intValue() == 2160 && numArr2[i12 + 2].intValue() == 24) {
                                        c0996g.f7172P2 = Boolean.TRUE;
                                        break;
                                    }
                                    i12 += 4;
                                }
                            } else {
                                Log.e("CameraCapabilities", "support4K24Fps.support.length % 4 != 0", new Object[0]);
                            }
                        } else {
                            Log.w("CameraCapabilities", "support4K24Fps SPECIAL_VIDEOSIZE is not defined", new Object[0]);
                        }
                    }
                    return c0996g.f7172P2.booleanValue();
                }
                int i132 = i10 | i11;
                while (i < r10) {
                }
                z4 = false;
            }
        }
        return z4;
    }

    public static boolean D2(C0996g c0996g) {
        return (c0996g == null || (c0996g.e0() & 2) == 0) ? false : true;
    }

    public static boolean D3(C0996g c0996g) {
        return c0996g != null && c0996g.D0(1);
    }

    public static int E(C0996g c0996g) {
        if (c0996g.f7241Z2 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21105s1;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7241Z2 = Integer.valueOf(num != null ? num.intValue() : -1);
            } else {
                c0996g.f7241Z2 = -1;
            }
        }
        return c0996g.f7241Z2.intValue();
    }

    public static boolean E0(int i10, int i11, C0996g c0996g) {
        Integer[] numArr;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7244Z5 == null) {
            d6.J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f20999Z;
            if (c0996g.B0(j10.b())) {
                numArr = (Integer[]) d6.K.g(c0996g.d, j10, 47806);
            } else {
                Log.w("CameraCapabilities", "isCurrentQualitySupportEis EIS_QUALITY_SUPPORTED is not defined", new Object[0]);
                numArr = null;
            }
            if (numArr == null) {
                numArr = new Integer[0];
            }
            c0996g.f7244Z5 = numArr;
        }
        Integer[] numArr2 = c0996g.f7244Z5;
        if (numArr2.length == 0) {
            Log.w("CameraCapabilities", "isCurrentQualitySupportEis.support is null", new Object[0]);
            return false;
        }
        if (numArr2.length % 2 != 0) {
            Log.e("CameraCapabilities", "isCurrentQualitySupportEis.support.length % 2 != 0", new Object[0]);
            return false;
        }
        for (int i12 = 0; i12 < numArr2.length; i12 += 2) {
            if (numArr2[i12].intValue() == i10 && numArr2[i12 + 1].intValue() == i11) {
                return true;
            }
        }
        return false;
    }

    public static boolean E1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7426y4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21089p3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                if (C3594c.f29863i) {
                    c0996g.f7426y4 = Boolean.valueOf(num != null && num.intValue() == 1);
                } else {
                    c0996g.f7426y4 = Boolean.valueOf((num == null || (num.intValue() & 31) == 0) ? false : true);
                }
            } else {
                c0996g.f7426y4 = Boolean.FALSE;
            }
        }
        return c0996g.f7426y4.booleanValue();
    }

    public static boolean E2(C0996g c0996g) {
        return c0996g != null && C3594c.f29863i && c0996g.B0(d6.I.f20732M.b());
    }

    public static boolean E3(C0996g c0996g) {
        return D3(c0996g) || F3(c0996g);
    }

    public static Size F(C0996g c0996g, String str, int i10) {
        String strI;
        Size[] sizeArrC = C0996g.c(c0996g.E(i10));
        if (sizeArrC != null && sizeArrC.length >= 3) {
            Size sizeE0 = C0996g.E0(str, sizeArrC);
            if (sizeE0 != null) {
                return sizeE0;
            }
            Log.d("CameraCapabilities", "not supported master size in portrait, ratio ".concat(str), new Object[0]);
            return sizeE0;
        }
        if (sizeArrC == null) {
            Locale locale = Locale.ENGLISH;
            strI = "got null master optimal size";
        } else {
            Locale locale2 = Locale.ENGLISH;
            strI = C0644w3.i("got invalid master optimal size with length = ", sizeArrC.length);
        }
        Log.w("CameraCapabilities", strI, new Object[0]);
        return null;
    }

    public static boolean F0(int i10, int i11, int i12, C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (!c0996g.B0(C2215h.f21033f4.b())) {
            Log.w("CameraCapabilities", "isCurrentQualitySupportHdr10 AVAILABLE_CONFIGURATIONS is not defined", new Object[0]);
            return false;
        }
        Integer[] numArrJ = c0996g.j();
        if (numArrJ.length % 3 != 0) {
            Log.e("CameraCapabilities", "isCurrentQualitySupportHdr10.support.length % 3 != 0", new Object[0]);
            return false;
        }
        for (int i13 = 0; i13 < numArrJ.length; i13 += 3) {
            if (numArrJ[i13].intValue() == i10 && numArrJ[i13 + 1].intValue() == i11 && numArrJ[i13 + 2].intValue() == i12) {
                return true;
            }
        }
        return false;
    }

    public static boolean F1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7201T0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21043h3;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7201T0 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7201T0 = Boolean.FALSE;
            }
        }
        return c0996g.f7201T0.booleanValue();
    }

    public static boolean F2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7289g3 == null) {
            int[] iArrK = c0996g.K();
            c0996g.f7289g3 = Boolean.valueOf(iArrK != null && iArrK.length > 0);
        }
        return c0996g.f7289g3.booleanValue();
    }

    public static boolean F3(C0996g c0996g) {
        return c0996g != null && c0996g.D0(2);
    }

    public static int G(C0996g c0996g) {
        if (c0996g.f7275e3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20891C1;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7275e3 = Integer.valueOf(num != null ? num.intValue() : -1);
            } else {
                c0996g.f7275e3 = -1;
            }
        }
        return c0996g.f7275e3.intValue();
    }

    public static boolean G0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7073C1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21010b0;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7073C1 = Boolean.valueOf((num == null || (num.intValue() & 2) == 0) ? false : true);
            } else {
                c0996g.f7073C1 = Boolean.FALSE;
            }
        }
        return c0996g.f7073C1.booleanValue();
    }

    public static boolean G1(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21224E2.b());
    }

    public static boolean G2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7351o4 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21002Z2;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7351o4 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7351o4 = Boolean.FALSE;
            }
        }
        return c0996g.f7351o4.booleanValue();
    }

    public static boolean G3(C0996g c0996g) {
        return c0996g != null && c0996g.D0(3);
    }

    public static Size H(C0996g c0996g, String str, int i10) {
        d6.J<CameraCharacteristics.Key<int[]>> j10;
        int[] iArr;
        String strI;
        c0996g.getClass();
        Size sizeE0 = null;
        if (i10 == 35 || i10 == 32) {
            HashMap<Integer, int[]> map = c0996g.f7353o6;
            if (map.containsKey(Integer.valueOf(i10))) {
                iArr = map.get(Integer.valueOf(i10));
            } else {
                if (i10 == 32) {
                    j10 = C2215h.f20943N1;
                } else if (i10 != 35) {
                    Log.w("CameraCapabilities", C0644w3.i("getOptimalSlaveBokeh1XSizes: unsupported format: ", i10), new Object[0]);
                    j10 = null;
                } else {
                    j10 = C2215h.I1;
                }
                iArr = (j10 == null || !c0996g.B0(j10.b())) ? null : (int[]) d6.K.g(c0996g.d, j10, 47806);
                map.put(Integer.valueOf(i10), iArr);
            }
        } else {
            Log.w("CameraCapabilities", C0644w3.i("getOptimalSlaveBokeh1XSizes: unsupported format: ", i10), new Object[0]);
            iArr = null;
        }
        Size[] sizeArrC = C0996g.c(iArr);
        if (sizeArrC == null || sizeArrC.length < 3) {
            if (sizeArrC == null) {
                Locale locale = Locale.ENGLISH;
                strI = "got null 1X slave optimal size";
            } else {
                Locale locale2 = Locale.ENGLISH;
                strI = C0644w3.i("got invalid 1X slave optimal size with length = ", sizeArrC.length);
            }
            Log.w("CameraCapabilities", strI, new Object[0]);
        } else {
            sizeE0 = C0996g.E0(str, sizeArrC);
            if (sizeE0 == null) {
                Log.d("CameraCapabilities", "not supported slave size in portrait, ratio ".concat(str), new Object[0]);
            }
        }
        return sizeE0;
    }

    public static boolean H0(C0996g c0996g) {
        Integer num;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7068B4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21027e3;
            if (c0996g.B0(j10.b())) {
                num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                Log.d("CameraCapabilities", A.W.e("isDisableRtStreamForHDRAllFrame : ", num), new Object[0]);
            } else {
                num = null;
            }
            c0996g.f7068B4 = Boolean.valueOf(num != null && num.intValue() == 1);
        }
        return c0996g.f7068B4.booleanValue();
    }

    public static boolean H1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7208U0 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21061k3;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                LogC.v("CameraCapabilities", " isSupportCustomQuality  result = " + b, new Object[0]);
                c0996g.f7208U0 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7208U0 = Boolean.FALSE;
            }
        }
        LogC.v("CameraCapabilities", "isSupportCustomQuality  = " + c0996g.f7208U0, new Object[0]);
        return c0996g.f7208U0.booleanValue();
    }

    public static boolean H2(C0996g c0996g) {
        if (c0996g != null) {
            if (c0996g.f7057A1 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21005a0;
                if (c0996g.B0(j10.b())) {
                    Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 57005);
                    c0996g.f7057A1 = Boolean.valueOf(bool != null && bool.booleanValue());
                } else {
                    c0996g.f7057A1 = Boolean.FALSE;
                }
                Log.d("CameraCapabilities", "isSupportReplaceSession: " + c0996g.f7057A1, new Object[0]);
            }
            if (c0996g.f7057A1.booleanValue()) {
                return true;
            }
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.m4();
    }

    public static boolean H3(C0996g c0996g) {
        if (c0996g.f7115H3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21139y2;
            boolean z4 = false;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                if (num != null && num.intValue() == 1) {
                    z4 = true;
                }
                c0996g.f7115H3 = Boolean.valueOf(z4);
            } else {
                Log.d("CameraCapabilities", "isVideoNightNeedCloseEV not defined", new Object[0]);
                c0996g.f7115H3 = Boolean.FALSE;
            }
        }
        return c0996g.f7115H3.booleanValue();
    }

    public static int I(C0996g c0996g) {
        if (c0996g.f7256b3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.t1;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7256b3 = Integer.valueOf(num != null ? num.intValue() : -1);
            } else {
                c0996g.f7256b3 = -1;
            }
        }
        return c0996g.f7256b3.intValue();
    }

    public static boolean I0(C0996g c0996g) {
        Integer num;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7076C4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21027e3;
            if (c0996g.B0(j10.b())) {
                num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                Log.d("CameraCapabilities", A.W.e("isDisableRtStreamForHDROnlyFistFrame : ", num), new Object[0]);
            } else {
                num = null;
            }
            c0996g.f7076C4 = Boolean.valueOf(num != null && num.intValue() == 2);
        }
        return c0996g.f7076C4.booleanValue();
    }

    public static boolean I1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7213V0 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20989W3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7213V0 = Boolean.valueOf((num == null || ((num.intValue() >> 1) & 1) == 0) ? false : true);
            } else {
                c0996g.f7213V0 = Boolean.FALSE;
            }
        }
        return c0996g.f7213V0.booleanValue();
    }

    public static boolean I2(C0996g c0996g) {
        boolean z4 = false;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7406v5 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20979U3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                if (num != null) {
                    Log.d("CameraCapabilities", "isSupportSdsrCapture : value =" + Integer.toHexString(num.intValue()) + ", target = 0X1041e01", new Object[0]);
                }
                if (num != null && (num.intValue() & 255) != 0) {
                    z4 = true;
                }
                c0996g.f7406v5 = Boolean.valueOf(z4);
            } else {
                c0996g.f7406v5 = Boolean.FALSE;
            }
        }
        return c0996g.f7406v5.booleanValue();
    }

    public static boolean I3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7117H5 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21038g4;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7117H5 = Boolean.valueOf(num != null && (num.intValue() & 1) == 1);
            } else {
                c0996g.f7117H5 = Boolean.FALSE;
            }
        }
        return c0996g.f7117H5.booleanValue();
    }

    public static Size J(C0996g c0996g, String str, int i10) {
        d6.J<CameraCharacteristics.Key<int[]>> j10;
        int[] iArr;
        String strI;
        c0996g.getClass();
        Size sizeE0 = null;
        if (i10 == 35 || i10 == 32) {
            HashMap<Integer, int[]> map = c0996g.f7324k6;
            if (map.containsKey(Integer.valueOf(i10))) {
                iArr = map.get(Integer.valueOf(i10));
            } else {
                if (i10 == 32) {
                    j10 = C2215h.f20933L1;
                } else if (i10 != 35) {
                    Log.w("CameraCapabilities", C0644w3.i("getOptimalSlaveBokehSizes: unsupported format: ", i10), new Object[0]);
                    j10 = null;
                } else {
                    j10 = C2215h.f21143z1;
                }
                iArr = (j10 == null || !c0996g.B0(j10.b())) ? null : (int[]) d6.K.g(c0996g.d, j10, 47806);
                map.put(Integer.valueOf(i10), iArr);
            }
        } else {
            Log.w("CameraCapabilities", C0644w3.i("getOptimalSlaveBokehSizes: unsupported format: ", i10), new Object[0]);
            iArr = null;
        }
        Size[] sizeArrC = C0996g.c(iArr);
        if (sizeArrC == null || sizeArrC.length < 3) {
            if (sizeArrC == null) {
                Locale locale = Locale.ENGLISH;
                strI = "got null slave optimal size";
            } else {
                Locale locale2 = Locale.ENGLISH;
                strI = C0644w3.i("got invalid slave optimal size with length = ", sizeArrC.length);
            }
            Log.w("CameraCapabilities", strI, new Object[0]);
        } else {
            sizeE0 = C0996g.E0(str, sizeArrC);
            if (sizeE0 == null) {
                Log.d("CameraCapabilities", "not supported slave size in portrait, ratio ".concat(str), new Object[0]);
            }
        }
        return sizeE0;
    }

    public static boolean J0(C0996g c0996g) {
        Integer num;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7060A4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21027e3;
            if (c0996g.B0(j10.b())) {
                num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                Log.d("CameraCapabilities", A.W.e("isDisableRtStreamForHDRRequired : ", num), new Object[0]);
            } else {
                num = null;
            }
            c0996g.f7060A4 = Boolean.valueOf((num == null || num.intValue() == 0) ? false : true);
        }
        return c0996g.f7060A4.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportCvLens", type = 2)
    public static boolean J1() {
        int iL = F3.f.T().l();
        if (iL <= 0) {
            iL = F3.f.T().x();
        }
        C0996g c0996gO = F3.f.T().O(iL);
        return c0996gO != null && c0996gO.s().byteValue() > 0;
    }

    public static boolean J2(C0996g c0996g) {
        boolean z4 = false;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.w5 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20979U3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                if (num != null) {
                    Log.d("CameraCapabilities", V1.A.b(num.intValue() >> 16, new StringBuilder("isSupportSdsrForceOn : value =")), new Object[0]);
                }
                if (num != null && ((num.intValue() >> 16) & 255) != 0) {
                    z4 = true;
                }
                c0996g.w5 = Boolean.valueOf(z4);
            } else {
                c0996g.w5 = Boolean.FALSE;
            }
        }
        return c0996g.w5.booleanValue();
    }

    public static boolean J3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7412w3 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21075n1;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7412w3 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7412w3 = Boolean.FALSE;
            }
        }
        return c0996g.f7412w3.booleanValue();
    }

    public static Size K(C0996g c0996g) {
        if (c0996g == null) {
            return null;
        }
        if (c0996g.f7435z6 == null) {
            if (c0996g.f7428y6 == null) {
                d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21037g3;
                if (c0996g.B0(j10.b())) {
                    int[] iArr = (int[]) d6.K.g(c0996g.d, j10, 47806);
                    if (iArr == null || iArr.length < 2) {
                        c0996g.f7428y6 = new int[0];
                    } else {
                        c0996g.f7428y6 = iArr;
                    }
                } else {
                    c0996g.f7428y6 = new int[0];
                }
            }
            int[] iArr2 = c0996g.f7428y6;
            if (iArr2.length < 2) {
                c0996g.f7435z6 = null;
            } else {
                c0996g.f7435z6 = new Size(iArr2[0], iArr2[1]);
            }
        }
        return c0996g.f7435z6;
    }

    public static boolean K0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7264c4 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20983V2;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7264c4 = Byte.valueOf(b == null ? (byte) 0 : b.byteValue());
            } else {
                c0996g.f7264c4 = (byte) 0;
            }
        }
        return c0996g.f7264c4.byteValue() != 0;
    }

    public static boolean K1(C0996g c0996g) {
        boolean z4 = false;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7384s5 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20970S3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                if (num != null && (num.intValue() & 1) != 0) {
                    z4 = true;
                }
                c0996g.f7384s5 = Boolean.valueOf(z4);
            } else {
                c0996g.f7384s5 = Boolean.FALSE;
            }
        }
        return c0996g.f7384s5.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSixFocalLengthForStreet", type = 2)
    public static boolean K2() {
        return L2(F3.f.T().O(F3.f.T().g()));
    }

    public static boolean K3(int i10, int i11, C0996g c0996g) {
        if (c0996g == null || !c0996g.j0(i10)) {
            return false;
        }
        Integer[] numArrT = c0996g.t();
        if (numArrT.length <= 0 || numArrT.length % 2 != 0) {
            return false;
        }
        for (int i12 = 0; i12 < numArrT.length; i12 += 2) {
            if (numArrT[i12].intValue() == i10 && numArrT[i12 + 1].intValue() == i11) {
                return true;
            }
        }
        return false;
    }

    public static float L(C0996g c0996g) {
        if (c0996g.f7269d3 == null) {
            d6.J<CameraCharacteristics.Key<Float>> j10 = C2215h.f21116u1;
            if (c0996g.B0(j10.b())) {
                Float f10 = (Float) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7269d3 = Float.valueOf(f10 != null ? f10.floatValue() : -1.0f);
            } else {
                c0996g.f7269d3 = Float.valueOf(-1.0f);
            }
        }
        return c0996g.f7269d3.floatValue();
    }

    public static boolean L0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7107G3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.x2;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                Log.d("CameraCapabilities", A.W.e("isEISNeedReopenCamera is ", num), new Object[0]);
                c0996g.f7107G3 = Boolean.valueOf(num != null && num.intValue() == 1);
            } else {
                Log.d("CameraCapabilities", "isEISNeedReopenCamera not defined", new Object[0]);
                c0996g.f7107G3 = Boolean.FALSE;
            }
        }
        return c0996g.f7107G3.booleanValue();
    }

    public static boolean L1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7183Q5 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21082o2;
            if (c0996g.B0(j10.b()) && c0996g.B0(d6.s.f21358g1.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7183Q5 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7183Q5 = Boolean.FALSE;
            }
            Log.d("CameraCapabilities", String.format(Locale.ENGLISH, "isSupportEdgeWideLDC: %b", c0996g.f7183Q5), new Object[0]);
        }
        return c0996g.f7183Q5.booleanValue();
    }

    public static boolean L2(C0996g c0996g) {
        if (c0996g != null && (c0996g.R() & 16) != 0 && (c0996g.R() & 32) == 0) {
            return true;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.W();
        return false;
    }

    public static boolean L3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.e4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20993X2;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                Log.i("CameraCapabilities", A.W.e("MFNR_ALGO: ", num), new Object[0]);
                c0996g.e4 = Boolean.valueOf((num == null || (num.intValue() & 1) == 0) ? false : true);
            } else {
                Log.i("CameraCapabilities", "MFNR_ALGO: MFNR_ALGO_SUPPORTED_MODULE not defined", new Object[0]);
                c0996g.e4 = Boolean.FALSE;
            }
        }
        return c0996g.e4.booleanValue();
    }

    public static Size M(C0996g c0996g, float f10, int i10) {
        Size size;
        int[] iArrK = c0996g.K();
        if (iArrK == null || iArrK.length == 0) {
            return null;
        }
        int length = iArrK.length;
        if (length % 7 != 0) {
            return null;
        }
        Size[] sizeArr = new Size[3];
        int i11 = 0;
        int i12 = 0;
        while (i11 < length - 1) {
            if (i11 % 7 == 0) {
                i11 = iArrK[i11] != i10 ? i11 + 7 : i11 + 1;
            } else {
                sizeArr[i12] = new Size(iArrK[i11], iArrK[i11 + 1]);
                i11 += 2;
                i12++;
            }
        }
        if (i12 == 0) {
            Locale locale = Locale.ENGLISH;
            Log.w("CameraCapabilities", "got invalid reduce preview size with length = 3", new Object[0]);
            return null;
        }
        for (int i13 = 0; i13 < 3; i13++) {
            size = sizeArr[i13];
            int width = size.getWidth();
            int height = size.getHeight();
            float fMax = Math.max(width, height) / Math.min(width, height);
            if (f10 == 1.0f) {
                break;
            }
            if (Math.abs(f10 - C2973a.a(fMax)) < 0.02d) {
                break;
            }
        }
        size = null;
        if (size != null) {
            return new Size(size.getWidth(), size.getHeight());
        }
        Log.d("CameraCapabilities", A.S.e(f10, "not supported reduce preview size , ratio "), new Object[0]);
        return null;
    }

    public static boolean M0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7274e1 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20909G;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                Log.d("CameraCapabilities", "isEISPreviewSupported: " + b, new Object[0]);
                c0996g.f7274e1 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7274e1 = Boolean.FALSE;
            }
        }
        return c0996g.f7274e1.booleanValue();
    }

    public static boolean M1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7074C2 == null) {
            if (c0996g.B0(C2215h.f21123v3.b())) {
                c0996g.f7074C2 = Boolean.valueOf(X.a.f9945h.length > 2);
            } else {
                c0996g.f7074C2 = Boolean.FALSE;
            }
        }
        return c0996g.f7074C2.booleanValue();
    }

    public static boolean M2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7160N5 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21096q4;
            Boolean bool = c0996g.B0(j10.b()) ? (Boolean) d6.K.g(c0996g.d, j10, 47806) : null;
            c0996g.f7160N5 = Boolean.valueOf(bool != null && bool.booleanValue());
        }
        return c0996g.f7160N5.booleanValue();
    }

    public static void M3(int i10, C0996g c0996g) {
        if (c0996g != null) {
            StringBuilder sbG = Mf.f.g(i10, "setOperatingMode mode = ", ", mOperatingMode = ");
            sbG.append(c0996g.b);
            Log.d("CameraCapabilities", sbG.toString(), new Object[0]);
            if (i10 != c0996g.b) {
                c0996g.f7063B = null;
            }
            c0996g.b = i10;
            c0996g.f7245a = true;
        }
    }

    public static long N(C0996g c0996g) {
        if ((c0996g.M() & 983040) != 0) {
            return ((c0996g.M() & 983040) >> 16) * ((long) c0996g.L());
        }
        return 0L;
    }

    public static boolean N0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7410w1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20971T;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7410w1 = Boolean.valueOf((num == null || num.intValue() == -1) ? false : true);
            } else {
                c0996g.f7410w1 = Boolean.TRUE;
            }
        }
        return c0996g.f7410w1.booleanValue();
    }

    public static boolean N1(C0996g c0996g) {
        if (c0996g.f7227X0 == null) {
            c0996g.f7227X0 = Boolean.valueOf(c0996g.B0(d6.s.f21251K0.b()) && c0996g.m() == 4);
        }
        return c0996g.f7227X0.booleanValue();
    }

    public static boolean N2(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21371i3.b());
    }

    public static boolean N3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7203T2 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21053j1;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7203T2 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                Log.e("CameraCapabilities", "ai beauty support tag not defined!", new Object[0]);
                c0996g.f7203T2 = Boolean.FALSE;
            }
            if (!c0996g.B0(d6.s.f21332b0.b())) {
                Log.e("CameraCapabilities", "ai beauty enable tag not defined!", new Object[0]);
                c0996g.f7203T2 = Boolean.FALSE;
            }
            if (!c0996g.B0(d6.s.f21337c0.b())) {
                Log.e("CameraCapabilities", "ai beauty mode tag not defined!", new Object[0]);
                c0996g.f7203T2 = Boolean.FALSE;
            }
        }
        return c0996g.f7203T2.booleanValue();
    }

    public static long O(C0996g c0996g) {
        if ((c0996g.M() & 251658240) != 0) {
            return ((c0996g.M() & 251658240) >> 24) * ((long) c0996g.L());
        }
        return 0L;
    }

    public static boolean O0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7204T3 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20944N2;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7204T3 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7204T3 = Boolean.FALSE;
            }
        }
        return c0996g.f7204T3.booleanValue();
    }

    public static boolean O1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7284f5 == null) {
            c0996g.f7284f5 = Boolean.valueOf((c0996g.d() & 1) != 0);
        }
        return c0996g.f7284f5.booleanValue();
    }

    public static boolean O2(C0996g c0996g) {
        boolean z4 = false;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7399u5 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20975T3;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                if (b != null && b.byteValue() == 1) {
                    z4 = true;
                }
                c0996g.f7399u5 = Boolean.valueOf(z4);
            } else {
                c0996g.f7399u5 = Boolean.FALSE;
            }
        }
        return c0996g.f7399u5.booleanValue();
    }

    @Deprecated
    public static boolean O3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7305i3 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20968S1;
            Byte b = c0996g.B0(j10.b()) ? (Byte) d6.K.g(c0996g.d, j10, 47806) : null;
            c0996g.f7305i3 = Integer.valueOf(b == null ? 0 : b.intValue());
        }
        return c0996g.f7305i3.intValue() >= 1;
    }

    public static long P(C0996g c0996g) {
        if ((c0996g.M() & 16492674416640L) != 0) {
            return ((c0996g.M() & 16492674416640L) >> 40) * ((long) c0996g.L());
        }
        return 0L;
    }

    public static boolean P0(C0996g c0996g) {
        return c0996g != null && c0996g.w() == 1;
    }

    public static boolean P1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.Y4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20903E3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.Y4 = Boolean.valueOf(num != null && num.intValue() == 1);
            } else {
                Log.d("CameraCapabilities", "FAST_MOTION_FOCUS_DRIFT_COMPENSATION：   FAST_MOTION_FOCUS_DRIFT_COMPENSATION is null", new Object[0]);
                c0996g.Y4 = Boolean.FALSE;
            }
        }
        return c0996g.Y4.booleanValue();
    }

    public static boolean P2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7084D4 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21032f3;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7084D4 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7084D4 = Boolean.FALSE;
            }
        }
        return c0996g.f7084D4.booleanValue();
    }

    public static ArrayList P3(C0996g c0996g) {
        if (c0996g.f7102F6 == null) {
            c0996g.f7102F6 = new ArrayList();
            Float[] fArrR = c0996g.r();
            if (fArrR.length > 2) {
                for (int i10 = 0; i10 < fArrR.length; i10 += 3) {
                    ArrayList arrayList = c0996g.f7102F6;
                    Float f10 = fArrR[i10];
                    arrayList.add(Integer.valueOf(f10 != null ? f10.intValue() : 0));
                }
            }
        }
        return c0996g.f7102F6;
    }

    public static String Q(C0996g c0996g) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int[] iArrX0 = c3593b.e.x0();
        C0491 c0491 = c3593b.e;
        if (c0996g != null && iArrX0.length > 0) {
            int iQ = c0996g.q();
            boolean zContains = ((List) Arrays.stream(iArrX0).boxed().collect(Collectors.toList())).contains(Integer.valueOf(iQ));
            if (zContains && iQ == 0) {
                return c0491.w0();
            }
            if (zContains && iQ == 21) {
                return c0491.z0();
            }
            if (zContains && iQ == 20) {
                return c0491.v0();
            }
            if (zContains && iQ == 23) {
                return c0491.y0();
            }
        }
        return c0491.w0();
    }

    public static boolean Q0(C0996g c0996g) {
        return c0996g != null && c0996g.l0();
    }

    public static boolean Q1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7193S == null) {
            c0996g.f7193S = Boolean.FALSE;
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20962R0;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7193S = Boolean.valueOf(bool != null && bool.booleanValue());
            }
        }
        return c0996g.f7193S.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperViewfinderForStreet", type = 2)
    public static boolean Q2() {
        return R2(F3.f.T().O(F3.f.T().g()));
    }

    public static ArrayList Q3(C0996g c0996g) {
        if (c0996g == null) {
            return new ArrayList();
        }
        if (c0996g.f7294h0 == null) {
            c0996g.f7294h0 = c0996g.G0(C2215h.f21097r);
        }
        return c0996g.f7294h0;
    }

    public static int R(C0996g c0996g) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        String strQ = Q(c0996g);
        c3593b.getClass();
        if (!TextUtils.isEmpty(strQ)) {
            char cCharAt = strQ.charAt(0);
            if (Character.isDigit(cCharAt)) {
                return Integer.parseInt(String.valueOf(cCharAt));
            }
        }
        return -1;
    }

    public static boolean R0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7055A == null) {
            Boolean bool = (Boolean) c0996g.d.get(CameraCharacteristics.FLASH_INFO_AVAILABLE);
            c0996g.f7055A = Boolean.valueOf(bool != null && bool.booleanValue());
        }
        return c0996g.f7055A.booleanValue();
    }

    public static boolean R1(C0996g c0996g) {
        return c0996g != null && c0996g.B0(C2215h.f21097r.b());
    }

    public static boolean R2(C0996g c0996g) {
        return (c0996g == null || (c0996g.R() & 4) == 0) ? false : true;
    }

    public static boolean R3(C0996g c0996g) {
        return c0996g != null && c0996g.F0();
    }

    public static float S(C0996g c0996g) {
        if (c0996g == null) {
            return 15.0f;
        }
        if (c0996g.f7077C5 == null) {
            d6.J<CameraCharacteristics.Key<Float>> j10 = C2215h.f20996Y0;
            if (c0996g.B0(j10.b())) {
                Float f10 = (Float) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7077C5 = Float.valueOf(f10 != null ? f10.floatValue() : 15.0f);
            } else {
                c0996g.f7077C5 = Float.valueOf(15.0f);
            }
        }
        return c0996g.f7077C5.floatValue();
    }

    public static boolean S0(C0996g c0996g) {
        if (c0996g != null) {
            int iB = c0996g.B() >> 8;
            if ((c0996g.B() & 1) != 0 && (iB & 1) != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean S1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7367q4 == null) {
            c0996g.f7367q4 = Boolean.valueOf(c0996g.B0(d6.s.f21234G2.b()) && c0996g.B0(d6.s.f21229F2.b()));
        }
        return c0996g.f7367q4.booleanValue();
    }

    public static boolean S2(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.I.f20859x0.b());
    }

    public static boolean S3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7388t2 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21026e1;
            if (c0996g.B0(j10.b()) && c0996g.B0(d6.s.f21312X.b()) && c0996g.B0(d6.I.f20792f1.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7388t2 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7388t2 = Boolean.FALSE;
            }
        }
        return c0996g.f7388t2.booleanValue();
    }

    public static int T() {
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP != null) {
            if (c0996gP.f7356p1 == null) {
                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20923J;
                Integer num = c0996gP.B0(j10.b()) ? (Integer) d6.K.g(c0996gP.d, j10, d6.K.f20871a) : null;
                Log.d("CameraCapabilities", A.W.e("Screen light brightness: ", num), new Object[0]);
                c0996gP.f7356p1 = Integer.valueOf(num != null ? num.intValue() : -1);
            }
            iIntValue = c0996gP.f7356p1.intValue();
        }
        return iIntValue <= 0 ? Wb.f.e("camera_screen_light_brightness", C3593b.C0436b.f29857a.e.B5()) : iIntValue;
    }

    public static boolean T0(C0996g c0996g) {
        int[] outputFormats;
        if (c0996g != null) {
            if (c0996g.f7255b2 == null) {
                StreamConfigurationMap streamConfigurationMapP = c0996g.P();
                if (streamConfigurationMapP == null || (outputFormats = streamConfigurationMapP.getOutputFormats()) == null || outputFormats.length == 0) {
                    c0996g.f7255b2 = Boolean.FALSE;
                } else {
                    c0996g.f7255b2 = Boolean.valueOf(Arrays.stream(outputFormats).anyMatch(new C0992e(0)));
                }
            }
            if (c0996g.f7255b2.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean T1() {
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null) {
            return false;
        }
        if (c0996gP.f7375r4 == null) {
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f20928K;
            if (c0996gP.B0(j10.b())) {
                int[] iArr = (int[]) d6.K.g(c0996gP.d, j10, 47806);
                c0996gP.f7375r4 = Boolean.valueOf(iArr != null && Arrays.stream(iArr).sum() > 0);
            } else {
                c0996gP.f7375r4 = Boolean.FALSE;
            }
        }
        return c0996gP.f7375r4.booleanValue();
    }

    public static boolean T2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7136K1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21044h4;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7136K1 = Boolean.valueOf((num == null || (num.intValue() & 2) == 0) ? false : true);
            } else {
                c0996g.f7136K1 = Boolean.FALSE;
            }
        }
        return c0996g.f7136K1.booleanValue();
    }

    public static boolean T3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7222W2 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21081o1;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7222W2 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7222W2 = Boolean.FALSE;
            }
        }
        return c0996g.f7222W2.booleanValue();
    }

    public static int U(C0996g c0996g) {
        if (c0996g.f7370r == null) {
            Integer num = (Integer) c0996g.d.get(CameraCharacteristics.SENSOR_ORIENTATION);
            if (num == null) {
                return 0;
            }
            c0996g.f7370r = num;
        }
        return c0996g.f7370r.intValue();
    }

    public static boolean U0(C0996g c0996g) {
        return c0996g != null && c0996g.m0(C2217j.f21149C.b());
    }

    public static boolean U1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7104G0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21076n2;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7104G0 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7104G0 = Boolean.valueOf(c0996g.B0(d6.s.f21390m.b()));
            }
        }
        return c0996g.f7104G0.booleanValue();
    }

    public static boolean U2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.I1 == null) {
            c0996g.I1 = Boolean.valueOf(c0996g.v0() && c0996g.m0(C2217j.f21162Q.b()));
        }
        return c0996g.I1.booleanValue();
    }

    public static boolean U3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.v2 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21036g1;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 57005);
                c0996g.v2 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.v2 = Boolean.FALSE;
            }
        }
        return c0996g.v2.booleanValue();
    }

    public static int V(C0996g c0996g) {
        Integer num;
        if (c0996g == null) {
            return 1;
        }
        if (c0996g.f7306i4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20963R1;
            if (!c0996g.B0(j10.b()) || (num = (Integer) d6.K.g(c0996g.d, j10, 47806)) == null) {
                c0996g.f7306i4 = 1;
            } else {
                c0996g.f7306i4 = num;
            }
        }
        return c0996g.f7306i4.intValue();
    }

    public static boolean V0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7248a2 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20920I0;
            Byte b = c0996g.B0(j10.b()) ? (Byte) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
            c0996g.f7248a2 = Boolean.valueOf(b != null && b.byteValue() == 1);
        }
        return c0996g.f7248a2.booleanValue();
    }

    public static boolean V1(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21209B2.b());
    }

    public static boolean V2(C0996g c0996g) {
        return c0996g != null && c0996g.v0();
    }

    public static boolean V3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7142L1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21044h4;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7142L1 = Boolean.valueOf((num == null || (num.intValue() & 8) == 0) ? false : true);
            } else {
                c0996g.f7142L1 = Boolean.FALSE;
            }
        }
        return c0996g.f7142L1.booleanValue();
    }

    public static float W(C0996g c0996g) {
        if (c0996g == null) {
            return 0.0f;
        }
        if (c0996g.f7243Z4 == null) {
            d6.J<CameraCharacteristics.Key<Float>> j10 = C2215h.f20908F3;
            if (c0996g.B0(j10.b())) {
                Float f10 = (Float) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7243Z4 = Float.valueOf(f10 != null ? f10.floatValue() : 0.0f);
            } else {
                Log.d("CameraCapabilities", "SLOW_MOTION_MAX_ZOOM_RATIO：   SLOW_MOTION_MAX_ZOOM_RATIO is null", new Object[0]);
                c0996g.f7243Z4 = Float.valueOf(0.0f);
            }
        }
        return c0996g.f7243Z4.floatValue();
    }

    public static boolean W0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7372r1 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20941N;
            Byte b = c0996g.B0(j10.b()) ? (Byte) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
            Log.d("CameraCapabilities", "isMfnrMacroZoomSupported: " + b, new Object[0]);
            c0996g.f7372r1 = Boolean.valueOf(b != null && b.byteValue() == 1);
        }
        return c0996g.f7372r1.booleanValue();
    }

    public static boolean W1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7365q2 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21098r0;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7365q2 = Boolean.valueOf(num != null && num.intValue() == 1 && c0996g.B0(d6.s.f21379k.b()));
            } else {
                c0996g.f7365q2 = Boolean.FALSE;
            }
        }
        return c0996g.f7365q2.booleanValue();
    }

    public static boolean W2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7062A6 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21077n3;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7062A6 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7062A6 = Boolean.FALSE;
            }
        }
        return c0996g.f7062A6.booleanValue();
    }

    public static int X(C0996g c0996g) {
        if (c0996g.f7404v3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21071m2;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7404v3 = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                c0996g.f7404v3 = 0;
            }
        }
        return c0996g.f7404v3.intValue();
    }

    public static boolean X0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7303i1 == null) {
            c0996g.f7303i1 = Boolean.valueOf((c0996g.B() & 4) != 0);
        }
        return c0996g.f7303i1.booleanValue();
    }

    public static boolean X1(C0996g c0996g) {
        if (c0996g == null || !c0996g.B0(d6.I.f20765X.b())) {
            boolean z4 = C3593b.f29847h;
            if (!C3593b.C0436b.f29857a.e.t1()) {
                return false;
            }
        }
        return true;
    }

    public static boolean X2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7112H0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21063l;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7112H0 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7112H0 = Boolean.FALSE;
            }
        }
        return c0996g.f7112H0.booleanValue();
    }

    public static Range<Float> Y(C0996g c0996g) {
        if (c0996g.f7342n2 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21086p0;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                if (num == null || num.intValue() == 0) {
                    Log.d("CameraCapabilities", "getSupportMotionCaptureForceOnRange support is null", new Object[0]);
                    c0996g.f7342n2 = null;
                } else {
                    c0996g.f7342n2 = new Range<>(Float.valueOf((num.intValue() & 255) / 10.0f), Float.valueOf(((num.intValue() >> 8) & 65535) / 10.0f));
                }
            } else {
                Log.d("CameraCapabilities", "XIAOMI_AISHUTTER_SUPPORTED_RANGE support is null", new Object[0]);
                c0996g.f7342n2 = null;
            }
        }
        return c0996g.f7342n2;
    }

    public static boolean Y0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7311j1 == null) {
            c0996g.f7311j1 = Boolean.valueOf((c0996g.B() & 8) != 0);
        }
        return c0996g.f7311j1.booleanValue();
    }

    public static boolean Y1(int i10, C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7078C6 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20922I3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7078C6 = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                LogC.v("CameraCapabilities", "SUPPORT_IDCG NOT DEFINED!", new Object[0]);
                c0996g.f7078C6 = 0;
            }
        }
        Integer num2 = c0996g.f7078C6;
        boolean z4 = i10 == 162 ? (num2.intValue() & 2) != 0 : !(i10 == 163 ? (num2.intValue() & 1) == 0 : i10 == 180 ? (num2.intValue() & 8) == 0 : i10 != 186 || (num2.intValue() & 4) == 0);
        LogC.v("CameraCapabilities", A.O.b("SUPPORT_IDCG, isSupportIDCG: ", z4), new Object[0]);
        return z4;
    }

    public static boolean Y2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7120I0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21068m;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7120I0 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7120I0 = Boolean.FALSE;
            }
        }
        return c0996g.f7120I0.booleanValue();
    }

    public static ArrayList Z(C0996g c0996g) {
        Integer num;
        if (c0996g.f7287g0 == null) {
            c0996g.f7287g0 = new ArrayList();
            d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21091q;
            if (c0996g.B0(j10.b())) {
                int i10 = d6.K.f20871a;
                CameraCharacteristics cameraCharacteristics = c0996g.d;
                int[] iArr = (int[]) d6.K.g(cameraCharacteristics, j10, i10);
                d6.J<CameraCharacteristics.Key<Integer>> j11 = C2215h.f21103s;
                int iIntValue = 3;
                if (c0996g.B0(j11.b()) && (num = (Integer) d6.K.g(cameraCharacteristics, j11, i10)) != null) {
                    iIntValue = num.intValue();
                }
                if (iArr != null) {
                    if (iArr.length == 0) {
                        throw new IllegalArgumentException("empty buffer");
                    }
                    if (iArr.length % iIntValue > 0) {
                        throw new IllegalArgumentException("invalid buffer length " + iArr.length);
                    }
                    int length = iArr.length / iIntValue;
                    ArrayList arrayList = new ArrayList(length);
                    int i11 = 0;
                    for (int i12 = 0; i12 < length; i12++) {
                        int i13 = iIntValue * i11;
                        int i14 = iArr[i13];
                        int i15 = iArr[i13 + 1];
                        int i16 = iArr[i13 + 2];
                        if (i14 > 0 && i15 > 0) {
                            arrayList.add(new H0(i14, i15, i16));
                        }
                        i11++;
                    }
                    c0996g.f7287g0 = arrayList;
                }
            }
        }
        return c0996g.f7287g0;
    }

    public static boolean Z0(C0996g c0996g) {
        return (c0996g == null || (c0996g.B() & 32) == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean Z1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.K3 == null) {
            if (C3594c.f29863i) {
                d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20897D2;
                if (c0996g.B0(j10.b())) {
                    Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                    c0996g.K3 = Boolean.valueOf(num != null && num.intValue() == 1);
                } else {
                    c0996g.K3 = Boolean.FALSE;
                }
            }
        }
        return c0996g.K3.booleanValue();
    }

    public static boolean Z2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7215V2 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21070m1;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7215V2 = Boolean.valueOf(num != null && num.intValue() == 1);
            } else {
                c0996g.f7215V2 = Boolean.FALSE;
            }
        }
        return c0996g.f7215V2.booleanValue();
    }

    public static boolean a(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7315j5 == null) {
            c0996g.f7315j5 = Boolean.valueOf((c0996g.d() & 16) != 0);
        }
        return c0996g.f7315j5.booleanValue();
    }

    public static ArrayList a0(C0996g c0996g) {
        if (c0996g.f7143L2 == null) {
            boolean zK0 = c0996g.k0();
            CameraCharacteristics cameraCharacteristics = c0996g.d;
            if (zK0) {
                Size[] sizeArr = (Size[]) d6.K.g(cameraCharacteristics, C2215h.f21011b1, 57005);
                Log.d("CameraCapabilities", "getSupportedFakeSatJpegSizes: " + Arrays.toString(sizeArr), new Object[0]);
                c0996g.f7143L2 = C0996g.b(sizeArr);
            } else if (c0996g.l0()) {
                e6.g[] gVarArrA = e6.g.a(cameraCharacteristics);
                Log.d("CameraCapabilities", "getSupportedFakeSatJpegSizes: " + Arrays.toString(gVarArrA), new Object[0]);
                if (gVarArrA != null) {
                    ArrayList arrayList = new ArrayList();
                    for (e6.g gVar : gVarArrA) {
                        if (gVar != null && gVar.f21617c == 3) {
                            arrayList.add(new Size(gVar.d, gVar.e));
                        }
                    }
                    c0996g.f7143L2 = arrayList;
                } else {
                    c0996g.f7143L2 = null;
                }
            } else {
                c0996g.f7143L2 = null;
            }
        }
        return c0996g.f7143L2;
    }

    public static boolean a1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7295h1 == null) {
            c0996g.f7295h1 = Boolean.valueOf((c0996g.B() & 2) != 0);
        }
        return c0996g.f7295h1.booleanValue();
    }

    public static boolean a2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7176P6 == null) {
            Integer num = (Integer) d6.K.g(c0996g.d, C2215h.f21119u4, 57005);
            c0996g.f7176P6 = Boolean.valueOf(num != null && num.intValue() == 1);
        }
        return c0996g.f7176P6.booleanValue();
    }

    public static boolean a3(C0996g c0996g) {
        boolean z4 = false;
        if (c0996g == null) {
            return false;
        }
        int iW = c0996g.w();
        CameraCharacteristics cameraCharacteristics = c0996g.d;
        if (iW == 0) {
            if (c0996g.f7135K0 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21034g;
                if (c0996g.B0(j10.b())) {
                    Boolean bool = (Boolean) d6.K.g(cameraCharacteristics, j10, d6.K.f20871a);
                    if (bool != null && bool.booleanValue()) {
                        z4 = true;
                    }
                    c0996g.f7135K0 = Boolean.valueOf(z4);
                } else {
                    c0996g.f7135K0 = Boolean.FALSE;
                }
            }
            return c0996g.f7135K0.booleanValue();
        }
        if (c0996g.f7141L0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j11 = C2215h.f21028f;
            if (c0996g.B0(j11.b())) {
                Boolean bool2 = (Boolean) d6.K.g(cameraCharacteristics, j11, d6.K.f20871a);
                if (bool2 != null && bool2.booleanValue()) {
                    z4 = true;
                }
                c0996g.f7141L0 = Boolean.valueOf(z4);
            } else {
                c0996g.f7141L0 = Boolean.FALSE;
            }
        }
        return c0996g.f7141L0.booleanValue();
    }

    public static boolean b(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7189R3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20921I2;
            Integer num = c0996g.B0(j10.b()) ? (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
            c0996g.f7189R3 = Boolean.valueOf(num != null && num.intValue() == 2);
        }
        return c0996g.f7189R3.booleanValue();
    }

    public static ArrayList b0(C0996g c0996g) {
        if (c0996g.f7137K2 == null) {
            boolean zK0 = c0996g.k0();
            CameraCharacteristics cameraCharacteristics = c0996g.d;
            if (zK0) {
                Size[] sizeArr = (Size[]) d6.K.g(cameraCharacteristics, C2215h.f21006a1, 57005);
                Log.d("CameraCapabilities", "getSupportedFakeSatYuvSizes: " + Arrays.toString(sizeArr), new Object[0]);
                c0996g.f7137K2 = C0996g.b(sizeArr);
            } else if (c0996g.l0()) {
                e6.g[] gVarArrA = e6.g.a(cameraCharacteristics);
                Log.d("CameraCapabilities", "getSupportedFakeSatYuvSizes: " + Arrays.toString(gVarArrA), new Object[0]);
                ArrayList arrayList = new ArrayList();
                for (e6.g gVar : gVarArrA) {
                    if (gVar != null && gVar.f21617c == 2) {
                        arrayList.add(new Size(gVar.d, gVar.e));
                    }
                }
                c0996g.f7137K2 = arrayList;
            } else {
                c0996g.f7137K2 = null;
            }
        }
        return c0996g.f7137K2;
    }

    public static boolean b1(C0996g c0996g) {
        return c0996g != null && (c0996g.B0(d6.I.f20842s1.b()) || c0996g.B0(d6.I.t1.b()));
    }

    public static boolean b2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7240Z1 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20915H0;
            Boolean bool = c0996g.B0(j10.b()) ? (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
            c0996g.f7240Z1 = Boolean.valueOf(bool != null && bool.booleanValue());
        }
        return c0996g.f7240Z1.booleanValue();
    }

    public static boolean b3(C0996g c0996g) {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.J4() && a3(c0996g);
    }

    public static boolean c(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7181Q3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20921I2;
            Integer num = c0996g.B0(j10.b()) ? (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
            Log.d("CameraCapabilities", A.W.e("disableRtStreamForSrRequired : ", num), new Object[0]);
            c0996g.f7181Q3 = Boolean.valueOf((num == null || num.intValue() == 0) ? false : true);
        }
        return c0996g.f7181Q3.booleanValue();
    }

    public static int c0(C0996g c0996g) {
        if (c0996g.f7297h3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20948O1;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7297h3 = Integer.valueOf(num != null ? num.intValue() : -1);
            } else {
                c0996g.f7297h3 = -1;
            }
        }
        return c0996g.f7297h3.intValue();
    }

    public static boolean c1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7288g1 == null) {
            c0996g.f7288g1 = Boolean.valueOf((c0996g.B() & 1) != 0);
        }
        return c0996g.f7288g1.booleanValue();
    }

    public static boolean c2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7337m5 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20940M3;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7337m5 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7337m5 = Boolean.FALSE;
            }
        }
        return c0996g.f7337m5.booleanValue();
    }

    public static boolean c3(C0996g c0996g) {
        return c0996g != null && c0996g.y0();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Rect d(final C0996g c0996g) {
        if (c0996g == null) {
            return null;
        }
        if (c0996g.f7063B == null) {
            if (c0996g.f7347o0 == null) {
                c0996g.f7347o0 = Boolean.valueOf(c0996g.T().length > 0);
            }
            boolean zBooleanValue = c0996g.f7347o0.booleanValue();
            CameraCharacteristics cameraCharacteristics = c0996g.d;
            if (zBooleanValue && Arrays.stream(c0996g.T()).anyMatch(new IntPredicate() { // from class: P5.f
                @Override // java.util.function.IntPredicate
                public final boolean test(int i10) {
                    return i10 == c0996g.C();
                }
            })) {
                d6.J<CameraCharacteristics.Key<Rect>> j10 = C2215h.f20879A;
                if (c0996g.B0(j10.b())) {
                    c0996g.f7063B = (Rect) d6.K.g(cameraCharacteristics, j10, d6.K.f20871a);
                }
            } else if (c0996g.z0()) {
                d6.J<CameraCharacteristics.Key<Rect>> j11 = C2215h.f21136y;
                if (c0996g.B0(j11.b())) {
                    c0996g.f7063B = (Rect) d6.K.g(cameraCharacteristics, j11, d6.K.f20871a);
                } else if (c0996g.t0()) {
                    d6.J<CameraCharacteristics.Key<Rect>> j12 = C2215h.f20879A;
                    if (c0996g.B0(j12.b())) {
                        c0996g.f7063B = (Rect) d6.K.g(cameraCharacteristics, j12, d6.K.f20871a);
                    } else {
                        c0996g.f7063B = (Rect) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE);
                    }
                }
            }
        }
        return c0996g.f7063B;
    }

    public static ArrayList<String> d0(C0996g c0996g) {
        ArrayList<String> arrayList = new ArrayList<>();
        if (c0996g == null) {
            Log.w("CameraCapabilitiesUtil", "getSupportedHfrSettings: CameraCapabilities is null!!!", new Object[0]);
            return arrayList;
        }
        for (Size size : c0996g.a0()) {
            if (size.getWidth() == 1920 || size.getWidth() == 1280 || size.getWidth() == 3840) {
                for (Range<Integer> range : c0996g.Z(size)) {
                    String str = String.format(Locale.ENGLISH, "%dx%d:%d", Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()), range.getUpper());
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        return arrayList;
    }

    public static boolean d1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7229X2 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21087p1;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7229X2 = Boolean.valueOf(b != null && b.byteValue() == 7);
            } else {
                c0996g.f7229X2 = Boolean.FALSE;
            }
        }
        return c0996g.f7229X2.booleanValue();
    }

    public static boolean d2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7109G5 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21067l4;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7109G5 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7109G5 = Boolean.FALSE;
            }
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.x0()) {
            c0996g.f7109G5 = Boolean.FALSE;
        }
        return c0996g.f7109G5.booleanValue();
    }

    public static boolean d3(C0996g c0996g) {
        boolean z4 = false;
        if (c0996g == null) {
            return false;
        }
        int iW = c0996g.w();
        CameraCharacteristics cameraCharacteristics = c0996g.d;
        if (iW == 0) {
            if (c0996g.f7163O0 == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21045i;
                if (c0996g.B0(j10.b())) {
                    Boolean bool = (Boolean) d6.K.g(cameraCharacteristics, j10, d6.K.f20871a);
                    if (bool != null && bool.booleanValue()) {
                        z4 = true;
                    }
                    c0996g.f7163O0 = Boolean.valueOf(z4);
                } else {
                    c0996g.f7163O0 = Boolean.FALSE;
                }
            }
            return c0996g.f7163O0.booleanValue();
        }
        if (c0996g.f7170P0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j11 = C2215h.f21051j;
            if (c0996g.B0(j11.b())) {
                Boolean bool2 = (Boolean) d6.K.g(cameraCharacteristics, j11, d6.K.f20871a);
                if (bool2 != null && bool2.booleanValue()) {
                    z4 = true;
                }
                c0996g.f7170P0 = Boolean.valueOf(z4);
            } else {
                c0996g.f7170P0 = Boolean.FALSE;
            }
        }
        return c0996g.f7170P0.booleanValue();
    }

    public static float[] e(C0996g c0996g) {
        if (c0996g == null) {
            return new float[0];
        }
        if (c0996g.f7071C == null) {
            float[] fArr = (float[]) d6.K.g(c0996g.d, C2215h.f21107s3, 47806);
            c0996g.f7071C = fArr;
            if (fArr == null || fArr.length == 0) {
                if (c0996g.B0(C2215h.f21112t3.b())) {
                    c0996g.f7071C = X.a.f9944g;
                } else {
                    c0996g.f7071C = X.a.f9942c;
                }
            }
        }
        return c0996g.f7071C;
    }

    public static HashMap<Integer, Float> e0(C0996g c0996g) {
        if (c0996g == null) {
            return null;
        }
        Boolean bool = c0996g.f7385s6;
        CameraCharacteristics cameraCharacteristics = c0996g.d;
        if (bool == null) {
            d6.J<CameraCharacteristics.Key<byte[]>> j10 = C2215h.f20959Q2;
            if (c0996g.B0(j10.b())) {
                c0996g.f7385s6 = Boolean.valueOf(((byte[]) d6.K.g(cameraCharacteristics, j10, 57005)) != null);
            } else {
                Log.d("CameraCapabilities", "thresholdZoomValue：   SR_TRIGGER_OPTIMIZATION is null", new Object[0]);
                c0996g.f7385s6 = Boolean.FALSE;
            }
        }
        if (!c0996g.f7385s6.booleanValue()) {
            return null;
        }
        if (c0996g.f7392t6 == null) {
            byte[] bArr = (byte[]) d6.K.g(cameraCharacteristics, C2215h.f20959Q2, 57005);
            HashMap<Integer, Float> map = new HashMap<>(bArr.length / 8);
            int length = bArr.length / 8;
            float[] fArr = new float[length];
            int[] iArr = new int[bArr.length / 8];
            int i10 = 0;
            int i11 = 0;
            while (i10 < bArr.length) {
                iArr[i11] = bArr[i10];
                i10 += 8;
                i11++;
            }
            int i12 = 0;
            int i13 = 4;
            while (i13 < bArr.length) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(bArr.length).order(ByteOrder.LITTLE_ENDIAN);
                byteBufferOrder.put(bArr, i13, 4);
                byteBufferOrder.rewind();
                fArr[i12] = byteBufferOrder.getFloat();
                i13 += 8;
                i12++;
            }
            for (int i14 = 0; i14 < length; i14++) {
                map.put(Integer.valueOf(iArr[i14]), Float.valueOf(fArr[i14]));
            }
            c0996g.f7392t6 = map;
        }
        return c0996g.f7392t6;
    }

    public static boolean e1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.L == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20947O0;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                c0996g.L = Boolean.valueOf(b != null && b.byteValue() == 3);
            } else {
                c0996g.L = Boolean.FALSE;
            }
        }
        return c0996g.L.booleanValue();
    }

    public static boolean e2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7184Q6 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21135x4;
            if (c0996g.B0(j10.b())) {
                c0996g.f7184Q6 = Boolean.valueOf(((Integer) d6.K.g(c0996g.d, j10, 47806)).intValue() == 1);
            } else {
                c0996g.f7184Q6 = Boolean.FALSE;
            }
        }
        return c0996g.f7184Q6.booleanValue();
    }

    public static boolean e3(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21288S.b());
    }

    public static C2260d f(C0996g c0996g) {
        C2260d c2260d;
        if (c0996g.f7166O3 == null) {
            d6.J<CameraCharacteristics.Key<byte[]>> j10 = C2215h.f20892C2;
            if (c0996g.B0(j10.b())) {
                byte[] bArr = (byte[]) d6.K.g(c0996g.d, j10, 47806);
                if (bArr == null) {
                    c2260d = new C2260d();
                } else {
                    try {
                        C2260d c2260d2 = new C2260d();
                        c2260d2.d = 15;
                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
                        boolean z4 = true;
                        if (byteBufferOrder.getInt() != 1) {
                            z4 = false;
                        }
                        c2260d2.f21609a = z4;
                        c2260d2.b = byteBufferOrder.getInt();
                        c2260d2.f21610c = byteBufferOrder.getInt();
                        c2260d2.d = byteBufferOrder.getInt();
                        c2260d = c2260d2;
                    } catch (Exception e) {
                        Log.e("BinningSrData", A.S.h(e, new StringBuilder("Cannot parse binning sr data ! ")), new Object[0]);
                        c2260d = new C2260d();
                    }
                }
                c0996g.f7166O3 = c2260d;
            } else {
                c0996g.f7166O3 = new C2260d();
            }
        }
        return c0996g.f7166O3;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Size f0(int i10, C0996g c0996g) {
        Size size;
        HashMap<Integer, Size> map = c0996g.g2;
        if (map.containsKey(Integer.valueOf(i10))) {
            return map.get(Integer.valueOf(i10));
        }
        d6.J<CameraCharacteristics.Key<int[]>> j10 = i10 == 1 ? C2215h.f21058k0 : C2215h.f21110t0;
        if (c0996g.B0(j10.b())) {
            int[] iArr = (int[]) d6.K.g(c0996g.d, j10, d6.K.f20871a);
            size = (iArr == null || iArr.length < 2 || iArr[0] <= 0 || iArr[1] <= 0) ? null : new Size(iArr[0], iArr[1]);
        }
        if (size == null) {
            Locale locale = Locale.ENGLISH;
            Log.w("CameraCapabilities", C0644w3.i("getTuningBufferSize : size is null when tuningBufferFormat is ", i10), new Object[0]);
        }
        map.put(Integer.valueOf(i10), size);
        return size;
    }

    public static boolean f1(C0996g c0996g) {
        boolean z4 = true;
        if (c0996g == null) {
            return true;
        }
        if (c0996g.f7085D5 == null) {
            Set<String> setF = c0996g.F();
            if (setF != null && !setF.isEmpty()) {
                z4 = false;
            }
            c0996g.f7085D5 = Boolean.valueOf(z4);
        }
        return c0996g.f7085D5.booleanValue();
    }

    public static boolean f2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7067B3 == null) {
            c0996g.f7067B3 = c0996g.G0(C2215h.f21111t2);
        }
        ArrayList arrayList = c0996g.f7067B3;
        return arrayList != null && arrayList.size() > 1;
    }

    public static boolean f3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7257b5 == null) {
            if (c0996g.w() == 0) {
                c0996g.f7257b5 = Boolean.valueOf((c0996g.g0() & 2) != 0);
            } else {
                c0996g.f7257b5 = Boolean.valueOf((c0996g.g0() & 1) != 0);
            }
        }
        return c0996g.f7257b5.booleanValue();
    }

    public static Size g(float f10, C0996g c0996g) {
        String str;
        Size size;
        Size[] sizeArrC = C0996g.c(c0996g.p());
        if (sizeArrC == null || sizeArrC.length < 3) {
            Locale locale = Locale.ENGLISH;
            if (sizeArrC == null) {
                str = "got null bokeh preview size";
            } else {
                str = "got invalid bokeh preview size with length = " + sizeArrC.length;
            }
            Log.w("CameraCapabilities", String.format(locale, str, new Object[0]), new Object[0]);
            return null;
        }
        int length = sizeArrC.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                size = null;
                break;
            }
            size = sizeArrC[i10];
            int width = size.getWidth();
            int height = size.getHeight();
            if (Math.abs(f10 - ((Math.max(width, height) / Math.min(width, height) == 1.0f && y2(c0996g)) ? 1.0f : C2973a.a(r8))) < 0.02d) {
                break;
            }
            i10++;
        }
        if (size != null) {
            return new Size(size.getWidth(), size.getHeight());
        }
        Log.d("CameraCapabilities", A.S.e(f10, "not supported reduce preview size in portrait, ratio "), new Object[0]);
        return null;
    }

    public static int g0(C0996g c0996g) {
        if (c0996g == null) {
            return 0;
        }
        if (c0996g.f7368q5 == null) {
            c0996g.f7368q5 = 0;
            if (c0996g.w0()) {
                ArrayList<e6.y> arrayListA = e6.y.a((int[]) d6.K.g(c0996g.d, C2215h.f20955P3, d6.K.f20871a));
                if (arrayListA.size() > 0) {
                    Log.d("CameraCapabilities", "initUltraPixelCaptureDurations: " + Arrays.toString(arrayListA.toArray()), new Object[0]);
                    for (e6.y yVar : arrayListA) {
                        if ((C2801f.a() && yVar.f21651a == 1) || (!C2801f.a() && yVar.f21651a == 0)) {
                            c0996g.f7368q5 = Integer.valueOf(yVar.d);
                            break;
                        }
                    }
                }
            }
        }
        return c0996g.f7368q5.intValue();
    }

    public static boolean g1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        C3596a c3596aO = c0996g.o();
        if (c3596aO != null && c0996g.f7192R6 == null) {
            c0996g.f7192R6 = Boolean.valueOf(c3596aO.f29885r);
            Log.d("CameraCapabilities", "isPortraitFlashSupported : " + c0996g.f7192R6, new Object[0]);
        }
        return c0996g.f7192R6 != null && c0996g.f7192R6.booleanValue();
    }

    public static boolean g2(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21259M0.b()) && c0996g.m() == 4;
    }

    public static boolean g3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7304i2 == null) {
            Boolean bool = c0996g.f7312j2;
            CameraCharacteristics cameraCharacteristics = c0996g.d;
            if (bool == null) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21088p2;
                if (c0996g.B0(j10.b())) {
                    Boolean bool2 = (Boolean) d6.K.g(cameraCharacteristics, j10, d6.K.f20871a);
                    c0996g.f7312j2 = Boolean.valueOf(bool2 != null && bool2.booleanValue());
                } else {
                    c0996g.f7312j2 = Boolean.valueOf(c0996g.m0(C2217j.f21154H.b()) || c0996g.m0(C2217j.f21171c.b()));
                }
            }
            if (c0996g.f7312j2.booleanValue()) {
                c0996g.f7304i2 = Boolean.TRUE;
            } else {
                d6.J<CameraCharacteristics.Key<int[]>> j11 = C2215h.f21069m0;
                if (c0996g.B0(j11.b()) && c0996g.m0(C2217j.f21181o.b())) {
                    int[] iArr = (int[]) d6.K.g(cameraCharacteristics, j11, d6.K.f20871a);
                    c0996g.f7304i2 = Boolean.valueOf(iArr != null && iArr.length > 1);
                } else {
                    c0996g.f7304i2 = Boolean.FALSE;
                }
            }
        }
        return c0996g.f7304i2.booleanValue();
    }

    public static HashMap<Integer, Float> h() {
        int iL = F3.f.T().l();
        if (iL <= 0) {
            iL = F3.f.T().x();
        }
        C0996g c0996gO = F3.f.T().O(iL);
        Map mapEmptyMap = c0996gO == null ? Collections.emptyMap() : c0996gO.G();
        if (mapEmptyMap.isEmpty()) {
            return null;
        }
        return (HashMap) mapEmptyMap;
    }

    public static int h0(C0996g c0996g) {
        if (c0996g == null) {
            return 0;
        }
        if (c0996g.f7205T4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21145z3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7205T4 = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                c0996g.f7205T4 = 0;
            }
        }
        return c0996g.f7205T4.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean h1(C0996g c0996g) {
        boolean zA3;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (!c3593b.e.m()) {
            return false;
        }
        if (c0996g == null) {
            zA3 = false;
        } else {
            String strQ = Q(c0996g);
            c3593b.getClass();
            Size sizeL = C3593b.l(strQ);
            if (sizeL != null) {
                zA3 = A3(c0996g, sizeL);
            }
        }
        return !zA3;
    }

    public static boolean h2(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21259M0.b()) && c0996g.m() == 8;
    }

    public static boolean h3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7265c5 == null) {
            if (c0996g.w() == 0) {
                c0996g.f7265c5 = Boolean.valueOf((c0996g.g0() & 8) != 0);
            } else {
                c0996g.f7265c5 = Boolean.valueOf((c0996g.g0() & 4) != 0);
            }
        }
        return c0996g.f7265c5.booleanValue();
    }

    public static int i(C0996g c0996g) {
        if (c0996g != null) {
            return c0996g.e;
        }
        Log.w("CameraCapabilitiesUtil", "getCameraId failed because CameraCapabilities is null, using INVALID_CAMERA_ID", new Object[0]);
        return -1;
    }

    public static int i0(C0996g c0996g) {
        if (c0996g == null) {
            return 8;
        }
        if (c0996g.f7228X1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20910G0;
            Integer num = c0996g.B0(j10.b()) ? (Integer) d6.K.g(c0996g.d, j10, 57005) : null;
            c0996g.f7228X1 = Integer.valueOf(num != null ? num.intValue() : 8);
        }
        return c0996g.f7228X1.intValue();
    }

    public static boolean i1() {
        boolean zBooleanValue;
        C0996g c0996gP = F3.f.T().P();
        if (c0996gP == null) {
            return false;
        }
        if (c0996gP.f7252a6 == null) {
            Integer[] numArrF0 = c0996gP.f0();
            if (numArrF0.length == 0) {
                if (c0996gP.f7165O2 == null) {
                    c0996gP.f7165O2 = Boolean.FALSE;
                    d6.J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f21016c1;
                    if (c0996gP.B0(j10.b())) {
                        Integer[] numArr = (Integer[]) d6.K.g(c0996gP.d, j10, 47806);
                        if (numArr == null) {
                            Log.w("CameraCapabilities", "isReal8K.support is null", new Object[0]);
                        } else if (numArr.length % 4 != 0) {
                            Log.e("CameraCapabilities", "isReal8K.support.length % 4 != 0", new Object[0]);
                        } else {
                            int i10 = 0;
                            while (true) {
                                if (i10 >= numArr.length) {
                                    break;
                                }
                                if (numArr[i10].intValue() == 7680 && numArr[i10 + 1].intValue() == 4320) {
                                    int i11 = i10 + 3;
                                    c0996gP.f7165O2 = Boolean.valueOf(i11 < numArr.length && numArr[i11].intValue() == 1);
                                } else {
                                    i10 += 4;
                                }
                            }
                        }
                    } else {
                        Log.w("CameraCapabilities", "isReal8K SPECIAL_VIDEOSIZE is not defined", new Object[0]);
                    }
                }
                zBooleanValue = c0996gP.f7165O2.booleanValue();
            } else {
                int length = numArrF0.length;
                int i12 = 0;
                while (true) {
                    if (i12 >= length) {
                        break;
                    }
                    Integer num = numArrF0[i12];
                    if ((num.intValue() & 16776960) != 768256) {
                        i12++;
                    } else if ((num.intValue() & 16777216) == 0) {
                        zBooleanValue = true;
                    }
                }
                zBooleanValue = false;
            }
            c0996gP.f7252a6 = Boolean.valueOf(zBooleanValue);
        }
        return c0996gP.f7252a6.booleanValue();
    }

    public static boolean i2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7230X3 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20954P2;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                Log.d("CameraCapabilities", "isMakeupGenderDefined static support : " + bool, new Object[0]);
                c0996g.f7230X3 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                boolean zB0 = c0996g.B0(d6.s.f21452y0.b());
                Log.d("CameraCapabilities", A.O.b("isSupportMaleMakeupSwitch request : ", zB0), new Object[0]);
                c0996g.f7230X3 = Boolean.valueOf(zB0);
            }
        }
        return c0996g.f7230X3.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean i3(C0996g c0996g) {
        boolean zBooleanValue;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7202T1 != null) {
            zBooleanValue = c0996g.f7202T1.booleanValue();
        } else {
            int iQ = c0996g.q();
            if (iQ == 0) {
                zBooleanValue = c0996g.A0();
            } else {
                d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20895D0;
                if (c0996g.B0(j10.b())) {
                    Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                    boolean z4 = iQ == 1 ? !(b == null || (b.byteValue() & 2) == 0) : !(iQ == 23 ? b == null || (b.byteValue() & 16) == 0 : iQ == 20 ? b == null || (b.byteValue() & 8) == 0 : iQ != 21 || b == null || (b.byteValue() & 4) == 0);
                    c0996g.f7202T1 = Boolean.valueOf(z4);
                    zBooleanValue = c0996g.f7202T1.booleanValue();
                }
            }
        }
        return zBooleanValue;
    }

    public static int j(C0996g c0996g) {
        if (c0996g == null) {
            return 0;
        }
        if (c0996g.f7354p == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21095q3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7354p = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                c0996g.f7354p = 0;
            }
        }
        return c0996g.f7354p.intValue();
    }

    public static float j0(int i10, C0996g c0996g) {
        int i11 = i10 >> 8;
        int i12 = i10 & 255;
        if (c0996g == null) {
            return 0.0f;
        }
        int i13 = 0;
        if (c0996g.f7167O5 == null) {
            d6.J<CameraCharacteristics.Key<Integer[]>> j10 = C2215h.f21102r4;
            if (!c0996g.B0(j10.b())) {
                return 0.0f;
            }
            Integer[] numArr = (Integer[]) c0996g.d.get(j10.a());
            c0996g.f7167O5 = numArr;
            if (numArr == null || numArr.length == 0) {
                return 0.0f;
            }
            Log.d("CameraCapabilities", "getVideoQualitySupportMaxZoomValue = " + Arrays.toString(c0996g.f7167O5), new Object[0]);
        }
        while (true) {
            Integer[] numArr2 = c0996g.f7167O5;
            if (i13 >= numArr2.length) {
                return 0.0f;
            }
            if (numArr2[i13].intValue() == i11 && c0996g.f7167O5[i13 + 1].intValue() == i12) {
                return c0996g.f7167O5[i13 + 2].intValue();
            }
            i13 += 3;
        }
    }

    public static boolean j1(C0996g c0996g) {
        boolean zBooleanValue;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.x2 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20977U0;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                c0996g.x2 = Boolean.valueOf(b != null && b.byteValue() > 0);
                Log.d("CameraCapabilities", "isSatFusionShotSupported: " + c0996g.x2, new Object[0]);
                zBooleanValue = c0996g.x2.booleanValue();
            } else {
                Log.d("CameraCapabilities", "isSatFusionShotSupported: false, because tag undefined", new Object[0]);
                zBooleanValue = false;
            }
        } else {
            zBooleanValue = c0996g.x2.booleanValue();
        }
        return zBooleanValue;
    }

    public static boolean j2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        boolean z4 = (c0996g.B() & 8192) != 0;
        Log.d("CameraCapabilities", A.O.b("isSupportMiviFlashNight : ", z4), new Object[0]);
        return z4;
    }

    public static boolean j3(C0996g c0996g) {
        boolean z4 = false;
        if (c0996g == null || !c0996g.y0()) {
            return false;
        }
        if (c0996g.f7186R0 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21014c;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                if (num != null && num.intValue() == 1) {
                    z4 = true;
                }
                c0996g.f7186R0 = Boolean.valueOf(z4);
            } else {
                c0996g.f7186R0 = Boolean.FALSE;
            }
        }
        return true;
    }

    public static int k(C0996g c0996g) {
        if (c0996g == null) {
            return 0;
        }
        if (c0996g.f7362q == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21101r3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7362q = Integer.valueOf(num != null ? num.intValue() : 0);
            } else {
                c0996g.f7362q = 0;
            }
        }
        return c0996g.f7362q.intValue();
    }

    public static float k0(C0996g c0996g, boolean z4) {
        if (c0996g.f7064B0 == null) {
            c0996g.f7064B0 = new HashMap<>();
        }
        Float fValueOf = c0996g.f7064B0.get(Boolean.valueOf(z4));
        if (fValueOf == null) {
            CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_ACTIVE_ARRAY_SIZE;
            CameraCharacteristics cameraCharacteristics = c0996g.d;
            Rect rect = (Rect) cameraCharacteristics.get(key);
            SizeF sizeF = (SizeF) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
            Size size = (Size) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PIXEL_ARRAY_SIZE);
            float[] fArr = (float[]) cameraCharacteristics.get(CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS);
            if (rect == null || sizeF == null || size == null || fArr == null || fArr.length <= 0) {
                c0996g.f7064B0.put(Boolean.valueOf(z4), Float.valueOf(51.5f));
                fValueOf = Float.valueOf(51.5f);
            } else {
                float f10 = fArr[0];
                float fWidth = rect.width() * (sizeF.getWidth() / size.getWidth()) * 0.8f;
                if (z4) {
                    fWidth = (fWidth * 9.0f) / 16.0f;
                }
                if (fWidth > 0.0f) {
                    fValueOf = Float.valueOf((float) (Math.toDegrees(Math.atan((((double) fWidth) * 0.5d) / ((double) f10))) * 2.0d));
                    c0996g.f7064B0.put(Boolean.valueOf(z4), fValueOf);
                } else {
                    c0996g.f7064B0.put(Boolean.valueOf(z4), Float.valueOf(51.5f));
                    fValueOf = Float.valueOf(51.5f);
                }
            }
        }
        return fValueOf.floatValue();
    }

    public static boolean k1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7098F2 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20981V0;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7098F2 = Boolean.valueOf((b == null || b.byteValue() != 1 || c0996g.h0().isEmpty()) ? false : true);
            } else {
                c0996g.f7098F2 = Boolean.FALSE;
            }
        }
        return c0996g.f7098F2.booleanValue();
    }

    public static boolean k2(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21294T0.b());
    }

    public static boolean k3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7271d5 == null) {
            if (c0996g.w() == 0) {
                c0996g.f7271d5 = Boolean.valueOf((c0996g.g0() & 32) != 0);
            } else {
                c0996g.f7271d5 = Boolean.valueOf((c0996g.g0() & 16) != 0);
            }
        }
        return c0996g.f7271d5.booleanValue();
    }

    public static float l(C0996g c0996g) {
        Integer num;
        if (c0996g == null) {
            return -1.0f;
        }
        if (c0996g.f7300h6 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21127w1;
            if (c0996g.B0(j10.b())) {
                num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                num.intValue();
                Log.d("CameraCapabilities", "PORTRAIT_MULTI_ZOOM_MASK = ", num);
            } else {
                Log.d("CameraCapabilities", "isSupportPortraitMultiZoom ：tag not found", new Object[0]);
                num = null;
            }
            c0996g.f7300h6 = Integer.valueOf(num != null ? num.intValue() : -1);
        }
        Integer num2 = c0996g.f7300h6;
        if (num2.intValue() == -1) {
            return -1.0f;
        }
        Float f10 = c0996g.G().get(Integer.valueOf(num2.intValue() >> 24));
        if (f10 == null) {
            return -1.0f;
        }
        return f10.floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float l0(C0996g c0996g, boolean z4) {
        Float fValueOf;
        if (c0996g.f7056A0 == null) {
            c0996g.f7056A0 = new HashMap<>();
        }
        Float fValueOf2 = c0996g.f7056A0.get(Boolean.valueOf(z4));
        if (fValueOf2 == null) {
            CameraCharacteristics.Key key = CameraCharacteristics.LENS_INFO_AVAILABLE_FOCAL_LENGTHS;
            CameraCharacteristics cameraCharacteristics = c0996g.d;
            float[] fArr = (float[]) cameraCharacteristics.get(key);
            if (c0996g.f7371r0 == null) {
                if (c0996g.t0()) {
                    d6.J<CameraCharacteristics.Key<SizeF>> j10 = C2215h.f20884B;
                    if (c0996g.B0(j10.b())) {
                        c0996g.f7371r0 = (SizeF) d6.K.g(cameraCharacteristics, j10, 57005);
                    } else {
                        c0996g.f7371r0 = (SizeF) cameraCharacteristics.get(CameraCharacteristics.SENSOR_INFO_PHYSICAL_SIZE);
                    }
                }
            }
            SizeF sizeF = c0996g.f7371r0;
            if (fArr == null || fArr.length <= 0 || sizeF == null) {
                c0996g.f7056A0.put(Boolean.valueOf(z4), Float.valueOf(51.5f));
                fValueOf2 = Float.valueOf(51.5f);
            } else {
                float f10 = fArr[0];
                float height = z4 ? sizeF.getHeight() : sizeF.getWidth();
                if (height > 0.0f) {
                    float degrees = (float) (Math.toDegrees(Math.atan((((double) height) * 0.5d) / ((double) f10))) * 2.0d);
                    c0996g.f7056A0.put(Boolean.valueOf(z4), Float.valueOf(degrees));
                    fValueOf = Float.valueOf(degrees);
                } else {
                    c0996g.f7056A0.put(Boolean.valueOf(z4), Float.valueOf(51.5f));
                    fValueOf = Float.valueOf(51.5f);
                }
                fValueOf2 = fValueOf;
            }
        }
        return fValueOf2.floatValue();
    }

    public static boolean l1(C0996g c0996g) {
        boolean z4 = false;
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7420x5 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20979U3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                if (num != null) {
                    Log.d("CameraCapabilities", V1.A.b(num.intValue() >> 24, new StringBuilder("isSdsrMutexWithFlash : value =")), new Object[0]);
                }
                if (num != null && ((num.intValue() >> 24) & 1) != 0) {
                    z4 = true;
                }
                c0996g.f7420x5 = Boolean.valueOf(z4);
            } else {
                c0996g.f7420x5 = Boolean.FALSE;
            }
        }
        return c0996g.f7420x5.booleanValue();
    }

    public static boolean l2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7352o5 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20950O3;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7352o5 = Boolean.valueOf(num != null && num.intValue() == 1);
            } else {
                c0996g.f7352o5 = Boolean.FALSE;
            }
        }
        return c0996g.f7352o5.booleanValue();
    }

    public static boolean l3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7153M5 == null) {
            Integer num = (Integer) d6.K.g(c0996g.d, C2215h.f21090p4, 57005);
            c0996g.f7153M5 = Boolean.valueOf(num == null || num.intValue() == 0);
        }
        return c0996g.f7153M5.booleanValue();
    }

    public static int m(C0996g c0996g) {
        if (c0996g.f7207U == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20972T0;
            Integer num = c0996g.B0(j10.b()) ? (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
            c0996g.f7207U = Integer.valueOf(num != null ? num.intValue() : 1);
        }
        return c0996g.f7207U.intValue();
    }

    public static int m0(C0996g c0996g) {
        if (c0996g.f7268d2 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20929K0;
            Integer num = c0996g.B0(j10.b()) ? (Integer) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
            c0996g.f7268d2 = Integer.valueOf(num == null ? -1 : num.intValue());
        }
        return c0996g.f7268d2.intValue();
    }

    public static boolean m1(C0996g c0996g) {
        return c0996g != null && c0996g.m() >= 3;
    }

    public static boolean m2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.n5 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20945N3;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.n5 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.n5 = Boolean.FALSE;
            }
        }
        return c0996g.n5.booleanValue();
    }

    public static boolean m3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7319k1 == null) {
            c0996g.f7319k1 = Boolean.valueOf((c0996g.B() & 128) != 0);
        }
        return c0996g.f7319k1.booleanValue();
    }

    public static float[] n(int i10, C0996g c0996g) {
        float[] fArr;
        if (c0996g == null) {
            return null;
        }
        d6.J<CameraCharacteristics.Key<float[]>> j10 = C2215h.f21025e0;
        if (!c0996g.B0(j10.b())) {
            return null;
        }
        HashMap<Integer, float[]> map = c0996g.f7369q6;
        if (map.containsKey(Integer.valueOf(i10))) {
            return map.get(Integer.valueOf(i10));
        }
        float[] fArr2 = (float[]) d6.K.g(c0996g.d, j10, 57005);
        if (fArr2 == null || fArr2.length <= 0 || fArr2.length % 5 != 0) {
            fArr = null;
        } else {
            for (int i11 = 0; i11 < fArr2.length; i11 += 5) {
                int i12 = i11 + 1;
                int i13 = i11 + 2;
                int i14 = i11 + 3;
                int i15 = i11 + 4;
                if (Math.max(fArr2[i15], Math.max(fArr2[i14], Math.max(fArr2[i12], fArr2[i13]))) == i10) {
                    fArr = new float[]{fArr2[i11], fArr2[i12], fArr2[i13], fArr2[i14], fArr2[i15]};
                    map.put(Integer.valueOf(i10), fArr);
                    break;
                }
            }
            fArr = null;
        }
        if (!map.containsKey(Integer.valueOf(i10))) {
            map.put(Integer.valueOf(i10), null);
        }
        return fArr;
    }

    public static float[] n0(C0996g c0996g) {
        if (c0996g == null) {
            return new float[0];
        }
        if (c0996g.b4 == null) {
            float[] fArr = new float[0];
            float[] fArr2 = (float[]) d6.K.g(c0996g.d, C2215h.f20939M2, 57005);
            if (fArr2 == null || fArr2.length < 7) {
                Log.w("CameraCapabilities", "getOptimizedZoomRatioParamsForSmartFOV： tag is null or length < 7", new Object[0]);
                c0996g.b4 = fArr;
            } else {
                int i10 = ((int) fArr2[1]) * 2;
                int i11 = i10 + 2;
                if (fArr2.length <= i11) {
                    Log.w("CameraCapabilities", "getOptimizedZoomRatioParamsForSmartFOV： the length of map and number dismatch", new Object[0]);
                    c0996g.b4 = fArr;
                } else {
                    float[] fArr3 = new float[i11];
                    int i12 = 0;
                    for (int i13 = 0; i12 < i10 + 1 && i13 < fArr2.length; i13++) {
                        if (i13 != 1 && i13 != 2) {
                            float f10 = fArr2[i13];
                            if (f10 >= 0.1f) {
                                fArr3[i12] = f10;
                                i12++;
                            }
                        }
                    }
                    int i14 = i12 + 1;
                    fArr3[i12] = fArr2[2];
                    if (i14 < i11) {
                        Log.w("CameraCapabilities", "getOptimizedZoomRatioParamsForSmartFOV： find problems with the map, has value <0.1f", new Object[0]);
                        c0996g.b4 = fArr;
                    } else {
                        c0996g.b4 = fArr3;
                    }
                }
            }
        }
        return c0996g.b4;
    }

    public static boolean n1(int i10, C0996g c0996g) {
        return (c0996g == null || (i10 & 15) == 0) ? false : true;
    }

    public static boolean n2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7210U3 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20949O2;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                Log.d("CameraCapabilities", "isRemoveNevusDefined static support : " + bool, new Object[0]);
                c0996g.f7210U3 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                boolean zB0 = c0996g.B0(d6.s.f21457z0.b());
                Log.d("CameraCapabilities", A.O.b("isRemoveNevusDefined request : ", zB0), new Object[0]);
                c0996g.f7210U3 = Boolean.valueOf(zB0);
            }
        }
        return c0996g.f7210U3.booleanValue();
    }

    public static boolean n3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7065B1 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f21010b0;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 57005);
                Log.d("CameraCapabilities", A.W.e("isSupportZeroDegreeOrientationImage: ", num), new Object[0]);
                c0996g.f7065B1 = Boolean.valueOf((num == null || (num.intValue() & 1) == 0) ? false : true);
            } else {
                c0996g.f7065B1 = Boolean.FALSE;
            }
            Log.d("CameraCapabilities", "isSupportZeroDegreeOrientationImage: " + c0996g.f7065B1, new Object[0]);
        }
        return c0996g.f7065B1.booleanValue();
    }

    public static float o(C0996g c0996g) {
        if (c0996g == null) {
            return 0.0f;
        }
        if (c0996g.f7224W4 == null) {
            d6.J<CameraCharacteristics.Key<Float>> j10 = C2215h.f20883A3;
            if (c0996g.B0(j10.b())) {
                Float f10 = (Float) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7224W4 = Float.valueOf(f10 != null ? f10.floatValue() : 0.0f);
            } else {
                c0996g.f7224W4 = Float.valueOf(0.0f);
            }
        }
        return c0996g.f7224W4.floatValue();
    }

    @JacocoIgnore(ignore = false, key = "is1080P60FpsEISSupported", type = 2)
    public static boolean o0(int i10, C0996g c0996g) {
        if (i10 != 6 || c0996g == null) {
            return false;
        }
        if (c0996g.f7431z1 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20995Y;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7431z1 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7431z1 = Boolean.FALSE;
            }
            Log.d("CameraCapabilities", "is1080p60FpsEISSupported: " + c0996g.f7431z1, new Object[0]);
        }
        return c0996g.f7431z1.booleanValue();
    }

    public static boolean o1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7216V3 == null) {
            Boolean bool = (Boolean) Optional.ofNullable(c0996g.o()).map(new C0597n0(9)).orElse(Boolean.FALSE);
            bool.booleanValue();
            c0996g.f7216V3 = bool;
            Log.d("CameraCapabilities", "isSupportAIAperture static support : " + c0996g.f7216V3, new Object[0]);
        }
        return c0996g.f7216V3.booleanValue();
    }

    public static boolean o2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7080D0 == null) {
            int[] iArr = (int[]) c0996g.d.get(CameraCharacteristics.LENS_INFO_AVAILABLE_OPTICAL_STABILIZATION);
            c0996g.f7080D0 = Boolean.valueOf((iArr == null || iArr.length == 0 || (iArr.length == 1 && iArr[0] == 0)) ? false : true);
        }
        return c0996g.f7080D0.booleanValue();
    }

    public static boolean o3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7114H2 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20991X0;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7114H2 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7114H2 = Boolean.FALSE;
            }
        }
        return c0996g.f7114H2.booleanValue();
    }

    public static Range<Integer> p(C0996g c0996g) {
        if (c0996g == null) {
            Log.e("CameraCapabilitiesUtil", "getExposureCompensationRange failed because CameraCapabilities is null", new Object[0]);
            return null;
        }
        if (c0996g.f7402v0 == null) {
            c0996g.f7402v0 = (Range) c0996g.d.get(CameraCharacteristics.CONTROL_AE_COMPENSATION_RANGE);
        }
        return c0996g.f7402v0;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean p0(C0996g c0996g) {
        boolean zBooleanValue;
        if (c0996g != null) {
            if (c0996g.f7092E4 == null) {
                for (Size size : c0996g.d0(33)) {
                    if (size.getHeight() * size.getWidth() >= 199756800) {
                        c0996g.f7092E4 = Boolean.TRUE;
                        zBooleanValue = true;
                        break;
                    }
                }
                c0996g.f7092E4 = Boolean.FALSE;
                zBooleanValue = c0996g.f7092E4.booleanValue();
                if (!zBooleanValue) {
                    return true;
                }
            } else {
                zBooleanValue = c0996g.f7092E4.booleanValue();
                if (!zBooleanValue) {
                }
            }
        }
        return false;
    }

    public static boolean p1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7281f2 == null) {
            c0996g.f7281f2 = Boolean.valueOf(c0996g.g(false) >= 1);
        }
        return c0996g.f7281f2.booleanValue();
    }

    public static boolean p2() {
        C0996g c0996gO = F3.f.T().O(F3.f.T().x());
        if (c0996gO == null) {
            return false;
        }
        d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20982V1;
        if (c0996gO.B0(j10.b())) {
            boolean zBooleanValue = ((Boolean) d6.K.g(c0996gO.d, j10, 47806)).booleanValue();
            Log.d("CameraCapabilities", A.O.b("isSupportTrueOpticalZoom -> ", zBooleanValue), new Object[0]);
            c0996gO.f7358p3 = zBooleanValue;
        }
        return c0996gO.f7358p3;
    }

    public static boolean p3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        return !w1(c0996g) ? c0996g.u0() && c0996g.I().size() >= 2 : ((Integer) Optional.ofNullable(c0996g.o()).map(new A3.H0(7)).map(new C0576j(7)).orElse(0)).intValue() >= 2 && !c0996g.p0();
    }

    public static float q(C0996g c0996g) {
        if (c0996g == null) {
            return 1.0f;
        }
        if (c0996g.f7416x0 == null) {
            Rational rationalU = c0996g.u();
            c0996g.f7416x0 = Float.valueOf(rationalU != null ? rationalU.floatValue() : 1.0f);
        }
        return c0996g.f7416x0.floatValue();
    }

    public static boolean q0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7089E1 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21020d0;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                Log.d("CameraCapabilities", "is30fpsDynamicSupported: " + b, new Object[0]);
                c0996g.f7089E1 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7089E1 = Boolean.FALSE;
            }
        }
        return c0996g.f7089E1.booleanValue();
    }

    public static boolean q1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7320k2 == null) {
            int iH = c0996g.h();
            Log.d("CameraCapabilities", C0644w3.i("isSupportAiShutter: ", iH), new Object[0]);
            c0996g.f7320k2 = Boolean.valueOf(iH > 0);
        }
        return c0996g.f7320k2.booleanValue();
    }

    public static boolean q2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.Y2 == null) {
            int[] iArrE = c0996g.E(35);
            int[] iArrD = c0996g.D(35);
            c0996g.Y2 = Boolean.valueOf((iArrE != null && iArrE.length > 0) || (iArrD != null && iArrD.length > 0));
        }
        return c0996g.Y2.booleanValue();
    }

    public static boolean q3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7180Q2 == null) {
            ArrayList arrayList = new ArrayList();
            for (Size size : c0996g.a0()) {
                if (size.getWidth() == 3840) {
                    for (Range<Integer> range : c0996g.Z(size)) {
                        String str = String.format(Locale.ENGLISH, "%dx%d:%d", Integer.valueOf(size.getWidth()), Integer.valueOf(size.getHeight()), range.getUpper());
                        if (!arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                }
            }
            c0996g.f7180Q2 = Boolean.valueOf(arrayList.contains("3840x2160:120"));
        }
        return c0996g.f7180Q2.booleanValue();
    }

    public static Range<Long> r(C0996g c0996g) {
        long[] jArr;
        if (c0996g == null) {
            return null;
        }
        if (c0996g.f7430z0 == null) {
            CameraCharacteristics.Key key = CameraCharacteristics.SENSOR_INFO_EXPOSURE_TIME_RANGE;
            CameraCharacteristics cameraCharacteristics = c0996g.d;
            Range<Long> range = (Range) cameraCharacteristics.get(key);
            if (range == null) {
                range = new Range<>(0L, 0L);
            }
            d6.J<CameraCharacteristics.Key<long[]>> j10 = C2215h.f20953P1;
            if (c0996g.B0(j10.b()) && (jArr = (long[]) d6.K.g(cameraCharacteristics, j10, 47806)) != null && jArr.length == 2) {
                c0996g.f7430z0 = new Range<>(Long.valueOf(Math.min(jArr[0], ((Long) range.getLower()).longValue())), Long.valueOf(Math.max(jArr[1], ((Long) range.getUpper()).longValue())));
            } else {
                c0996g.f7430z0 = range;
            }
        }
        return c0996g.f7430z0;
    }

    public static boolean r0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7423y1 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20990X;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7423y1 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7423y1 = Boolean.FALSE;
            }
            Log.d("CameraCapabilities", "is4K60FpsEISSupported: " + c0996g.f7423y1, new Object[0]);
        }
        return c0996g.f7423y1.booleanValue();
    }

    public static boolean r1(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21254L0.b());
    }

    public static boolean r2(C0996g c0996g) {
        boolean z4 = C3593b.f29847h;
        if ((C3593b.C0436b.f29857a.F0() || y3(c0996g, C2215h.f21049i3.b())) && c0996g != null) {
            if (c0996g.f7349o2 == null) {
                d6.J<CameraCharacteristics.Key<int[]>> j10 = C2215h.f21104s0;
                if (c0996g.B0(j10.b())) {
                    int[] iArr = (int[]) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                    if (iArr == null || iArr.length <= 0) {
                        c0996g.f7349o2 = Boolean.FALSE;
                    } else {
                        c0996g.f7349o2 = Boolean.FALSE;
                        int length = iArr.length;
                        int i10 = 0;
                        while (true) {
                            if (i10 >= length) {
                                break;
                            }
                            if (iArr[i10] == 1) {
                                c0996g.f7349o2 = Boolean.TRUE;
                                break;
                            }
                            i10++;
                        }
                    }
                } else {
                    c0996g.f7349o2 = Boolean.FALSE;
                }
            }
            if (c0996g.f7349o2.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static boolean r3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7405v4 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20885B0;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7405v4 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7405v4 = Boolean.FALSE;
            }
        }
        return c0996g.f7405v4.booleanValue();
    }

    public static boolean s(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7159N3 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f20934L2;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7159N3 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7159N3 = Boolean.FALSE;
            }
        }
        return c0996g.f7159N3.booleanValue();
    }

    public static boolean s0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7081D1 == null) {
            d6.J<CameraCharacteristics.Key<Byte>> j10 = C2215h.f21015c0;
            if (c0996g.B0(j10.b())) {
                Byte b = (Byte) d6.K.g(c0996g.d, j10, 57005);
                Log.d("CameraCapabilities", "is60fpsDynamicSupported: " + b, new Object[0]);
                c0996g.f7081D1 = Boolean.valueOf(b != null && b.byteValue() == 1);
            } else {
                c0996g.f7081D1 = Boolean.FALSE;
            }
            Log.d("CameraCapabilities", "is60fpsDynamicSupported: " + c0996g.f7081D1, new Object[0]);
        }
        return c0996g.f7081D1.booleanValue();
    }

    public static boolean s1(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21296T2.b());
    }

    public static boolean s2(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21345d3.b());
    }

    public static boolean s3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7209U1 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20900E0;
            Boolean bool = c0996g.B0(j10.b()) ? (Boolean) d6.K.g(c0996g.d, j10, 57005) : null;
            c0996g.f7209U1 = Boolean.valueOf(bool != null && bool.booleanValue());
        }
        return c0996g.f7209U1.booleanValue();
    }

    public static Float t(C0996g c0996g) {
        if (c0996g == null) {
            return Float.valueOf(0.0f);
        }
        if (c0996g.f7132J5 == null) {
            Float f10 = (Float) d6.K.g(c0996g.d, C2215h.f21084o4, 57005);
            c0996g.f7132J5 = Float.valueOf(f10 != null ? f10.floatValue() : 1.0f);
        }
        Float f11 = c0996g.f7132J5;
        f11.floatValue();
        return f11;
    }

    public static boolean t0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7188R2 == null) {
            List listC0 = c0996g.c0(32772, MediaRecorder.class);
            int iF = C0996g.f();
            int i10 = c0996g.w() == 1 ? 0 : 1;
            boolean z4 = C3593b.f29847h;
            c0996g.f7188R2 = Boolean.valueOf(C3593b.C0436b.f29857a.e.e5() && listC0.contains(new Size(7680, 4320)) && CamcorderProfile.hasProfile(i10, iF));
        }
        return c0996g.f7188R2.booleanValue();
    }

    public static boolean t1(C0996g c0996g) {
        return c0996g != null && c0996g.n0();
    }

    public static boolean t2(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21340c3.b());
    }

    @Deprecated
    public static boolean t3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7235Y1 == null) {
            if (C3594c.e()) {
                d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20942N0;
                Boolean bool = c0996g.B0(j10.b()) ? (Boolean) d6.K.g(c0996g.d, j10, 57005) : null;
                c0996g.f7235Y1 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7235Y1 = Boolean.FALSE;
            }
        }
        return c0996g.f7235Y1.booleanValue();
    }

    public static Float u(C0996g c0996g) {
        if (c0996g == null) {
            return Float.valueOf(0.0f);
        }
        if (c0996g.f7124I5 == null) {
            Float f10 = (Float) d6.K.g(c0996g.d, C2215h.f21078n4, 57005);
            c0996g.f7124I5 = Float.valueOf(f10 != null ? f10.floatValue() : 1.0f);
        }
        Float f11 = c0996g.f7124I5;
        f11.floatValue();
        return f11;
    }

    public static boolean u0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7226X == null) {
            Boolean bool = (Boolean) c0996g.d.get(CameraCharacteristics.CONTROL_AE_LOCK_AVAILABLE);
            c0996g.f7226X = Boolean.valueOf(bool != null && bool.booleanValue());
        }
        return c0996g.f7226X.booleanValue();
    }

    public static boolean u1(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7058A2 == null) {
            d6.J<CameraCharacteristics.Key<float[]>> j10 = C2215h.f21107s3;
            if (c0996g.B0(j10.b())) {
                float[] fArr = (float[]) d6.K.g(c0996g.d, j10, 57005);
                c0996g.f7058A2 = Boolean.valueOf(fArr != null && fArr.length > 1);
            } else {
                c0996g.f7058A2 = Boolean.FALSE;
            }
        }
        return c0996g.f7058A2.booleanValue();
    }

    public static boolean u2(C0996g c0996g) {
        return (c0996g == null || K(c0996g) == null) ? false : true;
    }

    public static boolean u3(C0996g c0996g) {
        return c0996g != null && c0996g.z0();
    }

    public static float v(C0996g c0996g) {
        if (c0996g == null) {
            return 0.0f;
        }
        if (c0996g.f7253b0 == null) {
            Float f10 = (Float) c0996g.d.get(CameraCharacteristics.LENS_INFO_HYPERFOCAL_DISTANCE);
            c0996g.f7253b0 = Float.valueOf(f10 != null ? f10.floatValue() : 0.0f);
        }
        return c0996g.f7253b0.floatValue();
    }

    public static boolean v0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7148M == null) {
            Integer num = (Integer) c0996g.d.get(CameraCharacteristics.CONTROL_MAX_REGIONS_AE);
            c0996g.f7148M = Boolean.valueOf(num != null && num.intValue() > 0);
        }
        return c0996g.f7148M.booleanValue();
    }

    public static boolean v1(C0996g c0996g) {
        return c0996g != null && c0996g.B0(d6.s.f21401o.b());
    }

    public static boolean v2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        return c0996g.u0();
    }

    public static boolean v3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7242Z3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20917H2;
            Integer num = c0996g.B0(j10.b()) ? (Integer) d6.K.g(c0996g.d, j10, 57005) : null;
            c0996g.f7242Z3 = Boolean.valueOf(num != null && num.intValue() == 1);
        }
        return c0996g.f7242Z3.booleanValue();
    }

    public static int w(C0996g c0996g) {
        if (c0996g.f7126J == null) {
            Range<Integer> rangeX = c0996g.x();
            c0996g.f7126J = Integer.valueOf(rangeX == null ? 0 : ((Integer) rangeX.getUpper()).intValue());
        }
        return c0996g.f7126J.intValue();
    }

    public static boolean w0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7155N == null) {
            Float f10 = (Float) c0996g.d.get(CameraCharacteristics.LENS_INFO_MINIMUM_FOCUS_DISTANCE);
            c0996g.f7155N = Boolean.valueOf(f10 != null && f10.floatValue() > 0.0f);
        }
        return c0996g.f7155N.booleanValue();
    }

    public static boolean w1(C0996g c0996g) {
        return c0996g != null && c0996g.o0();
    }

    public static boolean w2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7223W3 == null) {
            c0996g.f7223W3 = (Boolean) Optional.ofNullable(c0996g.o()).map(new A3.V(4)).orElse(Boolean.FALSE);
            Log.d("CameraCapabilities", "isNearRangeTipSupported static support : " + c0996g.f7223W3, new Object[0]);
        }
        return c0996g.f7223W3.booleanValue();
    }

    public static boolean w3(C0996g c0996g) {
        return c0996g != null && c0996g.A0();
    }

    public static float x(C0996g c0996g) {
        if (c0996g == null) {
            return 1.0f;
        }
        return c0996g.y();
    }

    public static boolean x0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7233Y == null) {
            Boolean bool = (Boolean) c0996g.d.get(CameraCharacteristics.CONTROL_AWB_LOCK_AVAILABLE);
            c0996g.f7233Y = Boolean.valueOf(bool != null && bool.booleanValue());
        }
        return c0996g.f7233Y.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public static boolean x1() {
        C0996g c0996gO = F3.f.T().q() ? F3.f.T().O(F3.f.T().l()) : F3.f.T().f2680a.e() ? F3.f.T().O(F3.f.T().w()) : null;
        return c0996gO != null && c0996gO.l() == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean x2(int i10, C0996g c0996g) {
        if (c0996g != null && c0996g.B0(C2215h.e.b())) {
            Integer numJ = c0996g.J();
            if (i10 == 163) {
                if ((numJ.intValue() & 1) == 1 || ((numJ.intValue() >> 1) & 1) == 1) {
                    return true;
                }
            } else if (i10 != 171) {
                if (i10 != 173) {
                    if (i10 == 228) {
                    }
                } else if (((numJ.intValue() >> 4) & 1) == 1 || ((numJ.intValue() >> 5) & 1) == 1) {
                    return true;
                }
            } else if (((numJ.intValue() >> 2) & 1) == 1 || ((numJ.intValue() >> 3) & 1) == 1) {
                return true;
            }
        }
        return false;
    }

    public static boolean x3(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7187R1 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20890C0;
            Boolean bool = c0996g.B0(j10.b()) ? (Boolean) d6.K.g(c0996g.d, j10, 57005) : null;
            c0996g.f7187R1 = Boolean.valueOf(bool != null && bool.booleanValue());
        }
        return c0996g.f7187R1.booleanValue();
    }

    public static float y(C0996g c0996g) {
        if (c0996g.f7157N1 == null) {
            d6.J<CameraCharacteristics.Key<Float>> j10 = C2215h.f21121v0;
            Float f10 = c0996g.B0(j10.b()) ? (Float) d6.K.g(c0996g.d, j10, d6.K.f20871a) : null;
            c0996g.f7157N1 = Float.valueOf(f10 != null ? f10.floatValue() : 0.0f);
        }
        return c0996g.f7157N1.floatValue();
    }

    public static boolean y0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7417x1 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20980V;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7417x1 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                Log.d("CameraCapabilities", "isAdaptiveSnapshotSizeInSatModeSupported(): false", new Object[0]);
                c0996g.f7417x1 = Boolean.FALSE;
            }
            Log.d("CameraCapabilities", "isAdaptiveSnapshotSizeInSatModeSupported(): " + c0996g.f7417x1, new Object[0]);
        }
        return c0996g.f7417x1.booleanValue();
    }

    public static boolean y1(C0996g c0996g) {
        if (c0996g.f7194S0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21079o;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7194S0 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7194S0 = Boolean.FALSE;
            }
        }
        if (!c0996g.f7194S0.booleanValue()) {
            return false;
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.W5();
    }

    public static boolean y2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7250a4 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20911G1;
            Integer num = c0996g.B0(j10.b()) ? (Integer) d6.K.g(c0996g.d, j10, 57005) : null;
            c0996g.f7250a4 = Boolean.valueOf(num != null && num.intValue() == 1);
        }
        return c0996g.f7250a4.booleanValue();
    }

    public static boolean y3(C0996g c0996g, String str) {
        return c0996g != null && c0996g.B0(str);
    }

    public static int z(C0996g c0996g) {
        if (c0996g.f7134K == null) {
            Range<Integer> rangeX = c0996g.x();
            c0996g.f7134K = Integer.valueOf(rangeX == null ? 0 : ((Integer) rangeX.getLower()).intValue());
        }
        return c0996g.f7134K.intValue();
    }

    public static boolean z0(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7144L3 == null) {
            d6.J<CameraCharacteristics.Key<Integer>> j10 = C2215h.f20902E2;
            if (c0996g.B0(j10.b())) {
                Integer num = (Integer) d6.K.g(c0996g.d, j10, 47806);
                c0996g.f7144L3 = Boolean.valueOf(num != null && num.intValue() == 1);
            } else {
                c0996g.f7144L3 = Boolean.FALSE;
            }
        }
        return c0996g.f7144L3.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isSupportBokehFullZoom", type = 2)
    public static boolean z1() {
        return A1(F3.f.T().P());
    }

    public static boolean z2(C0996g c0996g) {
        if (c0996g == null) {
            return false;
        }
        if (c0996g.f7234Y0 == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f21019c4;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7234Y0 = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7234Y0 = Boolean.FALSE;
            }
        }
        return c0996g.f7234Y0.booleanValue();
    }

    public static boolean z3(C0996g c0996g, Size size) {
        if (c0996g != null && size != null) {
            for (Size size2 : c0996g.d0(33)) {
                if (size.getWidth() == size2.getWidth() && size.getHeight() == size2.getHeight()) {
                    return true;
                }
            }
        }
        return false;
    }
}

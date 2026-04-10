package P5;

import A.B2;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import e6.C2257a;
import e6.C2259c;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class M {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f6804a;

    static {
        ArrayList arrayList = new ArrayList(1);
        Object obj = new Object[]{"SM8850"}[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        f6804a = Collections.unmodifiableList(arrayList);
    }

    @JacocoForceIgnore
    public static C2257a a(CaptureResult captureResult, int i10, int i11) {
        byte[] bArr = (byte[]) d6.K.j(captureResult, d6.I.f20759V, 47806);
        int i12 = 0;
        if (C3594c.f29865k) {
            if (bArr == null) {
                return null;
            }
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
            C2257a.C0295a[] c0295aArr = new C2257a.C0295a[3];
            while (i12 < 3) {
                C2257a.C0295a c0295a = new C2257a.C0295a();
                c0295aArr[i12] = c0295a;
                c0295a.f21601a = byteBufferOrder.getLong();
                c0295aArr[i12].b = byteBufferOrder.getFloat();
                c0295aArr[i12].f21602c = byteBufferOrder.getFloat();
                C2257a.C0295a c0295a2 = c0295aArr[i12];
                byteBufferOrder.getFloat();
                c0295a2.getClass();
                byteBufferOrder.getFloat();
                i12++;
            }
            return new C2257a(c0295aArr, byteBufferOrder.getFloat());
        }
        if (i10 != 0) {
            C2257a.f21599c = i10;
        }
        if (i11 == 0) {
            i11 = (C2257a.f21599c * 3) + 48;
        }
        int i13 = i11 + 102;
        C2257a.d = i13;
        if (bArr == null || bArr.length < i13) {
            Locale locale = Locale.ENGLISH;
            Log.d("AECFrameControl", B2.e(C2257a.d, bArr == null ? 0 : bArr.length, "Expected size should be ", ", but got: "), new Object[0]);
            return null;
        }
        ByteBuffer byteBufferOrder2 = ByteBuffer.wrap(bArr).order(ByteOrder.nativeOrder());
        C2257a.C0295a[] c0295aArr2 = new C2257a.C0295a[3];
        while (i12 < 3) {
            C2257a.C0295a c0295a3 = new C2257a.C0295a();
            c0295aArr2[i12] = c0295a3;
            c0295a3.f21601a = byteBufferOrder2.getLong();
            c0295aArr2[i12].b = byteBufferOrder2.getFloat();
            c0295aArr2[i12].f21602c = byteBufferOrder2.getFloat();
            C2257a.C0295a c0295a4 = c0295aArr2[i12];
            byteBufferOrder2.getFloat();
            c0295a4.getClass();
            i12++;
        }
        byteBufferOrder2.position(i11);
        return new C2257a(c0295aArr2, byteBufferOrder2.getFloat());
    }

    @JacocoIgnore(ignore = false, key = "!isSupportFlashScreenHalo", type = 0)
    public static C2259c b(CaptureResult captureResult) {
        return C2259c.a((byte[]) d6.K.j(captureResult, d6.I.f20756U, 47806));
    }

    @JacocoForceIgnore
    public static float c(@NonNull CaptureResult captureResult) {
        Float f10 = (Float) d6.K.j(captureResult, d6.I.f20774a, 47806);
        if (f10 == null) {
            return 0.0f;
        }
        return f10.floatValue();
    }

    public static int[] d(CaptureResult captureResult) {
        if (captureResult != null) {
            return (int[]) d6.K.j(captureResult, d6.I.f20711E1, 47806);
        }
        Log.w("CaptureResultUtil", "getHdrCaptureRequestSettings, capture result is null", new Object[0]);
        return new int[0];
    }

    public static int e(CaptureResult captureResult) {
        if (captureResult == null) {
            Log.w("CaptureResultUtil", "getHdrCheckerAdrc, capture result is null", new Object[0]);
            return 0;
        }
        Integer num = (Integer) d6.K.j(captureResult, d6.I.f20791f0, 47806);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static int f(CaptureResult captureResult) {
        if (captureResult == null) {
            Log.w("CaptureResultUtil", "getHdrCheckerSceneType, capture result is null", new Object[0]);
            return 0;
        }
        Integer num = (Integer) d6.K.j(captureResult, d6.I.f20788e0, 47806);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static byte[] g(CaptureResult captureResult) {
        if (captureResult != null) {
            return (byte[]) d6.K.j(captureResult, d6.I.f20782c0, 47806);
        }
        Log.w("CaptureResultUtil", "getHdrCheckerValues, capture result is null", new Object[0]);
        return new byte[0];
    }

    public static int h(CaptureResult captureResult) {
        if (captureResult == null) {
            Log.w("CaptureResultUtil", "getHdrDetectedScene, capture result is null", new Object[0]);
            return 0;
        }
        Byte b = (Byte) d6.K.j(captureResult, d6.I.f20744Q, 57005);
        if (b != null) {
            return b.byteValue();
        }
        return 0;
    }

    public static byte[] i(CaptureResult captureResult) {
        if (captureResult != null) {
            return (byte[]) d6.K.j(captureResult, d6.I.f20786d1, 47806);
        }
        Log.w("CaptureResultUtil", "getSuperNightCheckerEv, capture result is null", new Object[0]);
        return new byte[0];
    }

    @JacocoIgnore(ignore = false, key = "isLLSSupported", type = 2)
    public static boolean j(CaptureResult captureResult) {
        Integer num = (Integer) d6.K.j(captureResult, d6.I.f20739O0, 57005);
        return num != null && num.intValue() == 1;
    }

    @JacocoIgnore(ignore = false, key = "isSupportP2done", type = 2)
    public static boolean k(CaptureResult captureResult) {
        int[] iArr = (int[]) d6.K.j(captureResult, d6.I.f20771Z, 57005);
        return iArr != null && iArr.length > 0 && iArr[0] == 1;
    }

    @JacocoIgnore(ignore = false, key = "isRemosaicDetecedSupported", type = 2)
    public static boolean l(CaptureResult captureResult) {
        Boolean bool = (Boolean) d6.K.j(captureResult, d6.I.f20841s0, 47806);
        Log.d("CaptureResultUtil", "isRemosaicDetected: " + bool, new Object[0]);
        return bool != null && bool.booleanValue();
    }

    @JacocoIgnore(ignore = false, key = "isMTKPlatform", type = 1)
    public static Integer m(CaptureResult captureResult) {
        Integer num = (Integer) d6.K.j(captureResult, d6.I.f20854w, 47806);
        Log.d("CaptureResultUtil", A.W.e("isSpecshotDetected: ", num), new Object[0]);
        return num;
    }

    public static boolean n() {
        return f6804a.contains(C3594c.f29861g);
    }

    public static boolean o(CaptureResult captureResult) {
        if (captureResult == null) {
            LogC.v("CaptureResultUtil", "isZslHdrEnabled, capture result is null", new Object[0]);
            return false;
        }
        Integer num = (Integer) d6.K.j(captureResult, d6.I.f20703C1, 57005);
        return num != null && num.intValue() == 1;
    }
}

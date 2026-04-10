package Ae;

import Cg.p;
import Vg.d;
import af.C1192i;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.InputDevice;
import android.view.KeyEvent;
import bf.C1372b;
import bf.C1373c;
import bf.C1374d;
import bf.C1375e;
import cf.AbstractC1444a;
import cf.AbstractC1446c;
import com.android.camera.log.Log;
import com.hannto.laser.HanntoError;
import com.xiaomi.onetrack.util.ab;
import f.C2286a;
import f.C2287b;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.util.Locale;
import kotlin.jvm.internal.C2855c;
import kotlin.jvm.internal.H;
import kotlin.jvm.internal.l;
import m7.AbstractC2963c;
import o3.C3081d;
import o3.C3083f;
import p3.C3133a;
import p3.e;
import p3.h;
import p3.j;
import p3.n;
import p3.o;
import p3.q;
import p3.s;
import p3.t;
import rg.AbstractC3250C;
import rg.AbstractC3275w;
import rg.J;
import rg.q0;
import xcrash.g;

/* JADX INFO: loaded from: classes6.dex */
public class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Boolean f919a;

    public static final byte b(char c6) {
        if (c6 < '~') {
            return d.b[c6];
        }
        return (byte) 0;
    }

    public static boolean c(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return p.Q(lowerCase, "17 ultra by leica", false);
    }

    public static boolean d(String str) {
        if (str == null) {
            str = "";
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        l.e(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return p.Q(lowerCase, "leitzphone powered by xiaomi", false);
    }

    public static String e(String str, String str2) {
        return (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) ? "" : TextUtils.isEmpty(str) ? str2 : androidx.concurrent.futures.a.g(str, str2);
    }

    public static byte[] f(byte b) {
        int i10 = b & 255;
        if (i10 >= 128) {
            try {
                return (i10 == 129 || i10 == 141 || i10 == 143 || i10 == 144 || i10 == 157) ? new byte[]{32} : new String(new byte[]{b}, "cp1252").getBytes("UTF-8");
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return new byte[]{b};
    }

    public static final long g(InputStream inputStream, OutputStream out, int i10) throws IOException {
        l.f(inputStream, "<this>");
        l.f(out, "out");
        byte[] bArr = new byte[i10];
        int i11 = inputStream.read(bArr);
        long j10 = 0;
        while (i11 >= 0) {
            out.write(bArr, 0, i11);
            j10 += (long) i11;
            i11 = inputStream.read(bArr);
        }
        return j10;
    }

    public static p3.g h(C3081d c3081d, C3083f operationProvider) {
        int i10 = c3081d.f27063a;
        switch (i10) {
            case 1:
                return new e(c3081d, operationProvider);
            case 2:
                return new p3.p(c3081d, operationProvider);
            case 3:
                return new o(c3081d, operationProvider);
            case 4:
                return new h(c3081d, operationProvider);
            case 5:
                l.f(operationProvider, "operationProvider");
                return new p3.l(c3081d, operationProvider);
            case 6:
                l.f(operationProvider, "operationProvider");
                return new t(c3081d, operationProvider);
            default:
                switch (i10) {
                    case 20:
                        return new s(c3081d, operationProvider);
                    case 21:
                        return new j(c3081d, operationProvider);
                    case 22:
                        return new C3133a(c3081d, operationProvider);
                    case 23:
                        return new n(c3081d, operationProvider);
                    case 24:
                        return new q(c3081d, operationProvider);
                    default:
                        throw new IllegalArgumentException("unknown operation type.");
                }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: lf.p */
    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC1188e i(InterfaceC1188e interfaceC1188e, InterfaceC1188e interfaceC1188e2, lf.p pVar) {
        l.f(pVar, "<this>");
        if (pVar instanceof AbstractC1444a) {
            return ((AbstractC1444a) pVar).create(interfaceC1188e, interfaceC1188e2);
        }
        InterfaceC1191h context = interfaceC1188e2.getContext();
        return context == C1192i.f10857a ? new C1372b(interfaceC1188e2, interfaceC1188e, pVar) : new C1373c(interfaceC1188e2, context, pVar, interfaceC1188e);
    }

    public static final int j(InputDevice inputDevice) {
        if (inputDevice == null) {
            return 0;
        }
        return inputDevice.getProductId() | (inputDevice.getVendorId() << 16);
    }

    public static final int k(int i10, int i11, int i12) {
        if (i12 > 0) {
            if (i10 >= i11) {
                return i11;
            }
            int i13 = i11 % i12;
            if (i13 < 0) {
                i13 += i12;
            }
            int i14 = i10 % i12;
            if (i14 < 0) {
                i14 += i12;
            }
            int i15 = (i13 - i14) % i12;
            if (i15 < 0) {
                i15 += i12;
            }
            return i11 - i15;
        }
        if (i12 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if (i10 <= i11) {
            return i11;
        }
        int i16 = -i12;
        int i17 = i10 % i16;
        if (i17 < 0) {
            i17 += i16;
        }
        int i18 = i11 % i16;
        if (i18 < 0) {
            i18 += i16;
        }
        int i19 = (i17 - i18) % i16;
        if (i19 < 0) {
            i19 += i16;
        }
        return i11 + i19;
    }

    public static String l(RectF[] rectFArr) {
        if (rectFArr == null || rectFArr.length <= 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("size:" + rectFArr.length + "  value:");
        for (RectF rectF : rectFArr) {
            if (rectF != null) {
                sb2.append("[" + Math.abs(rectF.left) + ab.b + Math.abs(rectF.top) + ab.b + Math.abs(rectF.right) + ab.b + Math.abs(rectF.bottom) + "] ");
            }
        }
        return sb2.toString();
    }

    public static InterfaceC1188e m(InterfaceC1188e interfaceC1188e) {
        InterfaceC1188e<Object> interfaceC1188eIntercepted;
        l.f(interfaceC1188e, "<this>");
        AbstractC1446c abstractC1446c = interfaceC1188e instanceof AbstractC1446c ? (AbstractC1446c) interfaceC1188e : null;
        return (abstractC1446c == null || (interfaceC1188eIntercepted = abstractC1446c.intercepted()) == null) ? interfaceC1188e : interfaceC1188eIntercepted;
    }

    public static final boolean n(AbstractC3250C abstractC3250C) {
        l.f(abstractC3250C, "<this>");
        return abstractC3250C.G0() instanceof AbstractC3275w;
    }

    public static final boolean o(KeyEvent event) {
        l.f(event, "event");
        InputDevice device = event.getDevice();
        l.e(device, "getDevice(...)");
        try {
            Method method = device.getClass().getMethod("isXiaomiStylus", null);
            l.e(method, "getMethod(...)");
            Object objInvoke = method.invoke(device, null);
            l.d(objInvoke, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) objInvoke).intValue() > 0;
        } catch (Exception e) {
            Log.d("CameraInputDeviceUtil", "isXiaomiStylus method: error:", e);
            return false;
        }
    }

    public static final C2855c p(Object[] array) {
        l.f(array, "array");
        return new C2855c(array);
    }

    public static final J q(AbstractC3250C abstractC3250C) {
        l.f(abstractC3250C, "<this>");
        q0 q0VarG0 = abstractC3250C.G0();
        if (q0VarG0 instanceof AbstractC3275w) {
            return ((AbstractC3275w) q0VarG0).b;
        }
        if (q0VarG0 instanceof J) {
            return (J) q0VarG0;
        }
        throw new We.h();
    }

    public static final byte[] r(InputStream inputStream) throws IOException {
        l.f(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        g(inputStream, byteArrayOutputStream, 8192);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        l.e(byteArray, "toByteArray(...)");
        return byteArray;
    }

    public static final J s(AbstractC3250C abstractC3250C) {
        l.f(abstractC3250C, "<this>");
        q0 q0VarG0 = abstractC3250C.G0();
        if (q0VarG0 instanceof AbstractC3275w) {
            return ((AbstractC3275w) q0VarG0).f28034c;
        }
        if (q0VarG0 instanceof J) {
            return (J) q0VarG0;
        }
        throw new We.h();
    }

    public static Object t(lf.p pVar, Object obj, InterfaceC1188e interfaceC1188e) {
        InterfaceC1188e c1375e;
        l.f(pVar, "<this>");
        InterfaceC1191h context = interfaceC1188e.getContext();
        if (context == C1192i.f10857a) {
            l.d(interfaceC1188e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            c1375e = new C1374d(interfaceC1188e);
        } else {
            l.d(interfaceC1188e, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
            c1375e = new C1375e(interfaceC1188e, context);
        }
        H.d(2, pVar);
        return pVar.mo1invoke(obj, c1375e);
    }

    public G1.l a(AbstractC2963c abstractC2963c) throws HanntoError {
        int i10 = 3;
        boolean z4 = abstractC2963c instanceof C2286a;
        f.d dVar = f.d.f21740g;
        if (z4) {
            byte[] bytes = "cmd json \n".getBytes();
            int length = bytes.length;
            byte[] bArr = abstractC2963c.f24108a;
            byte[] bArr2 = new byte[length + bArr.length];
            System.arraycopy(bytes, 0, bArr2, 0, bytes.length);
            System.arraycopy(bArr, 0, bArr2, bytes.length, bArr.length);
            return new G1.l(dVar.b(bArr2), i10);
        }
        if (!(abstractC2963c instanceof C2287b)) {
            return null;
        }
        C2287b c2287b = (C2287b) abstractC2963c;
        I.b bVar = c2287b.f21737j;
        String str = c2287b.f21735h;
        try {
            bVar.onProgressChange(true, 0, null);
            FileInputStream fileInputStream = new FileInputStream(str);
            long length2 = new File(str).length();
            int iCeil = (int) Math.ceil((length2 * 1.0d) / ((double) 8003));
            byte[] bArr3 = new byte[8003];
            int i11 = 1;
            for (int i12 = fileInputStream.read(bArr3); i12 > 0; i12 = fileInputStream.read(bArr3)) {
                N8.b.b("totalBytes = " + length2 + " totalPacageCount = " + iCeil, new Object[0]);
                N8.b.a("开始发送第" + i11 + "包 总包数 = " + iCeil);
                int i13 = c2287b.f21736i;
                if (i12 < 8003) {
                    byte[] bArr4 = new byte[i12];
                    System.arraycopy(bArr3, 0, bArr4, 0, i12);
                    dVar.b(Ag.c.i(i12, i13, bArr4));
                } else {
                    dVar.b(Ag.c.i(i12, i13, bArr3));
                }
                bVar.onProgressChange(true, (int) ((i11 * 100.0f) / iCeil), null);
                i11++;
            }
            fileInputStream.close();
            return new G1.l(new byte[]{1}, 3);
        } catch (Exception e) {
            e.printStackTrace();
            throw new HanntoError(e);
        }
    }
}

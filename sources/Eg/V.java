package Eg;

import A.M2;
import Jg.C0897d;
import Jg.C0898e;
import Jg.C0899f;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import android.content.Context;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.common.base.Ascii;
import com.xiaomi.camera.basic.Global;
import java.util.Iterator;
import s0.C3290b;
import s0.C3294f;
import t9.C3371a;

/* JADX INFO: loaded from: classes6.dex */
public final class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f2440a = -1;

    public V(qg.l storageManager) {
        kotlin.jvm.internal.l.f(storageManager, "storageManager");
        storageManager.f();
    }

    public static final String a(int i10) {
        return i10 != 0 ? i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "none" : "fresh_beauty" : "3D_face_beauty" : "original_beauty" : "hydrating_beauty" : "textural_beauty";
    }

    public static final String b(Object obj) {
        if (obj instanceof Boolean) {
            return c(((Boolean) obj).booleanValue());
        }
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public static final String c(boolean z4) {
        return z4 ? "on" : "off";
    }

    public static final String d(int i10) {
        return i10 == 0 ? "0+" : (i10 <= 0 || Math.abs(i10) >= 10) ? (i10 >= 0 || Math.abs(i10) >= 10) ? androidx.concurrent.futures.a.e((i10 / 10) * 10, "+") : "-1+" : "1+";
    }

    public static int e() {
        int i10 = f2440a;
        if (i10 > 0) {
            return i10;
        }
        int iE = Wb.f.e("camera_touch_edge_slop", -1);
        if (iE == -1) {
            Context context = Global.getContext();
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            float f10 = displayMetrics.widthPixels / displayMetrics.xdpi;
            float f11 = displayMetrics.heightPixels / displayMetrics.ydpi;
            f2440a = context.getResources().getDimensionPixelSize(((float) Math.sqrt((double) ((f11 * f11) + (f10 * f10)))) < 5.0f ? C3371a.preview_edge_touch_slop_small_screen : C3371a.preview_edge_touch_slop);
        } else {
            f2440a = Math.round(C3294f.f28106l * iE);
        }
        return f2440a;
    }

    public static Rect f(Rect rect, boolean z4) {
        if (!C3290b.S() && !C3290b.L()) {
            return rect;
        }
        Rect rect2 = new Rect(rect);
        int iE = e();
        if (z4) {
            if (rect2.bottom > C3294f.f28100f - C3290b.i()) {
                rect2.bottom = C3294f.f28100f - C3290b.i();
            }
            if (rect2.top < C3290b.H() + C3290b.E()) {
                rect2.top = C3290b.H() + C3290b.E();
            }
        }
        int i10 = rect2.left;
        if (i10 == 0) {
            rect2.left = i10 + iE;
        }
        int i11 = rect2.right;
        if (i11 == C3294f.f28101g) {
            rect2.right = i11 - iE;
        }
        Log.d("EdgeUtil", "getTapableRectWithEdgeSlop: after rect = " + rect2 + ", edgeSlop = " + iE, new Object[0]);
        return rect2;
    }

    public static final void g(InterfaceC1191h interfaceC1191h, Throwable th2) {
        Throwable runtimeException;
        Iterator<D> it = C0897d.f4098a.iterator();
        while (it.hasNext()) {
            try {
                it.next().p(interfaceC1191h, th2);
            } catch (Throwable th3) {
                if (th2 == th3) {
                    runtimeException = th2;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                    M2.c(runtimeException, th2);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            M2.c(th2, new C0898e(interfaceC1191h));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
    }

    public static int h(int i10, int i11) {
        if (i10 > -12 || i11 > -65) {
            return -1;
        }
        return i10 ^ (i11 << 8);
    }

    public static int i(byte[] bArr, int i10, int i11) {
        byte b = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b > -12) {
                return -1;
            }
            return b;
        }
        if (i12 == 1) {
            return h(b, bArr[i10]);
        }
        if (i12 != 2) {
            throw new AssertionError();
        }
        byte b4 = bArr[i10];
        byte b10 = bArr[i10 + 1];
        if (b > -12 || b4 > -65 || b10 > -65) {
            return -1;
        }
        return ((b4 << 8) ^ b) ^ (b10 << 16);
    }

    public static final boolean j(int i10) {
        return i10 == 1 || i10 == 2;
    }

    public static int k(byte[] bArr, int i10, int i11) {
        while (i10 < i11 && bArr[i10] >= 0) {
            i10++;
        }
        if (i10 >= i11) {
            return 0;
        }
        while (i10 < i11) {
            int i12 = i10 + 1;
            byte b = bArr[i10];
            if (b < 0) {
                if (b < -32) {
                    if (i12 >= i11) {
                        return b;
                    }
                    if (b >= -62) {
                        i10 += 2;
                        if (bArr[i12] > -65) {
                        }
                    }
                    return -1;
                }
                if (b < -16) {
                    if (i12 >= i11 - 1) {
                        return i(bArr, i12, i11);
                    }
                    int i13 = i10 + 2;
                    byte b4 = bArr[i12];
                    if (b4 <= -65 && ((b != -32 || b4 >= -96) && (b != -19 || b4 < -96))) {
                        i10 += 3;
                        if (bArr[i13] > -65) {
                        }
                    }
                    return -1;
                }
                if (i12 >= i11 - 2) {
                    return i(bArr, i12, i11);
                }
                int i14 = i10 + 2;
                byte b10 = bArr[i12];
                if (b10 <= -65) {
                    if ((((b10 + 112) + (b << Ascii.FS)) >> 30) == 0) {
                        int i15 = i10 + 3;
                        if (bArr[i14] <= -65) {
                            i10 += 4;
                            if (bArr[i15] > -65) {
                            }
                        }
                    }
                }
                return -1;
            }
            i10 = i12;
        }
        return 0;
    }

    public static final String l(int i10) {
        return i10 == 0 ? SessionDescription.SUPPORTED_SDP_VERSION : d(i10);
    }

    public static final void m(C0843k c0843k, InterfaceC1188e interfaceC1188e, boolean z4) {
        Object obj = C0843k.f2468g.get(c0843k);
        Throwable thE = c0843k.e(obj);
        Object objA = thE != null ? We.l.a(thE) : c0843k.f(obj);
        if (!z4) {
            interfaceC1188e.resumeWith(objA);
            return;
        }
        kotlin.jvm.internal.l.d(interfaceC1188e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C0899f c0899f = (C0899f) interfaceC1188e;
        InterfaceC1188e<T> interfaceC1188e2 = c0899f.e;
        InterfaceC1191h context = interfaceC1188e2.getContext();
        Object objC = Jg.A.c(context, c0899f.f4102g);
        K0<?> k0C = objC != Jg.A.f4087a ? A.c(interfaceC1188e2, context, objC) : null;
        try {
            interfaceC1188e2.resumeWith(objA);
            We.s sVar = We.s.f9920a;
        } finally {
            if (k0C == null || k0C.k0()) {
                Jg.A.a(context, objC);
            }
        }
    }

    public static final long n(long j10) {
        return (((50 / ((long) 2)) + j10) / 50) * 50;
    }

    public static Pf.a o(rg.n0 n0Var, boolean z4, boolean z7, Of.z zVar, int i10) {
        boolean z10 = (i10 & 1) != 0 ? false : z4;
        boolean z11 = (i10 & 2) != 0 ? false : z7;
        if ((i10 & 4) != 0) {
            zVar = null;
        }
        return new Pf.a(n0Var, z11, z10, zVar != null ? Jg.i.z(zVar) : null, 34);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String p(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            switch (iHashCode) {
                case 52:
                    if (str.equals("4")) {
                        return "480p";
                    }
                    break;
                case 53:
                    if (str.equals("5")) {
                        return "720p";
                    }
                    break;
                case 54:
                    if (str.equals("6")) {
                        return "1080p";
                    }
                    break;
                case 55:
                    if (str.equals("7")) {
                        return "2.8k";
                    }
                    break;
                case 56:
                    if (str.equals("8")) {
                        return "4k";
                    }
                    break;
                default:
                    switch (iHashCode) {
                        case 1567006:
                            if (str.equals("3001")) {
                                return "8k";
                            }
                            break;
                        case 1652600:
                            if (str.equals("6,24")) {
                                return "1080p-24fps";
                            }
                            break;
                        case 1652720:
                            if (str.equals("6,60")) {
                                return "1080p-60fps";
                            }
                            break;
                        case 1712182:
                            if (str.equals("8,24")) {
                                return "4k-24fps";
                            }
                            break;
                        case 1712302:
                            if (str.equals("8,60")) {
                                return "4k-60fps";
                            }
                            break;
                    }
                    break;
            }
        }
        return "others";
    }
}

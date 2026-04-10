package Y;

import A.N;
import A.S;
import Y.c;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.android.camera.R;
import com.android.camera.data.data.m;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import e0.q;
import f0.u0;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Optional;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f10219f = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f10220g = {-1, 1023410176};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static float[] f10221h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f10222i;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10224c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10223a = false;
    public boolean b = false;
    public int d = 1;
    public int e = -1;

    /* JADX INFO: renamed from: Y.a$a, reason: collision with other inner class name */
    public static class C0140a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f10225a;
        public boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f10226c;
        public boolean d;
        public boolean e;
    }

    static {
        HashMap map = new HashMap();
        f10222i = map;
        Integer numValueOf = Integer.valueOf(R.color.alpha12_black);
        Integer numValueOf2 = Integer.valueOf(R.color.white_alpha_12);
        map.put(numValueOf, numValueOf2);
        Integer numValueOf3 = Integer.valueOf(R.color.alpha24_black);
        Integer numValueOf4 = Integer.valueOf(R.color.white_alpha_24);
        map.put(numValueOf3, numValueOf4);
        Integer numValueOf5 = Integer.valueOf(R.color.alpha30_black);
        Integer numValueOf6 = Integer.valueOf(R.color.white_alpha_30);
        map.put(numValueOf5, numValueOf6);
        Integer numValueOf7 = Integer.valueOf(R.color.alpha36_black);
        Integer numValueOf8 = Integer.valueOf(R.color.white_alpha_36);
        map.put(numValueOf7, numValueOf8);
        Integer numValueOf9 = Integer.valueOf(R.color.alpha48_black);
        Integer numValueOf10 = Integer.valueOf(R.color.white_alpha_48);
        map.put(numValueOf9, numValueOf10);
        Integer numValueOf11 = Integer.valueOf(R.color.alpha60_black);
        Integer numValueOf12 = Integer.valueOf(R.color.white_alpha_60);
        map.put(numValueOf11, numValueOf12);
        Integer numValueOf13 = Integer.valueOf(R.color.alpha80_black);
        Integer numValueOf14 = Integer.valueOf(R.color.white_alpha_80);
        map.put(numValueOf13, numValueOf14);
        Integer numE = N.e(R.color.white_alpha_90, map, Integer.valueOf(R.color.alpha90_black), R.color.black);
        Integer numValueOf15 = Integer.valueOf(R.color.white);
        map.put(numE, numValueOf15);
        map.put(Integer.valueOf(R.color.white_alpha_6), Integer.valueOf(R.color.alpha6_black));
        map.put(numValueOf2, numValueOf);
        map.put(numValueOf4, numValueOf3);
        map.put(numValueOf6, numValueOf5);
        map.put(numValueOf8, numValueOf7);
        map.put(numValueOf10, numValueOf9);
        map.put(numValueOf12, numValueOf11);
        map.put(numValueOf14, numValueOf13);
        map.put(numValueOf15, Integer.valueOf(R.color.grey));
    }

    public static ColorFilter c(int i10, boolean z4) {
        return e(i10, (f10219f.b && z4) ? false : true);
    }

    public static ColorFilter d(int i10, boolean z4, float[] fArr) {
        if (z4) {
            return new PorterDuffColorFilter(i10, PorterDuff.Mode.MULTIPLY);
        }
        float[] fArr2 = {fArr[0], fArr[1], fArr[2], fArr[3]};
        float[] fArr3 = {Color.red(i10) / 255.0f, Color.green(i10) / 255.0f, Color.blue(i10) / 255.0f, Color.alpha(i10) / 255.0f};
        float f10 = fArr[7];
        float f11 = fArr2[0];
        float f12 = fArr2[1];
        float f13 = fArr2[2];
        float f14 = fArr2[3];
        float f15 = fArr3[0];
        float f16 = fArr3[1];
        float f17 = fArr3[2];
        float f18 = fArr3[3];
        float f19 = f11 == 0.0f ? 0.0f : f15 / f11;
        float f20 = f12 == 0.0f ? 0.0f : f16 / f12;
        float f21 = f13 == 0.0f ? 0.0f : f17 / f13;
        float f22 = f14 == 0.0f ? 0.0f : f18 / (f14 - f10);
        return new ColorMatrixColorFilter(new float[]{f19, 0.0f, 0.0f, 0.0f, f11 == 0.0f ? f15 * 255.0f : 0.0f, 0.0f, f20, 0.0f, 0.0f, f12 == 0.0f ? f16 * 255.0f : 0.0f, 0.0f, 0.0f, f21, 0.0f, f13 == 0.0f ? f17 * 255.0f : 0.0f, 0.0f, 0.0f, 0.0f, f22, f14 == 0.0f ? 0.0f : (-f10) * f22 * 255.0f});
    }

    public static ColorFilter e(int i10, boolean z4) {
        if (f10221h == null) {
            int length = f10220g.length;
            f10221h = new float[length * 4];
            for (int i11 = 0; i11 < length; i11++) {
                float[] fArr = f10221h;
                int i12 = i11 * 4;
                fArr[i12] = Color.red(r0[i11]) / 255.0f;
                fArr[i12 + 1] = Color.green(r0[i11]) / 255.0f;
                fArr[i12 + 2] = Color.blue(r0[i11]) / 255.0f;
                fArr[i12 + 3] = Color.alpha(r0[i11]) / 255.0f;
            }
            f10221h[r0.length - 1] = 0.24f;
        }
        return d(i10, z4, f10221h);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportDynamicSurfaceView", type = 0)
    public static boolean g() {
        boolean z4 = C3593b.f29847h;
        return !C3593b.C0436b.f29857a.o0();
    }

    public static void n(int i10, boolean z4, boolean z7, boolean z10, boolean z11) {
        boolean z12 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.p3()) {
            C0140a c0140a = new C0140a();
            c0140a.f10225a = i10;
            c0140a.b = z4;
            c0140a.f10226c = z7;
            c0140a.e = z10;
            c0140a.d = z11;
            WeakReference<c.a> weakReference = c.f10229c.b;
            c.a aVar = weakReference == null ? null : weakReference.get();
            if (aVar != null) {
                aVar.ah(c0140a);
            }
        }
    }

    public final float a() {
        int i10 = (this.d + 1) % 2;
        this.d = i10;
        float f10 = this.f10224c - (i10 / 1000.0f);
        Log.i("FlashHalo", S.e(f10, "getHaloBrightness: brightness = "), new Object[0]);
        return f10;
    }

    @JacocoIgnore(ignore = false, key = "isNeedIncreaseBrightnessWithHalo", type = 0)
    public final float b() {
        this.d = (this.d + 1) % 2;
        q qVarF = Z.a.f();
        return (qVarF.B(qVarF.f21573r) == 162 ? 0.78431374f : 1.0f) - (this.d / 1000.0f);
    }

    public final int f(int i10) {
        return m() ? d.f10231c.a(((Integer) Optional.ofNullable((Integer) f10222i.get(Integer.valueOf(i10))).orElse(Integer.valueOf(i10))).intValue(), false) : d.f10231c.a(i10, false);
    }

    public final boolean h() {
        if (m.q()) {
            return false;
        }
        return this.b;
    }

    public final boolean i() {
        if (m.q()) {
            return false;
        }
        int iB = ((u0) Z.a.i().v(u0.class)).b();
        if (C3294f.t() && iB == 0) {
            return false;
        }
        if (C3294f.w() && iB == 4) {
            return false;
        }
        return h();
    }

    public final boolean j() {
        u0 u0Var = (u0) Z.a.i().v(u0.class);
        if (u0Var == null) {
            return m();
        }
        int iB = u0Var.b();
        if (!C3294f.w() || iB == 3) {
            return m();
        }
        return false;
    }

    public final boolean k() {
        u0 u0Var = (u0) Z.a.i().v(u0.class);
        if (u0Var == null) {
            return h();
        }
        int iB = u0Var.b();
        if (!C3294f.w() || iB == 3) {
            return h();
        }
        return false;
    }

    public final boolean l() {
        u0 u0Var = (u0) Z.a.i().v(u0.class);
        if (u0Var == null) {
            return h();
        }
        int iB = u0Var.b();
        if (C3294f.w() && iB == 4) {
            return false;
        }
        return h();
    }

    public final boolean m() {
        if (!m.q()) {
            return this.b;
        }
        if (this.b) {
            return !C3290b.Q();
        }
        return false;
    }
}

package com.android.camera.module;

import com.android.camera.jacoco.JacocoIgnore;

/* JADX INFO: loaded from: classes2.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f15593a = 160;

    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public static boolean a(int i10) {
        return i10 == 163 || i10 == 171 || i10 == 173 || i10 == 175 || i10 == 186 || i10 == 205 || i10 == 182 || i10 == 228 || i10 == 225;
    }

    public static boolean b(int i10) {
        return i10 == 212;
    }

    @Deprecated
    public static boolean c() {
        return f15593a == 163;
    }

    @Deprecated
    public static boolean d() {
        int i10;
        return c() || k() || n() || (i10 = f15593a) == 175 || m(i10);
    }

    public static boolean e(int i10) {
        return i10 == 163 || i10 == 167 || i10 == 175 || i10 == 182 || i10 == 184 || i10 == 186 || i10 == 188 || i10 == 205 || i10 == 224 || i10 == 225 || i10 == 228 || i10 == 229;
    }

    public static boolean f() {
        return f15593a == 227;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFastMotionMode", type = 0)
    public static boolean g() {
        return f15593a == 169;
    }

    public static boolean h(int i10) {
        return i10 == 179 || i10 == 182 || i10 == 185 || i10 == 189 || i10 == 213 || i10 == 217 || i10 == 207 || i10 == 208;
    }

    public static boolean i() {
        return f15593a == 171;
    }

    @JacocoIgnore(ignore = false, key = "supportProMode", type = 0)
    public static boolean j() {
        return k() || l();
    }

    @JacocoIgnore(ignore = false, key = "supportProMode", type = 0)
    public static boolean k() {
        return f15593a == 167;
    }

    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public static boolean l() {
        int i10 = f15593a;
        return i10 == 180 || i10 == 164;
    }

    @JacocoIgnore(ignore = false, key = "isStreetSupport", type = 0)
    public static boolean m(int i10) {
        return i10 == 225 || i10 == 229;
    }

    @JacocoIgnore(ignore = false, key = "isSupportedSuperNightScene", type = 0)
    public static boolean n() {
        return f15593a == 173;
    }

    public static boolean o(int i10) {
        return i10 == 164 || i10 == 167 || i10 == 169 || i10 == 180 || i10 == 225 || i10 == 229;
    }
}

package com.android.camera.effect;

import A.B2;
import A.C0597n0;
import A.C0644w3;
import A.Q2;
import A3.C0737w0;
import D5.e;
import Fe.b;
import P0.d;
import P9.B;
import V1.A;
import W0.C1110b;
import W0.h;
import W0.i;
import W0.j;
import W0.k;
import W0.l;
import W0.m;
import W0.n;
import W0.o;
import W0.p;
import W0.q;
import W0.x;
import W0.y;
import Wb.f;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextUtils;
import android.util.SparseArray;
import b0.C1329w;
import b0.P;
import com.android.camera.R;
import com.android.camera.data.data.runing.ComponentRunningTiltValue;
import com.android.camera.data.data.v;
import com.android.camera.effect.renders.C;
import com.android.camera.effect.renders.C1474c;
import com.android.camera.effect.renders.C1476e;
import com.android.camera.effect.renders.D;
import com.android.camera.effect.renders.E;
import com.android.camera.effect.renders.g;
import com.android.camera.effect.renders.t;
import com.android.camera.effect.renders.u;
import com.android.camera.effect.renders.w;
import com.android.camera.effect.renders.z;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.android.camera.ui.e0;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.filter.CvShadingRender;
import com.android.camera2.compat.theme.custom.cv.filter.CvStyleFilterRender;
import com.android.camera2.compat.theme.custom.cv.filter.MadridEffectRender;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.BlackSoftEffectRender;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.SoftFocusEffectRender;
import com.android.camera2.compat.theme.custom.cv.filter.softfilter.WhiteSoftEffectRender;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import defpackage.C0491;
import f0.u0;
import f6.C2336a;
import f6.InterfaceC2342g;
import fd.C2589a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Optional;
import n9.C3012E;
import s0.C3290b;
import s0.C3294f;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class EffectController {

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static volatile EffectController f12927G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final int[] f12928H = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final ArrayList f12929A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public ArrayList f12930B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final HashMap f12931C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public WeakReference<e0> f12932D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public Ie.b f12933E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Object f12934F;
    public float b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f12938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f12939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f12940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f12941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f12942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f12943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f12944m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f12945n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Bitmap f12946o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Bitmap f12947p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f12948q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f12949r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f12950s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f12951t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f12952u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f12953v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f12954w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f12955x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final P0.c f12956y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final SparseArray<ArrayList<d>> f12957z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f12935a = new float[2];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f12936c = -1;
    public int d = d.f6479w;
    public int e = d.f6481y;

    public interface a {
        void b(int... iArr);
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f12958a;
        public String b;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f12959a;
        public static final c b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final c f12960c;
        public static final c d;
        public static final /* synthetic */ c[] e;

        static {
            c cVar = new c("NONE", 0);
            f12959a = cVar;
            c cVar2 = new c("BLACK_SOFT", 1);
            b = cVar2;
            c cVar3 = new c("WHITE_SOFT", 2);
            f12960c = cVar3;
            c cVar4 = new c("SOFT_FOCUS", 3);
            d = cVar4;
            e = new c[]{cVar, cVar2, cVar3, cVar4};
        }

        public c() {
            throw null;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) e.clone();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x081b  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0856  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x088c  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0bed  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0c26  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x0c2b  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0f27  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0ff7  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x109a A[LOOP:6: B:373:0x1098->B:374:0x109a, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public EffectController() {
        y[] yVarArr;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        y[] yVarArr2;
        int i15;
        int i16;
        int i17;
        C3593b c3593b;
        int iU0;
        C0491 c0491;
        int i18;
        int i19;
        ArrayList<d> arrayListA;
        C3593b c3593b2;
        int iU02;
        ArrayList<d> arrayList;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int length;
        int i25;
        int i26;
        int length2;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37 = d.f6464V;
        this.f12937f = i37;
        this.f12938g = d.f6465W;
        this.f12939h = d.f6466Y;
        this.f12943l = SessionDescription.SUPPORTED_SDP_VERSION;
        this.f12948q = 100;
        this.f12949r = 100;
        this.f12950s = 100;
        this.f12951t = 100;
        this.f12952u = 100;
        this.f12953v = 0;
        this.f12954w = 0;
        this.f12956y = new P0.c();
        this.f12929A = new ArrayList();
        this.f12931C = new HashMap();
        this.f12934F = new Object();
        this.f12944m = C();
        SparseArray<ArrayList<d>> sparseArray = new SparseArray<>(6);
        this.f12957z = sparseArray;
        ArrayList<d> arrayList2 = new ArrayList<>();
        y[] yVarArrD = x.d(W0.c.f9484h);
        arrayList2.add(new d(i37, 0, 0, 0));
        int length3 = yVarArrD.length;
        int i38 = 0;
        int i39 = 1;
        while (i38 < length3) {
            arrayList2.add(new d(d.b(14, yVarArrD[i38].ordinal()), 0, 0, i39));
            i38++;
            i39++;
        }
        sparseArray.put(14, arrayList2);
        SparseArray<ArrayList<d>> sparseArray2 = this.f12957z;
        ArrayList<d> arrayList3 = new ArrayList<>();
        y[] yVarArrD2 = x.d(W0.c.f9480a);
        arrayList3.add(new d(d.f6479w, 0, 0, 0));
        int i40 = 1;
        for (y yVar : yVarArrD2) {
            if (yVar != y.f9654i0) {
                arrayList3.add(new d(d.b(5, yVar.ordinal()), 0, 0, i40));
                i40++;
            }
        }
        sparseArray2.put(5, arrayList3);
        SparseArray<ArrayList<d>> sparseArray3 = this.f12957z;
        ArrayList<d> arrayList4 = new ArrayList<>();
        arrayList4.add(new d(d.f6467j, 0, 0, 0));
        arrayList4.add(new d(d.f6468k, 0, 0, 1));
        d dVar = new d(d.f6469l, 0, 0, 2);
        dVar.f6485g = true;
        arrayList4.add(dVar);
        d dVar2 = new d(d.f6470m, 0, 0, 3);
        dVar2.f6485g = true;
        arrayList4.add(dVar2);
        arrayList4.add(new d(d.f6471n, 0, 0, 4));
        arrayList4.add(new d(d.f6473p, 0, 0, 5));
        arrayList4.add(new d(d.f6476s, 0, 0, 6));
        sparseArray3.put(0, arrayList4);
        SparseArray<ArrayList<d>> sparseArray4 = this.f12957z;
        ArrayList<d> arrayList5 = new ArrayList<>();
        d dVar3 = new d(d.f6479w, R.string.fcm, R.drawable.color_effect_new_image_none, 0);
        dVar3.f6484f = 1;
        arrayList5.add(dVar3);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b3 = C3593b.C0436b.f29857a;
        int[] iArrT0 = c3593b3.e.T0();
        y[] yVarArrC = x.c(iArrT0);
        boolean z7 = c3593b3.e.U0() == 5;
        if (Arrays.stream(iArrT0).anyMatch(new e(1))) {
            yVarArr = (z7 ? P0.a.f6416c0 : P0.a.f6419f).b;
        } else if (Arrays.stream(iArrT0).anyMatch(new l(0))) {
            yVarArrC = z7 ? x.c(new int[]{2}) : yVarArrC;
            yVarArr = (z7 ? P0.a.f6420f0 : P0.a.f6423h).b;
        } else if (Arrays.stream(iArrT0).anyMatch(new n(0))) {
            yVarArr = (z7 ? P0.a.f6432l0 : P0.a.f6431l).b;
        } else if (Arrays.stream(iArrT0).anyMatch(new o(0))) {
            yVarArr = P0.a.f6403E0.b;
        } else if (Arrays.stream(iArrT0).anyMatch(new p(0)) || Arrays.stream(iArrT0).anyMatch(new q(0))) {
            yVarArr = P0.a.f6407I0.b;
        } else {
            yVarArr = (z7 ? P0.a.f6426i0 : P0.a.f6427j).b;
        }
        y[] yVarArr3 = (y[]) Arrays.copyOf(yVarArrC, yVarArrC.length + yVarArr.length);
        System.arraycopy(yVarArr, 0, yVarArr3, yVarArrC.length, yVarArr.length);
        int iU03 = c3593b3.e.U0();
        int i41 = 64;
        int i42 = 66;
        if (iU03 == 6) {
            int i43 = 0;
            int i44 = 0;
            int i45 = 0;
            int i46 = 1;
            for (y yVar2 : yVarArr3) {
                int iOrdinal = yVar2.ordinal();
                if (iOrdinal == 62) {
                    i34 = R.drawable.color_effect_image_original;
                    i35 = R.string.g4s;
                    i43 = 10;
                    i36 = 18;
                } else if (iOrdinal == 66) {
                    i34 = R.drawable.color_effect_image_cold_white;
                    i35 = R.string.g4r;
                    i43 = 8;
                    i36 = 17;
                } else if (iOrdinal == 73) {
                    i36 = 25;
                    i34 = R.drawable.color_effect_image_nature;
                    i35 = R.string.g4u;
                    i43 = 3;
                } else if (iOrdinal != 78) {
                    switch (iOrdinal) {
                        case 84:
                            i36 = 38;
                            i34 = R.drawable.color_effect_image_c_64;
                            i35 = R.string.fbh;
                            i43 = 6;
                            break;
                        case 85:
                            i36 = 39;
                            i35 = R.string.fb1;
                            i34 = R.drawable.color_effect_image_v_5207;
                            i43 = 12;
                            break;
                        case 86:
                            i36 = 40;
                            i35 = R.string.fbe;
                            i34 = R.drawable.color_effect_image_h_400;
                            i43 = 11;
                            break;
                        default:
                            switch (iOrdinal) {
                                case 92:
                                    i43 = 1;
                                    i36 = 33;
                                    i34 = R.drawable.color_effect_image_soft;
                                    i35 = R.string.fb6;
                                    break;
                                case 93:
                                    i35 = R.string.fcd;
                                    i34 = R.drawable.color_effect_image_whitening;
                                    i36 = 34;
                                    i43 = 4;
                                    break;
                                case 94:
                                    i35 = R.string.fb5;
                                    i34 = R.drawable.color_effect_image_bright_shining;
                                    i43 = 7;
                                    i36 = 35;
                                    break;
                                case 95:
                                    i43 = 2;
                                    i35 = R.string.fbf;
                                    i34 = R.drawable.color_effect_image_freshness;
                                    i36 = 36;
                                    break;
                                case 96:
                                    i35 = R.string.fb_;
                                    i34 = R.drawable.color_effect_image_clearness;
                                    i43 = 9;
                                    i36 = 37;
                                    break;
                                default:
                                    i36 = i46;
                                    i35 = i44;
                                    i34 = i45;
                                    break;
                            }
                            break;
                    }
                } else {
                    i34 = R.drawable.color_effect_image_classic;
                    i35 = R.string.fb9;
                    i43 = 5;
                    i36 = 20;
                }
                if (i35 == 0 || i34 == 0) {
                    i44 = i35;
                    i45 = i34;
                    i46 = i36;
                } else {
                    arrayList5.add(new d("NORMAL", 2, yVar2.ordinal(), i35, i34, i43, i36));
                    i46 = 0;
                    i44 = 0;
                    i45 = 0;
                }
            }
        } else {
            int length4 = yVarArr3.length;
            int i47 = 1;
            int i48 = 0;
            int i49 = 0;
            int i50 = 0;
            int i51 = 0;
            int i52 = 0;
            while (i49 < length4) {
                y yVar3 = yVarArr3[i49];
                int iOrdinal2 = yVar3.ordinal();
                if (iOrdinal2 != 62) {
                    if (iOrdinal2 == 64) {
                        i11 = R.string.g4w;
                        i48 = 21;
                        i10 = R.drawable.color_effect_image_oxygen;
                        i12 = i52;
                    } else if (iOrdinal2 == 66) {
                        i10 = R.drawable.color_effect_image_cold_white;
                        i11 = R.string.g4r;
                        i12 = i52;
                        i48 = 19;
                    } else if (iOrdinal2 == 69) {
                        i13 = 47;
                        i11 = R.string.fcb;
                        i10 = R.drawable.color_effect_image_vivid;
                        i12 = i52;
                        i48 = 24;
                    } else if (iOrdinal2 == 73) {
                        i13 = 25;
                        i10 = R.drawable.color_effect_image_nature;
                        i11 = R.string.g4u;
                        i12 = i52;
                        i48 = 23;
                    } else if (iOrdinal2 != 105) {
                        switch (iOrdinal2) {
                            case 78:
                                i48 = 25;
                                i10 = R.drawable.color_effect_image_classic;
                                i11 = R.string.fb9;
                                i12 = i52;
                                i13 = 20;
                                break;
                            case 79:
                                i11 = R.string.fb0;
                                i13 = 11;
                                i10 = R.drawable.color_effect_image_600_f;
                                i12 = i52;
                                i48 = 7;
                                break;
                            case 80:
                                i11 = R.string.fb2;
                                i48 = 8;
                                i10 = R.drawable.color_effect_image_bf_70;
                                i12 = i52;
                                i13 = 12;
                                break;
                            case 81:
                                i13 = 56;
                                i11 = R.string.fc7;
                                i10 = R.drawable.color_effect_image_r_600;
                                i12 = i52;
                                i48 = 9;
                                break;
                            case 82:
                                i13 = 57;
                                i11 = R.string.fc6;
                                i10 = R.drawable.color_effect_image_p_100f;
                                i12 = i52;
                                i48 = 10;
                                break;
                            case 83:
                                i14 = R.drawable.color_effect_image_f_50;
                                i13 = 46;
                                i12 = R.string.fbb;
                                i11 = R.string.fc8;
                                i48 = 11;
                                i10 = i14;
                                break;
                            case 84:
                                i12 = R.string.fbj;
                                i13 = 38;
                                i10 = R.drawable.color_effect_image_c_64;
                                i11 = R.string.fbh;
                                i48 = 12;
                                break;
                            case 85:
                                i12 = R.string.fca;
                                i11 = R.string.fb1;
                                i10 = R.drawable.color_effect_image_v_5207;
                                i48 = 13;
                                i13 = 15;
                                break;
                            case 86:
                                i11 = R.string.fbe;
                                i13 = 16;
                                i10 = R.drawable.color_effect_image_h_400;
                                i12 = i52;
                                i48 = 14;
                                break;
                            case 87:
                                i13 = 58;
                                i12 = R.string.fbl;
                                i11 = R.string.fbw;
                                i10 = R.drawable.color_effect_image_p_160nc;
                                i48 = 15;
                                break;
                            case 88:
                                i14 = R.drawable.color_effect_image_p_400h;
                                i13 = 59;
                                i12 = R.string.fbc;
                                i11 = R.string.fbi;
                                i48 = 16;
                                i10 = i14;
                                break;
                            case 89:
                                i13 = 70;
                                i12 = R.string.fb7;
                                i11 = R.string.fc4;
                                i10 = R.drawable.color_effect_image_c_50d;
                                i48 = 17;
                                break;
                            case 90:
                                i11 = R.string.fc_;
                                i10 = R.drawable.color_effect_image_g_200;
                                i12 = i52;
                                i48 = 18;
                                i13 = 69;
                                break;
                            case 91:
                                i13 = 32;
                                i48 = 1;
                                i12 = i52;
                                i11 = R.string.fbz;
                                i10 = R.drawable.color_effect_image_neutral;
                                break;
                            case 92:
                                i13 = 33;
                                i10 = R.drawable.color_effect_image_soft;
                                i11 = R.string.fb6;
                                i12 = i52;
                                i48 = 2;
                                break;
                            case 93:
                                i11 = R.string.fcd;
                                i10 = R.drawable.color_effect_image_whitening;
                                i13 = 34;
                                i12 = i52;
                                i48 = 3;
                                break;
                            case 94:
                                i11 = R.string.fb5;
                                i10 = R.drawable.color_effect_image_bright_shining;
                                i12 = i52;
                                i48 = 4;
                                i13 = 35;
                                break;
                            case 95:
                                i11 = R.string.fbf;
                                i10 = R.drawable.color_effect_image_freshness;
                                i12 = i52;
                                i48 = 5;
                                i13 = 36;
                                break;
                            case 96:
                                i11 = R.string.fb_;
                                i10 = R.drawable.color_effect_image_clearness;
                                i12 = i52;
                                i48 = 6;
                                i13 = 37;
                                break;
                            default:
                                i13 = i47;
                                i11 = i50;
                                i10 = i51;
                                i12 = i52;
                                break;
                        }
                    } else {
                        i11 = R.string.fs7;
                        i10 = R.drawable.color_effect_image_nature;
                        i48 = 22;
                        i12 = i52;
                        i13 = 19;
                    }
                    i13 = 17;
                } else {
                    i10 = R.drawable.color_effect_image_original;
                    i11 = R.string.g4s;
                    i12 = i52;
                    i48 = 20;
                    i13 = 18;
                }
                if (i11 == 0 || i10 == 0) {
                    i50 = i11;
                    i51 = i10;
                    i47 = i13;
                } else {
                    arrayList5.add(new d("NORMAL", 2, yVar3.ordinal(), i11, i10, i48, i13));
                    Log.v("FilterFactory", "resource=" + i12);
                    i47 = 0;
                    i50 = 0;
                    i51 = 0;
                }
                i49++;
                i52 = i12;
            }
        }
        Collections.sort(arrayList5);
        sparseArray4.put(2, arrayList5);
        this.f12957z.put(10, MiThemeCompat.getImpl().getOperationPopUpNewStyle().getBackBeautyFilterInfo());
        SparseArray<ArrayList<d>> sparseArray5 = this.f12957z;
        ArrayList<d> arrayList6 = new ArrayList<>();
        d dVar4 = new d(d.f6479w, R.string.fcm, R.drawable.color_effect_new_image_none, 0);
        dVar4.f6484f = 1;
        arrayList6.add(dVar4);
        boolean z10 = C3593b.f29847h;
        C3593b c3593b4 = C3593b.C0436b.f29857a;
        int[] iArrT02 = c3593b4.e.T0();
        y[] yVarArrC2 = x.c(iArrT02);
        C0491 c04912 = c3593b4.e;
        boolean z11 = c04912.U0() == 5;
        if (Arrays.stream(iArrT02).anyMatch(new h(2))) {
            yVarArr2 = (z11 ? P0.a.f6414b0 : P0.a.e).b;
        } else if (Arrays.stream(iArrT02).anyMatch(new i(2))) {
            yVarArrC2 = z11 ? x.c(new int[]{2}) : yVarArrC2;
            yVarArr2 = (z11 ? P0.a.f6418e0 : P0.a.f6423h).b;
        } else if (Arrays.stream(iArrT02).anyMatch(new j(1))) {
            yVarArr2 = (z11 ? P0.a.f6430k0 : P0.a.f6423h).b;
        } else if (Arrays.stream(iArrT02).anyMatch(new k(2))) {
            yVarArr2 = P0.a.f6401C0.b;
        } else if (Arrays.stream(iArrT02).anyMatch(new e(3))) {
            yVarArr2 = P0.a.f6404F0.b;
        } else {
            if (!Arrays.stream(iArrT02).anyMatch(new l(2))) {
                yVarArr2 = Arrays.stream(iArrT02).anyMatch(new m(2)) ? P0.a.f6406H0.b : (z11 ? P0.a.f6424h0 : P0.a.f6427j).b;
                y[] yVarArr4 = (y[]) Arrays.copyOf(yVarArrC2, yVarArrC2.length + yVarArr2.length);
                System.arraycopy(yVarArr2, 0, yVarArr4, yVarArrC2.length, yVarArr2.length);
                x.i(yVarArr4, arrayList6);
                if (c04912.U0() == 6) {
                    int length5 = yVarArr4.length;
                    int i53 = 1;
                    int i54 = 0;
                    int i55 = 0;
                    int i56 = 0;
                    int i57 = 0;
                    while (i55 < length5) {
                        y yVar4 = yVarArr4[i55];
                        int iOrdinal3 = yVar4.ordinal();
                        if (iOrdinal3 == 57) {
                            i15 = R.string.f_j;
                            i16 = R.drawable.master_filter_color_flowers_dream;
                            i17 = 8;
                            i54 = 7;
                        } else if (iOrdinal3 == 62) {
                            i16 = R.drawable.color_effect_image_original;
                            i15 = R.string.g4s;
                            i54 = 24;
                            i17 = 18;
                        } else if (iOrdinal3 == i41) {
                            i15 = R.string.g4w;
                            i16 = R.drawable.color_effect_image_oxygen;
                            i54 = 21;
                            i17 = 34;
                        } else if (iOrdinal3 == 66) {
                            i17 = 34;
                            i16 = R.drawable.color_effect_image_cold_white;
                            i15 = R.string.g4r;
                            i54 = 20;
                        } else if (iOrdinal3 == 69) {
                            i17 = 47;
                            i15 = R.string.fcb;
                            i16 = R.drawable.color_effect_image_vivid;
                            i54 = 23;
                        } else if (iOrdinal3 == 73) {
                            i17 = 25;
                            i16 = R.drawable.color_effect_image_nature;
                            i15 = R.string.g4u;
                            i54 = 22;
                        } else if (iOrdinal3 == 76) {
                            i54 = 26;
                            i15 = R.string.fb3;
                            i16 = R.drawable.video_filter_blackgold;
                            i17 = 14;
                        } else if (iOrdinal3 != 105) {
                            switch (iOrdinal3) {
                                case 78:
                                    i54 = 27;
                                    i16 = R.drawable.color_effect_image_classic;
                                    i15 = R.string.fb9;
                                    i17 = 20;
                                    break;
                                case 79:
                                    i15 = R.string.fb0;
                                    i16 = R.drawable.color_effect_image_600_f;
                                    i17 = 11;
                                    i54 = 8;
                                    break;
                                case 80:
                                    i15 = R.string.fb2;
                                    i16 = R.drawable.color_effect_image_bf_70;
                                    i54 = 9;
                                    i17 = 12;
                                    break;
                                case 81:
                                    i17 = 56;
                                    i15 = R.string.fc7;
                                    i16 = R.drawable.color_effect_image_r_600;
                                    i54 = 10;
                                    break;
                                case 82:
                                    i15 = R.string.fc6;
                                    i16 = R.drawable.color_effect_image_p_100f;
                                    i54 = 11;
                                    i17 = 57;
                                    break;
                                case 83:
                                    i17 = 46;
                                    i15 = R.string.fc8;
                                    i16 = R.drawable.color_effect_image_f_50;
                                    i54 = 12;
                                    break;
                                case 84:
                                    i17 = 38;
                                    i16 = R.drawable.color_effect_image_c_64;
                                    i15 = R.string.fbh;
                                    i54 = 13;
                                    break;
                                case 85:
                                    i17 = 39;
                                    i15 = R.string.fb1;
                                    i16 = R.drawable.color_effect_image_v_5207;
                                    i54 = 14;
                                    break;
                                case 86:
                                    i17 = 40;
                                    i15 = R.string.fbe;
                                    i16 = R.drawable.color_effect_image_h_400;
                                    i54 = 15;
                                    break;
                                case 87:
                                    i17 = 58;
                                    i15 = R.string.fbw;
                                    i16 = R.drawable.color_effect_image_p_160nc;
                                    i54 = 16;
                                    break;
                                case 88:
                                    i17 = 59;
                                    i15 = R.string.fbi;
                                    i16 = R.drawable.color_effect_image_p_400h;
                                    i54 = 17;
                                    break;
                                case 89:
                                    i17 = 70;
                                    i15 = R.string.fc4;
                                    i16 = R.drawable.color_effect_image_c_50d;
                                    i54 = 18;
                                    break;
                                case 90:
                                    i17 = 69;
                                    i15 = R.string.fc_;
                                    i16 = R.drawable.color_effect_image_g_200;
                                    i54 = 19;
                                    break;
                                default:
                                    i17 = i53;
                                    i15 = i56;
                                    i16 = i57;
                                    break;
                            }
                        } else {
                            i15 = R.string.fs7;
                            i54 = 25;
                            i16 = R.drawable.color_effect_image_nature;
                            i17 = 19;
                        }
                        if (i15 == 0 || i16 == 0) {
                            i56 = i15;
                            i57 = i16;
                            i53 = i17;
                        } else {
                            arrayList6.add(new d("NORMAL", 15, yVar4.ordinal(), i15, i16, i54, i17));
                            i53 = 0;
                            i56 = 0;
                            i57 = 0;
                        }
                        i55++;
                        i41 = 64;
                    }
                } else if (Arrays.stream(c04912.T0()).anyMatch(new h(1)) || Arrays.stream(c04912.T0()).anyMatch(new i(1))) {
                    x.h(yVarArr4, arrayList6);
                } else {
                    x.k(yVarArr4, arrayList6);
                }
                Collections.sort(arrayList6);
                sparseArray5.put(15, arrayList6);
                this.f12957z.put(3, x.a());
                SparseArray<ArrayList<d>> sparseArray6 = this.f12957z;
                boolean z12 = C3593b.f29847h;
                c3593b = C3593b.C0436b.f29857a;
                iU0 = c3593b.e.U0();
                if (iU0 != 5 || iU0 == 6) {
                    ArrayList<d> arrayList7 = new ArrayList<>();
                    int i58 = 0;
                    int i59 = R.string.fcm;
                    int i60 = R.drawable.video_filter_image_none;
                    d dVar5 = new d(7, 0, R.string.fcm, R.drawable.video_filter_image_none, 0);
                    dVar5.f6486h = B.d(7, 0);
                    arrayList7.add(dVar5);
                    y[] yVarArrE = x.e(c3593b.e.T0());
                    c0491 = c3593b.e;
                    if (c0491.U0() == 6) {
                        int i61 = 0;
                        for (y yVar5 : yVarArrE) {
                            int iOrdinal4 = yVar5.ordinal();
                            if (iOrdinal4 != 190) {
                                switch (iOrdinal4) {
                                    case 177:
                                        i18 = R.string.guz;
                                        i19 = R.drawable.master_filter_fr_500_mm;
                                        i61 = 141;
                                        i58 = 1;
                                        break;
                                    case 178:
                                        i18 = R.string.guy;
                                        i19 = R.drawable.master_filter_fe_250_mm;
                                        i61 = 142;
                                        i58 = 2;
                                        break;
                                    case 179:
                                        i18 = R.string.gv4;
                                        i19 = R.drawable.master_filter_literature_art_mm;
                                        i61 = 138;
                                        i58 = 3;
                                        break;
                                    case 180:
                                        i18 = R.string.gv3;
                                        i19 = R.drawable.master_filter_green_night_mm;
                                        i61 = 137;
                                        i58 = 4;
                                        break;
                                    case 181:
                                        i18 = R.string.gv8;
                                        i19 = R.drawable.master_filter_orange_honey_mm;
                                        i61 = 139;
                                        i58 = 5;
                                        break;
                                    case 182:
                                        i18 = R.string.gv2;
                                        i19 = R.drawable.master_filter_filene_mm;
                                        i61 = 136;
                                        i58 = 6;
                                        break;
                                    case 183:
                                        i18 = R.string.gv9;
                                        i19 = R.drawable.master_filter_romance_mm;
                                        i61 = 140;
                                        i58 = 7;
                                        break;
                                    case 184:
                                        i18 = R.string.gux;
                                        i19 = R.drawable.master_filter_classical_mm;
                                        i61 = 135;
                                        i58 = 8;
                                        break;
                                    case 185:
                                        i18 = R.string.fc3;
                                        i19 = R.drawable.master_filter_bbp_mm;
                                        i61 = 121;
                                        i58 = 9;
                                        break;
                                    case 186:
                                        i18 = R.string.fc0;
                                        i19 = R.drawable.master_filter_mistery_mm;
                                        i61 = 122;
                                        i58 = 10;
                                        break;
                                    case 187:
                                        i18 = R.string.fc5;
                                        i19 = R.drawable.video_filter_orange;
                                        i61 = 111;
                                        i58 = 12;
                                        break;
                                    default:
                                        switch (iOrdinal4) {
                                            case 209:
                                                i18 = R.string.gv1;
                                                i19 = R.drawable.video_filter_fantasy;
                                                i61 = 103;
                                                i58 = 14;
                                                break;
                                            case 210:
                                                i18 = R.string.gv6;
                                                i19 = R.drawable.video_filter_meet;
                                                i61 = 104;
                                                i58 = 15;
                                                break;
                                            case 211:
                                                i18 = R.string.gvb;
                                                i19 = R.drawable.video_filter_wind_sing;
                                                i58 = 16;
                                                i61 = 105;
                                                break;
                                            case 212:
                                                i61 = 110;
                                                i58 = 11;
                                                i18 = R.string.fb3;
                                                i19 = R.drawable.video_filter_blackgold;
                                                break;
                                            case 213:
                                                i18 = R.string.gv5;
                                                i19 = R.drawable.video_filter_lost;
                                                i58 = 17;
                                                i61 = 106;
                                                break;
                                            case 214:
                                                i18 = R.string.guw;
                                                i19 = R.drawable.video_filter_central;
                                                i58 = 18;
                                                i61 = 107;
                                                break;
                                            case 215:
                                                i18 = R.string.gv7;
                                                i19 = R.drawable.video_filter_northern_europe;
                                                i58 = 19;
                                                i61 = 108;
                                                break;
                                            case 216:
                                                i18 = R.string.fc9;
                                                i19 = R.drawable.video_filter_cyberpink;
                                                i58 = 20;
                                                i61 = 112;
                                                break;
                                            case 217:
                                                i18 = R.string.fb4;
                                                i19 = R.drawable.video_filter_blackice;
                                                i58 = 21;
                                                i61 = 113;
                                                break;
                                            case 218:
                                                i18 = R.string.gv_;
                                                i19 = R.drawable.video_filter_rome;
                                                i58 = 22;
                                                i61 = 109;
                                                break;
                                            default:
                                                i18 = i59;
                                                i19 = i60;
                                                break;
                                        }
                                        break;
                                }
                            } else {
                                i18 = R.string.gva;
                                i19 = R.drawable.video_filter_summer_day;
                                i61 = 102;
                                i58 = 13;
                            }
                            if (i18 == 0 || i19 == 0) {
                                i59 = i18;
                                i60 = i19;
                            } else {
                                d dVar6 = new d(7, yVar5.ordinal(), i18, i19, i58);
                                dVar6.f6486h = B.d(7, i61);
                                arrayList7.add(dVar6);
                                i59 = 0;
                                i60 = 0;
                            }
                        }
                    } else if (Arrays.stream(c0491.T0()).anyMatch(new W0.d(0))) {
                        x.j(0, yVarArrE, arrayList7);
                    } else if (Arrays.stream(c0491.T0()).anyMatch(new m(0))) {
                        x.m(0, yVarArrE, arrayList7);
                    } else {
                        x.l(0, yVarArrE, arrayList7);
                    }
                    Collections.sort(arrayList7);
                    arrayListA = arrayList7;
                } else {
                    arrayListA = x.a();
                }
                sparseArray6.put(19, arrayListA);
                SparseArray<ArrayList<d>> sparseArray7 = this.f12957z;
                boolean z13 = C3593b.f29847h;
                c3593b2 = C3593b.C0436b.f29857a;
                iU02 = c3593b2.e.U0();
                if (iU02 != 5 || iU02 == 6) {
                    arrayList = new ArrayList<>();
                    int i62 = 0;
                    int i63 = R.string.fcm;
                    int i64 = R.drawable.video_filter_image_none;
                    d dVar7 = new d(7, 0, R.string.fcm, R.drawable.video_filter_image_none, 0);
                    dVar7.f6486h = B.d(7, 0);
                    dVar7.f6484f = 1;
                    arrayList.add(dVar7);
                    y[] yVarArrF = x.f(c3593b2.e.T0());
                    i20 = 6;
                    if (c3593b2.e.U0() != 6) {
                        x.n(yVarArrF, arrayList);
                    } else {
                        int i65 = 1;
                        int i66 = 0;
                        for (y yVar6 : yVarArrF) {
                            int iOrdinal5 = yVar6.ordinal();
                            switch (iOrdinal5) {
                                case 191:
                                    i21 = 32;
                                    i62 = 1;
                                    i22 = R.string.fbz;
                                    i23 = R.drawable.color_effect_image_neutral;
                                    i66 = 147;
                                    break;
                                case 192:
                                    i66 = 148;
                                    i21 = 33;
                                    i23 = R.drawable.color_effect_image_soft;
                                    i22 = R.string.fb6;
                                    i62 = 2;
                                    break;
                                case 193:
                                    i66 = 149;
                                    i22 = R.string.fcd;
                                    i23 = R.drawable.color_effect_image_whitening;
                                    i21 = 34;
                                    i62 = 3;
                                    break;
                                case 194:
                                    i66 = 150;
                                    i22 = R.string.fb5;
                                    i23 = R.drawable.color_effect_image_bright_shining;
                                    i62 = 4;
                                    i21 = 35;
                                    break;
                                case 195:
                                    i66 = 151;
                                    i22 = R.string.fbf;
                                    i23 = R.drawable.color_effect_image_freshness;
                                    i62 = 5;
                                    i21 = 36;
                                    break;
                                case 196:
                                    i66 = 152;
                                    i62 = 6;
                                    i22 = R.string.fb_;
                                    i23 = R.drawable.color_effect_image_clearness;
                                    i21 = 37;
                                    break;
                                case 197:
                                    i66 = 153;
                                    i21 = 38;
                                    i23 = R.drawable.color_effect_image_c_64;
                                    i22 = R.string.fbh;
                                    i62 = 7;
                                    break;
                                case 198:
                                    i21 = i65;
                                    i22 = R.string.fca;
                                    i66 = 154;
                                    i23 = R.drawable.color_effect_image_v_5207;
                                    i62 = 8;
                                    break;
                                case 199:
                                    i66 = 155;
                                    i22 = R.string.fbg;
                                    i21 = 16;
                                    i23 = R.drawable.color_effect_image_h_400;
                                    i62 = 9;
                                    break;
                                case 200:
                                    i66 = 156;
                                    i23 = R.drawable.color_effect_image_cold_white;
                                    i22 = R.string.g4r;
                                    i62 = 10;
                                    i21 = 17;
                                    break;
                                case 201:
                                    i66 = 157;
                                    i23 = R.drawable.color_effect_image_original;
                                    i22 = R.string.g4s;
                                    i62 = 11;
                                    i21 = 18;
                                    break;
                                case 202:
                                    i66 = 158;
                                    i23 = R.drawable.color_effect_image_classic;
                                    i22 = R.string.fb9;
                                    i62 = 12;
                                    i21 = 20;
                                    break;
                                default:
                                    switch (iOrdinal5) {
                                        case 213:
                                            i21 = 63;
                                            i66 = 106;
                                            i62 = 13;
                                            i22 = R.string.gv5;
                                            i23 = R.drawable.video_filter_lost;
                                            break;
                                        case 214:
                                            i66 = 107;
                                            i62 = 14;
                                            i22 = R.string.guw;
                                            i23 = R.drawable.video_filter_central;
                                            i21 = 64;
                                            break;
                                        case 215:
                                            i21 = 65;
                                            i66 = 108;
                                            i62 = 15;
                                            i22 = R.string.gv7;
                                            i23 = R.drawable.video_filter_northern_europe;
                                            break;
                                        case 216:
                                            i23 = R.drawable.video_filter_cyberpink;
                                            i22 = R.string.fc9;
                                            i62 = 16;
                                            i66 = 112;
                                            i21 = 66;
                                            break;
                                        case 217:
                                            i21 = 67;
                                            i23 = R.drawable.video_filter_blackice;
                                            i22 = R.string.fb4;
                                            i66 = 113;
                                            i62 = 17;
                                            break;
                                        case 218:
                                            i21 = 68;
                                            i23 = R.drawable.video_filter_rome;
                                            i22 = R.string.gv_;
                                            i66 = 109;
                                            i62 = 18;
                                            break;
                                        default:
                                            i21 = i65;
                                            i22 = i63;
                                            i23 = i64;
                                            break;
                                    }
                                    break;
                            }
                            if (i22 == 0 || i23 == 0) {
                                i63 = i22;
                                i64 = i23;
                                i65 = i21;
                            } else {
                                d dVar8 = new d("NORMAL", 7, yVar6.ordinal(), i22, i23, i62, i21);
                                dVar8.f6486h = B.d(7, i66);
                                arrayList.add(dVar8);
                                i65 = 0;
                                i63 = 0;
                                i64 = 0;
                            }
                        }
                    }
                    Collections.sort(arrayList);
                    i24 = 20;
                } else {
                    arrayList = new ArrayList<>();
                    arrayList.add(new d(d.f6479w, R.string.fcm, R.drawable.video_filter_image_none, 0));
                    y[] yVarArrF2 = x.f(c3593b2.e.T0());
                    int length6 = yVarArrF2.length;
                    int i67 = 0;
                    int i68 = 0;
                    int i69 = 0;
                    int i70 = 0;
                    int i71 = 0;
                    while (i68 < length6) {
                        y yVar7 = yVarArrF2[i68];
                        int iOrdinal6 = yVar7.ordinal();
                        if (iOrdinal6 == 62) {
                            i31 = R.string.g4v;
                            i32 = R.drawable.color_effect_image_original;
                            i33 = R.string.g4s;
                            i67 = 11;
                        } else if (iOrdinal6 == i42) {
                            i31 = i71;
                            i32 = R.drawable.color_effect_image_cold_white;
                            i33 = R.string.g4r;
                            i67 = 10;
                        } else if (iOrdinal6 != 78) {
                            switch (iOrdinal6) {
                                case 84:
                                    i31 = i71;
                                    i32 = R.drawable.color_effect_image_c_64;
                                    i33 = R.string.fbh;
                                    i67 = 7;
                                    break;
                                case 85:
                                    i31 = i71;
                                    i33 = R.string.fb1;
                                    i32 = R.drawable.color_effect_image_v_5207;
                                    i67 = 8;
                                    break;
                                case 86:
                                    i31 = i71;
                                    i33 = R.string.fbe;
                                    i32 = R.drawable.color_effect_image_h_400;
                                    i67 = 9;
                                    break;
                                default:
                                    switch (iOrdinal6) {
                                        case 91:
                                            i67 = 1;
                                            i31 = i71;
                                            i33 = R.string.fbz;
                                            i32 = R.drawable.color_effect_image_neutral;
                                            break;
                                        case 92:
                                            i31 = i71;
                                            i32 = R.drawable.color_effect_image_soft;
                                            i33 = R.string.fb6;
                                            i67 = 2;
                                            break;
                                        case 93:
                                            i31 = i71;
                                            i33 = R.string.fcd;
                                            i32 = R.drawable.color_effect_image_whitening;
                                            i67 = 3;
                                            break;
                                        case 94:
                                            i31 = i71;
                                            i33 = R.string.fb5;
                                            i32 = R.drawable.color_effect_image_bright_shining;
                                            i67 = 4;
                                            break;
                                        case 95:
                                            i31 = i71;
                                            i33 = R.string.fbf;
                                            i32 = R.drawable.color_effect_image_freshness;
                                            i67 = 5;
                                            break;
                                        case 96:
                                            i31 = i71;
                                            i33 = R.string.fb_;
                                            i32 = R.drawable.color_effect_image_clearness;
                                            i67 = 6;
                                            break;
                                        default:
                                            switch (iOrdinal6) {
                                                case 110:
                                                    i33 = R.string.gva;
                                                    i32 = R.drawable.video_filter_summer_day;
                                                    i31 = i71;
                                                    i67 = 15;
                                                    break;
                                                case 111:
                                                    i33 = R.string.gv1;
                                                    i32 = R.drawable.video_filter_fantasy;
                                                    i31 = i71;
                                                    i67 = 16;
                                                    break;
                                                case 112:
                                                    i33 = R.string.gv6;
                                                    i32 = R.drawable.video_filter_meet;
                                                    i31 = i71;
                                                    i67 = 17;
                                                    break;
                                                case 113:
                                                    i33 = R.string.gvb;
                                                    i32 = R.drawable.video_filter_wind_sing;
                                                    i31 = i71;
                                                    i67 = 18;
                                                    break;
                                                case 114:
                                                    i31 = i71;
                                                    i67 = 19;
                                                    i33 = R.string.gv5;
                                                    i32 = R.drawable.video_filter_lost;
                                                    break;
                                                case 115:
                                                    i31 = i71;
                                                    i67 = 20;
                                                    i33 = R.string.guw;
                                                    i32 = R.drawable.video_filter_central;
                                                    break;
                                                case 116:
                                                    i31 = i71;
                                                    i67 = 21;
                                                    i33 = R.string.gv7;
                                                    i32 = R.drawable.video_filter_northern_europe;
                                                    break;
                                                case 117:
                                                    i32 = R.drawable.video_filter_rome;
                                                    i33 = R.string.gv_;
                                                    i31 = i71;
                                                    i67 = 24;
                                                    break;
                                                case 118:
                                                    i31 = i71;
                                                    i67 = 13;
                                                    i33 = R.string.fb3;
                                                    i32 = R.drawable.video_filter_blackgold;
                                                    break;
                                                case 119:
                                                    i33 = R.string.fc5;
                                                    i32 = R.drawable.video_filter_orange;
                                                    i31 = i71;
                                                    i67 = 14;
                                                    break;
                                                case 120:
                                                    i31 = i71;
                                                    i32 = R.drawable.video_filter_cyberpink;
                                                    i33 = R.string.fc9;
                                                    i67 = 22;
                                                    break;
                                                case 121:
                                                    i31 = i71;
                                                    i32 = R.drawable.video_filter_blackice;
                                                    i33 = R.string.fb4;
                                                    i67 = 23;
                                                    break;
                                                default:
                                                    i33 = i69;
                                                    i32 = i70;
                                                    i31 = i71;
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            i31 = i71;
                            i32 = R.drawable.color_effect_image_classic;
                            i33 = R.string.fb9;
                            i67 = 12;
                        }
                        if (i33 != 0) {
                            arrayList.add(new d(20, yVar7.ordinal(), i33, i32, i67));
                            Log.v("FilterFactory", "resource = " + i31);
                            i70 = 0;
                            i33 = 0;
                        } else {
                            i70 = i32;
                        }
                        i68++;
                        i71 = i31;
                        i69 = i33;
                        i42 = 66;
                    }
                    Collections.sort(arrayList);
                    i24 = 20;
                    i20 = 6;
                }
                sparseArray7.put(i24, arrayList);
                SparseArray<ArrayList<d>> sparseArray8 = this.f12957z;
                ArrayList<d> arrayList8 = new ArrayList<>();
                d dVar9 = new d(7, 0, R.string.fcm, R.drawable.video_filter_image_none, 0);
                dVar9.f6486h = 0;
                arrayList8.add(dVar9);
                d dVar10 = new d(7, 5, R.string.gv0, R.drawable.video_filter_color_retention, 5);
                dVar10.f6486h = 200;
                arrayList8.add(dVar10);
                d dVar11 = new d(7, 6, R.string.fb3, R.drawable.video_filter_blackgold, 6);
                dVar11.f6486h = 110;
                arrayList8.add(dVar11);
                d dVar12 = new d(7, 7, R.string.fc5, R.drawable.video_filter_orange, 7);
                dVar12.f6486h = 111;
                arrayList8.add(dVar12);
                d dVar13 = new d(7, 10, R.string.gva, R.drawable.video_filter_summer_day, 10);
                dVar13.f6486h = 102;
                arrayList8.add(dVar13);
                d dVar14 = new d(7, 20, R.string.gv1, R.drawable.video_filter_fantasy, 20);
                dVar14.f6486h = 103;
                arrayList8.add(dVar14);
                d dVar15 = new d(7, 30, R.string.gv6, R.drawable.video_filter_meet, 30);
                dVar15.f6486h = 104;
                arrayList8.add(dVar15);
                d dVar16 = new d(7, 40, R.string.gvb, R.drawable.video_filter_wind_sing, 40);
                dVar16.f6486h = 105;
                arrayList8.add(dVar16);
                d dVar17 = new d(7, 50, R.string.gv5, R.drawable.video_filter_lost, 50);
                dVar17.f6486h = 106;
                arrayList8.add(dVar17);
                d dVar18 = new d(7, 60, R.string.guw, R.drawable.video_filter_central, 60);
                dVar18.f6486h = 107;
                arrayList8.add(dVar18);
                d dVar19 = new d(7, 70, R.string.gv7, R.drawable.video_filter_northern_europe, 70);
                dVar19.f6486h = 108;
                arrayList8.add(dVar19);
                d dVar20 = new d(7, 71, R.string.fc9, R.drawable.video_filter_cyberpink, 71);
                dVar20.f6486h = 112;
                arrayList8.add(dVar20);
                d dVar21 = new d(7, 72, R.string.fb4, R.drawable.video_filter_blackice, 72);
                dVar21.f6486h = 113;
                arrayList8.add(dVar21);
                d dVar22 = new d(7, 80, R.string.gv_, R.drawable.video_filter_rome, 80);
                dVar22.f6486h = 109;
                arrayList8.add(dVar22);
                Collections.sort(arrayList8);
                int i72 = 7;
                sparseArray8.put(7, arrayList8);
                this.f12957z.put(9, x.g());
                this.f12957z.put(12, MiThemeCompat.getImpl().getOperationPopUpNewStyle().getVideoCustomBackFilterInfo());
                SparseArray<ArrayList<d>> sparseArray9 = this.f12957z;
                ArrayList<d> arrayList9 = new ArrayList<>();
                int i73 = d.f6479w;
                int i74 = R.drawable.ic_effect_off;
                int i75 = R.string.fcm;
                d dVar23 = new d(i73, R.string.fcm, R.drawable.ic_effect_off, 0);
                dVar23.f6486h = B.d(18, 0);
                dVar23.f6484f = 1;
                arrayList9.add(dVar23);
                y[] yVarArr5 = P0.a.f6415c.b;
                length = yVarArr5.length;
                int i76 = 1;
                int i77 = 0;
                i25 = 0;
                int i78 = 0;
                while (i25 < length) {
                    y yVar8 = yVarArr5[i25];
                    switch (yVar8.ordinal()) {
                        case 223:
                            i76 = 26;
                            i78 = 144;
                            i75 = R.string.f_l;
                            i74 = R.drawable.cinematic_lut_filter_color_crim;
                            i77 = 1;
                            break;
                        case 224:
                            i76 = 27;
                            i78 = 143;
                            i75 = R.string.f_m;
                            i74 = R.drawable.cinematic_lut_filter_color_cr;
                            i77 = 2;
                            break;
                        case 225:
                            i76 = 28;
                            i78 = 146;
                            i75 = R.string.f_o;
                            i74 = R.drawable.cinematic_lut_filter_color_rmg;
                            i77 = 3;
                            break;
                        case 226:
                            i76 = 29;
                            i78 = 145;
                            i75 = R.string.f_n;
                            i74 = R.drawable.cinematic_lut_filter_color_tci;
                            i77 = 4;
                            break;
                        case 227:
                            i78 = 159;
                            i76 = 8;
                            i75 = R.string.f_j;
                            i74 = R.drawable.master_filter_color_flowers_dream;
                            i77 = 5;
                            break;
                        case 228:
                            i76 = 30;
                            i78 = 136;
                            i75 = R.string.f_k;
                            i74 = R.drawable.cinematic_lut_filter_color_ltg;
                            i77 = i20;
                            break;
                        case 229:
                            i76 = 31;
                            i78 = 135;
                            i75 = R.string.f_i;
                            i74 = R.drawable.cinematic_lut_filter_color_db;
                            i77 = i72;
                            break;
                    }
                    d dVar24 = new d("NORMAL", 18, yVar8.ordinal(), i75, i74, i77, i76);
                    dVar24.f6486h = B.d(18, i78);
                    arrayList9.add(dVar24);
                    i25++;
                    i72 = 7;
                    i20 = 6;
                }
                Collections.sort(arrayList9);
                sparseArray9.put(18, arrayList9);
                SparseArray<ArrayList<d>> sparseArray10 = this.f12957z;
                ArrayList<d> arrayList10 = new ArrayList<>();
                d dVar25 = new d(d.f6466Y, R.string.go4, R.drawable.ic_effect_off, 0);
                dVar25.f6484f = 1;
                arrayList10.add(dVar25);
                y[] yVarArr6 = {y.f9543I2, y.f9547J2, y.f9551K2};
                int i79 = 1;
                int i80 = 0;
                int i81 = 0;
                int i82 = 0;
                int i83 = 0;
                for (i26 = 0; i26 < 3; i26++) {
                    y yVar9 = yVarArr6[i26];
                    switch (yVar9.ordinal()) {
                        case 163:
                            i83 = R.raw.lut_portrait_style_high_contrast;
                            i28 = R.string.go2;
                            i29 = R.drawable.street_portraitstyle_image_contrast;
                            i30 = 41;
                            i82 = 1;
                            break;
                        case 164:
                            i83 = R.raw.lut_portrait_style_high_texture;
                            i28 = R.string.go3;
                            i29 = R.drawable.street_portraitstyle_image_texture;
                            i30 = 42;
                            i82 = 2;
                            break;
                        case 165:
                            i83 = R.raw.lut_portrait_style_black_white;
                            i28 = R.string.gnv;
                            i29 = R.drawable.street_portraitstyle_image_black_white;
                            i30 = 43;
                            i82 = 3;
                            break;
                        default:
                            i28 = i80;
                            i29 = i81;
                            i30 = i79;
                            break;
                    }
                    if (i28 != 0) {
                        arrayList10.add(new d("NORMAL", 17, yVar9.ordinal(), i28, i29, i82, i30));
                        Log.d("FilterFactory", "lut resource" + i83, new Object[0]);
                        i80 = 0;
                        i81 = 0;
                        i79 = 0;
                    } else {
                        i80 = i28;
                        i81 = i29;
                        i79 = i30;
                    }
                }
                Collections.sort(arrayList10);
                sparseArray10.put(17, arrayList10);
                SparseArray<ArrayList<d>> sparseArray11 = this.f12957z;
                ArrayList<d> arrayList11 = new ArrayList<>();
                y[] yVarArrD3 = x.d(W0.c.f9483g);
                arrayList11.add(new d(d.f6481y, 0, 0, 0));
                length2 = yVarArrD3.length;
                int i84 = 1;
                i27 = 0;
                while (i27 < length2) {
                    arrayList11.add(new d(d.b(13, yVarArrD3[i27].ordinal()), 0, 0, i84));
                    i27++;
                    i84++;
                }
                sparseArray11.put(13, arrayList11);
            }
            yVarArr2 = P0.a.f6405G0.b;
        }
        y[] yVarArr42 = (y[]) Arrays.copyOf(yVarArrC2, yVarArrC2.length + yVarArr2.length);
        System.arraycopy(yVarArr2, 0, yVarArr42, yVarArrC2.length, yVarArr2.length);
        x.i(yVarArr42, arrayList6);
        if (c04912.U0() == 6) {
        }
        Collections.sort(arrayList6);
        sparseArray5.put(15, arrayList6);
        this.f12957z.put(3, x.a());
        SparseArray<ArrayList<d>> sparseArray62 = this.f12957z;
        boolean z122 = C3593b.f29847h;
        c3593b = C3593b.C0436b.f29857a;
        iU0 = c3593b.e.U0();
        if (iU0 != 5) {
            ArrayList<d> arrayList72 = new ArrayList<>();
            int i582 = 0;
            int i592 = R.string.fcm;
            int i602 = R.drawable.video_filter_image_none;
            d dVar52 = new d(7, 0, R.string.fcm, R.drawable.video_filter_image_none, 0);
            dVar52.f6486h = B.d(7, 0);
            arrayList72.add(dVar52);
            y[] yVarArrE2 = x.e(c3593b.e.T0());
            c0491 = c3593b.e;
            if (c0491.U0() == 6) {
            }
            Collections.sort(arrayList72);
            arrayListA = arrayList72;
        }
        sparseArray62.put(19, arrayListA);
        SparseArray<ArrayList<d>> sparseArray72 = this.f12957z;
        boolean z132 = C3593b.f29847h;
        c3593b2 = C3593b.C0436b.f29857a;
        iU02 = c3593b2.e.U0();
        if (iU02 != 5) {
            arrayList = new ArrayList<>();
            int i622 = 0;
            int i632 = R.string.fcm;
            int i642 = R.drawable.video_filter_image_none;
            d dVar72 = new d(7, 0, R.string.fcm, R.drawable.video_filter_image_none, 0);
            dVar72.f6486h = B.d(7, 0);
            dVar72.f6484f = 1;
            arrayList.add(dVar72);
            y[] yVarArrF3 = x.f(c3593b2.e.T0());
            i20 = 6;
            if (c3593b2.e.U0() != 6) {
            }
            Collections.sort(arrayList);
            i24 = 20;
        }
        sparseArray72.put(i24, arrayList);
        SparseArray<ArrayList<d>> sparseArray82 = this.f12957z;
        ArrayList<d> arrayList82 = new ArrayList<>();
        d dVar92 = new d(7, 0, R.string.fcm, R.drawable.video_filter_image_none, 0);
        dVar92.f6486h = 0;
        arrayList82.add(dVar92);
        d dVar102 = new d(7, 5, R.string.gv0, R.drawable.video_filter_color_retention, 5);
        dVar102.f6486h = 200;
        arrayList82.add(dVar102);
        d dVar112 = new d(7, 6, R.string.fb3, R.drawable.video_filter_blackgold, 6);
        dVar112.f6486h = 110;
        arrayList82.add(dVar112);
        d dVar122 = new d(7, 7, R.string.fc5, R.drawable.video_filter_orange, 7);
        dVar122.f6486h = 111;
        arrayList82.add(dVar122);
        d dVar132 = new d(7, 10, R.string.gva, R.drawable.video_filter_summer_day, 10);
        dVar132.f6486h = 102;
        arrayList82.add(dVar132);
        d dVar142 = new d(7, 20, R.string.gv1, R.drawable.video_filter_fantasy, 20);
        dVar142.f6486h = 103;
        arrayList82.add(dVar142);
        d dVar152 = new d(7, 30, R.string.gv6, R.drawable.video_filter_meet, 30);
        dVar152.f6486h = 104;
        arrayList82.add(dVar152);
        d dVar162 = new d(7, 40, R.string.gvb, R.drawable.video_filter_wind_sing, 40);
        dVar162.f6486h = 105;
        arrayList82.add(dVar162);
        d dVar172 = new d(7, 50, R.string.gv5, R.drawable.video_filter_lost, 50);
        dVar172.f6486h = 106;
        arrayList82.add(dVar172);
        d dVar182 = new d(7, 60, R.string.guw, R.drawable.video_filter_central, 60);
        dVar182.f6486h = 107;
        arrayList82.add(dVar182);
        d dVar192 = new d(7, 70, R.string.gv7, R.drawable.video_filter_northern_europe, 70);
        dVar192.f6486h = 108;
        arrayList82.add(dVar192);
        d dVar202 = new d(7, 71, R.string.fc9, R.drawable.video_filter_cyberpink, 71);
        dVar202.f6486h = 112;
        arrayList82.add(dVar202);
        d dVar212 = new d(7, 72, R.string.fb4, R.drawable.video_filter_blackice, 72);
        dVar212.f6486h = 113;
        arrayList82.add(dVar212);
        d dVar222 = new d(7, 80, R.string.gv_, R.drawable.video_filter_rome, 80);
        dVar222.f6486h = 109;
        arrayList82.add(dVar222);
        Collections.sort(arrayList82);
        int i722 = 7;
        sparseArray82.put(7, arrayList82);
        this.f12957z.put(9, x.g());
        this.f12957z.put(12, MiThemeCompat.getImpl().getOperationPopUpNewStyle().getVideoCustomBackFilterInfo());
        SparseArray<ArrayList<d>> sparseArray92 = this.f12957z;
        ArrayList<d> arrayList92 = new ArrayList<>();
        int i732 = d.f6479w;
        int i742 = R.drawable.ic_effect_off;
        int i752 = R.string.fcm;
        d dVar232 = new d(i732, R.string.fcm, R.drawable.ic_effect_off, 0);
        dVar232.f6486h = B.d(18, 0);
        dVar232.f6484f = 1;
        arrayList92.add(dVar232);
        y[] yVarArr52 = P0.a.f6415c.b;
        length = yVarArr52.length;
        int i762 = 1;
        int i772 = 0;
        i25 = 0;
        int i782 = 0;
        while (i25 < length) {
        }
        Collections.sort(arrayList92);
        sparseArray92.put(18, arrayList92);
        SparseArray<ArrayList<d>> sparseArray102 = this.f12957z;
        ArrayList<d> arrayList102 = new ArrayList<>();
        d dVar252 = new d(d.f6466Y, R.string.go4, R.drawable.ic_effect_off, 0);
        dVar252.f6484f = 1;
        arrayList102.add(dVar252);
        y[] yVarArr62 = {y.f9543I2, y.f9547J2, y.f9551K2};
        int i792 = 1;
        int i802 = 0;
        int i812 = 0;
        int i822 = 0;
        int i832 = 0;
        while (i26 < 3) {
        }
        Collections.sort(arrayList102);
        sparseArray102.put(17, arrayList102);
        SparseArray<ArrayList<d>> sparseArray112 = this.f12957z;
        ArrayList<d> arrayList112 = new ArrayList<>();
        y[] yVarArrD32 = x.d(W0.c.f9483g);
        arrayList112.add(new d(d.f6481y, 0, 0, 0));
        length2 = yVarArrD32.length;
        int i842 = 1;
        i27 = 0;
        while (i27 < length2) {
        }
        sparseArray112.put(13, arrayList112);
    }

    public static boolean A(int i10) {
        int i11 = d.f6467j;
        int i12 = i10 & 65535;
        y yVar = y.d;
        if (i12 == 54 || i12 == 130) {
            return true;
        }
        return (i12 >= 79 && i12 <= 90) || (i12 >= 122 && i12 <= 139) || (i12 == 167) || (230 == i12 || 231 == i12);
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public static boolean B(int i10) {
        int i11 = d.f6467j;
        int i12 = i10 & 65535;
        y yVar = y.d;
        return (i12 == 83) || (i12 == 126);
    }

    @JacocoIgnore(ignore = false, key = "supportIndiaFilter", type = 0)
    public static boolean C() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.q6() && f.b("ro.miui.region", "CN").endsWith("IN") && x.d(W0.c.f9481c).length > 0;
    }

    public static void F() {
        boolean zIsEmpty;
        if (f12927G != null) {
            EffectController effectController = f12927G;
            synchronized (effectController.f12934F) {
                zIsEmpty = effectController.f12929A.isEmpty();
            }
            if (zIsEmpty) {
                synchronized (EffectController.class) {
                    f12927G = null;
                }
            }
        }
    }

    public static synchronized EffectController q() {
        try {
            if (f12927G == null) {
                synchronized (EffectController.class) {
                    try {
                        if (f12927G == null) {
                            f12927G = new EffectController();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f12927G;
    }

    public static void y() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public static boolean z(int i10) {
        int i11 = d.f6467j;
        int i12 = i10 & 65535;
        y yVar = y.d;
        if (((i12 < 51 || i12 > 56) && (i12 < 127 || i12 > 132)) || String.valueOf(com.android.camera.data.data.h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
            return ((i12 >= 83 && i12 <= 90) || i12 == 79 || i12 == 81) || ((i12 >= 126 && i12 <= 139) || i12 == 122 || i12 == 124) || (i12 == 170);
        }
        return true;
    }

    public final boolean D(int i10) {
        int i11 = d.f6467j;
        ArrayList<d> arrayList = this.f12957z.get(i10 >> 16);
        if (arrayList == null) {
            return false;
        }
        for (d dVar : arrayList) {
            if (dVar.a() == i10) {
                return dVar.f6485g;
            }
        }
        return false;
    }

    public final void E(int... iArr) {
        if (this.f12929A.isEmpty()) {
            return;
        }
        synchronized (this.f12934F) {
            try {
                Iterator it = this.f12929A.iterator();
                while (it.hasNext()) {
                    ((a) it.next()).b(iArr);
                }
            } finally {
            }
        }
    }

    public final void G(a aVar) {
        synchronized (this.f12934F) {
            try {
                if (this.f12929A.isEmpty()) {
                    return;
                }
                this.f12929A.remove(aVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void H(int i10) {
        Log.d("EffectController", C0644w3.i("setAiColorCorrectionVersion: ", i10), new Object[0]);
        this.f12945n = i10;
    }

    public final void I(int i10, boolean z4) {
        int i11 = d.f6467j;
        if ((i10 >> 16) == 5) {
            this.f12936c = i10;
            L(i10);
        } else if (i10 == d.f6479w) {
            this.f12936c = -1;
            if (z4) {
                L(i10);
            }
        }
    }

    public final void J(int i10) {
        C1110b c1110bB;
        synchronized (this.f12934F) {
            try {
                this.e = i10;
                E(10);
                this.f12952u = i(i10);
                WeakReference<e0> weakReference = this.f12932D;
                e0 e0Var = weakReference != null ? weakReference.get() : null;
                if (e0Var != null) {
                    int i11 = this.e;
                    if (i11 != d.f6481y) {
                        int i12 = i11 & 65535;
                        if (i12 > -1 && i12 < y.values().length && (c1110bB = x.b(y.values()[i12], this.f12944m, this.f12945n, this.f12952u)) != null) {
                            De.d dVar = De.d.f1963n;
                            String str = c1110bB.f9473j;
                            y();
                            e0Var.d(dVar, str, Boolean.TRUE, Integer.valueOf(c1110bB.f9472i), Integer.valueOf(this.f12952u), c1110bB.f9475l);
                            e0Var.i(dVar, true);
                        }
                    } else {
                        e0Var.i(De.d.f1963n, false);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void K(float f10) {
        this.b = f10;
        if (C3290b.Y()) {
            this.b = (360.0f - this.b) % 360.0f;
        }
    }

    public final void L(int i10) {
        M(i10, 100);
    }

    public final void M(int i10, int i11) {
        int i12;
        synchronized (this.f12934F) {
            try {
                this.f12948q = i11;
                int i13 = d.f6479w;
                if (i10 != i13 || (i12 = this.f12936c) == -1) {
                    this.d = i10;
                } else {
                    this.d = i12;
                }
                E(1);
                WeakReference<e0> weakReference = this.f12932D;
                e0 e0Var = weakReference != null ? weakReference.get() : null;
                if (e0Var == null) {
                    return;
                }
                int i14 = this.d;
                y yVar = y.d;
                boolean z4 = i14 != d.b(1, IjkMediaMeta.FF_PROFILE_H264_HIGH_444_PREDICTIVE);
                int i15 = this.d;
                if (i15 == i13 || i15 == 0 || !z4) {
                    e0Var.i(De.d.e, false);
                    e0Var.i(De.d.f1955g, false);
                    e0Var.i(De.d.f1957h, false);
                    e0Var.i(De.d.f1958i, false);
                } else {
                    Fe.c cVarD = P0.f.d(i15, this.f12945n, this.f12948q, this.f12944m);
                    De.d dVar = De.d.e;
                    e0Var.d(dVar, cVarD.f2926c, Boolean.valueOf(cVarD.d), Integer.valueOf(cVarD.e), Integer.valueOf(cVarD.f2927f), Boolean.valueOf(cVarD.f2928g), Boolean.FALSE, Boolean.valueOf(cVarD.f2930i), cVarD.f2931j, Boolean.valueOf(cVarD.f2932k), Integer.valueOf(t(this.d).ordinal()));
                    e0Var.i(dVar, true);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void N(String str, String str2) {
        WeakReference<e0> weakReference = this.f12932D;
        e0 e0Var = weakReference != null ? weakReference.get() : null;
        if (e0Var == null) {
            return;
        }
        De.d dVar = De.d.e;
        if (str2 == null) {
            e0Var.i(dVar, false);
            return;
        }
        String strG = B2.g(str, str2, "_lut.png");
        Boolean bool = Boolean.FALSE;
        e0Var.d(dVar, strG, bool, 512, Integer.valueOf(this.f12948q), bool, Boolean.TRUE, bool, new float[0], bool, 0);
        e0Var.i(dVar, true);
    }

    public final void O(int i10) {
        P0.c cVar = this.f12956y;
        cVar.d = i10;
        WeakReference<e0> weakReference = this.f12932D;
        e0 e0Var = weakReference != null ? weakReference.get() : null;
        if (e0Var != null) {
            e0Var.d("circle".equals(((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).getComponentValue(160)) ? De.d.f1959j : De.d.f1960k, cVar, Float.valueOf(this.f12955x));
        }
    }

    @JacocoIgnore(ignore = false, key = "needShowKaleidoscope", type = 0)
    public final void P(String str) {
        this.f12943l = str;
        E(8);
        WeakReference<e0> weakReference = this.f12932D;
        e0 e0Var = weakReference != null ? weakReference.get() : null;
        if (e0Var != null) {
            boolean z4 = TextUtils.isEmpty(this.f12943l) ? false : !SessionDescription.SUPPORTED_SDP_VERSION.equals(this.f12943l);
            De.d dVar = De.d.f1961l;
            if (!z4) {
                e0Var.i(dVar, false);
            } else {
                e0Var.d(dVar, this.f12943l);
                e0Var.i(dVar, true);
            }
        }
    }

    public final void Q(float f10, float f11) {
        int iIntValue = ((Integer) Optional.ofNullable(u9.a.b()).map(new C0597n0(1)).map(new C0737w0(5)).orElse(0)).intValue();
        float[] fArr = this.f12935a;
        if (iIntValue == 0) {
            fArr[0] = f10;
            fArr[1] = f11;
            return;
        }
        if (iIntValue == 90) {
            fArr[0] = -f11;
            fArr[1] = f10;
        } else if (iIntValue == 180) {
            fArr[0] = -f10;
            fArr[1] = -f11;
        } else {
            if (iIntValue != 270) {
                return;
            }
            fArr[0] = f11;
            fArr[1] = -f10;
        }
    }

    public final void R(int i10, int i11, int i12, int i13) {
        synchronized (this.f12934F) {
            try {
                this.f12939h = i13;
                WeakReference<e0> weakReference = this.f12932D;
                e0 e0Var = weakReference != null ? weakReference.get() : null;
                if (e0Var == null) {
                    return;
                }
                int i14 = this.f12939h;
                if (i14 != d.f6466Y) {
                    this.f12951t = i10;
                    this.f12953v = i11;
                    this.f12954w = i12;
                    Fe.c cVarD = P0.f.d(i14, this.f12945n, i10, this.f12944m);
                    float[] fArr = cVarD.f2931j;
                    float[] fArr2 = {fArr[0], fArr[1], fArr[2], this.f12953v / 100.0f, this.f12954w / 100.0f, fArr[5]};
                    De.d dVar = De.d.f1972x;
                    e0Var.d(dVar, cVarD.f2926c, Integer.valueOf(cVarD.e), Integer.valueOf(this.f12951t), Boolean.valueOf(this.f12953v != 0), Boolean.valueOf(this.f12954w != 0), fArr2, Boolean.valueOf(cVarD.f2932k));
                    e0Var.i(dVar, true);
                } else {
                    e0Var.i(De.d.f1972x, false);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void S(e0 e0Var) {
        if (e0Var != null) {
            this.f12932D = new WeakReference<>(e0Var);
        } else {
            this.f12932D = null;
        }
        Log.d("EffectController", "setRenderEngine: " + e0Var + " this:" + this, new Object[0]);
    }

    public final void T(boolean z4, e0 e0Var) {
        if (com.android.camera.data.data.m.q()) {
            synchronized (this.f12934F) {
                try {
                    if (e0Var == null) {
                        return;
                    }
                    y yVar = y.f9563N3;
                    int iB = ((u0) Z.a.i().v(u0.class)).b();
                    int i10 = R.raw.lut_soft_light_ring_4_3;
                    if (iB != 0) {
                        if (iB == 1) {
                            yVar = y.f9567O3;
                            i10 = R.raw.lut_soft_light_ring_16_9;
                        } else if (iB == 3) {
                            yVar = y.f9571P3;
                            i10 = R.raw.lut_soft_light_ring_full;
                        } else if (iB == 4) {
                            yVar = y.f9559M3;
                            i10 = R.raw.lut_soft_light_ring_1_1;
                        }
                    }
                    Log.v("EffectController", "current soft light ring layer id" + i10);
                    int iOrdinal = yVar.ordinal();
                    int i11 = d.f6467j;
                    int i12 = iOrdinal & 65535;
                    e0.q qVarF = Z.a.f();
                    int iB2 = qVarF.B(qVarF.f21573r);
                    boolean z7 = iB2 == 184 || iB2 == 203;
                    if (i12 > -1 && i12 < y.values().length) {
                        C1110b c1110bB = x.b(y.values()[i12], this.f12944m, this.f12945n, this.f12948q);
                        if (c1110bB == null) {
                            return;
                        }
                        int iHeight = C3290b.p(iB).height();
                        int i13 = C3294f.f28100f - C3290b.p(iB).bottom;
                        if (z4) {
                            De.d dVar = De.d.f1954f0;
                            e0Var.d(dVar, c1110bB.f9473j, Boolean.valueOf(z7), Integer.valueOf(i13), Integer.valueOf(iHeight));
                            e0Var.i(dVar, true);
                        } else {
                            e0Var.i(De.d.f1954f0, false);
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final void U(int i10) {
        int i11;
        int iB = d.f6464V;
        if (i10 < 0) {
            y yVar = y.d;
            iB = d.b(14, 98);
            i11 = i10 * (-2);
        } else if (i10 > 0) {
            y yVar2 = y.d;
            iB = d.b(14, 99);
            i11 = i10 * 2;
        } else {
            i11 = 0;
        }
        synchronized (this.f12934F) {
            try {
                this.f12937f = iB;
                WeakReference<e0> weakReference = this.f12932D;
                e0 e0Var = weakReference != null ? weakReference.get() : null;
                if (e0Var != null) {
                    this.f12949r = i11;
                    int i12 = 65535 & iB;
                    if (i12 <= -1 || i12 >= y.values().length) {
                        e0Var.i(De.d.f1970u, false);
                    } else {
                        C1110b c1110bB = x.b(y.values()[i12], this.f12944m, this.f12945n, this.f12949r);
                        if (c1110bB != null) {
                            De.d dVar = De.d.f1970u;
                            e0Var.d(dVar, c1110bB.f9473j, Integer.valueOf(c1110bB.f9472i), Integer.valueOf(c1110bB.f9474k), c1110bB.f9475l);
                            e0Var.i(dVar, true);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "!isSupportRenderEngineV2", type = 0)
    public final void a(a aVar) {
        synchronized (this.f12934F) {
            this.f12929A.add(aVar);
            Q2.b.put(Integer.valueOf(Q2.f127a), aVar);
            aVar.b(f12928H);
        }
    }

    public final b.a b() {
        int iK = k();
        int iH = h();
        int iN = n();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean z7 = false;
        boolean z10 = c3593b.e.b3() && String.valueOf(com.android.camera.data.data.h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        boolean z11 = iK != d.f6479w;
        if (iH != d.f6481y && z10) {
            z7 = true;
        }
        boolean zW0 = c3593b.w0();
        b.a aVar = new b.a();
        Fe.b bVar = new Fe.b();
        aVar.f2925a = bVar;
        bVar.f2907a = iK;
        bVar.b = iN;
        bVar.f2911h = z11;
        bVar.f2912i = z7;
        y();
        Fe.b bVar2 = aVar.f2925a;
        bVar2.f2913j = true;
        bVar2.f2919p = this.f12942k;
        bVar2.d = zW0;
        aVar.f2925a.f2923t = p(iK);
        Fe.c cVarP = p(iH);
        y();
        aVar.f2925a.f2924u = cVarP;
        cVarP.d = true;
        return aVar;
    }

    public final P0.c c() {
        P0.c cVar = new P0.c();
        RectF rectF = new RectF();
        cVar.f6462a = rectF;
        PointF pointF = new PointF();
        cVar.b = pointF;
        PointF pointF2 = new PointF();
        cVar.f6463c = pointF2;
        P0.c cVar2 = this.f12956y;
        rectF.set(cVar2.f6462a);
        pointF.set(cVar2.b);
        pointF2.set(cVar2.f6463c);
        cVar.d = cVar2.d;
        cVar.e = cVar2.e;
        return cVar;
    }

    public final b d(Context context) {
        if (this.f12930B == null) {
            TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(R.array.d4);
            String[] stringArray = context.getResources().getStringArray(R.array.d5);
            String[] stringArray2 = context.getResources().getStringArray(R.array.d3);
            this.f12930B = new ArrayList();
            for (int i10 = 0; i10 < typedArrayObtainTypedArray.length(); i10++) {
                b bVar = new b();
                bVar.f12958a = i10;
                typedArrayObtainTypedArray.getDrawable(i10);
                String str = stringArray[i10];
                bVar.b = stringArray2[i10];
                this.f12930B.add(bVar);
            }
            typedArrayObtainTypedArray.recycle();
        }
        ArrayList<b> arrayList = this.f12930B;
        if (arrayList == null) {
            return null;
        }
        for (b bVar2 : arrayList) {
            if (bVar2.f12958a == 0) {
                return bVar2;
            }
        }
        return null;
    }

    public final int e() {
        int i10;
        synchronized (this.f12934F) {
            i10 = this.f12939h;
        }
        return i10;
    }

    public final int f() {
        int i10;
        synchronized (this.f12934F) {
            i10 = this.f12938g;
        }
        return i10;
    }

    public final int g() {
        Log.d("EffectController", "getAiColorCorrectionVersion: " + this.f12945n, new Object[0]);
        return this.f12945n;
    }

    public final int h() {
        int i10;
        synchronized (this.f12934F) {
            i10 = this.e;
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int i(int i10) {
        if (i10 == d.f6481y) {
            return 0;
        }
        e0.q qVarF = Z.a.f();
        if (qVarF.B(qVarF.f21573r) == 171 && ((C1329w) Z.a.a().v(C1329w.class)).f11324c) {
            y yVar = y.d;
            if (i10 == d.b(13, 159)) {
                this.f12952u = 30;
            }
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.e.getClass();
            this.f12952u = 100;
        }
        return this.f12952u;
    }

    public final int j(int i10) {
        int i11;
        C1110b c1110bB;
        if (i10 == d.f6464V || (i11 = i10 & 65535) <= -1 || i11 >= y.values().length || (c1110bB = x.b(y.values()[i11], this.f12944m, this.f12945n, this.f12949r)) == null) {
            return 0;
        }
        return c1110bB.f9474k;
    }

    public final int k() {
        int i10;
        synchronized (this.f12934F) {
            try {
                int i11 = this.d;
                return (i11 != d.f6479w || (i10 = this.f12936c) == -1) ? i11 : i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int l() {
        int i10;
        boolean z4;
        boolean z7;
        synchronized (this.f12934F) {
            int i11 = this.d;
            i10 = d.f6479w;
            z4 = false;
            z7 = i11 != i10;
        }
        if (!z7) {
            return i10;
        }
        int i12 = this.f12945n;
        if (i12 == 2 || i12 == 3) {
            synchronized (this.f12934F) {
                int i13 = this.d;
                if (i13 != i10 && (i13 >> 16) == 5) {
                    z4 = true;
                }
            }
            if (z4) {
                return i10;
            }
        }
        return k();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(InterfaceC2342g interfaceC2342g, int i10) {
        int i11;
        int i12;
        C2336a c2336a = (C2336a) interfaceC2342g;
        com.android.camera.effect.renders.o oVar = c2336a.f21995a;
        boolean z4 = c2336a.f22002k;
        if (oVar.h(i10)) {
            if (P0.f.f(String.valueOf(i10))) {
                i11 = i10 >> 12;
            } else if (i10 > -1) {
                int i13 = d.f6467j;
                i11 = i10 >> 16;
            } else {
                i11 = 1;
            }
            Log.d("EffectController", C0644w3.i("getEffectGroup: renderId = ", i10), new Object[0]);
            Log.d("EffectController", "getEffectGroup: category = " + i11, new Object[0]);
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            s(interfaceC2342g, oVar, false, i10);
                            return;
                        }
                        if (i11 == 5) {
                            s(interfaceC2342g, oVar, z4, i10);
                            return;
                        }
                        if (i11 != 10) {
                            if (i11 == 13) {
                                if (i10 >= 0) {
                                    boolean z7 = C3593b.f29847h;
                                    if (C3593b.C0436b.f29857a.e.b3() && String.valueOf(com.android.camera.data.data.h.n()).equals(IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)) {
                                        int i14 = d.f6481y;
                                        if (i10 == i14 && oVar.h(i14)) {
                                            oVar.a(z4 ? new com.android.camera.effect.renders.h(interfaceC2342g, i14) : null);
                                            return;
                                        }
                                        if (oVar.f(i10) != null || (i12 = 65535 & i10) <= -1 || i12 >= y.values().length) {
                                            return;
                                        }
                                        y yVar = y.values()[i12];
                                        C1110b c1110bB = x.b(yVar, false, this.f12945n, this.f12948q);
                                        if (yVar.f9751a == W0.c.f9483g) {
                                            oVar.a(new com.android.camera.effect.renders.j(interfaceC2342g, i10, new CvStyleFilterRender(interfaceC2342g, i10, c1110bB, Global.getApplication()), new CvShadingRender(interfaceC2342g, i10)));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (i11 != 15) {
                                switch (i11) {
                                    case 19:
                                    case 20:
                                        s(interfaceC2342g, oVar, false, i10);
                                        break;
                                    case 21:
                                        break;
                                    default:
                                        Log.e("EffectController", A.b(i10, new StringBuilder("invalid renderId ")), new Object[0]);
                                        break;
                                }
                            }
                        }
                    }
                    s(interfaceC2342g, oVar, false, i10);
                    return;
                }
                s(interfaceC2342g, oVar, z4, i10);
                return;
            }
            int i15 = d.f6467j;
            if (oVar.f(i15) == null && i10 == i15) {
                boolean z10 = oVar.e(0) instanceof com.android.camera.effect.renders.x;
                boolean z11 = oVar.e(1) instanceof com.android.camera.effect.renders.A;
                oVar.a(new com.android.camera.effect.renders.j(interfaceC2342g, i15, z10 ? oVar.e(0) : new com.android.camera.effect.renders.x(interfaceC2342g), z11 ? oVar.e(1) : new com.android.camera.effect.renders.A(interfaceC2342g)));
                if (z10 || z11) {
                    oVar.b.clear();
                }
            }
            int i16 = d.f6476s;
            if (oVar.f(i16) == null && i10 == i16) {
                oVar.a(new C1474c(interfaceC2342g, i16));
            }
            int i17 = d.f6469l;
            if (oVar.f(i17) == null && i10 == i17) {
                oVar.a(new com.android.camera.effect.renders.j(interfaceC2342g, i17, new com.android.camera.effect.renders.j(interfaceC2342g, oVar.e(0) != null ? oVar.e(0) : new z(interfaceC2342g), oVar.e(1) != null ? oVar.e(1) : new C(interfaceC2342g)), oVar.e(2) != null ? oVar.e(2) : new t(interfaceC2342g)));
                oVar.b.clear();
            }
            int i18 = d.f6470m;
            if (oVar.f(i18) == null && i10 == i18) {
                oVar.a(new com.android.camera.effect.renders.j(interfaceC2342g, i18, new com.android.camera.effect.renders.j(interfaceC2342g, oVar.e(0) != null ? oVar.e(0) : new com.android.camera.effect.renders.y(interfaceC2342g), oVar.e(1) != null ? oVar.e(1) : new com.android.camera.effect.renders.B(interfaceC2342g)), oVar.e(2) != null ? oVar.e(2) : new com.android.camera.effect.renders.f(interfaceC2342g)));
                oVar.b.clear();
            }
            int i19 = d.f6471n;
            if (oVar.f(i19) == null) {
                boolean z12 = C3593b.f29847h;
                if (C3593b.C0436b.f29857a.e.Z4() && !z4 && i10 == i19) {
                    oVar.a(new C1476e(interfaceC2342g, i19));
                }
            }
            int i20 = d.f6474q;
            if (oVar.f(i20) == null && i10 == i20) {
                String str = this.f12943l;
                g gVar = new g(interfaceC2342g, i20);
                gVar.a(str);
                oVar.a(gVar);
            }
            int i21 = d.f6473p;
            if (oVar.f(i21) == null && !z4 && i10 == i21) {
                oVar.a(new E(interfaceC2342g, i21));
            }
            int i22 = d.f6475r;
            if (i10 == i22 && oVar.f(i22) == null) {
                oVar.a(new D(interfaceC2342g, i10));
            }
            int i23 = d.f6477t;
            if (i10 == i23 && oVar.f(i23) == null) {
                oVar.a(new C2589a(interfaceC2342g, i10));
            }
            int i24 = d.f6478u;
            if (i10 == i24 && oVar.f(i24) == null) {
                oVar.a(new u(interfaceC2342g, i10));
            }
            int i25 = d.f6472o;
            if (i10 == i25 && oVar.f(i25) == null) {
                oVar.a(new com.android.camera.effect.renders.q(interfaceC2342g, i10));
            }
        }
    }

    public final int n() {
        int i10;
        synchronized (this.f12934F) {
            i10 = this.f12948q;
        }
        return i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final ArrayList<d> o(int i10) {
        y yVar;
        ArrayList<d> arrayList = this.f12957z.get(i10);
        if (arrayList == null && i10 == 21) {
            arrayList = new ArrayList<>();
            int i11 = 0;
            for (com.android.camera.data.data.d dVar : ((P) Z.a.a().v(P.class)).getItems()) {
                String str = dVar.f12804p;
                str.getClass();
                yVar = null;
                switch (str) {
                    case "0":
                        i11 = R.raw.lut_portrait_star_original;
                        break;
                    case "1":
                        yVar = y.f9558M2;
                        i11 = R.raw.lut_portrait_star_film;
                        break;
                    case "2":
                        yVar = y.f9562N2;
                        i11 = R.raw.lut_portrait_star_clear;
                        break;
                    case "3":
                        yVar = y.f9566O2;
                        i11 = R.raw.lut_portrait_star_soft;
                        break;
                    case "4":
                        yVar = y.f9570P2;
                        i11 = R.raw.lut_portrait_star_movie;
                        break;
                    case "5":
                        yVar = y.f9574Q2;
                        i11 = R.raw.lut_portrait_star_dream;
                        break;
                    case "6":
                        yVar = y.f9578R2;
                        i11 = R.raw.lut_portrait_star_light;
                        break;
                    case "7":
                        yVar = y.f9582S2;
                        i11 = R.raw.lut_portrait_star_princesses;
                        break;
                    case "8":
                        yVar = y.f9586T2;
                        i11 = R.raw.lut_portrait_star_queen;
                        break;
                    case "9":
                        yVar = y.U2;
                        i11 = R.raw.lut_portrait_star_comic;
                        break;
                    case "10":
                        yVar = y.f9554L2;
                        i11 = R.raw.lut_portrait_star_original;
                        break;
                    case "11":
                        yVar = y.f9554L2;
                        i11 = R.raw.lut_portrait_star_original;
                        break;
                    case "12":
                        yVar = y.f9613Z3;
                        i11 = R.raw.lut_portrait_star_brown;
                        break;
                    case "13":
                        yVar = y.f9618a4;
                        i11 = R.raw.lut_portrait_star_grace;
                        break;
                    case "14":
                        yVar = y.b4;
                        i11 = R.raw.lut_portrait_star_pink;
                        break;
                    case "15":
                        yVar = y.f9627c4;
                        i11 = R.raw.lut_portrait_star_warm;
                        break;
                    case "16":
                        yVar = y.f9632d4;
                        i11 = R.raw.lut_portrait_star_cool;
                        break;
                }
                if (yVar != null) {
                    Log.d("FilterFactory", C0644w3.i("lut: ", i11), new Object[0]);
                    arrayList.add(new d(21, yVar.ordinal(), dVar.f12799k, dVar.f12793c, yVar.ordinal()));
                }
            }
        }
        return arrayList;
    }

    public final Fe.c p(int i10) {
        HashMap map = this.f12931C;
        Fe.c cVar = (Fe.c) map.get(Integer.valueOf(i10));
        if (cVar != null) {
            return cVar;
        }
        Fe.c cVarD = P0.f.d(i10, this.f12945n, this.f12948q, this.f12944m);
        map.put(Integer.valueOf(i10), cVarD);
        return cVarD;
    }

    public final int r(int i10) {
        int i11;
        C1110b c1110bB;
        if (i10 == d.f6466Y || (i11 = i10 & 65535) <= -1 || i11 >= y.values().length || (c1110bB = x.b(y.values()[i11], this.f12944m, this.f12945n, this.f12951t)) == null) {
            return 0;
        }
        return c1110bB.f9474k;
    }

    @JacocoIgnore(ignore = false, key = "!isSupportThemeCV", type = 0)
    public final com.android.camera.effect.renders.o s(InterfaceC2342g interfaceC2342g, com.android.camera.effect.renders.o oVar, boolean z4, int i10) {
        int i11;
        com.android.camera.effect.renders.n wVar;
        com.android.camera.effect.renders.j jVar;
        int i12;
        if (i10 < 0) {
            return oVar;
        }
        int i13 = d.f6479w;
        if (i10 == i13 && oVar.h(i13)) {
            oVar.a(z4 ? new com.android.camera.effect.renders.h(interfaceC2342g, i13) : null);
            return oVar;
        }
        Log.d("EffectController", C0644w3.i("getRenderById: id = ", i10), new Object[0]);
        com.android.camera.effect.renders.n nVarF = oVar.f(i10);
        W0.c cVar = W0.c.f9480a;
        if (nVarF == null) {
            if (P0.f.f(String.valueOf(i10))) {
                Fe.c cVarD = P0.f.d(i10, this.f12945n, this.f12948q, this.f12944m);
                C1110b c1110bC = P0.f.c(i10, this.f12948q);
                oVar.a(cVarD.f2936o ? new com.android.camera.effect.renders.j(interfaceC2342g, i10, new SoftFocusEffectRender(interfaceC2342g, i10), new w(interfaceC2342g, i10, c1110bC, Global.getApplication())) : cVarD.f2934m ? new com.android.camera.effect.renders.j(interfaceC2342g, i10, new BlackSoftEffectRender(interfaceC2342g, i10), new w(interfaceC2342g, i10, c1110bC, Global.getApplication())) : cVarD.f2935n ? new com.android.camera.effect.renders.j(interfaceC2342g, i10, new WhiteSoftEffectRender(interfaceC2342g, i10), new w(interfaceC2342g, i10, c1110bC, Global.getApplication())) : new w(interfaceC2342g, i10, c1110bC, Global.getApplication()));
            } else {
                int i14 = i10 & 65535;
                Log.d("EffectController", C0644w3.i("getRenderById: index = ", i14), new Object[0]);
                if (i14 > -1 && i14 < y.values().length) {
                    y yVar = y.values()[i14];
                    if (yVar.f9751a != cVar || (!((i12 = this.f12945n) == 1 || i12 == 2) || yVar.b(i12))) {
                        C1110b c1110bC2 = P0.f.c(i10, this.f12948q);
                        Fe.c cVarD2 = P0.f.d(i10, this.f12945n, this.f12948q, this.f12944m);
                        if (U0.b.b == 3) {
                            wVar = new com.android.camera.effect.renders.h(interfaceC2342g);
                        } else {
                            if ((i14 >= 51 && i14 <= 56) || (i14 >= 84 && i14 <= 90)) {
                                jVar = new com.android.camera.effect.renders.j(interfaceC2342g, i10, new w(interfaceC2342g, i10, c1110bC2, Global.getApplication()), new MadridEffectRender(interfaceC2342g, i14));
                            } else if (cVarD2.f2936o) {
                                jVar = new com.android.camera.effect.renders.j(interfaceC2342g, i10, new SoftFocusEffectRender(interfaceC2342g, i14), new w(interfaceC2342g, i10, c1110bC2, Global.getApplication()));
                            } else if (cVarD2.f2934m) {
                                jVar = new com.android.camera.effect.renders.j(interfaceC2342g, i10, new BlackSoftEffectRender(interfaceC2342g, i14), new w(interfaceC2342g, i10, c1110bC2, Global.getApplication()));
                            } else if (cVarD2.f2935n) {
                                jVar = new com.android.camera.effect.renders.j(interfaceC2342g, i10, new WhiteSoftEffectRender(interfaceC2342g, i14), new w(interfaceC2342g, i10, c1110bC2, Global.getApplication()));
                            } else {
                                wVar = new w(interfaceC2342g, i10, c1110bC2, Global.getApplication());
                            }
                            wVar = jVar;
                        }
                        oVar.a(wVar);
                    } else {
                        Log.d("EffectController", "getRenderById: " + yVar + " does not support light color correction, reset to NONE", new Object[0]);
                        oVar.i(i10);
                        if (oVar.h(i13)) {
                            oVar.a(z4 ? new com.android.camera.effect.renders.h(interfaceC2342g, i13) : null);
                        }
                    }
                }
            }
        }
        if (oVar.f(i10) == null) {
            int i15 = i10 & 65535;
            Log.d("EffectController", C0644w3.i("getRenderById: index = ", i15), new Object[0]);
            if (i15 > -1 && i15 < y.values().length) {
                y yVar2 = y.values()[i15];
                if (yVar2.f9751a == cVar && (((i11 = this.f12945n) == 1 || i11 == 2) && !yVar2.b(i11))) {
                    Log.d("EffectController", "getRenderById: " + yVar2 + " does not support light color correction, reset to NONE", new Object[0]);
                    oVar.i(i10);
                    if (oVar.h(i13)) {
                        oVar.a(z4 ? new com.android.camera.effect.renders.h(interfaceC2342g, i13) : null);
                    }
                    return oVar;
                }
                C1110b c1110bB = x.b(yVar2, this.f12944m, this.f12945n, this.f12948q);
                Fe.c cVarD3 = P0.f.d(i15, this.f12945n, this.f12948q, this.f12944m);
                oVar.a(U0.b.b == 3 ? new com.android.camera.effect.renders.h(interfaceC2342g) : (i15 < 84 || i15 > 90) ? cVarD3.f2936o ? new com.android.camera.effect.renders.j(interfaceC2342g, i10, new SoftFocusEffectRender(interfaceC2342g, i15), new w(interfaceC2342g, i10, c1110bB, Global.getApplication())) : cVarD3.f2934m ? new com.android.camera.effect.renders.j(interfaceC2342g, i10, new BlackSoftEffectRender(interfaceC2342g, i15), new w(interfaceC2342g, i10, c1110bB, Global.getApplication())) : cVarD3.f2935n ? new com.android.camera.effect.renders.j(interfaceC2342g, i10, new WhiteSoftEffectRender(interfaceC2342g, i15), new w(interfaceC2342g, i10, c1110bB, Global.getApplication())) : new w(interfaceC2342g, i10, c1110bB, Global.getApplication()) : new com.android.camera.effect.renders.j(interfaceC2342g, i10, new w(interfaceC2342g, i10, c1110bB, Global.getApplication()), new MadridEffectRender(interfaceC2342g, i15)));
            }
        }
        return oVar;
    }

    public void setTiltShiftMaskAlpha(float f10) {
        this.f12955x = f10;
        WeakReference<e0> weakReference = this.f12932D;
        e0 e0Var = weakReference != null ? weakReference.get() : null;
        if (e0Var != null) {
            e0Var.d("circle".equals(((ComponentRunningTiltValue) Z.a.i().v(ComponentRunningTiltValue.class)).getComponentValue(160)) ? De.d.f1959j : De.d.f1960k, this.f12956y, Float.valueOf(this.f12955x));
        }
    }

    public final c t(int i10) {
        Fe.c cVarD = P0.f.d(i10, this.f12945n, this.f12948q, this.f12944m);
        return cVarD.f2934m ? c.b : cVarD.f2935n ? c.f12960c : cVarD.f2936o ? c.d : c.f12959a;
    }

    public final int u() {
        int i10;
        synchronized (this.f12934F) {
            i10 = this.f12937f;
        }
        return i10;
    }

    public final int v(int i10) {
        int i11;
        C1110b c1110bB;
        if (i10 == d.f6465W || (i11 = i10 & 65535) <= -1 || i11 >= y.values().length || (c1110bB = x.b(y.values()[i11], this.f12944m, this.f12945n, this.f12950s)) == null) {
            return 0;
        }
        return c1110bB.f9474k;
    }

    @JacocoForceIgnore
    public final boolean w() {
        return x(false, v.x(L.f15593a));
    }

    public final boolean x(boolean z4, boolean z7) {
        boolean z10;
        boolean zT = com.android.camera.data.data.j.T();
        boolean zE0 = v.e0();
        boolean zN0 = com.android.camera.data.data.h.n0();
        boolean zR0 = com.android.camera.data.data.h.r0();
        boolean zY0 = com.android.camera.data.data.h.Y0();
        C3012E c3012e = C3012E.f26691a;
        boolean z11 = C3012E.f() && (zN0 || zR0 || zY0);
        if (z4) {
            synchronized (this.f12934F) {
                z10 = this.d != d.f6479w;
            }
            if (z10) {
                return true;
            }
        }
        return zT || zE0 || z11 || z7;
    }
}

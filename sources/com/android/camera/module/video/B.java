package com.android.camera.module.video;

import A.C0589l2;
import A.C0644w3;
import A.O;
import A.S;
import A.W;
import P5.C0996g;
import P5.C0998h;
import Xb.C1116f;
import android.content.ContentValues;
import android.content.Intent;
import android.media.CamcorderProfile;
import android.media.MediaRecorder;
import android.text.TextUtils;
import android.util.Range;
import android.util.Size;
import b0.C1297f0;
import b0.W0;
import b0.Y;
import b0.Z;
import b0.b1;
import com.android.camera.R;
import com.android.camera.fragment.beauty.C1497p;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.android.camera.module.VideoBase;
import com.android.camera.module.video.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.basic.Global;
import defpackage.C0491;
import f0.C2297J;
import f0.d0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.poi.hslf.model.Shape;
import p4.C3134a;
import s3.InterfaceC3314j;
import v3.C3470n;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class B {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public byte[] f15697A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15700a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Size f15701c;
    public boolean d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f15702f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f15704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public C3134a f15705i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CamcorderProfile f15706j;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ContentValues f15709m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ContentValues f15710n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f15711o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f15712p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f15714r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f15715s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f15716t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f15717u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f15718v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public C1497p f15719w;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f15722z;
    public int b = 5;
    public String e = "normal";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Range<Integer> f15703g = new Range<>(0, 0);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f15707k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile AtomicInteger f15708l = new AtomicInteger(0);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f15713q = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public long f15720x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public long f15721y = 0;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f15698B = false;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public int f15699C = 0;

    public final void a() {
        if (this.f15714r != null) {
            File file = new File(this.f15714r);
            if (!file.exists()) {
                Log.d("UserRecordSetting", "no video file: " + this.f15714r, new Object[0]);
                this.f15714r = null;
                return;
            }
            if (file.length() == 0) {
                file.delete();
                Log.d("UserRecordSetting", "delete empty video file: " + this.f15714r, new Object[0]);
                this.f15714r = null;
            }
        }
    }

    @JacocoForceIgnore
    public final void b() {
        if (this.f15714r != null) {
            File file = new File(this.f15714r);
            if (file.exists()) {
                file.delete();
                Log.d("UserRecordSetting", "delete video file: " + this.f15714r, new Object[0]);
            }
        }
    }

    public final void c() {
        C3134a c3134a = this.f15705i;
        if (c3134a == null) {
            Log.d("UserRecordSetting", "delete invalid file fail, mVideoFile is null", new Object[0]);
            return;
        }
        try {
            String strF = c3134a.f();
            if (!TextUtils.isEmpty(strF)) {
                D.d(strF);
            }
        } catch (Exception e) {
            Log.e("UserRecordSetting", W.d(e, "delete invalid file fail Exception : "), new Object[0]);
        }
        this.f15705i.a();
    }

    public final int d() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.w();
        CamcorderProfile camcorderProfile = this.f15706j;
        if (camcorderProfile != null) {
            return camcorderProfile.videoFrameRate;
        }
        return 30;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long e(int i10, long j10) {
        boolean z4;
        int i11 = this.f15700a;
        if (i11 == 0 || j10 < i11 - 60000) {
            z4 = false;
        } else {
            long j11 = this.f15715s;
            if (j11 == 0 || j11 > 1000000) {
                z4 = true;
            }
        }
        boolean z7 = i10 == 164;
        if (z4) {
            return ((long) (z7 ? 0 : 999)) + Math.max(0L, ((long) i11) - j10);
        }
        return j10;
    }

    public final boolean f(int i10) {
        return h() && D.i(i10) == 120;
    }

    public final boolean g(int i10) {
        return h() && D.i(i10) == 60;
    }

    public final boolean h() {
        return this.b == C0996g.e() || new Size(3840, 2160).equals(this.f15701c);
    }

    public final boolean i() {
        int i10 = this.b;
        return i10 == 3001 || i10 == C0996g.f() || new Size(7680, 4320).equals(this.f15701c);
    }

    public final boolean j() {
        return "normal".equals(this.e);
    }

    public final boolean k(C0996g c0996g, int i10, InterfaceC3314j interfaceC3314j) {
        if (i10 == 227) {
            return true;
        }
        if (com.android.camera.data.data.v.I(i10)) {
            Log.i("UserRecordSetting", C0644w3.i("needChooseVideoBeauty master filter On ", i10), new Object[0]);
            return true;
        }
        if ((C0998h.b3(c0996g) && com.android.camera.data.data.h.e1()) || (C0998h.a3(c0996g) && com.android.camera.data.data.v.g0())) {
            Log.i("UserRecordSetting", C0644w3.i("needChooseVideoBeauty video bokeh On ", i10), new Object[0]);
            return true;
        }
        if (!C0998h.X2(c0996g)) {
            Log.i("UserRecordSetting", "needChooseVideoBeauty not support video beauty", new Object[0]);
            return false;
        }
        d0 d0Var = (d0) Z.a.i().v(d0.class);
        if (d0Var.f21817p) {
            Log.i("UserRecordSetting", C0644w3.i("needChooseVideoBeauty video beauty On ", i10), new Object[0]);
            return com.android.camera.data.data.h.p0(i10, this.f15719w);
        }
        if (d0Var.I(i10, interfaceC3314j.x0())) {
            Log.i("UserRecordSetting", C0644w3.i("needChooseVideoBeauty video shine force On ", i10), new Object[0]);
            return true;
        }
        Log.i("UserRecordSetting", C0644w3.i("needChooseVideoBeauty false ", i10), new Object[0]);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x03ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i10, int i11, C1116f c1116f, int i12) {
        int iT;
        CamcorderProfile camcorderProfileE;
        Range<Integer> range;
        boolean zK2;
        boolean zJ2;
        Range<Integer> range2;
        if (i11 != 172) {
            iT = com.android.camera.data.data.j.t(i10, i11);
            Log.d("UserRecordSetting", C0644w3.i("getQuality: quality = ", iT), new Object[0]);
        } else {
            iT = 6;
        }
        int iF = C1116f.f(c1116f.f10117a);
        if (iF > -1) {
            iT = iF == 1 ? com.android.camera.data.data.j.t(i10, i11) : iF == 0 ? iF : com.android.camera.data.data.j.a(i10, i11, ((C1297f0) Z.a.a().v(C1297f0.class)).o(i11, String.valueOf(iF), false));
        }
        this.e = Z.a.i().g("pref_video_speed_fast_key", false) ? "fast" : "normal";
        if (i11 == 172) {
            this.e = SlowMotionModule.VIDEO_MODE_960;
        } else if (i11 != 208) {
            this.f15704h = null;
        } else {
            this.e = VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY;
        }
        this.f15707k = 0;
        this.d = false;
        if ("fast".equals(this.e) || VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.e)) {
            if (VideoBase.VIDEO_MODE_FILM_EXPOSUREDELAY.equals(this.e)) {
                this.f15707k = Integer.parseInt("10000");
            } else {
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.q0() || c3593b.r0()) {
                    this.f15707k = Integer.parseInt(Z.a.i().l("pref_new_video_time_lapse_frame_interval_key", ((C2297J) Z.a.i().v(C2297J.class)).getDefaultValue(160)));
                } else {
                    this.f15707k = Integer.parseInt(Z.a.f().l("pref_video_time_lapse_frame_interval_key", Global.getContext().getString(R.string.ghe)));
                }
            }
            boolean z7 = this.f15707k != 0;
            this.d = z7;
            if (z7) {
                int i13 = iT + 1000;
                if (i13 < 1000 || i13 > 1008) {
                    this.d = false;
                    W0 w0A = Z.a.a();
                    w0A.f();
                    w0A.q("pref_video_speed_key", "normal");
                    w0A.b();
                    this.e = "normal";
                } else {
                    iT = i13;
                }
            }
            this.b = iT % 1000;
        } else if (i11 == 172) {
            this.b = 6;
            Size size = C.f15724c;
            iT = Integer.parseInt(((Z) Z.a.a().v(Z.class)).getComponentValue(172));
            if (iT == 5) {
                size = C.b;
                this.b = iT;
            }
            if (iT == 8) {
                size = C.d;
                this.b = iT;
            }
            String componentValue = ((Y) Z.a.a().v(Y.class)).getComponentValue(172);
            this.f15704h = componentValue;
            ArrayList<String> arrayList = y.f15822a;
            if ("slow_motion_120".equals(componentValue) || "slow_motion_480".equals(this.f15704h)) {
                m(size, 120);
            } else if ("slow_motion_240".equals(this.f15704h) || "slow_motion_960".equals(this.f15704h)) {
                m(size, PsExtractor.VIDEO_STREAM_MASK);
            } else if ("slow_motion_480_direct".equals(this.f15704h) || "slow_motion_1920".equals(this.f15704h)) {
                m(size, 480);
            } else if ("slow_motion_960_direct".equals(this.f15704h) || "slow_motion_3840".equals(this.f15704h)) {
                m(size, 960);
            }
        } else {
            this.b = iT;
        }
        if (i11 != 172 && f(i10)) {
            m(C.d, 120);
        }
        boolean zB0 = F3.f.T().b0(i10);
        if ((iT == 8 || iT == 1008) && F3.f.T().b0(zB0 ? 1 : 0)) {
            ArrayList arrayListQ3 = C0998h.Q3(F3.f.T().O(zB0 ? 1 : 0));
            Iterator it = arrayListQ3.iterator();
            while (it.hasNext()) {
                if (b1.d(((Integer) it.next()).intValue()) == 2048) {
                    Log.d("UserRecordSetting", "fetchProfile, front custom size fps range: " + arrayListQ3, new Object[0]);
                    Global.getApplication();
                    camcorderProfileE = com.android.camera.data.data.h.e(0, iT);
                    break;
                }
            }
            Global.getApplication();
            camcorderProfileE = com.android.camera.data.data.h.e(zB0 ? 1 : 0, iT);
        } else {
            Global.getApplication();
            camcorderProfileE = com.android.camera.data.data.h.e(zB0 ? 1 : 0, iT);
        }
        this.f15706j = camcorderProfileE;
        C0996g c0996gP = F3.f.T().P();
        if (C0998h.D3(c0996gP) && com.android.camera.data.data.h.v0()) {
            this.f15706j.videoCodec = 5;
        } else if (C0998h.F3(c0996gP) && com.android.camera.data.data.h.t0()) {
            this.f15706j.videoCodec = 5;
        } else if (C0998h.G3(c0996gP) && com.android.camera.data.data.h.u0()) {
            this.f15706j.videoCodec = 5;
        } else if (C3593b.C0436b.f29857a.e.h5() && com.android.camera.data.data.h.b1()) {
            this.f15706j.videoCodec = C.b.f15727a;
        } else {
            this.f15706j.videoCodec = com.android.camera.data.data.h.S();
        }
        this.f15712p = this.f15706j.fileFormat;
        int i14 = D.i(i10);
        if (i14 == 0) {
            i14 = this.f15706j.videoFrameRate;
        }
        Locale locale = Locale.ENGLISH;
        CamcorderProfile camcorderProfile = this.f15706j;
        Log.d("UserRecordSetting", O.c(C0589l2.b(i14, camcorderProfile.videoFrameWidth, "frameRate=", " profileSize=", "x"), camcorderProfile.videoFrameHeight, camcorderProfile.videoCodec, " codec="), new Object[0]);
        if (i11 == 162 && f(i10) && (range2 = this.f15703g) != null) {
            this.f15702f = ((Integer) range2.getUpper()).intValue();
        } else if (L.f15593a != 172 || (range = this.f15703g) == null) {
            this.f15702f = this.f15706j.videoFrameRate;
        } else {
            this.f15702f = ((Integer) range.getUpper()).intValue();
        }
        if (i11 == 172) {
            this.f15722z = ((Integer) this.f15703g.getUpper()).intValue();
        } else {
            String strK = ((C1297f0) Z.a.a().v(C1297f0.class)).f11284f.f11287a.k(i11);
            this.f15722z = TextUtils.isEmpty(strK) ? 30 : Integer.parseInt(strK);
        }
        String str = this.f15704h;
        ArrayList<String> arrayList2 = y.f15822a;
        boolean zEquals = "slow_motion_960_direct".equals(str);
        this.f15700a = 0;
        if (!Xe.u.O(y.f15822a, this.f15704h) && !zEquals) {
            Intent intent = c1116f.f10117a;
            if (intent == null ? false : intent.hasExtra("android.intent.extra.durationLimit")) {
                Intent intent2 = c1116f.f10117a;
                this.f15700a = (intent2 == null ? 0 : intent2.getIntExtra("android.intent.extra.durationLimit", 0)) * 1000;
            } else if (!com.android.camera.data.data.m.e(this.b) || this.d) {
                this.f15700a = 0;
            } else {
                C0996g c0996gP2 = F3.f.T().P();
                int iH0 = C0998h.h0(c0996gP2);
                if ((iH0 & 1) != 0) {
                    zK2 = false;
                } else {
                    boolean z10 = C3593b.f29847h;
                    zK2 = C3593b.C0436b.f29857a.e.K2();
                }
                if (zK2 && i()) {
                    this.f15700a = Shape.EMU_PER_CENTIMETER;
                } else {
                    if ((((iH0 & 2) == 0 && (com.android.camera.data.data.h.t0() || com.android.camera.data.data.h.u0())) ? com.android.camera.data.data.j.e0(i11) : false) || com.android.camera.data.data.m.o(i11, iH0)) {
                        this.f15700a = Shape.EMU_PER_CENTIMETER;
                    } else if ((8 & iH0) == 0 && i11 == 214 && com.android.camera.data.data.m.i(null)) {
                        String componentValue2 = ((C1297f0) Z.a.a().v(C1297f0.class)).getComponentValue(i11);
                        boolean z11 = !TextUtils.isEmpty(componentValue2) && componentValue2.startsWith("8,24");
                        if (z11) {
                            this.f15700a = 300000;
                        } else {
                            if (((iH0 & 32) == 0) && f(C0998h.i(c0996gP2))) {
                                this.f15700a = Shape.EMU_PER_CENTIMETER;
                            } else {
                                if ((iH0 & 16) != 0) {
                                    zJ2 = false;
                                } else {
                                    boolean z12 = C3593b.f29847h;
                                    zJ2 = C3593b.C0436b.f29857a.e.J2();
                                }
                                if (zJ2 && h()) {
                                    this.f15700a = 480000;
                                } else if (g(C0998h.i(c0996gP2))) {
                                    if ((65536 & iH0) != 0) {
                                        this.f15700a = 480000;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i15 = this.f15700a;
            if (i15 != 0 && i15 < 1000) {
                this.f15700a = 1000;
            }
        } else if (com.android.camera.data.data.j.C(i11)) {
            this.f15700a = 0;
        } else if (zEquals) {
            this.f15700a = 30000;
        } else {
            boolean z13 = C3593b.f29847h;
            C3593b c3593b2 = C3593b.C0436b.f29857a;
            if (c3593b2.e.K0() == 1) {
                C0491 c0491 = c3593b2.e;
                this.f15700a = ((((c0491.G5() * 30) / 4) * 1000) / y.a(this.f15704h)) + (c0491.F5() * 1000) + (c0491.H5() * 1000);
            } else {
                this.f15700a = 2000;
            }
        }
        CamcorderProfile camcorderProfile2 = this.f15706j;
        int i16 = camcorderProfile2.videoFrameWidth;
        int i17 = camcorderProfile2.videoFrameHeight;
        C0996g c0996gO = F3.f.T().O(i10);
        if (c0996gO == null) {
            Log.d("UserRecordSetting", "initVideoSize: cameraCapabilities is null", new Object[0]);
        } else {
            Size sizeE = C3470n.e(c0996gO.c0(32772, MediaRecorder.class), ((double) i16) / ((double) i17), i16, i17);
            this.f15701c = sizeE;
            Log.d("UserRecordSetting", C0644w3.j("initVideoSize: ", sizeE), new Object[0]);
        }
        this.f15716t = i12;
        this.f15717u = i11;
        Log.d("UserRecordSetting", "initModuleIndex: " + this.f15717u, new Object[0]);
        this.f15718v = i10;
        Log.d("UserRecordSetting", "initActualCameraId: " + this.f15718v, new Object[0]);
    }

    public final void m(Size size, int i10) {
        try {
            Range<Integer> range = null;
            for (Range<Integer> range2 : F3.f.T().P().Z(size)) {
                if (((Integer) range2.getUpper()).intValue() == i10 && (range == null || ((Integer) range.getLower()).intValue() < ((Integer) range2.getLower()).intValue())) {
                    range = range2;
                }
            }
            this.f15703g = range;
        } catch (Exception e) {
            Log.e("UserRecordSetting", S.h(e, new StringBuilder("updateHfrFPSRange fail : ")), new Object[0]);
        }
    }
}

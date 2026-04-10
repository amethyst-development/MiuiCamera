package H0;

import A.B2;
import A.C0644w3;
import A.N2;
import A.W;
import android.content.ContentValues;
import android.location.Location;
import android.media.CamcorderProfile;
import android.media.MediaCodec;
import android.util.Pair;
import android.util.Size;
import android.view.Surface;
import com.android.camera.data.data.h;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.video.D;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.dualcam.mode.DualVideoRecordModule;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import l4.C;
import p4.C3134a;
import vb.p;
import vb.q;
import vb.s;
import vb.v;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3238a;
    public final p b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Surface f3239c;
    public final CamcorderProfile d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ContentValues f3240f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Location f3241g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c f3242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3244j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f3245k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f3246l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C3134a f3247m;

    /* JADX INFO: renamed from: H0.a$a, reason: collision with other inner class name */
    public class C0045a implements p.a {
        public C0045a() {
        }

        @Override // vb.p.a
        @JacocoForceIgnore
        public final void onError(int i10, int i11) {
            Log.e("MiRecorder", B2.e(i10, i11, "MediaRecorder error. what=", " extra="), new Object[0]);
            if (i10 == 1 || i10 == 100) {
                a aVar = a.this;
                if (aVar.f3243i) {
                    DualVideoRecordModule.this.stopVideoRecording(false);
                }
            }
        }
    }

    public class b implements p.b {
        public b() {
        }

        @Override // vb.p.b
        @JacocoForceIgnore
        public final void a(int i10) {
            a aVar = a.this;
            if (!aVar.f3243i) {
                Log.w("MiRecorder", C0644w3.i("onInfo: ignore event ", i10), new Object[0]);
            } else if (i10 != 800 && i10 != 801) {
                Log.w("MiRecorder", C0644w3.i("onInfo what : ", i10), new Object[0]);
            } else {
                Log.w("MiRecorder", "reached max size.", new Object[0]);
                DualVideoRecordModule.this.stopVideoRecording(false);
            }
        }
    }

    public interface c {
    }

    public a(int i10, Location location, long j10, int i11, c cVar, Size size) throws IllegalStateException {
        int iA;
        this.f3238a = i10;
        this.f3241g = location;
        this.f3242h = cVar;
        boolean z4 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.e.O3()) {
            this.b = new s();
        } else {
            this.b = new v();
        }
        this.f3239c = MediaCodec.createPersistentInputSurface();
        CamcorderProfile camcorderProfile = CamcorderProfile.get(0, 6);
        this.d = camcorderProfile;
        camcorderProfile.videoCodec = h.S();
        int i12 = this.d.fileFormat;
        String strG = androidx.concurrent.futures.a.g(new SimpleDateFormat("'VID'_yyyyMMdd_HHmmss", Locale.ENGLISH).format(new Date(System.currentTimeMillis())), C0644w3.i("_", i10));
        StringBuilder sbG = androidx.constraintlayout.core.a.g(strG);
        sbG.append(D.a(i12));
        String string = sbG.toString();
        String strB = D.b(i12);
        String strC = C.c(string);
        Log.d("MiRecorder", N2.g("genContentValues: path=", strC), new Object[0]);
        ContentValues contentValues = new ContentValues(8);
        contentValues.put("title", strG);
        contentValues.put("_display_name", string);
        contentValues.put("mime_type", strB);
        contentValues.put("_data", strC);
        contentValues.put("resolution", size.getWidth() + "x" + size.getHeight());
        Location locationC = q3.b.j().f27599a.c();
        if (locationC != null && (locationC.getLatitude() != 0.0d || locationC.getLongitude() != 0.0d)) {
            contentValues.put("latitude", Double.valueOf(locationC.getLatitude()));
            contentValues.put("longitude", Double.valueOf(locationC.getLongitude()));
        }
        contentValues.put("relative_path", "DCIM/Camera/");
        contentValues.put("is_pending", (Integer) 1);
        contentValues.put("save_cover", Boolean.TRUE);
        this.f3240f = contentValues;
        this.e = contentValues.getAsString("_data");
        C3134a c3134a = new C3134a(Global.getApplication());
        this.f3247m = c3134a;
        c3134a.a();
        this.f3247m.d = this.f3240f;
        try {
            q qVar = new q();
            ArrayList arrayList = new ArrayList();
            qVar.f29340a = true;
            qVar.f29342f = 1;
            CamcorderProfile camcorderProfile2 = this.d;
            qVar.f29348l = camcorderProfile2.fileFormat;
            qVar.f29343g = camcorderProfile2.videoCodec;
            qVar.f29347k = new Size(camcorderProfile2.videoFrameHeight, camcorderProfile2.videoFrameWidth);
            qVar.f29346j = this.d.videoFrameRate;
            Log.d("MiRecorder", "setVideoFrameRate: " + this.d.videoFrameRate, new Object[0]);
            CamcorderProfile camcorderProfile3 = this.d;
            if (5 == camcorderProfile3.videoCodec) {
                Size size2 = com.android.camera.module.video.C.b;
                iA = com.android.camera.module.video.C.a(camcorderProfile3, camcorderProfile3.videoFrameRate);
                Log.d("MiRecorder", "H265 bitrate: " + iA, new Object[0]);
            } else {
                int i13 = camcorderProfile3.videoBitRate;
                Log.d("MiRecorder", "H264 bitrate: " + i13, new Object[0]);
                iA = i13;
            }
            qVar.f29344h = iA;
            qVar.d = 320000;
            CamcorderProfile camcorderProfile4 = this.d;
            qVar.b = camcorderProfile4.audioChannels;
            qVar.e = camcorderProfile4.audioSampleRate;
            qVar.f29341c = camcorderProfile4.audioCodec;
            qVar.f29351o = 0;
            if (location != null) {
                qVar.f29350n = new Pair<>(Float.valueOf((float) location.getLatitude()), Float.valueOf((float) location.getLongitude()));
            }
            if (j10 > 0) {
                Log.v("MiRecorder", "maxFileSize=" + j10);
                this.b.f(j10);
                if (j10 > 3670016000L) {
                    arrayList.add("param-use-64bit-offset=1");
                }
            }
            qVar.f29353q = i11;
            qVar.f29354r = arrayList;
            this.f3247m.k(this.b, true);
            this.b.d(this.f3239c);
            this.b.j(qVar);
            this.b.prepare();
            this.b.m(new C0045a());
            this.b.b(new b());
        } catch (Exception e) {
            Log.e("MiRecorder", "prepare failed for " + this.e, e);
            b();
            throw new IllegalStateException("mRecorder err");
        }
    }

    @JacocoForceIgnore
    public final void a() {
        if (this.e != null) {
            File file = new File(this.e);
            if (!file.exists()) {
                Log.d("MiRecorder", "no video file: " + this.e, new Object[0]);
                this.e = null;
                return;
            }
            if (file.length() == 0) {
                file.delete();
                Log.d("MiRecorder", "delete empty video file: " + this.e, new Object[0]);
                this.e = null;
            }
        }
    }

    public final void b() {
        Log.d("MiRecorder", "release: ", new Object[0]);
        try {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.b.reset();
                Log.v("MiRecorder", "reset: t1=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                this.b.release();
                Log.v("MiRecorder", "release: t2=" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                this.f3239c.release();
                this.f3243i = false;
                this.f3244j = false;
            } catch (IllegalStateException e) {
                Log.w("MiRecorder", "release err", e);
            }
        } finally {
            a();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("MiRecorder{mId=");
        sb2.append(this.f3238a);
        sb2.append(", mCurrentVideoFilename='");
        return W.h(sb2, this.e, "'}");
    }
}

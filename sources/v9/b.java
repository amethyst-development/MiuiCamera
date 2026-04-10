package v9;

import A.C0644w3;
import A.O;
import A.S;
import A.X;
import P9.l;
import P9.r;
import android.media.Image;
import android.util.Size;
import androidx.annotation.NonNull;
import com.android.camera.log.Log;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.protocol.ICustomCaptureResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f29150a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29151c;
    public final long d;
    public final boolean e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f29153g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f29155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f29156j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29157k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f29158l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f29159m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Size f29160n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public d f29161o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public r.c f29162p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public r.b f29163q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public l f29164r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f29165s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f29166t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final String f29167u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public C3497a f29168v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0417b f29169w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f29170x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f29171y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f29152f = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29154h = 0;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f29172a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public ICustomCaptureResult f29173c;
        public Image d;
        public Image e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f29174f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public Image f29175g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @NonNull
        public d f29176h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f29177i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f29178j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f29179k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f29180l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public boolean f29181m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f29182n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public long f29183o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public String f29184p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public final long f29185q = System.currentTimeMillis();

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public ArrayList f29186r;

        public a(int i10, boolean z4, @NonNull d dVar, boolean z7, boolean z10) {
            this.b = i10;
            this.f29174f = z4;
            this.f29176h = dVar;
            this.f29181m = z7;
            this.f29177i = z10;
        }

        public final void a() {
            ImagePool halPoolInstance = ImagePool.getHalPoolInstance();
            Image image = this.d;
            if (image != null) {
                image.close();
                halPoolInstance.releaseImage(this.d);
                this.d = null;
            }
            Image image2 = this.e;
            if (image2 != null) {
                image2.close();
                halPoolInstance.releaseImage(this.e);
                this.e = null;
            }
            Image image3 = this.f29175g;
            if (image3 != null) {
                image3.close();
                halPoolInstance.releaseImage(this.f29175g);
                this.f29175g = null;
            }
            ArrayList arrayList = this.f29186r;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Image image4 = ((e) it.next()).f29191a;
                    if (image4 != null) {
                        image4.close();
                        halPoolInstance.releaseImage(image4);
                    }
                    it.remove();
                }
            }
        }

        public final void b() {
            ArrayList arrayList = this.f29186r;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    Locale locale = Locale.ENGLISH;
                    Log.d("CaptureData", "handle pending image: fusionType = " + this.f29176h + ", cameraType = " + eVar.b + ", imageType = " + eVar.f29192c + ", isPool = " + eVar.d, new Object[0]);
                    f(eVar.f29191a, eVar.b, eVar.f29192c, eVar.d, this.f29176h);
                    it.remove();
                }
            }
        }

        public final boolean c() {
            boolean z4 = true;
            boolean z7 = (this.f29174f && this.f29175g == null) ? false : true;
            Log.d("CaptureData", "isDataReady(): mResult: " + this.f29173c + " mMainImage: " + this.d + " mSubImage: " + this.e + " isTuningDataReady: " + z7 + " isHasCaptureData: " + this.f29181m, new Object[0]);
            int i10 = this.b;
            if (2 != i10 ? 1 != i10 || this.f29173c == null || this.d == null || !z7 || !this.f29181m : this.f29176h.d() == 0 || this.f29176h.b() == this.f29176h.c() ? this.f29173c == null || this.d == null || this.e == null || !z7 || !this.f29181m : this.f29173c == null || ((this.d == null && this.e == null) || !z7 || !this.f29181m)) {
                z4 = false;
            }
            Log.d("CaptureData", O.b("isDataReady(): ", z4), new Object[0]);
            return z4;
        }

        public final void d(ICustomCaptureResult iCustomCaptureResult, boolean z4) {
            this.f29173c = iCustomCaptureResult;
            this.f29172a = z4;
            if (this.f29181m) {
                b();
            }
        }

        public final void e(Image image, int i10, boolean z4) {
            if (i10 == 0) {
                this.d = image;
                this.f29178j = z4;
                if (image != null) {
                    try {
                        this.f29183o = image.getTimestamp();
                        return;
                    } catch (Exception e) {
                        Log.e("CaptureData", "setImage: mainImage = " + image, e);
                        return;
                    }
                }
                return;
            }
            if (i10 == 1) {
                this.e = image;
                this.f29179k = z4;
                if (0 != this.f29183o || image == null) {
                    return;
                }
                try {
                    this.f29183o = image.getTimestamp();
                    return;
                } catch (Exception e2) {
                    Log.e("CaptureData", "setImage: subImage = " + image, e2);
                    return;
                }
            }
            if (i10 != 2) {
                Log.e("CaptureData", C0644w3.i("setImage: unknown target: ", i10), new Object[0]);
                return;
            }
            this.f29175g = image;
            this.f29180l = z4;
            if (0 != this.f29183o || image == null) {
                return;
            }
            try {
                this.f29183o = image.getTimestamp();
            } catch (Exception e4) {
                Log.e("CaptureData", "setImage: tuningImage = " + image, e4);
            }
        }

        public final void f(@NonNull Image image, int i10, int i11, boolean z4, @NonNull d dVar) {
            int iD = dVar.d();
            if (iD == 1) {
                if (i10 == 3) {
                    e(image, 1, z4);
                    return;
                } else if (i11 == 2) {
                    e(image, 2, z4);
                    return;
                } else {
                    e(image, 0, z4);
                    return;
                }
            }
            if (iD != 2 && iD != 3) {
                e(image, i11, z4);
                return;
            }
            if (i10 == 6) {
                e(image, 1, z4);
            } else if (i11 == 2) {
                e(image, 2, z4);
            } else {
                e(image, 0, z4);
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CaptureDataBean{mResult=[");
            ICustomCaptureResult iCustomCaptureResult = this.f29173c;
            sb2.append(iCustomCaptureResult == null ? "NULL" : Long.valueOf(iCustomCaptureResult.getTimeStamp()));
            sb2.append("], mFirstTimestamp=");
            sb2.append(this.f29182n);
            sb2.append('}');
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: v9.b$b, reason: collision with other inner class name */
    public static final class C0417b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f29187a;
    }

    public b(int i10, int i11, int i12, long j10, String str, boolean z4, @NonNull l lVar) {
        this.f29150a = i10;
        this.b = i11;
        this.f29151c = i12;
        this.d = j10;
        this.e = z4;
        this.f29167u = str;
        this.f29164r = lVar;
        C0417b c0417b = new C0417b();
        c0417b.f29187a = j10;
        this.f29169w = c0417b;
        this.f29161o = d.b;
    }

    public final h a() {
        Log.d("CaptureData", "getNextDispatchTaskData: E. dispatchedNum = %d, readyNum = %d", Integer.valueOf(this.f29166t), Integer.valueOf(this.f29154h));
        int i10 = this.f29154h;
        ArrayList arrayList = this.f29152f;
        int size = arrayList.size();
        if (i10 > size) {
            Locale locale = Locale.ENGLISH;
            Log.w("CaptureData", X.g(i10, size, "getNextDispatchTaskData: readyNum(", ") is larger than availableNum(", ")"), new Object[0]);
            i10 = size;
        }
        if (this.f29166t >= i10) {
            Log.d("CaptureData", "getNextDispatchTaskData: X. No data.", new Object[0]);
            return null;
        }
        ArrayList arrayList2 = new ArrayList(this.f29154h - this.f29166t);
        boolean z4 = this.f29166t == 0;
        while (true) {
            int i11 = this.f29166t;
            if (i11 >= i10) {
                h hVar = new h(arrayList2, z4, ((a) arrayList.get(0)).f29182n, this.f29165s, this.f29161o);
                hVar.f29242f = this.f29170x;
                Log.d("CaptureData", "getNextDispatchTaskData: X. dispatchedNum = %d, readyNum = %d", Integer.valueOf(this.f29166t), Integer.valueOf(this.f29154h));
                return hVar;
            }
            this.f29166t = i11 + 1;
            arrayList2.add((a) arrayList.get(i11));
        }
    }

    public final boolean b() {
        return this.f29154h == this.f29151c;
    }

    public final String toString() {
        Locale locale = Locale.ENGLISH;
        int i10 = this.b;
        StringBuilder sb2 = new StringBuilder("CaptureData{algoType=");
        androidx.concurrent.futures.a.h(sb2, this.f29150a, ", streamNum=", i10, ", burstNum=");
        sb2.append(this.f29151c);
        sb2.append(", captureTimestamp=");
        sb2.append(this.d);
        sb2.append(", isAbandoned=");
        return S.j(sb2, this.e, "}");
    }
}

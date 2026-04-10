package m0;

import A.N;
import A.N2;
import A.P;
import Mf.f;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;

/* JADX INFO: renamed from: m0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2940b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Long f23999a;
    public Long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Long f24000c;
    public String d;
    public int e = 1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f24001f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f24002g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f24003h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f24004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f24005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f24006k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f24007l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f24008m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f24009n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f24010o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f24011p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f24012q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f24013r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f24014s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f24015t;

    public final boolean a(String str, int i10, boolean z4, boolean z7, boolean z10, long j10) {
        String[] strArrSplit = str.split("_");
        String str2 = this.d;
        int i11 = this.f24014s;
        if (2 == i11) {
            Log.d("SaveTask", N2.g("save task departed for final image has requested, path: ", str2), new Object[0]);
            return true;
        }
        if (1 == i11) {
            Log.d("SaveTask", N2.g("save task departed for final image received, path: ", str2), new Object[0]);
            return true;
        }
        if (z7 || i10 <= 1 || i10 == this.f24015t) {
            if (z4 || !strArrSplit[0].equals(Global.getApplication().getPackageName()) || str.equals(this.f24004i)) {
                return !z7 && z10 && j10 - this.b.longValue() > 40000;
            }
            Log.d("SaveTask", P.f(N.i("save task departed for applicationId(", str, ") != task applicationId("), this.f24004i, "), path: ", str2), new Object[0]);
            return true;
        }
        StringBuilder sbG = f.g(i10, "save task departed for miviBgServiceId(", ") != task miviBgServiceId(");
        sbG.append(this.f24015t);
        sbG.append("), path: ");
        sbG.append(str2);
        Log.d("SaveTask", sbG.toString(), new Object[0]);
        return true;
    }

    public final boolean b() {
        return this.f24000c != null;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SaveTask{id=");
        sb2.append(this.f23999a);
        sb2.append(", startTime=");
        sb2.append(this.b);
        sb2.append(", mediaStoreId=");
        sb2.append(this.f24000c);
        sb2.append(", path='");
        sb2.append(this.d);
        sb2.append("', status=");
        sb2.append(this.e);
        sb2.append(", percentage=");
        sb2.append(this.f24001f);
        sb2.append(", jpegRotation=");
        sb2.append(this.f24002g);
        sb2.append(", noGaussian=");
        sb2.append(this.f24003h);
        sb2.append(", applicationId=");
        sb2.append(this.f24004i);
        sb2.append(", thumbnailPath='");
        sb2.append(this.f24005j);
        sb2.append("', bucketId = ");
        sb2.append(this.f24011p);
        sb2.append(", progressAnimType = ");
        sb2.append(this.f24012q);
        sb2.append(", captureTimestamp = ");
        sb2.append(this.f24013r);
        sb2.append(", fullImageReceived = ");
        sb2.append(this.f24014s);
        sb2.append(", miviBgServiceId = ");
        return N.h(sb2, this.f24015t, '}');
    }
}

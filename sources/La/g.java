package La;

import Fe.b;
import Ma.b;
import android.media.Image;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean[] f4931a;
    public final /* synthetic */ h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Q0.e f4932c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b.a f4933f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f4934g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ h f4935h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e f4936i;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public g(e eVar, boolean[] zArr, h hVar, Q0.e eVar2, int i10, boolean z4, b.a aVar, boolean z7, h hVar2) {
        this.f4936i = eVar;
        this.f4931a = zArr;
        this.b = hVar;
        this.f4932c = eVar2;
        this.d = i10;
        this.e = z4;
        this.f4933f = aVar;
        this.f4934g = z7;
        this.f4935h = hVar2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f4931a[0] = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Q0.e eVar = this.f4932c;
        int i10 = this.d;
        boolean z4 = this.e;
        b.a aVar = this.f4933f;
        boolean z7 = this.f4934g;
        e eVar2 = this.f4936i;
        b.C0075b c0075b = eVar2.f4920K;
        h hVar = this.b;
        Image image = hVar.f4937a;
        if (image == null) {
            Log.e("CircularVideoEncoderV2", "drawFilter shuiyinGL image null ", new Object[0]);
        } else {
            try {
                c0075b.getClass();
                c0075b.a(eVar.d, eVar.f7955c, eVar.b);
                c0075b.f5229j = i10;
                c0075b.f5230k = z4;
                c0075b.f5242w = image;
                c0075b.f5228B = aVar;
                c0075b.f5232m = z7;
                eVar2.H(hVar);
            } catch (IllegalStateException e) {
                Log.e("CircularVideoEncoderV2", " drawFilter Error ", e);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 30) {
            Log.e("CircularVideoEncoderV2", "drawWartermark2_5 " + (this.f4935h.b / 1000) + " , " + jCurrentTimeMillis2 + "Ms", new Object[0]);
        }
    }
}

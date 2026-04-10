package Be;

import Me.C0951s;
import com.xiaomi.Video2GifEditer.EffectType;
import com.xiaomi.Video2GifEditer.MediaEffect;
import com.xiaomi.renderengine.log.LogRE;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1112a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1113c;

    public /* synthetic */ g(Object obj, boolean z4, int i10) {
        this.f1112a = i10;
        this.f1113c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1112a) {
            case 0:
                C0951s c0951s = ((k) this.f1113c).f1129G;
                c0951s.getClass();
                StringBuilder sb2 = new StringBuilder("setFixedSurfaceView:");
                boolean z4 = this.b;
                sb2.append(z4);
                LogRE.d("PreviewRenderer", sb2.toString());
                c0951s.f5544k = z4;
                break;
            default:
                gd.g gVar = (gd.g) this.f1113c;
                long j10 = gVar.f22253m;
                boolean z7 = this.b;
                if (j10 != 0) {
                    gVar.f22261u = z7;
                    HashMap map = new HashMap();
                    map.put("show_video_segment", String.valueOf(z7 ? 1 : 0));
                    MediaEffect.SetParamsForEffect(EffectType.VideoSegmentFilter, gVar.f22253m, map);
                }
                gVar.f22264y.post(new Qc.k(gVar, z7, 1));
                break;
        }
    }
}

package b0;

import com.android.camera.log.Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11311a;
    public final /* synthetic */ List b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1327v f11312c;

    public /* synthetic */ r(int i10, List list, C1327v c1327v) {
        this.f11311a = i10;
        this.b = list;
        this.f11312c = c1327v;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f11311a) {
            case 0:
                return C1327v.m(this.b, this.f11312c, (f0.Y) obj);
            default:
                f0.h0 it = (f0.h0) obj;
                kotlin.jvm.internal.l.f(it, "it");
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12814z = 0;
                dVar.f12804p = "220";
                dVar.f12793c = O9.c.ic_vector_config_subtitle_top_mm;
                dVar.f12799k = O9.f.pref_video_subtitle;
                this.b.add(dVar);
                Log.d(this.f11312c.TAG, "addSubtitleItem", new Object[0]);
                return We.s.f9920a;
        }
    }
}

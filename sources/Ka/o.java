package Ka;

import A3.B2;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l4.j f4307a;
    public final /* synthetic */ B2 b;

    public o(l4.j jVar, B2 b22) {
        this.f4307a = jVar;
        this.b = b22;
    }

    public final void a(@Nullable P9.o oVar) {
        l4.j jVar = this.f4307a;
        if (jVar != null) {
            Log.i("ImageSaver", "onVideoClipSavingCancelled: video = 0, timestamp = -1", new Object[0]);
            jVar.r(oVar, "empty", -1L);
        }
        this.b.run();
    }
}

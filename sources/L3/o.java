package L3;

import L3.p;
import com.android.camera.log.Log;
import com.android.camera.log.LogP;
import com.google.android.exoplayer2.C;
import e0.q;
import ge.C2649d;
import java.util.LinkedHashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements p.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4752a = 0;

    @Override // L3.p.a
    public final void a() {
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if ((iB == 162 || iB == 180) && com.android.camera.data.data.h.t0()) {
            LogP.i("PreviewWatchDogCallback", "Preview buffer do not across SurfaceTexture when Hdr10Plus is on.");
            return;
        }
        if (iB == 167 || iB == 187 || iB == 191) {
            return;
        }
        LogP.i("PreviewWatchDogCallback", "onNegative, PREVIEW_STUCK!!!");
        l.g().a(a.f4704t0, 2000L, new String[0]);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_camera_exception";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c("camera_stuck", "attr_feature_name");
        iVar.c("preview_stuck", "attr_error_msg");
        iVar.c(Long.valueOf(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS), "attr_cost_time");
        iVar.d();
    }

    @Override // L3.p.a
    public final boolean b() {
        int i10 = C2649d.f22286c;
        boolean z4 = this.f4752a != i10;
        Locale locale = Locale.ENGLISH;
        Log.d("PreviewWatchDogCallback", "currentFrameNO " + i10 + "; result=" + z4, new Object[0]);
        this.f4752a = i10;
        return z4;
    }

    @Override // L3.p.a
    public final boolean c() {
        return true;
    }

    @Override // L3.p.a
    public final void reset() {
        this.f4752a = 0;
    }
}

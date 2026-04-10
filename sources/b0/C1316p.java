package b0;

import V3.InterfaceC1094s0;
import com.android.camera.R;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.List;

/* JADX INFO: renamed from: b0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1316p implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11306a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f11307c;

    public /* synthetic */ C1316p(int i10, Object obj, Object obj2) {
        this.f11306a = i10;
        this.b = obj;
        this.f11307c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f11306a) {
            case 0:
                return C1327v.j((List) this.b, (C1327v) this.f11307c, (L) obj);
            default:
                InterfaceC1094s0 it = (InterfaceC1094s0) obj;
                kotlin.jvm.internal.l.f(it, "it");
                it.refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, R.string.gl9);
                it.refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, ((com.android.camera.data.data.c) this.b).getDisplayTitleString());
                if (((kotlin.jvm.internal.z) this.f11307c).f23421a) {
                    it.refreshFragment(SessionDescription.SUPPORTED_SDP_VERSION, O9.f.pref_camera_manually_exposure_value_abbr);
                }
                return We.s.f9920a;
        }
    }
}

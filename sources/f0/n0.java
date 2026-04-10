package f0;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import f0.w0;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.ui.lut.a f21904a;
    public boolean b;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        i(aVar.f12821a);
    }

    public final int g() {
        return this.mParentDataItem.i("pref_camera_pro_video_log_lut_select_position", 0);
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return String.valueOf(g());
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_pro_video_log_lut_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            this.mItems = Collections.emptyList();
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_pro_video_log_lut_format";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningVideoLogLut";
    }

    public final com.android.camera.ui.lut.a h(int i10) {
        if (this.f21904a == null) {
            i(i10);
        }
        return this.f21904a;
    }

    public final void i(int i10) {
        if (isSupportMode(i10)) {
            if (this.f21904a == null) {
                this.f21904a = new com.android.camera.ui.lut.a();
            }
            Bg.l.u(Schedulers.io(), new M2.a(this, i10, 5));
        }
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 164 || i10 == 180;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return com.android.camera.data.data.o.X(i10) && g() != 0;
    }

    public final void j(int i10) {
        this.mParentDataItem.o(i10, "pref_camera_pro_video_log_lut_select_position");
    }
}

package e0;

import A.W;
import androidx.annotation.NonNull;
import com.android.camera.data.data.v;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class j extends com.android.camera.data.data.c {
    public final String g(int i10) {
        if (i10 == 162) {
            return "pref_camera_track_focus_key_video_asd";
        }
        if (i10 == 163) {
            return "pref_camera_track_focus_key_capture_asd";
        }
        if (i10 == 167) {
            boolean z4 = C3593b.f29847h;
            return C3593b.C0436b.f29857a.M0() ? "pref_camera_track_focus_key_capture_asd" : "pref_camera_track_focus_key_capture_asd_unsupported";
        }
        if (i10 != 180) {
            return "pref_camera_track_focus_key_capture_asd_unsupported";
        }
        boolean z7 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.M0() ? "pref_camera_track_focus_key_video_asd" : "pref_camera_track_focus_key_video_asd_unsupported";
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return String.valueOf(Boolean.FALSE);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getItems() not supported"));
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 == 162) {
            return "pref_camera_track_focus_key_video";
        }
        if (i10 == 163) {
            return "pref_camera_track_focus_key_capture";
        }
        if (i10 == 167) {
            boolean z4 = C3593b.f29847h;
            return C3593b.C0436b.f29857a.M0() ? "pref_camera_track_focus_key_capture" : "pref_camera_track_focus_key_capture_unsupported";
        }
        if (i10 != 180) {
            return "pref_camera_track_focus_key_capture_unsupported";
        }
        boolean z7 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.M0() ? "pref_camera_track_focus_key_video" : "pref_camera_track_focus_key_video_unsupported";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalTrackFocus";
    }

    public final boolean h(int i10) {
        if (g(i10).equals("pref_camera_track_focus_key_capture_asd") || g(i10).equals("pref_camera_track_focus_key_video_asd")) {
            return this.mParentDataItem.g(g(i10), true);
        }
        return false;
    }

    public final boolean i(int i10) {
        if ((getKey(i10).equals("pref_camera_track_focus_key_capture") || getKey(i10).equals("pref_camera_track_focus_key_video")) && !v.T()) {
            return this.mParentDataItem.g(getKey(i10), false);
        }
        return false;
    }

    public final void j(int i10, boolean z4) {
        if (g(i10).equals("pref_camera_track_focus_key_capture_asd") || g(i10).equals("pref_camera_track_focus_key_video_asd")) {
            T9.a aVar = this.mParentDataItem;
            aVar.f();
            aVar.m(g(i10), z4);
            aVar.b();
        }
    }

    public final void k(int i10, boolean z4) {
        if (getKey(i10).equals("pref_camera_track_focus_key_capture") || getKey(i10).equals("pref_camera_track_focus_key_video")) {
            T9.a aVar = this.mParentDataItem;
            aVar.f();
            aVar.m(getKey(i10), z4);
            aVar.b();
        }
    }
}

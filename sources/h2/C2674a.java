package h2;

import V3.InterfaceC1059a0;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: h2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2674a implements InterfaceC1059a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<FragmentActivity> f22304a;

    public C2674a(ActivityBase activityBase) {
        this.f22304a = new WeakReference<>(activityBase);
    }

    public final int a(int i10) {
        if (i10 == 0) {
            return R.id.camera_app_root;
        }
        if (i10 == 1) {
            return R.id.control_layer;
        }
        if (i10 == 2) {
            return R.id.mode_selector;
        }
        switch (i10) {
            case 4:
                return R.id.bottom_zoom_toggle;
            case 5:
                return R.id.main_content;
            case 6:
                return R.id.bottom_popup_tips;
            case 7:
                return R.id.bottom_beauty;
            case 8:
                return R.id.full_screen_feature;
            case 9:
                return R.id.gallery_layout;
            case 10:
                return R.id.preview_surface_layout;
            case 11:
                return R.id.top_alert;
            case 12:
                return R.id.extra_main_top;
            case 13:
                return R.id.menu_layout;
            default:
                switch (i10) {
                    case 20:
                        return R.id.module_content_lower_layer;
                    case 21:
                        return R.id.module_content_mid_layer;
                    case 22:
                        return R.id.module_content;
                    default:
                        switch (i10) {
                            case 30:
                                return R.id.gl_root_cover;
                            case 31:
                                return R.id.debug_info_stub;
                            case 32:
                                return R.id.screen_hint_stub;
                            case 33:
                                return R.id.smart_ctrl_stub;
                            default:
                                throw new IllegalArgumentException("invalid view container type");
                        }
                }
        }
    }
}

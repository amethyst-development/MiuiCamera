package u2;

import android.content.DialogInterface;
import androidx.preference.CheckBoxPreference;
import com.android.camera.fragment.settings.CameraCommonPreferenceFragment;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CameraCommonPreferenceFragment f28670a;

    public c(CameraCommonPreferenceFragment cameraCommonPreferenceFragment) {
        this.f28670a = cameraCommonPreferenceFragment;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        CameraCommonPreferenceFragment cameraCommonPreferenceFragment = this.f28670a;
        ((CheckBoxPreference) cameraCommonPreferenceFragment.f14557w.findPreference("pref_video_cast")).setChecked(false);
        cameraCommonPreferenceFragment.f14569g0.setOnDismissListener(null);
        cameraCommonPreferenceFragment.f14569g0 = null;
    }
}

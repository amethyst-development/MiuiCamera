package R9;

import Y9.d;
import android.content.Intent;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements b {
    @Override // R9.b
    public final void b(int i10) {
        if (i10 == 2308) {
            d.a().b("pref_camera_first_use_permission_shown_key", Boolean.FALSE);
        }
    }

    @Override // R9.b
    public final Intent f(FragmentActivity fragmentActivity, boolean z4) {
        Intent intent = new Intent("miui.intent.action.APP_PERMISSION_USE");
        ArrayList<String> arrayList = new ArrayList<>(6);
        arrayList.add(fragmentActivity.getResources().getString(Q9.c.permission_camera));
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add(fragmentActivity.getResources().getString(Q9.c.permission_storage_aural));
            arrayList.add(fragmentActivity.getResources().getString(Q9.c.permission_storage_visual));
        } else {
            arrayList.add(fragmentActivity.getResources().getString(Q9.c.permission_storage));
        }
        arrayList.add(fragmentActivity.getResources().getString(Q9.c.permission_microphone));
        arrayList.add(fragmentActivity.getResources().getString(Q9.c.permission_location));
        intent.putStringArrayListExtra("extra_main_permission_groups", arrayList);
        intent.putExtra("extra_pkgname", "com.android.camera");
        return intent;
    }

    @Override // R9.b
    public final boolean g() {
        return !((Boolean) d.a().a(Boolean.TRUE, "pref_camera_first_use_permission_shown_key")).booleanValue();
    }
}

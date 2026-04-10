package R9;

import Y9.d;
import android.content.Intent;
import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import w7.C3593b;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements b {
    @Override // R9.b
    public final void b(int i10) {
        if (i10 == 1) {
            d.a().b("pref_camera_first_use_hint_shown_key", Boolean.FALSE);
        }
    }

    @Override // R9.b
    public final Intent f(FragmentActivity fragmentActivity, boolean z4) {
        Intent intent = new Intent("miui.intent.action.SYSTEM_PERMISSION_DECLARE_NEW");
        if (fragmentActivity.getPackageManager().queryIntentActivities(intent, 0).isEmpty()) {
            intent = new Intent("miui.intent.action.SYSTEM_PERMISSION_DECLARE");
        }
        intent.putExtra("all_purpose", fragmentActivity.getString(Q9.c.camera_newcta_message));
        intent.putExtra("mandatory_permission", true);
        ArrayList arrayList = new ArrayList(Collections.singletonList(fragmentActivity.getString(Q9.c.camera_newcta_permission_camera)));
        ArrayList arrayList2 = new ArrayList(Collections.singletonList(fragmentActivity.getString(Q9.c.camera_newcta_camera_message)));
        if (Build.VERSION.SDK_INT >= 33) {
            arrayList.add(fragmentActivity.getString(Q9.c.camera_newcta_permission_storage_visual));
            arrayList.add(fragmentActivity.getString(Q9.c.camera_newcta_permission_storage_aural));
            arrayList2.add(fragmentActivity.getString(Q9.c.camera_newcta_storage_message_vdieo_image));
            arrayList2.add(fragmentActivity.getString(Q9.c.camera_newcta_storage_message_audio));
        } else {
            arrayList.add(fragmentActivity.getString(Q9.c.camera_newcta_permission_storage));
            arrayList2.add(fragmentActivity.getString(Q9.c.camera_newcta_storage_message_1));
        }
        arrayList.add(fragmentActivity.getString(Q9.c.camera_newcta_permission_microphone));
        arrayList2.add(fragmentActivity.getString(Q9.c.camera_newcta_audio_message));
        intent.putExtra("runtime_perm", (String[]) arrayList.toArray(new String[0]));
        intent.putExtra("runtime_perm_desc", (String[]) arrayList2.toArray(new String[0]));
        intent.putExtra("show_locked", z4);
        intent.putExtra("optional_perm_show", false);
        intent.setPackage("com.miui.securitycenter");
        return intent;
    }

    @Override // R9.b
    public final boolean g() {
        Y9.a aVarA = d.a();
        boolean z4 = C3593b.f29847h;
        return !((Boolean) aVarA.a(Boolean.valueOf(C3593b.C0436b.f29857a.j0()), "pref_camera_first_use_hint_shown_key")).booleanValue();
    }
}

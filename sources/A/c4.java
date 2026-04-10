package A;

import androidx.preference.PreferenceScreen;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import com.xiaomi.camera.upgrade.preference.DrawablePreference;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c4 implements UpdateDialogFragment.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PreferenceScreen f275a;

    @Override // com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment.a
    public final void a(int i10) {
        Log.d("UpdateDialogButtonListener", C0644w3.i("onUpdateClick: status=", i10), new Object[0]);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "attr_upgrade";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(Integer.valueOf(i10), "app_upgrade_status");
        iVar.d();
    }

    @Override // com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment.a
    public final void b(long j10, boolean z4) {
        DrawablePreference drawablePreference;
        Log.d("UpdateDialogButtonListener", "onDelayClick: isIgnore=" + z4 + ", versionCode=" + j10, new Object[0]);
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "attr_upgrade";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(Boolean.valueOf(z4), "app_upgrade_is_ignore");
        iVar.c(Long.valueOf(j10), "app_upgrade_version_code");
        iVar.d();
        PreferenceScreen preferenceScreen = this.f275a;
        if (preferenceScreen == null || (drawablePreference = (DrawablePreference) preferenceScreen.findPreference("pref_upgrade")) == null) {
            return;
        }
        Disposable disposable = Tb.j.f8534a;
        Tb.j.d(Global.getApplication(), drawablePreference);
    }
}

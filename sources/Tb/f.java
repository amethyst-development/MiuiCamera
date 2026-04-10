package Tb;

import We.s;
import android.app.Application;
import android.content.SharedPreferences;
import androidx.fragment.app.FragmentManager;
import com.xiaomi.camera.upgrade.UpgradeBean;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import lf.l;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class f implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Application f8527a;
    public final /* synthetic */ WeakReference b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f8528c;
    public final /* synthetic */ UpdateDialogFragment.a d;

    public /* synthetic */ f(Application application, WeakReference weakReference, String str, UpdateDialogFragment.a aVar) {
        this.f8527a = application;
        this.b = weakReference;
        this.f8528c = str;
        this.d = aVar;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        UpgradeBean upgradeBean = (UpgradeBean) obj;
        int i10 = upgradeBean.f18572a;
        if (i10 != 0 && i10 != -1 && i10 != -2) {
            Application application = this.f8527a;
            kotlin.jvm.internal.l.f(application, "<this>");
            SharedPreferences sharedPreferences = application.getSharedPreferences("com.android.camera.upgrade_preferences", 0);
            kotlin.jvm.internal.l.e(sharedPreferences, "getSharedPreferences(...)");
            SharedPreferences.Editor editor = sharedPreferences.edit();
            kotlin.jvm.internal.l.e(editor, "editor");
            editor.putLong("update_newest_version_code_long", -1L);
            editor.apply();
        }
        Disposable disposable = j.f8534a;
        j.c(upgradeBean, (FragmentManager) this.b.get(), this.f8528c, this.d);
        return s.f9920a;
    }
}

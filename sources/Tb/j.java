package Tb;

import K4.o;
import Qc.q;
import We.n;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.xiaomi.camera.upgrade.UpgradeBean;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import com.xiaomi.camera.upgrade.preference.DrawablePreference;
import com.xiaomi.onetrack.util.ae;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Disposable f8534a;
    public static UpdateDialogFragment b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f8535c = Ag.a.w(new o(3));
    public static final n d = Ag.a.w(new Ed.a(5));

    /* JADX WARN: Removed duplicated region for block: B:14:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(Application context, a aVar, FragmentManager manager, String tag, UpdateDialogFragment.a aVar2) {
        Single singleDelaySubscription;
        l.f(context, "context");
        l.f(manager, "manager");
        l.f(tag, "tag");
        Disposable disposable = f8534a;
        if (disposable != null) {
            disposable.dispose();
        }
        WeakReference weakReference = new WeakReference(manager);
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.android.camera.upgrade_preferences", 0);
        l.e(sharedPreferences, "getSharedPreferences(...)");
        a aVar3 = a.f8525a;
        if (aVar != aVar3 || ((Boolean) f8535c.getValue()).booleanValue() || sharedPreferences.getBoolean("update_is_force", false)) {
            Single singleDoOnSuccess = new Ub.a(context, (context.getApplicationInfo().flags & 2) != 0).map(new Rc.c(new h(0, aVar, sharedPreferences, context), 1)).subscribeOn(AndroidSchedulers.mainThread()).doOnSuccess(new Lc.a(new i(sharedPreferences, 0), 3));
            if (aVar == aVar3) {
                singleDelaySubscription = singleDoOnSuccess.delaySubscription(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS, TimeUnit.MILLISECONDS);
                l.e(singleDelaySubscription, "delaySubscription(...)");
            } else {
                l.c(singleDoOnSuccess);
                singleDelaySubscription = singleDoOnSuccess;
            }
        } else {
            if (Math.abs(System.currentTimeMillis() - sharedPreferences.getLong("update_last_delay_date", 0L)) / ((long) ae.b) < 3) {
                singleDelaySubscription = Single.just(new UpgradeBean(-1, null, null, 0L, 0L, AnalyticsListener.EVENT_DRM_SESSION_ACQUIRED));
                l.e(singleDelaySubscription, "just(...)");
            }
        }
        f8534a = singleDelaySubscription.subscribe(new q(new f(context, weakReference, tag, aVar2), 2), new E2.g(new g(0, weakReference, tag, aVar2), 3));
    }

    public static boolean b(Context context) {
        l.f(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.android.camera.upgrade_preferences", 0);
        l.e(sharedPreferences, "getSharedPreferences(...)");
        return sharedPreferences.getLong("update_newest_version_code_long", -1L) > context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode();
    }

    public static void c(UpgradeBean upgradeBean, FragmentManager fragmentManager, String str, UpdateDialogFragment.a aVar) {
        UpdateDialogFragment updateDialogFragment;
        if (fragmentManager == null || upgradeBean == null || upgradeBean.f18572a != 0) {
            return;
        }
        UpdateDialogFragment updateDialogFragment2 = b;
        if (updateDialogFragment2 != null && updateDialogFragment2.isAdded() && (updateDialogFragment = b) != null) {
            updateDialogFragment.Ma();
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_update_bean", upgradeBean);
        UpdateDialogFragment updateDialogFragment3 = new UpdateDialogFragment();
        updateDialogFragment3.setArguments(bundle);
        updateDialogFragment3.setCancelable(false);
        if (aVar != null) {
            LinkedList<UpdateDialogFragment.a> linkedList = updateDialogFragment3.b;
            if (!linkedList.contains(aVar)) {
                linkedList.add(aVar);
            }
        }
        updateDialogFragment3.show(fragmentManager, str);
        b = updateDialogFragment3;
    }

    public static void d(Application context, DrawablePreference drawablePreference) {
        l.f(context, "context");
        boolean zB = b(context);
        drawablePreference.setText(drawablePreference.getContext().getString(zB ? e.update_new_version : e.update_latest_version));
        drawablePreference.f18580h = zB ? b.update_find_new_version_text_color : b.black_40_transparent_with_dark_mode;
    }
}

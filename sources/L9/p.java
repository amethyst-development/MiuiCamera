package L9;

import A.RunnableC0568h1;
import L9.i;
import android.app.Activity;
import android.content.SharedPreferences;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;
import n9.C3012E;
import n9.C3013F;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements i.b<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ WeakReference f4846a;
    public final /* synthetic */ ActivityBase.c b;

    public p(WeakReference weakReference, ActivityBase.c cVar) {
        this.f4846a = weakReference;
        this.b = cVar;
    }

    @Override // L9.i.b
    public final void a(Serializable serializable) {
        String str = (String) serializable;
        Log.d("downloadWatermarkDialog", "requestCloudWatermarks Success: ".concat(str), new Object[0]);
        AtomicInteger atomicInteger = i.f4835a;
        C3012E c3012e = C3012E.f26691a;
        String date = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        kotlin.jvm.internal.l.f(date, "date");
        C3012E.a aVar = C3012E.f26699l;
        aVar.a();
        C3013F c3013f = C3012E.f26693f;
        c3013f.getClass();
        Ag.a.l("WmPreference", "setWatermarkLastSyncDate: ".concat(date));
        SharedPreferences sharedPreferences = c3013f.f26705a;
        if (sharedPreferences == null) {
            kotlin.jvm.internal.l.n("pref");
            throw null;
        }
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString("watermark_last_sync_date", date);
        editorEdit.apply();
        C3012E.m(System.currentTimeMillis());
        if (C3012E.g() == null || C3012E.g().equals(new SimpleDateFormat("yyyy-MM-dd").format(new Date()))) {
            aVar.a();
            SharedPreferences sharedPreferences2 = c3013f.f26705a;
            if (sharedPreferences2 == null) {
                kotlin.jvm.internal.l.n("pref");
                throw null;
            }
            C3012E.p(sharedPreferences2.getInt("watermark_sync_times", 0) + 1);
        } else {
            C3012E.p(0);
        }
        Activity activity = (Activity) this.f4846a.get();
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        this.b.post(new RunnableC0568h1(2, str, activity));
    }
}

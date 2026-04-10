package Tb;

import Cg.m;
import We.s;
import android.app.Application;
import android.content.SharedPreferences;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.DownloadException;
import com.android.camera.log.Log;
import com.faceunity.core.avatar.model.Scene;
import com.xiaomi.camera.upgrade.UpgradeBean;
import java.util.HashMap;
import kotlin.jvm.internal.B;
import kotlin.jvm.internal.z;
import lf.l;
import okhttp3.Response;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class h implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8531a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8532c;
    public final /* synthetic */ Object d;

    public /* synthetic */ h(int i10, Object obj, Object obj2, Object obj3) {
        this.f8531a = i10;
        this.b = obj;
        this.f8532c = obj2;
        this.d = obj3;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f8531a) {
            case 0:
                UpgradeBean bean = (UpgradeBean) obj;
                kotlin.jvm.internal.l.f(bean, "bean");
                if (((Boolean) j.f8535c.getValue()).booleanValue() && bean.f18572a != 0) {
                    bean.f18572a = 0;
                    bean.b = "测试文案，最终数据来源服务器";
                    Application application = (Application) this.d;
                    bean.d = application.getPackageManager().getPackageInfo(application.getPackageName(), 0).getLongVersionCode() + 1;
                    bean.f18574f = 200000000L;
                }
                if (((a) this.b) == a.f8525a && bean.f18572a == 0) {
                    SharedPreferences sharedPreferences = (SharedPreferences) this.f8532c;
                    if (sharedPreferences.getBoolean("update_is_ignore", false) && bean.d == sharedPreferences.getLong("update_newest_version_code_long", -1L)) {
                        bean.f18572a = -2;
                    }
                }
                if (m.H(bean.f18573c, "-F", false) || ((Boolean) j.d.getValue()).booleanValue()) {
                    bean.f18578j = true;
                }
                return bean;
            case 1:
                X2.h hVar = (X2.h) this.b;
                z zVar = (z) this.f8532c;
                Response response = (Response) obj;
                if (!response.isSuccessful()) {
                    if (response.code() == 504 || response.code() == 408) {
                        throw new DownloadException("request time out, worth to retry", DownloadException.a.d.f15313a);
                    }
                    if (response.code() / 100 == 5) {
                        throw new DownloadException("request server error", DownloadException.a.c.f15312a);
                    }
                    throw new DownloadException("request failed!", DownloadException.a.b.f15311a);
                }
                try {
                    com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.a.f15318a.b(hVar);
                    zVar.f23421a = true;
                    ((B) this.d).f23409a = Bg.l.h(response);
                    return s.f9920a;
                } catch (Throwable th2) {
                    Log.e(hVar.f10039a.f10028c, "watcher catch throwable", th2);
                    throw th2;
                }
            default:
                zd.e item = (zd.e) obj;
                kotlin.jvm.internal.l.f(item, "item");
                ce.l lVar = (ce.l) this.b;
                HashMap<String, String> map = lVar.f11817v;
                String str = (String) this.f8532c;
                if (kotlin.jvm.internal.l.a(item.f30770g, map.get(str))) {
                    Ed.b bVar = lVar.f11800c;
                    if (bVar == null) {
                        kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
                        throw null;
                    }
                    Scene scene = lVar.f11809n;
                    if (scene == null) {
                        kotlin.jvm.internal.l.n("mPreviewScene");
                        throw null;
                    }
                    bVar.c(scene, str, (zd.e) this.d);
                    yd.c cVar = lVar.f11815t;
                    if (cVar != null) {
                        cVar.b(str);
                    }
                }
                return s.f9920a;
        }
    }
}

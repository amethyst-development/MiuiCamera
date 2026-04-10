package X2;

import V3.j1;
import We.s;
import android.app.Application;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.view.View;
import b0.C1299g0;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.download.DownloadException;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import io.reactivex.Observable;
import java.io.IOException;
import java.util.Arrays;
import kotlin.jvm.internal.B;
import lf.l;
import okhttp3.Request;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10029a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f10030c;

    public /* synthetic */ b(int i10, Object obj, Object obj2) {
        this.f10029a = i10;
        this.b = obj;
        this.f10030c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        switch (this.f10029a) {
            case 0:
                a it = (a) obj;
                kotlin.jvm.internal.l.f(it, "it");
                ((B) this.b).f23409a = System.currentTimeMillis();
                h hVar = (h) this.f10030c;
                hVar.getClass();
                String url = hVar.f10039a.f10027a;
                kotlin.jvm.internal.l.f(url, "url");
                Request.Builder builder = new Request.Builder();
                builder.url(url);
                try {
                    Observable observableJust = Observable.just(T2.a.f8507a.newCall(builder.build()).execute());
                    kotlin.jvm.internal.l.c(observableJust);
                    return observableJust;
                } catch (IOException e) {
                    Observable observableError = Observable.error(new DownloadException(String.format("get request occur io exception. reason: %s", Arrays.copyOf(new Object[]{e.toString()}, 1)), DownloadException.a.g.f15316a));
                    kotlin.jvm.internal.l.c(observableError);
                    return observableError;
                }
            case 1:
                MediaMetadataRetriever config = (MediaMetadataRetriever) obj;
                kotlin.jvm.internal.l.f(config, "$this$config");
                config.setDataSource((Application) this.b, (Uri) this.f10030c);
                return s.f9920a;
            default:
                return TopConfigItemUtil.getVideoFpsItemBuilder$lambda$479$lambda$477$lambda$471((C1299g0) this.b, (View) this.f10030c, (j1) obj);
        }
    }
}

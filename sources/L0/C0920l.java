package L0;

import A.C0617r1;
import A.N2;
import L9.i;
import V3.InterfaceC1087o0;
import V3.c1;
import V3.j1;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.android.camera.log.Log;
import com.android.camera.module.SuperMoonModule;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.theme.custom.cv.widget.MiuiWidgetUtil;
import com.xiaomi.camera.cloudfilter.entity.FilterData;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: renamed from: L0.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0920l implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4606a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4607c;

    public /* synthetic */ C0920l(int i10, Object obj, Object obj2) {
        this.f4606a = i10;
        this.b = obj;
        this.f4607c = obj2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f4606a) {
            case 0:
                C0929v c0929v = (C0929v) this.b;
                c0929v.getClass();
                ((InterfaceC0915g) obj).e(((M0.i) this.f4607c).b, c0929v.b, false);
                break;
            case 1:
                K9.a aVar = (K9.a) obj;
                final L9.j jVar = new L9.j((i.a) this.f4607c);
                Log.d("CloudWmUtils", "downloadWatermarkItem: ", new Object[0]);
                final String str = aVar.f4259a;
                final Context context = (Context) this.b;
                if (!L9.i.c(context, "watermarks/", str)) {
                    J9.a.b(context, "watermark", str, aVar.b, L9.i.f4838g, new L9.m(jVar));
                }
                aVar.e.forEach(new Consumer() { // from class: L9.b
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj2) {
                        K9.b bVar = (K9.b) obj2;
                        String str2 = bVar.f4261a;
                        StringBuilder sb2 = new StringBuilder("watermarks/");
                        String str3 = str;
                        sb2.append(str3);
                        String string = sb2.toString();
                        Context context2 = context;
                        if (i.c(context2, string, str2)) {
                            return;
                        }
                        J9.a.b(context2, N2.g("watermark/", str3), str2, bVar.f4264g, i.f4838g, new n(jVar));
                    }
                });
                break;
            case 2:
                FilterData filterData = (FilterData) obj;
                if (filterData.getDownloadState() == 17) {
                    ((List) ((ConcurrentHashMap) this.b).get((Integer) this.f4607c)).stream().filter(new S0.e(filterData, 0)).forEach(new C0617r1(23));
                }
                break;
            case 3:
                ((SuperMoonModule) this.b).lambda$getPictureInfo$0((v9.f) this.f4607c, (InterfaceC1087o0) obj);
                break;
            case 4:
                ((VideoModule) this.b).lambda$updateRecordingTimeUI$45((String) this.f4607c, (c1) obj);
                break;
            case 5:
                MiuiWidgetUtil.lambda$setWidgetCameraMasterFilter$1((AtomicBoolean) this.b, (Intent) this.f4607c, (V3.B) obj);
                break;
            default:
                ((j1) obj).xa((b0.K) this.b, (View) this.f4607c, 214);
                break;
        }
    }
}

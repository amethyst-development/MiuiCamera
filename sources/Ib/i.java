package Ib;

import A.Q;
import A.X;
import A3.R0;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import io.reactivex.Scheduler;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3746a;
    public g b;

    public static final class a {
        public static i a(String str) {
            i iVar = new i();
            iVar.f3746a = str;
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            return iVar;
        }
    }

    public final void a(Object obj) {
        g gVar = this.b;
        if (obj != null) {
            gVar.b.put(obj.getClass(), obj);
        } else {
            gVar.getClass();
        }
    }

    public final void b(f convert) {
        l.f(convert, "convert");
        g gVar = this.b;
        gVar.getClass();
        if (gVar.d == null) {
            gVar.d = new b();
        }
        b bVar = gVar.d;
        if (bVar != null) {
            bVar.a(convert);
        }
    }

    public final void c(Object obj, String str) {
        g gVar = this.b;
        gVar.getClass();
        if (obj != null) {
            gVar.e.put(str, obj);
        }
    }

    public final void d() {
        g gVar = this.b;
        String str = this.f3746a;
        gVar.f3743c = str;
        LinkedHashMap linkedHashMap = h.f3745a;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        LinkedHashMap params = gVar.f3742a;
        if (!zIsEmpty) {
            LinkedHashMap linkedHashMap2 = h.f3745a;
            h.a(gVar, (b) linkedHashMap2.get(str));
            if (!TextUtils.isEmpty(gVar.f3743c)) {
                h.a(gVar, gVar.d);
            }
            for (Map.Entry entry : gVar.e.entrySet()) {
                params.put((String) entry.getKey(), entry.getValue());
            }
            gVar.f3744f = params.size();
            h.a(gVar, (b) linkedHashMap2.get(TtmlNode.COMBINE_ALL));
        }
        if (gVar.f3744f == 0) {
            Log.d("TrackWrapper", Q.e("track: bizParamsSize of ", gVar.f3743c, " event is 0, track ignore!"), new Object[0]);
            return;
        }
        String str2 = gVar.f3743c;
        l.f(params, "params");
        if (Fb.b.f2844a) {
            Scheduler scheduler = Fb.b.f2845c;
            l.c(scheduler);
            Bg.l.u(scheduler, new R0(3, str2, params));
            if (Fb.b.b) {
                StringBuilder sb2 = new StringBuilder("functionKey:");
                Set<String> setKeySet = params.keySet();
                sb2.append(str2);
                for (String str3 : setKeySet) {
                    X.n(sb2, "\nmapKey:", str3, "  mapValue:");
                    sb2.append(String.valueOf(params.get(str3)));
                }
                Log.d("MiStatsWrapper", sb2.toString(), new Object[0]);
            }
        }
    }
}

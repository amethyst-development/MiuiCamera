package N7;

import D7.i;
import Xe.u;
import android.util.Log;
import com.miui.camerainfra.cloudconfig.data.http.bean.CloudConfigBean;
import com.miui.camerainfra.cloudconfig.data.http.bean.Data;
import com.miui.camerainfra.cloudconfig.data.http.bean.Rule;
import com.xiaomi.onetrack.util.ab;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Lambda implements l<CloudConfigBean, i<? extends Data>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5694a;
    public final /* synthetic */ long b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(String str, long j10) {
        super(1);
        this.f5694a = str;
        this.b = j10;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final i<? extends Data> invoke(CloudConfigBean cloudConfigBean) {
        List<Rule> list;
        CloudConfigBean it = cloudConfigBean;
        kotlin.jvm.internal.l.f(it, "it");
        String strA0 = null;
        if (it.f18067a != 200) {
            Log.e("HttpRequestHandler", "[CloudConfig]request error, reason: " + it.f18068c);
            return new i<>(new i.a(new M7.d(2, null)));
        }
        StringBuilder sb2 = new StringBuilder("\n                        module_key: ");
        sb2.append(this.f5694a);
        sb2.append(",\n                        requestVersion: ");
        sb2.append(this.b);
        sb2.append(",\n                        maxVersion: ");
        Data data = it.b;
        sb2.append(data != null ? Long.valueOf(data.f18074a) : null);
        sb2.append(",\n                        ruleStatus: [");
        if (data != null && (list = data.b) != null) {
            strA0 = u.a0(list, ab.b, null, null, b.f5693a, 30);
        }
        sb2.append(strA0);
        sb2.append("]\n                    ");
        Log.e("HttpRequestHandler", "[CloudConfig]request success, message: \n" + Cg.i.B(sb2.toString()));
        kotlin.jvm.internal.l.c(data);
        return new i<>(data);
    }
}

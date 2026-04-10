package Ja;

import Cg.p;
import af.C1193j;
import android.database.sqlite.SQLiteDatabase;
import com.hannto.avocado.lib.RequestListener;
import com.hannto.laser.HanntoError;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class b implements RequestListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4066a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Wg.b.t():Z2.b] */
    public /* synthetic */ b(Object obj) {
        this.f4066a = obj;
    }

    public void a() {
        ((SQLiteDatabase) this.f4066a).endTransaction();
    }

    @Override // com.hannto.avocado.lib.RequestListener
    public void onResponse(boolean z4, JSONObject jSONObject, HanntoError hanntoError) {
        C1193j c1193j = (C1193j) this.f4066a;
        if (z4) {
            String string = jSONObject.toString();
            l.e(string, "toString(...)");
            c1193j.resumeWith(Boolean.valueOf(p.Q(string, "OK", false)));
        } else {
            c1193j.resumeWith(We.l.a(new RuntimeException("resume failed " + hanntoError)));
        }
    }
}

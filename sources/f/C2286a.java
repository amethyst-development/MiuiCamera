package f;

import androidx.annotation.Nullable;
import com.hannto.avocado.lib.RequestListener;
import com.hannto.laser.HanntoError;
import g.C2616b;
import g.C2617c;
import m7.AbstractC2963c;
import m7.C2965e;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: f.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2286a extends AbstractC2963c<JSONObject> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f21732g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    public final Cf.b f21733h;

    public C2286a(int i10, byte[] bArr, Cf.b bVar, @Nullable e eVar) {
        super(bArr, eVar);
        this.f21732g = new Object();
        this.f21733h = bVar;
    }

    /* JADX DEBUG: Return type fixed from 'm7.e' to match base method */
    @Override // m7.AbstractC2963c
    public final C2965e<JSONObject> a(C2616b c2616b) {
        try {
            return new C2965e<>(new JSONObject(new String(c2616b.f22193a)));
        } catch (JSONException e) {
            e.printStackTrace();
            return new C2965e<>((HanntoError) new C2617c(e));
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m7.AbstractC2963c
    public final void b(JSONObject jSONObject) {
        Cf.b bVar;
        JSONObject jSONObject2 = jSONObject;
        synchronized (this.f21732g) {
            bVar = this.f21733h;
        }
        if (bVar != null) {
            bVar.getClass();
            ((RequestListener) bVar.f1724a).onResponse(true, jSONObject2, null);
        }
    }
}

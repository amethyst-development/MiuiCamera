package l7;

import com.hannto.avocado.lib.AvocadoManager;
import com.hannto.avocado.lib.RequestListener;
import com.hannto.avocado.lib.SendFileListener;
import com.hannto.laser.HanntoError;
import com.xiaomi.onetrack.api.al;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: l7.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2894a implements RequestListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SendFileListener f23833a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AvocadoManager f23834c;

    /* JADX INFO: renamed from: l7.a$a, reason: collision with other inner class name */
    public class RunnableC0334a implements Runnable {
        public RunnableC0334a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            C2894a c2894a = C2894a.this;
            AvocadoManager avocadoManager = c2894a.f23834c;
            AvocadoManager.a(avocadoManager, c2894a.b, avocadoManager.b, c2894a.f23833a);
        }
    }

    public C2894a(AvocadoManager avocadoManager, SendFileListener sendFileListener, String str) {
        this.f23834c = avocadoManager;
        this.f23833a = sendFileListener;
        this.b = str;
    }

    @Override // com.hannto.avocado.lib.RequestListener
    public final void onResponse(boolean z4, JSONObject jSONObject, HanntoError hanntoError) {
        AvocadoManager avocadoManager = this.f23834c;
        this.f23833a.onCreated(z4, jSONObject, hanntoError);
        if (z4) {
            try {
                avocadoManager.b = jSONObject.getJSONObject(al.f19774N).getInt("job_id");
                avocadoManager.f18050a.postDelayed(new RunnableC0334a(), 50L);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}

package j1;

import android.graphics.Bitmap;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.fragment.top.C1529p;
import com.android.camera.log.Log;
import java.util.Iterator;
import ob.k;
import ob.q;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22927a;
    public final /* synthetic */ String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22928c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f(Object obj, String str, Object obj2, int i10) {
        this.f22927a = i10;
        this.f22928c = obj;
        this.b = str;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f22927a) {
            case 0:
                ((DocModule) this.f22928c).lambda$dumpPreview$15(this.b, (Bitmap) this.d);
                break;
            default:
                q qVar = (q) this.f22928c;
                Iterator it = qVar.b.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    String str = (String) this.d;
                    if (zHasNext) {
                        ((k) it.next()).onExtendMsg(this.b, str);
                    } else if (qVar.e == qVar.d) {
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            S3.d.impl().ifPresent(new C1529p(jSONObject.getInt("type"), jSONObject.getString("content"), 1));
                        } catch (JSONException e) {
                            Log.e("SocketManager", "onExtendMsg: " + e, new Object[0]);
                        }
                    }
                    break;
                }
                break;
        }
    }
}

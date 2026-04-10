package Ja;

import Cg.m;
import af.C1193j;
import ce.l;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.core.listener.OnExecuteListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.hannto.avocado.lib.RequestListener;
import com.hannto.laser.HanntoError;
import com.xiaomi.camera.image_printer.hannto.bean.StatusBean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements RequestListener, OnExecuteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4065a;
    public final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ a(Object obj, int i10) {
        this.f4065a = i10;
        this.b = obj;
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        yd.c cVar;
        l lVar = (l) this.b;
        FUSceneKit fUSceneKit = lVar.f11811p;
        Scene scene = lVar.f11809n;
        if (scene == null) {
            kotlin.jvm.internal.l.n("mPreviewScene");
            throw null;
        }
        fUSceneKit.setCurrentScene(scene, false);
        Dd.d dVar = ((l) this.b).f11813r;
        if (dVar == null) {
            kotlin.jvm.internal.l.n("mCustomRenderer");
            throw null;
        }
        dVar.f1924h = true;
        ((l) this.b).f11801f.postValue(Boolean.FALSE);
        zd.c cVar2 = ((l) this.b).f11802g;
        if (m.I(cVar2 != null ? cVar2.f30763a : null, TtmlNode.TAG_HEAD, false) || (cVar = ((l) this.b).f11815t) == null) {
            return;
        }
        cVar.e();
    }

    @Override // com.hannto.avocado.lib.RequestListener
    public void onResponse(boolean z4, JSONObject jSONObject, HanntoError hanntoError) {
        C1193j c1193j = (C1193j) this.b;
        if (!z4) {
            c1193j.resumeWith(We.l.a(new RuntimeException("printer status error: " + hanntoError)));
        } else {
            try {
                c1193j.resumeWith(StatusBean.objectFromData(jSONObject.toString()));
            } catch (Exception e) {
                c1193j.resumeWith(We.l.a(e));
            }
        }
    }

    public String toString() {
        switch (this.f4065a) {
            case 1:
                return androidx.appcompat.widget.a.h(new StringBuilder("<"), (String) this.b, '>');
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public a() {
        this.f4065a = 4;
        this.b = new qe.c();
    }
}

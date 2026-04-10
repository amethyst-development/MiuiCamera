package G1;

import A3.s2;
import Bf.U;
import af.C1193j;
import com.hannto.avocado.lib.RequestListener;
import com.hannto.laser.HanntoError;
import com.xiaomi.camera.image_printer.hannto.bean.MixedStatusBean;
import java.util.Map;
import org.jcodec.containers.mp4.boxes.MetaBox;
import org.jcodec.containers.mp4.boxes.MovieBox;
import org.jcodec.containers.mp4.boxes.NodeBox;
import org.jcodec.containers.mp4.boxes.UdtaMetaBox;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class m implements RequestListener, U, rj.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2988a;
    public final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ m(Object obj, int i10) {
        this.f2988a = i10;
        this.b = obj;
    }

    @Override // rj.b
    public void b(MovieBox movieBox) {
        MetaBox metaBoxCreateMetaBox = (MetaBox) NodeBox.findFirst(movieBox, MetaBox.class, MetaBox.fourcc());
        MetaBox metaBoxCreateUdtaMetaBox = (MetaBox) NodeBox.findFirstPath(movieBox, MetaBox.class, new String[]{"udta", MetaBox.fourcc()});
        rj.c cVar = (rj.c) this.b;
        Map<String, org.jcodec.containers.mp4.boxes.c> map = cVar.f28080a;
        if (map != null && map.size() > 0) {
            if (metaBoxCreateMetaBox == null) {
                metaBoxCreateMetaBox = MetaBox.createMetaBox();
                movieBox.add(metaBoxCreateMetaBox);
            }
            metaBoxCreateMetaBox.setKeyedMeta(cVar.f28080a);
        }
        Map<Integer, org.jcodec.containers.mp4.boxes.c> map2 = cVar.b;
        if (map2 == null || map2.size() <= 0) {
            return;
        }
        if (metaBoxCreateUdtaMetaBox == null) {
            metaBoxCreateUdtaMetaBox = UdtaMetaBox.createUdtaMetaBox();
            NodeBox nodeBox = (NodeBox) NodeBox.findFirst(movieBox, NodeBox.class, "udta");
            if (nodeBox == null) {
                nodeBox = new NodeBox(org.jcodec.containers.mp4.boxes.b.a(0L, "udta"));
                movieBox.add(nodeBox);
            }
            nodeBox.add(metaBoxCreateUdtaMetaBox);
        }
        metaBoxCreateUdtaMetaBox.setItunesMeta(cVar.b);
    }

    @Override // com.hannto.avocado.lib.RequestListener
    public void onResponse(boolean z4, JSONObject jSONObject, HanntoError hanntoError) {
        C1193j c1193j = (C1193j) this.b;
        if (!z4) {
            c1193j.resumeWith(We.l.a(new RuntimeException("request job status error " + hanntoError)));
        } else {
            try {
                c1193j.resumeWith(MixedStatusBean.objectFromData(jSONObject.toString()));
            } catch (JSONException e) {
                c1193j.resumeWith(We.l.a(e));
            }
        }
    }

    public String toString() {
        switch (this.f2988a) {
            case 2:
                StringBuilder sb2 = new StringBuilder();
                Of.m mVar = (Of.m) this.b;
                sb2.append(mVar);
                sb2.append(": ");
                mVar.getClass();
                sb2.append(((Map) s2.k(mVar.f6331j, Of.m.f6327n[0])).keySet());
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public m(Of.m packageFragment) {
        this.f2988a = 2;
        kotlin.jvm.internal.l.f(packageFragment, "packageFragment");
        this.b = packageFragment;
    }
}

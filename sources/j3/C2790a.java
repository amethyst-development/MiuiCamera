package j3;

import com.android.camera.jcodec.MCoverBox;
import com.android.camera.jcodec.MHdrBox;
import com.android.camera.log.Log;
import j3.C2791b;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jcodec.containers.mp4.boxes.Box;
import org.jcodec.containers.mp4.boxes.HandlerBox;
import org.jcodec.containers.mp4.boxes.MetaBox;
import org.jcodec.containers.mp4.boxes.MovieBox;
import org.jcodec.containers.mp4.boxes.MsrtBox;
import org.jcodec.containers.mp4.boxes.MtagBox;
import org.jcodec.containers.mp4.boxes.NodeBox;
import org.jcodec.containers.mp4.boxes.UdtaBox;
import org.jcodec.containers.mp4.boxes.c;

/* JADX INFO: renamed from: j3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2790a implements rj.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f22935a;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public C2790a(List list) {
        this.f22935a = list;
    }

    @Override // rj.b
    public final void b(MovieBox movieBox) {
        Box boxCreateHdrBox;
        MetaBox metaBoxCreateMetaBox = (MetaBox) NodeBox.findFirst(movieBox, MetaBox.class, MetaBox.fourcc());
        if (metaBoxCreateMetaBox == null) {
            metaBoxCreateMetaBox = MetaBox.createMetaBox();
            metaBoxCreateMetaBox.add(HandlerBox.createHandlerBox("", "mdta", "", 0, 0));
            movieBox.add(metaBoxCreateMetaBox);
        }
        Map<String, c> keyedMeta = metaBoxCreateMetaBox.getKeyedMeta();
        if (keyedMeta == null) {
            keyedMeta = new HashMap<>();
        }
        for (C2791b.a aVar : this.f22935a) {
            String str = aVar.f22937a;
            byte[] bArr = aVar.b;
            if (str != null && C2791b.f22936a.equals(str) && bArr != null) {
                String str2 = new String(bArr);
                HashMap map = sj.a.f28378a;
                keyedMeta.put(str, new c(1, 0, str2.getBytes(Charset.forName("UTF-8"))));
            } else if (str != null && C2791b.b.equals(str) && bArr != null) {
                keyedMeta.put(str, new c(65, 0, bArr));
            } else if (str != null && "com.xiaomi.camera.videoDebugInfo.firstFrameTimestamp".equals(str) && bArr != null) {
                keyedMeta.put(str, new c(65, 0, bArr));
            } else if (str != null && !str.matches("com.xiaomi.support_[0-9A-Za-z]*") && bArr != null) {
                keyedMeta.put(str, c.a(((bArr[1] << 8) & 65280) | (bArr[0] & 255)));
            } else if (str != null) {
                keyedMeta.put(str, c.a(1));
            }
            if (bArr != null) {
                UdtaBox udtaBoxCreateUdtaBox = (UdtaBox) NodeBox.findFirst(movieBox, UdtaBox.class, UdtaBox.fourcc());
                if (udtaBoxCreateUdtaBox == null) {
                    udtaBoxCreateUdtaBox = UdtaBox.createUdtaBox();
                    movieBox.add(udtaBoxCreateUdtaBox);
                }
                String strFourcc = MsrtBox.fourcc();
                String str3 = aVar.f22938c;
                if (strFourcc.equals(str3)) {
                    boxCreateHdrBox = MsrtBox.createMsrtBox(bArr);
                } else if (MtagBox.fourcc().equals(str3)) {
                    boxCreateHdrBox = MtagBox.createMtagBox(bArr);
                } else if (MCoverBox.fourcc().equals(str3)) {
                    boxCreateHdrBox = NodeBox.findFirst(udtaBoxCreateUdtaBox, MCoverBox.class, MCoverBox.fourcc());
                    if (boxCreateHdrBox == null) {
                        boxCreateHdrBox = MCoverBox.createCoverBox(bArr);
                        Log.d("MP4UtilEx", "add cover " + boxCreateHdrBox, new Object[0]);
                    }
                } else {
                    boxCreateHdrBox = MHdrBox.fourcc().equals(str3) ? MHdrBox.createHdrBox(bArr) : null;
                }
                if (boxCreateHdrBox != null) {
                    udtaBoxCreateUdtaBox.add(boxCreateHdrBox);
                }
            }
        }
        metaBoxCreateMetaBox.setKeyedMeta(keyedMeta);
    }
}

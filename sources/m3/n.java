package m3;

import A.B2;
import A.R2;
import A.S;
import Xb.C1115e;
import android.graphics.Bitmap;
import android.util.Size;
import android.util.Xml;
import androidx.annotation.MainThread;
import com.android.camera.litegallery.GalleryContainerManager;
import com.android.camera.log.Log;
import h.C2661c;
import h.C2663e;
import i.C2735l;
import i.C2740q;
import io.reactivex.FlowableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import java.io.StringWriter;
import java.util.LinkedList;
import k6.C2839b;
import n3.C2996a;
import n3.C2997b;
import org.xmlpull.v1.XmlSerializer;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f24038g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FlowableEmitter<com.android.camera.litegallery.a> f24039a;
    public Disposable b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Scheduler f24040c;
    public FlowableEmitter<com.android.camera.litegallery.a> d;
    public Disposable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinkedList f24041f;

    static {
        String str = com.android.camera.litegallery.b.f15543a;
        f24038g = "LGal_".concat("GalleryThumbnailLoader");
    }

    public final Bitmap a(com.android.camera.litegallery.a aVar) {
        C2996a.b(aVar.f15538c);
        Bitmap bitmapF = com.android.camera.litegallery.b.f(aVar.f15538c, aVar.f15539f);
        Size size = aVar.f15539f;
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        String str = C2996a.f26660a;
        if (bitmapF == null) {
            Log.e(str, "thumb == null", new Object[0]);
        } else {
            try {
                Log.e(str, "writeXmpMeta2Dng path: null", new Object[0]);
                long jCurrentTimeMillis = System.currentTimeMillis();
                File file = new File((String) null);
                R2 r22 = R2.NORMAL;
                byte[] bArrF = C1115e.f(87, bitmapF);
                XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                StringWriter stringWriter = new StringWriter();
                xmlSerializerNewSerializer.setOutput(stringWriter);
                xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                C2996a.a(xmlSerializerNewSerializer, bArrF.length, size.getWidth(), size.getHeight());
                xmlSerializerNewSerializer.endDocument();
                String string = stringWriter.toString();
                int i10 = C2839b.f23279a;
                C2740q c2740q = C2663e.f22296a;
                C2735l c2735l = new C2735l();
                c2735l.o("http://ns.xiaomi.com/photos/1.0/camera/", "XMPMeta", string);
                k.f fVar = new k.f();
                fVar.e(64, true);
                fVar.e(16, true);
                byte[] bArrB = C2663e.b(c2735l, fVar);
                C2997b c2997b = new C2997b();
                c2997b.f26661a = 700;
                c2997b.b = 1;
                c2997b.f26662c = bArrB.length;
                C2996a.e(file, c2997b, bArrB, bArrF);
                Log.d(str, "writeXmpMeta2Dng cost: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
            } catch (C2661c | IOException e) {
                Log.d(str, S.h(e, new StringBuilder("writeXmpMeta2Dng e: ")), new Object[0]);
            }
        }
        return bitmapF;
    }

    @MainThread
    public final void b(int i10) {
        FlowableEmitter<com.android.camera.litegallery.a> flowableEmitter;
        LinkedList linkedList = this.f24041f;
        int iC = linkedList.size() > 0 ? GalleryContainerManager.d().c((com.android.camera.litegallery.a) linkedList.getLast()) : -1;
        Log.d(f24038g, B2.e(i10, iC, "runLoadPendingItemsIfNeed lastLoadPositionInList: ", ", pendingLastPositionInList: "), new Object[0]);
        if (linkedList.size() <= 0 || i10 <= iC || (flowableEmitter = this.d) == null) {
            return;
        }
        flowableEmitter.onNext((com.android.camera.litegallery.a) linkedList.removeLast());
    }
}

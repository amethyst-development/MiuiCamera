package jb;

import A.B2;
import A.C0594m2;
import A.C0644w3;
import A.M;
import A.N;
import A.O;
import A.S;
import K2.j;
import P9.B;
import P9.r;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.impl.CameraMetadataNative;
import android.media.Image;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Size;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.RtspMediaSource;
import com.xiaomi.camera.imagecodec.ImagePool;
import com.xiaomi.camera.imagecodec.ReprocessData;
import com.xiaomi.engine.FrameData;
import com.xiaomi.engine.MiaNodeJNI;
import com.xiaomi.engine.TaskSession;
import com.xiaomi.protocol.ICustomCaptureResult;
import d6.I;
import j6.C2797b;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import r9.e;
import v9.b;

/* JADX INFO: renamed from: jb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2812a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f23049a;
    public boolean b;
    public final HandlerThread d;
    public final d e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f23050c = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0315a f23051f = new C0315a();

    /* JADX INFO: renamed from: jb.a$a, reason: collision with other inner class name */
    public class C0315a {
        public C0315a() {
        }

        public final void a(v9.b bVar, boolean z4) {
            Log.d("MultiFrameProcessor", O.b("onProcessFinished: doReprocess = ", z4), new Object[0]);
            r.c cVar = bVar.f29162p;
            if (cVar != null) {
                if (z4) {
                    b.a aVar = bVar.f29155i;
                    boolean z7 = bVar.f29156j;
                    C2812a c2812a = C2812a.this;
                    C2812a.a(c2812a, aVar, 0, z7);
                    if (aVar.f29176h.d() != 0) {
                        C2812a.a(c2812a, aVar, 1, bVar.f29156j);
                    }
                }
                Log.d("MultiFrameProcessor", "onProcessFinished: dispatch image to algorithm engine", new Object[0]);
                cVar.a(bVar);
                return;
            }
            Log.w("MultiFrameProcessor", "onProcessFinished: null CaptureDataListener!", new Object[0]);
            if (bVar.f29159m) {
                ArrayList arrayList = bVar.f29153g;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((b.a) it.next()).a();
                    }
                    arrayList.clear();
                }
            } else {
                b.a aVar2 = bVar.f29155i;
                if (aVar2 != null) {
                    aVar2.a();
                }
            }
            for (b.a aVar3 : bVar.f29152f) {
                if (aVar3 != null) {
                    aVar3.a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: jb.a$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C2812a f23053a = new C2812a();
    }

    /* JADX INFO: renamed from: jb.a$c */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public v9.b f23054a;
        public TaskSession b;
    }

    /* JADX INFO: renamed from: jb.a$d */
    public class d extends Handler {
        public d(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            if (message.what != 1) {
                Log.w("MultiFrameProcessor", "unexpected message " + message.what, new Object[0]);
            } else {
                c cVar = (c) message.obj;
                C2812a.this.b(cVar.f23054a, cVar.b);
            }
        }
    }

    public C2812a() {
        HandlerThread handlerThread = new HandlerThread("MultiFrameProcessorThread");
        this.d = handlerThread;
        handlerThread.start();
        this.e = new d(handlerThread.getLooper());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x00a9 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v10, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r3v13, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r3v8, resolved type: int */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4 A[Catch: all -> 0x00a7, TryCatch #3 {, blocks: (B:13:0x0094, B:15:0x009a, B:17:0x009e, B:19:0x00a4, B:28:0x00b0, B:29:0x00bb, B:31:0x00c4, B:32:0x00d4), top: B:48:0x0094 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void a(C2812a c2812a, b.a aVar, int i10, boolean z4) {
        Image image;
        boolean z7;
        int i11;
        c2812a.getClass();
        C2813b c2813b = new C2813b(c2812a, aVar, i10);
        if (i10 == 0) {
            image = aVar.d;
        } else {
            if (i10 != 1) {
                throw new UnsupportedOperationException(j.g(i10, "ImageType(", ") not supported."));
            }
            image = aVar.e;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(aVar.f29173c.getTimeStamp());
        String strG = M.g(sb2, File.separator, i10);
        int width = image.getWidth();
        int height = image.getHeight();
        long timestamp = image.getTimestamp();
        Image imageK = e.k(ImagePool.getInstance(), image, 2, true);
        imageK.setTimestamp(timestamp);
        ImagePool.getHalPoolInstance().releaseImage(image);
        Log.d("MultiFrameProcessor", "E: reprocessImage: timestamp = " + timestamp + ", imageType = " + i10, new Object[0]);
        synchronized (c2812a.f23050c) {
            c2812a.f23049a = System.currentTimeMillis();
            c2812a.b = true;
        }
        ReprocessData reprocessData = new ReprocessData(imageK, strG, 0, aVar.f29173c, z4, width, height, 35, c2813b);
        reprocessData.setImageFromPool(true);
        com.android.camera.b.b().submit(reprocessData);
        synchronized (c2812a.f23050c) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (c2812a.b) {
                try {
                    c2812a.f23050c.wait(RtspMediaSource.DEFAULT_TIMEOUT_MS);
                    z7 = false;
                    try {
                        c2812a.b = false;
                    } catch (IllegalArgumentException | IllegalStateException | InterruptedException e) {
                        e = e;
                        c2812a.b = z7;
                        Log.e("MultiFrameProcessor", e.getMessage(), e);
                        i11 = z7;
                        if (System.currentTimeMillis() - jCurrentTimeMillis >= RtspMediaSource.DEFAULT_TIMEOUT_MS) {
                        }
                        Log.d("MultiFrameProcessor", "X: reprocessImage: timestamp = " + timestamp + ", imageType = " + i10, new Object[i11]);
                    }
                } catch (IllegalArgumentException | IllegalStateException | InterruptedException e2) {
                    e = e2;
                    z7 = false;
                }
            }
            i11 = 0;
            if (System.currentTimeMillis() - jCurrentTimeMillis >= RtspMediaSource.DEFAULT_TIMEOUT_MS) {
                Log.e("MultiFrameProcessor", "reprocessImage: frame %d is timeout", Long.valueOf(timestamp));
            }
        }
        Log.d("MultiFrameProcessor", "X: reprocessImage: timestamp = " + timestamp + ", imageType = " + i10, new Object[i11]);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: int */
    /* JADX DEBUG: Multi-variable search result rejected for r3v29, resolved type: java.util.ArrayList */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.util.ArrayList */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.util.ArrayList */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [boolean, int] */
    public final void b(v9.b bVar, TaskSession taskSession) {
        int height;
        int width;
        ImagePool.ImageFormat imageFormat;
        Image image;
        boolean z4;
        ArrayList arrayList;
        boolean z7;
        ?? r42;
        int i10;
        ArrayList arrayList2;
        Image image2;
        ImagePool.ImageFormat imageFormat2;
        Image image3;
        C0315a c0315a;
        String str;
        int i11 = 0;
        Log.d("MultiFrameProcessor", "doProcess: start process task: " + bVar.d, new Object[0]);
        boolean z10 = C2797b.f22958A;
        C0315a c0315a2 = this.f23051f;
        ArrayList<b.a> arrayList3 = bVar.f29152f;
        if (z10) {
            Log.d("MultiFrameProcessor", "prop skip multi", new Object[0]);
            b.a aVar = (b.a) arrayList3.get(0);
            aVar.d(aVar.f29173c, true);
            r.c cVar = bVar.f29162p;
            for (int i12 = 1; i12 < arrayList3.size(); i12++) {
                b.a aVar2 = (b.a) arrayList3.get(i12);
                Image image4 = aVar2.d;
                Image image5 = aVar2.e;
                Image image6 = aVar2.f29175g;
                if (image4 != null) {
                    image4.close();
                    cVar.b(image4);
                }
                if (image5 != null) {
                    image5.close();
                    cVar.b(image5);
                }
                if (image6 != null) {
                    image6.close();
                    cVar.b(image6);
                }
            }
            arrayList3.clear();
            if (aVar.c()) {
                bVar.f29155i = aVar;
                c0315a2.a(bVar, false);
                return;
            }
            return;
        }
        int i13 = bVar.f29150a;
        String str2 = "doProcess: X";
        if (2 == i13) {
            Log.d("ClearShotProcessor", "doProcess: E", new Object[0]);
            if (arrayList3 == null || arrayList3.isEmpty()) {
                throw new IllegalArgumentException("taskBeanList is not allow to be empty!");
            }
            b.a aVar3 = new b.a(bVar.b, bVar.f29158l, bVar.f29161o, true, bVar.f29159m);
            StringBuilder sbJ = N.j("ClearShotProcessor", C0594m2.i(arrayList3, new StringBuilder("doProcess: dataNum = ")), new Object[0], "[AlgorithmProcess][START][CLEARSHOT][");
            sbJ.append(System.currentTimeMillis());
            sbJ.append("]");
            Log.i("ClearShotProcessor", sbJ.toString(), new Object[0]);
            ArrayList arrayList4 = new ArrayList();
            for (b.a aVar4 : arrayList3) {
                arrayList4.add(new FrameData(0, aVar4.f29173c.getSequenceId(), aVar4.f29173c.getFrameNumber(), aVar4.f29173c.getResults(), aVar4.d));
            }
            ImagePool.ImageFormat imageQueueKey = ImagePool.toImageQueueKey(((b.a) arrayList3.get(0)).d);
            Image anEmptyImage = ImagePool.getHalPoolInstance().getAnEmptyImage(imageQueueKey);
            int iProcess = MiaNodeJNI.getInstance().process(arrayList4, anEmptyImage, 2, bVar.b == 2);
            if (iProcess > arrayList4.size() || iProcess < 0) {
                Log.w("ClearShotProcessor", C0644w3.i("doProcess: returned a error baseIndex: ", iProcess), new Object[0]);
                iProcess = 0;
            }
            Log.i("ClearShotProcessor", "[AlgorithmProcess][END][CLEARSHOT][" + System.currentTimeMillis() + "]", new Object[0]);
            StringBuilder sb2 = new StringBuilder("doProcess: clearShot done. baseIndex = ");
            sb2.append(iProcess);
            Log.d("ClearShotProcessor", sb2.toString(), new Object[0]);
            b.a aVar5 = (b.a) arrayList3.get(iProcess);
            ICustomCaptureResult iCustomCaptureResult = aVar5.f29173c;
            long timeStamp = iCustomCaptureResult.getTimeStamp();
            anEmptyImage.setTimestamp(timeStamp);
            ImagePool.getHalPoolInstance().queueImage(anEmptyImage);
            Image image7 = B.f() >= 2212130 ? ImagePool.getHalPoolInstance().getImage(imageQueueKey, timeStamp) : ImagePool.getHalPoolInstance().getImage(timeStamp);
            aVar3.e(image7, 0, false);
            ImagePool.getHalPoolInstance().holdImage(image7);
            r.c cVar2 = bVar.f29162p;
            for (b.a aVar6 : arrayList3) {
                if (aVar6 != aVar5) {
                    Image image8 = aVar6.d;
                    image8.close();
                    cVar2.b(image8);
                    Image image9 = aVar6.e;
                    if (image9 != null) {
                        image9.close();
                        cVar2.b(image9);
                    }
                    Image image10 = aVar6.f29175g;
                    if (image10 != null) {
                        image10.close();
                        cVar2.b(image10);
                    }
                }
            }
            arrayList3.clear();
            Image image11 = aVar5.d;
            image11.close();
            cVar2.b(image11);
            aVar3.d(iCustomCaptureResult, true);
            if (bVar.f29158l) {
                aVar3.e(aVar5.f29175g, 2, aVar5.f29180l);
            }
            Image image12 = aVar5.e;
            if (image12 != null) {
                aVar3.e(image12, 1, false);
            }
            if (aVar3.c()) {
                bVar.f29155i = aVar3;
                c0315a2.a(bVar, true);
            }
            Log.d("ClearShotProcessor", "doProcess: X", new Object[0]);
            return;
        }
        if (3 != i13) {
            throw new RuntimeException(C0644w3.i("unknown multi-frame process algorithm type: ", i13));
        }
        Size size = bVar.f29160n;
        if (size != null) {
            int width2 = size.getWidth();
            int height2 = size.getHeight();
            if (width2 <= 0 || height2 <= 0) {
                height2 = 0;
                width2 = 0;
            } else {
                Log.d("SRProcessor", B2.e(width2, height2, "setOutputSize: ", "x"), new Object[0]);
            }
            width = width2;
            height = height2;
        } else {
            height = 0;
            width = 0;
        }
        Log.d("SRProcessor", "doProcess: E", new Object[0]);
        if (arrayList3 == null || arrayList3.isEmpty()) {
            throw new IllegalArgumentException("taskBeanList is not allow to be empty!");
        }
        b.a aVar7 = new b.a(bVar.b, bVar.f29158l, bVar.f29161o, true, bVar.f29159m);
        Log.d("SRProcessor", C0594m2.i(arrayList3, new StringBuilder("doProcess: dataNum = ")), new Object[0]);
        ArrayList arrayList5 = new ArrayList();
        boolean z11 = bVar.f29159m;
        ArrayList arrayList6 = z11 ? new ArrayList() : null;
        for (b.a aVar8 : arrayList3) {
            CameraMetadataNative results = aVar8.f29173c.getResults();
            try {
                str = str2;
                try {
                    c0315a = c0315a2;
                } catch (Exception e) {
                    e = e;
                    c0315a = c0315a2;
                }
            } catch (Exception e2) {
                e = e2;
                c0315a = c0315a2;
                str = str2;
            }
            try {
                results.set(I.f20822n1.a(), (byte) 0);
                Log.d("SRProcessor", "update metadata with image flag: 0", new Object[0]);
            } catch (Exception e4) {
                e = e4;
                Log.e("SRProcessor", S.h(e, new StringBuilder("doProcess: Exception： ")), new Object[0]);
            }
            if (z11) {
                Integer num = (Integer) aVar8.f29173c.getRequest().get(CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION);
                if (num == null || num.intValue() == 0) {
                    arrayList5.add(new FrameData(0, aVar8.f29173c.getSequenceId(), aVar8.f29173c.getFrameNumber(), results, aVar8.d));
                } else {
                    arrayList6.add(aVar8);
                }
            } else {
                arrayList5.add(new FrameData(0, aVar8.f29173c.getSequenceId(), aVar8.f29173c.getFrameNumber(), results, aVar8.d));
            }
            str2 = str;
            c0315a2 = c0315a;
            i11 = 0;
        }
        C0315a c0315a3 = c0315a2;
        String str3 = str2;
        Image image13 = ((b.a) arrayList3.get(i11)).d;
        if (width <= 0) {
            width = image13.getWidth();
        }
        if (height <= 0) {
            height = image13.getHeight();
        }
        ImagePool.ImageFormat imageFormat3 = new ImagePool.ImageFormat(width, height, image13.getFormat());
        Image anEmptyImage2 = ImagePool.getHalPoolInstance().getAnEmptyImage(imageFormat3);
        int iProcessFrameWithSync = taskSession.processFrameWithSync(arrayList5, anEmptyImage2, 0);
        if (iProcessFrameWithSync > arrayList5.size() || iProcessFrameWithSync < 0) {
            Log.w("SRProcessor", C0644w3.i("doProcess: returned a error baseIndex: ", iProcessFrameWithSync), new Object[0]);
            iProcessFrameWithSync = 0;
        }
        Log.d("SRProcessor", C0644w3.i("doProcess: SR done. baseIndex = ", iProcessFrameWithSync), new Object[0]);
        b.a aVar9 = (b.a) arrayList3.get(iProcessFrameWithSync);
        ICustomCaptureResult iCustomCaptureResult2 = aVar9.f29173c;
        long timeStamp2 = iCustomCaptureResult2.getTimeStamp();
        if (bVar.f29161o.d() != 0) {
            z4 = z11;
            Log.d("SRProcessor", C0594m2.i(arrayList3, new StringBuilder("doProcess: dataNum = ")), new Object[0]);
            ArrayList arrayList7 = new ArrayList();
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                b.a aVar10 = (b.a) it.next();
                CameraMetadataNative results2 = aVar10.f29173c.getResults();
                try {
                    imageFormat2 = imageFormat3;
                } catch (Exception e7) {
                    e = e7;
                    imageFormat2 = imageFormat3;
                }
                try {
                    image3 = anEmptyImage2;
                } catch (Exception e10) {
                    e = e10;
                    image3 = anEmptyImage2;
                    Log.e("SRProcessor", S.h(e, new StringBuilder("doProcess: sat fusion exception: ")), new Object[0]);
                    arrayList7.add(new FrameData(1, aVar10.f29173c.getSequenceId(), aVar10.f29173c.getFrameNumber(), results2, aVar10.e));
                    it = it2;
                    imageFormat3 = imageFormat2;
                    anEmptyImage2 = image3;
                }
                try {
                    results2.set(I.f20822n1.a(), (byte) 1);
                    Log.d("SRProcessor", "update metadata with image flag: 1", new Object[0]);
                } catch (Exception e11) {
                    e = e11;
                    Log.e("SRProcessor", S.h(e, new StringBuilder("doProcess: sat fusion exception: ")), new Object[0]);
                }
                arrayList7.add(new FrameData(1, aVar10.f29173c.getSequenceId(), aVar10.f29173c.getFrameNumber(), results2, aVar10.e));
                it = it2;
                imageFormat3 = imageFormat2;
                anEmptyImage2 = image3;
            }
            imageFormat = imageFormat3;
            image = anEmptyImage2;
            ImagePool.ImageFormat imageQueueKey2 = ImagePool.toImageQueueKey(((b.a) arrayList3.get(0)).e);
            Image anEmptyImage3 = ImagePool.getHalPoolInstance().getAnEmptyImage(imageQueueKey2);
            int iProcessFrameWithSync2 = taskSession.processFrameWithSync(arrayList7, anEmptyImage3, 0);
            if (iProcessFrameWithSync2 > arrayList7.size() || iProcessFrameWithSync2 < 0) {
                Log.w("SRProcessor", C0644w3.i("doProcess: returned a error baseIndex: ", iProcessFrameWithSync2), new Object[0]);
                iProcessFrameWithSync2 = 0;
            }
            Log.d("SRProcessor", C0644w3.i("doProcess: SR done. baseIndex = ", iProcessFrameWithSync2), new Object[0]);
            anEmptyImage3.setTimestamp(timeStamp2);
            ImagePool.getHalPoolInstance().queueImage(anEmptyImage3);
            if (B.f() >= 2212130) {
                arrayList2 = arrayList6;
                image2 = ImagePool.getHalPoolInstance().getImage(imageQueueKey2, timeStamp2);
            } else {
                arrayList2 = arrayList6;
                image2 = ImagePool.getHalPoolInstance().getImage(timeStamp2);
            }
            z7 = true;
            aVar7.e(image2, 1, false);
            ImagePool.getHalPoolInstance().holdImage(image2);
            arrayList = arrayList2;
        } else {
            imageFormat = imageFormat3;
            image = anEmptyImage2;
            z4 = z11;
            arrayList = arrayList6;
            z7 = true;
        }
        aVar7.d(iCustomCaptureResult2, z7);
        if (bVar.f29158l) {
            aVar7.e(aVar9.f29175g, 2, aVar9.f29180l);
        }
        Image image14 = image;
        image14.setTimestamp(timeStamp2);
        ImagePool.getHalPoolInstance().queueImage(image14);
        Image image15 = B.f() >= 2212130 ? ImagePool.getHalPoolInstance().getImage(imageFormat, timeStamp2) : ImagePool.getHalPoolInstance().getImage(timeStamp2);
        aVar7.e(image15, 0, false);
        ImagePool.getHalPoolInstance().holdImage(image15);
        r.c cVar3 = bVar.f29162p;
        for (b.a aVar11 : arrayList3) {
            if (aVar11 != aVar9 && (arrayList == 0 || !arrayList.contains(aVar11))) {
                Image image16 = aVar11.d;
                image16.close();
                cVar3.b(image16);
                Image image17 = aVar11.e;
                if (image17 != null) {
                    image17.close();
                    cVar3.b(image17);
                }
                Image image18 = aVar11.f29175g;
                if (image18 != null) {
                    image18.close();
                    cVar3.b(image18);
                }
            }
        }
        arrayList3.clear();
        Image image19 = aVar9.d;
        image19.close();
        cVar3.b(image19);
        Image image20 = aVar9.e;
        if (image20 == null) {
            r42 = 0;
        } else if (bVar.f29161o.d() != 0) {
            image20.close();
            cVar3.b(image20);
            r42 = 0;
        } else {
            r42 = 0;
            aVar7.e(image20, 1, false);
        }
        if (aVar7.c()) {
            if (z4) {
                arrayList.add(r42, aVar7);
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    ((b.a) it3.next()).f29177i = r42;
                }
                bVar.f29155i = (b.a) arrayList.get(r42);
                bVar.f29153g = arrayList;
                c0315a3.a(bVar, !bVar.f29157k);
            } else {
                bVar.f29155i = aVar7;
                c0315a3.a(bVar, !bVar.f29157k);
            }
            i10 = 0;
        } else {
            i10 = r42;
        }
        Log.d("SRProcessor", str3, new Object[i10]);
    }
}

package p6;

import Af.m;
import android.util.Log;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.google.android.exoplayer2.util.MimeTypes;
import h.C2661c;
import h.C2663e;
import h.C2664f;
import h.InterfaceC2662d;
import i.C2728e;
import i.C2734k;
import i.C2734k.a;
import i.C2734k.b;
import i.C2735l;
import i.C2737n;
import i.C2738o;
import i.C2740q;
import j.C2782a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import k.e;
import o6.C3096b;

/* JADX INFO: renamed from: p6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3141c implements InterfaceC3139a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f27460c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27461a;
    public final long b;

    /* JADX INFO: renamed from: p6.c$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f27462a;
        public String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f27463c;
        public String d;
        public HashMap e;

        public final String toString() {
            return "StructData{schemaNS='" + this.f27462a + "', arrayName='" + this.b + "', structName='" + this.f27463c + "', fieldNS='" + this.d + "', fileMap=" + this.e + '}';
        }
    }

    static {
        try {
            C2740q c2740q = C2663e.f22296a;
            c2740q.e("http://ns.adobe.com/hdr-gain-map/1.0/", "hdrgm");
            c2740q.e("http://ns.adobe.com/xmp/note/", "xmpNote");
            c2740q.e("http://ns.google.com/photos/1.0/container/", "Container");
            c2740q.e("http://ns.google.com/photos/1.0/container/item/", "Item");
            c2740q.e("http://ns.google.com/photos/1.0/camera/", "GCamera");
        } catch (C2661c e) {
            Log.d("MotionLiveFormat", "Failed to register namespaces: " + e);
        }
    }

    public C3141c(long j10, int i10) {
        this.f27461a = i10;
        this.b = j10;
    }

    public static void b(InterfaceC2662d interfaceC2662d, ArrayList arrayList) throws C2661c {
        int i10 = 0;
        while (i10 < arrayList.size()) {
            a aVar = (a) arrayList.get(i10);
            int i11 = i10 + 1;
            aVar.f27463c = f(i10 + 2);
            e eVar = new e();
            eVar.e(1024, true);
            e eVar2 = new e();
            eVar2.e(256, true);
            C2735l c2735l = (C2735l) interfaceC2662d;
            c2735l.a(aVar.f27462a, aVar.b, eVar, eVar2);
            HashMap map = aVar.e;
            for (String str : map.keySet()) {
                c2735l.p(aVar.f27462a, aVar.f27463c, aVar.d, str, (String) map.get(str));
            }
            Log.d("MotionLiveFormat", "appendOriginStruct " + aVar);
            i10 = i11;
        }
    }

    public static void c(InterfaceC2662d interfaceC2662d) throws C2661c {
        e eVar = new e();
        eVar.e(1024, true);
        e eVar2 = new e();
        eVar2.e(256, true);
        C2735l c2735l = (C2735l) interfaceC2662d;
        c2735l.a("http://ns.google.com/photos/1.0/container/", "Directory", eVar, eVar2);
        String strF = f(1);
        c2735l.p("http://ns.google.com/photos/1.0/container/", strF, "http://ns.google.com/photos/1.0/container/item/", "Mime", "image/jpeg");
        c2735l.p("http://ns.google.com/photos/1.0/container/", strF, "http://ns.google.com/photos/1.0/container/item/", "Semantic", "Primary");
    }

    public static ArrayList<a> d(InterfaceC2662d interfaceC2662d) throws C2661c {
        C2737n c2737nE;
        String string;
        C2735l c2735l = (C2735l) interfaceC2662d;
        int iB = c2735l.b();
        ArrayList<a> arrayList = new ArrayList<>(iB);
        for (int i10 = 1; i10 < iB + 1; i10++) {
            String strF = f(i10);
            S6.b bVarL = c2735l.l(strF, "Semantic");
            C2728e.c("http://ns.google.com/photos/1.0/container/");
            C2728e.a("Directory");
            String strA = C2664f.a(i10);
            C2728e.c("http://ns.google.com/photos/1.0/container/");
            C2728e.b(strA);
            a aVar = null;
            C2737n c2737nD = C2738o.d(c2735l.f22541a, C2782a.a("http://ns.google.com/photos/1.0/container/", strA), false, null);
            S6.b bVar = c2737nD != null ? new S6.b(C2735l.e(0, c2737nD), c2737nD, 1) : null;
            if (bVar != null && ((C2737n) bVar.f8397c).k().c(256) && !bVarL.getValue().equals("Primary") && !bVarL.getValue().equals("MotionPhoto")) {
                C2734k c2734k = new C2734k();
                c2734k.b = null;
                c2734k.f22531a = new k.b();
                boolean z4 = strF.length() > 0;
                C2737n c2737n = c2735l.f22541a;
                if (z4) {
                    m mVarA = C2782a.a("http://ns.google.com/photos/1.0/container/", strF);
                    m mVar = new m(4);
                    for (int i11 = 0; i11 < ((ArrayList) mVarA.b).size() - 1; i11++) {
                        mVar.o(mVarA.p(i11));
                    }
                    c2737nE = C2738o.d(c2737n, mVarA, false, null);
                    string = mVar.toString();
                } else {
                    if (z4) {
                        throw new C2661c("Schema namespace URI is required", 101);
                    }
                    c2737nE = C2738o.e(c2737n, "http://ns.google.com/photos/1.0/container/", null, false);
                    string = null;
                }
                if (c2737nE != null) {
                    c2734k.b = !c2734k.f22531a.c(256) ? c2734k.new a(c2737nE, string, 1) : c2734k.new b(c2737nE, string);
                } else {
                    c2734k.b = Collections.EMPTY_LIST.iterator();
                }
                while (c2734k.b.hasNext()) {
                    l.c cVar = (l.c) c2734k.b.next();
                    String path = cVar.getPath();
                    String value = cVar.getValue();
                    if (value != null && !value.isEmpty()) {
                        if (aVar == null) {
                            aVar = new a();
                            aVar.e = new HashMap();
                            aVar.f27462a = "http://ns.google.com/photos/1.0/container/";
                            aVar.b = "Directory";
                            aVar.f27463c = strF;
                            aVar.d = "http://ns.google.com/photos/1.0/container/item/";
                        }
                        aVar.e.put(path.substring(path.lastIndexOf(":") + 1), value);
                    }
                }
                if (aVar != null) {
                    Log.d("MotionLiveFormat", "find Origin: " + aVar);
                    arrayList.add(aVar);
                }
            }
        }
        return arrayList;
    }

    public static String f(int i10) throws C2661c {
        return C2664f.a(i10) + C2664f.b("http://ns.google.com/photos/1.0/container/", "Item");
    }

    @Override // p6.InterfaceC3139a
    public final void a(InterfaceC2662d interfaceC2662d) throws C2661c {
        C2735l c2735l = (C2735l) interfaceC2662d;
        c2735l.o("http://ns.google.com/photos/1.0/camera/", "MotionPhoto", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        c2735l.o("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE);
        c2735l.o("http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs", Long.valueOf(this.b));
        ArrayList<a> arrayListD = d(interfaceC2662d);
        c2735l.d("http://ns.google.com/photos/1.0/container/", "Directory");
        c(interfaceC2662d);
        b(interfaceC2662d, arrayListD);
        String strValueOf = String.valueOf(this.f27461a);
        int size = arrayListD.size();
        e eVar = new e();
        eVar.e(1024, true);
        e eVar2 = new e();
        eVar2.e(256, true);
        c2735l.a("http://ns.google.com/photos/1.0/container/", "Directory", eVar, eVar2);
        String strF = f(size + 2);
        c2735l.p("http://ns.google.com/photos/1.0/container/", strF, "http://ns.google.com/photos/1.0/container/item/", "Mime", MimeTypes.VIDEO_MP4);
        c2735l.p("http://ns.google.com/photos/1.0/container/", strF, "http://ns.google.com/photos/1.0/container/item/", "Semantic", "MotionPhoto");
        c2735l.p("http://ns.google.com/photos/1.0/container/", strF, "http://ns.google.com/photos/1.0/container/item/", "Length", strValueOf);
        c2735l.p("http://ns.google.com/photos/1.0/container/", strF, "http://ns.google.com/photos/1.0/container/item/", "Padding", SessionDescription.SUPPORTED_SDP_VERSION);
    }

    public final C3096b.a e(InterfaceC2662d interfaceC2662d) throws Exception {
        C2735l c2735l = (C2735l) interfaceC2662d;
        int iB = c2735l.b();
        if (iB < 2) {
            Log.e("MotionLiveFormat", "getLiveShotInfo error  count < 2");
            return null;
        }
        Integer numG = c2735l.g("MotionPhoto");
        Integer numG2 = c2735l.g("MotionPhotoVersion");
        if (numG == null || numG.intValue() != 1) {
            Log.e("MotionLiveFormat", "getLiveShotInfo error motionPhoto");
            return null;
        }
        if (numG2 == null || numG2.intValue() != 1) {
            Log.e("MotionLiveFormat", "getLiveShotInfo error microVideoVersion");
            return null;
        }
        Long l8 = (Long) c2735l.k(3, "http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs");
        for (int i10 = 1; i10 < iB + 1; i10++) {
            String strF = f(i10);
            S6.b bVarL = c2735l.l(strF, "Semantic");
            S6.b bVarL2 = c2735l.l(strF, "Mime");
            S6.b bVarL3 = c2735l.l(strF, "Length");
            if (bVarL.getValue().equals("MotionPhoto") && bVarL2.getValue() != null && bVarL3 != null && bVarL3.getValue() != null) {
                int i11 = Integer.parseInt(bVarL3.getValue());
                bVarL2.getValue();
                return new C3096b.a(1, i11, l8);
            }
        }
        return null;
    }
}

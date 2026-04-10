package o6;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import h.C2661c;
import h.C2663e;
import i.C2735l;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import l6.InterfaceC2890c;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import r6.C3227a;
import u6.C3410a;
import v6.C3490c;
import v6.C3491d;
import v6.C3492e;
import v6.C3493f;
import v6.C3494g;

/* JADX INFO: renamed from: o6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3097c extends Cc.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2890c f27154a;
    public TreeMap<Class, AbstractC3095a> b = new TreeMap<>(new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27155c = false;

    /* JADX INFO: renamed from: o6.c$a */
    public class a implements Comparator<Class> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SparseArray<Integer> f27156a;

        public a() {
            SparseArray<Integer> sparseArray = new SparseArray<>();
            this.f27156a = sparseArray;
            sparseArray.put(C3227a.class.hashCode(), Integer.MAX_VALUE);
            sparseArray.put(C3493f.class.hashCode(), 2147483646);
            sparseArray.put(C3490c.class.hashCode(), 2147483645);
            sparseArray.put(C3492e.class.hashCode(), 2147483644);
            sparseArray.put(C3410a.class.hashCode(), 2147483643);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(Class cls, Class cls2) {
            Class cls3 = cls;
            Class cls4 = cls2;
            if (cls3.equals(cls4)) {
                return 0;
            }
            SparseArray<Integer> sparseArray = this.f27156a;
            Integer num = sparseArray.get(cls3.hashCode());
            Integer num2 = sparseArray.get(cls4.hashCode());
            if (num == null || num2 == null) {
                return -1;
            }
            return num.intValue() - num2.intValue();
        }
    }

    static {
        try {
            C2663e.f22296a.e("http://ns.xiaomi.com/photos/1.0/camera/", "XMPMeta");
        } catch (C2661c e) {
            Log.d("MiCameraProp", "Failed to register namespaces: " + e);
        }
    }

    public C3097c(InterfaceC2890c interfaceC2890c) {
        this.f27154a = null;
        this.f27154a = interfaceC2890c;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(C2735l c2735l) {
        TreeMap<Class, AbstractC3095a> treeMap = this.b;
        try {
            String str = (String) c2735l.k(0, "http://ns.xiaomi.com/photos/1.0/camera/", "XMPMeta");
            if (str != null && !str.isEmpty()) {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                xmlPullParserNewPullParser.setInput(new StringReader(str));
                int eventType = xmlPullParserNewPullParser.getEventType();
                while (true) {
                    byte b = 1;
                    if (eventType == 1) {
                        if (treeMap.isEmpty()) {
                            return;
                        }
                        this.f27155c = true;
                        return;
                    }
                    if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (!TextUtils.isEmpty(name)) {
                            switch (name.hashCode()) {
                                case -2070555877:
                                    b = !name.equals("subimage") ? (byte) -1 : (byte) 4;
                                    break;
                                case -988409443:
                                    if (name.equals("video_madrid_image")) {
                                        break;
                                    }
                                    break;
                                case -186848201:
                                    if (name.equals("timewatermark")) {
                                        b = 3;
                                        break;
                                    }
                                    break;
                                case 299261017:
                                    if (name.equals("madrid_image")) {
                                        b = 0;
                                        break;
                                    }
                                    break;
                                case 827411418:
                                    if (name.equals("docPhoto")) {
                                        b = 6;
                                        break;
                                    }
                                    break;
                                case 947732409:
                                    if (name.equals("depthmap")) {
                                        b = 5;
                                        break;
                                    }
                                    break;
                                case 1390871846:
                                    if (name.equals("lenswatermark")) {
                                        b = 2;
                                        break;
                                    }
                                    break;
                                default:
                                    break;
                            }
                            switch (b) {
                                case 0:
                                    treeMap.put(C3491d.class, new C3491d(xmlPullParserNewPullParser));
                                    break;
                                case 1:
                                    treeMap.put(C3494g.class, new C3494g(xmlPullParserNewPullParser));
                                    break;
                                case 2:
                                    treeMap.put(C3490c.class, new C3490c(xmlPullParserNewPullParser, this.f27154a));
                                    break;
                                case 3:
                                    treeMap.put(C3493f.class, new C3493f(xmlPullParserNewPullParser, this.f27154a));
                                    break;
                                case 4:
                                    treeMap.put(C3492e.class, new C3492e(xmlPullParserNewPullParser, this.f27154a));
                                    break;
                                case 5:
                                    InterfaceC2890c interfaceC2890c = this.f27154a;
                                    C3227a c3227a = new C3227a();
                                    c3227a.f27869f = interfaceC2890c;
                                    c3227a.a(xmlPullParserNewPullParser);
                                    treeMap.put(C3227a.class, c3227a);
                                    break;
                                case 6:
                                    treeMap.put(C3410a.class, new C3410a(xmlPullParserNewPullParser, this.f27154a));
                                    break;
                            }
                        }
                    }
                    eventType = xmlPullParserNewPullParser.next();
                }
            }
            com.android.camera.log.Log.d("MiCameraProp", "propertyString is null", new Object[0]);
        } catch (C2661c | IOException | XmlPullParserException e) {
            com.android.camera.log.Log.e("MiCameraProp", "extraXmpData error", e);
            e.printStackTrace();
        }
    }

    public final void e(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        for (Map.Entry<Class, AbstractC3095a> entry : this.b.entrySet()) {
            AbstractC3095a value = entry.getValue();
            if (value.c() == null) {
                value.f(this.f27154a);
            }
            entry.getValue().h(byteArrayOutputStream);
            com.android.camera.log.Log.d("MiCameraProp", "writeData: " + entry.getValue().toString(), new Object[0]);
        }
    }
}

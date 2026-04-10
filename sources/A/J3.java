package A;

import Xb.C1113c;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@JacocoForceIgnore
public final class J3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f85c = Wb.f.b("sys.panel.display", Wb.f.b("vendor.panel.display", ""));
    public static final J3 d = new J3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f86a = new ArrayList();
    public final ArrayList b = new ArrayList();

    public static int a(XmlPullParser xmlPullParser, String str) {
        String attributeValue = xmlPullParser.getAttributeValue(null, str);
        if (TextUtils.isEmpty(attributeValue)) {
            return 0;
        }
        try {
            return Integer.parseInt(attributeValue);
        } catch (Exception e) {
            Log.w("ScreenLightManager", "get attribute " + str + " failed", e);
            return 0;
        }
    }

    public static void c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        if (xmlPullParser.getEventType() != 2) {
            throw new IllegalStateException("Only able to skip node from start tag");
        }
        int i10 = 1;
        while (i10 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e9, code lost:
    
        com.android.camera.log.Log.d("ScreenLightManager", "load screen light parameters for " + r8, new java.lang.Object[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0103, code lost:
    
        if (r2.next() == 1) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0109, code lost:
    
        if (r2.getEventType() == 2) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0116, code lost:
    
        if ("light".equals(r2.getName()) != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0119, code lost:
    
        r7 = a(r2, "CCT");
        r8 = a(r2, "R");
        r9 = a(r2, "G");
        r10 = a(r2, com.xiaomi.onetrack.api.am.f19820a);
        r1.add(java.lang.Integer.valueOf(r7));
        r11.add(java.lang.Integer.valueOf(android.graphics.Color.rgb(r8, r9, r10)));
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1 A[Catch: all -> 0x00e7, IOException | XmlPullParserException -> 0x015e, TryCatch #5 {IOException | XmlPullParserException -> 0x015e, all -> 0x00e7, blocks: (B:36:0x00ba, B:38:0x00c1, B:41:0x00c8, B:43:0x00d4, B:45:0x00e3, B:48:0x00e9, B:49:0x00ff, B:51:0x0105, B:54:0x010c, B:57:0x0119), top: B:97:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0144 A[EDGE_INSN: B:99:0x0144->B:59:0x0144 BREAK  A[LOOP:0: B:97:0x00ba->B:104:0x00ba], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(int i10) {
        XmlPullParser xmlPullParserNewPullParser;
        FileReader fileReader;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.I0() != 0) {
            Log.d("ScreenLightManager", "getScreenLightColor: use default screenLightColor", new Object[0]);
            return c3593b.e.I0();
        }
        ArrayList arrayList = this.f86a;
        boolean zIsEmpty = arrayList.isEmpty();
        ArrayList arrayList2 = this.b;
        if (zIsEmpty && arrayList2.isEmpty()) {
            File file = new File("/vendor/etc/screen_light.xml");
            if (!file.exists()) {
                Log.e("ScreenLightManager", "screen_light.xml do not found under /vendor/etc, roll back to /system/etc", new Object[0]);
                file = new File("/system/etc/screen_light.xml");
                if (!file.exists()) {
                    Log.e("ScreenLightManager", "screen_light.xml do not found under /system/etc", new Object[0]);
                    file = null;
                }
            }
            if (file != null) {
                try {
                    fileReader = new FileReader(file);
                    try {
                        XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
                        xmlPullParserFactoryNewInstance.setNamespaceAware(false);
                        xmlPullParserNewPullParser = xmlPullParserFactoryNewInstance.newPullParser();
                    } catch (FileNotFoundException | XmlPullParserException e) {
                        e = e;
                        xmlPullParserNewPullParser = null;
                    }
                } catch (FileNotFoundException | XmlPullParserException e2) {
                    e = e2;
                    xmlPullParserNewPullParser = null;
                    fileReader = null;
                }
                try {
                    xmlPullParserNewPullParser.setInput(fileReader);
                } catch (FileNotFoundException | XmlPullParserException e4) {
                    e = e4;
                    Log.w("ScreenLightManager", e);
                }
            } else {
                xmlPullParserNewPullParser = null;
                fileReader = null;
            }
            if (xmlPullParserNewPullParser == null) {
                Log.d("ScreenLightManager", "Cannot find screen color map in system, try local resource.", new Object[0]);
                int identifier = Global.getApplication().getResources().getIdentifier("screen_light", "xml", Global.getApplication().getPackageName());
                if (identifier <= 0) {
                    Log.e("ScreenLightManager", "res/xml/screen_light.xml not found!", new Object[0]);
                } else {
                    xmlPullParserNewPullParser = Global.getApplication().getResources().getXml(identifier);
                    while (true) {
                        try {
                        } catch (IOException | XmlPullParserException unused) {
                            C1113c.b(fileReader);
                            if (xmlPullParserNewPullParser instanceof XmlResourceParser) {
                            }
                        } catch (Throwable th2) {
                            C1113c.b(fileReader);
                            if (xmlPullParserNewPullParser instanceof XmlResourceParser) {
                                ((XmlResourceParser) xmlPullParserNewPullParser).close();
                            }
                            throw th2;
                        }
                        if (xmlPullParserNewPullParser.next() == 3) {
                            break;
                        }
                        if (xmlPullParserNewPullParser.getEventType() == 2 && "screen".equals(xmlPullParserNewPullParser.getName())) {
                            String str = f85c;
                            if (str.equals(xmlPullParserNewPullParser.getAttributeValue(null, "vendor"))) {
                                break;
                            }
                            c(xmlPullParserNewPullParser);
                            ((XmlResourceParser) xmlPullParserNewPullParser).close();
                        }
                    }
                    C1113c.b(fileReader);
                    if (xmlPullParserNewPullParser instanceof XmlResourceParser) {
                        ((XmlResourceParser) xmlPullParserNewPullParser).close();
                    }
                }
            } else {
                while (true) {
                    if (xmlPullParserNewPullParser.next() == 3) {
                    }
                }
                C1113c.b(fileReader);
                if (xmlPullParserNewPullParser instanceof XmlResourceParser) {
                }
            }
        }
        if (arrayList.isEmpty() || arrayList2.isEmpty()) {
            Log.e("ScreenLightManager", "getScreenLightColor: color temperature list empty!", new Object[0]);
            return -1;
        }
        Integer numValueOf = Integer.valueOf(i10);
        int size = arrayList.size() - 1;
        int size2 = 0;
        while (size2 <= size) {
            int i11 = (size2 + size) / 2;
            if (((Comparable) arrayList.get(i11)).compareTo(numValueOf) >= 0) {
                size = i11 - 1;
            } else {
                size2 = i11 + 1;
            }
        }
        if (size2 >= arrayList.size()) {
            size2 = arrayList.size() - 1;
        } else if (size2 > 0) {
            int i12 = size2 - 1;
            if (((Integer) arrayList.get(size2)).intValue() - i10 > i10 - ((Integer) arrayList.get(i12)).intValue()) {
                size2 = i12;
            }
        }
        StringBuilder sbG = Mf.f.g(i10, "getScreenLightColor: ", "K -> ");
        sbG.append(arrayList.get(size2));
        sbG.append("K");
        Log.d("ScreenLightManager", sbG.toString(), new Object[0]);
        return ((Integer) arrayList2.get(size2)).intValue();
    }
}

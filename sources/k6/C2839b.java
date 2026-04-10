package k6;

import android.text.TextUtils;
import android.util.Xml;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import h.C2661c;
import h.C2663e;
import h.InterfaceC2662d;
import i.C2735l;
import i.C2740q;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringReader;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import k.f;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: k6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2839b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f23279a = 0;

    /* JADX INFO: renamed from: k6.b$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f23280a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public byte[] f23281c;
    }

    /* JADX INFO: renamed from: k6.b$b, reason: collision with other inner class name */
    public static class C0326b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f23282a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f23283c;
        public byte[] d;
    }

    static {
        try {
            C2740q c2740q = C2663e.f22296a;
            c2740q.e("http://ns.google.com/photos/1.0/camera/", "GCamera");
            c2740q.e("http://ns.xiaomi.com/photos/1.0/camera/", "MiCamera");
            c2740q.e("http://ns.xiaomi.com/photos/1.0/camera/bokeh", "MiCamBokeh");
        } catch (C2661c e) {
            Log.d("XmpHelper", "Failed to register namespaces: " + e, new Object[0]);
        }
    }

    public static void a(FileInputStream fileInputStream, C0326b[] c0326bArr) {
        C2735l c2735lA;
        int length;
        ArrayList<a> arrayListC = c(fileInputStream);
        if (arrayListC == null) {
            Log.w("XmpHelper", "extractXMPMetaAndFillData, sections is null.", new Object[0]);
            return;
        }
        loop0: while (true) {
            c2735lA = null;
            for (a aVar : arrayListC) {
                if (b(aVar.f23281c)) {
                    byte[] bArr = aVar.f23281c;
                    int length2 = bArr.length - 1;
                    while (true) {
                        if (length2 < 1) {
                            length = bArr.length;
                            break;
                        } else {
                            if (bArr[length2] == 62 && bArr[length2 - 1] != 63) {
                                length = length2 + 1;
                                break;
                            }
                            length2--;
                        }
                    }
                    int i10 = length - 29;
                    byte[] bArr2 = new byte[i10];
                    System.arraycopy(aVar.f23281c, 29, bArr2, 0, i10);
                    try {
                        c2735lA = C2663e.a(bArr2);
                    } catch (C2661c e) {
                        Log.d("XmpHelper", "XMP parse error: " + e, new Object[0]);
                    }
                }
            }
            break loop0;
        }
        if (c2735lA == null) {
            Log.w("XmpHelper", "extractXMPMetaAndFillData, xmpMeta is null.", new Object[0]);
            return;
        }
        if (arrayListC.size() == 0) {
            Log.w("XmpHelper", "fillXmpMetaContentArray, sections is empty.", new Object[0]);
        } else if (c0326bArr.length == 0) {
            Log.w("XmpHelper", "fillXmpMetaContentArray, meta: " + c2735lA + ", array: " + c0326bArr, new Object[0]);
        } else {
            try {
                String str = (String) c2735lA.k(0, "http://ns.xiaomi.com/photos/1.0/camera/", "XMPMeta");
                XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                xmlPullParserNewPullParser.setInput(new StringReader(str));
                int eventType = xmlPullParserNewPullParser.getEventType();
                while (eventType != 1) {
                    if (eventType == 2) {
                        String name = xmlPullParserNewPullParser.getName();
                        if (!TextUtils.isEmpty(name)) {
                            int i11 = -1;
                            for (int i12 = 0; i12 < c0326bArr.length; i12++) {
                                if (name.equals(c0326bArr[i12].f23282a)) {
                                    i11 = i12;
                                }
                            }
                            int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                            for (int i13 = 0; i13 < attributeCount; i13++) {
                                String attributeName = xmlPullParserNewPullParser.getAttributeName(i13);
                                String attributeValue = xmlPullParserNewPullParser.getAttributeValue(i13);
                                if (i11 >= 0) {
                                    int i14 = Integer.parseInt(attributeValue);
                                    if ("offset".equals(attributeName)) {
                                        c0326bArr[i11].b = i14;
                                    } else if (SessionDescription.ATTR_LENGTH.equals(attributeName)) {
                                        c0326bArr[i11].f23283c = i14;
                                    }
                                }
                            }
                        }
                    }
                    eventType = xmlPullParserNewPullParser.next();
                }
            } catch (C2661c | IOException | XmlPullParserException e2) {
                Log.w("XmpHelper", "fillXmpMetaContentArray, e: ", e2);
            }
            for (a aVar2 : arrayListC) {
                if (aVar2.f23280a == 218) {
                    for (C0326b c0326b : c0326bArr) {
                        byte[] bArr3 = new byte[c0326b.f23283c];
                        c0326b.d = bArr3;
                        byte[] bArr4 = aVar2.f23281c;
                        int length3 = bArr4.length;
                        int i15 = c0326b.b;
                        System.arraycopy(bArr4, length3 - i15, bArr3, 0, i15);
                    }
                }
            }
        }
        Log.d("XmpHelper", "extractXMPMeta result: " + c2735lA, new Object[0]);
    }

    public static boolean b(byte[] bArr) {
        byte[] bArr2;
        if (bArr.length < 29) {
            return false;
        }
        try {
            bArr2 = new byte[29];
            System.arraycopy(bArr, 0, bArr2, 0, 29);
        } catch (UnsupportedEncodingException unused) {
        }
        return new String(bArr2, "UTF-8").equals("http://ns.adobe.com/xap/1.0/\u0000");
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x003b, code lost:
    
        r4 = new k6.C2839b.a();
        r4.f23280a = r5;
        r4.b = -1;
        r5 = r10.available();
        r6 = new byte[r5];
        r4.f23281c = r6;
        com.android.camera.log.Log.d("XmpHelper", "section bytes read: " + r10.read(r6, 0, r5), new java.lang.Object[0]);
        r3.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        r10.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ab, code lost:
    
        r10.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList c(InputStream inputStream) {
        ArrayList arrayList;
        int i10;
        try {
            try {
                if (inputStream.read() == 255 && inputStream.read() == 216) {
                    arrayList = new ArrayList();
                    while (true) {
                        int i11 = inputStream.read();
                        if (i11 == -1) {
                            try {
                                inputStream.close();
                            } catch (IOException unused) {
                            }
                            return arrayList;
                        }
                        if (i11 != 255) {
                            return null;
                        }
                        do {
                            i10 = inputStream.read();
                        } while (i10 == 255);
                        if (i10 == -1) {
                            try {
                                inputStream.close();
                            } catch (IOException unused2) {
                            }
                            return null;
                        }
                        if (i10 == 218) {
                            break;
                        }
                        int i12 = inputStream.read();
                        int i13 = inputStream.read();
                        if (i12 != -1 && i13 != -1) {
                            int i14 = (i12 << 8) | i13;
                            a aVar = new a();
                            aVar.f23280a = i10;
                            aVar.b = i14;
                            int i15 = i14 - 2;
                            byte[] bArr = new byte[i15];
                            aVar.f23281c = bArr;
                            Log.d("XmpHelper", "section bytes read: " + inputStream.read(bArr, 0, i15), new Object[0]);
                            arrayList.add(aVar);
                        }
                    }
                }
                try {
                    inputStream.close();
                } catch (IOException unused3) {
                }
                return null;
                return null;
                return arrayList;
            } catch (IOException e) {
                Log.d("XmpHelper", "Could not parse file: " + e, new Object[0]);
                try {
                    inputStream.close();
                } catch (IOException unused4) {
                }
                return null;
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused5) {
            }
        }
    }

    public static void d(ByteArrayOutputStream byteArrayOutputStream, ArrayList arrayList) throws IOException {
        byteArrayOutputStream.write(255);
        byteArrayOutputStream.write(216);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            byteArrayOutputStream.write(255);
            byteArrayOutputStream.write(aVar.f23280a);
            int i10 = aVar.b;
            if (i10 > 0) {
                byteArrayOutputStream.write(i10 >> 8);
                byteArrayOutputStream.write(i10 & 255);
            }
            byteArrayOutputStream.write(aVar.f23281c);
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    /* JADX WARN: Removed duplicated region for block: B:10:0x002b A[PHI: r2
      0x002b: PHI (r2v1 java.util.ArrayList) = 
      (r2v0 java.util.ArrayList)
      (r2v0 java.util.ArrayList)
      (r2v0 java.util.ArrayList)
      (r2v0 java.util.ArrayList)
      (r2v7 java.util.ArrayList)
     binds: [B:3:0x0008, B:5:0x000f, B:26:0x009f, B:9:0x0029, B:24:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void e(ByteArrayInputStream byteArrayInputStream, ByteArrayOutputStream byteArrayOutputStream, InterfaceC2662d interfaceC2662d) {
        byte[] bArrB;
        ArrayList arrayListC = c(byteArrayInputStream);
        ArrayList arrayList = null;
        if (arrayListC != null) {
            if (arrayListC.size() <= 1) {
                arrayListC = arrayList;
            } else {
                try {
                    f fVar = new f();
                    fVar.e(64, true);
                    fVar.e(16, true);
                    bArrB = C2663e.b(interfaceC2662d, fVar);
                } catch (C2661c e) {
                    Log.d("XmpHelper", "Serialize xmp failed: " + e, new Object[0]);
                }
                if (bArrB.length <= 65502) {
                    int length = bArrB.length;
                    byte[] bArr = new byte[length + 29];
                    System.arraycopy("http://ns.adobe.com/xap/1.0/\u0000".getBytes(), 0, bArr, 0, 29);
                    System.arraycopy(bArrB, 0, bArr, 29, bArrB.length);
                    a aVar = new a();
                    aVar.f23280a = 225;
                    aVar.b = length + 31;
                    aVar.f23281c = bArr;
                    for (int i10 = 0; i10 < arrayListC.size(); i10++) {
                        if (((a) arrayListC.get(i10)).f23280a == 225 && b(((a) arrayListC.get(i10)).f23281c)) {
                            arrayListC.set(i10, aVar);
                            break;
                        }
                    }
                    arrayList = new ArrayList();
                    int i11 = ((a) arrayListC.get(0)).f23280a != 225 ? 0 : 1;
                    arrayList.addAll(arrayListC.subList(0, i11));
                    arrayList.add(aVar);
                    arrayList.addAll(arrayListC.subList(i11, arrayListC.size()));
                    arrayListC = arrayList;
                }
            }
        }
        try {
            if (arrayListC == null) {
                return;
            }
            try {
                d(byteArrayOutputStream, arrayListC);
            } catch (IOException e2) {
                Log.d("XmpHelper", "Write to stream failed: " + e2, new Object[0]);
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
            }
        } finally {
            try {
                byteArrayOutputStream.close();
            } catch (IOException unused2) {
            }
        }
    }
}

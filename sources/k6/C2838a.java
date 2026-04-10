package k6;

import Ag.c;
import android.util.Log;
import android.util.Xml;
import f8.C2346a;
import f8.C2347b;
import h.C2661c;
import h.C2663e;
import h.InterfaceC2662d;
import h8.InterfaceC2691b;
import i.C2735l;
import i.C2740q;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.jvm.internal.l;
import l6.C2888a;
import l6.InterfaceC2890c;
import l6.InterfaceC2892e;
import m6.C2959a;
import m6.C2960b;
import n6.C3002e;
import o6.AbstractC3095a;
import o6.C3096b;
import o6.C3097c;
import org.xmlpull.v1.XmlSerializer;
import p6.C3141c;
import v6.C3490c;
import v6.C3492e;
import v6.C3493f;

/* JADX INFO: renamed from: k6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2838a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3096b f23277a = new C3096b();
    public C3097c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC2892e f23278c;
    public C2347b d;

    public C2838a() {
        C3097c c3097c = new C3097c();
        c3097c.f27154a = null;
        c3097c.b = new TreeMap<>(new C3097c.a());
        c3097c.f27155c = false;
        this.b = c3097c;
        this.f23278c = null;
        this.d = null;
        int i10 = C2839b.f23279a;
        C2346a.e = new c();
    }

    public final void a(AbstractC3095a abstractC3095a) {
        C3097c c3097c = this.b;
        if (abstractC3095a == null) {
            c3097c.getClass();
            return;
        }
        c3097c.f27155c = true;
        c3097c.b.put(abstractC3095a.getClass(), abstractC3095a);
    }

    public final void b(byte[] bArr) throws IOException {
        int length = bArr.length;
        if (this.d == null) {
            this.d = C2346a.c(bArr);
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        C2347b exifInterface = this.d;
        l.f(exifInterface, "exifInterface");
        int i10 = exifInterface.d;
        InterfaceC2892e c2959a = i10 != 4 ? i10 != 12 ? null : new C2959a(exifInterface) : new C3002e(length, byteArrayInputStream, exifInterface);
        this.f23278c = c2959a;
        C2888a c2888aD = c2959a.d();
        C3096b c3096b = c2888aD.f23831a;
        if (c3096b != null) {
            this.f23277a = c3096b;
        }
        C3097c c3097c = c2888aD.b;
        if (c3097c != null) {
            this.b = c3097c;
        }
    }

    public final InterfaceC2662d c(C2735l c2735l) throws IOException, C2661c {
        String string;
        if (c2735l == null) {
            int i10 = C2839b.f23279a;
            C2740q c2740q = C2663e.f22296a;
            c2735l = new C2735l();
        }
        C3096b c3096b = this.f23277a;
        if (c3096b.e) {
            c2735l.d("http://ns.google.com/photos/1.0/camera/", "MicroVideoVersion");
            c2735l.d("http://ns.google.com/photos/1.0/camera/", "MicroVideo");
            c2735l.d("http://ns.google.com/photos/1.0/camera/", "MicroVideoOffset");
            c2735l.d("http://ns.google.com/photos/1.0/camera/", "MicroVideoPresentationTimestampUs");
            int i11 = C3141c.f27460c;
            c2735l.d("http://ns.google.com/photos/1.0/camera/", "MotionPhoto");
            c2735l.d("http://ns.google.com/photos/1.0/camera/", "MotionPhotoVersion");
            c2735l.d("http://ns.google.com/photos/1.0/camera/", "MotionPhotoPresentationTimestampUs");
            try {
                ArrayList<C3141c.a> arrayListD = C3141c.d(c2735l);
                c2735l.d("http://ns.google.com/photos/1.0/container/", "Directory");
                C3141c.c(c2735l);
                C3141c.b(c2735l, arrayListD);
                c3096b.f27150h.a(c2735l);
            } catch (C2661c e) {
                throw new RuntimeException(e);
            }
        }
        int iB = this.f23277a.f27147c;
        C3097c c3097c = this.b;
        c3097c.getClass();
        TreeMap<Class, AbstractC3095a> treeMap = c3097c.b;
        if (treeMap.isEmpty()) {
            string = null;
        } else {
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            StringWriter stringWriter = new StringWriter();
            xmlSerializerNewSerializer.setOutput(stringWriter);
            xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
            Iterator<Map.Entry<Class, AbstractC3095a>> it = treeMap.entrySet().iterator();
            while (it.hasNext()) {
                iB += it.next().getValue().b();
            }
            Iterator<Map.Entry<Class, AbstractC3095a>> it2 = treeMap.entrySet().iterator();
            while (it2.hasNext()) {
                AbstractC3095a value = it2.next().getValue();
                if (value.getClass() == C3492e.class || value.getClass() == C3490c.class || value.getClass() == C3493f.class) {
                    value.g(iB);
                    iB -= value.b();
                }
            }
            Iterator<Map.Entry<Class, AbstractC3095a>> it3 = treeMap.entrySet().iterator();
            while (it3.hasNext()) {
                it3.next().getValue().e(xmlSerializerNewSerializer);
            }
            xmlSerializerNewSerializer.endDocument();
            string = stringWriter.toString();
        }
        if (string != null && !string.isEmpty()) {
            c2735l.o("http://ns.xiaomi.com/photos/1.0/camera/", "XMPMeta", string);
        }
        return c2735l;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public final byte[] d(byte[] bArr) throws IOException {
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
                try {
                    if (!e(byteArrayInputStream, byteArrayOutputStream)) {
                        Log.w("MiPropXmp", "writeToBuffer error return origin jpeg");
                        byteArrayOutputStream.close();
                        byteArrayInputStream.close();
                        return bArr;
                    }
                    Log.d("MiPropXmp", "writeToBuffer success");
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    byteArrayInputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            Log.e("MiPropXmp", "writeToBuffer(byte[] originJpeg, Boolean needCrop) error", e);
            throw e;
        }
    }

    public final boolean e(ByteArrayInputStream byteArrayInputStream, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        C2347b c2347b;
        C2960b c2960bD;
        boolean z4 = false;
        if (!(this.f23277a.e || this.b.f27155c)) {
            Log.d("MiPropXmp", "xmp is invalide reture origin jpeg");
            return false;
        }
        C2838a c2838a = new C2838a();
        int iAvailable = byteArrayInputStream.available();
        InterfaceC2892e c3002e = null;
        if (c2838a.d == null) {
            Charset charset = C2346a.f22044a;
            try {
                c2347b = new C2347b(byteArrayInputStream);
                int i10 = c2347b.d;
                if (i10 != 4) {
                    InterfaceC2691b interfaceC2691b = C2346a.e;
                    if (interfaceC2691b != null && (c2960bD = interfaceC2691b.d(i10)) != null) {
                        c2347b.f22097i = c2960bD;
                        z4 = true;
                    }
                    if (z4) {
                        c2347b.f22097i.a(byteArrayInputStream);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
                c2347b = null;
            }
            c2838a.d = c2347b;
        }
        C2347b exifInterface = c2838a.d;
        l.f(exifInterface, "exifInterface");
        int i11 = exifInterface.d;
        if (i11 == 4) {
            c3002e = new C3002e(iAvailable, byteArrayInputStream, exifInterface);
        } else if (i11 == 12) {
            c3002e = new C2959a(exifInterface);
        }
        c2838a.f23278c = c3002e;
        C2888a c2888aD = c3002e.d();
        C3096b c3096b = c2888aD.f23831a;
        if (c3096b != null) {
            c2838a.f23277a = c3096b;
        }
        C3097c c3097c = c2888aD.b;
        if (c3097c != null) {
            c2838a.b = c3097c;
        }
        InterfaceC2892e interfaceC2892e = c2838a.f23278c;
        Iterator<Map.Entry<Class, AbstractC3095a>> it = this.b.b.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().d();
        }
        this.f23277a.f27146a = interfaceC2892e.c();
        C3097c c3097c2 = this.b;
        InterfaceC2890c interfaceC2890cA = interfaceC2892e.a();
        c3097c2.f27154a = interfaceC2890cA;
        Iterator<Map.Entry<Class, AbstractC3095a>> it2 = c3097c2.b.entrySet().iterator();
        while (it2.hasNext()) {
            it2.next().getValue().f(interfaceC2890cA);
        }
        if (this.d == null) {
            this.d = c2838a.d;
        }
        interfaceC2892e.b(this, byteArrayOutputStream);
        InterfaceC2892e interfaceC2892e2 = c2838a.f23278c;
        if (interfaceC2892e2 != null) {
            interfaceC2892e2.release();
        }
        return true;
    }
}

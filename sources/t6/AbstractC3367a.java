package t6;

import Eg.E0;
import android.util.Log;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import l6.InterfaceC2890c;
import o6.AbstractC3095a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;
import q6.C3184a;

/* JADX INFO: renamed from: t6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3367a extends AbstractC3095a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f28522a;
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28523c;
    public int d;
    public final File e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3184a f28524f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC2890c f28525g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC3367a(String str) {
        this.f28524f = new C3184a("DepthMainYuvData");
        if (str == null || str.isEmpty()) {
            Log.d(j(), "setFileName fileName is null or empty");
            return;
        }
        File file = new File(String.format(i(), str));
        if (file.exists()) {
            this.f28523c = E0.i(file, 0);
            this.d = E0.i(file, 4);
            this.b = file.length() - 8;
            this.e = file;
        }
        String strJ = j();
        StringBuilder sb2 = new StringBuilder("file info width = ");
        sb2.append(this.f28523c);
        sb2.append(", height = ");
        sb2.append(this.d);
        sb2.append(", sub length =");
        androidx.appcompat.widget.a.j(this.b, strJ, sb2);
    }

    @Override // o6.AbstractC3095a
    public final void a(XmlPullParser xmlPullParser) {
        try {
            this.f28522a = Long.parseLong(xmlPullParser.getAttributeValue(null, "offset"));
            this.b = Long.parseLong(xmlPullParser.getAttributeValue(null, SessionDescription.ATTR_LENGTH));
            this.f28523c = Integer.parseInt(xmlPullParser.getAttributeValue(null, "width"));
            this.d = Integer.parseInt(xmlPullParser.getAttributeValue(null, "height"));
        } catch (Exception unused) {
            Log.e("DepthMainYuvData", "extractFromXmp error");
        }
    }

    @Override // o6.AbstractC3095a
    public final int b() {
        return (int) this.b;
    }

    @Override // o6.AbstractC3095a
    public final InterfaceC2890c c() {
        return this.f28525g;
    }

    @Override // o6.AbstractC3095a
    public final void d() {
        this.f28524f.e = null;
    }

    @Override // o6.AbstractC3095a
    public final void e(XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, k());
        xmlSerializer.attribute(null, "offset", String.valueOf(this.f28522a));
        xmlSerializer.attribute(null, SessionDescription.ATTR_LENGTH, String.valueOf(this.b));
        xmlSerializer.attribute(null, "width", String.valueOf(this.f28523c));
        xmlSerializer.attribute(null, "height", String.valueOf(this.d));
        xmlSerializer.endTag(null, k());
    }

    @Override // o6.AbstractC3095a
    public final void f(InterfaceC2890c interfaceC2890c) {
        this.f28525g = interfaceC2890c;
    }

    @Override // o6.AbstractC3095a
    public final void g(int i10) {
        this.f28522a = i10;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    @Override // o6.AbstractC3095a
    public final void h(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        File file;
        if (((int) this.b) <= 0 || (file = this.e) == null) {
            return;
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[1024];
                long j10 = 8;
                if (j10 == fileInputStream.skip(j10)) {
                    while (true) {
                        int i10 = fileInputStream.read(bArr);
                        if (i10 < 0) {
                            break;
                        } else {
                            byteArrayOutputStream.write(bArr, 0, i10);
                        }
                    }
                }
                fileInputStream.close();
            } finally {
            }
        } catch (IOException e) {
            Log.w("FileUtil", e);
        }
        this.e.delete();
    }

    public abstract String i();

    public abstract String j();

    public abstract String k();

    public AbstractC3367a(XmlPullParser xmlPullParser, InterfaceC2890c interfaceC2890c) {
        super(xmlPullParser);
        this.f28524f = new C3184a("DepthMainYuvData");
        this.f28525g = interfaceC2890c;
    }
}

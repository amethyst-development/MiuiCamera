package v6;

import A.N;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.IOException;
import l6.C2889b;
import l6.InterfaceC2890c;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;
import q6.C3184a;

/* JADX INFO: renamed from: v6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3490c extends AbstractC3488a {
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29093c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29094f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29095g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f29096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3184a f29097i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3490c() {
        this.f29097i = new C3184a(l());
    }

    @Override // o6.AbstractC3095a
    public final void a(XmlPullParser xmlPullParser) {
        this.b = Long.parseLong(xmlPullParser.getAttributeValue(null, "offset"));
        this.f29093c = Integer.parseInt(xmlPullParser.getAttributeValue(null, SessionDescription.ATTR_LENGTH));
        this.f29094f = Integer.parseInt(xmlPullParser.getAttributeValue(null, "paddingx"));
        this.f29095g = Integer.parseInt(xmlPullParser.getAttributeValue(null, "paddingy"));
        this.d = Integer.parseInt(xmlPullParser.getAttributeValue(null, "width"));
        this.e = Integer.parseInt(xmlPullParser.getAttributeValue(null, "height"));
        this.f29096h = Boolean.parseBoolean(xmlPullParser.getAttributeValue(null, "isLTR"));
    }

    @Override // o6.AbstractC3095a
    public final int b() {
        return this.f29093c;
    }

    @Override // o6.AbstractC3095a
    public final void e(XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, l());
        xmlSerializer.attribute(null, "offset", String.valueOf(this.b));
        xmlSerializer.attribute(null, SessionDescription.ATTR_LENGTH, String.valueOf(this.f29093c));
        xmlSerializer.attribute(null, "width", String.valueOf(this.d));
        xmlSerializer.attribute(null, "height", String.valueOf(this.e));
        xmlSerializer.attribute(null, "paddingx", String.valueOf(this.f29094f));
        xmlSerializer.attribute(null, "paddingy", String.valueOf(this.f29095g));
        xmlSerializer.attribute(null, "isLTR", String.valueOf(this.f29096h));
        xmlSerializer.endTag(null, l());
    }

    @Override // o6.AbstractC3095a
    public final void g(int i10) {
        this.b = i10;
    }

    @Override // v6.AbstractC3489b
    public String j() {
        return "lenswatermark";
    }

    @Override // v6.AbstractC3488a
    @NonNull
    public final C3184a k() {
        return this.f29097i;
    }

    public String l() {
        return "lenswatermark";
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("LensWaterData{offset=");
        sb2.append(this.b);
        sb2.append(", length=");
        sb2.append(this.f29093c);
        sb2.append(", width=");
        sb2.append(this.d);
        sb2.append(", height=");
        sb2.append(this.e);
        sb2.append(", paddingX=");
        sb2.append(this.f29094f);
        sb2.append(", paddingY=");
        sb2.append(this.f29095g);
        sb2.append(", isLTR=");
        sb2.append(this.f29096h);
        sb2.append(", dataLength=");
        return N.h(sb2, this.f29093c, '}');
    }

    public C3490c(XmlPullParser xmlPullParser, InterfaceC2890c interfaceC2890c) {
        super(xmlPullParser, interfaceC2890c);
        C3184a c3184a = new C3184a(l());
        this.f29097i = c3184a;
        c3184a.b = this.f29093c;
        c3184a.f27625c = (int) this.b;
        c3184a.e = new C2889b(c3184a.f(), this.f29092a);
    }
}

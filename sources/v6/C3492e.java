package v6;

import androidx.annotation.NonNull;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.IOException;
import l6.C2889b;
import l6.InterfaceC2890c;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;
import q6.C3184a;

/* JADX INFO: renamed from: v6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3492e extends AbstractC3488a {
    public long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29105c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29106f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29107g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C3184a f29109i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3492e() {
        this.f29109i = new C3184a("subimage");
    }

    @Override // o6.AbstractC3095a
    public final void a(XmlPullParser xmlPullParser) {
        this.b = Long.parseLong(xmlPullParser.getAttributeValue(null, "offset"));
        this.f29105c = Integer.parseInt(xmlPullParser.getAttributeValue(null, SessionDescription.ATTR_LENGTH));
        this.f29106f = Integer.parseInt(xmlPullParser.getAttributeValue(null, "paddingx"));
        this.f29107g = Integer.parseInt(xmlPullParser.getAttributeValue(null, "paddingy"));
        this.d = Integer.parseInt(xmlPullParser.getAttributeValue(null, "width"));
        this.e = Integer.parseInt(xmlPullParser.getAttributeValue(null, "height"));
        this.f29108h = Integer.parseInt(xmlPullParser.getAttributeValue(null, "rotation"));
    }

    @Override // o6.AbstractC3095a
    public final int b() {
        int i10 = this.f29105c;
        return i10 > 0 ? i10 : this.f29109i.b;
    }

    @Override // o6.AbstractC3095a
    public final void e(XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, "subimage");
        xmlSerializer.attribute(null, "offset", String.valueOf(this.b));
        xmlSerializer.attribute(null, SessionDescription.ATTR_LENGTH, String.valueOf(this.f29105c));
        xmlSerializer.attribute(null, "width", String.valueOf(this.d));
        xmlSerializer.attribute(null, "height", String.valueOf(this.e));
        xmlSerializer.attribute(null, "paddingx", String.valueOf(this.f29106f));
        xmlSerializer.attribute(null, "paddingy", String.valueOf(this.f29107g));
        xmlSerializer.attribute(null, "rotation", String.valueOf(this.f29108h));
        xmlSerializer.endTag(null, "subimage");
    }

    @Override // o6.AbstractC3095a
    public final void g(int i10) {
        this.b = i10;
        this.f29109i.f27625c = i10;
    }

    @Override // v6.AbstractC3489b
    public final String j() {
        return "subimage";
    }

    @Override // v6.AbstractC3488a
    @NonNull
    public final C3184a k() {
        return this.f29109i;
    }

    public final String toString() {
        return "SubImageData{offset=" + this.b + ", length=" + this.f29105c + ", width=" + this.d + ", height=" + this.e + ", paddingX=" + this.f29106f + ", paddingY=" + this.f29107g + ", rotation=" + this.f29108h + ", dataLength=" + b() + '}';
    }

    public C3492e(XmlPullParser xmlPullParser, InterfaceC2890c interfaceC2890c) {
        super(xmlPullParser, interfaceC2890c);
        C3184a c3184a = new C3184a("subimage");
        this.f29109i = c3184a;
        c3184a.b = this.f29105c;
        c3184a.f27625c = (int) this.b;
        c3184a.e = new C2889b(c3184a.f(), this.f29092a);
    }
}

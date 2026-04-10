package v6;

import A.N;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import l6.InterfaceC2890c;
import o6.AbstractC3095a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: renamed from: v6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C3491d extends AbstractC3095a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29098a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f29099c;
    public int d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f29100f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29101g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29102h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f29103i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f29104j;

    @Override // o6.AbstractC3095a
    public final void a(XmlPullParser xmlPullParser) {
        this.f29098a = Integer.parseInt(xmlPullParser.getAttributeValue(null, "type"));
        this.b = Integer.parseInt(xmlPullParser.getAttributeValue(null, "offset"));
        this.f29099c = Integer.parseInt(xmlPullParser.getAttributeValue(null, SessionDescription.ATTR_LENGTH));
        this.f29100f = Integer.parseInt(xmlPullParser.getAttributeValue(null, "paddingx"));
        this.f29101g = Integer.parseInt(xmlPullParser.getAttributeValue(null, "paddingy"));
        this.d = Integer.parseInt(xmlPullParser.getAttributeValue(null, "width"));
        this.e = Integer.parseInt(xmlPullParser.getAttributeValue(null, "height"));
        this.f29102h = Integer.parseInt(xmlPullParser.getAttributeValue(null, "location_enabled"));
        this.f29103i = Integer.parseInt(xmlPullParser.getAttributeValue(null, "time_enabled"));
        String attributeValue = xmlPullParser.getAttributeValue(null, "dark");
        if (attributeValue == null || attributeValue.isEmpty()) {
            return;
        }
        this.f29104j = Integer.parseInt(attributeValue);
    }

    @Override // o6.AbstractC3095a
    public final int b() {
        return this.f29099c;
    }

    @Override // o6.AbstractC3095a
    public final InterfaceC2890c c() {
        return null;
    }

    @Override // o6.AbstractC3095a
    public final void d() {
    }

    @Override // o6.AbstractC3095a
    public void e(XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, "madrid_image");
        xmlSerializer.attribute(null, "type", String.valueOf(this.f29098a));
        xmlSerializer.attribute(null, "offset", String.valueOf(this.b));
        xmlSerializer.attribute(null, SessionDescription.ATTR_LENGTH, String.valueOf(this.f29099c));
        xmlSerializer.attribute(null, "width", String.valueOf(this.d));
        xmlSerializer.attribute(null, "height", String.valueOf(this.e));
        xmlSerializer.attribute(null, "paddingx", String.valueOf(this.f29100f));
        xmlSerializer.attribute(null, "paddingy", String.valueOf(this.f29101g));
        xmlSerializer.attribute(null, "location_enabled", String.valueOf(this.f29102h));
        xmlSerializer.attribute(null, "time_enabled", String.valueOf(this.f29103i));
        xmlSerializer.attribute(null, "dark", String.valueOf(this.f29104j));
        xmlSerializer.endTag(null, "madrid_image");
    }

    @Override // o6.AbstractC3095a
    public final void f(InterfaceC2890c interfaceC2890c) {
    }

    @Override // o6.AbstractC3095a
    public final void g(int i10) {
    }

    @Override // o6.AbstractC3095a
    public final void h(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MadridWaterData{type=");
        sb2.append(this.f29098a);
        sb2.append(", offset=");
        sb2.append(this.b);
        sb2.append(", length=");
        sb2.append(this.f29099c);
        sb2.append(", width=");
        sb2.append(this.d);
        sb2.append(", height=");
        sb2.append(this.e);
        sb2.append(", paddingX=");
        sb2.append(this.f29100f);
        sb2.append(", paddingY=");
        sb2.append(this.f29101g);
        sb2.append(", locationEnable=");
        sb2.append(this.f29102h);
        sb2.append(", timeEnabled=");
        sb2.append(this.f29103i);
        sb2.append(", dark=");
        return N.h(sb2, this.f29104j, '}');
    }
}

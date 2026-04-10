package s6;

import A.N;
import com.xiaomi.onetrack.util.ab;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;
import q6.C3184a;
import v6.AbstractC3489b;

/* JADX INFO: renamed from: s6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3318a extends AbstractC3489b {
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f28277c;
    public int d;
    public String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f28278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f28279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f28280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f28281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f28282j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f28283k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f28284l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f28285m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f28286n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f28287o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String[] f28288p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f28289q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f28290r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C3184a f28291s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public C3184a f28292t;

    @Override // o6.AbstractC3095a
    public final void a(XmlPullParser xmlPullParser) {
        this.b = xmlPullParser.getAttributeValue(null, "version");
        this.f28277c = xmlPullParser.getAttributeValue(null, "focuspoint");
        this.d = Integer.parseInt(xmlPullParser.getAttributeValue(null, "blurlevel"));
        this.e = xmlPullParser.getAttributeValue(null, "depthsize");
        this.f28278f = Integer.parseInt(xmlPullParser.getAttributeValue(null, "shinethreshold"));
        this.f28279g = Integer.parseInt(xmlPullParser.getAttributeValue(null, "shinelevel"));
        this.f28289q = Integer.parseInt(xmlPullParser.getAttributeValue(null, "rawlength"));
        this.f28290r = Integer.parseInt(xmlPullParser.getAttributeValue(null, "depthlength"));
        this.f28280h = Boolean.parseBoolean(xmlPullParser.getAttributeValue(null, "mimovie"));
        this.f28281i = Integer.parseInt(xmlPullParser.getAttributeValue(null, "depthOrientation"));
        this.f28282j = Integer.parseInt(xmlPullParser.getAttributeValue(null, "vendor"));
        this.f28283k = Integer.parseInt(xmlPullParser.getAttributeValue(null, "portraitLightingVersion"));
        this.f28284l = Integer.parseInt(xmlPullParser.getAttributeValue(null, "cameraPreferredMode"));
        this.f28287o = Integer.parseInt(xmlPullParser.getAttributeValue(null, "bokehMappingVersion"));
        this.f28285m = xmlPullParser.getAttributeValue(null, "productName");
        this.f28286n = xmlPullParser.getAttributeValue(null, "lensMode");
        String attributeValue = xmlPullParser.getAttributeValue(null, "aperturesList");
        if (attributeValue == null) {
            this.f28288p = new String[0];
        } else {
            this.f28288p = attributeValue.replace("[", "").replace("]", "").split(ab.b);
        }
    }

    @Override // o6.AbstractC3095a
    public final int b() {
        return this.f28289q + this.f28290r;
    }

    @Override // o6.AbstractC3095a
    public final void d() {
        this.f28291s.e = null;
        this.f28292t.e = null;
    }

    @Override // o6.AbstractC3095a
    public final void e(XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, "depthmap");
        String str = this.b;
        if (str != null) {
            xmlSerializer.attribute(null, "version", str);
        }
        xmlSerializer.attribute(null, "focuspoint", this.f28277c);
        xmlSerializer.attribute(null, "blurlevel", String.valueOf(this.d));
        xmlSerializer.attribute(null, "depthsize", this.e);
        xmlSerializer.attribute(null, "shinethreshold", String.valueOf(this.f28278f));
        xmlSerializer.attribute(null, "shinelevel", String.valueOf(this.f28279g));
        xmlSerializer.attribute(null, "rawlength", String.valueOf(this.f28289q));
        xmlSerializer.attribute(null, "depthlength", String.valueOf(this.f28290r));
        xmlSerializer.attribute(null, "mimovie", String.valueOf(this.f28280h));
        xmlSerializer.attribute(null, "depthOrientation", String.valueOf(this.f28281i));
        xmlSerializer.attribute(null, "vendor", String.valueOf(this.f28282j));
        xmlSerializer.attribute(null, "portraitLightingVersion", String.valueOf(this.f28283k));
        xmlSerializer.attribute(null, "cameraPreferredMode", String.valueOf(this.f28284l));
        xmlSerializer.attribute(null, "bokehMappingVersion", String.valueOf(this.f28287o));
        xmlSerializer.attribute(null, "productName", this.f28285m);
        xmlSerializer.attribute(null, "lensMode", this.f28286n);
        xmlSerializer.attribute(null, "aperturesList", Arrays.toString(this.f28288p));
        xmlSerializer.endTag(null, "depthmap");
    }

    @Override // o6.AbstractC3095a
    public final void g(int i10) {
    }

    @Override // o6.AbstractC3095a
    public final void h(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        i(this.f28291s, byteArrayOutputStream);
        i(this.f28292t, byteArrayOutputStream);
    }

    @Override // v6.AbstractC3489b
    public final String j() {
        return "depthmap";
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DepthMapData{version='");
        sb2.append(this.b);
        sb2.append("', focuspoint='");
        sb2.append(this.f28277c);
        sb2.append("', blurlevel=");
        sb2.append(this.d);
        sb2.append(", depthsize='");
        sb2.append(this.e);
        sb2.append("', shinethreshold=");
        sb2.append(this.f28278f);
        sb2.append(", shinelevel=");
        sb2.append(this.f28279g);
        sb2.append(", mimovie=");
        sb2.append(this.f28280h);
        sb2.append(", depthOrientation=");
        sb2.append(this.f28281i);
        sb2.append(", vendor=");
        sb2.append(this.f28282j);
        sb2.append(", portraitLightingVersion=");
        sb2.append(this.f28283k);
        sb2.append(", cameraPreferredMode=");
        sb2.append(this.f28284l);
        sb2.append(", productName='");
        sb2.append(this.f28285m);
        sb2.append("', bokehMappingVersion=");
        sb2.append(this.f28287o);
        sb2.append("，rawDataLength=");
        sb2.append(this.f28289q);
        sb2.append(", depthDataLength=");
        return N.h(sb2, this.f28290r, '}');
    }
}

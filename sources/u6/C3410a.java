package u6;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.xiaomi.onetrack.util.ab;
import java.io.IOException;
import java.util.Arrays;
import l6.C2889b;
import l6.InterfaceC2890c;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;
import q6.C3184a;
import v6.AbstractC3488a;

/* JADX INFO: renamed from: u6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3410a extends AbstractC3488a {
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f28762c;
    public float[] d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f28763f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3184a f28764g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C3410a() {
        this.f28764g = new C3184a("docPhoto");
    }

    @Override // o6.AbstractC3095a
    public final void a(XmlPullParser xmlPullParser) {
        float[] fArr;
        this.b = xmlPullParser.getAttributeValue(null, "version");
        this.f28762c = xmlPullParser.getAttributeValue(null, "enhanceType");
        String attributeValue = xmlPullParser.getAttributeValue(null, "cropPoints");
        if (TextUtils.isEmpty(attributeValue)) {
            fArr = null;
        } else {
            try {
                String[] strArrSplit = attributeValue.split(ab.b);
                fArr = new float[strArrSplit.length];
                for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                    fArr[i10] = Float.parseFloat(strArrSplit[i10]);
                }
            } catch (NumberFormatException unused) {
                Log.e("docPhoto", "convertToPoints error " + attributeValue);
                fArr = null;
            }
        }
        this.d = fArr;
        String attributeValue2 = xmlPullParser.getAttributeValue(null, "rawLength");
        if (attributeValue2 != null) {
            this.e = Long.parseLong(attributeValue2);
        }
        this.f28763f = xmlPullParser.getAttributeValue(null, "privacyWatermark");
    }

    @Override // o6.AbstractC3095a
    public final int b() {
        return (int) this.e;
    }

    @Override // o6.AbstractC3095a
    public final void e(XmlSerializer xmlSerializer) throws IOException {
        String string;
        xmlSerializer.startTag(null, "docPhoto");
        xmlSerializer.attribute(null, "version", String.valueOf(1));
        xmlSerializer.attribute(null, "enhanceType", this.f28762c);
        float[] fArr = this.d;
        if (fArr == null || fArr.length != 8) {
            string = null;
        } else {
            StringBuilder sb2 = new StringBuilder();
            for (float f10 : fArr) {
                sb2.append(f10);
                sb2.append(ab.b);
            }
            sb2.deleteCharAt(sb2.length() - 1);
            string = sb2.toString();
        }
        xmlSerializer.attribute(null, "cropPoints", string);
        xmlSerializer.attribute(null, "rawLength", String.valueOf(this.e));
        xmlSerializer.attribute(null, "privacyWatermark", this.f28763f);
        xmlSerializer.endTag(null, "docPhoto");
    }

    @Override // o6.AbstractC3095a
    public final void g(int i10) {
    }

    @Override // v6.AbstractC3489b
    public final String j() {
        return "docPhoto";
    }

    @Override // v6.AbstractC3488a
    @NonNull
    public final C3184a k() {
        return this.f28764g;
    }

    public final String toString() {
        return "DocPhotoData{version='" + this.b + "', enhanceType='" + this.f28762c + "', points=" + Arrays.toString(this.d) + ", rawLength=" + this.e + ", privacyWatermark='" + this.f28763f + "', bitmapData=" + this.f28764g + '}';
    }

    public C3410a(XmlPullParser xmlPullParser, InterfaceC2890c interfaceC2890c) {
        super(xmlPullParser, interfaceC2890c);
        C3184a c3184a = new C3184a("docPhoto");
        this.f28764g = c3184a;
        int i10 = (int) this.e;
        c3184a.b = i10;
        c3184a.f27625c = i10;
        c3184a.e = new C2889b(c3184a.f(), this.f29092a);
    }
}

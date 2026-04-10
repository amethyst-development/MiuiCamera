package v6;

import A.N;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.IOException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: renamed from: v6.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3494g extends C3491d {
    @Override // v6.C3491d, o6.AbstractC3095a
    public final void e(XmlSerializer xmlSerializer) throws IOException {
        xmlSerializer.startTag(null, "video_madrid_image");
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
        xmlSerializer.endTag(null, "video_madrid_image");
    }

    @Override // v6.C3491d
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VideoMadridWaterData{type=");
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

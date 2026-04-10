package v6;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.l;
import l6.InterfaceC2890c;
import org.xmlpull.v1.XmlPullParser;
import q6.C3184a;

/* JADX INFO: renamed from: v6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3488a extends AbstractC3489b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC3488a(XmlPullParser xmlPullParser, InterfaceC2890c decoderPlugin) {
        super(xmlPullParser, decoderPlugin);
        l.f(decoderPlugin, "decoderPlugin");
    }

    @Override // o6.AbstractC3095a
    public final void d() {
        k().e = null;
    }

    @Override // o6.AbstractC3095a
    public final void h(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        i(k(), byteArrayOutputStream);
    }

    public abstract C3184a k();
}

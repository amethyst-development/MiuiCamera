package o6;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import l6.InterfaceC2890c;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: renamed from: o6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3095a {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC3095a() {
    }

    public abstract void a(XmlPullParser xmlPullParser);

    public abstract int b();

    public abstract InterfaceC2890c c();

    public abstract void d();

    public abstract void e(XmlSerializer xmlSerializer) throws IOException;

    public abstract void f(InterfaceC2890c interfaceC2890c);

    public abstract void g(int i10);

    public abstract void h(ByteArrayOutputStream byteArrayOutputStream) throws IOException;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AbstractC3095a(XmlPullParser xmlPullParser) {
        a(xmlPullParser);
    }
}

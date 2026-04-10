package v6;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import l6.InterfaceC2890c;
import l6.InterfaceC2891d;
import o6.AbstractC3095a;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: renamed from: v6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3489b extends AbstractC3095a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC2890c f29092a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC3489b() {
        this.f29092a = null;
    }

    @Override // o6.AbstractC3095a
    public final InterfaceC2890c c() {
        return this.f29092a;
    }

    @Override // o6.AbstractC3095a
    public final void f(InterfaceC2890c interfaceC2890c) {
        this.f29092a = interfaceC2890c;
    }

    public final void i(InterfaceC2891d interfaceC2891d, ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        InterfaceC2890c interfaceC2890c = this.f29092a;
        if (interfaceC2890c != null) {
            if (interfaceC2890c.c(interfaceC2891d, byteArrayOutputStream)) {
                Log.d(j(), "do encodeBuffer " + interfaceC2891d.hashCode());
                return;
            }
            Log.e(j(), "do encodeBuffer error" + interfaceC2891d.hashCode());
        }
    }

    public abstract String j();

    public AbstractC3489b(XmlPullParser xmlPullParser, InterfaceC2890c interfaceC2890c) {
        super(xmlPullParser);
        this.f29092a = interfaceC2890c;
    }
}

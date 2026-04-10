package r6;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.l;
import l6.C2889b;
import l6.InterfaceC2890c;
import o6.AbstractC3095a;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;
import q6.C3184a;
import s6.C3318a;
import t6.b;
import t6.c;
import t6.d;

/* JADX INFO: renamed from: r6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3227a extends AbstractC3095a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3318a f27867a;
    public b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public d f27868c;
    public c d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public InterfaceC2890c f27869f = null;

    @Override // o6.AbstractC3095a
    public final void a(XmlPullParser xmlPullParser) {
        InterfaceC2890c decoderPlugin = this.f27869f;
        l.f(decoderPlugin, "decoderPlugin");
        C3318a c3318a = new C3318a(xmlPullParser, decoderPlugin);
        c3318a.f28288p = new String[0];
        C3184a c3184a = new C3184a("depthmap_raw");
        c3318a.f28291s = c3184a;
        C3184a c3184a2 = new C3184a("depthmap_depth");
        c3318a.f28292t = c3184a2;
        int i10 = c3318a.f28289q;
        c3184a.b = i10;
        int i11 = c3318a.f28290r;
        c3184a2.b = i11;
        c3184a2.f27625c = i11;
        c3184a.f27625c = i11 + i10;
        c3184a.e = new C2889b(c3184a.f(), c3318a.f29092a);
        c3184a2.e = new C2889b(c3184a2.f(), c3318a.f29092a);
        this.f27867a = c3318a;
        this.b = new b(xmlPullParser, this.f27869f);
        this.f27868c = new d(xmlPullParser, this.f27869f);
        this.d = new c(xmlPullParser, this.f27869f);
    }

    @Override // o6.AbstractC3095a
    public final int b() {
        return this.f27867a.b() + ((int) this.b.b) + ((int) this.f27868c.b) + ((int) this.d.b);
    }

    @Override // o6.AbstractC3095a
    public final InterfaceC2890c c() {
        return this.f27869f;
    }

    @Override // o6.AbstractC3095a
    public final void d() {
    }

    @Override // o6.AbstractC3095a
    public final void e(XmlSerializer xmlSerializer) throws IOException {
        this.f27867a.e(xmlSerializer);
        if (((int) this.d.b) > 0) {
            long j10 = this.e;
            int iB = this.f27867a.b();
            c cVar = this.d;
            this.e = j10 + ((long) (iB + ((int) cVar.b)));
            cVar.f28522a = (int) r0;
            cVar.e(xmlSerializer);
        }
        int i10 = (int) this.b.b;
        d dVar = this.f27868c;
        int i11 = (int) dVar.b;
        if (i10 + i11 + ((int) this.d.b) > 0) {
            this.e = this.e + ((long) i11);
            dVar.f28522a = (int) r3;
            dVar.e(xmlSerializer);
            this.e = this.e + ((long) ((int) this.d.b));
            b bVar = this.b;
            bVar.f28522a = (int) r0;
            bVar.e(xmlSerializer);
        }
    }

    @Override // o6.AbstractC3095a
    public final void f(InterfaceC2890c interfaceC2890c) {
        this.f27869f = interfaceC2890c;
        C3318a c3318a = this.f27867a;
        if (c3318a != null) {
            c3318a.f29092a = interfaceC2890c;
        }
    }

    @Override // o6.AbstractC3095a
    public final void g(int i10) {
        this.e = i10;
    }

    @Override // o6.AbstractC3095a
    public final void h(ByteArrayOutputStream byteArrayOutputStream) throws IOException {
        this.b.h(byteArrayOutputStream);
        this.f27868c.h(byteArrayOutputStream);
        this.d.h(byteArrayOutputStream);
        this.f27867a.h(byteArrayOutputStream);
    }

    public final String toString() {
        return this.f27867a.toString();
    }
}

package f;

import androidx.annotation.Nullable;
import com.hannto.laser.HanntoError;
import g.C2616b;
import g.C2617c;
import m7.AbstractC2963c;
import m7.C2965e;

/* JADX INFO: renamed from: f.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2287b extends AbstractC2963c<Boolean> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f21734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f21735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f21736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final I.b f21737j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    public final Pe.a f21738k;

    public C2287b(String str, int i10, I.b bVar, Pe.a aVar, @Nullable f fVar) {
        super(fVar);
        this.f21734g = new Object();
        this.f21738k = aVar;
        this.f21737j = bVar;
        this.f21735h = str;
        this.f21736i = i10;
    }

    /* JADX DEBUG: Return type fixed from 'm7.e' to match base method */
    @Override // m7.AbstractC2963c
    public final C2965e<Boolean> a(C2616b c2616b) {
        try {
            byte[] bArr = c2616b.f22193a;
            return (bArr != null && bArr.length == 1 && bArr[0] == 1) ? new C2965e<>(Boolean.TRUE) : new C2965e<>(new HanntoError("send file data error"));
        } catch (Exception e) {
            e.printStackTrace();
            return new C2965e<>((HanntoError) new C2617c(e));
        }
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // m7.AbstractC2963c
    public final void b(Boolean bool) {
        Pe.a aVar;
        synchronized (this.f21734g) {
            aVar = this.f21738k;
        }
        if (aVar != null) {
            aVar.getClass();
            ((I.b) aVar.f7934a).onFinished(true, null);
        }
    }
}

package n6;

import We.s;
import f8.C2347b;
import java.io.IOException;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: renamed from: n6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2999b extends Lambda implements l<C2347b.C0301b, s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C<byte[]> f26666a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2999b(C<byte[]> c6) {
        super(1);
        this.f26666a = c6;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: f8.b$b */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, byte[]] */
    @Override // lf.l
    public final s invoke(C2347b.C0301b c0301b) throws IOException {
        C2347b.C0301b inputStream = c0301b;
        kotlin.jvm.internal.l.f(inputStream, "inputStream");
        ?? r02 = new byte[inputStream.f22115a.available()];
        this.f26666a.f23410a = r02;
        inputStream.read(r02);
        return s.f9920a;
    }
}

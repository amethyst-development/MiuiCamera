package n6;

import We.s;
import f8.C2347b;
import java.io.IOException;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: renamed from: n6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3001d extends Lambda implements l<C2347b.C0301b, s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26669a;
    public final /* synthetic */ byte[] b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3001d(int i10, byte[] bArr) {
        super(1);
        this.f26669a = i10;
        this.b = bArr;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final s invoke(C2347b.C0301b c0301b) throws IOException {
        C2347b.C0301b inputStream = c0301b;
        kotlin.jvm.internal.l.f(inputStream, "inputStream");
        inputStream.a(this.f26669a);
        inputStream.readFully(this.b);
        return s.f9920a;
    }
}

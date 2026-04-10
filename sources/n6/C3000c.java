package n6;

import We.s;
import f8.C2347b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.Lambda;
import lf.l;

/* JADX INFO: renamed from: n6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3000c extends Lambda implements l<C2347b.C0301b, s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26667a;
    public final /* synthetic */ C2998a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ByteArrayOutputStream f26668c;
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3000c(int i10, C2998a c2998a, ByteArrayOutputStream byteArrayOutputStream, int i11) {
        super(1);
        this.f26667a = i10;
        this.b = c2998a;
        this.f26668c = byteArrayOutputStream;
        this.d = i11;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final s invoke(C2347b.C0301b c0301b) throws IOException {
        C2347b.C0301b inputStream = c0301b;
        kotlin.jvm.internal.l.f(inputStream, "inputStream");
        inputStream.a(this.f26667a);
        this.b.getClass();
        ByteArrayOutputStream byteArrayOutputStream = this.f26668c;
        int i10 = this.d;
        if (i10 < 0) {
            throw new IOException("readBuffer error length < 0");
        }
        byte[] bArr = new byte[4096];
        while (i10 > 0) {
            int i11 = inputStream.read(bArr, 0, (int) Math.min(i10, 4096));
            if (i11 < 0) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i11);
            i10 -= i11;
        }
        return s.f9920a;
    }
}

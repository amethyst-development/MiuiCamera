package C6;

import I6.n;
import java.io.IOException;
import java.io.Writer;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends Writer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f1689a;

    public i(I6.a aVar) {
        this.f1689a = new n(aVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Writer, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) throws IOException {
        append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Writer
    public final void write(char[] cArr) {
        this.f1689a.b(cArr, 0, cArr.length);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.io.Writer, java.lang.Appendable
    public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i10, int i11) throws IOException {
        append(charSequence, i10, i11);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.io.Writer
    public final void write(char[] cArr, int i10, int i11) {
        this.f1689a.b(cArr, i10, i11);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(char c6) {
        write(c6);
        return this;
    }

    @Override // java.io.Writer
    public final void write(String str) {
        this.f1689a.a(0, str.length(), str);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Appendable append(char c6) throws IOException {
        write(c6);
        return this;
    }

    @Override // java.io.Writer
    public final void write(String str, int i10, int i11) {
        this.f1689a.a(i10, i11, str);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence) {
        String string = charSequence.toString();
        this.f1689a.a(0, string.length(), string);
        return this;
    }

    @Override // java.io.Writer
    public final void write(int i10) {
        char c6 = (char) i10;
        n nVar = this.f1689a;
        if (nVar.f3720c >= 0) {
            nVar.p(16);
        }
        nVar.f3725j = null;
        nVar.f3726k = null;
        char[] cArr = nVar.f3723h;
        if (nVar.f3724i >= cArr.length) {
            nVar.i();
            cArr = nVar.f3723h;
        }
        int i11 = nVar.f3724i;
        nVar.f3724i = i11 + 1;
        cArr[i11] = c6;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public final Writer append(CharSequence charSequence, int i10, int i11) {
        String string = charSequence.subSequence(i10, i11).toString();
        this.f1689a.a(0, string.length(), string);
        return this;
    }
}

package Vg;

import java.util.Arrays;

/* JADX INFO: loaded from: classes6.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f9439a;
    public int b;

    public final void a(int i10, int i11) {
        int i12 = i11 + i10;
        char[] cArr = this.f9439a;
        if (cArr.length <= i12) {
            int i13 = i10 * 2;
            if (i12 < i13) {
                i12 = i13;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i12);
            kotlin.jvm.internal.l.e(cArrCopyOf, "copyOf(...)");
            this.f9439a = cArrCopyOf;
        }
    }

    public final void b() {
        b bVar = b.f9427c;
        char[] array = this.f9439a;
        bVar.getClass();
        kotlin.jvm.internal.l.f(array, "array");
        synchronized (bVar) {
            try {
                int i10 = bVar.b;
                if (array.length + i10 < a.f9426a) {
                    bVar.b = i10 + array.length;
                    bVar.f9428a.addLast(array);
                }
                We.s sVar = We.s.f9920a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void c(String text) {
        kotlin.jvm.internal.l.f(text, "text");
        int length = text.length();
        if (length == 0) {
            return;
        }
        a(this.b, length);
        text.getChars(0, text.length(), this.f9439a, this.b);
        this.b += length;
    }

    public final void d(long j10) {
        c(String.valueOf(j10));
    }

    public final String toString() {
        return new String(this.f9439a, 0, this.b);
    }
}

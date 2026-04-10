package Cg;

import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Iterator<String>, InterfaceC2980a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1790a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1791c;
    public int d;
    public int e;

    public c(String string) {
        kotlin.jvm.internal.l.f(string, "string");
        this.f1790a = string;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i10;
        int i11;
        int i12 = this.b;
        if (i12 != 0) {
            return i12 == 1;
        }
        if (this.e < 0) {
            this.b = 2;
            return false;
        }
        String str = this.f1790a;
        int length = str.length();
        int length2 = str.length();
        for (int i13 = this.f1791c; i13 < length2; i13++) {
            char cCharAt = str.charAt(i13);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i10 = (cCharAt == '\r' && (i11 = i13 + 1) < str.length() && str.charAt(i11) == '\n') ? 2 : 1;
                length = i13;
                this.b = 1;
                this.e = i10;
                this.d = length;
                return true;
            }
        }
        i10 = -1;
        this.b = 1;
        this.e = i10;
        this.d = length;
        return true;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.Iterator
    public final String next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.b = 0;
        int i10 = this.d;
        int i11 = this.f1791c;
        this.f1791c = this.e + i10;
        return this.f1790a.subSequence(i11, i10).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

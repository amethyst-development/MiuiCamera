package C6;

import java.io.Serializable;
import z6.InterfaceC3754o;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements InterfaceC3754o, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f1690c = e.b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1691a;
    public char[] b;

    public j(String str) {
        if (str == null) {
            throw new IllegalStateException("Null String illegal for SerializedString");
        }
        this.f1691a = str;
    }

    @Override // z6.InterfaceC3754o
    public final char[] a() {
        char[] cArr = this.b;
        if (cArr != null) {
            return cArr;
        }
        f1690c.getClass();
        char[] cArrA = e.a(this.f1691a);
        this.b = cArrA;
        return cArrA;
    }

    @Override // z6.InterfaceC3754o
    public final int b(char[] cArr, int i10) {
        String str = this.f1691a;
        int length = str.length();
        if (i10 + length > cArr.length) {
            return -1;
        }
        str.getChars(0, length, cArr, i10);
        return length;
    }

    @Override // z6.InterfaceC3754o
    public final int c(char[] cArr, int i10) {
        char[] cArrA = this.b;
        if (cArrA == null) {
            f1690c.getClass();
            cArrA = e.a(this.f1691a);
            this.b = cArrA;
        }
        int length = cArrA.length;
        if (i10 + length > cArr.length) {
            return -1;
        }
        System.arraycopy(cArrA, 0, cArr, i10, length);
        return length;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != j.class) {
            return false;
        }
        return this.f1691a.equals(((j) obj).f1691a);
    }

    @Override // z6.InterfaceC3754o
    public final String getValue() {
        return this.f1691a;
    }

    public final int hashCode() {
        return this.f1691a.hashCode();
    }

    public final String toString() {
        return this.f1691a;
    }
}

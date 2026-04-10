package bg;

import A.M;
import A.W;
import Eg.V;
import bg.AbstractC1378c;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: bg.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C1390o extends AbstractC1378c {
    public final byte[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f11531c = 0;

    /* JADX INFO: renamed from: bg.o$a */
    public class a implements AbstractC1378c.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f11532a = 0;
        public final int b;

        public a() {
            this.b = C1390o.this.b.length;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f11532a < this.b;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public final Byte next() {
            return Byte.valueOf(nextByte());
        }

        public final byte nextByte() {
            try {
                byte[] bArr = C1390o.this.b;
                int i10 = this.f11532a;
                this.f11532a = i10 + 1;
                return bArr[i10];
            } catch (ArrayIndexOutOfBoundsException e) {
                throw new NoSuchElementException(e.getMessage());
            }
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public C1390o(byte[] bArr) {
        this.b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1378c) || size() != ((AbstractC1378c) obj).size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        if (obj instanceof C1390o) {
            return s((C1390o) obj, 0, size());
        }
        if (obj instanceof C1394s) {
            return obj.equals(this);
        }
        String strValueOf = String.valueOf(obj.getClass());
        throw new IllegalArgumentException(W.h(new StringBuilder(strValueOf.length() + 49), "Has a new type of ByteString been created? Found ", strValueOf));
    }

    @Override // bg.AbstractC1378c
    public void f(byte[] bArr, int i10, int i11, int i12) {
        System.arraycopy(this.b, i10, bArr, i11, i12);
    }

    @Override // bg.AbstractC1378c
    public final int g() {
        return 0;
    }

    @Override // bg.AbstractC1378c
    public final boolean h() {
        return true;
    }

    public final int hashCode() {
        int iM = this.f11531c;
        if (iM == 0) {
            int size = size();
            iM = m(size, 0, size);
            if (iM == 0) {
                iM = 1;
            }
            this.f11531c = iM;
        }
        return iM;
    }

    @Override // bg.AbstractC1378c
    public final boolean i() {
        byte[] bArr = this.b;
        return V.k(bArr, 0, bArr.length) == 0;
    }

    /* JADX DEBUG: Return type fixed from 'java.util.Iterator' to match base method */
    @Override // bg.AbstractC1378c, java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new a();
    }

    @Override // bg.AbstractC1378c
    /* JADX INFO: renamed from: j */
    public AbstractC1378c.a iterator() {
        return new a();
    }

    @Override // bg.AbstractC1378c
    public final int m(int i10, int i11, int i12) {
        for (int i13 = i11; i13 < i11 + i12; i13++) {
            i10 = (i10 * 31) + this.b[i13];
        }
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
    
        if (r6[r8] > (-65)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        r8 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x004d, code lost:
    
        if (r6[r8] > (-65)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0096, code lost:
    
        if (r6[r7] > (-65)) goto L14;
     */
    @Override // bg.AbstractC1378c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int n(int i10, int i11, int i12) {
        byte b;
        int i13;
        int i14;
        int i15 = i12 + i11;
        byte[] bArr = this.b;
        if (i10 != 0) {
            if (i11 >= i15) {
                return i10;
            }
            byte b4 = (byte) i10;
            if (b4 < -32) {
                if (b4 >= -62) {
                    i14 = i11 + 1;
                }
                return -1;
            }
            if (b4 < -16) {
                byte b10 = (byte) (~(i10 >> 8));
                if (b10 == 0) {
                    int i16 = i11 + 1;
                    byte b11 = bArr[i11];
                    if (i16 >= i15) {
                        return V.h(b4, b11);
                    }
                    i11 = i16;
                    b10 = b11;
                }
                if (b10 <= -65 && ((b4 != -32 || b10 >= -96) && (b4 != -19 || b10 < -96))) {
                    i14 = i11 + 1;
                }
            } else {
                byte b12 = (byte) (~(i10 >> 8));
                if (b12 == 0) {
                    i13 = i11 + 1;
                    b12 = bArr[i11];
                    if (i13 >= i15) {
                        return V.h(b4, b12);
                    }
                    b = 0;
                } else {
                    b = (byte) (i10 >> 16);
                    i13 = i11;
                }
                if (b == 0) {
                    int i17 = i13 + 1;
                    byte b13 = bArr[i13];
                    if (i17 < i15) {
                        b = b13;
                        i13 = i17;
                    } else if (b4 <= -12 && b12 <= -65 && b13 <= -65) {
                        return ((b12 << 8) ^ b4) ^ (b13 << 16);
                    }
                }
                if (b12 <= -65) {
                    if ((((b12 + 112) + (b4 << Ascii.FS)) >> 30) == 0 && b <= -65) {
                        i11 = i13 + 1;
                    }
                }
            }
            return -1;
        }
        return V.k(bArr, i11, i15);
    }

    @Override // bg.AbstractC1378c
    public final int o() {
        return this.f11531c;
    }

    @Override // bg.AbstractC1378c
    public final String p() throws UnsupportedEncodingException {
        byte[] bArr = this.b;
        return new String(bArr, 0, bArr.length, "UTF-8");
    }

    @Override // bg.AbstractC1378c
    public final void r(OutputStream outputStream, int i10, int i11) throws IOException {
        outputStream.write(this.b, i10, i11);
    }

    public final boolean s(C1390o c1390o, int i10, int i11) {
        byte[] bArr = c1390o.b;
        int length = bArr.length;
        byte[] bArr2 = this.b;
        if (i11 > length) {
            int length2 = bArr2.length;
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Length too large: ");
            sb2.append(i11);
            sb2.append(length2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int i12 = i10 + i11;
        int length3 = bArr.length;
        byte[] bArr3 = c1390o.b;
        if (i12 <= length3) {
            int i13 = 0;
            while (i13 < i11) {
                if (bArr2[i13] != bArr3[i10]) {
                    return false;
                }
                i13++;
                i10++;
            }
            return true;
        }
        int length4 = bArr3.length;
        StringBuilder sb3 = new StringBuilder(59);
        sb3.append("Ran off end of other: ");
        sb3.append(i10);
        sb3.append(", ");
        sb3.append(i11);
        throw new IllegalArgumentException(M.g(sb3, ", ", length4));
    }

    @Override // bg.AbstractC1378c
    public int size() {
        return this.b.length;
    }
}

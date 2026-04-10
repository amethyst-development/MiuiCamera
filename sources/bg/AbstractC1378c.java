package bg;

import A.C0542c0;
import bg.C1394s;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: renamed from: bg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC1378c implements Iterable<Byte> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C1390o f11501a = new C1390o(new byte[0]);

    /* JADX INFO: renamed from: bg.c$a */
    public interface a extends Iterator<Byte> {
    }

    public static AbstractC1378c b(Iterator<AbstractC1378c> it, int i10) {
        if (i10 == 1) {
            return it.next();
        }
        int i11 = i10 >>> 1;
        return b(it, i11).c(b(it, i10 - i11));
    }

    public static b l() {
        return new b();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AbstractC1378c c(AbstractC1378c abstractC1378c) {
        int size = size();
        int size2 = abstractC1378c.size();
        if (((long) size) + ((long) size2) >= 2147483647L) {
            StringBuilder sb2 = new StringBuilder(53);
            sb2.append("ByteString would be too long: ");
            sb2.append(size);
            sb2.append("+");
            sb2.append(size2);
            throw new IllegalArgumentException(sb2.toString());
        }
        int[] iArr = C1394s.f11534h;
        C1394s c1394s = this instanceof C1394s ? (C1394s) this : null;
        if (abstractC1378c.size() == 0) {
            return this;
        }
        if (size() != 0) {
            int size3 = abstractC1378c.size() + size();
            if (size3 < 128) {
                int size4 = size();
                int size5 = abstractC1378c.size();
                byte[] bArr = new byte[size4 + size5];
                d(bArr, 0, 0, size4);
                abstractC1378c.d(bArr, 0, size4, size5);
                return new C1390o(bArr);
            }
            if (c1394s != null) {
                AbstractC1378c abstractC1378c2 = c1394s.d;
                if (abstractC1378c.size() + abstractC1378c2.size() < 128) {
                    int size6 = abstractC1378c2.size();
                    int size7 = abstractC1378c.size();
                    byte[] bArr2 = new byte[size6 + size7];
                    abstractC1378c2.d(bArr2, 0, 0, size6);
                    abstractC1378c.d(bArr2, 0, size6, size7);
                    abstractC1378c = new C1394s(c1394s.f11535c, new C1390o(bArr2));
                } else if (c1394s != null) {
                    AbstractC1378c abstractC1378c3 = c1394s.f11535c;
                    int iG = abstractC1378c3.g();
                    AbstractC1378c abstractC1378c4 = c1394s.d;
                    if (iG > abstractC1378c4.g()) {
                        if (c1394s.f11536f > abstractC1378c.g()) {
                            abstractC1378c = new C1394s(abstractC1378c3, new C1394s(abstractC1378c4, abstractC1378c));
                        } else {
                            if (size3 >= C1394s.f11534h[Math.max(g(), abstractC1378c.g()) + 1]) {
                                return new C1394s(this, abstractC1378c);
                            }
                            C1394s.a aVar = new C1394s.a();
                            aVar.a(this);
                            aVar.a(abstractC1378c);
                            Stack<AbstractC1378c> stack = aVar.f11538a;
                            abstractC1378c = stack.pop();
                            while (!stack.isEmpty()) {
                                abstractC1378c = new C1394s(stack.pop(), abstractC1378c);
                            }
                        }
                    }
                }
            }
        }
        return abstractC1378c;
    }

    public final void d(byte[] bArr, int i10, int i11, int i12) {
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(C0542c0.i(30, "Source offset < 0: ", i10));
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException(C0542c0.i(30, "Target offset < 0: ", i11));
        }
        if (i12 < 0) {
            throw new IndexOutOfBoundsException(C0542c0.i(23, "Length < 0: ", i12));
        }
        int i13 = i10 + i12;
        if (i13 > size()) {
            throw new IndexOutOfBoundsException(C0542c0.i(34, "Source end offset < 0: ", i13));
        }
        int i14 = i11 + i12;
        if (i14 > bArr.length) {
            throw new IndexOutOfBoundsException(C0542c0.i(34, "Target end offset < 0: ", i14));
        }
        if (i12 > 0) {
            f(bArr, i10, i11, i12);
        }
    }

    public abstract void f(byte[] bArr, int i10, int i11, int i12);

    public abstract int g();

    public abstract boolean h();

    public abstract boolean i();

    /* JADX DEBUG: Method merged with bridge method: iterator()Ljava/util/Iterator; */
    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public abstract a iterator();

    public abstract int m(int i10, int i11, int i12);

    public abstract int n(int i10, int i11, int i12);

    public abstract int o();

    public abstract String p() throws UnsupportedEncodingException;

    public final String q() {
        try {
            return p();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    public abstract void r(OutputStream outputStream, int i10, int i11) throws IOException;

    public abstract int size();

    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(size()));
    }

    /* JADX INFO: renamed from: bg.c$b */
    public static final class b extends OutputStream {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final byte[] f11502f = new byte[0];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11504c;
        public int e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11503a = 128;
        public final ArrayList<AbstractC1378c> b = new ArrayList<>();
        public byte[] d = new byte[128];

        public final void a(int i10) {
            this.b.add(new C1390o(this.d));
            int length = this.f11504c + this.d.length;
            this.f11504c = length;
            this.d = new byte[Math.max(this.f11503a, Math.max(i10, length >>> 1))];
            this.e = 0;
        }

        public final void b() {
            int i10 = this.e;
            byte[] bArr = this.d;
            int length = bArr.length;
            ArrayList<AbstractC1378c> arrayList = this.b;
            if (i10 >= length) {
                arrayList.add(new C1390o(this.d));
                this.d = f11502f;
            } else if (i10 > 0) {
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, i10));
                arrayList.add(new C1390o(bArr2));
            }
            this.f11504c += this.e;
            this.e = 0;
        }

        public final synchronized AbstractC1378c c() {
            ArrayList<AbstractC1378c> arrayList;
            b();
            arrayList = this.b;
            if (arrayList == null) {
                ArrayList<AbstractC1378c> arrayList2 = new ArrayList<>();
                Iterator<AbstractC1378c> it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next());
                }
                arrayList = arrayList2;
            }
            return arrayList.isEmpty() ? AbstractC1378c.f11501a : AbstractC1378c.b(arrayList.iterator(), arrayList.size());
        }

        public final String toString() {
            int i10;
            String hexString = Integer.toHexString(System.identityHashCode(this));
            synchronized (this) {
                i10 = this.f11504c + this.e;
            }
            return String.format("<ByteString.Output@%s size=%d>", hexString, Integer.valueOf(i10));
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // java.io.OutputStream
        public final synchronized void write(int i10) {
            try {
                if (this.e == this.d.length) {
                    a(1);
                }
                byte[] bArr = this.d;
                int i11 = this.e;
                this.e = i11 + 1;
                bArr[i11] = (byte) i10;
            } catch (Throwable th2) {
                throw th2;
            }
        }

        @Override // java.io.OutputStream
        public final synchronized void write(byte[] bArr, int i10, int i11) {
            try {
                byte[] bArr2 = this.d;
                int length = bArr2.length;
                int i12 = this.e;
                if (i11 <= length - i12) {
                    System.arraycopy(bArr, i10, bArr2, i12, i11);
                    this.e += i11;
                } else {
                    int length2 = bArr2.length - i12;
                    System.arraycopy(bArr, i10, bArr2, i12, length2);
                    int i13 = i11 - length2;
                    a(i13);
                    System.arraycopy(bArr, i10 + length2, this.d, 0, i13);
                    this.e = i13;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

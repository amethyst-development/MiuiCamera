package I6;

import b7.C;
import java.io.IOException;
import java.util.ArrayList;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends j {
    public final AbstractC3748i[] d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3716f;

    public k(AbstractC3748i[] abstractC3748iArr) {
        this.f3715c = abstractC3748iArr[0];
        this.f3716f = false;
        this.d = abstractC3748iArr;
        this.e = 1;
    }

    public static k e0(C.a aVar, AbstractC3748i abstractC3748i) {
        if (!(abstractC3748i instanceof k)) {
            return new k(new AbstractC3748i[]{aVar, abstractC3748i});
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(aVar);
        if (abstractC3748i instanceof k) {
            ((k) abstractC3748i).d0(arrayList);
        } else {
            arrayList.add(abstractC3748i);
        }
        return new k((AbstractC3748i[]) arrayList.toArray(new AbstractC3748i[arrayList.size()]));
    }

    @Override // z6.AbstractC3748i
    public final EnumC3751l Y() throws IOException {
        EnumC3751l enumC3751lY;
        AbstractC3748i abstractC3748i = this.f3715c;
        if (abstractC3748i == null) {
            return null;
        }
        if (this.f3716f) {
            this.f3716f = false;
            return abstractC3748i.e();
        }
        EnumC3751l enumC3751lY2 = abstractC3748i.Y();
        if (enumC3751lY2 != null) {
            return enumC3751lY2;
        }
        do {
            int i10 = this.e;
            AbstractC3748i[] abstractC3748iArr = this.d;
            if (i10 >= abstractC3748iArr.length) {
                return null;
            }
            this.e = i10 + 1;
            AbstractC3748i abstractC3748i2 = abstractC3748iArr[i10];
            this.f3715c = abstractC3748i2;
            enumC3751lY = abstractC3748i2.Y();
        } while (enumC3751lY == null);
        return enumC3751lY;
    }

    @Override // z6.AbstractC3748i
    public final AbstractC3748i c0() throws IOException {
        if (this.f3715c.e() != EnumC3751l.START_OBJECT && this.f3715c.e() != EnumC3751l.START_ARRAY) {
            return this;
        }
        int i10 = 1;
        while (true) {
            EnumC3751l enumC3751lY = Y();
            if (enumC3751lY == null) {
                return this;
            }
            if (enumC3751lY.e) {
                i10++;
            } else if (enumC3751lY.f30634f && i10 - 1 == 0) {
                return this;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        while (true) {
            this.f3715c.close();
            int i10 = this.e;
            AbstractC3748i[] abstractC3748iArr = this.d;
            if (i10 >= abstractC3748iArr.length) {
                return;
            }
            this.e = i10 + 1;
            this.f3715c = abstractC3748iArr[i10];
        }
    }

    public final void d0(ArrayList arrayList) {
        AbstractC3748i[] abstractC3748iArr = this.d;
        int length = abstractC3748iArr.length;
        for (int i10 = this.e - 1; i10 < length; i10++) {
            AbstractC3748i abstractC3748i = abstractC3748iArr[i10];
            if (abstractC3748i instanceof k) {
                ((k) abstractC3748i).d0(arrayList);
            } else {
                arrayList.add(abstractC3748i);
            }
        }
    }
}

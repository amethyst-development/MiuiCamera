package bg;

import Eg.V;
import java.io.UnsupportedEncodingException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: bg.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C1388m extends AbstractList<String> implements RandomAccess, InterfaceC1389n {
    public static final C1398w b = new C1398w(new C1388m());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f11530a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1388m() {
        this.f11530a = new ArrayList();
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        this.f11530a.add(i10, (String) obj);
        ((AbstractList) this).modCount++;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection<? extends String> collection) {
        return addAll(this.f11530a.size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f11530a.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        String str;
        ArrayList arrayList = this.f11530a;
        Object obj = arrayList.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC1378c) {
            AbstractC1378c abstractC1378c = (AbstractC1378c) obj;
            str = abstractC1378c.q();
            if (abstractC1378c.i()) {
                arrayList.set(i10, str);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            byte[] bArr2 = C1384i.f11525a;
            try {
                str = new String(bArr, "UTF-8");
                if (V.k(bArr, 0, bArr.length) == 0) {
                    arrayList.set(i10, str);
                }
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("UTF-8 not supported?", e);
            }
        }
        return str;
    }

    @Override // bg.InterfaceC1389n
    public final AbstractC1378c getByteString(int i10) {
        AbstractC1378c c1390o;
        ArrayList arrayList = this.f11530a;
        Object obj = arrayList.get(i10);
        if (obj instanceof AbstractC1378c) {
            c1390o = (AbstractC1378c) obj;
        } else if (obj instanceof String) {
            String str = (String) obj;
            C1390o c1390o2 = AbstractC1378c.f11501a;
            try {
                c1390o = new C1390o(str.getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                throw new RuntimeException("UTF-8 not supported?", e);
            }
        } else {
            byte[] bArr = (byte[]) obj;
            C1390o c1390o3 = AbstractC1378c.f11501a;
            int length = bArr.length;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, 0, bArr2, 0, length);
            c1390o = new C1390o(bArr2);
        }
        if (c1390o != obj) {
            arrayList.set(i10, c1390o);
        }
        return c1390o;
    }

    @Override // bg.InterfaceC1389n
    public final List<?> getUnderlyingElements() {
        return Collections.unmodifiableList(this.f11530a);
    }

    @Override // bg.InterfaceC1389n
    public final C1398w getUnmodifiableView() {
        return new C1398w(this);
    }

    @Override // bg.InterfaceC1389n
    public final void k(C1390o c1390o) {
        this.f11530a.add(c1390o);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        Object objRemove = this.f11530a.remove(i10);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        if (objRemove instanceof AbstractC1378c) {
            return ((AbstractC1378c) objRemove).q();
        }
        byte[] bArr = (byte[]) objRemove;
        byte[] bArr2 = C1384i.f11525a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        Object obj2 = this.f11530a.set(i10, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        if (obj2 instanceof AbstractC1378c) {
            return ((AbstractC1378c) obj2).q();
        }
        byte[] bArr = (byte[]) obj2;
        byte[] bArr2 = C1384i.f11525a;
        try {
            return new String(bArr, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException("UTF-8 not supported?", e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f11530a.size();
    }

    public C1388m(InterfaceC1389n interfaceC1389n) {
        this.f11530a = new ArrayList(interfaceC1389n.size());
        addAll(interfaceC1389n);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection<? extends String> collection) {
        if (collection instanceof InterfaceC1389n) {
            collection = ((InterfaceC1389n) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.f11530a.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }
}

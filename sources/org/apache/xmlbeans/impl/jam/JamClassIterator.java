package org.apache.xmlbeans.impl.jam;

import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class JamClassIterator implements Iterator {
    private String[] mClassNames;
    private int mIndex = 0;
    private JamClassLoader mLoader;

    public JamClassIterator(JamClassLoader jamClassLoader, String[] strArr) {
        if (jamClassLoader == null) {
            throw new IllegalArgumentException("null loader");
        }
        if (strArr == null) {
            throw new IllegalArgumentException("null classes");
        }
        this.mLoader = jamClassLoader;
        this.mClassNames = strArr;
    }

    public int getSize() {
        return this.mClassNames.length;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.mIndex < this.mClassNames.length;
    }

    @Override // java.util.Iterator
    public Object next() {
        return nextClass();
    }

    public JClass nextClass() {
        if (!hasNext()) {
            throw new IndexOutOfBoundsException();
        }
        int i10 = this.mIndex;
        this.mIndex = i10 + 1;
        return this.mLoader.loadClass(this.mClassNames[i10]);
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

package org.apache.xmlbeans.impl.piccolo.util;

/* JADX INFO: loaded from: classes7.dex */
public final class IndexedObjectImpl implements IndexedObject {
    private int index;
    private Object object;

    public IndexedObjectImpl(int i10, Object obj) {
        this.index = i10;
        this.object = obj;
    }

    public final Object clone() {
        return new IndexedObjectImpl(this.index, this.object);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof IndexedObject)) {
            return false;
        }
        IndexedObject indexedObject = (IndexedObject) obj;
        return this.index == indexedObject.getIndex() && this.object.equals(indexedObject.getObject());
    }

    @Override // org.apache.xmlbeans.impl.piccolo.util.IndexedObject
    public final int getIndex() {
        return this.index;
    }

    @Override // org.apache.xmlbeans.impl.piccolo.util.IndexedObject
    public final Object getObject() {
        return this.object;
    }

    @Override // org.apache.xmlbeans.impl.piccolo.util.IndexedObject
    public final void setIndex(int i10) {
        this.index = i10;
    }

    @Override // org.apache.xmlbeans.impl.piccolo.util.IndexedObject
    public final void setObject(Object obj) {
        this.object = obj;
    }
}

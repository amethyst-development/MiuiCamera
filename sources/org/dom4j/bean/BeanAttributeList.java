package org.dom4j.bean;

import java.util.AbstractList;
import org.dom4j.Attribute;
import org.dom4j.QName;

/* JADX INFO: loaded from: classes7.dex */
public class BeanAttributeList extends AbstractList {
    private BeanAttribute[] attributes;
    private BeanMetaData beanMetaData;
    private BeanElement parent;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public BeanAttributeList(BeanElement beanElement, BeanMetaData beanMetaData) {
        this.parent = beanElement;
        this.beanMetaData = beanMetaData;
        this.attributes = new BeanAttribute[beanMetaData.attributeCount()];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        throw new UnsupportedOperationException("add(Object) unsupported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Attribute attribute(String str) {
        return attribute(this.beanMetaData.getIndex(str));
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int length = this.attributes.length;
        for (int i10 = 0; i10 < length; i10++) {
            BeanAttribute beanAttribute = this.attributes[i10];
            if (beanAttribute != null) {
                beanAttribute.setValue(null);
            }
        }
    }

    public BeanAttribute createAttribute(BeanElement beanElement, int i10) {
        return new BeanAttribute(this, i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i10) {
        BeanAttribute beanAttribute = this.attributes[i10];
        if (beanAttribute != null) {
            return beanAttribute;
        }
        BeanAttribute beanAttributeCreateAttribute = createAttribute(this.parent, i10);
        this.attributes[i10] = beanAttributeCreateAttribute;
        return beanAttributeCreateAttribute;
    }

    public Object getData(int i10) {
        return this.beanMetaData.getData(i10, this.parent.getData());
    }

    public BeanElement getParent() {
        return this.parent;
    }

    public QName getQName(int i10) {
        return this.beanMetaData.getQName(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object obj) {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int i10, Object obj) {
        throw new UnsupportedOperationException("set(int,Object) unsupported");
    }

    public void setData(int i10, Object obj) {
        this.beanMetaData.setData(i10, this.parent.getData(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.attributes.length;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, Object obj) {
        throw new UnsupportedOperationException("add(int,Object) unsupported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // java.util.AbstractList, java.util.List
    public Object remove(int i10) {
        BeanAttribute beanAttribute = (BeanAttribute) get(i10);
        String value = beanAttribute.getValue();
        beanAttribute.setValue(null);
        return value;
    }

    public Attribute attribute(QName qName) {
        return attribute(this.beanMetaData.getIndex(qName));
    }

    public BeanAttributeList(BeanElement beanElement) {
        this.parent = beanElement;
        Object data = beanElement.getData();
        BeanMetaData beanMetaData = BeanMetaData.get(data != null ? data.getClass() : null);
        this.beanMetaData = beanMetaData;
        this.attributes = new BeanAttribute[beanMetaData.attributeCount()];
    }

    public BeanAttribute attribute(int i10) {
        if (i10 < 0) {
            return null;
        }
        BeanAttribute[] beanAttributeArr = this.attributes;
        if (i10 > beanAttributeArr.length) {
            return null;
        }
        BeanAttribute beanAttribute = beanAttributeArr[i10];
        if (beanAttribute != null) {
            return beanAttribute;
        }
        BeanAttribute beanAttributeCreateAttribute = createAttribute(this.parent, i10);
        this.attributes[i10] = beanAttributeCreateAttribute;
        return beanAttributeCreateAttribute;
    }
}

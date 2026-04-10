package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleItem;
import org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList;

/* JADX INFO: loaded from: classes6.dex */
public class CTEffectStyleListImpl extends XmlComplexContentImpl implements CTEffectStyleList {
    private static final QName EFFECTSTYLE$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "effectStyle");

    public CTEffectStyleListImpl(SchemaType schemaType) {
        super(schemaType);
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList
    public CTEffectStyleItem addNewEffectStyle() {
        CTEffectStyleItem cTEffectStyleItem;
        synchronized (monitor()) {
            check_orphaned();
            cTEffectStyleItem = (CTEffectStyleItem) get_store().add_element_user(EFFECTSTYLE$0);
        }
        return cTEffectStyleItem;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList
    public CTEffectStyleItem getEffectStyleArray(int i10) {
        CTEffectStyleItem cTEffectStyleItem;
        synchronized (monitor()) {
            try {
                check_orphaned();
                cTEffectStyleItem = (CTEffectStyleItem) get_store().find_element_user(EFFECTSTYLE$0, i10);
                if (cTEffectStyleItem == null) {
                    throw new IndexOutOfBoundsException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cTEffectStyleItem;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList
    public List<CTEffectStyleItem> getEffectStyleList() {
        AbstractList<CTEffectStyleItem> abstractList;
        synchronized (monitor()) {
            check_orphaned();
            abstractList = new AbstractList<CTEffectStyleItem>() { // from class: org.openxmlformats.schemas.drawingml.x2006.main.impl.CTEffectStyleListImpl.1EffectStyleList
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return CTEffectStyleListImpl.this.sizeOfEffectStyleArray();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: add(ILjava/lang/Object;)V */
                @Override // java.util.AbstractList, java.util.List
                public void add(int i10, CTEffectStyleItem cTEffectStyleItem) {
                    CTEffectStyleListImpl.this.insertNewEffectStyle(i10).set(cTEffectStyleItem);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: get(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTEffectStyleItem get(int i10) {
                    return CTEffectStyleListImpl.this.getEffectStyleArray(i10);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: remove(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTEffectStyleItem remove(int i10) {
                    CTEffectStyleItem effectStyleArray = CTEffectStyleListImpl.this.getEffectStyleArray(i10);
                    CTEffectStyleListImpl.this.removeEffectStyle(i10);
                    return effectStyleArray;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: set(ILjava/lang/Object;)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTEffectStyleItem set(int i10, CTEffectStyleItem cTEffectStyleItem) {
                    CTEffectStyleItem effectStyleArray = CTEffectStyleListImpl.this.getEffectStyleArray(i10);
                    CTEffectStyleListImpl.this.setEffectStyleArray(i10, cTEffectStyleItem);
                    return effectStyleArray;
                }
            };
        }
        return abstractList;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList
    public CTEffectStyleItem insertNewEffectStyle(int i10) {
        CTEffectStyleItem cTEffectStyleItem;
        synchronized (monitor()) {
            check_orphaned();
            cTEffectStyleItem = (CTEffectStyleItem) get_store().insert_element_user(EFFECTSTYLE$0, i10);
        }
        return cTEffectStyleItem;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList
    public void removeEffectStyle(int i10) {
        synchronized (monitor()) {
            check_orphaned();
            get_store().remove_element(EFFECTSTYLE$0, i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList
    public void setEffectStyleArray(int i10, CTEffectStyleItem cTEffectStyleItem) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                CTEffectStyleItem cTEffectStyleItem2 = (CTEffectStyleItem) get_store().find_element_user(EFFECTSTYLE$0, i10);
                if (cTEffectStyleItem2 == null) {
                    throw new IndexOutOfBoundsException();
                }
                cTEffectStyleItem2.set(cTEffectStyleItem);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList
    public int sizeOfEffectStyleArray() {
        int iCount_elements;
        synchronized (monitor()) {
            check_orphaned();
            iCount_elements = get_store().count_elements(EFFECTSTYLE$0);
        }
        return iCount_elements;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList
    public CTEffectStyleItem[] getEffectStyleArray() {
        CTEffectStyleItem[] cTEffectStyleItemArr;
        synchronized (monitor()) {
            check_orphaned();
            ArrayList arrayList = new ArrayList();
            get_store().find_all_element_users(EFFECTSTYLE$0, arrayList);
            cTEffectStyleItemArr = new CTEffectStyleItem[arrayList.size()];
            arrayList.toArray(cTEffectStyleItemArr);
        }
        return cTEffectStyleItemArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTEffectStyleList
    public void setEffectStyleArray(CTEffectStyleItem[] cTEffectStyleItemArr) {
        synchronized (monitor()) {
            check_orphaned();
            arraySetterHelper(cTEffectStyleItemArr, EFFECTSTYLE$0);
        }
    }
}

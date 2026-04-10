package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdListEntry;

/* JADX INFO: loaded from: classes7.dex */
public class CTSlideIdListImpl extends XmlComplexContentImpl implements CTSlideIdList {
    private static final QName SLDID$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "sldId");

    public CTSlideIdListImpl(SchemaType schemaType) {
        super(schemaType);
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList
    public CTSlideIdListEntry addNewSldId() {
        CTSlideIdListEntry cTSlideIdListEntry;
        synchronized (monitor()) {
            check_orphaned();
            cTSlideIdListEntry = (CTSlideIdListEntry) get_store().add_element_user(SLDID$0);
        }
        return cTSlideIdListEntry;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList
    public CTSlideIdListEntry getSldIdArray(int i10) {
        CTSlideIdListEntry cTSlideIdListEntry;
        synchronized (monitor()) {
            try {
                check_orphaned();
                cTSlideIdListEntry = (CTSlideIdListEntry) get_store().find_element_user(SLDID$0, i10);
                if (cTSlideIdListEntry == null) {
                    throw new IndexOutOfBoundsException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cTSlideIdListEntry;
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList
    public List<CTSlideIdListEntry> getSldIdList() {
        AbstractList<CTSlideIdListEntry> abstractList;
        synchronized (monitor()) {
            check_orphaned();
            abstractList = new AbstractList<CTSlideIdListEntry>() { // from class: org.openxmlformats.schemas.presentationml.x2006.main.impl.CTSlideIdListImpl.1SldIdList
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return CTSlideIdListImpl.this.sizeOfSldIdArray();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: add(ILjava/lang/Object;)V */
                @Override // java.util.AbstractList, java.util.List
                public void add(int i10, CTSlideIdListEntry cTSlideIdListEntry) {
                    CTSlideIdListImpl.this.insertNewSldId(i10).set(cTSlideIdListEntry);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: get(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTSlideIdListEntry get(int i10) {
                    return CTSlideIdListImpl.this.getSldIdArray(i10);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: remove(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTSlideIdListEntry remove(int i10) {
                    CTSlideIdListEntry sldIdArray = CTSlideIdListImpl.this.getSldIdArray(i10);
                    CTSlideIdListImpl.this.removeSldId(i10);
                    return sldIdArray;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: set(ILjava/lang/Object;)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTSlideIdListEntry set(int i10, CTSlideIdListEntry cTSlideIdListEntry) {
                    CTSlideIdListEntry sldIdArray = CTSlideIdListImpl.this.getSldIdArray(i10);
                    CTSlideIdListImpl.this.setSldIdArray(i10, cTSlideIdListEntry);
                    return sldIdArray;
                }
            };
        }
        return abstractList;
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList
    public CTSlideIdListEntry insertNewSldId(int i10) {
        CTSlideIdListEntry cTSlideIdListEntry;
        synchronized (monitor()) {
            check_orphaned();
            cTSlideIdListEntry = (CTSlideIdListEntry) get_store().insert_element_user(SLDID$0, i10);
        }
        return cTSlideIdListEntry;
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList
    public void removeSldId(int i10) {
        synchronized (monitor()) {
            check_orphaned();
            get_store().remove_element(SLDID$0, i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList
    public void setSldIdArray(int i10, CTSlideIdListEntry cTSlideIdListEntry) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                CTSlideIdListEntry cTSlideIdListEntry2 = (CTSlideIdListEntry) get_store().find_element_user(SLDID$0, i10);
                if (cTSlideIdListEntry2 == null) {
                    throw new IndexOutOfBoundsException();
                }
                cTSlideIdListEntry2.set(cTSlideIdListEntry);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList
    public int sizeOfSldIdArray() {
        int iCount_elements;
        synchronized (monitor()) {
            check_orphaned();
            iCount_elements = get_store().count_elements(SLDID$0);
        }
        return iCount_elements;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList
    public CTSlideIdListEntry[] getSldIdArray() {
        CTSlideIdListEntry[] cTSlideIdListEntryArr;
        synchronized (monitor()) {
            check_orphaned();
            ArrayList arrayList = new ArrayList();
            get_store().find_all_element_users(SLDID$0, arrayList);
            cTSlideIdListEntryArr = new CTSlideIdListEntry[arrayList.size()];
            arrayList.toArray(cTSlideIdListEntryArr);
        }
        return cTSlideIdListEntryArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList
    public void setSldIdArray(CTSlideIdListEntry[] cTSlideIdListEntryArr) {
        synchronized (monitor()) {
            check_orphaned();
            arraySetterHelper(cTSlideIdListEntryArr, SLDID$0);
        }
    }
}

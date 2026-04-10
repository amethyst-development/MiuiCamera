package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthor;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList;

/* JADX INFO: loaded from: classes7.dex */
public class CTCommentAuthorListImpl extends XmlComplexContentImpl implements CTCommentAuthorList {
    private static final QName CMAUTHOR$0 = new QName("http://schemas.openxmlformats.org/presentationml/2006/main", "cmAuthor");

    public CTCommentAuthorListImpl(SchemaType schemaType) {
        super(schemaType);
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList
    public CTCommentAuthor addNewCmAuthor() {
        CTCommentAuthor cTCommentAuthor;
        synchronized (monitor()) {
            check_orphaned();
            cTCommentAuthor = (CTCommentAuthor) get_store().add_element_user(CMAUTHOR$0);
        }
        return cTCommentAuthor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList
    public CTCommentAuthor getCmAuthorArray(int i10) {
        CTCommentAuthor cTCommentAuthor;
        synchronized (monitor()) {
            try {
                check_orphaned();
                cTCommentAuthor = (CTCommentAuthor) get_store().find_element_user(CMAUTHOR$0, i10);
                if (cTCommentAuthor == null) {
                    throw new IndexOutOfBoundsException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cTCommentAuthor;
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList
    public List<CTCommentAuthor> getCmAuthorList() {
        AbstractList<CTCommentAuthor> abstractList;
        synchronized (monitor()) {
            check_orphaned();
            abstractList = new AbstractList<CTCommentAuthor>() { // from class: org.openxmlformats.schemas.presentationml.x2006.main.impl.CTCommentAuthorListImpl.1CmAuthorList
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return CTCommentAuthorListImpl.this.sizeOfCmAuthorArray();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: add(ILjava/lang/Object;)V */
                @Override // java.util.AbstractList, java.util.List
                public void add(int i10, CTCommentAuthor cTCommentAuthor) {
                    CTCommentAuthorListImpl.this.insertNewCmAuthor(i10).set(cTCommentAuthor);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: get(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTCommentAuthor get(int i10) {
                    return CTCommentAuthorListImpl.this.getCmAuthorArray(i10);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: remove(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTCommentAuthor remove(int i10) {
                    CTCommentAuthor cmAuthorArray = CTCommentAuthorListImpl.this.getCmAuthorArray(i10);
                    CTCommentAuthorListImpl.this.removeCmAuthor(i10);
                    return cmAuthorArray;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: set(ILjava/lang/Object;)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTCommentAuthor set(int i10, CTCommentAuthor cTCommentAuthor) {
                    CTCommentAuthor cmAuthorArray = CTCommentAuthorListImpl.this.getCmAuthorArray(i10);
                    CTCommentAuthorListImpl.this.setCmAuthorArray(i10, cTCommentAuthor);
                    return cmAuthorArray;
                }
            };
        }
        return abstractList;
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList
    public CTCommentAuthor insertNewCmAuthor(int i10) {
        CTCommentAuthor cTCommentAuthor;
        synchronized (monitor()) {
            check_orphaned();
            cTCommentAuthor = (CTCommentAuthor) get_store().insert_element_user(CMAUTHOR$0, i10);
        }
        return cTCommentAuthor;
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList
    public void removeCmAuthor(int i10) {
        synchronized (monitor()) {
            check_orphaned();
            get_store().remove_element(CMAUTHOR$0, i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList
    public void setCmAuthorArray(int i10, CTCommentAuthor cTCommentAuthor) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                CTCommentAuthor cTCommentAuthor2 = (CTCommentAuthor) get_store().find_element_user(CMAUTHOR$0, i10);
                if (cTCommentAuthor2 == null) {
                    throw new IndexOutOfBoundsException();
                }
                cTCommentAuthor2.set(cTCommentAuthor);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList
    public int sizeOfCmAuthorArray() {
        int iCount_elements;
        synchronized (monitor()) {
            check_orphaned();
            iCount_elements = get_store().count_elements(CMAUTHOR$0);
        }
        return iCount_elements;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList
    public CTCommentAuthor[] getCmAuthorArray() {
        CTCommentAuthor[] cTCommentAuthorArr;
        synchronized (monitor()) {
            check_orphaned();
            ArrayList arrayList = new ArrayList();
            get_store().find_all_element_users(CMAUTHOR$0, arrayList);
            cTCommentAuthorArr = new CTCommentAuthor[arrayList.size()];
            arrayList.toArray(cTCommentAuthorArr);
        }
        return cTCommentAuthorArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList
    public void setCmAuthorArray(CTCommentAuthor[] cTCommentAuthorArr) {
        synchronized (monitor()) {
            check_orphaned();
            arraySetterHelper(cTCommentAuthorArr, CMAUTHOR$0);
        }
    }
}

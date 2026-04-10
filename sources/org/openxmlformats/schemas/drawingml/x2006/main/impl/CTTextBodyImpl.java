package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.TypeStore;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBodyProperties;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextListStyle;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;

/* JADX INFO: loaded from: classes6.dex */
public class CTTextBodyImpl extends XmlComplexContentImpl implements CTTextBody {
    private static final QName BODYPR$0 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "bodyPr");
    private static final QName LSTSTYLE$2 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", "lstStyle");
    private static final QName P$4 = new QName("http://schemas.openxmlformats.org/drawingml/2006/main", TtmlNode.TAG_P);

    public CTTextBodyImpl(SchemaType schemaType) {
        super(schemaType);
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public CTTextBodyProperties addNewBodyPr() {
        CTTextBodyProperties cTTextBodyProperties;
        synchronized (monitor()) {
            check_orphaned();
            cTTextBodyProperties = (CTTextBodyProperties) get_store().add_element_user(BODYPR$0);
        }
        return cTTextBodyProperties;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public CTTextListStyle addNewLstStyle() {
        CTTextListStyle cTTextListStyle;
        synchronized (monitor()) {
            check_orphaned();
            cTTextListStyle = (CTTextListStyle) get_store().add_element_user(LSTSTYLE$2);
        }
        return cTTextListStyle;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public CTTextParagraph addNewP() {
        CTTextParagraph cTTextParagraph;
        synchronized (monitor()) {
            check_orphaned();
            cTTextParagraph = (CTTextParagraph) get_store().add_element_user(P$4);
        }
        return cTTextParagraph;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public CTTextBodyProperties getBodyPr() {
        synchronized (monitor()) {
            try {
                check_orphaned();
                CTTextBodyProperties cTTextBodyProperties = (CTTextBodyProperties) get_store().find_element_user(BODYPR$0, 0);
                if (cTTextBodyProperties == null) {
                    return null;
                }
                return cTTextBodyProperties;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public CTTextListStyle getLstStyle() {
        synchronized (monitor()) {
            try {
                check_orphaned();
                CTTextListStyle cTTextListStyle = (CTTextListStyle) get_store().find_element_user(LSTSTYLE$2, 0);
                if (cTTextListStyle == null) {
                    return null;
                }
                return cTTextListStyle;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public CTTextParagraph getPArray(int i10) {
        CTTextParagraph cTTextParagraph;
        synchronized (monitor()) {
            try {
                check_orphaned();
                cTTextParagraph = (CTTextParagraph) get_store().find_element_user(P$4, i10);
                if (cTTextParagraph == null) {
                    throw new IndexOutOfBoundsException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cTTextParagraph;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public List<CTTextParagraph> getPList() {
        AbstractList<CTTextParagraph> abstractList;
        synchronized (monitor()) {
            check_orphaned();
            abstractList = new AbstractList<CTTextParagraph>() { // from class: org.openxmlformats.schemas.drawingml.x2006.main.impl.CTTextBodyImpl.1PList
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return CTTextBodyImpl.this.sizeOfPArray();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: add(ILjava/lang/Object;)V */
                @Override // java.util.AbstractList, java.util.List
                public void add(int i10, CTTextParagraph cTTextParagraph) {
                    CTTextBodyImpl.this.insertNewP(i10).set(cTTextParagraph);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: get(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTTextParagraph get(int i10) {
                    return CTTextBodyImpl.this.getPArray(i10);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: remove(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTTextParagraph remove(int i10) {
                    CTTextParagraph pArray = CTTextBodyImpl.this.getPArray(i10);
                    CTTextBodyImpl.this.removeP(i10);
                    return pArray;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: set(ILjava/lang/Object;)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTTextParagraph set(int i10, CTTextParagraph cTTextParagraph) {
                    CTTextParagraph pArray = CTTextBodyImpl.this.getPArray(i10);
                    CTTextBodyImpl.this.setPArray(i10, cTTextParagraph);
                    return pArray;
                }
            };
        }
        return abstractList;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public CTTextParagraph insertNewP(int i10) {
        CTTextParagraph cTTextParagraph;
        synchronized (monitor()) {
            check_orphaned();
            cTTextParagraph = (CTTextParagraph) get_store().insert_element_user(P$4, i10);
        }
        return cTTextParagraph;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public boolean isSetLstStyle() {
        boolean z4;
        synchronized (monitor()) {
            check_orphaned();
            z4 = get_store().count_elements(LSTSTYLE$2) != 0;
        }
        return z4;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public void removeP(int i10) {
        synchronized (monitor()) {
            check_orphaned();
            get_store().remove_element(P$4, i10);
        }
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public void setBodyPr(CTTextBodyProperties cTTextBodyProperties) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                TypeStore typeStore = get_store();
                QName qName = BODYPR$0;
                CTTextBodyProperties cTTextBodyProperties2 = (CTTextBodyProperties) typeStore.find_element_user(qName, 0);
                if (cTTextBodyProperties2 == null) {
                    cTTextBodyProperties2 = (CTTextBodyProperties) get_store().add_element_user(qName);
                }
                cTTextBodyProperties2.set(cTTextBodyProperties);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public void setLstStyle(CTTextListStyle cTTextListStyle) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                TypeStore typeStore = get_store();
                QName qName = LSTSTYLE$2;
                CTTextListStyle cTTextListStyle2 = (CTTextListStyle) typeStore.find_element_user(qName, 0);
                if (cTTextListStyle2 == null) {
                    cTTextListStyle2 = (CTTextListStyle) get_store().add_element_user(qName);
                }
                cTTextListStyle2.set(cTTextListStyle);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public void setPArray(int i10, CTTextParagraph cTTextParagraph) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                CTTextParagraph cTTextParagraph2 = (CTTextParagraph) get_store().find_element_user(P$4, i10);
                if (cTTextParagraph2 == null) {
                    throw new IndexOutOfBoundsException();
                }
                cTTextParagraph2.set(cTTextParagraph);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public int sizeOfPArray() {
        int iCount_elements;
        synchronized (monitor()) {
            check_orphaned();
            iCount_elements = get_store().count_elements(P$4);
        }
        return iCount_elements;
    }

    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public void unsetLstStyle() {
        synchronized (monitor()) {
            check_orphaned();
            get_store().remove_element(LSTSTYLE$2, 0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public CTTextParagraph[] getPArray() {
        CTTextParagraph[] cTTextParagraphArr;
        synchronized (monitor()) {
            check_orphaned();
            ArrayList arrayList = new ArrayList();
            get_store().find_all_element_users(P$4, arrayList);
            cTTextParagraphArr = new CTTextParagraph[arrayList.size()];
            arrayList.toArray(cTTextParagraphArr);
        }
        return cTTextParagraphArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody
    public void setPArray(CTTextParagraph[] cTTextParagraphArr) {
        synchronized (monitor()) {
            check_orphaned();
            arraySetterHelper(cTTextParagraphArr, P$4);
        }
    }
}

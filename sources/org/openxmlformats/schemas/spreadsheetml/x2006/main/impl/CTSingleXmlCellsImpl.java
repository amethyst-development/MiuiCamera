package org.openxmlformats.schemas.spreadsheetml.x2006.main.impl;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCell;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells;

/* JADX INFO: loaded from: classes8.dex */
public class CTSingleXmlCellsImpl extends XmlComplexContentImpl implements CTSingleXmlCells {
    private static final QName SINGLEXMLCELL$0 = new QName("http://schemas.openxmlformats.org/spreadsheetml/2006/main", "singleXmlCell");

    public CTSingleXmlCellsImpl(SchemaType schemaType) {
        super(schemaType);
    }

    @Override // org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells
    public CTSingleXmlCell addNewSingleXmlCell() {
        CTSingleXmlCell cTSingleXmlCell;
        synchronized (monitor()) {
            check_orphaned();
            cTSingleXmlCell = (CTSingleXmlCell) get_store().add_element_user(SINGLEXMLCELL$0);
        }
        return cTSingleXmlCell;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells
    public CTSingleXmlCell getSingleXmlCellArray(int i10) {
        CTSingleXmlCell cTSingleXmlCell;
        synchronized (monitor()) {
            try {
                check_orphaned();
                cTSingleXmlCell = (CTSingleXmlCell) get_store().find_element_user(SINGLEXMLCELL$0, i10);
                if (cTSingleXmlCell == null) {
                    throw new IndexOutOfBoundsException();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cTSingleXmlCell;
    }

    @Override // org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells
    public List<CTSingleXmlCell> getSingleXmlCellList() {
        AbstractList<CTSingleXmlCell> abstractList;
        synchronized (monitor()) {
            check_orphaned();
            abstractList = new AbstractList<CTSingleXmlCell>() { // from class: org.openxmlformats.schemas.spreadsheetml.x2006.main.impl.CTSingleXmlCellsImpl.1SingleXmlCellList
                @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
                public int size() {
                    return CTSingleXmlCellsImpl.this.sizeOfSingleXmlCellArray();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: add(ILjava/lang/Object;)V */
                @Override // java.util.AbstractList, java.util.List
                public void add(int i10, CTSingleXmlCell cTSingleXmlCell) {
                    CTSingleXmlCellsImpl.this.insertNewSingleXmlCell(i10).set(cTSingleXmlCell);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: get(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTSingleXmlCell get(int i10) {
                    return CTSingleXmlCellsImpl.this.getSingleXmlCellArray(i10);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: remove(I)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTSingleXmlCell remove(int i10) {
                    CTSingleXmlCell singleXmlCellArray = CTSingleXmlCellsImpl.this.getSingleXmlCellArray(i10);
                    CTSingleXmlCellsImpl.this.removeSingleXmlCell(i10);
                    return singleXmlCellArray;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                /* JADX DEBUG: Method merged with bridge method: set(ILjava/lang/Object;)Ljava/lang/Object; */
                @Override // java.util.AbstractList, java.util.List
                public CTSingleXmlCell set(int i10, CTSingleXmlCell cTSingleXmlCell) {
                    CTSingleXmlCell singleXmlCellArray = CTSingleXmlCellsImpl.this.getSingleXmlCellArray(i10);
                    CTSingleXmlCellsImpl.this.setSingleXmlCellArray(i10, cTSingleXmlCell);
                    return singleXmlCellArray;
                }
            };
        }
        return abstractList;
    }

    @Override // org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells
    public CTSingleXmlCell insertNewSingleXmlCell(int i10) {
        CTSingleXmlCell cTSingleXmlCell;
        synchronized (monitor()) {
            check_orphaned();
            cTSingleXmlCell = (CTSingleXmlCell) get_store().insert_element_user(SINGLEXMLCELL$0, i10);
        }
        return cTSingleXmlCell;
    }

    @Override // org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells
    public void removeSingleXmlCell(int i10) {
        synchronized (monitor()) {
            check_orphaned();
            get_store().remove_element(SINGLEXMLCELL$0, i10);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells
    public void setSingleXmlCellArray(int i10, CTSingleXmlCell cTSingleXmlCell) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                CTSingleXmlCell cTSingleXmlCell2 = (CTSingleXmlCell) get_store().find_element_user(SINGLEXMLCELL$0, i10);
                if (cTSingleXmlCell2 == null) {
                    throw new IndexOutOfBoundsException();
                }
                cTSingleXmlCell2.set(cTSingleXmlCell);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells
    public int sizeOfSingleXmlCellArray() {
        int iCount_elements;
        synchronized (monitor()) {
            check_orphaned();
            iCount_elements = get_store().count_elements(SINGLEXMLCELL$0);
        }
        return iCount_elements;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells
    public CTSingleXmlCell[] getSingleXmlCellArray() {
        CTSingleXmlCell[] cTSingleXmlCellArr;
        synchronized (monitor()) {
            check_orphaned();
            ArrayList arrayList = new ArrayList();
            get_store().find_all_element_users(SINGLEXMLCELL$0, arrayList);
            cTSingleXmlCellArr = new CTSingleXmlCell[arrayList.size()];
            arrayList.toArray(cTSingleXmlCellArr);
        }
        return cTSingleXmlCellArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.openxmlformats.schemas.spreadsheetml.x2006.main.CTSingleXmlCells
    public void setSingleXmlCellArray(CTSingleXmlCell[] cTSingleXmlCellArr) {
        synchronized (monitor()) {
            check_orphaned();
            arraySetterHelper(cTSingleXmlCellArr, SINGLEXMLCELL$0);
        }
    }
}

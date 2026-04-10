package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.TypeStore;
import org.apache.xmlbeans.impl.values.XmlComplexContentImpl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHdrFtr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.HdrDocument;

/* JADX INFO: loaded from: classes8.dex */
public class HdrDocumentImpl extends XmlComplexContentImpl implements HdrDocument {
    private static final QName HDR$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "hdr");

    public HdrDocumentImpl(SchemaType schemaType) {
        super(schemaType);
    }

    @Override // org.openxmlformats.schemas.wordprocessingml.x2006.main.HdrDocument
    public CTHdrFtr addNewHdr() {
        CTHdrFtr cTHdrFtr;
        synchronized (monitor()) {
            check_orphaned();
            cTHdrFtr = (CTHdrFtr) get_store().add_element_user(HDR$0);
        }
        return cTHdrFtr;
    }

    @Override // org.openxmlformats.schemas.wordprocessingml.x2006.main.HdrDocument
    public CTHdrFtr getHdr() {
        synchronized (monitor()) {
            try {
                check_orphaned();
                CTHdrFtr cTHdrFtr = (CTHdrFtr) get_store().find_element_user(HDR$0, 0);
                if (cTHdrFtr == null) {
                    return null;
                }
                return cTHdrFtr;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.wordprocessingml.x2006.main.HdrDocument
    public void setHdr(CTHdrFtr cTHdrFtr) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                TypeStore typeStore = get_store();
                QName qName = HDR$0;
                CTHdrFtr cTHdrFtr2 = (CTHdrFtr) typeStore.find_element_user(qName, 0);
                if (cTHdrFtr2 == null) {
                    cTHdrFtr2 = (CTHdrFtr) get_store().add_element_user(qName);
                }
                cTHdrFtr2.set(cTHdrFtr);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

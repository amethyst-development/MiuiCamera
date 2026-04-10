package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import javax.xml.namespace.QName;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.TypeStore;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPrChange;

/* JADX INFO: loaded from: classes8.dex */
public class CTTcPrImpl extends CTTcPrInnerImpl implements CTTcPr {
    private static final QName TCPRCHANGE$0 = new QName("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "tcPrChange");

    public CTTcPrImpl(SchemaType schemaType) {
        super(schemaType);
    }

    @Override // org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr
    public CTTcPrChange addNewTcPrChange() {
        CTTcPrChange cTTcPrChangeAdd_element_user;
        synchronized (monitor()) {
            check_orphaned();
            cTTcPrChangeAdd_element_user = get_store().add_element_user(TCPRCHANGE$0);
        }
        return cTTcPrChangeAdd_element_user;
    }

    @Override // org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr
    public CTTcPrChange getTcPrChange() {
        synchronized (monitor()) {
            try {
                check_orphaned();
                CTTcPrChange cTTcPrChangeFind_element_user = get_store().find_element_user(TCPRCHANGE$0, 0);
                if (cTTcPrChangeFind_element_user == null) {
                    return null;
                }
                return cTTcPrChangeFind_element_user;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr
    public boolean isSetTcPrChange() {
        boolean z4;
        synchronized (monitor()) {
            check_orphaned();
            z4 = get_store().count_elements(TCPRCHANGE$0) != 0;
        }
        return z4;
    }

    @Override // org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr
    public void setTcPrChange(CTTcPrChange cTTcPrChange) {
        synchronized (monitor()) {
            try {
                check_orphaned();
                TypeStore typeStore = get_store();
                QName qName = TCPRCHANGE$0;
                CTTcPrChange cTTcPrChangeFind_element_user = typeStore.find_element_user(qName, 0);
                if (cTTcPrChangeFind_element_user == null) {
                    cTTcPrChangeFind_element_user = (CTTcPrChange) get_store().add_element_user(qName);
                }
                cTTcPrChangeFind_element_user.set(cTTcPrChange);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr
    public void unsetTcPrChange() {
        synchronized (monitor()) {
            check_orphaned();
            get_store().remove_element(TCPRCHANGE$0, 0);
        }
    }
}

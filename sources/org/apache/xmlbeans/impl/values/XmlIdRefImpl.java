package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlIDREF;

/* JADX INFO: loaded from: classes7.dex */
public class XmlIdRefImpl extends JavaStringHolderEx implements XmlIDREF {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmlIdRefImpl() {
        super(XmlIDREF.type, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XmlIdRefImpl(SchemaType schemaType, boolean z4) {
        super(schemaType, z4);
    }
}

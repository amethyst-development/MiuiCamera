package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlID;

/* JADX INFO: loaded from: classes7.dex */
public class XmlIdImpl extends JavaStringHolderEx implements XmlID {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmlIdImpl() {
        super(XmlID.type, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XmlIdImpl(SchemaType schemaType, boolean z4) {
        super(schemaType, z4);
    }
}

package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlName;

/* JADX INFO: loaded from: classes7.dex */
public class XmlNameImpl extends JavaStringHolderEx implements XmlName {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmlNameImpl() {
        super(XmlName.type, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XmlNameImpl(SchemaType schemaType, boolean z4) {
        super(schemaType, z4);
    }
}

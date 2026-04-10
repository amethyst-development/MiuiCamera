package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlToken;

/* JADX INFO: loaded from: classes7.dex */
public class XmlTokenImpl extends JavaStringHolderEx implements XmlToken {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmlTokenImpl() {
        super(XmlToken.type, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XmlTokenImpl(SchemaType schemaType, boolean z4) {
        super(schemaType, z4);
    }
}

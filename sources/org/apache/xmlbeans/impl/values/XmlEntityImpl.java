package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlENTITY;

/* JADX INFO: loaded from: classes7.dex */
public class XmlEntityImpl extends JavaStringHolderEx implements XmlENTITY {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmlEntityImpl() {
        super(XmlENTITY.type, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XmlEntityImpl(SchemaType schemaType, boolean z4) {
        super(schemaType, z4);
    }
}

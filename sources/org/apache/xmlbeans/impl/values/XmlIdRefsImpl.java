package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlIDREFS;

/* JADX INFO: loaded from: classes7.dex */
public class XmlIdRefsImpl extends XmlListImpl implements XmlIDREFS {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XmlIdRefsImpl() {
        super(XmlIDREFS.type, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XmlIdRefsImpl(SchemaType schemaType, boolean z4) {
        super(schemaType, z4);
    }
}

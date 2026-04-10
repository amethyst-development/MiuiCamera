package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx;
import org.apache.xmlbeans.impl.values.XmlListImpl;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.DerivationSet;

/* JADX INFO: loaded from: classes7.dex */
public class DerivationSetImpl extends XmlUnionImpl implements DerivationSet, DerivationSet.Member, DerivationSet.Member2 {

    public static class MemberImpl extends JavaStringEnumerationHolderEx implements DerivationSet.Member {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public MemberImpl(SchemaType schemaType) {
            super(schemaType, false);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public MemberImpl(SchemaType schemaType, boolean z4) {
            super(schemaType, z4);
        }
    }

    public static class MemberImpl2 extends XmlListImpl implements DerivationSet.Member2 {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public MemberImpl2(SchemaType schemaType) {
            super(schemaType, false);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public MemberImpl2(SchemaType schemaType, boolean z4) {
            super(schemaType, z4);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DerivationSetImpl(SchemaType schemaType) {
        super(schemaType, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DerivationSetImpl(SchemaType schemaType, boolean z4) {
        super(schemaType, z4);
    }
}

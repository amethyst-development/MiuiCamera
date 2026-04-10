package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx;
import org.apache.xmlbeans.impl.values.XmlListImpl;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.BlockSet;

/* JADX INFO: loaded from: classes7.dex */
public class BlockSetImpl extends XmlUnionImpl implements BlockSet, BlockSet.Member, BlockSet.Member2 {

    public static class MemberImpl extends JavaStringEnumerationHolderEx implements BlockSet.Member {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public MemberImpl(SchemaType schemaType) {
            super(schemaType, false);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public MemberImpl(SchemaType schemaType, boolean z4) {
            super(schemaType, z4);
        }
    }

    public static class MemberImpl2 extends XmlListImpl implements BlockSet.Member2 {

        public static class ItemImpl extends JavaStringEnumerationHolderEx implements BlockSet.Member2.Item {
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public ItemImpl(SchemaType schemaType) {
                super(schemaType, false);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            public ItemImpl(SchemaType schemaType, boolean z4) {
                super(schemaType, z4);
            }
        }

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
    public BlockSetImpl(SchemaType schemaType) {
        super(schemaType, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public BlockSetImpl(SchemaType schemaType, boolean z4) {
        super(schemaType, z4);
    }
}

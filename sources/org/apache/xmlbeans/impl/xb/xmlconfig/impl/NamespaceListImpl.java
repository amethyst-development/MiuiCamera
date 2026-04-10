package org.apache.xmlbeans.impl.xb.xmlconfig.impl;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlAnyURI;
import org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx;
import org.apache.xmlbeans.impl.values.XmlListImpl;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;
import org.apache.xmlbeans.impl.xb.xmlconfig.NamespaceList;

/* JADX INFO: loaded from: classes7.dex */
public class NamespaceListImpl extends XmlUnionImpl implements NamespaceList, NamespaceList.Member, NamespaceList.Member2 {

    public static class MemberImpl extends JavaStringEnumerationHolderEx implements NamespaceList.Member {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public MemberImpl(SchemaType schemaType) {
            super(schemaType, false);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public MemberImpl(SchemaType schemaType, boolean z4) {
            super(schemaType, z4);
        }
    }

    public static class MemberImpl2 extends XmlListImpl implements NamespaceList.Member2 {

        public static class ItemImpl extends XmlUnionImpl implements NamespaceList.Member2.Item, XmlAnyURI, NamespaceList.Member2.Item.Member {

            public static class MemberImpl extends JavaStringEnumerationHolderEx implements NamespaceList.Member2.Item.Member {
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public MemberImpl(SchemaType schemaType) {
                    super(schemaType, false);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
                public MemberImpl(SchemaType schemaType, boolean z4) {
                    super(schemaType, z4);
                }
            }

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
    public NamespaceListImpl(SchemaType schemaType) {
        super(schemaType, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public NamespaceListImpl(SchemaType schemaType, boolean z4) {
        super(schemaType, z4);
    }
}

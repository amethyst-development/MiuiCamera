package org.apache.xmlbeans.impl.xb.xsdschema.impl;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlNonNegativeInteger;
import org.apache.xmlbeans.impl.values.JavaIntegerHolderEx;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;
import org.apache.xmlbeans.impl.xb.xsdschema.All;
import org.apache.xmlbeans.impl.xb.xsdschema.AllNNI;

/* JADX INFO: loaded from: classes7.dex */
public class AllImpl extends ExplicitGroupImpl implements All {

    public static class MaxOccursImpl extends XmlUnionImpl implements All.MaxOccurs, XmlNonNegativeInteger, AllNNI.Member {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public MaxOccursImpl(SchemaType schemaType) {
            super(schemaType, false);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public MaxOccursImpl(SchemaType schemaType, boolean z4) {
            super(schemaType, z4);
        }
    }

    public static class MinOccursImpl extends JavaIntegerHolderEx implements All.MinOccurs {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public MinOccursImpl(SchemaType schemaType) {
            super(schemaType, false);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public MinOccursImpl(SchemaType schemaType, boolean z4) {
            super(schemaType, z4);
        }
    }

    public AllImpl(SchemaType schemaType) {
        super(schemaType);
    }
}

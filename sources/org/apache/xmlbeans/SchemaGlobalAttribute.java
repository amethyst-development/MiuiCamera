package org.apache.xmlbeans;

import org.apache.xmlbeans.SchemaComponent;

/* JADX INFO: loaded from: classes7.dex */
public interface SchemaGlobalAttribute extends SchemaLocalAttribute, SchemaComponent {

    public static final class Ref extends SchemaComponent.Ref {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Ref(SchemaGlobalAttribute schemaGlobalAttribute) {
            super(schemaGlobalAttribute);
        }

        public final SchemaGlobalAttribute get() {
            return (SchemaGlobalAttribute) getComponent();
        }

        @Override // org.apache.xmlbeans.SchemaComponent.Ref
        public final int getComponentType() {
            return 3;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public Ref(SchemaTypeSystem schemaTypeSystem, String str) {
            super(schemaTypeSystem, str);
        }
    }

    Ref getRef();
}

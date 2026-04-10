package org.apache.xmlbeans;

import A.C0542c0;
import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes7.dex */
public interface SchemaComponent {
    public static final int ANNOTATION = 8;
    public static final int ATTRIBUTE = 3;
    public static final int ATTRIBUTE_GROUP = 4;
    public static final int ELEMENT = 1;
    public static final int IDENTITY_CONSTRAINT = 5;
    public static final int MODEL_GROUP = 6;
    public static final int NOTATION = 7;
    public static final int TYPE = 0;

    /* JADX INFO: renamed from: org.apache.xmlbeans.SchemaComponent$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {
        static /* synthetic */ Class class$org$apache$xmlbeans$SchemaComponent;

        public static /* synthetic */ Class class$(String str) throws Throwable {
            try {
                return Class.forName(str);
            } catch (ClassNotFoundException e) {
                throw C0542c0.l(e);
            }
        }
    }

    public static abstract class Ref {
        static final /* synthetic */ boolean $assertionsDisabled;
        public String _handle;
        private SchemaComponent _schemaComponent;
        private SchemaTypeSystem _schemaTypeSystem;

        static {
            if (AnonymousClass1.class$org$apache$xmlbeans$SchemaComponent == null) {
                AnonymousClass1.class$org$apache$xmlbeans$SchemaComponent = AnonymousClass1.class$("org.apache.xmlbeans.SchemaComponent");
            }
            $assertionsDisabled = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Ref(SchemaComponent schemaComponent) {
            this._schemaComponent = schemaComponent;
        }

        public final synchronized SchemaComponent getComponent() {
            String str;
            try {
                if (this._schemaComponent == null && (str = this._handle) != null) {
                    this._schemaComponent = this._schemaTypeSystem.resolveHandle(str);
                    this._schemaTypeSystem = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return this._schemaComponent;
        }

        public abstract int getComponentType();

        public final SchemaTypeSystem getTypeSystem() {
            return this._schemaTypeSystem;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public Ref(SchemaTypeSystem schemaTypeSystem, String str) {
            if (!$assertionsDisabled && str == null) {
                throw new AssertionError();
            }
            this._schemaTypeSystem = schemaTypeSystem;
            this._handle = str;
        }
    }

    Ref getComponentRef();

    int getComponentType();

    QName getName();

    String getSourceName();

    SchemaTypeSystem getTypeSystem();
}

package org.apache.xmlbeans.impl.schema;

import A.C0542c0;
import A.C0594m2;
import A.W;
import A.X;
import A3.H2;
import Mf.f;
import com.xiaomi.onetrack.util.ab;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.xml.namespace.QName;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.xmlbeans.Filer;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.ResourceLoader;
import org.apache.xmlbeans.SchemaAnnotation;
import org.apache.xmlbeans.SchemaAttributeGroup;
import org.apache.xmlbeans.SchemaAttributeModel;
import org.apache.xmlbeans.SchemaComponent;
import org.apache.xmlbeans.SchemaGlobalAttribute;
import org.apache.xmlbeans.SchemaGlobalElement;
import org.apache.xmlbeans.SchemaIdentityConstraint;
import org.apache.xmlbeans.SchemaLocalAttribute;
import org.apache.xmlbeans.SchemaLocalElement;
import org.apache.xmlbeans.SchemaModelGroup;
import org.apache.xmlbeans.SchemaParticle;
import org.apache.xmlbeans.SchemaProperty;
import org.apache.xmlbeans.SchemaStringEnumEntry;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.SchemaTypeLoaderException;
import org.apache.xmlbeans.SchemaTypeSystem;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SystemProperties;
import org.apache.xmlbeans.XmlAnySimpleType;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.common.QNameHelper;
import org.apache.xmlbeans.impl.common.XBeanDebug;
import org.apache.xmlbeans.impl.regex.RegularExpression;
import org.apache.xmlbeans.impl.schema.SchemaAnnotationImpl;
import org.apache.xmlbeans.impl.schema.StscComplexTypeResolver;
import org.apache.xmlbeans.impl.util.FilerImpl;
import org.apache.xmlbeans.impl.util.HexBin;
import org.apache.xmlbeans.impl.values.XmlObjectBase;
import org.apache.xmlbeans.impl.xb.xsdschema.AttributeGroupDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.GroupDocument;
import org.apache.xmlbeans.soap.SOAPArrayType;
import org.apache.xmlbeans.soap.SchemaWSDLArrayType;
import uj.a;

/* JADX INFO: loaded from: classes7.dex */
public class SchemaTypeSystemImpl extends SchemaTypeLoaderBase implements SchemaTypeSystem {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static final int CONSTANT_CLASS = 7;
    private static final int CONSTANT_DOUBLE = 6;
    private static final int CONSTANT_FIELD = 9;
    private static final int CONSTANT_FLOAT = 4;
    private static final int CONSTANT_INTEGER = 3;
    private static final int CONSTANT_INTERFACEMETHOD = 11;
    private static final int CONSTANT_LONG = 5;
    private static final int CONSTANT_METHOD = 10;
    private static final int CONSTANT_NAMEANDTYPE = 12;
    private static final int CONSTANT_STRING = 8;
    private static final int CONSTANT_UNICODE = 2;
    private static final int CONSTANT_UTF8 = 1;
    public static final int DATA_BABE = -629491010;
    private static final SchemaAttributeGroup[] EMPTY_AG_ARRAY;
    private static final SchemaAnnotation[] EMPTY_ANN_ARRAY;
    private static final SchemaGlobalAttribute[] EMPTY_GA_ARRAY;
    private static final SchemaGlobalElement[] EMPTY_GE_ARRAY;
    private static final SchemaIdentityConstraint[] EMPTY_IC_ARRAY;
    private static final SchemaModelGroup[] EMPTY_MG_ARRAY;
    private static final SchemaType[] EMPTY_ST_ARRAY;
    public static final int FIELD_GLOBAL = 1;
    public static final int FIELD_LOCALATTR = 2;
    public static final int FIELD_LOCALELT = 3;
    public static final int FIELD_NONE = 0;
    public static final int FILETYPE_SCHEMAATTRIBUTE = 4;
    public static final int FILETYPE_SCHEMAATTRIBUTEGROUP = 7;
    public static final int FILETYPE_SCHEMAELEMENT = 3;
    public static final int FILETYPE_SCHEMAIDENTITYCONSTRAINT = 8;
    public static final int FILETYPE_SCHEMAINDEX = 1;
    public static final int FILETYPE_SCHEMAMODELGROUP = 6;
    public static final int FILETYPE_SCHEMAPOINTER = 5;
    public static final int FILETYPE_SCHEMATYPE = 2;
    static final int FLAG_ABSTRACT = 262144;
    static final int FLAG_ATTRIBUTE_TYPE = 524288;
    static final int FLAG_BLOCK_EXT = 4096;
    static final int FLAG_BLOCK_REST = 8192;
    static final int FLAG_BOUNDED = 8;
    static final int FLAG_COMPILED = 2048;
    static final int FLAG_DOCUMENT_TYPE = 2;
    static final int FLAG_FINAL_EXT = 16384;
    static final int FLAG_FINAL_LIST = 131072;
    static final int FLAG_FINAL_REST = 32768;
    static final int FLAG_FINAL_UNION = 65536;
    static final int FLAG_FINITE = 16;
    static final int FLAG_HAS_PATTERN = 256;
    static final int FLAG_NUMERIC = 32;
    static final int FLAG_ORDERED = 4;
    static final int FLAG_ORDER_SENSITIVE = 512;
    public static final int FLAG_PART_ABSTRACT = 128;
    public static final int FLAG_PART_BLOCKEXT = 16;
    public static final int FLAG_PART_BLOCKREST = 32;
    public static final int FLAG_PART_BLOCKSUBST = 64;
    public static final int FLAG_PART_FINALEXT = 256;
    public static final int FLAG_PART_FINALREST = 512;
    public static final int FLAG_PART_FIXED = 4;
    public static final int FLAG_PART_NILLABLE = 8;
    public static final int FLAG_PART_SKIPPABLE = 1;
    public static final int FLAG_PROP_ISATTR = 1;
    public static final int FLAG_PROP_JAVAARRAY = 8;
    public static final int FLAG_PROP_JAVAOPTIONAL = 4;
    public static final int FLAG_PROP_JAVASINGLETON = 2;
    static final int FLAG_SIMPLE_TYPE = 1;
    static final int FLAG_STRINGENUM = 64;
    static final int FLAG_TOTAL_ORDER = 1024;
    static final int FLAG_UNION_OF_LISTS = 128;
    private static final String HOLDER_TEMPLATE_CLASS = "org.apache.xmlbeans.impl.schema.TypeSystemHolder";
    private static final String HOLDER_TEMPLATE_CLASSFILE = "TypeSystemHolder.template";
    private static final String[] HOLDER_TEMPLATE_NAMES;
    public static final int MAJOR_VERSION = 2;
    private static final int MAX_UNSIGNED_SHORT = 65535;
    public static String METADATA_PACKAGE_GEN = null;
    public static final int MINOR_VERSION = 24;
    public static final int RELEASE_NUMBER = 0;
    static final byte[] SINGLE_ZERO_BYTE;
    private static byte[] _mask;
    private static Random _random;
    static /* synthetic */ Class class$org$apache$xmlbeans$SchemaTypeSystem;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$schema$SchemaTypeSystemImpl;
    private List _annotations;
    private Map _attributeGroups;
    private Map _attributeTypes;
    private String _basePackage;
    private ClassLoader _classloader;
    private SchemaDependencies _deps;
    private Map _documentTypes;
    private Filer _filer;
    private Map _globalAttributes;
    private Map _globalElements;
    private Map _globalTypes;
    SchemaTypeLoader _linker;
    private HandlePool _localHandles;
    private Map _modelGroups;
    private String _name;
    private Set _namespaces;
    private List _redefinedAttributeGroups;
    private List _redefinedGlobalTypes;
    private List _redefinedModelGroups;
    private ResourceLoader _resourceLoader;
    private boolean _incomplete = false;
    private Map _containers = new HashMap();
    private Map _identityConstraints = Collections.EMPTY_MAP;
    private Map _typeRefsByClassname = new HashMap();
    private final Map _resolvedHandles = new HashMap();
    private boolean _allNonGroupHandlesResolved = false;

    public class HandlePool {
        private boolean _started;
        private Map _handlesToRefs = new LinkedHashMap();
        private Map _componentsToHandles = new LinkedHashMap();

        public HandlePool() {
        }

        private String addUniqueHandle(SchemaComponent schemaComponent, String str) {
            String lowerCase = str.toLowerCase();
            int i10 = 2;
            String string = lowerCase;
            while (this._handlesToRefs.containsKey(string)) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(lowerCase);
                stringBuffer.append(i10);
                string = stringBuffer.toString();
                i10++;
            }
            this._handlesToRefs.put(string, schemaComponent.getComponentRef());
            this._componentsToHandles.put(schemaComponent, string);
            return string;
        }

        public Set getAllHandles() {
            return this._handlesToRefs.keySet();
        }

        public String handleForAttribute(SchemaGlobalAttribute schemaGlobalAttribute) {
            if (schemaGlobalAttribute == null) {
                return null;
            }
            if (schemaGlobalAttribute.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String str = (String) this._componentsToHandles.get(schemaGlobalAttribute);
            if (str != null) {
                return str;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(NameUtil.upperCamelCase(schemaGlobalAttribute.getName().getLocalPart()));
            stringBuffer.append("Attribute");
            return addUniqueHandle(schemaGlobalAttribute, stringBuffer.toString());
        }

        public String handleForAttributeGroup(SchemaAttributeGroup schemaAttributeGroup) {
            if (schemaAttributeGroup == null) {
                return null;
            }
            if (schemaAttributeGroup.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String str = (String) this._componentsToHandles.get(schemaAttributeGroup);
            if (str != null) {
                return str;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(NameUtil.upperCamelCase(schemaAttributeGroup.getName().getLocalPart()));
            stringBuffer.append("AttributeGroup");
            return addUniqueHandle(schemaAttributeGroup, stringBuffer.toString());
        }

        public String handleForComponent(SchemaComponent schemaComponent) {
            if (schemaComponent == null) {
                return null;
            }
            if (schemaComponent.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            if (schemaComponent instanceof SchemaType) {
                return handleForType((SchemaType) schemaComponent);
            }
            if (schemaComponent instanceof SchemaGlobalElement) {
                return handleForElement((SchemaGlobalElement) schemaComponent);
            }
            if (schemaComponent instanceof SchemaGlobalAttribute) {
                return handleForAttribute((SchemaGlobalAttribute) schemaComponent);
            }
            if (schemaComponent instanceof SchemaModelGroup) {
                return handleForModelGroup((SchemaModelGroup) schemaComponent);
            }
            if (schemaComponent instanceof SchemaAttributeGroup) {
                return handleForAttributeGroup((SchemaAttributeGroup) schemaComponent);
            }
            if (schemaComponent instanceof SchemaIdentityConstraint) {
                return handleForIdentityConstraint((SchemaIdentityConstraint) schemaComponent);
            }
            throw new IllegalStateException("Component type cannot have a handle");
        }

        public String handleForElement(SchemaGlobalElement schemaGlobalElement) {
            if (schemaGlobalElement == null) {
                return null;
            }
            if (schemaGlobalElement.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String str = (String) this._componentsToHandles.get(schemaGlobalElement);
            if (str != null) {
                return str;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(NameUtil.upperCamelCase(schemaGlobalElement.getName().getLocalPart()));
            stringBuffer.append("Element");
            return addUniqueHandle(schemaGlobalElement, stringBuffer.toString());
        }

        public String handleForIdentityConstraint(SchemaIdentityConstraint schemaIdentityConstraint) {
            if (schemaIdentityConstraint == null) {
                return null;
            }
            if (schemaIdentityConstraint.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String str = (String) this._componentsToHandles.get(schemaIdentityConstraint);
            if (str != null) {
                return str;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(NameUtil.upperCamelCase(schemaIdentityConstraint.getName().getLocalPart()));
            stringBuffer.append("IdentityConstraint");
            return addUniqueHandle(schemaIdentityConstraint, stringBuffer.toString());
        }

        public String handleForModelGroup(SchemaModelGroup schemaModelGroup) {
            if (schemaModelGroup == null) {
                return null;
            }
            if (schemaModelGroup.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String str = (String) this._componentsToHandles.get(schemaModelGroup);
            if (str != null) {
                return str;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(NameUtil.upperCamelCase(schemaModelGroup.getName().getLocalPart()));
            stringBuffer.append("ModelGroup");
            return addUniqueHandle(schemaModelGroup, stringBuffer.toString());
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0058  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String handleForType(SchemaType schemaType) {
            String str;
            String string;
            if (schemaType == null) {
                return null;
            }
            if (schemaType.getTypeSystem() != SchemaTypeSystemImpl.this.getTypeSystem()) {
                throw new IllegalArgumentException("Cannot supply handles for types from another type system");
            }
            String str2 = (String) this._componentsToHandles.get(schemaType);
            if (str2 != null) {
                return str2;
            }
            QName name = schemaType.getName();
            if (name != null) {
                str = "";
            } else if (schemaType.isDocumentType()) {
                name = schemaType.getDocumentElementName();
                str = "Doc";
            } else if (schemaType.isAttributeType()) {
                name = schemaType.getAttributeTypeAttributeName();
                str = "AttrType";
            } else if (schemaType.getContainerField() != null) {
                name = schemaType.getContainerField().getName();
                str = schemaType.getContainerField().isAttribute() ? "Attr" : "Elem";
            }
            String upperCase = Integer.toHexString(schemaType.toString().hashCode() | Integer.MIN_VALUE).substring(4).toUpperCase();
            if (name == null) {
                string = X.i("Anon", upperCase, PackageRelationship.TYPE_ATTRIBUTE_NAME);
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(NameUtil.upperCamelCase(name.getLocalPart()));
                stringBuffer.append(upperCase);
                stringBuffer.append(str);
                stringBuffer.append(PackageRelationship.TYPE_ATTRIBUTE_NAME);
                string = stringBuffer.toString();
            }
            return addUniqueHandle(schemaType, string);
        }

        public SchemaComponent.Ref refForHandle(String str) {
            if (str == null) {
                return null;
            }
            return (SchemaComponent.Ref) this._handlesToRefs.get(str);
        }

        public void startWriteMode() {
            this._started = true;
            this._componentsToHandles = new LinkedHashMap();
            for (String str : this._handlesToRefs.keySet()) {
                this._componentsToHandles.put(((SchemaComponent.Ref) this._handlesToRefs.get(str)).getComponent(), str);
            }
        }
    }

    public static class StringPool {
        private String _handle;
        private String _name;
        private List intsToStrings = new ArrayList();
        private Map stringsToInts = new HashMap();

        public StringPool(String str, String str2) {
            this._handle = str;
            this._name = str2;
            this.intsToStrings.add(null);
        }

        public int codeForString(String str) {
            if (str == null) {
                return 0;
            }
            Integer num = (Integer) this.stringsToInts.get(str);
            if (num == null) {
                num = new Integer(this.intsToStrings.size());
                this.intsToStrings.add(str);
                this.stringsToInts.put(str, num);
            }
            return num.intValue();
        }

        public void readFrom(DataInputStream dataInputStream) {
            if (this.intsToStrings.size() != 1 || this.stringsToInts.size() != 0) {
                throw new IllegalStateException();
            }
            try {
                int unsignedShort = dataInputStream.readUnsignedShort();
                for (int i10 = 1; i10 < unsignedShort; i10++) {
                    if (codeForString(dataInputStream.readUTF().intern()) != i10) {
                        throw new IllegalStateException();
                    }
                }
            } catch (IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage() == null ? e.getMessage() : "IO Exception", this._name, this._handle, 9, e);
            }
        }

        public String stringForCode(int i10) {
            if (i10 == 0) {
                return null;
            }
            return (String) this.intsToStrings.get(i10);
        }

        public void writeTo(DataOutputStream dataOutputStream) {
            if (this.intsToStrings.size() >= 65535) {
                StringBuffer stringBuffer = new StringBuffer("Too many strings (");
                stringBuffer.append(this.intsToStrings.size());
                stringBuffer.append(")");
                throw new SchemaTypeLoaderException(stringBuffer.toString(), this._name, this._handle, 10);
            }
            try {
                dataOutputStream.writeShort(this.intsToStrings.size());
                Iterator it = this.intsToStrings.iterator();
                it.next();
                while (it.hasNext()) {
                    dataOutputStream.writeUTF((String) it.next());
                }
            } catch (IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), this._name, this._handle, 9);
            }
        }
    }

    static {
        String name;
        if (class$org$apache$xmlbeans$impl$schema$SchemaTypeSystemImpl == null) {
            class$org$apache$xmlbeans$impl$schema$SchemaTypeSystemImpl = class$("org.apache.xmlbeans.impl.schema.SchemaTypeSystemImpl");
        }
        $assertionsDisabled = true;
        Class clsClass$ = class$org$apache$xmlbeans$SchemaTypeSystem;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.xmlbeans.SchemaTypeSystem");
            class$org$apache$xmlbeans$SchemaTypeSystem = clsClass$;
        }
        Package r22 = clsClass$.getPackage();
        if (r22 == null) {
            Class clsClass$2 = class$org$apache$xmlbeans$SchemaTypeSystem;
            if (clsClass$2 == null) {
                clsClass$2 = class$("org.apache.xmlbeans.SchemaTypeSystem");
                class$org$apache$xmlbeans$SchemaTypeSystem = clsClass$2;
            }
            String name2 = clsClass$2.getName();
            Class clsClass$3 = class$org$apache$xmlbeans$SchemaTypeSystem;
            if (clsClass$3 == null) {
                clsClass$3 = class$("org.apache.xmlbeans.SchemaTypeSystem");
                class$org$apache$xmlbeans$SchemaTypeSystem = clsClass$3;
            }
            name = name2.substring(0, clsClass$3.getName().lastIndexOf("."));
        } else {
            name = r22.getName();
        }
        METADATA_PACKAGE_GEN = name.replaceAll(ab.f20373a, "_");
        HOLDER_TEMPLATE_NAMES = makeClassStrings(HOLDER_TEMPLATE_CLASS);
        _mask = new byte[16];
        EMPTY_ST_ARRAY = new SchemaType[0];
        EMPTY_GE_ARRAY = new SchemaGlobalElement[0];
        EMPTY_GA_ARRAY = new SchemaGlobalAttribute[0];
        EMPTY_MG_ARRAY = new SchemaModelGroup[0];
        EMPTY_AG_ARRAY = new SchemaAttributeGroup[0];
        EMPTY_IC_ARRAY = new SchemaIdentityConstraint[0];
        EMPTY_ANN_ARRAY = new SchemaAnnotation[0];
        SINGLE_ZERO_BYTE = new byte[]{0};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SchemaTypeSystemImpl(Class cls) throws Throwable {
        String name = cls.getName();
        this._name = name.substring(0, name.lastIndexOf(46));
        StringBuffer stringBuffer = new StringBuffer("Loading type system ");
        stringBuffer.append(this._name);
        XBeanDebug.trace(1, stringBuffer.toString(), 1);
        this._basePackage = nameToPathString(this._name);
        ClassLoader classLoader = cls.getClassLoader();
        this._classloader = classLoader;
        this._linker = SchemaTypeLoaderImpl.build(null, null, classLoader);
        this._resourceLoader = new ClassLoaderResourceLoader(this._classloader);
        try {
            initFromHeader();
            StringBuffer stringBuffer2 = new StringBuffer("Finished loading type system ");
            stringBuffer2.append(this._name);
            XBeanDebug.trace(1, stringBuffer2.toString(), -1);
        } catch (Error e) {
            XBeanDebug.logException(e);
            throw e;
        } catch (RuntimeException e2) {
            XBeanDebug.logException(e2);
            throw e2;
        }
    }

    private void addContainer(String str) {
        SchemaContainer schemaContainer = new SchemaContainer(str);
        schemaContainer.setTypeSystem(this);
        this._containers.put(str, schemaContainer);
    }

    private void assertContainersSynchronized() {
        if ($assertionsDisabled) {
            return;
        }
        HashMap map = new HashMap();
        Iterator it = this._containers.values().iterator();
        while (it.hasNext()) {
            map.putAll(buildComponentRefMap((SchemaComponent[]) ((SchemaContainer) it.next()).globalElements().toArray(new SchemaComponent[0])));
        }
        if (!$assertionsDisabled && !this._globalElements.equals(map)) {
            throw new AssertionError();
        }
        HashMap map2 = new HashMap();
        Iterator it2 = this._containers.values().iterator();
        while (it2.hasNext()) {
            map2.putAll(buildComponentRefMap((SchemaComponent[]) ((SchemaContainer) it2.next()).globalAttributes().toArray(new SchemaComponent[0])));
        }
        if (!$assertionsDisabled && !this._globalAttributes.equals(map2)) {
            throw new AssertionError();
        }
        HashMap map3 = new HashMap();
        Iterator it3 = this._containers.values().iterator();
        while (it3.hasNext()) {
            map3.putAll(buildComponentRefMap((SchemaComponent[]) ((SchemaContainer) it3.next()).modelGroups().toArray(new SchemaComponent[0])));
        }
        if (!$assertionsDisabled && !this._modelGroups.equals(map3)) {
            throw new AssertionError();
        }
        HashSet hashSet = new HashSet();
        Iterator it4 = this._containers.values().iterator();
        while (it4.hasNext()) {
            hashSet.addAll(buildComponentRefList((SchemaComponent[]) ((SchemaContainer) it4.next()).redefinedModelGroups().toArray(new SchemaComponent[0])));
        }
        if (!$assertionsDisabled && !new HashSet(this._redefinedModelGroups).equals(hashSet)) {
            throw new AssertionError();
        }
        HashMap map4 = new HashMap();
        Iterator it5 = this._containers.values().iterator();
        while (it5.hasNext()) {
            map4.putAll(buildComponentRefMap((SchemaComponent[]) ((SchemaContainer) it5.next()).attributeGroups().toArray(new SchemaComponent[0])));
        }
        if (!$assertionsDisabled && !this._attributeGroups.equals(map4)) {
            throw new AssertionError();
        }
        HashSet hashSet2 = new HashSet();
        Iterator it6 = this._containers.values().iterator();
        while (it6.hasNext()) {
            hashSet2.addAll(buildComponentRefList((SchemaComponent[]) ((SchemaContainer) it6.next()).redefinedAttributeGroups().toArray(new SchemaComponent[0])));
        }
        if (!$assertionsDisabled && !new HashSet(this._redefinedAttributeGroups).equals(hashSet2)) {
            throw new AssertionError();
        }
        HashMap map5 = new HashMap();
        Iterator it7 = this._containers.values().iterator();
        while (it7.hasNext()) {
            map5.putAll(buildComponentRefMap((SchemaComponent[]) ((SchemaContainer) it7.next()).globalTypes().toArray(new SchemaComponent[0])));
        }
        if (!$assertionsDisabled && !this._globalTypes.equals(map5)) {
            throw new AssertionError();
        }
        HashSet hashSet3 = new HashSet();
        Iterator it8 = this._containers.values().iterator();
        while (it8.hasNext()) {
            hashSet3.addAll(buildComponentRefList((SchemaComponent[]) ((SchemaContainer) it8.next()).redefinedGlobalTypes().toArray(new SchemaComponent[0])));
        }
        if (!$assertionsDisabled && !new HashSet(this._redefinedGlobalTypes).equals(hashSet3)) {
            throw new AssertionError();
        }
        HashMap map6 = new HashMap();
        Iterator it9 = this._containers.values().iterator();
        while (it9.hasNext()) {
            map6.putAll(buildDocumentMap((SchemaType[]) ((SchemaContainer) it9.next()).documentTypes().toArray(new SchemaType[0])));
        }
        if (!$assertionsDisabled && !this._documentTypes.equals(map6)) {
            throw new AssertionError();
        }
        HashMap map7 = new HashMap();
        Iterator it10 = this._containers.values().iterator();
        while (it10.hasNext()) {
            map7.putAll(buildAttributeTypeMap((SchemaType[]) ((SchemaContainer) it10.next()).attributeTypes().toArray(new SchemaType[0])));
        }
        if (!$assertionsDisabled && !this._attributeTypes.equals(map7)) {
            throw new AssertionError();
        }
        HashMap map8 = new HashMap();
        Iterator it11 = this._containers.values().iterator();
        while (it11.hasNext()) {
            map8.putAll(buildComponentRefMap((SchemaComponent[]) ((SchemaContainer) it11.next()).identityConstraints().toArray(new SchemaComponent[0])));
        }
        if (!$assertionsDisabled && !this._identityConstraints.equals(map8)) {
            throw new AssertionError();
        }
        HashSet hashSet4 = new HashSet();
        Iterator it12 = this._containers.values().iterator();
        while (it12.hasNext()) {
            hashSet4.addAll(((SchemaContainer) it12.next()).annotations());
        }
        if (!$assertionsDisabled && !new HashSet(this._annotations).equals(hashSet4)) {
            throw new AssertionError();
        }
        HashSet hashSet5 = new HashSet();
        Iterator it13 = this._containers.values().iterator();
        while (it13.hasNext()) {
            hashSet5.add(((SchemaContainer) it13.next()).getNamespace());
        }
        if (!$assertionsDisabled && !this._namespaces.equals(hashSet5)) {
            throw new AssertionError();
        }
    }

    private static Map buildAttributeTypeMap(SchemaType[] schemaTypeArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i10 = 0; i10 < schemaTypeArr.length; i10++) {
            linkedHashMap.put(schemaTypeArr[i10].getAttributeTypeAttributeName(), schemaTypeArr[i10].getRef());
        }
        return linkedHashMap;
    }

    private static List buildComponentRefList(SchemaComponent[] schemaComponentArr) {
        ArrayList arrayList = new ArrayList();
        for (SchemaComponent schemaComponent : schemaComponentArr) {
            arrayList.add(schemaComponent.getComponentRef());
        }
        return arrayList;
    }

    private static Map buildComponentRefMap(SchemaComponent[] schemaComponentArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i10 = 0; i10 < schemaComponentArr.length; i10++) {
            linkedHashMap.put(schemaComponentArr[i10].getName(), schemaComponentArr[i10].getComponentRef());
        }
        return linkedHashMap;
    }

    private void buildContainers(List list, List list2, List list3) {
        for (Map.Entry entry : this._globalElements.entrySet()) {
            getContainerNonNull(((QName) entry.getKey()).getNamespaceURI()).addGlobalElement((SchemaGlobalElement.Ref) entry.getValue());
        }
        for (Map.Entry entry2 : this._globalAttributes.entrySet()) {
            getContainerNonNull(((QName) entry2.getKey()).getNamespaceURI()).addGlobalAttribute((SchemaGlobalAttribute.Ref) entry2.getValue());
        }
        for (Map.Entry entry3 : this._modelGroups.entrySet()) {
            getContainerNonNull(((QName) entry3.getKey()).getNamespaceURI()).addModelGroup((SchemaModelGroup.Ref) entry3.getValue());
        }
        for (Map.Entry entry4 : this._attributeGroups.entrySet()) {
            getContainerNonNull(((QName) entry4.getKey()).getNamespaceURI()).addAttributeGroup((SchemaAttributeGroup.Ref) entry4.getValue());
        }
        for (Map.Entry entry5 : this._identityConstraints.entrySet()) {
            getContainerNonNull(((QName) entry5.getKey()).getNamespaceURI()).addIdentityConstraint((SchemaIdentityConstraint.Ref) entry5.getValue());
        }
        for (Map.Entry entry6 : this._globalTypes.entrySet()) {
            getContainerNonNull(((QName) entry6.getKey()).getNamespaceURI()).addGlobalType((SchemaType.Ref) entry6.getValue());
        }
        for (Map.Entry entry7 : this._documentTypes.entrySet()) {
            getContainerNonNull(((QName) entry7.getKey()).getNamespaceURI()).addDocumentType((SchemaType.Ref) entry7.getValue());
        }
        for (Map.Entry entry8 : this._attributeTypes.entrySet()) {
            getContainerNonNull(((QName) entry8.getKey()).getNamespaceURI()).addAttributeType((SchemaType.Ref) entry8.getValue());
        }
        List list4 = this._redefinedGlobalTypes;
        if (list4 != null && this._redefinedModelGroups != null && this._redefinedAttributeGroups != null) {
            if (!$assertionsDisabled && list4.size() != list.size()) {
                throw new AssertionError();
            }
            Iterator it = this._redefinedGlobalTypes.iterator();
            Iterator it2 = list.iterator();
            while (it.hasNext()) {
                getContainerNonNull(((QName) it2.next()).getNamespaceURI()).addRedefinedType((SchemaType.Ref) it.next());
            }
            Iterator it3 = this._redefinedModelGroups.iterator();
            Iterator it4 = list2.iterator();
            while (it3.hasNext()) {
                getContainerNonNull(((QName) it4.next()).getNamespaceURI()).addRedefinedModelGroup((SchemaModelGroup.Ref) it3.next());
            }
            Iterator it5 = this._redefinedAttributeGroups.iterator();
            Iterator it6 = list3.iterator();
            while (it5.hasNext()) {
                getContainerNonNull(((QName) it6.next()).getNamespaceURI()).addRedefinedAttributeGroup((SchemaAttributeGroup.Ref) it5.next());
            }
        }
        List list5 = this._annotations;
        if (list5 != null) {
            Iterator it7 = list5.iterator();
            while (it7.hasNext()) {
                getContainerNonNull("").addAnnotation((SchemaAnnotation) it7.next());
            }
        }
        Iterator it8 = this._containers.values().iterator();
        while (it8.hasNext()) {
            ((SchemaContainer) it8.next()).setImmutable();
        }
    }

    private static Map buildDocumentMap(SchemaType[] schemaTypeArr) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (int i10 = 0; i10 < schemaTypeArr.length; i10++) {
            linkedHashMap.put(schemaTypeArr[i10].getDocumentElementName(), schemaTypeArr[i10].getRef());
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private Map buildTypeRefsByClassname() {
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        arrayList.addAll(Arrays.asList(documentTypes()));
        arrayList.addAll(Arrays.asList(attributeTypes()));
        arrayList.addAll(Arrays.asList(globalTypes()));
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            SchemaType schemaType = (SchemaType) arrayList.get(i10);
            String fullJavaName = schemaType.getFullJavaName();
            if (fullJavaName != null) {
                linkedHashMap.put(fullJavaName.replace('$', NameUtil.PERIOD), schemaType.getRef());
            }
            arrayList.addAll(Arrays.asList(schemaType.getAnonymousTypes()));
        }
        return linkedHashMap;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static String crackPointer(InputStream inputStream) throws Throwable {
        DataInputStream dataInputStream;
        DataInputStream dataInputStream2 = null;
        try {
            dataInputStream = new DataInputStream(inputStream);
            try {
                if (dataInputStream.readInt() != -629491010) {
                    try {
                        dataInputStream.close();
                    } catch (IOException unused) {
                    }
                    return null;
                }
                short s9 = dataInputStream.readShort();
                short s10 = dataInputStream.readShort();
                if (s9 != 2) {
                    try {
                        dataInputStream.close();
                    } catch (IOException unused2) {
                    }
                    return null;
                }
                if (s10 > 24) {
                    try {
                        dataInputStream.close();
                    } catch (IOException unused3) {
                    }
                    return null;
                }
                if (s9 > 2 || (s9 == 2 && s10 >= 18)) {
                    dataInputStream.readShort();
                }
                if (dataInputStream.readShort() != 5) {
                    try {
                        dataInputStream.close();
                    } catch (IOException unused4) {
                    }
                    return null;
                }
                StringPool stringPool = new StringPool("pointer", "unk");
                stringPool.readFrom(dataInputStream);
                String strStringForCode = stringPool.stringForCode(dataInputStream.readShort());
                try {
                    dataInputStream.close();
                } catch (IOException unused5) {
                }
                return strStringForCode;
            } catch (IOException unused6) {
                if (dataInputStream != null) {
                    try {
                        dataInputStream.close();
                    } catch (IOException unused7) {
                    }
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    try {
                        dataInputStream2.close();
                    } catch (IOException unused8) {
                    }
                }
                throw th;
            }
        } catch (IOException unused9) {
            dataInputStream = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean fileContainsTypeSystem(File file, String str) throws Throwable {
        ZipFile zipFile;
        boolean z4;
        String strF = f.f(new StringBuffer(), nameToPathString(str), "index.xsb");
        if (file.isDirectory()) {
            return new File(file, strF).isFile();
        }
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            ZipEntry entry = zipFile.getEntry(strF);
            if (entry != null) {
                z4 = !entry.isDirectory();
            }
            try {
                zipFile.close();
            } catch (IOException unused) {
            }
            return z4;
        } catch (IOException e2) {
            e = e2;
            StringBuffer stringBuffer = new StringBuffer("Problem loading SchemaTypeSystem, zipfilename ");
            stringBuffer.append(file);
            XBeanDebug.log(stringBuffer.toString());
            XBeanDebug.logException(e);
            throw new SchemaTypeLoaderException(e.getMessage(), str, "index", 9);
        } catch (Throwable th3) {
            th = th3;
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    private void fixupContainers() {
        for (SchemaContainer schemaContainer : this._containers.values()) {
            schemaContainer.setTypeSystem(this);
            schemaContainer.setImmutable();
        }
    }

    public static SchemaTypeSystemImpl forName(String str, ClassLoader classLoader) {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append(".TypeSystemHolder");
            return (SchemaTypeSystemImpl) Class.forName(stringBuffer.toString(), true, classLoader).getField("typeSystem").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SchemaContainer getContainer(String str) {
        return (SchemaContainer) this._containers.get(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public SchemaContainer getContainerNonNull(String str) {
        SchemaContainer container = getContainer(str);
        if (container != null) {
            return container;
        }
        addContainer(str);
        return getContainer(str);
    }

    private void initFromHeader() throws Throwable {
        XsbReader xsbReader;
        StringBuffer stringBuffer = new StringBuffer("Reading unresolved handles for type system ");
        stringBuffer.append(this._name);
        XBeanDebug.trace(1, stringBuffer.toString(), 0);
        XsbReader xsbReader2 = null;
        try {
            xsbReader = new XsbReader("index", 1);
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            HandlePool handlePool = new HandlePool();
            this._localHandles = handlePool;
            xsbReader.readHandlePool(handlePool);
            this._globalElements = xsbReader.readQNameRefMap();
            this._globalAttributes = xsbReader.readQNameRefMap();
            this._modelGroups = xsbReader.readQNameRefMap();
            this._attributeGroups = xsbReader.readQNameRefMap();
            this._identityConstraints = xsbReader.readQNameRefMap();
            this._globalTypes = xsbReader.readQNameRefMap();
            this._documentTypes = xsbReader.readQNameRefMap();
            this._attributeTypes = xsbReader.readQNameRefMap();
            this._typeRefsByClassname = xsbReader.readClassnameRefMap();
            this._namespaces = xsbReader.readNamespaces();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            if (xsbReader.atLeast(2, 15, 0)) {
                this._redefinedGlobalTypes = xsbReader.readQNameRefMapAsList(arrayList);
                this._redefinedModelGroups = xsbReader.readQNameRefMapAsList(arrayList2);
                this._redefinedAttributeGroups = xsbReader.readQNameRefMapAsList(arrayList3);
            }
            if (xsbReader.atLeast(2, 19, 0)) {
                this._annotations = xsbReader.readAnnotations();
            }
            buildContainers(arrayList, arrayList2, arrayList3);
            xsbReader.readEnd();
        } catch (Throwable th3) {
            th = th3;
            xsbReader2 = xsbReader;
            if (xsbReader2 != null) {
                xsbReader2.readEnd();
            }
            throw th;
        }
    }

    private static String[] makeClassStrings(String str) {
        String[] strArr = new String[4];
        strArr[0] = str;
        strArr[1] = str.replace(NameUtil.PERIOD, '/');
        strArr[2] = f.f(new StringBuffer("L"), strArr[1], ";");
        StringBuffer stringBuffer = new StringBuffer("class$");
        stringBuffer.append(str.replace(NameUtil.PERIOD, '$'));
        strArr[3] = stringBuffer.toString();
        return strArr;
    }

    private static String nameToPathString(String str) {
        String strReplace = str.replace(NameUtil.PERIOD, '/');
        return (strReplace.endsWith("/") || strReplace.length() <= 0) ? strReplace : strReplace.concat("/");
    }

    private static synchronized void nextBytes(byte[] bArr) {
        try {
            if (_random == null) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    Class clsClass$ = class$org$apache$xmlbeans$impl$schema$SchemaTypeSystemImpl;
                    if (clsClass$ == null) {
                        clsClass$ = class$("org.apache.xmlbeans.impl.schema.SchemaTypeSystemImpl");
                        class$org$apache$xmlbeans$impl$schema$SchemaTypeSystemImpl = clsClass$;
                    }
                    dataOutputStream.writeInt(System.identityHashCode(clsClass$));
                    String[] strArr = {"user.name", "user.dir", "user.timezone", "user.country", "java.class.path", "java.home", "java.vendor", "java.version", "os.version"};
                    for (int i10 = 0; i10 < 9; i10++) {
                        String property = SystemProperties.getProperty(strArr[i10]);
                        if (property != null) {
                            dataOutputStream.writeUTF(property);
                            dataOutputStream.writeInt(System.identityHashCode(property));
                        }
                    }
                    dataOutputStream.writeLong(Runtime.getRuntime().freeMemory());
                    dataOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    for (int i11 = 0; i11 < byteArray.length; i11++) {
                        byte[] bArr2 = _mask;
                        int length = i11 % bArr2.length;
                        byte b = (byte) (bArr2[length] * 21);
                        bArr2[length] = b;
                        bArr2[length] = (byte) (b + i11);
                    }
                } catch (IOException e) {
                    XBeanDebug.logException(e);
                }
                _random = new Random(System.currentTimeMillis());
            }
            _random.nextBytes(bArr);
            for (int i12 = 0; i12 < bArr.length; i12++) {
                byte[] bArr3 = _mask;
                bArr[i12] = (byte) (bArr3[bArr3.length & i12] ^ bArr[i12]);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static String repackageConstant(String str, String[] strArr, a aVar) {
        int i10 = 0;
        while (true) {
            String[] strArr2 = HOLDER_TEMPLATE_NAMES;
            if (i10 >= strArr2.length) {
                return aVar != null ? aVar.b(new StringBuffer(str)).toString() : str;
            }
            if (strArr2[i10].equals(str)) {
                return strArr[i10];
            }
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaAnnotation[] annotations() {
        List list = this._annotations;
        if (list == null || list.isEmpty()) {
            return EMPTY_ANN_ARRAY;
        }
        return (SchemaAnnotation[]) this._annotations.toArray(new SchemaAnnotation[this._annotations.size()]);
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaAttributeGroup[] attributeGroups() {
        if (this._attributeGroups.isEmpty()) {
            return EMPTY_AG_ARRAY;
        }
        SchemaAttributeGroup[] schemaAttributeGroupArr = new SchemaAttributeGroup[this._attributeGroups.size()];
        Iterator it = this._attributeGroups.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaAttributeGroupArr[i10] = ((SchemaAttributeGroup.Ref) it.next()).get();
            i10++;
        }
        return schemaAttributeGroupArr;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaType[] attributeTypes() {
        if (this._attributeTypes.isEmpty()) {
            return EMPTY_ST_ARRAY;
        }
        SchemaType[] schemaTypeArr = new SchemaType[this._attributeTypes.size()];
        Iterator it = this._attributeTypes.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaTypeArr[i10] = ((SchemaType.Ref) it.next()).get();
            i10++;
        }
        return schemaTypeArr;
    }

    public SchemaContainer[] containers() {
        SchemaContainer[] schemaContainerArr = new SchemaContainer[this._containers.size()];
        Iterator it = this._containers.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaContainerArr[i10] = (SchemaContainer) it.next();
            i10++;
        }
        return schemaContainerArr;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaType[] documentTypes() {
        if (this._documentTypes.isEmpty()) {
            return EMPTY_ST_ARRAY;
        }
        SchemaType[] schemaTypeArr = new SchemaType[this._documentTypes.size()];
        Iterator it = this._documentTypes.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaTypeArr[i10] = ((SchemaType.Ref) it.next()).get();
            i10++;
        }
        return schemaTypeArr;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaAttributeGroup.Ref findAttributeGroupRef(QName qName) {
        return (SchemaAttributeGroup.Ref) this._attributeGroups.get(qName);
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaGlobalAttribute.Ref findAttributeRef(QName qName) {
        return (SchemaGlobalAttribute.Ref) this._globalAttributes.get(qName);
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType.Ref findAttributeTypeRef(QName qName) {
        return (SchemaType.Ref) this._attributeTypes.get(qName);
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType.Ref findDocumentTypeRef(QName qName) {
        return (SchemaType.Ref) this._documentTypes.get(qName);
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaGlobalElement.Ref findElementRef(QName qName) {
        return (SchemaGlobalElement.Ref) this._globalElements.get(qName);
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaIdentityConstraint.Ref findIdentityConstraintRef(QName qName) {
        return (SchemaIdentityConstraint.Ref) this._identityConstraints.get(qName);
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaModelGroup.Ref findModelGroupRef(QName qName) {
        return (SchemaModelGroup.Ref) this._modelGroups.get(qName);
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType.Ref findTypeRef(QName qName) {
        return (SchemaType.Ref) this._globalTypes.get(qName);
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public ClassLoader getClassLoader() {
        return this._classloader;
    }

    public SchemaDependencies getDependencies() {
        return this._deps;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public String getName() {
        return this._name;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public InputStream getSourceAsStream(String str) {
        if (!str.startsWith("/")) {
            str = "/".concat(str);
        }
        ResourceLoader resourceLoader = this._resourceLoader;
        StringBuffer stringBuffer = new StringBuffer("schema");
        stringBuffer.append(METADATA_PACKAGE_GEN);
        stringBuffer.append("/src");
        stringBuffer.append(str);
        return resourceLoader.getResourceAsStream(stringBuffer.toString());
    }

    public final SchemaTypeSystemImpl getTypeSystem() {
        return this;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaGlobalAttribute[] globalAttributes() {
        if (this._globalAttributes.isEmpty()) {
            return EMPTY_GA_ARRAY;
        }
        SchemaGlobalAttribute[] schemaGlobalAttributeArr = new SchemaGlobalAttribute[this._globalAttributes.size()];
        Iterator it = this._globalAttributes.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaGlobalAttributeArr[i10] = ((SchemaGlobalAttribute.Ref) it.next()).get();
            i10++;
        }
        return schemaGlobalAttributeArr;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaGlobalElement[] globalElements() {
        if (this._globalElements.isEmpty()) {
            return EMPTY_GE_ARRAY;
        }
        SchemaGlobalElement[] schemaGlobalElementArr = new SchemaGlobalElement[this._globalElements.size()];
        Iterator it = this._globalElements.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaGlobalElementArr[i10] = ((SchemaGlobalElement.Ref) it.next()).get();
            i10++;
        }
        return schemaGlobalElementArr;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaType[] globalTypes() {
        if (this._globalTypes.isEmpty()) {
            return EMPTY_ST_ARRAY;
        }
        SchemaType[] schemaTypeArr = new SchemaType[this._globalTypes.size()];
        Iterator it = this._globalTypes.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaTypeArr[i10] = ((SchemaType.Ref) it.next()).get();
            i10++;
        }
        return schemaTypeArr;
    }

    public String handleForType(SchemaType schemaType) {
        return this._localHandles.handleForType(schemaType);
    }

    public SchemaIdentityConstraint[] identityConstraints() {
        if (this._identityConstraints.isEmpty()) {
            return EMPTY_IC_ARRAY;
        }
        SchemaIdentityConstraint[] schemaIdentityConstraintArr = new SchemaIdentityConstraint[this._identityConstraints.size()];
        Iterator it = this._identityConstraints.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaIdentityConstraintArr[i10] = ((SchemaIdentityConstraint.Ref) it.next()).get();
            i10++;
        }
        return schemaIdentityConstraintArr;
    }

    public boolean isIncomplete() {
        return this._incomplete;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public boolean isNamespaceDefined(String str) {
        return this._namespaces.contains(str);
    }

    public void loadFromBuilder(SchemaGlobalElement[] schemaGlobalElementArr, SchemaGlobalAttribute[] schemaGlobalAttributeArr, SchemaType[] schemaTypeArr, SchemaType[] schemaTypeArr2, SchemaType[] schemaTypeArr3) {
        if (!$assertionsDisabled && this._classloader != null) {
            throw new AssertionError();
        }
        this._localHandles = new HandlePool();
        this._globalElements = buildComponentRefMap(schemaGlobalElementArr);
        this._globalAttributes = buildComponentRefMap(schemaGlobalAttributeArr);
        this._globalTypes = buildComponentRefMap(schemaTypeArr);
        this._documentTypes = buildDocumentMap(schemaTypeArr2);
        this._attributeTypes = buildAttributeTypeMap(schemaTypeArr3);
        this._typeRefsByClassname = buildTypeRefsByClassname();
        List list = Collections.EMPTY_LIST;
        buildContainers(list, list, list);
        this._namespaces = new HashSet();
    }

    public void loadFromStscState(StscState stscState) {
        if (!$assertionsDisabled && this._classloader != null) {
            throw new AssertionError();
        }
        this._localHandles = new HandlePool();
        this._globalElements = buildComponentRefMap(stscState.globalElements());
        this._globalAttributes = buildComponentRefMap(stscState.globalAttributes());
        this._modelGroups = buildComponentRefMap(stscState.modelGroups());
        this._redefinedModelGroups = buildComponentRefList(stscState.redefinedModelGroups());
        this._attributeGroups = buildComponentRefMap(stscState.attributeGroups());
        this._redefinedAttributeGroups = buildComponentRefList(stscState.redefinedAttributeGroups());
        this._globalTypes = buildComponentRefMap(stscState.globalTypes());
        this._redefinedGlobalTypes = buildComponentRefList(stscState.redefinedGlobalTypes());
        this._documentTypes = buildDocumentMap(stscState.documentTypes());
        this._attributeTypes = buildAttributeTypeMap(stscState.attributeTypes());
        this._typeRefsByClassname = buildTypeRefsByClassname(stscState.typesByClassname());
        this._identityConstraints = buildComponentRefMap(stscState.idConstraints());
        this._annotations = stscState.annotations();
        this._namespaces = new HashSet(Arrays.asList(stscState.getNamespaces()));
        this._containers = stscState.getContainerMap();
        fixupContainers();
        assertContainersSynchronized();
        setDependencies(stscState.getDependencies());
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaModelGroup[] modelGroups() {
        if (this._modelGroups.isEmpty()) {
            return EMPTY_MG_ARRAY;
        }
        SchemaModelGroup[] schemaModelGroupArr = new SchemaModelGroup[this._modelGroups.size()];
        Iterator it = this._modelGroups.values().iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaModelGroupArr[i10] = ((SchemaModelGroup.Ref) it.next()).get();
            i10++;
        }
        return schemaModelGroupArr;
    }

    public SchemaAttributeGroup[] redefinedAttributeGroups() {
        List list = this._redefinedAttributeGroups;
        if (list == null || list.isEmpty()) {
            return EMPTY_AG_ARRAY;
        }
        SchemaAttributeGroup[] schemaAttributeGroupArr = new SchemaAttributeGroup[this._redefinedAttributeGroups.size()];
        Iterator it = this._redefinedAttributeGroups.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaAttributeGroupArr[i10] = ((SchemaAttributeGroup.Ref) it.next()).get();
            i10++;
        }
        return schemaAttributeGroupArr;
    }

    public SchemaType[] redefinedGlobalTypes() {
        List list = this._redefinedGlobalTypes;
        if (list == null || list.isEmpty()) {
            return EMPTY_ST_ARRAY;
        }
        SchemaType[] schemaTypeArr = new SchemaType[this._redefinedGlobalTypes.size()];
        Iterator it = this._redefinedGlobalTypes.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaTypeArr[i10] = ((SchemaType.Ref) it.next()).get();
            i10++;
        }
        return schemaTypeArr;
    }

    public SchemaModelGroup[] redefinedModelGroups() {
        List list = this._redefinedModelGroups;
        if (list == null || list.isEmpty()) {
            return EMPTY_MG_ARRAY;
        }
        SchemaModelGroup[] schemaModelGroupArr = new SchemaModelGroup[this._redefinedModelGroups.size()];
        Iterator it = this._redefinedModelGroups.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            schemaModelGroupArr[i10] = ((SchemaModelGroup.Ref) it.next()).get();
            i10++;
        }
        return schemaModelGroupArr;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public void resolve() throws Throwable {
        StringBuffer stringBuffer = new StringBuffer("Resolve called type system ");
        stringBuffer.append(this._name);
        XBeanDebug.trace(1, stringBuffer.toString(), 0);
        if (this._allNonGroupHandlesResolved) {
            return;
        }
        StringBuffer stringBuffer2 = new StringBuffer("Resolving all handles for type system ");
        stringBuffer2.append(this._name);
        XBeanDebug.trace(1, stringBuffer2.toString(), 1);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this._globalElements.values());
        arrayList.addAll(this._globalAttributes.values());
        arrayList.addAll(this._globalTypes.values());
        arrayList.addAll(this._documentTypes.values());
        arrayList.addAll(this._attributeTypes.values());
        arrayList.addAll(this._identityConstraints.values());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((SchemaComponent.Ref) it.next()).getComponent();
        }
        StringBuffer stringBuffer3 = new StringBuffer("Finished resolving type system ");
        stringBuffer3.append(this._name);
        XBeanDebug.trace(1, stringBuffer3.toString(), -1);
        this._allNonGroupHandlesResolved = true;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaComponent resolveHandle(String str) throws Throwable {
        SchemaComponent schemaComponent;
        SchemaComponent schemaComponentFinishLoadingType;
        synchronized (this._resolvedHandles) {
            schemaComponent = (SchemaComponent) this._resolvedHandles.get(str);
        }
        if (schemaComponent == null) {
            XsbReader xsbReader = new XsbReader(str, 65535);
            int actualFiletype = xsbReader.getActualFiletype();
            if (actualFiletype == 2) {
                StringBuffer stringBuffer = new StringBuffer("Resolving type for handle ");
                stringBuffer.append(str);
                XBeanDebug.trace(1, stringBuffer.toString(), 0);
                schemaComponentFinishLoadingType = xsbReader.finishLoadingType();
            } else if (actualFiletype == 3) {
                StringBuffer stringBuffer2 = new StringBuffer("Resolving element for handle ");
                stringBuffer2.append(str);
                XBeanDebug.trace(1, stringBuffer2.toString(), 0);
                schemaComponentFinishLoadingType = xsbReader.finishLoadingElement();
            } else if (actualFiletype == 4) {
                StringBuffer stringBuffer3 = new StringBuffer("Resolving attribute for handle ");
                stringBuffer3.append(str);
                XBeanDebug.trace(1, stringBuffer3.toString(), 0);
                schemaComponentFinishLoadingType = xsbReader.finishLoadingAttribute();
            } else if (actualFiletype == 6) {
                StringBuffer stringBuffer4 = new StringBuffer("Resolving model group for handle ");
                stringBuffer4.append(str);
                XBeanDebug.trace(1, stringBuffer4.toString(), 0);
                schemaComponentFinishLoadingType = xsbReader.finishLoadingModelGroup();
            } else if (actualFiletype == 7) {
                StringBuffer stringBuffer5 = new StringBuffer("Resolving attribute group for handle ");
                stringBuffer5.append(str);
                XBeanDebug.trace(1, stringBuffer5.toString(), 0);
                schemaComponentFinishLoadingType = xsbReader.finishLoadingAttributeGroup();
            } else {
                if (actualFiletype != 8) {
                    throw new IllegalStateException("Illegal handle type");
                }
                StringBuffer stringBuffer6 = new StringBuffer("Resolving id constraint for handle ");
                stringBuffer6.append(str);
                XBeanDebug.trace(1, stringBuffer6.toString(), 0);
                schemaComponentFinishLoadingType = xsbReader.finishLoadingIdentityConstraint();
            }
            synchronized (this._resolvedHandles) {
                try {
                    if (this._resolvedHandles.containsKey(str)) {
                        schemaComponent = (SchemaComponent) this._resolvedHandles.get(str);
                    } else {
                        this._resolvedHandles.put(str, schemaComponentFinishLoadingType);
                        schemaComponent = schemaComponentFinishLoadingType;
                    }
                } finally {
                }
            }
        }
        return schemaComponent;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public void save(Filer filer) {
        if (this._incomplete) {
            throw new IllegalStateException("Incomplete SchemaTypeSystems cannot be saved.");
        }
        if (filer == null) {
            throw new IllegalArgumentException("filer must not be null");
        }
        this._filer = filer;
        this._localHandles.startWriteMode();
        saveTypesRecursively(globalTypes());
        saveTypesRecursively(documentTypes());
        saveTypesRecursively(attributeTypes());
        saveGlobalElements(globalElements());
        saveGlobalAttributes(globalAttributes());
        saveModelGroups(modelGroups());
        saveAttributeGroups(attributeGroups());
        saveIdentityConstraints(identityConstraints());
        saveTypesRecursively(redefinedGlobalTypes());
        saveModelGroups(redefinedModelGroups());
        saveAttributeGroups(redefinedAttributeGroups());
        saveIndex();
        savePointers();
        saveLoader();
    }

    public void saveAttributeGroup(SchemaAttributeGroup schemaAttributeGroup) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        String strHandleForAttributeGroup = this._localHandles.handleForAttributeGroup(schemaAttributeGroup);
        XsbReader xsbReader = new XsbReader(strHandleForAttributeGroup);
        xsbReader.writeAttributeGroupData(schemaAttributeGroup);
        xsbReader.writeRealHeader(strHandleForAttributeGroup, 7);
        xsbReader.writeAttributeGroupData(schemaAttributeGroup);
        xsbReader.writeEnd();
    }

    public void saveAttributeGroups(SchemaAttributeGroup[] schemaAttributeGroupArr) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (SchemaAttributeGroup schemaAttributeGroup : schemaAttributeGroupArr) {
            saveAttributeGroup(schemaAttributeGroup);
        }
    }

    public void saveGlobalAttribute(SchemaGlobalAttribute schemaGlobalAttribute) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        String strHandleForAttribute = this._localHandles.handleForAttribute(schemaGlobalAttribute);
        XsbReader xsbReader = new XsbReader(strHandleForAttribute);
        xsbReader.writeAttributeData(schemaGlobalAttribute);
        xsbReader.writeString(schemaGlobalAttribute.getSourceName());
        xsbReader.writeRealHeader(strHandleForAttribute, 4);
        xsbReader.writeAttributeData(schemaGlobalAttribute);
        xsbReader.writeString(schemaGlobalAttribute.getSourceName());
        xsbReader.writeEnd();
    }

    public void saveGlobalAttributes(SchemaGlobalAttribute[] schemaGlobalAttributeArr) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (SchemaGlobalAttribute schemaGlobalAttribute : schemaGlobalAttributeArr) {
            saveGlobalAttribute(schemaGlobalAttribute);
        }
    }

    public void saveGlobalElement(SchemaGlobalElement schemaGlobalElement) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        String strHandleForElement = this._localHandles.handleForElement(schemaGlobalElement);
        XsbReader xsbReader = new XsbReader(strHandleForElement);
        xsbReader.writeParticleData((SchemaParticle) schemaGlobalElement);
        xsbReader.writeString(schemaGlobalElement.getSourceName());
        xsbReader.writeRealHeader(strHandleForElement, 3);
        xsbReader.writeParticleData((SchemaParticle) schemaGlobalElement);
        xsbReader.writeString(schemaGlobalElement.getSourceName());
        xsbReader.writeEnd();
    }

    public void saveGlobalElements(SchemaGlobalElement[] schemaGlobalElementArr) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (SchemaGlobalElement schemaGlobalElement : schemaGlobalElementArr) {
            saveGlobalElement(schemaGlobalElement);
        }
    }

    public void saveIdentityConstraint(SchemaIdentityConstraint schemaIdentityConstraint) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        String strHandleForIdentityConstraint = this._localHandles.handleForIdentityConstraint(schemaIdentityConstraint);
        XsbReader xsbReader = new XsbReader(strHandleForIdentityConstraint);
        xsbReader.writeIdConstraintData(schemaIdentityConstraint);
        xsbReader.writeRealHeader(strHandleForIdentityConstraint, 8);
        xsbReader.writeIdConstraintData(schemaIdentityConstraint);
        xsbReader.writeEnd();
    }

    public void saveIdentityConstraints(SchemaIdentityConstraint[] schemaIdentityConstraintArr) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (SchemaIdentityConstraint schemaIdentityConstraint : schemaIdentityConstraintArr) {
            saveIdentityConstraint(schemaIdentityConstraint);
        }
    }

    public void saveIndex() {
        XsbReader xsbReader = new XsbReader("index");
        xsbReader.writeIndexData();
        xsbReader.writeRealHeader("index", 1);
        xsbReader.writeIndexData();
        xsbReader.writeEnd();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00fd A[Catch: Exception -> 0x0122, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x0122, blocks: (B:40:0x00fd, B:52:0x011f), top: B:68:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void saveLoader() throws Throwable {
        OutputStream outputStream;
        OutputStream outputStream2;
        InputStream resourceAsStream;
        String strIndexClassForSystem = SchemaTypeCodePrinter.indexClassForSystem(this);
        String[] strArrMakeClassStrings = makeClassStrings(strIndexClassForSystem);
        if (!$assertionsDisabled && strArrMakeClassStrings.length != HOLDER_TEMPLATE_NAMES.length) {
            throw new AssertionError();
        }
        Filer filer = this._filer;
        InputStream inputStream = null;
        a repackager = filer instanceof FilerImpl ? ((FilerImpl) filer).getRepackager() : null;
        try {
            try {
                Class clsClass$ = class$org$apache$xmlbeans$impl$schema$SchemaTypeSystemImpl;
                if (clsClass$ == null) {
                    clsClass$ = class$("org.apache.xmlbeans.impl.schema.SchemaTypeSystemImpl");
                    class$org$apache$xmlbeans$impl$schema$SchemaTypeSystemImpl = clsClass$;
                }
                resourceAsStream = clsClass$.getResourceAsStream(HOLDER_TEMPLATE_CLASSFILE);
            } catch (Exception unused) {
                return;
            }
        } catch (IOException unused2) {
            outputStream2 = null;
        } catch (Throwable th2) {
            th = th2;
            outputStream = null;
        }
        try {
            if (resourceAsStream == null) {
                throw new SchemaTypeLoaderException("couldn't find resource: TypeSystemHolder.template", this._name, null, 9);
            }
            DataInputStream dataInputStream = new DataInputStream(resourceAsStream);
            Filer filer2 = this._filer;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strIndexClassForSystem.replace(NameUtil.PERIOD, '/'));
            stringBuffer.append(".class");
            OutputStream outputStreamCreateBinaryFile = filer2.createBinaryFile(stringBuffer.toString());
            DataOutputStream dataOutputStream = new DataOutputStream(outputStreamCreateBinaryFile);
            dataOutputStream.writeInt(dataInputStream.readInt());
            dataOutputStream.writeShort(dataInputStream.readUnsignedShort());
            dataOutputStream.writeShort(dataInputStream.readUnsignedShort());
            int unsignedShort = dataInputStream.readUnsignedShort();
            dataOutputStream.writeShort(unsignedShort);
            for (int i10 = 1; i10 < unsignedShort; i10++) {
                int unsignedByte = dataInputStream.readUnsignedByte();
                dataOutputStream.writeByte(unsignedByte);
                switch (unsignedByte) {
                    case 1:
                        dataOutputStream.writeUTF(repackageConstant(dataInputStream.readUTF(), strArrMakeClassStrings, repackager));
                        break;
                    case 2:
                    default:
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("Unexpected constant type: ");
                        stringBuffer2.append(unsignedByte);
                        throw new RuntimeException(stringBuffer2.toString());
                    case 3:
                    case 4:
                        dataOutputStream.writeInt(dataInputStream.readInt());
                        break;
                    case 5:
                    case 6:
                        dataOutputStream.writeInt(dataInputStream.readInt());
                        dataOutputStream.writeInt(dataInputStream.readInt());
                        break;
                    case 7:
                    case 8:
                        dataOutputStream.writeShort(dataInputStream.readUnsignedShort());
                        break;
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        dataOutputStream.writeShort(dataInputStream.readUnsignedShort());
                        dataOutputStream.writeShort(dataInputStream.readUnsignedShort());
                        break;
                }
            }
            while (true) {
                try {
                    try {
                        dataOutputStream.writeByte(dataInputStream.readByte());
                    } catch (Exception unused3) {
                        if (outputStreamCreateBinaryFile == null) {
                            outputStreamCreateBinaryFile.close();
                        }
                        return;
                    }
                } catch (EOFException unused4) {
                    resourceAsStream.close();
                    if (outputStreamCreateBinaryFile == null) {
                    }
                }
            }
        } catch (IOException unused5) {
            outputStream2 = null;
            inputStream = resourceAsStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception unused6) {
                }
            }
            if (outputStream2 != null) {
                outputStream2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            outputStream = null;
            inputStream = resourceAsStream;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Exception unused7) {
                }
            }
            if (outputStream == null) {
                throw th;
            }
            try {
                outputStream.close();
                throw th;
            } catch (Exception unused8) {
                throw th;
            }
        }
    }

    public void saveModelGroup(SchemaModelGroup schemaModelGroup) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        String strHandleForModelGroup = this._localHandles.handleForModelGroup(schemaModelGroup);
        XsbReader xsbReader = new XsbReader(strHandleForModelGroup);
        xsbReader.writeModelGroupData(schemaModelGroup);
        xsbReader.writeRealHeader(strHandleForModelGroup, 6);
        xsbReader.writeModelGroupData(schemaModelGroup);
        xsbReader.writeEnd();
    }

    public void saveModelGroups(SchemaModelGroup[] schemaModelGroupArr) {
        if (this._incomplete) {
            throw new IllegalStateException("This SchemaTypeSystem cannot be saved.");
        }
        for (SchemaModelGroup schemaModelGroup : schemaModelGroupArr) {
            saveModelGroup(schemaModelGroup);
        }
    }

    public void savePointerFile(String str, String str2) {
        XsbReader xsbReader = new XsbReader(str);
        xsbReader.writeString(str2);
        xsbReader.writeRealHeader(str, 5);
        xsbReader.writeString(str2);
        xsbReader.writeEnd();
    }

    public void savePointers() {
        savePointersForComponents(globalElements(), f.f(new StringBuffer("schema"), METADATA_PACKAGE_GEN, "/element/"));
        savePointersForComponents(globalAttributes(), f.f(new StringBuffer("schema"), METADATA_PACKAGE_GEN, "/attribute/"));
        savePointersForComponents(modelGroups(), f.f(new StringBuffer("schema"), METADATA_PACKAGE_GEN, "/modelgroup/"));
        savePointersForComponents(attributeGroups(), f.f(new StringBuffer("schema"), METADATA_PACKAGE_GEN, "/attributegroup/"));
        savePointersForComponents(globalTypes(), f.f(new StringBuffer("schema"), METADATA_PACKAGE_GEN, "/type/"));
        savePointersForComponents(identityConstraints(), f.f(new StringBuffer("schema"), METADATA_PACKAGE_GEN, "/identityconstraint/"));
        Set set = this._namespaces;
        StringBuffer stringBuffer = new StringBuffer("schema");
        stringBuffer.append(METADATA_PACKAGE_GEN);
        stringBuffer.append("/namespace/");
        savePointersForNamespaces(set, stringBuffer.toString());
        Set setKeySet = this._typeRefsByClassname.keySet();
        StringBuffer stringBuffer2 = new StringBuffer("schema");
        stringBuffer2.append(METADATA_PACKAGE_GEN);
        stringBuffer2.append("/javaname/");
        savePointersForClassnames(setKeySet, stringBuffer2.toString());
        savePointersForComponents(redefinedModelGroups(), f.f(new StringBuffer("schema"), METADATA_PACKAGE_GEN, "/redefinedmodelgroup/"));
        savePointersForComponents(redefinedAttributeGroups(), f.f(new StringBuffer("schema"), METADATA_PACKAGE_GEN, "/redefinedattributegroup/"));
        savePointersForComponents(redefinedGlobalTypes(), f.f(new StringBuffer("schema"), METADATA_PACKAGE_GEN, "/redefinedtype/"));
    }

    public void savePointersForClassnames(Set set, String str) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            StringBuffer stringBufferJ = C0594m2.j(str);
            stringBufferJ.append(str2.replace(NameUtil.PERIOD, '/'));
            savePointerFile(stringBufferJ.toString(), this._name);
        }
    }

    public void savePointersForComponents(SchemaComponent[] schemaComponentArr, String str) {
        for (SchemaComponent schemaComponent : schemaComponentArr) {
            StringBuffer stringBufferJ = C0594m2.j(str);
            stringBufferJ.append(QNameHelper.hexsafedir(schemaComponent.getName()));
            savePointerFile(stringBufferJ.toString(), this._name);
        }
    }

    public void savePointersForNamespaces(Set set, String str) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            StringBuffer stringBufferJ = C0594m2.j(str);
            stringBufferJ.append(QNameHelper.hexsafedir(new QName(str2, "xmlns")));
            savePointerFile(stringBufferJ.toString(), this._name);
        }
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public void saveToDirectory(File file) {
        save(new FilerImpl(file, null, null, false, false));
    }

    public void saveType(SchemaType schemaType) {
        String strHandleForType = this._localHandles.handleForType(schemaType);
        XsbReader xsbReader = new XsbReader(strHandleForType);
        xsbReader.writeTypeData(schemaType);
        xsbReader.writeRealHeader(strHandleForType, 2);
        xsbReader.writeTypeData(schemaType);
        xsbReader.writeEnd();
    }

    public void saveTypesRecursively(SchemaType[] schemaTypeArr) {
        for (int i10 = 0; i10 < schemaTypeArr.length; i10++) {
            if (schemaTypeArr[i10].getTypeSystem() == getTypeSystem()) {
                saveType(schemaTypeArr[i10]);
                saveTypesRecursively(schemaTypeArr[i10].getAnonymousTypes());
            }
        }
    }

    public void setDependencies(SchemaDependencies schemaDependencies) {
        this._deps = schemaDependencies;
    }

    public void setIncomplete(boolean z4) {
        this._incomplete = z4;
    }

    @Override // org.apache.xmlbeans.SchemaTypeLoader
    public SchemaType typeForClassname(String str) {
        SchemaType.Ref ref = (SchemaType.Ref) this._typeRefsByClassname.get(str);
        if (ref != null) {
            return ref.get();
        }
        return null;
    }

    @Override // org.apache.xmlbeans.SchemaTypeSystem
    public SchemaType typeForHandle(String str) {
        SchemaType schemaType;
        synchronized (this._resolvedHandles) {
            schemaType = (SchemaType) this._resolvedHandles.get(str);
        }
        return schemaType;
    }

    public SchemaTypeSystem typeSystemForName(String str) {
        String str2 = this._name;
        if (str2 == null || !str.equals(str2)) {
            return null;
        }
        return this;
    }

    private Map buildTypeRefsByClassname(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str : map.keySet()) {
            linkedHashMap.put(str, ((SchemaType) map.get(str)).getRef());
        }
        return linkedHashMap;
    }

    public SchemaTypeSystemImpl(ResourceLoader resourceLoader, String str, SchemaTypeLoader schemaTypeLoader) throws Throwable {
        this._name = str;
        this._basePackage = nameToPathString(str);
        this._linker = schemaTypeLoader;
        this._resourceLoader = resourceLoader;
        try {
            initFromHeader();
        } catch (Error e) {
            XBeanDebug.logException(e);
            throw e;
        } catch (RuntimeException e2) {
            XBeanDebug.logException(e2);
            throw e2;
        }
    }

    public class XsbReader {
        static final /* synthetic */ boolean $assertionsDisabled;
        int _actualfiletype;
        String _handle;
        DataInputStream _input;
        private int _majorver;
        private int _minorver;
        DataOutputStream _output;
        private int _releaseno;
        StringPool _stringPool;

        static {
            if (SchemaTypeSystemImpl.class$org$apache$xmlbeans$impl$schema$SchemaTypeSystemImpl == null) {
                SchemaTypeSystemImpl.class$org$apache$xmlbeans$impl$schema$SchemaTypeSystemImpl = SchemaTypeSystemImpl.class$("org.apache.xmlbeans.impl.schema.SchemaTypeSystemImpl");
            }
            $assertionsDisabled = true;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public XsbReader(String str, int i10) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(SchemaTypeSystemImpl.this._basePackage);
            stringBuffer.append(str);
            stringBuffer.append(".xsb");
            String string = stringBuffer.toString();
            InputStream loaderStream = getLoaderStream(string);
            if (loaderStream == null) {
                throw new SchemaTypeLoaderException(W.f("XML-BEANS compiled schema: Could not locate compiled schema resource ", string), SchemaTypeSystemImpl.this._name, str, 0);
            }
            this._input = new DataInputStream(loaderStream);
            this._handle = str;
            if (readInt() != -629491010) {
                throw new SchemaTypeLoaderException("XML-BEANS compiled schema: Wrong magic cookie", SchemaTypeSystemImpl.this._name, str, 1);
            }
            this._majorver = readShort();
            int i11 = readShort();
            this._minorver = i11;
            if (this._majorver != 2) {
                StringBuffer stringBuffer2 = new StringBuffer("XML-BEANS compiled schema: Wrong major version - expecting 2, got ");
                stringBuffer2.append(this._majorver);
                throw new SchemaTypeLoaderException(stringBuffer2.toString(), SchemaTypeSystemImpl.this._name, str, 2);
            }
            if (i11 > 24) {
                StringBuffer stringBuffer3 = new StringBuffer("XML-BEANS compiled schema: Incompatible minor version - expecting up to 24, got ");
                stringBuffer3.append(this._minorver);
                throw new SchemaTypeLoaderException(stringBuffer3.toString(), SchemaTypeSystemImpl.this._name, str, 3);
            }
            if (i11 < 14) {
                StringBuffer stringBuffer4 = new StringBuffer("XML-BEANS compiled schema: Incompatible minor version - expecting at least 14, got ");
                stringBuffer4.append(this._minorver);
                throw new SchemaTypeLoaderException(stringBuffer4.toString(), SchemaTypeSystemImpl.this._name, str, 3);
            }
            if (atLeast(2, 18, 0)) {
                this._releaseno = readShort();
            }
            int i12 = readShort();
            if (i12 == i10 || i10 == 65535) {
                StringPool stringPool = new StringPool(this._handle, SchemaTypeSystemImpl.this._name);
                this._stringPool = stringPool;
                stringPool.readFrom(this._input);
                this._actualfiletype = i12;
                return;
            }
            StringBuffer stringBuffer5 = new StringBuffer("XML-BEANS compiled schema: File has the wrong type - expecting type ");
            stringBuffer5.append(i10);
            stringBuffer5.append(", got type ");
            stringBuffer5.append(i12);
            throw new SchemaTypeLoaderException(stringBuffer5.toString(), SchemaTypeSystemImpl.this._name, str, 4);
        }

        public boolean atLeast(int i10, int i11, int i12) {
            int i13 = this._majorver;
            if (i13 > i10) {
                return true;
            }
            if (i13 < i10) {
                return false;
            }
            int i14 = this._minorver;
            if (i14 > i11) {
                return true;
            }
            return i14 >= i11 && this._releaseno >= i12;
        }

        public boolean atMost(int i10, int i11, int i12) {
            int i13 = this._majorver;
            if (i13 > i10) {
                return false;
            }
            if (i13 < i10) {
                return true;
            }
            int i14 = this._minorver;
            if (i14 > i11) {
                return false;
            }
            return i14 < i11 || this._releaseno <= i12;
        }

        public void checkContainerNotNull(SchemaContainer schemaContainer, QName qName) {
            if (schemaContainer != null) {
                return;
            }
            StringBuffer stringBuffer = new StringBuffer("Loading of resource ");
            stringBuffer.append(SchemaTypeSystemImpl.this._name);
            stringBuffer.append(NameUtil.PERIOD);
            stringBuffer.append(this._handle);
            stringBuffer.append("failed, information from ");
            stringBuffer.append(SchemaTypeSystemImpl.this._name);
            stringBuffer.append(".index.xsb is  out of sync (or conflicting index files found)");
            throw new LinkageError(stringBuffer.toString());
        }

        public int fileTypeFromComponentType(int i10) {
            if (i10 == 0) {
                return 2;
            }
            if (i10 == 1) {
                return 3;
            }
            if (i10 == 3) {
                return 4;
            }
            if (i10 == 4) {
                return 7;
            }
            if (i10 == 5) {
                return 8;
            }
            if (i10 == 6) {
                return 6;
            }
            throw new IllegalStateException("Unexpected component type");
        }

        public SchemaGlobalAttribute finishLoadingAttribute() {
            try {
                try {
                    try {
                        QName qName = readQName();
                        SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(qName.getNamespaceURI());
                        checkContainerNotNull(container, qName);
                        SchemaGlobalAttributeImpl schemaGlobalAttributeImpl = new SchemaGlobalAttributeImpl(container);
                        loadAttribute(schemaGlobalAttributeImpl, qName, container);
                        schemaGlobalAttributeImpl.setFilename(readString());
                        return schemaGlobalAttributeImpl;
                    } catch (Exception e) {
                        throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e);
                    }
                } catch (SchemaTypeLoaderException e2) {
                    throw e2;
                }
            } finally {
                readEnd();
            }
        }

        public SchemaAttributeGroup finishLoadingAttributeGroup() {
            QName qName = readQName();
            SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(qName.getNamespaceURI());
            checkContainerNotNull(container, qName);
            SchemaAttributeGroupImpl schemaAttributeGroupImpl = new SchemaAttributeGroupImpl(container);
            try {
                try {
                    try {
                        schemaAttributeGroupImpl.init(qName, readString(), readShort() == 1, atLeast(2, 22, 0) ? readString() : null, atLeast(2, 15, 0) && readShort() == 1, AttributeGroupDocument.Factory.parse(readString()).getAttributeGroup(), readAnnotation(container), null);
                        if (atLeast(2, 21, 0)) {
                            schemaAttributeGroupImpl.setFilename(readString());
                        }
                        readEnd();
                        return schemaAttributeGroupImpl;
                    } catch (Exception e) {
                        throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e);
                    }
                } catch (SchemaTypeLoaderException e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                readEnd();
                throw th2;
            }
        }

        public SchemaGlobalElement finishLoadingElement() {
            try {
                try {
                    int i10 = readShort();
                    if (i10 != 4) {
                        throw new SchemaTypeLoaderException("Wrong particle type ", SchemaTypeSystemImpl.this._name, this._handle, 11);
                    }
                    int i11 = readShort();
                    BigInteger bigInteger = readBigInteger();
                    BigInteger bigInteger2 = readBigInteger();
                    QNameSet qNameSet = readQNameSet();
                    QName qName = readQName();
                    SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(qName.getNamespaceURI());
                    checkContainerNotNull(container, qName);
                    SchemaGlobalElementImpl schemaGlobalElementImpl = new SchemaGlobalElementImpl(container);
                    schemaGlobalElementImpl.setParticleType(i10);
                    schemaGlobalElementImpl.setMinOccurs(bigInteger);
                    schemaGlobalElementImpl.setMaxOccurs(bigInteger2);
                    boolean z4 = true;
                    schemaGlobalElementImpl.setTransitionRules(qNameSet, (i11 & 1) != 0);
                    schemaGlobalElementImpl.setNameAndTypeRef(qName, readTypeRef());
                    schemaGlobalElementImpl.setDefault(readString(), (i11 & 4) != 0, null);
                    if (atLeast(2, 16, 0)) {
                        schemaGlobalElementImpl.setDefaultValue(readXmlValueObject());
                    }
                    schemaGlobalElementImpl.setNillable((i11 & 8) != 0);
                    schemaGlobalElementImpl.setBlock((i11 & 16) != 0, (i11 & 32) != 0, (i11 & 64) != 0);
                    schemaGlobalElementImpl.setWsdlArrayType(readSOAPArrayType());
                    schemaGlobalElementImpl.setAbstract((i11 & 128) != 0);
                    schemaGlobalElementImpl.setAnnotation(readAnnotation(container));
                    boolean z7 = (i11 & 256) != 0;
                    if ((i11 & 512) == 0) {
                        z4 = false;
                    }
                    schemaGlobalElementImpl.setFinal(z7, z4);
                    if (atLeast(2, 17, 0)) {
                        schemaGlobalElementImpl.setSubstitutionGroup((SchemaGlobalElement.Ref) readHandle());
                    }
                    int i12 = readShort();
                    for (int i13 = 0; i13 < i12; i13++) {
                        schemaGlobalElementImpl.addSubstitutionGroupMember(readQName());
                    }
                    int i14 = readShort();
                    SchemaIdentityConstraint.Ref[] refArr = new SchemaIdentityConstraint.Ref[i14];
                    for (int i15 = 0; i15 < i14; i15++) {
                        refArr[i15] = (SchemaIdentityConstraint.Ref) readHandle();
                    }
                    schemaGlobalElementImpl.setIdentityConstraints(refArr);
                    schemaGlobalElementImpl.setFilename(readString());
                    readEnd();
                    return schemaGlobalElementImpl;
                } catch (SchemaTypeLoaderException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, null, 14, e2);
                }
            } catch (Throwable th2) {
                readEnd();
                throw th2;
            }
        }

        public SchemaIdentityConstraint finishLoadingIdentityConstraint() {
            try {
                try {
                    try {
                        QName qName = readQName();
                        SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(qName.getNamespaceURI());
                        checkContainerNotNull(container, qName);
                        SchemaIdentityConstraintImpl schemaIdentityConstraintImpl = new SchemaIdentityConstraintImpl(container);
                        schemaIdentityConstraintImpl.setName(qName);
                        schemaIdentityConstraintImpl.setConstraintCategory(readShort());
                        schemaIdentityConstraintImpl.setSelector(readString());
                        schemaIdentityConstraintImpl.setAnnotation(readAnnotation(container));
                        int i10 = readShort();
                        String[] strArr = new String[i10];
                        for (int i11 = 0; i11 < i10; i11++) {
                            strArr[i11] = readString();
                        }
                        schemaIdentityConstraintImpl.setFields(strArr);
                        if (schemaIdentityConstraintImpl.getConstraintCategory() == 2) {
                            schemaIdentityConstraintImpl.setReferencedKey((SchemaIdentityConstraint.Ref) readHandle());
                        }
                        int i12 = readShort();
                        HashMap map = new HashMap();
                        for (int i13 = 0; i13 < i12; i13++) {
                            map.put(readString(), readString());
                        }
                        schemaIdentityConstraintImpl.setNSMap(map);
                        if (atLeast(2, 21, 0)) {
                            schemaIdentityConstraintImpl.setFilename(readString());
                        }
                        readEnd();
                        return schemaIdentityConstraintImpl;
                    } catch (SchemaTypeLoaderException e) {
                        throw e;
                    }
                } catch (Exception e2) {
                    throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e2);
                }
            } catch (Throwable th2) {
                readEnd();
                throw th2;
            }
        }

        public SchemaModelGroup finishLoadingModelGroup() {
            QName qName = readQName();
            SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(qName.getNamespaceURI());
            checkContainerNotNull(container, qName);
            SchemaModelGroupImpl schemaModelGroupImpl = new SchemaModelGroupImpl(container);
            try {
                try {
                    try {
                        schemaModelGroupImpl.init(qName, readString(), readShort() == 1, atLeast(2, 22, 0) ? readString() : null, atLeast(2, 22, 0) ? readString() : null, atLeast(2, 15, 0) && readShort() == 1, GroupDocument.Factory.parse(readString()).getGroup(), readAnnotation(container), null);
                        if (atLeast(2, 21, 0)) {
                            schemaModelGroupImpl.setFilename(readString());
                        }
                        readEnd();
                        return schemaModelGroupImpl;
                    } catch (Exception e) {
                        throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e);
                    }
                } catch (SchemaTypeLoaderException e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                readEnd();
                throw th2;
            }
        }

        public SchemaType finishLoadingType() {
            int i10;
            QName attributeTypeAttributeName;
            int i11;
            SchemaParticle schemaParticle;
            LinkedHashMap linkedHashMap;
            SchemaParticle schemaParticle2;
            int i12;
            String str = "";
            try {
                try {
                    try {
                        int i13 = 1;
                        SchemaTypeImpl schemaTypeImpl = new SchemaTypeImpl(SchemaTypeSystemImpl.this.getContainerNonNull(""), true);
                        schemaTypeImpl.setName(readQName());
                        schemaTypeImpl.setOuterSchemaTypeRef(readTypeRef());
                        schemaTypeImpl.setBaseDepth(readShort());
                        schemaTypeImpl.setBaseTypeRef(readTypeRef());
                        schemaTypeImpl.setDerivationType(readShort());
                        schemaTypeImpl.setAnnotation(readAnnotation(null));
                        int i14 = readShort();
                        if (i14 == 1) {
                            schemaTypeImpl.setContainerFieldRef(readHandle());
                        } else if (i14 == 2) {
                            schemaTypeImpl.setContainerFieldIndex((short) 1, readShort());
                        } else if (i14 == 3) {
                            schemaTypeImpl.setContainerFieldIndex((short) 2, readShort());
                        }
                        String string = readString();
                        if (string == null) {
                            string = "";
                        }
                        schemaTypeImpl.setFullJavaName(string);
                        String string2 = readString();
                        if (string2 != null) {
                            str = string2;
                        }
                        schemaTypeImpl.setFullJavaImplName(str);
                        schemaTypeImpl.setAnonymousTypeRefs(readTypeRefArray());
                        schemaTypeImpl.setAnonymousUnionMemberOrdinal(readShort());
                        int i15 = readInt();
                        boolean z4 = (i15 & 1) == 0;
                        schemaTypeImpl.setCompiled((i15 & 2048) != 0);
                        schemaTypeImpl.setDocumentType((i15 & 2) != 0);
                        schemaTypeImpl.setAttributeType((524288 & i15) != 0);
                        schemaTypeImpl.setSimpleType(!z4);
                        if (z4) {
                            schemaTypeImpl.setAbstractFinal((262144 & i15) != 0, (i15 & 16384) != 0, (i15 & 32768) != 0, (i15 & 131072) != 0, (i15 & 65536) != 0);
                            schemaTypeImpl.setBlock((i15 & 4096) != 0, (i15 & 8192) != 0);
                            schemaTypeImpl.setOrderSensitive((i15 & 512) != 0);
                            int i16 = readShort();
                            schemaTypeImpl.setComplexTypeVariety(i16);
                            if (atLeast(2, 23, 0)) {
                                schemaTypeImpl.setContentBasedOnTypeRef(readTypeRef());
                            }
                            SchemaAttributeModelImpl schemaAttributeModelImpl = new SchemaAttributeModelImpl();
                            int i17 = readShort();
                            for (int i18 = 0; i18 < i17; i18++) {
                                schemaAttributeModelImpl.addAttribute(readAttributeData());
                            }
                            schemaAttributeModelImpl.setWildcardSet(readQNameSet());
                            schemaAttributeModelImpl.setWildcardProcess(readShort());
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            int i19 = readShort();
                            for (int i20 = 0; i20 < i19; i20++) {
                                SchemaProperty propertyData = readPropertyData();
                                if (!propertyData.isAttribute()) {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.append("Attribute property ");
                                    stringBuffer.append(i20);
                                    stringBuffer.append(" is not an attribute");
                                    throw new SchemaTypeLoaderException(stringBuffer.toString(), SchemaTypeSystemImpl.this._name, this._handle, 6);
                                }
                                linkedHashMap2.put(propertyData.getName(), propertyData);
                            }
                            if (i16 == 3 || i16 == 4) {
                                i11 = readShort();
                                SchemaParticle[] particleArray = readParticleArray();
                                if (particleArray.length == 1) {
                                    schemaParticle = particleArray[0];
                                } else {
                                    if (particleArray.length != 0) {
                                        throw new SchemaTypeLoaderException("Content model not well-formed", SchemaTypeSystemImpl.this._name, this._handle, 7);
                                    }
                                    schemaParticle = null;
                                }
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                int i21 = readShort();
                                int i22 = 0;
                                while (i22 < i21) {
                                    SchemaProperty propertyData2 = readPropertyData();
                                    if (propertyData2.isAttribute()) {
                                        StringBuffer stringBuffer2 = new StringBuffer();
                                        stringBuffer2.append("Element property ");
                                        stringBuffer2.append(i22);
                                        stringBuffer2.append(" is not an element");
                                        throw new SchemaTypeLoaderException(stringBuffer2.toString(), SchemaTypeSystemImpl.this._name, this._handle, 6);
                                    }
                                    linkedHashMap3.put(propertyData2.getName(), propertyData2);
                                    i22++;
                                    i13 = 1;
                                }
                                linkedHashMap = linkedHashMap3;
                                int i23 = i13;
                                schemaParticle2 = schemaParticle;
                                i12 = i23;
                            } else {
                                i12 = 1;
                                i11 = 0;
                                schemaParticle2 = null;
                                linkedHashMap = null;
                            }
                            schemaTypeImpl.setContentModel(schemaParticle2, schemaAttributeModelImpl, linkedHashMap, linkedHashMap2, i11 == i12);
                            StscComplexTypeResolver.WildcardResult wildcardResultSummarizeEltWildcards = StscComplexTypeResolver.summarizeEltWildcards(schemaParticle2);
                            StscComplexTypeResolver.WildcardResult wildcardResultSummarizeAttrWildcards = StscComplexTypeResolver.summarizeAttrWildcards(schemaAttributeModelImpl);
                            schemaTypeImpl.setWildcardSummary(wildcardResultSummarizeEltWildcards.typedWildcards, wildcardResultSummarizeEltWildcards.hasWildcards, wildcardResultSummarizeAttrWildcards.typedWildcards, wildcardResultSummarizeAttrWildcards.hasWildcards);
                            i10 = i16;
                        } else {
                            i10 = 0;
                        }
                        if (!z4 || i10 == 2) {
                            int i24 = readShort();
                            schemaTypeImpl.setSimpleTypeVariety(i24);
                            boolean z7 = (i15 & 64) != 0;
                            schemaTypeImpl.setOrdered((i15 & 4) != 0 ? 0 : (i15 & 1024) != 0 ? 2 : 1);
                            schemaTypeImpl.setBounded((i15 & 8) != 0);
                            schemaTypeImpl.setFinite((i15 & 16) != 0);
                            schemaTypeImpl.setNumeric((i15 & 32) != 0);
                            schemaTypeImpl.setUnionOfLists((i15 & 128) != 0);
                            schemaTypeImpl.setSimpleFinal((i15 & 32768) != 0, (i15 & 131072) != 0, (i15 & 65536) != 0);
                            XmlValueRef[] xmlValueRefArr = new XmlValueRef[12];
                            boolean[] zArr = new boolean[12];
                            int i25 = readShort();
                            for (int i26 = 0; i26 < i25; i26++) {
                                int i27 = readShort();
                                xmlValueRefArr[i27] = readXmlValueObject();
                                zArr[i27] = readShort() == 1;
                            }
                            schemaTypeImpl.setBasicFacets(xmlValueRefArr, zArr);
                            schemaTypeImpl.setWhiteSpaceRule(readShort());
                            schemaTypeImpl.setPatternFacet((i15 & 256) != 0);
                            int i28 = readShort();
                            RegularExpression[] regularExpressionArr = new RegularExpression[i28];
                            for (int i29 = 0; i29 < i28; i29++) {
                                regularExpressionArr[i29] = new RegularExpression(readString(), "X");
                            }
                            schemaTypeImpl.setPatterns(regularExpressionArr);
                            int i30 = readShort();
                            XmlValueRef[] xmlValueRefArr2 = new XmlValueRef[i30];
                            for (int i31 = 0; i31 < i30; i31++) {
                                xmlValueRefArr2[i31] = readXmlValueObject();
                            }
                            if (i30 == 0) {
                                xmlValueRefArr2 = null;
                            }
                            schemaTypeImpl.setEnumerationValues(xmlValueRefArr2);
                            schemaTypeImpl.setBaseEnumTypeRef(readTypeRef());
                            if (z7) {
                                int i32 = readShort();
                                SchemaStringEnumEntry[] schemaStringEnumEntryArr = new SchemaStringEnumEntry[i32];
                                for (int i33 = 0; i33 < i32; i33++) {
                                    schemaStringEnumEntryArr[i33] = new SchemaStringEnumEntryImpl(readString(), readShort(), readString());
                                }
                                schemaTypeImpl.setStringEnumEntries(schemaStringEnumEntryArr);
                            }
                            if (i24 == 1) {
                                schemaTypeImpl.setPrimitiveTypeRef(readTypeRef());
                                schemaTypeImpl.setDecimalSize(readInt());
                            } else if (i24 == 2) {
                                schemaTypeImpl.setPrimitiveTypeRef(BuiltinSchemaTypeSystem.ST_ANY_SIMPLE.getRef());
                                schemaTypeImpl.setUnionMemberTypeRefs(readTypeRefArray());
                            } else {
                                if (i24 != 3) {
                                    throw new SchemaTypeLoaderException("Simple type does not have a recognized variety", SchemaTypeSystemImpl.this._name, this._handle, 8);
                                }
                                schemaTypeImpl.setPrimitiveTypeRef(BuiltinSchemaTypeSystem.ST_ANY_SIMPLE.getRef());
                                schemaTypeImpl.setListItemTypeRef(readTypeRef());
                            }
                        }
                        schemaTypeImpl.setFilename(readString());
                        if (schemaTypeImpl.getName() != null) {
                            SchemaContainer container = SchemaTypeSystemImpl.this.getContainer(schemaTypeImpl.getName().getNamespaceURI());
                            checkContainerNotNull(container, schemaTypeImpl.getName());
                            schemaTypeImpl.setContainer(container);
                        } else if (schemaTypeImpl.isDocumentType()) {
                            QName documentElementName = schemaTypeImpl.getDocumentElementName();
                            if (documentElementName != null) {
                                SchemaContainer container2 = SchemaTypeSystemImpl.this.getContainer(documentElementName.getNamespaceURI());
                                checkContainerNotNull(container2, documentElementName);
                                schemaTypeImpl.setContainer(container2);
                            }
                        } else if (schemaTypeImpl.isAttributeType() && (attributeTypeAttributeName = schemaTypeImpl.getAttributeTypeAttributeName()) != null) {
                            SchemaContainer container3 = SchemaTypeSystemImpl.this.getContainer(attributeTypeAttributeName.getNamespaceURI());
                            checkContainerNotNull(container3, attributeTypeAttributeName);
                            schemaTypeImpl.setContainer(container3);
                        }
                        readEnd();
                        return schemaTypeImpl;
                    } catch (Exception e) {
                        throw new SchemaTypeLoaderException("Cannot load type from typesystem", SchemaTypeSystemImpl.this._name, this._handle, 14, e);
                    }
                } catch (SchemaTypeLoaderException e2) {
                    throw e2;
                }
            } catch (Throwable th2) {
                readEnd();
                throw th2;
            }
        }

        public int getActualFiletype() {
            return this._actualfiletype;
        }

        public InputStream getLoaderStream(String str) {
            return SchemaTypeSystemImpl.this._resourceLoader.getResourceAsStream(str);
        }

        public OutputStream getSaverStream(String str) {
            try {
                return SchemaTypeSystemImpl.this._filer.createBinaryFile(str);
            } catch (IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
            }
        }

        public void loadAttribute(SchemaLocalAttributeImpl schemaLocalAttributeImpl, QName qName, SchemaContainer schemaContainer) {
            schemaLocalAttributeImpl.init(qName, readTypeRef(), readShort(), readString(), null, atLeast(2, 16, 0) ? readXmlValueObject() : null, readShort() == 1, readSOAPArrayType(), readAnnotation(schemaContainer), null);
        }

        public void loadParticle(SchemaParticleImpl schemaParticleImpl, int i10) {
            int i11 = readShort();
            schemaParticleImpl.setParticleType(i10);
            schemaParticleImpl.setMinOccurs(readBigInteger());
            schemaParticleImpl.setMaxOccurs(readBigInteger());
            schemaParticleImpl.setTransitionRules(readQNameSet(), (i11 & 1) != 0);
            if (i10 == 1 || i10 == 2 || i10 == 3) {
                schemaParticleImpl.setParticleChildren(readParticleArray());
                return;
            }
            if (i10 != 4) {
                if (i10 != 5) {
                    throw new SchemaTypeLoaderException("Unrecognized particle type ", SchemaTypeSystemImpl.this._name, this._handle, 11);
                }
                schemaParticleImpl.setWildcardSet(readQNameSet());
                schemaParticleImpl.setWildcardProcess(readShort());
                return;
            }
            SchemaLocalElementImpl schemaLocalElementImpl = (SchemaLocalElementImpl) schemaParticleImpl;
            schemaLocalElementImpl.setNameAndTypeRef(readQName(), readTypeRef());
            schemaLocalElementImpl.setDefault(readString(), (i11 & 4) != 0, null);
            if (atLeast(2, 16, 0)) {
                schemaLocalElementImpl.setDefaultValue(readXmlValueObject());
            }
            schemaLocalElementImpl.setNillable((i11 & 8) != 0);
            schemaLocalElementImpl.setBlock((i11 & 16) != 0, (i11 & 32) != 0, (i11 & 64) != 0);
            schemaLocalElementImpl.setWsdlArrayType(readSOAPArrayType());
            schemaLocalElementImpl.setAbstract((i11 & 128) != 0);
            schemaLocalElementImpl.setAnnotation(readAnnotation(null));
            int i12 = readShort();
            SchemaIdentityConstraint.Ref[] refArr = new SchemaIdentityConstraint.Ref[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                refArr[i13] = (SchemaIdentityConstraint.Ref) readHandle();
            }
            schemaLocalElementImpl.setIdentityConstraints(refArr);
        }

        public SchemaAnnotation readAnnotation(SchemaContainer schemaContainer) {
            int i10;
            if (!atLeast(2, 19, 0) || (i10 = readInt()) == -1) {
                return null;
            }
            SchemaAnnotation.Attribute[] attributeArr = new SchemaAnnotation.Attribute[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                attributeArr[i11] = new SchemaAnnotationImpl.AttributeImpl(readQName(), readString(), atLeast(2, 24, 0) ? readString() : null);
            }
            int i12 = readInt();
            String[] strArr = new String[i12];
            for (int i13 = 0; i13 < i12; i13++) {
                strArr[i13] = readString();
            }
            int i14 = readInt();
            String[] strArr2 = new String[i14];
            for (int i15 = 0; i15 < i14; i15++) {
                strArr2[i15] = readString();
            }
            return new SchemaAnnotationImpl(schemaContainer, strArr2, strArr, attributeArr);
        }

        public List readAnnotations() {
            int i10 = readInt();
            ArrayList arrayList = new ArrayList(i10);
            SchemaContainer containerNonNull = SchemaTypeSystemImpl.this.getContainerNonNull("");
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(readAnnotation(containerNonNull));
            }
            return arrayList;
        }

        public SchemaLocalAttribute readAttributeData() {
            SchemaLocalAttributeImpl schemaLocalAttributeImpl = new SchemaLocalAttributeImpl();
            loadAttribute(schemaLocalAttributeImpl, readQName(), null);
            return schemaLocalAttributeImpl;
        }

        public BigInteger readBigInteger() {
            byte[] byteArray = readByteArray();
            if (byteArray.length == 0) {
                return null;
            }
            return (byteArray.length == 1 && byteArray[0] == 0) ? BigInteger.ZERO : (byteArray.length == 1 && byteArray[0] == 1) ? BigInteger.ONE : new BigInteger(byteArray);
        }

        public byte[] readByteArray() {
            try {
                byte[] bArr = new byte[this._input.readShort()];
                this._input.readFully(bArr);
                return bArr;
            } catch (IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
            }
        }

        public Map readClassnameRefMap() {
            HashMap map = new HashMap();
            int i10 = readShort();
            for (int i11 = 0; i11 < i10; i11++) {
                map.put(readString(), readHandle());
            }
            return map;
        }

        public double readDouble() {
            try {
                return this._input.readDouble();
            } catch (IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
            }
        }

        public void readEnd() {
            try {
                DataInputStream dataInputStream = this._input;
                if (dataInputStream != null) {
                    dataInputStream.close();
                }
            } catch (IOException unused) {
            }
            this._input = null;
            this._stringPool = null;
            this._handle = null;
        }

        public void readExtensionsList() {
            int i10 = readShort();
            if (!$assertionsDisabled && i10 != 0) {
                throw new AssertionError();
            }
            for (int i11 = 0; i11 < i10; i11++) {
                readString();
                readString();
                readString();
            }
        }

        public SchemaComponent.Ref readHandle() {
            String string = readString();
            if (string == null) {
                return null;
            }
            if (string.charAt(0) != '_') {
                return SchemaTypeSystemImpl.this._localHandles.refForHandle(string);
            }
            char cCharAt = string.charAt(2);
            if (cCharAt == 'A') {
                return SchemaTypeSystemImpl.this._linker.findAttributeRef(QNameHelper.forPretty(string, 4));
            }
            if (cCharAt == 'I') {
                return ((SchemaType) BuiltinSchemaTypeSystem.get().resolveHandle(string)).getRef();
            }
            if (cCharAt == 'Y') {
                SchemaType schemaTypeTypeForSignature = SchemaTypeSystemImpl.this._linker.typeForSignature(string.substring(4));
                if (schemaTypeTypeForSignature != null) {
                    return schemaTypeTypeForSignature.getRef();
                }
                throw new SchemaTypeLoaderException("Cannot resolve type for handle ".concat(string), SchemaTypeSystemImpl.this._name, this._handle, 13);
            }
            if (cCharAt == 'D') {
                return SchemaTypeSystemImpl.this._linker.findIdentityConstraintRef(QNameHelper.forPretty(string, 4));
            }
            if (cCharAt == 'E') {
                return SchemaTypeSystemImpl.this._linker.findElementRef(QNameHelper.forPretty(string, 4));
            }
            switch (cCharAt) {
                case 'M':
                    return SchemaTypeSystemImpl.this._linker.findModelGroupRef(QNameHelper.forPretty(string, 4));
                case 'N':
                    return SchemaTypeSystemImpl.this._linker.findAttributeGroupRef(QNameHelper.forPretty(string, 4));
                case 'O':
                    return SchemaTypeSystemImpl.this._linker.findDocumentTypeRef(QNameHelper.forPretty(string, 4));
                default:
                    switch (cCharAt) {
                        case 'R':
                            SchemaGlobalAttribute schemaGlobalAttributeFindAttribute = SchemaTypeSystemImpl.this._linker.findAttribute(QNameHelper.forPretty(string, 4));
                            if (schemaGlobalAttributeFindAttribute != null) {
                                return schemaGlobalAttributeFindAttribute.getType().getRef();
                            }
                            throw new SchemaTypeLoaderException("Cannot resolve attribute for handle ".concat(string), SchemaTypeSystemImpl.this._name, this._handle, 13);
                        case 'S':
                            SchemaGlobalElement schemaGlobalElementFindElement = SchemaTypeSystemImpl.this._linker.findElement(QNameHelper.forPretty(string, 4));
                            if (schemaGlobalElementFindElement != null) {
                                return schemaGlobalElementFindElement.getType().getRef();
                            }
                            throw new SchemaTypeLoaderException("Cannot resolve element for handle ".concat(string), SchemaTypeSystemImpl.this._name, this._handle, 13);
                        case 'T':
                            return SchemaTypeSystemImpl.this._linker.findTypeRef(QNameHelper.forPretty(string, 4));
                        default:
                            throw new SchemaTypeLoaderException("Cannot resolve handle ".concat(string), SchemaTypeSystemImpl.this._name, this._handle, 13);
                    }
            }
        }

        public void readHandlePool(HandlePool handlePool) {
            Object ref;
            if (handlePool._handlesToRefs.size() != 0 || handlePool._started) {
                throw new IllegalStateException("Nonempty handle set before read");
            }
            int i10 = readShort();
            for (int i11 = 0; i11 < i10; i11++) {
                String string = readString();
                int i12 = readShort();
                if (i12 == 2) {
                    ref = new SchemaType.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), string);
                } else if (i12 == 3) {
                    ref = new SchemaGlobalElement.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), string);
                } else if (i12 == 4) {
                    ref = new SchemaGlobalAttribute.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), string);
                } else if (i12 == 6) {
                    ref = new SchemaModelGroup.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), string);
                } else if (i12 == 7) {
                    ref = new SchemaAttributeGroup.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), string);
                } else {
                    if (i12 != 8) {
                        throw new SchemaTypeLoaderException(androidx.appcompat.widget.a.f("Schema index has an unrecognized entry of type ", i12), SchemaTypeSystemImpl.this._name, string, 5);
                    }
                    ref = new SchemaIdentityConstraint.Ref(SchemaTypeSystemImpl.this.getTypeSystem(), string);
                }
                handlePool._handlesToRefs.put(string, ref);
            }
        }

        public int readInt() {
            try {
                return this._input.readInt();
            } catch (IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
            }
        }

        public Set readNamespaces() {
            HashSet hashSet = new HashSet();
            int i10 = readShort();
            for (int i11 = 0; i11 < i10; i11++) {
                hashSet.add(readString());
            }
            return hashSet;
        }

        public SchemaParticle[] readParticleArray() {
            int i10 = readShort();
            SchemaParticle[] schemaParticleArr = new SchemaParticle[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                schemaParticleArr[i11] = readParticleData();
            }
            return schemaParticleArr;
        }

        public SchemaParticle readParticleData() {
            int i10 = readShort();
            SchemaParticleImpl schemaParticleImpl = i10 != 4 ? new SchemaParticleImpl() : new SchemaLocalElementImpl();
            loadParticle(schemaParticleImpl, i10);
            return schemaParticleImpl;
        }

        public SchemaProperty readPropertyData() {
            SchemaPropertyImpl schemaPropertyImpl = new SchemaPropertyImpl();
            schemaPropertyImpl.setName(readQName());
            schemaPropertyImpl.setTypeRef(readTypeRef());
            int i10 = readShort();
            schemaPropertyImpl.setAttribute((i10 & 1) != 0);
            schemaPropertyImpl.setContainerTypeRef(readTypeRef());
            schemaPropertyImpl.setMinOccurs(readBigInteger());
            schemaPropertyImpl.setMaxOccurs(readBigInteger());
            schemaPropertyImpl.setNillable(readShort());
            schemaPropertyImpl.setDefault(readShort());
            schemaPropertyImpl.setFixed(readShort());
            schemaPropertyImpl.setDefaultText(readString());
            schemaPropertyImpl.setJavaPropertyName(readString());
            schemaPropertyImpl.setJavaTypeCode(readShort());
            schemaPropertyImpl.setExtendsJava(readTypeRef(), (i10 & 2) != 0, (i10 & 4) != 0, (i10 & 8) != 0);
            if (atMost(2, 19, 0)) {
                schemaPropertyImpl.setJavaSetterDelimiter(readQNameSet());
            }
            if (atLeast(2, 16, 0)) {
                schemaPropertyImpl.setDefaultValue(readXmlValueObject());
            }
            if (!schemaPropertyImpl.isAttribute() && atLeast(2, 17, 0)) {
                int i11 = readShort();
                LinkedHashSet linkedHashSet = new LinkedHashSet(i11);
                for (int i12 = 0; i12 < i11; i12++) {
                    linkedHashSet.add(readQName());
                }
                schemaPropertyImpl.setAcceptedNames(linkedHashSet);
            }
            schemaPropertyImpl.setImmutable();
            return schemaPropertyImpl;
        }

        public QName readQName() {
            String string = readString();
            String string2 = readString();
            if (string2 == null) {
                return null;
            }
            return new QName(string, string2);
        }

        public Map readQNameRefMap() {
            HashMap map = new HashMap();
            int i10 = readShort();
            for (int i11 = 0; i11 < i10; i11++) {
                map.put(readQName(), readHandle());
            }
            return map;
        }

        public List readQNameRefMapAsList(List list) {
            int i10 = readShort();
            ArrayList arrayList = new ArrayList(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                QName qName = readQName();
                arrayList.add(readHandle());
                list.add(qName);
            }
            return arrayList;
        }

        public QNameSet readQNameSet() {
            int i10 = readShort();
            HashSet hashSet = new HashSet();
            int i11 = readShort();
            for (int i12 = 0; i12 < i11; i12++) {
                hashSet.add(readString());
            }
            HashSet hashSet2 = new HashSet();
            int i13 = readShort();
            for (int i14 = 0; i14 < i13; i14++) {
                hashSet2.add(readQName());
            }
            HashSet hashSet3 = new HashSet();
            int i15 = readShort();
            for (int i16 = 0; i16 < i15; i16++) {
                hashSet3.add(readQName());
            }
            return i10 == 1 ? QNameSet.forSets(hashSet, null, hashSet2, hashSet3) : QNameSet.forSets(null, hashSet, hashSet3, hashSet2);
        }

        public SOAPArrayType readSOAPArrayType() {
            QName qName = readQName();
            String string = readString();
            if (qName == null) {
                return null;
            }
            return new SOAPArrayType(qName, string);
        }

        public int readShort() {
            try {
                return this._input.readUnsignedShort();
            } catch (IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
            }
        }

        public String readString() {
            return this._stringPool.stringForCode(readShort());
        }

        public SchemaType.Ref readTypeRef() {
            return (SchemaType.Ref) readHandle();
        }

        public SchemaType.Ref[] readTypeRefArray() {
            int i10 = readShort();
            SchemaType.Ref[] refArr = new SchemaType.Ref[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                refArr[i11] = readTypeRef();
            }
            return refArr;
        }

        public XmlValueRef readXmlValueObject() {
            SchemaType.Ref typeRef = readTypeRef();
            if (typeRef == null) {
                return null;
            }
            int i10 = readShort();
            if (i10 != 0) {
                if (i10 == 65535) {
                    int i11 = readShort();
                    ArrayList arrayList = new ArrayList();
                    writeShort(arrayList.size());
                    for (int i12 = 0; i12 < i11; i12++) {
                        arrayList.add(readXmlValueObject());
                    }
                    return new XmlValueRef(typeRef, arrayList);
                }
                switch (i10) {
                    case 2:
                    case 3:
                    case 6:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                        return new XmlValueRef(typeRef, readString());
                    case 4:
                    case 5:
                        return new XmlValueRef(typeRef, readByteArray());
                    case 7:
                    case 8:
                        return new XmlValueRef(typeRef, readQName());
                    case 9:
                    case 10:
                        return new XmlValueRef(typeRef, new Double(readDouble()));
                    default:
                        if (!$assertionsDisabled) {
                            throw new AssertionError();
                        }
                        break;
                }
            }
            return new XmlValueRef(typeRef, null);
        }

        public void writeAnnotation(SchemaAnnotation schemaAnnotation) {
            if (schemaAnnotation == null) {
                writeInt(-1);
                return;
            }
            SchemaAnnotation.Attribute[] attributes = schemaAnnotation.getAttributes();
            writeInt(attributes.length);
            for (int i10 = 0; i10 < attributes.length; i10++) {
                QName name = attributes[i10].getName();
                String value = attributes[i10].getValue();
                String valueUri = attributes[i10].getValueUri();
                writeQName(name);
                writeString(value);
                writeString(valueUri);
            }
            XmlObject[] userInformation = schemaAnnotation.getUserInformation();
            writeInt(userInformation.length);
            XmlOptions saveAggressiveNamespaces = new XmlOptions().setSaveOuter().setSaveAggressiveNamespaces();
            for (XmlObject xmlObject : userInformation) {
                writeString(xmlObject.xmlText(saveAggressiveNamespaces));
            }
            XmlObject[] applicationInformation = schemaAnnotation.getApplicationInformation();
            writeInt(applicationInformation.length);
            for (XmlObject xmlObject2 : applicationInformation) {
                writeString(xmlObject2.xmlText(saveAggressiveNamespaces));
            }
        }

        public void writeAnnotations(SchemaAnnotation[] schemaAnnotationArr) {
            writeInt(schemaAnnotationArr.length);
            for (SchemaAnnotation schemaAnnotation : schemaAnnotationArr) {
                writeAnnotation(schemaAnnotation);
            }
        }

        public void writeAttributeData(SchemaLocalAttribute schemaLocalAttribute) {
            writeQName(schemaLocalAttribute.getName());
            writeType(schemaLocalAttribute.getType());
            writeShort(schemaLocalAttribute.getUse());
            writeString(schemaLocalAttribute.getDefaultText());
            writeXmlValueObject(schemaLocalAttribute.getDefaultValue());
            writeShort(schemaLocalAttribute.isFixed() ? 1 : 0);
            writeSOAPArrayType(((SchemaWSDLArrayType) schemaLocalAttribute).getWSDLArrayType());
            writeAnnotation(schemaLocalAttribute.getAnnotation());
        }

        public void writeAttributeGroupData(SchemaAttributeGroup schemaAttributeGroup) {
            SchemaAttributeGroupImpl schemaAttributeGroupImpl = (SchemaAttributeGroupImpl) schemaAttributeGroup;
            writeQName(schemaAttributeGroupImpl.getName());
            writeString(schemaAttributeGroupImpl.getTargetNamespace());
            writeShort(schemaAttributeGroupImpl.getChameleonNamespace() != null ? 1 : 0);
            writeString(schemaAttributeGroupImpl.getFormDefault());
            writeShort(schemaAttributeGroupImpl.isRedefinition() ? 1 : 0);
            writeString(schemaAttributeGroupImpl.getParseObject().xmlText(new XmlOptions().setSaveOuter()));
            writeAnnotation(schemaAttributeGroupImpl.getAnnotation());
            writeString(schemaAttributeGroupImpl.getSourceName());
        }

        public void writeAttributeTypeMap(SchemaType[] schemaTypeArr) {
            writeShort(schemaTypeArr.length);
            for (int i10 = 0; i10 < schemaTypeArr.length; i10++) {
                writeQName(schemaTypeArr[i10].getAttributeTypeAttributeName());
                writeHandle(schemaTypeArr[i10]);
            }
        }

        public void writeBigInteger(BigInteger bigInteger) {
            if (bigInteger == null) {
                writeShort(0);
            } else if (bigInteger.signum() == 0) {
                writeByteArray(SchemaTypeSystemImpl.SINGLE_ZERO_BYTE);
            } else {
                writeByteArray(bigInteger.toByteArray());
            }
        }

        public void writeByteArray(byte[] bArr) {
            try {
                writeShort(bArr.length);
                DataOutputStream dataOutputStream = this._output;
                if (dataOutputStream != null) {
                    dataOutputStream.write(bArr);
                }
            } catch (IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
            }
        }

        public void writeClassnameMap(Map map) {
            writeShort(map.size());
            for (String str : map.keySet()) {
                writeString(str);
                writeHandle(((SchemaType.Ref) map.get(str)).get());
            }
        }

        public void writeDocumentTypeMap(SchemaType[] schemaTypeArr) {
            writeShort(schemaTypeArr.length);
            for (int i10 = 0; i10 < schemaTypeArr.length; i10++) {
                writeQName(schemaTypeArr[i10].getDocumentElementName());
                writeHandle(schemaTypeArr[i10]);
            }
        }

        public void writeDouble(double d) {
            DataOutputStream dataOutputStream = this._output;
            if (dataOutputStream != null) {
                try {
                    dataOutputStream.writeDouble(d);
                } catch (IOException e) {
                    throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
                }
            }
        }

        public void writeEnd() {
            try {
                DataOutputStream dataOutputStream = this._output;
                if (dataOutputStream != null) {
                    dataOutputStream.flush();
                    this._output.close();
                }
                this._output = null;
                this._stringPool = null;
                this._handle = null;
            } catch (IOException e) {
                throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
            }
        }

        public void writeHandle(SchemaComponent schemaComponent) {
            if (schemaComponent == null || schemaComponent.getTypeSystem() == SchemaTypeSystemImpl.this.getTypeSystem()) {
                writeString(SchemaTypeSystemImpl.this._localHandles.handleForComponent(schemaComponent));
                return;
            }
            int componentType = schemaComponent.getComponentType();
            if (componentType == 0) {
                SchemaType schemaType = (SchemaType) schemaComponent;
                if (schemaType.isBuiltinType()) {
                    StringBuffer stringBuffer = new StringBuffer("_BI_");
                    stringBuffer.append(schemaType.getName().getLocalPart());
                    writeString(stringBuffer.toString());
                    return;
                } else if (schemaType.getName() != null) {
                    StringBuffer stringBuffer2 = new StringBuffer("_XT_");
                    stringBuffer2.append(QNameHelper.pretty(schemaType.getName()));
                    writeString(stringBuffer2.toString());
                    return;
                } else if (schemaType.isDocumentType()) {
                    StringBuffer stringBuffer3 = new StringBuffer("_XO_");
                    stringBuffer3.append(QNameHelper.pretty(schemaType.getDocumentElementName()));
                    writeString(stringBuffer3.toString());
                    return;
                } else {
                    StringBuffer stringBuffer4 = new StringBuffer("_XY_");
                    stringBuffer4.append(schemaType.toString());
                    writeString(stringBuffer4.toString());
                    return;
                }
            }
            if (componentType == 1) {
                StringBuffer stringBuffer5 = new StringBuffer("_XE_");
                stringBuffer5.append(QNameHelper.pretty(schemaComponent.getName()));
                writeString(stringBuffer5.toString());
                return;
            }
            if (componentType == 3) {
                StringBuffer stringBuffer6 = new StringBuffer("_XA_");
                stringBuffer6.append(QNameHelper.pretty(schemaComponent.getName()));
                writeString(stringBuffer6.toString());
                return;
            }
            if (componentType == 4) {
                StringBuffer stringBuffer7 = new StringBuffer("_XN_");
                stringBuffer7.append(QNameHelper.pretty(schemaComponent.getName()));
                writeString(stringBuffer7.toString());
            } else if (componentType == 5) {
                StringBuffer stringBuffer8 = new StringBuffer("_XD_");
                stringBuffer8.append(QNameHelper.pretty(schemaComponent.getName()));
                writeString(stringBuffer8.toString());
            } else if (componentType == 6) {
                StringBuffer stringBuffer9 = new StringBuffer("_XM_");
                stringBuffer9.append(QNameHelper.pretty(schemaComponent.getName()));
                writeString(stringBuffer9.toString());
            } else {
                if (!$assertionsDisabled) {
                    throw new AssertionError();
                }
                StringBuffer stringBuffer10 = new StringBuffer("Cannot write handle for component ");
                stringBuffer10.append(schemaComponent);
                throw new SchemaTypeLoaderException(stringBuffer10.toString(), SchemaTypeSystemImpl.this._name, this._handle, 13);
            }
        }

        public void writeHandlePool(HandlePool handlePool) {
            writeShort(handlePool._componentsToHandles.size());
            for (SchemaComponent schemaComponent : handlePool._componentsToHandles.keySet()) {
                String str = (String) handlePool._componentsToHandles.get(schemaComponent);
                int iFileTypeFromComponentType = fileTypeFromComponentType(schemaComponent.getComponentType());
                writeString(str);
                writeShort(iFileTypeFromComponentType);
            }
        }

        public void writeIdConstraintData(SchemaIdentityConstraint schemaIdentityConstraint) {
            writeQName(schemaIdentityConstraint.getName());
            writeShort(schemaIdentityConstraint.getConstraintCategory());
            writeString(schemaIdentityConstraint.getSelector());
            writeAnnotation(schemaIdentityConstraint.getAnnotation());
            String[] fields = schemaIdentityConstraint.getFields();
            writeShort(fields.length);
            for (String str : fields) {
                writeString(str);
            }
            if (schemaIdentityConstraint.getConstraintCategory() == 2) {
                writeHandle(schemaIdentityConstraint.getReferencedKey());
            }
            Set<Map.Entry> setEntrySet = schemaIdentityConstraint.getNSMap().entrySet();
            writeShort(setEntrySet.size());
            for (Map.Entry entry : setEntrySet) {
                String str2 = (String) entry.getKey();
                String str3 = (String) entry.getValue();
                writeString(str2);
                writeString(str3);
            }
            writeString(schemaIdentityConstraint.getSourceName());
        }

        public void writeIndexData() {
            writeHandlePool(SchemaTypeSystemImpl.this._localHandles);
            writeQNameMap(SchemaTypeSystemImpl.this.globalElements());
            writeQNameMap(SchemaTypeSystemImpl.this.globalAttributes());
            writeQNameMap(SchemaTypeSystemImpl.this.modelGroups());
            writeQNameMap(SchemaTypeSystemImpl.this.attributeGroups());
            writeQNameMap(SchemaTypeSystemImpl.this.identityConstraints());
            writeQNameMap(SchemaTypeSystemImpl.this.globalTypes());
            writeDocumentTypeMap(SchemaTypeSystemImpl.this.documentTypes());
            writeAttributeTypeMap(SchemaTypeSystemImpl.this.attributeTypes());
            writeClassnameMap(SchemaTypeSystemImpl.this._typeRefsByClassname);
            writeNamespaces(SchemaTypeSystemImpl.this._namespaces);
            writeQNameMap(SchemaTypeSystemImpl.this.redefinedGlobalTypes());
            writeQNameMap(SchemaTypeSystemImpl.this.redefinedModelGroups());
            writeQNameMap(SchemaTypeSystemImpl.this.redefinedAttributeGroups());
            writeAnnotations(SchemaTypeSystemImpl.this.annotations());
        }

        public void writeInt(int i10) {
            DataOutputStream dataOutputStream = this._output;
            if (dataOutputStream != null) {
                try {
                    dataOutputStream.writeInt(i10);
                } catch (IOException e) {
                    throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
                }
            }
        }

        public void writeModelGroupData(SchemaModelGroup schemaModelGroup) {
            SchemaModelGroupImpl schemaModelGroupImpl = (SchemaModelGroupImpl) schemaModelGroup;
            writeQName(schemaModelGroupImpl.getName());
            writeString(schemaModelGroupImpl.getTargetNamespace());
            writeShort(schemaModelGroupImpl.getChameleonNamespace() != null ? 1 : 0);
            writeString(schemaModelGroupImpl.getElemFormDefault());
            writeString(schemaModelGroupImpl.getAttFormDefault());
            writeShort(schemaModelGroupImpl.isRedefinition() ? 1 : 0);
            writeString(schemaModelGroupImpl.getParseObject().xmlText(new XmlOptions().setSaveOuter()));
            writeAnnotation(schemaModelGroupImpl.getAnnotation());
            writeString(schemaModelGroupImpl.getSourceName());
        }

        public void writeNamespaces(Set set) {
            writeShort(set.size());
            Iterator it = set.iterator();
            while (it.hasNext()) {
                writeString((String) it.next());
            }
        }

        public void writeParticleArray(SchemaParticle[] schemaParticleArr) {
            writeShort(schemaParticleArr.length);
            for (SchemaParticle schemaParticle : schemaParticleArr) {
                writeParticleData(schemaParticle);
            }
        }

        public void writeParticleData(SchemaParticle schemaParticle) {
            writeShort(schemaParticle.getParticleType());
            short s9 = schemaParticle.isSkippable() ? (short) 1 : (short) 0;
            if (schemaParticle.getParticleType() == 4) {
                SchemaLocalElement schemaLocalElement = (SchemaLocalElement) schemaParticle;
                if (schemaLocalElement.isFixed()) {
                    s9 = (short) (s9 | 4);
                }
                if (schemaLocalElement.isNillable()) {
                    s9 = (short) (s9 | 8);
                }
                if (schemaLocalElement.blockExtension()) {
                    s9 = (short) (s9 | 16);
                }
                if (schemaLocalElement.blockRestriction()) {
                    s9 = (short) (s9 | 32);
                }
                if (schemaLocalElement.blockSubstitution()) {
                    s9 = (short) (s9 | 64);
                }
                if (schemaLocalElement.isAbstract()) {
                    s9 = (short) (s9 | 128);
                }
                if (schemaLocalElement instanceof SchemaGlobalElement) {
                    SchemaGlobalElement schemaGlobalElement = (SchemaGlobalElement) schemaLocalElement;
                    if (schemaGlobalElement.finalExtension()) {
                        s9 = (short) (s9 | 256);
                    }
                    if (schemaGlobalElement.finalRestriction()) {
                        s9 = (short) (s9 | 512);
                    }
                }
            }
            writeShort(s9);
            writeBigInteger(schemaParticle.getMinOccurs());
            writeBigInteger(schemaParticle.getMaxOccurs());
            writeQNameSet(schemaParticle.acceptedStartNames());
            int particleType = schemaParticle.getParticleType();
            if (particleType == 1 || particleType == 2 || particleType == 3) {
                writeParticleArray(schemaParticle.getParticleChildren());
                return;
            }
            if (particleType != 4) {
                if (particleType != 5) {
                    throw new SchemaTypeLoaderException("Unrecognized particle type ", SchemaTypeSystemImpl.this._name, this._handle, 11);
                }
                writeQNameSet(schemaParticle.getWildcardSet());
                writeShort(schemaParticle.getWildcardProcess());
                return;
            }
            SchemaLocalElement schemaLocalElement2 = (SchemaLocalElement) schemaParticle;
            writeQName(schemaLocalElement2.getName());
            writeType(schemaLocalElement2.getType());
            writeString(schemaLocalElement2.getDefaultText());
            writeXmlValueObject(schemaLocalElement2.getDefaultValue());
            writeSOAPArrayType(((SchemaWSDLArrayType) schemaLocalElement2).getWSDLArrayType());
            writeAnnotation(schemaLocalElement2.getAnnotation());
            if (schemaLocalElement2 instanceof SchemaGlobalElement) {
                SchemaGlobalElement schemaGlobalElement2 = (SchemaGlobalElement) schemaLocalElement2;
                writeHandle(schemaGlobalElement2.substitutionGroup());
                QName[] qNameArrSubstitutionGroupMembers = schemaGlobalElement2.substitutionGroupMembers();
                writeShort(qNameArrSubstitutionGroupMembers.length);
                for (QName qName : qNameArrSubstitutionGroupMembers) {
                    writeQName(qName);
                }
            }
            SchemaIdentityConstraint[] identityConstraints = schemaLocalElement2.getIdentityConstraints();
            writeShort(identityConstraints.length);
            for (SchemaIdentityConstraint schemaIdentityConstraint : identityConstraints) {
                writeHandle(schemaIdentityConstraint);
            }
        }

        public void writePropertyData(SchemaProperty schemaProperty) {
            writeQName(schemaProperty.getName());
            writeType(schemaProperty.getType());
            writeShort((schemaProperty.isAttribute() ? 1 : 0) | (schemaProperty.extendsJavaSingleton() ? 2 : 0) | (schemaProperty.extendsJavaOption() ? 4 : 0) | (schemaProperty.extendsJavaArray() ? 8 : 0));
            writeType(schemaProperty.getContainerType());
            writeBigInteger(schemaProperty.getMinOccurs());
            writeBigInteger(schemaProperty.getMaxOccurs());
            writeShort(schemaProperty.hasNillable());
            writeShort(schemaProperty.hasDefault());
            writeShort(schemaProperty.hasFixed());
            writeString(schemaProperty.getDefaultText());
            writeString(schemaProperty.getJavaPropertyName());
            writeShort(schemaProperty.getJavaTypeCode());
            writeType(schemaProperty.javaBasedOnType());
            writeXmlValueObject(schemaProperty.getDefaultValue());
            if (schemaProperty.isAttribute()) {
                return;
            }
            QName[] qNameArrAcceptedNames = schemaProperty.acceptedNames();
            writeShort(qNameArrAcceptedNames.length);
            for (QName qName : qNameArrAcceptedNames) {
                writeQName(qName);
            }
        }

        public void writeQName(QName qName) {
            if (qName == null) {
                writeString(null);
                writeString(null);
            } else {
                writeString(qName.getNamespaceURI());
                writeString(qName.getLocalPart());
            }
        }

        public void writeQNameMap(SchemaComponent[] schemaComponentArr) {
            writeShort(schemaComponentArr.length);
            for (int i10 = 0; i10 < schemaComponentArr.length; i10++) {
                writeQName(schemaComponentArr[i10].getName());
                writeHandle(schemaComponentArr[i10]);
            }
        }

        public void writeQNameSet(QNameSet qNameSet) {
            int i10 = qNameSet.excludedURIs() != null ? 1 : 0;
            writeShort(i10);
            Set setExcludedURIs = i10 != 0 ? qNameSet.excludedURIs() : qNameSet.includedURIs();
            writeShort(setExcludedURIs.size());
            Iterator it = setExcludedURIs.iterator();
            while (it.hasNext()) {
                writeString((String) it.next());
            }
            Set setExcludedQNamesInIncludedURIs = i10 != 0 ? qNameSet.excludedQNamesInIncludedURIs() : qNameSet.includedQNamesInExcludedURIs();
            writeShort(setExcludedQNamesInIncludedURIs.size());
            Iterator it2 = setExcludedQNamesInIncludedURIs.iterator();
            while (it2.hasNext()) {
                writeQName((QName) it2.next());
            }
            Set setIncludedQNamesInExcludedURIs = i10 != 0 ? qNameSet.includedQNamesInExcludedURIs() : qNameSet.excludedQNamesInIncludedURIs();
            writeShort(setIncludedQNamesInExcludedURIs.size());
            Iterator it3 = setIncludedQNamesInExcludedURIs.iterator();
            while (it3.hasNext()) {
                writeQName((QName) it3.next());
            }
        }

        public void writeRealHeader(String str, int i10) {
            String string;
            if (str.indexOf(47) >= 0) {
                string = str.concat(".xsb");
            } else {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(SchemaTypeSystemImpl.this._basePackage);
                stringBuffer.append(str);
                stringBuffer.append(".xsb");
                string = stringBuffer.toString();
            }
            OutputStream saverStream = getSaverStream(string);
            if (saverStream == null) {
                throw new SchemaTypeLoaderException(W.f("Could not write compiled schema resource ", string), SchemaTypeSystemImpl.this._name, str, 12);
            }
            this._output = new DataOutputStream(saverStream);
            this._handle = str;
            writeInt(-629491010);
            writeShort(2);
            writeShort(24);
            writeShort(0);
            writeShort(i10);
            this._stringPool.writeTo(this._output);
        }

        public void writeSOAPArrayType(SOAPArrayType sOAPArrayType) {
            if (sOAPArrayType == null) {
                writeQName(null);
                writeString(null);
            } else {
                writeQName(sOAPArrayType.getQName());
                writeString(sOAPArrayType.soap11DimensionString());
            }
        }

        public void writeShort(int i10) {
            if (i10 >= 65535 || i10 < -1) {
                throw new SchemaTypeLoaderException(H2.h(i10, "Value ", " out of range: must fit in a 16-bit unsigned short."), SchemaTypeSystemImpl.this._name, this._handle, 10);
            }
            DataOutputStream dataOutputStream = this._output;
            if (dataOutputStream != null) {
                try {
                    dataOutputStream.writeShort(i10);
                } catch (IOException e) {
                    throw new SchemaTypeLoaderException(e.getMessage(), SchemaTypeSystemImpl.this._name, this._handle, 9);
                }
            }
        }

        public void writeString(String str) {
            writeShort(this._stringPool.codeForString(str));
        }

        public void writeType(SchemaType schemaType) {
            writeHandle(schemaType);
        }

        public void writeTypeArray(SchemaType[] schemaTypeArr) {
            writeShort(schemaTypeArr.length);
            for (SchemaType schemaType : schemaTypeArr) {
                writeHandle(schemaType);
            }
        }

        /* JADX DEBUG: Multi-variable search result rejected for r1v153, resolved type: int */
        /* JADX DEBUG: Multi-variable search result rejected for r1v154, resolved type: int */
        /* JADX DEBUG: Multi-variable search result rejected for r1v41, resolved type: int */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v119 */
        /* JADX WARN: Type inference failed for: r1v120 */
        /* JADX WARN: Type inference failed for: r1v121 */
        /* JADX WARN: Type inference failed for: r1v122 */
        /* JADX WARN: Type inference failed for: r1v123 */
        /* JADX WARN: Type inference failed for: r1v124 */
        /* JADX WARN: Type inference failed for: r1v125 */
        /* JADX WARN: Type inference failed for: r1v126 */
        /* JADX WARN: Type inference failed for: r1v127 */
        /* JADX WARN: Type inference failed for: r1v128 */
        /* JADX WARN: Type inference failed for: r1v129 */
        /* JADX WARN: Type inference failed for: r1v130 */
        /* JADX WARN: Type inference failed for: r1v131 */
        /* JADX WARN: Type inference failed for: r1v132 */
        /* JADX WARN: Type inference failed for: r1v133 */
        /* JADX WARN: Type inference failed for: r1v134 */
        /* JADX WARN: Type inference failed for: r1v135 */
        /* JADX WARN: Type inference failed for: r1v136 */
        /* JADX WARN: Type inference failed for: r1v137 */
        /* JADX WARN: Type inference failed for: r1v138 */
        /* JADX WARN: Type inference failed for: r1v139 */
        /* JADX WARN: Type inference failed for: r1v140 */
        /* JADX WARN: Type inference failed for: r1v141 */
        /* JADX WARN: Type inference failed for: r1v142 */
        /* JADX WARN: Type inference failed for: r1v143 */
        /* JADX WARN: Type inference failed for: r1v144 */
        /* JADX WARN: Type inference failed for: r1v145 */
        /* JADX WARN: Type inference failed for: r1v146 */
        /* JADX WARN: Type inference failed for: r1v147 */
        /* JADX WARN: Type inference failed for: r1v148 */
        /* JADX WARN: Type inference failed for: r1v149 */
        /* JADX WARN: Type inference failed for: r1v150 */
        /* JADX WARN: Type inference failed for: r1v151 */
        /* JADX WARN: Type inference failed for: r1v152 */
        /* JADX WARN: Type inference failed for: r1v24 */
        /* JADX WARN: Type inference failed for: r1v25 */
        /* JADX WARN: Type inference failed for: r1v26 */
        /* JADX WARN: Type inference failed for: r1v27 */
        /* JADX WARN: Type inference failed for: r1v28 */
        /* JADX WARN: Type inference failed for: r1v29 */
        /* JADX WARN: Type inference failed for: r1v30 */
        /* JADX WARN: Type inference failed for: r1v31 */
        /* JADX WARN: Type inference failed for: r1v32 */
        /* JADX WARN: Type inference failed for: r1v33 */
        /* JADX WARN: Type inference failed for: r1v34 */
        /* JADX WARN: Type inference failed for: r1v35 */
        /* JADX WARN: Type inference failed for: r1v36 */
        /* JADX WARN: Type inference failed for: r1v37 */
        /* JADX WARN: Type inference failed for: r1v38 */
        /* JADX WARN: Type inference failed for: r1v39 */
        /* JADX WARN: Type inference failed for: r1v40 */
        public void writeTypeData(SchemaType schemaType) {
            writeQName(schemaType.getName());
            writeType(schemaType.getOuterType());
            SchemaTypeImpl schemaTypeImpl = (SchemaTypeImpl) schemaType;
            writeShort(schemaTypeImpl.getBaseDepth());
            writeType(schemaType.getBaseType());
            writeShort(schemaType.getDerivationType());
            writeAnnotation(schemaType.getAnnotation());
            if (schemaType.getContainerField() == null) {
                writeShort(0);
            } else if (schemaType.getOuterType().isAttributeType() || schemaType.getOuterType().isDocumentType()) {
                writeShort(1);
                writeHandle((SchemaComponent) schemaType.getContainerField());
            } else if (schemaType.getContainerField().isAttribute()) {
                writeShort(2);
                writeShort(((SchemaTypeImpl) schemaType.getOuterType()).getIndexForLocalAttribute((SchemaLocalAttribute) schemaType.getContainerField()));
            } else {
                writeShort(3);
                writeShort(((SchemaTypeImpl) schemaType.getOuterType()).getIndexForLocalElement((SchemaLocalElement) schemaType.getContainerField()));
            }
            writeString(schemaType.getFullJavaName());
            writeString(schemaType.getFullJavaImplName());
            writeTypeArray(schemaType.getAnonymousTypes());
            writeShort(schemaType.getAnonymousUnionMemberOrdinal());
            boolean zIsSimpleType = schemaType.isSimpleType();
            ?? r12 = zIsSimpleType;
            if (schemaType.isDocumentType()) {
                r12 = (zIsSimpleType ? 1 : 0) | 2;
            }
            ?? r13 = r12;
            if (schemaType.isAttributeType()) {
                r13 = (r12 == true ? 1 : 0) | 524288;
            }
            ?? r14 = r13;
            if (schemaType.ordered() != 0) {
                r14 = (r13 == true ? 1 : 0) | 4;
            }
            ?? r15 = r14;
            if (schemaType.ordered() == 2) {
                r15 = (r14 == true ? 1 : 0) | 1024;
            }
            ?? r16 = r15;
            if (schemaType.isBounded()) {
                r16 = (r15 == true ? 1 : 0) | 8;
            }
            ?? r17 = r16;
            if (schemaType.isFinite()) {
                r17 = (r16 == true ? 1 : 0) | 16;
            }
            ?? r18 = r17;
            if (schemaType.isNumeric()) {
                r18 = (r17 == true ? 1 : 0) | 32;
            }
            ?? r19 = r18;
            if (schemaType.hasStringEnumValues()) {
                r19 = (r18 == true ? 1 : 0) | 64;
            }
            ?? r110 = r19;
            if (schemaTypeImpl.isUnionOfLists()) {
                r110 = (r19 == true ? 1 : 0) | 128;
            }
            ?? r111 = r110;
            if (schemaType.hasPatternFacet()) {
                r111 = (r110 == true ? 1 : 0) | 256;
            }
            ?? r112 = r111;
            if (schemaType.isOrderSensitive()) {
                r112 = (r111 == true ? 1 : 0) | 512;
            }
            ?? r113 = r112;
            if (schemaType.blockExtension()) {
                r113 = (r112 == true ? 1 : 0) | 4096;
            }
            ?? r114 = r113;
            if (schemaType.blockRestriction()) {
                r114 = (r113 == true ? 1 : 0) | 8192;
            }
            ?? r115 = r114;
            if (schemaType.finalExtension()) {
                r115 = (r114 == true ? 1 : 0) | 16384;
            }
            ?? r116 = r115;
            if (schemaType.finalRestriction()) {
                r116 = (r115 == true ? 1 : 0) | 16384;
            }
            ?? r117 = r116;
            if (schemaType.finalList()) {
                r117 = (r116 == true ? 1 : 0) | 131072;
            }
            ?? r118 = r117;
            if (schemaType.finalUnion()) {
                r118 = (r117 == true ? 1 : 0) | 65536;
            }
            int i10 = r118;
            if (schemaType.isAbstract()) {
                i10 = (r118 == true ? 1 : 0) | 262144;
            }
            writeInt(i10);
            if (!schemaType.isSimpleType()) {
                writeShort(schemaType.getContentType());
                writeType(schemaType.getContentBasedOnType());
                SchemaAttributeModel attributeModel = schemaType.getAttributeModel();
                SchemaLocalAttribute[] attributes = attributeModel.getAttributes();
                writeShort(attributes.length);
                for (SchemaLocalAttribute schemaLocalAttribute : attributes) {
                    writeAttributeData(schemaLocalAttribute);
                }
                writeQNameSet(attributeModel.getWildcardSet());
                writeShort(attributeModel.getWildcardProcess());
                SchemaProperty[] attributeProperties = schemaType.getAttributeProperties();
                writeShort(attributeProperties.length);
                for (SchemaProperty schemaProperty : attributeProperties) {
                    writePropertyData(schemaProperty);
                }
                if (schemaType.getContentType() == 3 || schemaType.getContentType() == 4) {
                    writeShort(schemaType.hasAllContent() ? 1 : 0);
                    writeParticleArray(schemaType.getContentModel() != null ? new SchemaParticle[]{schemaType.getContentModel()} : new SchemaParticle[0]);
                    SchemaProperty[] elementProperties = schemaType.getElementProperties();
                    writeShort(elementProperties.length);
                    for (SchemaProperty schemaProperty2 : elementProperties) {
                        writePropertyData(schemaProperty2);
                    }
                }
            }
            if (schemaType.isSimpleType() || schemaType.getContentType() == 2) {
                writeShort(schemaType.getSimpleVariety());
                int i11 = 0;
                for (int i12 = 0; i12 <= 11; i12++) {
                    if (schemaType.getFacet(i12) != null) {
                        i11++;
                    }
                }
                writeShort(i11);
                for (int i13 = 0; i13 <= 11; i13++) {
                    XmlAnySimpleType facet = schemaType.getFacet(i13);
                    if (facet != null) {
                        writeShort(i13);
                        writeXmlValueObject(facet);
                        writeShort(schemaType.isFacetFixed(i13) ? 1 : 0);
                    }
                }
                writeShort(schemaType.getWhiteSpaceRule());
                RegularExpression[] patternExpressions = schemaTypeImpl.getPatternExpressions();
                writeShort(patternExpressions.length);
                for (RegularExpression regularExpression : patternExpressions) {
                    writeString(regularExpression.getPattern());
                }
                XmlAnySimpleType[] enumerationValues = schemaType.getEnumerationValues();
                if (enumerationValues == null) {
                    writeShort(0);
                } else {
                    writeShort(enumerationValues.length);
                    for (XmlAnySimpleType xmlAnySimpleType : enumerationValues) {
                        writeXmlValueObject(xmlAnySimpleType);
                    }
                }
                writeType(schemaType.getBaseEnumType());
                if (schemaType.hasStringEnumValues()) {
                    SchemaStringEnumEntry[] stringEnumEntries = schemaType.getStringEnumEntries();
                    writeShort(stringEnumEntries.length);
                    for (int i14 = 0; i14 < stringEnumEntries.length; i14++) {
                        writeString(stringEnumEntries[i14].getString());
                        writeShort(stringEnumEntries[i14].getIntValue());
                        writeString(stringEnumEntries[i14].getEnumName());
                    }
                }
                int simpleVariety = schemaType.getSimpleVariety();
                if (simpleVariety == 1) {
                    writeType(schemaType.getPrimitiveType());
                    writeInt(schemaType.getDecimalSize());
                } else if (simpleVariety == 2) {
                    writeTypeArray(schemaType.getUnionMemberTypes());
                } else if (simpleVariety == 3) {
                    writeType(schemaType.getListItemType());
                }
            }
            writeString(schemaType.getSourceName());
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: org.apache.xmlbeans.XmlAnySimpleType */
        /* JADX WARN: Multi-variable type inference failed */
        public void writeXmlValueObject(XmlAnySimpleType xmlAnySimpleType) {
            SchemaType schemaType = xmlAnySimpleType == 0 ? null : xmlAnySimpleType.schemaType();
            writeType(schemaType);
            if (schemaType == null) {
            }
            SimpleValue simpleValue = (SimpleValue) xmlAnySimpleType;
            SchemaType schemaTypeInstanceType = simpleValue.instanceType();
            if (schemaTypeInstanceType == null) {
                writeShort(0);
                return;
            }
            if (schemaTypeInstanceType.getSimpleVariety() == 3) {
                writeShort(-1);
                List listXgetListValue = ((XmlObjectBase) xmlAnySimpleType).xgetListValue();
                writeShort(listXgetListValue.size());
                Iterator it = listXgetListValue.iterator();
                while (it.hasNext()) {
                    writeXmlValueObject((XmlAnySimpleType) it.next());
                }
                return;
            }
            int builtinTypeCode = schemaTypeInstanceType.getPrimitiveType().getBuiltinTypeCode();
            writeShort(builtinTypeCode);
            switch (builtinTypeCode) {
                case 2:
                case 3:
                case 6:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                    writeString(xmlAnySimpleType.getStringValue());
                    break;
                case 4:
                case 5:
                    writeByteArray(simpleValue.getByteArrayValue());
                    break;
                case 7:
                case 8:
                    writeQName(simpleValue.getQNameValue());
                    break;
                case 9:
                    writeDouble(simpleValue.getFloatValue());
                    break;
                case 10:
                    writeDouble(simpleValue.getDoubleValue());
                    break;
            }
        }

        public XsbReader(String str) {
            this._handle = str;
            this._stringPool = new StringPool(str, SchemaTypeSystemImpl.this._name);
        }
    }

    public SchemaTypeSystemImpl(String str) {
        if (str == null) {
            byte[] bArr = new byte[16];
            nextBytes(bArr);
            str = "s".concat(new String(HexBin.encode(bArr)));
        }
        StringBuffer stringBuffer = new StringBuffer("schema");
        stringBuffer.append(METADATA_PACKAGE_GEN);
        stringBuffer.append(".system.");
        stringBuffer.append(str);
        String string = stringBuffer.toString();
        this._name = string;
        this._basePackage = nameToPathString(string);
        this._classloader = null;
    }
}

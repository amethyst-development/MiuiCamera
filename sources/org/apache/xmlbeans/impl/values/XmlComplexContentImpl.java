package org.apache.xmlbeans.impl.values;

import A.C0542c0;
import A.C0644w3;
import Mf.f;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.GDate;
import org.apache.xmlbeans.GDuration;
import org.apache.xmlbeans.QNameSet;
import org.apache.xmlbeans.SchemaProperty;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.StringEnumAbstractBase;
import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.schema.SchemaTypeImpl;
import org.apache.xmlbeans.impl.schema.SchemaTypeVisitorImpl;

/* JADX INFO: loaded from: classes7.dex */
public class XmlComplexContentImpl extends XmlObjectBase {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$values$XmlComplexContentImpl;
    private SchemaTypeImpl _schemaType;

    static {
        if (class$org$apache$xmlbeans$impl$values$XmlComplexContentImpl == null) {
            class$org$apache$xmlbeans$impl$values$XmlComplexContentImpl = class$("org.apache.xmlbeans.impl.values.XmlComplexContentImpl");
        }
        $assertionsDisabled = true;
    }

    public XmlComplexContentImpl(SchemaType schemaType) {
        this._schemaType = (SchemaTypeImpl) schemaType;
        initComplexType(true, true);
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void arraySetterHelper(boolean[] zArr, QName qName) {
        int i10 = 0;
        int length = zArr == null ? 0 : zArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        while (i10 < length) {
            ((XmlObjectBase) (i10 >= iCount_elements ? typeStore.add_element_user(qName) : typeStore.find_element_user(qName, i10))).set(zArr[i10]);
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase
    public String compute_text(NamespaceManager namespaceManager) {
        return null;
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase
    public boolean equal_to(XmlObject xmlObject) {
        return this._schemaType.equals(xmlObject.schemaType());
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase, org.apache.xmlbeans.impl.values.TypeStoreUser
    public String get_default_attribute_text(QName qName) {
        return super.get_default_attribute_text(qName);
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase, org.apache.xmlbeans.impl.values.TypeStoreUser
    public String get_default_element_text(QName qName) {
        SchemaProperty elementProperty = schemaType().getElementProperty(qName);
        return elementProperty == null ? "" : elementProperty.getDefaultText();
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase, org.apache.xmlbeans.impl.values.TypeStoreUser
    public int get_elementflags(QName qName) {
        SchemaProperty elementProperty = schemaType().getElementProperty(qName);
        if (elementProperty == null) {
            return 0;
        }
        if (elementProperty.hasDefault() == 1 || elementProperty.hasFixed() == 1 || elementProperty.hasNillable() == 1) {
            return -1;
        }
        return (elementProperty.hasDefault() == 0 ? 0 : 2) | (elementProperty.hasFixed() == 0 ? 0 : 4) | (elementProperty.hasNillable() != 0 ? 1 : 0);
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase, org.apache.xmlbeans.impl.values.TypeStoreUser
    public boolean is_child_element_order_sensitive() {
        return schemaType().isOrderSensitive();
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase, org.apache.xmlbeans.impl.values.TypeStoreUser
    public TypeStoreVisitor new_visitor() {
        return new SchemaTypeVisitorImpl(this._schemaType.getContentModel());
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase, org.apache.xmlbeans.XmlObject
    public SchemaType schemaType() {
        return this._schemaType;
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase
    public final void set_String(String str) {
        if (!$assertionsDisabled && this._schemaType.getContentType() == 2) {
            throw new AssertionError();
        }
        if (this._schemaType.getContentType() == 4 || this._schemaType.isNoType()) {
            super.set_String(str);
        } else {
            StringBuffer stringBuffer = new StringBuffer("Type does not allow for textual content: ");
            stringBuffer.append(this._schemaType);
            throw new IllegalArgumentException(stringBuffer.toString());
        }
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase
    public void set_nil() {
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase
    public void set_text(String str) {
        if (!$assertionsDisabled && this._schemaType.getContentType() != 4 && !this._schemaType.isNoType()) {
            throw new AssertionError();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void unionArraySetterHelper(Object[] objArr, QName qName) {
        int i10 = 0;
        int length = objArr == null ? 0 : objArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        while (i10 < length) {
            ((XmlObjectBase) (i10 >= iCount_elements ? typeStore.add_element_user(qName) : typeStore.find_element_user(qName, i10))).objectSet(objArr[i10]);
            i10++;
        }
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase
    public void update_from_complex_content() {
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase
    public int value_hash_code() {
        throw new IllegalStateException("Complex types cannot be used as hash keys");
    }

    public void arraySetterHelper(float[] fArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = fArr == null ? 0 : fArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(fArr[i10]);
        }
    }

    public void unionArraySetterHelper(Object[] objArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = objArr == null ? 0 : objArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).objectSet(objArr[i10]);
        }
    }

    public void arraySetterHelper(double[] dArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = dArr == null ? 0 : dArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(dArr[i10]);
        }
    }

    public void arraySetterHelper(byte[] bArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = bArr == null ? 0 : bArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(bArr[i10]);
        }
    }

    public void arraySetterHelper(short[] sArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = sArr == null ? 0 : sArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(sArr[i10]);
        }
    }

    public void arraySetterHelper(int[] iArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = iArr == null ? 0 : iArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(iArr[i10]);
        }
    }

    public void arraySetterHelper(long[] jArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = jArr == null ? 0 : jArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(jArr[i10]);
        }
    }

    public void arraySetterHelper(BigDecimal[] bigDecimalArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = bigDecimalArr == null ? 0 : bigDecimalArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(bigDecimalArr[i10]);
        }
    }

    public void arraySetterHelper(BigInteger[] bigIntegerArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = bigIntegerArr == null ? 0 : bigIntegerArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(bigIntegerArr[i10]);
        }
    }

    public void arraySetterHelper(String[] strArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = strArr == null ? 0 : strArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(strArr[i10]);
        }
    }

    public void arraySetterHelper(byte[][] bArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = bArr == null ? 0 : bArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(bArr[i10]);
        }
    }

    public void arraySetterHelper(GDate[] gDateArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = gDateArr == null ? 0 : gDateArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(gDateArr[i10]);
        }
    }

    public void arraySetterHelper(GDuration[] gDurationArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = gDurationArr == null ? 0 : gDurationArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(gDurationArr[i10]);
        }
    }

    public void arraySetterHelper(Calendar[] calendarArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = calendarArr == null ? 0 : calendarArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(calendarArr[i10]);
        }
    }

    public void arraySetterHelper(Date[] dateArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = dateArr == null ? 0 : dateArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(dateArr[i10]);
        }
    }

    public void arraySetterHelper(QName[] qNameArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = qNameArr == null ? 0 : qNameArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(qNameArr[i10]);
        }
    }

    public void arraySetterHelper(StringEnumAbstractBase[] stringEnumAbstractBaseArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = stringEnumAbstractBaseArr == null ? 0 : stringEnumAbstractBaseArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(stringEnumAbstractBaseArr[i10]);
        }
    }

    public void arraySetterHelper(List[] listArr, QName qName) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = listArr == null ? 0 : listArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qName);
        while (iCount_elements > length) {
            iCount_elements = C0644w3.f(iCount_elements, 1, typeStore, qName, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qName, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(listArr[i10]);
        }
    }

    public void arraySetterHelper(boolean[] zArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = zArr == null ? 0 : zArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(zArr[i10]);
        }
    }

    public void arraySetterHelper(float[] fArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = fArr == null ? 0 : fArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(fArr[i10]);
        }
    }

    public void arraySetterHelper(double[] dArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = dArr == null ? 0 : dArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(dArr[i10]);
        }
    }

    public void arraySetterHelper(byte[] bArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = bArr == null ? 0 : bArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(bArr[i10]);
        }
    }

    public void arraySetterHelper(short[] sArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = sArr == null ? 0 : sArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(sArr[i10]);
        }
    }

    public void arraySetterHelper(int[] iArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = iArr == null ? 0 : iArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(iArr[i10]);
        }
    }

    public void arraySetterHelper(long[] jArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = jArr == null ? 0 : jArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(jArr[i10]);
        }
    }

    public void arraySetterHelper(BigDecimal[] bigDecimalArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = bigDecimalArr == null ? 0 : bigDecimalArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(bigDecimalArr[i10]);
        }
    }

    public void arraySetterHelper(BigInteger[] bigIntegerArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = bigIntegerArr == null ? 0 : bigIntegerArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(bigIntegerArr[i10]);
        }
    }

    public void arraySetterHelper(String[] strArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = strArr == null ? 0 : strArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(strArr[i10]);
        }
    }

    public void arraySetterHelper(byte[][] bArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = bArr == null ? 0 : bArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(bArr[i10]);
        }
    }

    public void arraySetterHelper(GDate[] gDateArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = gDateArr == null ? 0 : gDateArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(gDateArr[i10]);
        }
    }

    public void arraySetterHelper(GDuration[] gDurationArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = gDurationArr == null ? 0 : gDurationArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(gDurationArr[i10]);
        }
    }

    public void arraySetterHelper(Calendar[] calendarArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = calendarArr == null ? 0 : calendarArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(calendarArr[i10]);
        }
    }

    public void arraySetterHelper(Date[] dateArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = dateArr == null ? 0 : dateArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(dateArr[i10]);
        }
    }

    public void arraySetterHelper(QName[] qNameArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = qNameArr == null ? 0 : qNameArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(qNameArr[i10]);
        }
    }

    public void arraySetterHelper(StringEnumAbstractBase[] stringEnumAbstractBaseArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = stringEnumAbstractBaseArr == null ? 0 : stringEnumAbstractBaseArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(stringEnumAbstractBaseArr[i10]);
        }
    }

    public void arraySetterHelper(List[] listArr, QName qName, QNameSet qNameSet) {
        TypeStoreUser typeStoreUserFind_element_user;
        int length = listArr == null ? 0 : listArr.length;
        TypeStore typeStore = get_store();
        int iCount_elements = typeStore.count_elements(qNameSet);
        while (iCount_elements > length) {
            iCount_elements = f.c(iCount_elements, 1, typeStore, qNameSet, iCount_elements, -1);
        }
        for (int i10 = 0; i10 < length; i10++) {
            if (i10 >= iCount_elements) {
                typeStoreUserFind_element_user = typeStore.add_element_user(qName);
            } else {
                typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i10);
            }
            ((XmlObjectBase) typeStoreUserFind_element_user).set(listArr[i10]);
        }
    }

    public void arraySetterHelper(XmlObject[] xmlObjectArr, QName qName) throws Throwable {
        int i10;
        int i11;
        int i12;
        TypeStoreUser typeStoreUserFind_element_user;
        TypeStore typeStore = get_store();
        int i13 = 0;
        if (xmlObjectArr != null && xmlObjectArr.length != 0) {
            int iCount_elements = typeStore.count_elements(qName);
            int i14 = 0;
            while (true) {
                if (i14 >= xmlObjectArr.length) {
                    break;
                }
                if (!xmlObjectArr[i14].isImmutable()) {
                    XmlCursor xmlCursorNewCursor = xmlObjectArr[i14].newCursor();
                    if (xmlCursorNewCursor.toParent() && xmlCursorNewCursor.getObject() == this) {
                        xmlCursorNewCursor.dispose();
                        break;
                    }
                    xmlCursorNewCursor.dispose();
                }
                i14++;
            }
            if (i14 >= xmlObjectArr.length || typeStore.find_element_user(qName, 0) != xmlObjectArr[i14]) {
                i10 = 0;
                i11 = 0;
                i12 = i14;
            } else {
                while (i13 < i14) {
                    ((XmlObjectBase) typeStore.insert_element_user(qName, i13)).set(xmlObjectArr[i13]);
                    i13++;
                }
                int i15 = i13 + 1;
                int i16 = i14 + 1;
                while (i16 < xmlObjectArr.length) {
                    XmlCursor xmlCursorNewCursor2 = xmlObjectArr[i16].isImmutable() ? null : xmlObjectArr[i16].newCursor();
                    if (xmlCursorNewCursor2 != null && xmlCursorNewCursor2.toParent() && xmlCursorNewCursor2.getObject() == this) {
                        xmlCursorNewCursor2.dispose();
                        if (typeStore.find_element_user(qName, i15) != xmlObjectArr[i16]) {
                            break;
                        }
                    } else {
                        xmlCursorNewCursor2.dispose();
                        ((XmlObjectBase) typeStore.insert_element_user(qName, i15)).set(xmlObjectArr[i16]);
                    }
                    i16++;
                    i15++;
                }
                i12 = i16;
                i11 = i15;
                iCount_elements = typeStore.count_elements(qName);
                i10 = i12;
            }
            for (int i17 = i12; i17 < xmlObjectArr.length; i17++) {
                ((XmlObjectBase) typeStore.add_element_user(qName)).set(xmlObjectArr[i17]);
            }
            int iF = iCount_elements;
            while (iF > (i12 - i10) + i11) {
                iF = C0644w3.f(iF, 1, typeStore, qName, iF, -1);
            }
            while (i10 < i12) {
                if (i11 >= iF) {
                    typeStoreUserFind_element_user = typeStore.add_element_user(qName);
                } else {
                    typeStoreUserFind_element_user = typeStore.find_element_user(qName, i11);
                }
                ((XmlObjectBase) typeStoreUserFind_element_user).set(xmlObjectArr[i10]);
                i10++;
                i11++;
            }
            return;
        }
        for (int iCount_elements2 = typeStore.count_elements(qName); iCount_elements2 > 0; iCount_elements2--) {
            typeStore.remove_element(qName, 0);
        }
    }

    public void arraySetterHelper(XmlObject[] xmlObjectArr, QName qName, QNameSet qNameSet) throws Throwable {
        int i10;
        int i11;
        int i12;
        TypeStoreUser typeStoreUserFind_element_user;
        TypeStore typeStore = get_store();
        int i13 = 0;
        if (xmlObjectArr != null && xmlObjectArr.length != 0) {
            int iCount_elements = typeStore.count_elements(qNameSet);
            int i14 = 0;
            while (true) {
                if (i14 >= xmlObjectArr.length) {
                    break;
                }
                if (!xmlObjectArr[i14].isImmutable()) {
                    XmlCursor xmlCursorNewCursor = xmlObjectArr[i14].newCursor();
                    if (xmlCursorNewCursor.toParent() && xmlCursorNewCursor.getObject() == this) {
                        xmlCursorNewCursor.dispose();
                        break;
                    }
                    xmlCursorNewCursor.dispose();
                }
                i14++;
            }
            if (i14 >= xmlObjectArr.length || typeStore.find_element_user(qNameSet, 0) != xmlObjectArr[i14]) {
                i10 = 0;
                i11 = 0;
                i12 = i14;
            } else {
                while (i13 < i14) {
                    ((XmlObjectBase) typeStore.insert_element_user(qNameSet, qName, i13)).set(xmlObjectArr[i13]);
                    i13++;
                }
                int i15 = i13 + 1;
                int i16 = i14 + 1;
                while (i16 < xmlObjectArr.length) {
                    XmlCursor xmlCursorNewCursor2 = xmlObjectArr[i16].isImmutable() ? null : xmlObjectArr[i16].newCursor();
                    if (xmlCursorNewCursor2 != null && xmlCursorNewCursor2.toParent() && xmlCursorNewCursor2.getObject() == this) {
                        xmlCursorNewCursor2.dispose();
                        if (typeStore.find_element_user(qNameSet, i15) != xmlObjectArr[i16]) {
                            break;
                        }
                    } else {
                        xmlCursorNewCursor2.dispose();
                        ((XmlObjectBase) typeStore.insert_element_user(qNameSet, qName, i15)).set(xmlObjectArr[i16]);
                    }
                    i16++;
                    i15++;
                }
                i12 = i16;
                i11 = i15;
                iCount_elements = typeStore.count_elements(qName);
                i10 = i12;
            }
            for (int i17 = i12; i17 < xmlObjectArr.length; i17++) {
                ((XmlObjectBase) typeStore.add_element_user(qName)).set(xmlObjectArr[i17]);
            }
            int iC = iCount_elements;
            while (iC > (i12 - i10) + i11) {
                iC = f.c(iC, 1, typeStore, qNameSet, iC, -1);
            }
            while (i10 < i12) {
                if (i11 >= iC) {
                    typeStoreUserFind_element_user = typeStore.add_element_user(qName);
                } else {
                    typeStoreUserFind_element_user = typeStore.find_element_user(qNameSet, i11);
                }
                ((XmlObjectBase) typeStoreUserFind_element_user).set(xmlObjectArr[i10]);
                i10++;
                i11++;
            }
            return;
        }
        for (int iCount_elements2 = typeStore.count_elements(qNameSet); iCount_elements2 > 0; iCount_elements2--) {
            typeStore.remove_element(qNameSet, 0);
        }
    }
}

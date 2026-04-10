package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlTokenSource;

/* JADX INFO: loaded from: classes7.dex */
public abstract class JavaNotationHolderEx extends JavaNotationHolder {
    private SchemaType _schemaType;

    public JavaNotationHolderEx(SchemaType schemaType, boolean z4) {
        this._schemaType = schemaType;
        initComplexType(z4, false);
    }

    private static boolean check(String str, SchemaType schemaType) {
        XmlTokenSource facet = schemaType.getFacet(0);
        if (facet != null) {
            if (str.length() == ((XmlObjectBase) facet).bigIntegerValue().intValue()) {
                return false;
            }
        }
        XmlTokenSource facet2 = schemaType.getFacet(1);
        if (facet2 != null) {
            if (str.length() < ((XmlObjectBase) facet2).bigIntegerValue().intValue()) {
                return false;
            }
        }
        XmlTokenSource facet3 = schemaType.getFacet(2);
        if (facet3 != null) {
            if (str.length() > ((XmlObjectBase) facet3).bigIntegerValue().intValue()) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.xmlbeans.impl.values.JavaQNameHolder, org.apache.xmlbeans.impl.values.XmlObjectBase
    public int get_wscanon_rule() {
        return schemaType().getWhiteSpaceRule();
    }

    @Override // org.apache.xmlbeans.impl.values.JavaNotationHolder, org.apache.xmlbeans.impl.values.JavaQNameHolder, org.apache.xmlbeans.impl.values.XmlObjectBase, org.apache.xmlbeans.XmlObject
    public SchemaType schemaType() {
        return this._schemaType;
    }

    @Override // org.apache.xmlbeans.impl.values.XmlObjectBase
    public void set_notation(String str) {
        set_text(str);
    }

    @Override // org.apache.xmlbeans.impl.values.JavaQNameHolder, org.apache.xmlbeans.impl.values.XmlObjectBase
    public void set_text(String str) {
        if (_validateOnSet()) {
            if (!check(str, this._schemaType)) {
                throw new XmlValueOutOfRangeException();
            }
            if (!this._schemaType.matchPatternFacet(str)) {
                throw new XmlValueOutOfRangeException();
            }
        }
        super.set_text(str);
    }
}

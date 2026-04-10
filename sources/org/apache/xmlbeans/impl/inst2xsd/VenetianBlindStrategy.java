package org.apache.xmlbeans.impl.inst2xsd;

import androidx.appcompat.widget.a;
import javax.xml.namespace.QName;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.xmlbeans.impl.inst2xsd.util.Element;
import org.apache.xmlbeans.impl.inst2xsd.util.Type;
import org.apache.xmlbeans.impl.inst2xsd.util.TypeSystemHolder;

/* JADX INFO: loaded from: classes7.dex */
public class VenetianBlindStrategy extends RussianDollStrategy implements XsdGenStrategy {
    private boolean compatibleTypes(Type type, Type type2) {
        return true;
    }

    @Override // org.apache.xmlbeans.impl.inst2xsd.RussianDollStrategy
    public void checkIfReferenceToGlobalTypeIsNeeded(Element element, TypeSystemHolder typeSystemHolder, Inst2XsdOptions inst2XsdOptions) {
        Type type = element.getType();
        QName name = element.getName();
        if (type.isGlobal() || !type.isComplexType()) {
            return;
        }
        int i10 = 0;
        while (true) {
            String namespaceURI = name.getNamespaceURI();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(name.getLocalPart());
            stringBuffer.append(PackageRelationship.TYPE_ATTRIBUTE_NAME);
            stringBuffer.append(i10 != 0 ? a.f("", i10) : "");
            type.setName(new QName(namespaceURI, stringBuffer.toString()));
            Type globalType = typeSystemHolder.getGlobalType(type.getName());
            if (globalType == null) {
                type.setGlobal(true);
                typeSystemHolder.addGlobalType(type);
                return;
            } else {
                if (compatibleTypes(globalType, type)) {
                    combineTypes(globalType, type, inst2XsdOptions);
                    element.setType(globalType);
                    return;
                }
                i10++;
            }
        }
    }
}

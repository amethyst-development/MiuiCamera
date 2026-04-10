package org.apache.xmlbeans.impl.jam.visitor;

import java.util.HashMap;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JMethod;
import org.apache.xmlbeans.impl.jam.JProperty;
import org.apache.xmlbeans.impl.jam.internal.elements.PropertyImpl;
import org.apache.xmlbeans.impl.jam.mutable.MClass;

/* JADX INFO: loaded from: classes7.dex */
public class PropertyInitializer extends MVisitor {
    private void addProperties(MClass mClass, boolean z4) {
        JMethod[] declaredMethods = z4 ? mClass.getDeclaredMethods() : mClass.getMethods();
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < declaredMethods.length; i10++) {
            String simpleName = declaredMethods[i10].getSimpleName();
            if ((simpleName.startsWith("get") && simpleName.length() > 3) || (simpleName.startsWith("is") && simpleName.length() > 2)) {
                JClass returnType = declaredMethods[i10].getReturnType();
                if (returnType != null && declaredMethods[i10].getParameters().length <= 0) {
                    simpleName = simpleName.startsWith("get") ? simpleName.substring(3) : simpleName.substring(2);
                    JProperty jProperty = (JProperty) map.get(simpleName);
                    if (jProperty == null) {
                        map.put(simpleName, z4 ? mClass.addNewDeclaredProperty(simpleName, declaredMethods[i10], null) : mClass.addNewProperty(simpleName, declaredMethods[i10], null));
                    } else if (returnType.equals(jProperty.getType())) {
                        ((PropertyImpl) jProperty).setGetter(declaredMethods[i10]);
                    }
                    if (!simpleName.startsWith("set")) {
                    }
                }
            } else if (!simpleName.startsWith("set") && simpleName.length() > 3 && declaredMethods[i10].getParameters().length == 1) {
                JClass type = declaredMethods[i10].getParameters()[0].getType();
                String strSubstring = simpleName.substring(3);
                JProperty jProperty2 = (JProperty) map.get(strSubstring);
                if (jProperty2 == null) {
                    map.put(strSubstring, z4 ? mClass.addNewDeclaredProperty(strSubstring, null, declaredMethods[i10]) : mClass.addNewProperty(strSubstring, null, declaredMethods[i10]));
                } else if (type.equals(jProperty2.getType())) {
                    ((PropertyImpl) jProperty2).setSetter(declaredMethods[i10]);
                }
            }
        }
    }

    @Override // org.apache.xmlbeans.impl.jam.visitor.MVisitor
    public void visit(MClass mClass) {
        addProperties(mClass, true);
        addProperties(mClass, false);
    }
}

package org.apache.xmlbeans.impl.config;

import androidx.constraintlayout.core.a;
import okhttp3.HttpUrl;
import org.apache.xmlbeans.InterfaceExtension;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JMethod;
import org.apache.xmlbeans.impl.jam.JParameter;
import org.apache.xmlbeans.impl.jam.JamClassLoader;
import org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig;

/* JADX INFO: loaded from: classes7.dex */
public class InterfaceExtensionImpl implements InterfaceExtension {
    private String _delegateToClassName;
    private String _interfaceClassName;
    private MethodSignatureImpl[] _methods;
    private NameSet _xbeanSet;

    public static class MethodSignatureImpl implements InterfaceExtension.MethodSignature {
        private final int NOTINITIALIZED = -1;
        private String[] _exceptions;
        private int _hashCode;
        private String _intfName;
        private String _name;
        private String[] _params;
        private String _return;
        private String _signature;

        public MethodSignatureImpl(String str, JMethod jMethod) {
            this._hashCode = -1;
            if (str == null || jMethod == null) {
                StringBuffer stringBuffer = new StringBuffer("Interface: ");
                stringBuffer.append(str);
                stringBuffer.append(" method: ");
                stringBuffer.append(jMethod);
                throw new IllegalArgumentException(stringBuffer.toString());
            }
            this._intfName = str;
            this._hashCode = -1;
            this._signature = null;
            this._name = jMethod.getSimpleName();
            this._return = jMethod.getReturnType().getQualifiedName().replace('$', NameUtil.PERIOD);
            JParameter[] parameters = jMethod.getParameters();
            this._params = new String[parameters.length];
            for (int i10 = 0; i10 < parameters.length; i10++) {
                this._params[i10] = parameters[i10].getType().getQualifiedName().replace('$', NameUtil.PERIOD);
            }
            JClass[] exceptionTypes = jMethod.getExceptionTypes();
            this._exceptions = new String[exceptionTypes.length];
            for (int i11 = 0; i11 < exceptionTypes.length; i11++) {
                this._exceptions[i11] = exceptionTypes[i11].getQualifiedName().replace('$', NameUtil.PERIOD);
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MethodSignatureImpl)) {
                return false;
            }
            MethodSignatureImpl methodSignatureImpl = (MethodSignatureImpl) obj;
            if (!methodSignatureImpl.getName().equals(getName())) {
                return false;
            }
            String[] parameterTypes = getParameterTypes();
            String[] parameterTypes2 = methodSignatureImpl.getParameterTypes();
            if (parameterTypes2.length != parameterTypes.length) {
                return false;
            }
            for (int i10 = 0; i10 < parameterTypes.length; i10++) {
                if (!parameterTypes2[i10].equals(parameterTypes[i10])) {
                    return false;
                }
            }
            return this._intfName.equals(methodSignatureImpl._intfName);
        }

        @Override // org.apache.xmlbeans.InterfaceExtension.MethodSignature
        public String[] getExceptionTypes() {
            return this._exceptions;
        }

        public String getInterfaceName() {
            return this._intfName;
        }

        @Override // org.apache.xmlbeans.InterfaceExtension.MethodSignature
        public String getName() {
            return this._name;
        }

        @Override // org.apache.xmlbeans.InterfaceExtension.MethodSignature
        public String[] getParameterTypes() {
            return this._params;
        }

        @Override // org.apache.xmlbeans.InterfaceExtension.MethodSignature
        public String getReturnType() {
            return this._return;
        }

        public String getSignature() {
            String str = this._signature;
            if (str != null) {
                return str;
            }
            StringBuffer stringBuffer = new StringBuffer(60);
            stringBuffer.append(this._name);
            stringBuffer.append("(");
            int i10 = 0;
            while (i10 < this._params.length) {
                stringBuffer.append(i10 == 0 ? "" : " ,");
                stringBuffer.append(this._params[i10]);
                i10++;
            }
            stringBuffer.append(")");
            String string = stringBuffer.toString();
            this._signature = string;
            return string;
        }

        public int hashCode() {
            int i10 = this._hashCode;
            if (i10 != -1) {
                return i10;
            }
            int iHashCode = getName().hashCode();
            for (String str : getParameterTypes()) {
                iHashCode = (iHashCode * 19) + str.hashCode();
            }
            int iHashCode2 = (this._intfName.hashCode() * 21) + iHashCode;
            this._hashCode = iHashCode2;
            return iHashCode2;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(getReturnType());
            stringBuffer.append(" ");
            stringBuffer.append(getSignature());
            return stringBuffer.toString();
        }
    }

    public static String emitType(JClass jClass) {
        if (!jClass.isArrayType()) {
            return jClass.getQualifiedName().replace('$', NameUtil.PERIOD);
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(emitType(jClass.getArrayComponentType()));
        stringBuffer.append(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
        return stringBuffer.toString();
    }

    public static JMethod getMethod(JClass jClass, String str, JClass[] jClassArr) {
        for (JMethod jMethod : jClass.getMethods()) {
            if (str.equals(jMethod.getSimpleName())) {
                JParameter[] parameters = jMethod.getParameters();
                if (parameters.length == jClassArr.length) {
                    for (int i10 = 0; i10 < parameters.length; i10++) {
                        parameters[i10].getType().equals(jClassArr[i10]);
                    }
                    return jMethod;
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String listTypes(JClass[] jClassArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < jClassArr.length; i10++) {
            JClass jClass = jClassArr[i10];
            if (i10 > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(emitType(jClass));
        }
        return stringBuffer.toString();
    }

    public static InterfaceExtensionImpl newInstance(JamClassLoader jamClassLoader, NameSet nameSet, Extensionconfig.Interface r52) {
        InterfaceExtensionImpl interfaceExtensionImpl = new InterfaceExtensionImpl();
        interfaceExtensionImpl._xbeanSet = nameSet;
        JClass jClassValidateInterface = validateInterface(jamClassLoader, r52.getName(), r52);
        if (jClassValidateInterface == null) {
            StringBuffer stringBuffer = new StringBuffer("Interface '");
            stringBuffer.append(r52.getStaticHandler());
            stringBuffer.append("' not found.");
            BindingConfigImpl.error(stringBuffer.toString(), r52);
            return null;
        }
        interfaceExtensionImpl._interfaceClassName = jClassValidateInterface.getQualifiedName();
        String staticHandler = r52.getStaticHandler();
        interfaceExtensionImpl._delegateToClassName = staticHandler;
        JClass jClassValidateClass = validateClass(jamClassLoader, staticHandler, r52);
        if (jClassValidateClass != null) {
            if (interfaceExtensionImpl.validateMethods(jClassValidateInterface, jClassValidateClass, r52)) {
                return interfaceExtensionImpl;
            }
            return null;
        }
        StringBuffer stringBuffer2 = new StringBuffer("Handler class '");
        stringBuffer2.append(r52.getStaticHandler());
        stringBuffer2.append("' not found on classpath, skip validation.");
        BindingConfigImpl.warning(stringBuffer2.toString(), r52);
        return interfaceExtensionImpl;
    }

    public static JClass validateClass(JamClassLoader jamClassLoader, String str, XmlObject xmlObject) {
        return validateJava(jamClassLoader, str, false, xmlObject);
    }

    private static JClass validateInterface(JamClassLoader jamClassLoader, String str, XmlObject xmlObject) {
        return validateJava(jamClassLoader, str, true, xmlObject);
    }

    public static JClass validateJava(JamClassLoader jamClassLoader, String str, boolean z4, XmlObject xmlObject) {
        if (jamClassLoader == null) {
            return null;
        }
        String str2 = z4 ? "Interface" : "Class";
        JClass jClassLoadClass = jamClassLoader.loadClass(str);
        if (jClassLoadClass == null || jClassLoadClass.isUnresolvedType()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str2);
            stringBuffer.append(" '");
            stringBuffer.append(str);
            stringBuffer.append("' not found.");
            BindingConfigImpl.error(stringBuffer.toString(), xmlObject);
            return null;
        }
        if ((z4 && !jClassLoadClass.isInterface()) || (!z4 && jClassLoadClass.isInterface())) {
            StringBuffer stringBufferF = a.f("'", str, "' must be ");
            stringBufferF.append(z4 ? "an interface" : "a class");
            stringBufferF.append(".");
            BindingConfigImpl.error(stringBufferF.toString(), xmlObject);
        }
        if (!jClassLoadClass.isPublic()) {
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(str2);
            stringBuffer2.append(" '");
            stringBuffer2.append(str);
            stringBuffer2.append("' is not public.");
            BindingConfigImpl.error(stringBuffer2.toString(), xmlObject);
        }
        return jClassLoadClass;
    }

    private JMethod validateMethod(JClass jClass, JClass jClass2, JMethod jMethod, XmlObject xmlObject) {
        String simpleName = jMethod.getSimpleName();
        JParameter[] parameters = jMethod.getParameters();
        JClass returnType = jMethod.getReturnType();
        int length = parameters.length + 1;
        JClass[] jClassArr = new JClass[length];
        jClassArr[0] = returnType.forName("org.apache.xmlbeans.XmlObject");
        for (int i10 = 1; i10 < length; i10++) {
            jClassArr[i10] = parameters[i10 - 1].getType();
        }
        JMethod method = getMethod(jClass2, simpleName, jClassArr);
        if (method == null) {
            StringBuffer stringBuffer = new StringBuffer("Handler class '");
            stringBuffer.append(jClass2.getQualifiedName());
            stringBuffer.append("' does not contain method ");
            stringBuffer.append(simpleName);
            stringBuffer.append("(");
            stringBuffer.append(listTypes(jClassArr));
            stringBuffer.append(")");
            BindingConfigImpl.error(stringBuffer.toString(), xmlObject);
            return null;
        }
        JClass[] exceptionTypes = jMethod.getExceptionTypes();
        JClass[] exceptionTypes2 = method.getExceptionTypes();
        if (exceptionTypes2.length != exceptionTypes.length) {
            StringBuffer stringBuffer2 = new StringBuffer("Handler method '");
            stringBuffer2.append(jClass2.getQualifiedName());
            stringBuffer2.append(".");
            stringBuffer2.append(simpleName);
            stringBuffer2.append("(");
            stringBuffer2.append(listTypes(jClassArr));
            stringBuffer2.append(")' must declare the same exceptions as the interface method '");
            stringBuffer2.append(jClass.getQualifiedName());
            stringBuffer2.append(".");
            stringBuffer2.append(simpleName);
            stringBuffer2.append("(");
            stringBuffer2.append(listTypes(parameters));
            BindingConfigImpl.error(stringBuffer2.toString(), xmlObject);
            return null;
        }
        for (int i11 = 0; i11 < exceptionTypes2.length; i11++) {
            if (exceptionTypes2[i11] != exceptionTypes[i11]) {
                StringBuffer stringBuffer3 = new StringBuffer("Handler method '");
                stringBuffer3.append(jClass2.getQualifiedName());
                stringBuffer3.append(".");
                stringBuffer3.append(simpleName);
                stringBuffer3.append("(");
                stringBuffer3.append(listTypes(jClassArr));
                stringBuffer3.append(")' must declare the same exceptions as the interface method '");
                stringBuffer3.append(jClass.getQualifiedName());
                stringBuffer3.append(".");
                stringBuffer3.append(simpleName);
                stringBuffer3.append("(");
                stringBuffer3.append(listTypes(parameters));
                BindingConfigImpl.error(stringBuffer3.toString(), xmlObject);
                return null;
            }
        }
        if (!method.isPublic() || !method.isStatic()) {
            StringBuffer stringBuffer4 = new StringBuffer("Method '");
            stringBuffer4.append(jClass2.getQualifiedName());
            stringBuffer4.append(".");
            stringBuffer4.append(simpleName);
            stringBuffer4.append("(");
            stringBuffer4.append(listTypes(jClassArr));
            stringBuffer4.append(")' must be declared public and static.");
            BindingConfigImpl.error(stringBuffer4.toString(), xmlObject);
            return null;
        }
        if (returnType.equals(method.getReturnType())) {
            return jMethod;
        }
        StringBuffer stringBuffer5 = new StringBuffer("Return type for method '");
        stringBuffer5.append(method.getReturnType());
        stringBuffer5.append(" ");
        stringBuffer5.append(jClass2.getQualifiedName());
        stringBuffer5.append(".");
        stringBuffer5.append(simpleName);
        stringBuffer5.append("(");
        stringBuffer5.append(listTypes(jClassArr));
        stringBuffer5.append(")' does not match the return type of the interface method :'");
        stringBuffer5.append(returnType);
        stringBuffer5.append("'.");
        BindingConfigImpl.error(stringBuffer5.toString(), xmlObject);
        return null;
    }

    private boolean validateMethods(JClass jClass, JClass jClass2, XmlObject xmlObject) {
        JMethod[] methods = jClass.getMethods();
        this._methods = new MethodSignatureImpl[methods.length];
        boolean z4 = true;
        for (int i10 = 0; i10 < methods.length; i10++) {
            JMethod jMethodValidateMethod = validateMethod(jClass, jClass2, methods[i10], xmlObject);
            if (jMethodValidateMethod != null) {
                this._methods[i10] = new MethodSignatureImpl(getStaticHandler(), jMethodValidateMethod);
            } else {
                z4 = false;
            }
        }
        return z4;
    }

    public boolean contains(String str) {
        return this._xbeanSet.contains(str);
    }

    @Override // org.apache.xmlbeans.InterfaceExtension
    public String getInterface() {
        return this._interfaceClassName;
    }

    @Override // org.apache.xmlbeans.InterfaceExtension
    public InterfaceExtension.MethodSignature[] getMethods() {
        return this._methods;
    }

    @Override // org.apache.xmlbeans.InterfaceExtension
    public String getStaticHandler() {
        return this._delegateToClassName;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("  static handler: ");
        stringBuffer.append(this._delegateToClassName);
        stringBuffer.append("\n  interface: ");
        stringBuffer.append(this._interfaceClassName);
        stringBuffer.append("\n  name set: ");
        stringBuffer.append(this._xbeanSet);
        stringBuffer.append("\n");
        for (int i10 = 0; i10 < this._methods.length; i10++) {
            stringBuffer.append("  method[");
            stringBuffer.append(i10);
            stringBuffer.append("]=");
            stringBuffer.append(this._methods[i10]);
            stringBuffer.append("\n");
        }
        return stringBuffer.toString();
    }

    private static String listTypes(JParameter[] jParameterArr) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i10 = 0; i10 < jParameterArr.length; i10++) {
            JClass type = jParameterArr[i10].getType();
            if (i10 > 0) {
                stringBuffer.append(", ");
            }
            stringBuffer.append(emitType(type));
        }
        return stringBuffer.toString();
    }
}

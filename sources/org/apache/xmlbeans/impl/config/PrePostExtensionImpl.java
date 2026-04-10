package org.apache.xmlbeans.impl.config;

import A.C0542c0;
import org.apache.xmlbeans.PrePostExtension;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JMethod;
import org.apache.xmlbeans.impl.jam.JamClassLoader;
import org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig;

/* JADX INFO: loaded from: classes7.dex */
public class PrePostExtensionImpl implements PrePostExtension {
    static final /* synthetic */ boolean $assertionsDisabled;
    private static JClass[] PARAMTYPES_PREPOST;
    private static final String[] PARAMTYPES_STRING;
    private static final String SIGNATURE;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$config$PrePostExtensionImpl;
    private JClass _delegateToClass;
    private String _delegateToClassName;
    private JMethod _postSet;
    private JMethod _preSet;
    private NameSet _xbeanSet;

    static {
        if (class$org$apache$xmlbeans$impl$config$PrePostExtensionImpl == null) {
            class$org$apache$xmlbeans$impl$config$PrePostExtensionImpl = class$("org.apache.xmlbeans.impl.config.PrePostExtensionImpl");
        }
        $assertionsDisabled = true;
        PARAMTYPES_PREPOST = null;
        PARAMTYPES_STRING = new String[]{XmlErrorCodes.INT, "org.apache.xmlbeans.XmlObject", "javax.xml.namespace.QName", "boolean", XmlErrorCodes.INT};
        String string = "(";
        int i10 = 0;
        while (true) {
            String[] strArr = PARAMTYPES_STRING;
            if (i10 >= strArr.length) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(string);
                stringBuffer.append(")");
                SIGNATURE = stringBuffer.toString();
                return;
            }
            String str = strArr[i10];
            if (i10 != 0) {
                StringBuffer stringBuffer2 = new StringBuffer();
                stringBuffer2.append(string);
                stringBuffer2.append(", ");
                string = stringBuffer2.toString();
            }
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(string);
            stringBuffer3.append(str);
            string = stringBuffer3.toString();
            i10++;
        }
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    private void initParamPrePost(JamClassLoader jamClassLoader) {
        if (PARAMTYPES_PREPOST != null) {
            return;
        }
        PARAMTYPES_PREPOST = new JClass[PARAMTYPES_STRING.length];
        int i10 = 0;
        while (true) {
            JClass[] jClassArr = PARAMTYPES_PREPOST;
            if (i10 >= jClassArr.length) {
                return;
            }
            jClassArr[i10] = jamClassLoader.loadClass(PARAMTYPES_STRING[i10]);
            if (PARAMTYPES_PREPOST[i10] == null) {
                StringBuffer stringBuffer = new StringBuffer("JAM should have access to the following types ");
                stringBuffer.append(SIGNATURE);
                throw new IllegalStateException(stringBuffer.toString());
            }
            i10++;
        }
    }

    private boolean lookAfterPreAndPost(JamClassLoader jamClassLoader, XmlObject xmlObject) {
        if (!$assertionsDisabled && this._delegateToClass == null) {
            throw new AssertionError("Delegate to class handler expected.");
        }
        initParamPrePost(jamClassLoader);
        JMethod method = InterfaceExtensionImpl.getMethod(this._delegateToClass, "preSet", PARAMTYPES_PREPOST);
        this._preSet = method;
        if (method != null && !method.getReturnType().equals(jamClassLoader.loadClass("boolean"))) {
            StringBuffer stringBuffer = new StringBuffer("Method '");
            stringBuffer.append(this._delegateToClass.getSimpleName());
            stringBuffer.append(".preSet");
            stringBuffer.append(SIGNATURE);
            stringBuffer.append("' should return boolean to be considered for a preSet handler.");
            BindingConfigImpl.warning(stringBuffer.toString(), xmlObject);
            this._preSet = null;
        }
        JMethod method2 = InterfaceExtensionImpl.getMethod(this._delegateToClass, "postSet", PARAMTYPES_PREPOST);
        this._postSet = method2;
        if (this._preSet != null || method2 != null) {
            return true;
        }
        StringBuffer stringBuffer2 = new StringBuffer("prePostSet handler specified '");
        stringBuffer2.append(this._delegateToClass.getSimpleName());
        stringBuffer2.append("' but no preSet");
        String str = SIGNATURE;
        stringBuffer2.append(str);
        stringBuffer2.append(" or postSet");
        stringBuffer2.append(str);
        stringBuffer2.append(" methods found.");
        BindingConfigImpl.error(stringBuffer2.toString(), xmlObject);
        return false;
    }

    public static PrePostExtensionImpl newInstance(JamClassLoader jamClassLoader, NameSet nameSet, Extensionconfig.PrePostSet prePostSet) {
        if (prePostSet == null) {
            return null;
        }
        PrePostExtensionImpl prePostExtensionImpl = new PrePostExtensionImpl();
        prePostExtensionImpl._xbeanSet = nameSet;
        String staticHandler = prePostSet.getStaticHandler();
        prePostExtensionImpl._delegateToClassName = staticHandler;
        JClass jClassValidateClass = InterfaceExtensionImpl.validateClass(jamClassLoader, staticHandler, prePostSet);
        prePostExtensionImpl._delegateToClass = jClassValidateClass;
        if (jClassValidateClass != null) {
            if (prePostExtensionImpl.lookAfterPreAndPost(jamClassLoader, prePostSet)) {
                return prePostExtensionImpl;
            }
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer("Handler class '");
        stringBuffer.append(prePostSet.getStaticHandler());
        stringBuffer.append("' not found on classpath, skip validation.");
        BindingConfigImpl.warning(stringBuffer.toString(), prePostSet);
        return prePostExtensionImpl;
    }

    public boolean contains(String str) {
        return this._xbeanSet.contains(str);
    }

    public String getHandlerNameForJavaSource() {
        JClass jClass = this._delegateToClass;
        if (jClass == null) {
            return null;
        }
        return InterfaceExtensionImpl.emitType(jClass);
    }

    public NameSet getNameSet() {
        return this._xbeanSet;
    }

    @Override // org.apache.xmlbeans.PrePostExtension
    public String getStaticHandler() {
        return this._delegateToClassName;
    }

    public boolean hasNameSetIntersection(PrePostExtensionImpl prePostExtensionImpl) {
        return !NameSet.EMPTY.equals(this._xbeanSet.intersect(prePostExtensionImpl._xbeanSet));
    }

    @Override // org.apache.xmlbeans.PrePostExtension
    public boolean hasPostCall() {
        return this._postSet != null;
    }

    @Override // org.apache.xmlbeans.PrePostExtension
    public boolean hasPreCall() {
        return this._preSet != null;
    }
}

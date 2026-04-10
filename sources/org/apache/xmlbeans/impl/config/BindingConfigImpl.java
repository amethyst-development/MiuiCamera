package org.apache.xmlbeans.impl.config;

import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.xml.namespace.QName;
import org.apache.xmlbeans.BindingConfig;
import org.apache.xmlbeans.InterfaceExtension;
import org.apache.xmlbeans.PrePostExtension;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.impl.config.InterfaceExtensionImpl;
import org.apache.xmlbeans.impl.jam.JamClassLoader;
import org.apache.xmlbeans.impl.jam.JamServiceFactory;
import org.apache.xmlbeans.impl.jam.JamServiceParams;
import org.apache.xmlbeans.impl.schema.StscState;
import org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument;
import org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig;
import org.apache.xmlbeans.impl.xb.xmlconfig.Nsconfig;
import org.apache.xmlbeans.impl.xb.xmlconfig.Qnameconfig;

/* JADX INFO: loaded from: classes7.dex */
public class BindingConfigImpl extends BindingConfig {
    private List _interfaceExtensions;
    private Map _packageMap;
    private Map _packageMapByUriPrefix;
    private List _prePostExtensions;
    private Map _prefixMap;
    private Map _prefixMapByUriPrefix;
    private Map _qnameMap;
    private Map _suffixMap;
    private Map _suffixMapByUriPrefix;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private BindingConfigImpl() {
        Map map = Collections.EMPTY_MAP;
        this._packageMap = map;
        this._prefixMap = map;
        this._suffixMap = map;
        this._packageMapByUriPrefix = map;
        this._prefixMapByUriPrefix = map;
        this._suffixMapByUriPrefix = map;
        this._qnameMap = map;
        this._interfaceExtensions = new ArrayList();
        this._prePostExtensions = new ArrayList();
    }

    public static void error(String str, XmlObject xmlObject) {
        StscState.get().error(str, 0, xmlObject);
    }

    public static BindingConfig forConfigDocuments(ConfigDocument.Config[] configArr, File[] fileArr, File[] fileArr2) {
        return new BindingConfigImpl(configArr, fileArr, fileArr2);
    }

    private JamClassLoader getJamLoader(File[] fileArr, File[] fileArr2) {
        JamServiceFactory jamServiceFactory = JamServiceFactory.getInstance();
        JamServiceParams jamServiceParamsCreateServiceParams = jamServiceFactory.createServiceParams();
        jamServiceParamsCreateServiceParams.set14WarningsEnabled(false);
        jamServiceParamsCreateServiceParams.setShowWarnings(false);
        if (fileArr != null) {
            for (File file : fileArr) {
                jamServiceParamsCreateServiceParams.includeSourceFile(file);
            }
        }
        jamServiceParamsCreateServiceParams.addClassLoader(getClass().getClassLoader());
        if (fileArr2 != null) {
            for (File file2 : fileArr2) {
                jamServiceParamsCreateServiceParams.addClasspath(file2);
            }
        }
        try {
            return jamServiceFactory.createService(jamServiceParamsCreateServiceParams).getClassLoader();
        } catch (IOException unused) {
            error("Error when accessing .java files.", null);
            return null;
        }
    }

    private String lookup(Map map, Map map2, String str) {
        String strLookupByUriPrefix;
        if (str == null) {
            str = "";
        }
        String str2 = (String) map.get(str);
        return str2 != null ? str2 : (map2 == null || (strLookupByUriPrefix = lookupByUriPrefix(map2, str)) == null) ? (String) map.get("##any") : strLookupByUriPrefix;
    }

    private String lookupByUriPrefix(Map map, String str) {
        if (str == null || map.isEmpty()) {
            return null;
        }
        String str2 = null;
        for (String str3 : map.keySet()) {
            if (str2 == null || str3.length() >= str2.length()) {
                if (str.startsWith(str3)) {
                    str2 = str3;
                }
            }
        }
        if (str2 != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    private void recordExtensionSetting(File[] fileArr, File[] fileArr2, Extensionconfig extensionconfig) {
        NameSet nameSet;
        Object obj = extensionconfig.getFor();
        if ((obj instanceof String) && CloudFilterItem.FILTER_TYPE_ALL.equals(obj)) {
            nameSet = NameSet.EVERYTHING;
        } else if (obj instanceof List) {
            NameSetBuilder nameSetBuilder = new NameSetBuilder();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                nameSetBuilder.add((String) it.next());
            }
            nameSet = nameSetBuilder.toNameSet();
        } else {
            nameSet = null;
        }
        if (nameSet == null) {
            StringBuffer stringBuffer = new StringBuffer("Invalid value of attribute 'for' : '");
            stringBuffer.append(obj);
            stringBuffer.append("'.");
            error(stringBuffer.toString(), extensionconfig);
        }
        Extensionconfig.Interface[] interfaceArray = extensionconfig.getInterfaceArray();
        Extensionconfig.PrePostSet prePostSet = extensionconfig.getPrePostSet();
        if (interfaceArray.length > 0 || prePostSet != null) {
            JamClassLoader jamLoader = getJamLoader(fileArr, fileArr2);
            for (Extensionconfig.Interface r02 : interfaceArray) {
                addInterfaceExtension(InterfaceExtensionImpl.newInstance(jamLoader, nameSet, r02));
            }
            addPrePostExtension(PrePostExtensionImpl.newInstance(jamLoader, nameSet, prePostSet));
        }
    }

    private static void recordNamespacePrefixSetting(List list, String str, Map map) {
        if (str == null || list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            map.put(it.next(), str);
        }
    }

    private static void recordNamespaceSetting(Object obj, String str, Map map) {
        if (str == null) {
            return;
        }
        if (obj == null) {
            map.put("", str);
            return;
        }
        if ((obj instanceof String) && "##any".equals(obj)) {
            map.put(obj, str);
            return;
        }
        if (obj instanceof List) {
            for (String str2 : (List) obj) {
                if ("##local".equals(str2)) {
                    str2 = "";
                }
                map.put(str2, str);
            }
        }
    }

    public static void warning(String str, XmlObject xmlObject) {
        StscState.get().error(str, 1, xmlObject);
    }

    public void addInterfaceExtension(InterfaceExtensionImpl interfaceExtensionImpl) {
        if (interfaceExtensionImpl == null) {
            return;
        }
        this._interfaceExtensions.add(interfaceExtensionImpl);
    }

    public void addPrePostExtension(PrePostExtensionImpl prePostExtensionImpl) {
        if (prePostExtensionImpl == null) {
            return;
        }
        this._prePostExtensions.add(prePostExtensionImpl);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.BindingConfig
    public InterfaceExtension[] getInterfaceExtensions() {
        List list = this._interfaceExtensions;
        return (InterfaceExtension[]) list.toArray(new InterfaceExtension[list.size()]);
    }

    @Override // org.apache.xmlbeans.BindingConfig
    public PrePostExtension getPrePostExtension(String str) {
        for (int i10 = 0; i10 < this._prePostExtensions.size(); i10++) {
            PrePostExtensionImpl prePostExtensionImpl = (PrePostExtensionImpl) this._prePostExtensions.get(i10);
            if (prePostExtensionImpl.contains(str)) {
                return prePostExtensionImpl;
            }
        }
        return null;
    }

    @Override // org.apache.xmlbeans.BindingConfig
    public PrePostExtension[] getPrePostExtensions() {
        List list = this._prePostExtensions;
        return (PrePostExtension[]) list.toArray(new PrePostExtension[list.size()]);
    }

    @Override // org.apache.xmlbeans.BindingConfig
    public String lookupJavanameForQName(QName qName) {
        return (String) this._qnameMap.get(qName);
    }

    @Override // org.apache.xmlbeans.BindingConfig
    public String lookupPackageForNamespace(String str) {
        return lookup(this._packageMap, this._packageMapByUriPrefix, str);
    }

    @Override // org.apache.xmlbeans.BindingConfig
    public String lookupPrefixForNamespace(String str) {
        return lookup(this._prefixMap, this._prefixMapByUriPrefix, str);
    }

    @Override // org.apache.xmlbeans.BindingConfig
    public String lookupSuffixForNamespace(String str) {
        return lookup(this._suffixMap, this._suffixMapByUriPrefix, str);
    }

    public void secondPhaseValidation() {
        HashMap map = new HashMap();
        int i10 = 0;
        for (int i11 = 0; i11 < this._interfaceExtensions.size(); i11++) {
            InterfaceExtensionImpl.MethodSignatureImpl[] methodSignatureImplArr = (InterfaceExtensionImpl.MethodSignatureImpl[]) ((InterfaceExtensionImpl) this._interfaceExtensions.get(i11)).getMethods();
            for (int i12 = 0; i12 < methodSignatureImplArr.length; i12++) {
                InterfaceExtensionImpl.MethodSignatureImpl methodSignatureImpl = methodSignatureImplArr[i12];
                if (map.containsKey(methodSignatureImpl)) {
                    InterfaceExtensionImpl.MethodSignatureImpl methodSignatureImpl2 = (InterfaceExtensionImpl.MethodSignatureImpl) map.get(methodSignatureImplArr[i12]);
                    if (methodSignatureImpl.getReturnType().equals(methodSignatureImpl2.getReturnType())) {
                        return;
                    }
                    StringBuffer stringBuffer = new StringBuffer("Colliding methods '");
                    stringBuffer.append(methodSignatureImpl.getSignature());
                    stringBuffer.append("' in interfaces ");
                    stringBuffer.append(methodSignatureImpl.getInterfaceName());
                    stringBuffer.append(" and ");
                    stringBuffer.append(methodSignatureImpl2.getInterfaceName());
                    stringBuffer.append(".");
                    error(stringBuffer.toString(), null);
                    return;
                }
                InterfaceExtensionImpl.MethodSignatureImpl methodSignatureImpl3 = methodSignatureImplArr[i12];
                map.put(methodSignatureImpl3, methodSignatureImpl3);
            }
        }
        while (true) {
            if (i10 >= this._prePostExtensions.size() - 1) {
                return;
            }
            PrePostExtensionImpl prePostExtensionImpl = (PrePostExtensionImpl) this._prePostExtensions.get(i10);
            for (int i13 = 1; i13 < this._prePostExtensions.size(); i13++) {
                PrePostExtensionImpl prePostExtensionImpl2 = (PrePostExtensionImpl) this._prePostExtensions.get(i13);
                if (prePostExtensionImpl.hasNameSetIntersection(prePostExtensionImpl2)) {
                    StringBuffer stringBuffer2 = new StringBuffer("The applicable domain for handler '");
                    stringBuffer2.append(prePostExtensionImpl.getHandlerNameForJavaSource());
                    stringBuffer2.append("' intersects with the one for '");
                    stringBuffer2.append(prePostExtensionImpl2.getHandlerNameForJavaSource());
                    stringBuffer2.append("'.");
                    error(stringBuffer2.toString(), null);
                }
            }
            i10++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.BindingConfig
    public InterfaceExtension[] getInterfaceExtensions(String str) {
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < this._interfaceExtensions.size(); i10++) {
            InterfaceExtensionImpl interfaceExtensionImpl = (InterfaceExtensionImpl) this._interfaceExtensions.get(i10);
            if (interfaceExtensionImpl.contains(str)) {
                arrayList.add(interfaceExtensionImpl);
            }
        }
        return (InterfaceExtension[]) arrayList.toArray(new InterfaceExtension[arrayList.size()]);
    }

    private BindingConfigImpl(ConfigDocument.Config[] configArr, File[] fileArr, File[] fileArr2) {
        this._packageMap = new LinkedHashMap();
        this._prefixMap = new LinkedHashMap();
        this._suffixMap = new LinkedHashMap();
        this._packageMapByUriPrefix = new LinkedHashMap();
        this._prefixMapByUriPrefix = new LinkedHashMap();
        this._suffixMapByUriPrefix = new LinkedHashMap();
        this._qnameMap = new LinkedHashMap();
        this._interfaceExtensions = new ArrayList();
        this._prePostExtensions = new ArrayList();
        for (ConfigDocument.Config config : configArr) {
            Nsconfig[] namespaceArray = config.getNamespaceArray();
            for (int i10 = 0; i10 < namespaceArray.length; i10++) {
                recordNamespaceSetting(namespaceArray[i10].getUri(), namespaceArray[i10].getPackage(), this._packageMap);
                recordNamespaceSetting(namespaceArray[i10].getUri(), namespaceArray[i10].getPrefix(), this._prefixMap);
                recordNamespaceSetting(namespaceArray[i10].getUri(), namespaceArray[i10].getSuffix(), this._suffixMap);
                recordNamespacePrefixSetting(namespaceArray[i10].getUriprefix(), namespaceArray[i10].getPackage(), this._packageMapByUriPrefix);
                recordNamespacePrefixSetting(namespaceArray[i10].getUriprefix(), namespaceArray[i10].getPrefix(), this._prefixMapByUriPrefix);
                recordNamespacePrefixSetting(namespaceArray[i10].getUriprefix(), namespaceArray[i10].getSuffix(), this._suffixMapByUriPrefix);
            }
            Qnameconfig[] qnameArray = config.getQnameArray();
            for (int i11 = 0; i11 < qnameArray.length; i11++) {
                this._qnameMap.put(qnameArray[i11].getName(), qnameArray[i11].getJavaname());
            }
            for (Extensionconfig extensionconfig : config.getExtensionArray()) {
                recordExtensionSetting(fileArr, fileArr2, extensionconfig);
            }
        }
        secondPhaseValidation();
    }
}

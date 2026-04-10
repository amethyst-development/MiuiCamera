package org.apache.xmlbeans;

import javax.xml.namespace.QName;

/* JADX INFO: loaded from: classes7.dex */
public class BindingConfig {
    private static final InterfaceExtension[] EMPTY_INTERFACE_EXT_ARRAY = new InterfaceExtension[0];
    private static final PrePostExtension[] EMPTY_PREPOST_EXT_ARRAY = new PrePostExtension[0];

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public InterfaceExtension[] getInterfaceExtensions() {
        return EMPTY_INTERFACE_EXT_ARRAY;
    }

    public PrePostExtension getPrePostExtension(String str) {
        return null;
    }

    public PrePostExtension[] getPrePostExtensions() {
        return EMPTY_PREPOST_EXT_ARRAY;
    }

    public String lookupJavanameForQName(QName qName) {
        return null;
    }

    public String lookupPackageForNamespace(String str) {
        return null;
    }

    public String lookupPrefixForNamespace(String str) {
        return null;
    }

    public String lookupSuffixForNamespace(String str) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public InterfaceExtension[] getInterfaceExtensions(String str) {
        return EMPTY_INTERFACE_EXT_ARRAY;
    }
}

package org.apache.xmlbeans;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes7.dex */
public class SystemProperties {
    protected static Hashtable propertyH;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getProperty(String str) {
        if (propertyH == null) {
            try {
                propertyH = System.getProperties();
            } catch (SecurityException unused) {
                propertyH = new Hashtable();
                return null;
            }
        }
        return (String) propertyH.get(str);
    }

    public static void setPropertyH(Hashtable hashtable) {
        propertyH = hashtable;
    }

    public static String getProperty(String str, String str2) {
        String property = getProperty(str);
        return property == null ? str2 : property;
    }
}

package org.apache.xmlbeans.impl.soap;

import A.C0542c0;
import A.W;
import A.X;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Properties;
import org.apache.xmlbeans.SystemProperties;

/* JADX INFO: loaded from: classes7.dex */
class FactoryFinder {
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$soap$FactoryFinder;

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static Object find(String str, String str2) throws Throwable {
        try {
            String property = SystemProperties.getProperty(str);
            if (property != null) {
                return newInstance(property);
            }
        } catch (SecurityException unused) {
        }
        try {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(SystemProperties.getProperty("java.home"));
            String str3 = File.separator;
            stringBuffer.append(str3);
            stringBuffer.append("lib");
            stringBuffer.append(str3);
            stringBuffer.append("jaxm.properties");
            File file = new File(stringBuffer.toString());
            if (file.exists()) {
                FileInputStream fileInputStream = new FileInputStream(file);
                Properties properties = new Properties();
                properties.load(fileInputStream);
                fileInputStream.close();
                return newInstance(properties.getProperty(str));
            }
        } catch (Exception unused2) {
        }
        try {
            InputStream resource = getResource(W.f("META-INF/services/", str));
            if (resource != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(resource, "UTF-8"));
                String line = bufferedReader.readLine();
                bufferedReader.close();
                if (line != null && !"".equals(line)) {
                    return newInstance(line);
                }
            }
        } catch (Exception unused3) {
        }
        if (str2 != null) {
            return newInstance(str2);
        }
        throw new SOAPException(X.i("Provider for ", str, " cannot be found"), null);
    }

    private static InputStream getResource(String str) throws Throwable {
        ClassLoader contextClassLoader;
        try {
            contextClassLoader = Thread.currentThread().getContextClassLoader();
        } catch (SecurityException unused) {
            contextClassLoader = null;
        }
        InputStream systemResourceAsStream = contextClassLoader == null ? ClassLoader.getSystemResourceAsStream(str) : contextClassLoader.getResourceAsStream(str);
        if (systemResourceAsStream != null) {
            return systemResourceAsStream;
        }
        Class clsClass$ = class$org$apache$xmlbeans$impl$soap$FactoryFinder;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.xmlbeans.impl.soap.FactoryFinder");
            class$org$apache$xmlbeans$impl$soap$FactoryFinder = clsClass$;
        }
        return clsClass$.getClassLoader().getResourceAsStream(str);
    }

    private static Object newInstance(String str) throws Throwable {
        Class<?> clsLoadClass;
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            try {
                if (contextClassLoader == null) {
                    try {
                        clsLoadClass = Class.forName(str);
                    } catch (ClassNotFoundException e) {
                        throw new SOAPException(X.i("Provider ", str, " not found"), e);
                    }
                } else {
                    try {
                        clsLoadClass = contextClassLoader.loadClass(str);
                    } catch (ClassNotFoundException unused) {
                        clsLoadClass = null;
                    }
                }
                if (clsLoadClass == null) {
                    Class clsClass$ = class$org$apache$xmlbeans$impl$soap$FactoryFinder;
                    if (clsClass$ == null) {
                        clsClass$ = class$("org.apache.xmlbeans.impl.soap.FactoryFinder");
                        class$org$apache$xmlbeans$impl$soap$FactoryFinder = clsClass$;
                    }
                    clsLoadClass = clsClass$.getClassLoader().loadClass(str);
                }
                return clsLoadClass.newInstance();
            } catch (Exception e2) {
                StringBuffer stringBuffer = new StringBuffer("Provider ");
                stringBuffer.append(str);
                stringBuffer.append(" could not be instantiated: ");
                stringBuffer.append(e2);
                throw new SOAPException(stringBuffer.toString(), e2);
            }
        } catch (Exception e4) {
            throw new SOAPException(e4.toString(), e4);
        }
    }
}

package javax.xml.transform;

import A.W;
import A.X;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.InvocationTargetException;
import java.util.Properties;

/* JADX INFO: loaded from: classes6.dex */
class FactoryFinder {
    static /* synthetic */ Class class$java$lang$Thread = null;
    static /* synthetic */ Class class$javax$xml$transform$FactoryFinder = null;
    private static final boolean debug = false;

    public static class ConfigurationError extends Error {
        private Exception exception;

        public ConfigurationError(String str, Exception exc) {
            super(str);
            this.exception = exc;
        }

        public Exception getException() {
            return this.exception;
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw new NoClassDefFoundError(e.getMessage());
        }
    }

    private static void debugPrintln(String str) {
    }

    public static Object find(String str, String str2) throws ConfigurationError {
        BufferedReader bufferedReader;
        debugPrintln("debug is on");
        ClassLoader classLoaderFindClassLoader = findClassLoader();
        try {
            String property = System.getProperty(str);
            if (property != null) {
                debugPrintln("found system property ".concat(property));
                return newInstance(property, classLoaderFindClassLoader);
            }
        } catch (SecurityException unused) {
        }
        try {
            String property2 = System.getProperty("java.home");
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(property2);
            String str3 = File.separator;
            stringBuffer.append(str3);
            stringBuffer.append("lib");
            stringBuffer.append(str3);
            stringBuffer.append("jaxp.properties");
            File file = new File(stringBuffer.toString());
            if (file.exists()) {
                Properties properties = new Properties();
                properties.load(new FileInputStream(file));
                String property3 = properties.getProperty(str);
                StringBuffer stringBuffer2 = new StringBuffer("found java.home property ");
                stringBuffer2.append(property3);
                debugPrintln(stringBuffer2.toString());
                return newInstance(property3, classLoaderFindClassLoader);
            }
        } catch (Exception unused2) {
        }
        String strF = W.f("META-INF/services/", str);
        try {
            InputStream systemResourceAsStream = classLoaderFindClassLoader == null ? ClassLoader.getSystemResourceAsStream(strF) : classLoaderFindClassLoader.getResourceAsStream(strF);
            if (systemResourceAsStream != null) {
                StringBuffer stringBuffer3 = new StringBuffer("found ");
                stringBuffer3.append(strF);
                debugPrintln(stringBuffer3.toString());
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(systemResourceAsStream, "UTF-8"));
                } catch (UnsupportedEncodingException unused3) {
                    bufferedReader = new BufferedReader(new InputStreamReader(systemResourceAsStream));
                }
                String line = bufferedReader.readLine();
                bufferedReader.close();
                if (line != null && !"".equals(line)) {
                    debugPrintln("loaded from services: ".concat(line));
                    return newInstance(line, classLoaderFindClassLoader);
                }
            }
        } catch (Exception unused4) {
        }
        if (str2 == null) {
            throw new ConfigurationError(X.i("Provider for ", str, " cannot be found"), null);
        }
        debugPrintln("loaded from fallback value: ".concat(str2));
        return newInstance(str2, classLoaderFindClassLoader);
    }

    private static ClassLoader findClassLoader() throws ConfigurationError {
        try {
            Class clsClass$ = class$java$lang$Thread;
            if (clsClass$ == null) {
                clsClass$ = class$("java.lang.Thread");
                class$java$lang$Thread = clsClass$;
            }
            try {
                return (ClassLoader) clsClass$.getMethod("getContextClassLoader", null).invoke(Thread.currentThread(), null);
            } catch (IllegalAccessException e) {
                throw new ConfigurationError("Unexpected IllegalAccessException", e);
            } catch (InvocationTargetException e2) {
                throw new ConfigurationError("Unexpected InvocationTargetException", e2);
            }
        } catch (NoSuchMethodException unused) {
            debugPrintln("assuming JDK 1.1");
            Class clsClass$2 = class$javax$xml$transform$FactoryFinder;
            if (clsClass$2 == null) {
                clsClass$2 = class$("javax.xml.transform.FactoryFinder");
                class$javax$xml$transform$FactoryFinder = clsClass$2;
            }
            return clsClass$2.getClassLoader();
        }
    }

    private static Object newInstance(String str, ClassLoader classLoader) throws ConfigurationError {
        try {
            return (classLoader == null ? Class.forName(str) : classLoader.loadClass(str)).newInstance();
        } catch (ClassNotFoundException e) {
            throw new ConfigurationError(X.i("Provider ", str, " not found"), e);
        } catch (Exception e2) {
            StringBuffer stringBuffer = new StringBuffer("Provider ");
            stringBuffer.append(str);
            stringBuffer.append(" could not be instantiated: ");
            stringBuffer.append(e2);
            throw new ConfigurationError(stringBuffer.toString(), e2);
        }
    }
}

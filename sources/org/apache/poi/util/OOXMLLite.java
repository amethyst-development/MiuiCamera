package org.apache.poi.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import junit.framework.TestSuite;
import junit.textui.TestRunner;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes7.dex */
public final class OOXMLLite {
    private static final Field _classes;
    private File _destDest;
    private File _ooxmlJar;
    private File _testDir;

    static {
        try {
            Field declaredField = ClassLoader.class.getDeclaredField("classes");
            _classes = declaredField;
            declaredField.setAccessible(true);
        } catch (Throwable th2) {
            throw new RuntimeException(th2);
        }
    }

    public OOXMLLite(String str, String str2, String str3) {
        this._destDest = new File(str);
        this._testDir = new File(str2);
        this._ooxmlJar = new File(str3);
    }

    private static void collectTests(File file, File file2, List<String> list, String str) {
        if (!file2.isDirectory()) {
            String strReplace = file2.getAbsolutePath().substring(file.getAbsolutePath().length() + 1).replace(File.separator, ".");
            if (strReplace.matches(str)) {
                list.add(strReplace);
                return;
            }
            return;
        }
        for (File file3 : file2.listFiles()) {
            collectTests(file, file3, list, str);
        }
    }

    private static void copyFile(InputStream inputStream, File file) throws IOException {
        file.getParentFile().mkdirs();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            IOUtils.copy(inputStream, fileOutputStream);
        } finally {
            fileOutputStream.close();
        }
    }

    private static Map<String, Class<?>> getLoadedClasses(String str) {
        try {
            Vector<Class> vector = (Vector) _classes.get(ClassLoader.getSystemClassLoader());
            HashMap map = new HashMap();
            for (Class cls : vector) {
                if (cls.getProtectionDomain().getCodeSource().getLocation().toString().indexOf(str) != -1) {
                    map.put(cls.getName(), cls);
                }
            }
            return map;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] strArr) throws IOException {
        String str = null;
        String str2 = null;
        int i10 = 0;
        String str3 = null;
        while (i10 < strArr.length) {
            if (strArr[i10].equals("-dest")) {
                i10++;
                str = strArr[i10];
            } else if (strArr[i10].equals("-test")) {
                i10++;
                str3 = strArr[i10];
            } else if (strArr[i10].equals("-ooxml")) {
                i10++;
                str2 = strArr[i10];
            }
            i10++;
        }
        new OOXMLLite(str, str3, str2).build();
    }

    public void build() throws IOException {
        ArrayList<String> arrayList = new ArrayList();
        System.out.println("Collecting unit tests from " + this._testDir);
        File file = this._testDir;
        collectTests(file, file, arrayList, ".+?\\.Test.+?\\.class$");
        TestSuite testSuite = new TestSuite();
        for (String str : arrayList) {
            if (str.indexOf(36) == -1) {
                try {
                    testSuite.addTestSuite(Class.forName(str.replace(".class", "")));
                } catch (ClassNotFoundException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        TestRunner.run(testSuite);
        System.out.println("Copying classes to " + this._destDest);
        for (Class<?> cls : getLoadedClasses(this._ooxmlJar.getName()).values()) {
            String str2 = cls.getName().replace(NameUtil.PERIOD, '/') + ".class";
            copyFile(cls.getResourceAsStream("/" + str2), new File(this._destDest, str2));
            if (cls.isInterface()) {
                for (Class<?> cls2 : cls.getDeclaredClasses()) {
                    String str3 = cls2.getName().replace(NameUtil.PERIOD, '/') + ".class";
                    copyFile(cls2.getResourceAsStream("/" + str3), new File(this._destDest, str3));
                }
            }
        }
        System.out.println("Copying .xsb resources");
        JarFile jarFile = new JarFile(this._ooxmlJar);
        Enumeration<JarEntry> enumerationEntries = jarFile.entries();
        while (enumerationEntries.hasMoreElements()) {
            JarEntry jarEntryNextElement = enumerationEntries.nextElement();
            if (jarEntryNextElement.getName().matches("schemaorg_apache_xmlbeans/system/\\w+/\\w+\\.xsb")) {
                copyFile(jarFile.getInputStream(jarEntryNextElement), new File(this._destDest, jarEntryNextElement.getName()));
            }
        }
        jarFile.close();
    }
}

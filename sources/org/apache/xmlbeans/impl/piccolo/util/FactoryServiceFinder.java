package org.apache.xmlbeans.impl.piccolo.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes7.dex */
public class FactoryServiceFinder {
    static final String SERVICE = "META-INF/services/";

    public static class FactoryEnumeration implements Enumeration {
        Enumeration enumValue;
        Object next = null;

        public FactoryEnumeration(Enumeration enumeration) {
            this.enumValue = enumeration;
            nextElement();
        }

        @Override // java.util.Enumeration
        public boolean hasMoreElements() {
            return this.next != null;
        }

        @Override // java.util.Enumeration
        public Object nextElement() {
            Object obj = this.next;
            while (true) {
                try {
                    break;
                } catch (IOException unused) {
                }
            }
            if (this.enumValue.hasMoreElements()) {
                this.next = new BufferedReader(new InputStreamReader(((URL) this.enumValue.nextElement()).openStream())).readLine();
            } else {
                this.next = null;
            }
            return obj;
        }
    }

    public static String findService(String str) throws IOException {
        ClassLoader systemClassLoader = ClassLoader.getSystemClassLoader();
        StringBuffer stringBuffer = new StringBuffer(SERVICE);
        stringBuffer.append(str);
        return new BufferedReader(new InputStreamReader(systemClassLoader.getResourceAsStream(stringBuffer.toString()), "UTF-8")).readLine();
    }

    public static Enumeration findServices(String str) throws IOException {
        return new FactoryEnumeration(ClassLoader.getSystemClassLoader().getResources(str));
    }
}

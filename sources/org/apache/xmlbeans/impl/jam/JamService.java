package org.apache.xmlbeans.impl.jam;

/* JADX INFO: loaded from: classes7.dex */
public interface JamService {
    JClass[] getAllClasses();

    JamClassLoader getClassLoader();

    String[] getClassNames();

    JamClassIterator getClasses();
}

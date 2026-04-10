package org.apache.xmlbeans.impl.jam.internal.classrefs;

import org.apache.xmlbeans.impl.jam.JamClassLoader;

/* JADX INFO: loaded from: classes7.dex */
public interface JClassRefContext {
    JamClassLoader getClassLoader();

    String[] getImportSpecs();

    String getPackageName();
}

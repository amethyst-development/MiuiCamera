package org.apache.xmlbeans.impl.jam.internal.classrefs;

import A.W;
import Mf.f;
import androidx.constraintlayout.core.a;
import java.io.StringWriter;
import org.apache.xmlbeans.impl.jam.JClass;

/* JADX INFO: loaded from: classes7.dex */
public class UnqualifiedJClassRef implements JClassRef {
    private static final String PREFIX = "[UnqualifiedJClassRef]";
    private static final boolean VERBOSE = false;
    private JClassRefContext mContext;
    private String mQualifiedClassname = null;
    private String mUnqualifiedClassname;

    private UnqualifiedJClassRef(String str, JClassRefContext jClassRefContext) {
        if (jClassRefContext == null) {
            throw new IllegalArgumentException("null ctx");
        }
        if (str == null) {
            throw new IllegalArgumentException("null ucname");
        }
        this.mContext = jClassRefContext;
        this.mUnqualifiedClassname = str;
    }

    private String checkAlreadyQualified(String str) {
        JClass jClassLoadClass = this.mContext.getClassLoader().loadClass(str);
        if (jClassLoadClass.isUnresolvedType()) {
            return null;
        }
        return jClassLoadClass.getQualifiedName();
    }

    private String checkExplicitImport(String str) {
        String[] importSpecs = this.mContext.getImportSpecs();
        for (int i10 = 0; i10 < importSpecs.length; i10++) {
            if (lastSegment(importSpecs[i10]).equals(str)) {
                return importSpecs[i10];
            }
        }
        return null;
    }

    private String checkJavaLang(String str) {
        JClass jClassLoadClass = this.mContext.getClassLoader().loadClass(W.f("java.lang.", str));
        if (jClassLoadClass.isUnresolvedType()) {
            return null;
        }
        return jClassLoadClass.getQualifiedName();
    }

    private String checkSamePackage(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.mContext.getPackageName());
        stringBuffer.append(".");
        stringBuffer.append(str);
        JClass jClassLoadClass = this.mContext.getClassLoader().loadClass(stringBuffer.toString());
        if (jClassLoadClass.isUnresolvedType()) {
            return null;
        }
        return jClassLoadClass.getQualifiedName();
    }

    public static JClassRef create(String str, JClassRefContext jClassRefContext) {
        throw new IllegalStateException("Unqualified names currently disabled.");
    }

    private static String firstSegment(String str) {
        int iIndexOf = str.indexOf(".");
        return iIndexOf == -1 ? str : str.substring(0, iIndexOf);
    }

    private static String lastSegment(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        return iLastIndexOf == -1 ? str : str.substring(iLastIndexOf + 1);
    }

    private String qualifyName(String str) {
        String strCheckExplicitImport = checkExplicitImport(str);
        if (strCheckExplicitImport != null) {
            return strCheckExplicitImport;
        }
        String strCheckJavaLang = checkJavaLang(str);
        if (strCheckJavaLang != null) {
            return strCheckJavaLang;
        }
        String strCheckSamePackage = checkSamePackage(str);
        if (strCheckSamePackage != null) {
            return strCheckSamePackage;
        }
        String strCheckAlreadyQualified = checkAlreadyQualified(str);
        if (strCheckAlreadyQualified != null) {
            return strCheckAlreadyQualified;
        }
        return null;
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.classrefs.JClassRef
    public String getQualifiedName() {
        String strSubstring;
        int i10;
        String str = this.mQualifiedClassname;
        if (str != null) {
            return str;
        }
        int iIndexOf = this.mUnqualifiedClassname.indexOf(91);
        if (iIndexOf != -1) {
            strSubstring = this.mUnqualifiedClassname.substring(0, iIndexOf);
            i10 = 0;
            do {
                i10++;
                iIndexOf = this.mUnqualifiedClassname.indexOf(91, iIndexOf + 1);
            } while (iIndexOf != -1);
        } else {
            strSubstring = this.mUnqualifiedClassname;
            i10 = 0;
        }
        String strQualifyName = qualifyName(strSubstring);
        if (strQualifyName == null) {
            throw new IllegalStateException(f.f(a.f("unable to handle unqualified java type reference '", strSubstring, " ["), this.mUnqualifiedClassname, "]'. This is still partially NYI."));
        }
        if (i10 > 0) {
            StringWriter stringWriter = new StringWriter();
            for (int i11 = 0; i11 < i10; i11++) {
                stringWriter.write(91);
            }
            stringWriter.write(76);
            stringWriter.write(strQualifyName);
            stringWriter.write(59);
            this.mQualifiedClassname = stringWriter.toString();
        } else {
            this.mQualifiedClassname = strQualifyName;
        }
        return this.mQualifiedClassname;
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.classrefs.JClassRef
    public JClass getRefClass() {
        return this.mContext.getClassLoader().loadClass(getQualifiedName());
    }
}

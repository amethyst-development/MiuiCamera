package org.apache.xmlbeans.impl.jam.internal.javadoc;

import com.sun.javadoc.ClassDoc;
import com.sun.javadoc.ExecutableMemberDoc;
import com.sun.javadoc.Parameter;
import com.sun.javadoc.ProgramElementDoc;
import org.apache.xmlbeans.impl.jam.internal.elements.ElementContext;
import org.apache.xmlbeans.impl.jam.mutable.MAnnotatedElement;
import org.apache.xmlbeans.impl.jam.mutable.MClass;
import org.apache.xmlbeans.impl.jam.provider.JamLogger;

/* JADX INFO: loaded from: classes7.dex */
public final class JavadocTigerDelegateImpl_150 extends JavadocTigerDelegate {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.jam.internal.javadoc.JavadocTigerDelegate
    public void extractAnnotations(MAnnotatedElement mAnnotatedElement, ExecutableMemberDoc executableMemberDoc, Parameter parameter) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.jam.internal.TigerDelegate
    public void init(ElementContext elementContext) {
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.javadoc.JavadocTigerDelegate
    public boolean isEnum(ClassDoc classDoc) {
        return false;
    }

    @Override // org.apache.xmlbeans.impl.jam.internal.javadoc.JavadocTigerDelegate
    public void populateAnnotationTypeIfNecessary(ClassDoc classDoc, MClass mClass, JavadocClassBuilder javadocClassBuilder) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.impl.jam.internal.javadoc.JavadocTigerDelegate
    public void extractAnnotations(MAnnotatedElement mAnnotatedElement, ProgramElementDoc programElementDoc) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.xmlbeans.impl.jam.internal.javadoc.JavadocTigerDelegate, org.apache.xmlbeans.impl.jam.internal.TigerDelegate
    public void init(JamLogger jamLogger) {
    }
}

package org.apache.xmlbeans.impl.jam.internal.javadoc;

import V1.A;
import com.sun.javadoc.ClassDoc;
import com.sun.javadoc.Doc;
import com.sun.javadoc.ExecutableMemberDoc;
import com.sun.javadoc.FieldDoc;
import com.sun.javadoc.MethodDoc;
import com.sun.javadoc.PackageDoc;
import com.sun.javadoc.Parameter;
import com.sun.javadoc.ProgramElementDoc;
import com.sun.javadoc.RootDoc;
import com.sun.javadoc.SourcePosition;
import com.sun.javadoc.Tag;
import com.sun.javadoc.Type;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.StringTokenizer;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.jam.annotation.JavadocTagParser;
import org.apache.xmlbeans.impl.jam.internal.JamServiceContextImpl;
import org.apache.xmlbeans.impl.jam.internal.elements.ElementContext;
import org.apache.xmlbeans.impl.jam.internal.elements.PrimitiveClassImpl;
import org.apache.xmlbeans.impl.jam.mutable.MAnnotatedElement;
import org.apache.xmlbeans.impl.jam.mutable.MClass;
import org.apache.xmlbeans.impl.jam.mutable.MElement;
import org.apache.xmlbeans.impl.jam.mutable.MField;
import org.apache.xmlbeans.impl.jam.mutable.MInvokable;
import org.apache.xmlbeans.impl.jam.mutable.MMethod;
import org.apache.xmlbeans.impl.jam.mutable.MParameter;
import org.apache.xmlbeans.impl.jam.mutable.MSourcePosition;
import org.apache.xmlbeans.impl.jam.provider.JamClassBuilder;
import org.apache.xmlbeans.impl.jam.provider.JamClassPopulator;
import org.apache.xmlbeans.impl.jam.provider.JamLogger;
import org.apache.xmlbeans.impl.jam.provider.JamServiceContext;

/* JADX INFO: loaded from: classes7.dex */
public class JavadocClassBuilder extends JamClassBuilder implements JamClassPopulator {
    public static final String ARGS_PROPERTY = "javadoc.args";
    public static final String PARSETAGS_PROPERTY = "javadoc.parsetags";
    private RootDoc mRootDoc = null;
    private JavadocTigerDelegate mTigerDelegate = null;
    private JavadocTagParser mTagParser = null;
    private boolean mParseTags = true;

    private void addAnnotations(MAnnotatedElement mAnnotatedElement, ProgramElementDoc programElementDoc) {
        String strCommentText = programElementDoc.commentText();
        if (strCommentText != null) {
            mAnnotatedElement.createComment().setText(strCommentText);
        }
        Tag[] tagArrTags = programElementDoc.tags();
        for (int i10 = 0; i10 < tagArrTags.length; i10++) {
            if (getLogger().isVerbose(this)) {
                JamLogger logger = getLogger();
                StringBuffer stringBuffer = new StringBuffer("...'");
                stringBuffer.append(tagArrTags[i10].name());
                stringBuffer.append("' ' ");
                stringBuffer.append(tagArrTags[i10].text());
                logger.verbose(stringBuffer.toString());
            }
            this.mTagParser.parse(mAnnotatedElement, tagArrTags[i10]);
        }
        JavadocTigerDelegate javadocTigerDelegate = this.mTigerDelegate;
        if (javadocTigerDelegate != null) {
            javadocTigerDelegate.extractAnnotations(mAnnotatedElement, programElementDoc);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void addSourcePosition(MElement mElement, Doc doc) {
        SourcePosition sourcePositionPosition = doc.position();
        if (sourcePositionPosition != null) {
            addSourcePosition(mElement, sourcePositionPosition);
        }
    }

    public static String getFdFor(Type type) {
        if (type == null) {
            throw new IllegalArgumentException("null type");
        }
        String strDimension = type.dimension();
        if (strDimension == null || strDimension.length() == 0) {
            ClassDoc classDocAsClassDoc = type.asClassDoc();
            if (classDocAsClassDoc == null) {
                return type.qualifiedTypeName();
            }
            ClassDoc classDocContainingClass = classDocAsClassDoc.containingClass();
            if (classDocContainingClass == null) {
                return classDocAsClassDoc.qualifiedName();
            }
            String strName = classDocAsClassDoc.name();
            String strSubstring = strName.substring(strName.lastIndexOf(46) + 1);
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(classDocContainingClass.qualifiedName());
            stringBuffer.append('$');
            stringBuffer.append(strSubstring);
            return stringBuffer.toString();
        }
        StringWriter stringWriter = new StringWriter();
        int length = strDimension.length() / 2;
        for (int i10 = 0; i10 < length; i10++) {
            stringWriter.write("[");
        }
        String primitiveClassForName = PrimitiveClassImpl.getPrimitiveClassForName(type.qualifiedTypeName());
        if (primitiveClassForName != null) {
            stringWriter.write(primitiveClassForName);
        } else {
            stringWriter.write("L");
            if (type.asClassDoc() != null) {
                stringWriter.write(type.asClassDoc().qualifiedName());
            } else {
                stringWriter.write(type.qualifiedTypeName());
            }
            stringWriter.write(";");
        }
        return stringWriter.toString();
    }

    private String[] getJavadocArgs(JamServiceContext jamServiceContext) {
        String property = jamServiceContext.getProperty(ARGS_PROPERTY);
        if (property == null) {
            return null;
        }
        StringTokenizer stringTokenizer = new StringTokenizer(property);
        String[] strArr = new String[stringTokenizer.countTokens()];
        int i10 = 0;
        while (stringTokenizer.hasMoreTokens()) {
            strArr[i10] = stringTokenizer.nextToken();
            i10++;
        }
        return strArr;
    }

    private void initDelegate(ElementContext elementContext) {
        this.mTigerDelegate = JavadocTigerDelegate.create(elementContext);
    }

    private void initJavadoc(JamServiceContext jamServiceContext) {
        this.mTagParser = jamServiceContext.getTagParser();
        String property = jamServiceContext.getProperty(PARSETAGS_PROPERTY);
        if (property != null) {
            this.mParseTags = Boolean.valueOf(property).booleanValue();
            JamLogger logger = getLogger();
            StringBuffer stringBuffer = new StringBuffer("mParseTags=");
            stringBuffer.append(this.mParseTags);
            logger.verbose(stringBuffer.toString(), this);
        }
        try {
            File[] sourceFiles = jamServiceContext.getSourceFiles();
            if (sourceFiles == null || sourceFiles.length == 0) {
                throw new IllegalArgumentException("No source files in context.");
            }
            String string = jamServiceContext.getInputSourcepath() == null ? null : jamServiceContext.getInputSourcepath().toString();
            String string2 = jamServiceContext.getInputClasspath() == null ? null : jamServiceContext.getInputClasspath().toString();
            if (getLogger().isVerbose(this)) {
                JamLogger logger2 = getLogger();
                StringBuffer stringBuffer2 = new StringBuffer("sourcePath =");
                stringBuffer2.append(string);
                logger2.verbose(stringBuffer2.toString());
                JamLogger logger3 = getLogger();
                StringBuffer stringBuffer3 = new StringBuffer("classPath =");
                stringBuffer3.append(string2);
                logger3.verbose(stringBuffer3.toString());
                for (File file : sourceFiles) {
                    JamLogger logger4 = getLogger();
                    StringBuffer stringBuffer4 = new StringBuffer("including '");
                    stringBuffer4.append(file);
                    stringBuffer4.append("'");
                    logger4.verbose(stringBuffer4.toString());
                }
            }
            try {
                RootDoc rootDocRun = JavadocRunner.newInstance().run(sourceFiles, getLogger().isVerbose(this) ? new PrintWriter(System.out) : null, string, string2, getJavadocArgs(jamServiceContext), getLogger());
                this.mRootDoc = rootDocRun;
                if (rootDocRun == null) {
                    getLogger().error("Javadoc returned a null root");
                    return;
                }
                if (getLogger().isVerbose(this)) {
                    JamLogger logger5 = getLogger();
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append(" received ");
                    stringBuffer5.append(this.mRootDoc.classes().length);
                    stringBuffer5.append(" ClassDocs from javadoc: ");
                    logger5.verbose(stringBuffer5.toString());
                }
                ClassDoc[] classDocArrClasses = this.mRootDoc.classes();
                for (int i10 = 0; i10 < classDocArrClasses.length; i10++) {
                    if (classDocArrClasses[i10].containingClass() == null) {
                        if (getLogger().isVerbose(this)) {
                            JamLogger logger6 = getLogger();
                            StringBuffer stringBuffer6 = new StringBuffer();
                            stringBuffer6.append("...");
                            stringBuffer6.append(classDocArrClasses[i10].qualifiedName());
                            logger6.verbose(stringBuffer6.toString());
                        }
                        ((JamServiceContextImpl) jamServiceContext).includeClass(getFdFor(classDocArrClasses[i10]));
                    }
                }
            } catch (FileNotFoundException e) {
                getLogger().error(e);
            } catch (IOException e2) {
                getLogger().error(e2);
            }
        } catch (IOException e4) {
            getLogger().error(e4);
        }
    }

    public MMethod addMethod(MClass mClass, MethodDoc methodDoc) {
        MMethod mMethodAddNewMethod = mClass.addNewMethod();
        populate(mMethodAddNewMethod, methodDoc);
        return mMethodAddNewMethod;
    }

    @Override // org.apache.xmlbeans.impl.jam.provider.JamClassBuilder
    public MClass build(String str, String str2) {
        String string;
        ArrayList arrayList;
        assertInitialized();
        if (getLogger().isVerbose(this)) {
            getLogger().verbose(A.f("trying to build '", str, "' '", str2, "'"));
        }
        if (str.trim().length() > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str);
            stringBuffer.append(NameUtil.PERIOD);
            stringBuffer.append(str2);
            string = stringBuffer.toString();
        } else {
            string = str2;
        }
        ClassDoc classDocClassNamed = this.mRootDoc.classNamed(string);
        String[] strArr = null;
        if (classDocClassNamed == null) {
            if (getLogger().isVerbose(this)) {
                JamLogger logger = getLogger();
                StringBuffer stringBuffer2 = new StringBuffer("no ClassDoc for ");
                stringBuffer2.append(string);
                logger.verbose(stringBuffer2.toString());
            }
            return null;
        }
        Type[] typeArrImportedClasses = classDocClassNamed.importedClasses();
        if (typeArrImportedClasses != null) {
            arrayList = new ArrayList();
            for (Type type : typeArrImportedClasses) {
                arrayList.add(getFdFor(type));
            }
        } else {
            arrayList = null;
        }
        PackageDoc[] packageDocArrImportedPackages = classDocClassNamed.importedPackages();
        if (packageDocArrImportedPackages != null) {
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            for (PackageDoc packageDoc : packageDocArrImportedPackages) {
                StringBuffer stringBuffer3 = new StringBuffer();
                stringBuffer3.append(packageDoc.name());
                stringBuffer3.append(".*");
                arrayList.add(stringBuffer3.toString());
            }
        }
        if (arrayList != null) {
            strArr = new String[arrayList.size()];
            arrayList.toArray(strArr);
        }
        MClass mClassCreateClassToBuild = createClassToBuild(str, str2, strArr, this);
        mClassCreateClassToBuild.setArtifact(classDocClassNamed);
        return mClassCreateClassToBuild;
    }

    @Override // org.apache.xmlbeans.impl.jam.provider.JamClassBuilder
    public void init(ElementContext elementContext) {
        if (elementContext == null) {
            throw new IllegalArgumentException("null context");
        }
        super.init(elementContext);
        getLogger().verbose("init()", this);
        initDelegate(elementContext);
        initJavadoc((JamServiceContext) elementContext);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.xmlbeans.impl.jam.provider.JamClassPopulator
    public void populate(MClass mClass) {
        if (mClass == null) {
            throw new IllegalArgumentException("null dest");
        }
        assertInitialized();
        ProgramElementDoc programElementDoc = (ClassDoc) mClass.getArtifact();
        if (programElementDoc == null) {
            throw new IllegalStateException("null artifact");
        }
        mClass.setModifiers(programElementDoc.modifierSpecifier());
        mClass.setIsInterface(programElementDoc.isInterface());
        JavadocTigerDelegate javadocTigerDelegate = this.mTigerDelegate;
        if (javadocTigerDelegate != null) {
            mClass.setIsEnumType(javadocTigerDelegate.isEnum(programElementDoc));
        }
        ClassDoc classDocSuperclass = programElementDoc.superclass();
        if (classDocSuperclass != null) {
            mClass.setSuperclass(getFdFor(classDocSuperclass));
        }
        for (Type type : programElementDoc.interfaces()) {
            mClass.addInterface(getFdFor(type));
        }
        for (FieldDoc fieldDoc : programElementDoc.fields()) {
            populate(mClass.addNewField(), fieldDoc);
        }
        for (ExecutableMemberDoc executableMemberDoc : programElementDoc.constructors()) {
            populate(mClass.addNewConstructor(), executableMemberDoc);
        }
        for (MethodDoc methodDoc : programElementDoc.methods()) {
            populate(mClass.addNewMethod(), methodDoc);
        }
        JavadocTigerDelegate javadocTigerDelegate2 = this.mTigerDelegate;
        if (javadocTigerDelegate2 != null) {
            javadocTigerDelegate2.populateAnnotationTypeIfNecessary(programElementDoc, mClass, this);
        }
        addAnnotations(mClass, programElementDoc);
        addSourcePosition((MElement) mClass, (Doc) programElementDoc);
        ClassDoc[] classDocArrInnerClasses = programElementDoc.innerClasses();
        if (classDocArrInnerClasses != null) {
            for (int i10 = 0; i10 < classDocArrInnerClasses.length; i10++) {
                MClass mClassAddNewInnerClass = mClass.addNewInnerClass(classDocArrInnerClasses[i10].typeName());
                mClassAddNewInnerClass.setArtifact(classDocArrInnerClasses[i10]);
                populate(mClassAddNewInnerClass);
            }
        }
    }

    public static void addSourcePosition(MElement mElement, SourcePosition sourcePosition) {
        MSourcePosition mSourcePositionCreateSourcePosition = mElement.createSourcePosition();
        mSourcePositionCreateSourcePosition.setColumn(sourcePosition.column());
        mSourcePositionCreateSourcePosition.setLine(sourcePosition.line());
        File file = sourcePosition.file();
        if (file != null) {
            mSourcePositionCreateSourcePosition.setSourceURI(file.toURI());
        }
    }

    private void populate(MField mField, FieldDoc fieldDoc) {
        mField.setArtifact(fieldDoc);
        mField.setSimpleName(fieldDoc.name());
        mField.setType(getFdFor(fieldDoc.type()));
        mField.setModifiers(fieldDoc.modifierSpecifier());
        addAnnotations(mField, fieldDoc);
        addSourcePosition((MElement) mField, (Doc) fieldDoc);
    }

    private void populate(MMethod mMethod, MethodDoc methodDoc) {
        if (mMethod == null) {
            throw new IllegalArgumentException("null dest");
        }
        if (methodDoc != null) {
            populate((MInvokable) mMethod, (ExecutableMemberDoc) methodDoc);
            mMethod.setReturnType(getFdFor(methodDoc.returnType()));
            return;
        }
        throw new IllegalArgumentException("null src");
    }

    private void populate(MInvokable mInvokable, ExecutableMemberDoc executableMemberDoc) {
        if (mInvokable == null) {
            throw new IllegalArgumentException("null dest");
        }
        if (executableMemberDoc != null) {
            mInvokable.setArtifact(executableMemberDoc);
            mInvokable.setSimpleName(executableMemberDoc.name());
            mInvokable.setModifiers(executableMemberDoc.modifierSpecifier());
            for (Type type : executableMemberDoc.thrownExceptions()) {
                mInvokable.addException(getFdFor(type));
            }
            for (Parameter parameter : executableMemberDoc.parameters()) {
                populate(mInvokable.addNewParameter(), executableMemberDoc, parameter);
            }
            addAnnotations(mInvokable, executableMemberDoc);
            addSourcePosition((MElement) mInvokable, (Doc) executableMemberDoc);
            return;
        }
        throw new IllegalArgumentException("null src");
    }

    private void populate(MParameter mParameter, ExecutableMemberDoc executableMemberDoc, Parameter parameter) {
        mParameter.setArtifact(parameter);
        mParameter.setSimpleName(parameter.name());
        mParameter.setType(getFdFor(parameter.type()));
        JavadocTigerDelegate javadocTigerDelegate = this.mTigerDelegate;
        if (javadocTigerDelegate != null) {
            javadocTigerDelegate.extractAnnotations(mParameter, executableMemberDoc, parameter);
        }
    }
}

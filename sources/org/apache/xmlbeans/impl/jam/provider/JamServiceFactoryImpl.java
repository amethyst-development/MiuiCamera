package org.apache.xmlbeans.impl.jam.provider;

import java.io.File;
import java.io.IOException;
import java.net.URLClassLoader;
import java.util.ArrayList;
import org.apache.xmlbeans.impl.jam.JamClassLoader;
import org.apache.xmlbeans.impl.jam.JamService;
import org.apache.xmlbeans.impl.jam.JamServiceFactory;
import org.apache.xmlbeans.impl.jam.JamServiceParams;
import org.apache.xmlbeans.impl.jam.internal.JamClassLoaderImpl;
import org.apache.xmlbeans.impl.jam.internal.JamServiceContextImpl;
import org.apache.xmlbeans.impl.jam.internal.JamServiceImpl;
import org.apache.xmlbeans.impl.jam.internal.elements.ElementContext;
import org.apache.xmlbeans.impl.jam.internal.javadoc.JavadocClassBuilder;
import org.apache.xmlbeans.impl.jam.internal.parser.ParserClassBuilder;
import org.apache.xmlbeans.impl.jam.internal.reflect.ReflectClassBuilder;

/* JADX INFO: loaded from: classes7.dex */
public class JamServiceFactoryImpl extends JamServiceFactory {
    private static final String PREFIX = "[JamServiceFactoryImpl]";
    public static final String USE_NEW_PARSER = "JamServiceFactoryImpl.use-new-parser";

    public JamClassBuilder createBuilder(JamServiceContext jamServiceContext) throws IOException {
        JamLogger logger = jamServiceContext.getLogger();
        ArrayList arrayList = new ArrayList();
        JamClassBuilder baseBuilder = jamServiceContext.getBaseBuilder();
        if (baseBuilder != null) {
            arrayList.add(baseBuilder);
        }
        JamClassBuilder jamClassBuilderCreateSourceBuilder = createSourceBuilder(jamServiceContext);
        if (logger.isVerbose(this)) {
            logger.verbose("added classbuilder for sources");
        }
        if (jamClassBuilderCreateSourceBuilder != null) {
            arrayList.add(jamClassBuilderCreateSourceBuilder);
        }
        JamClassBuilder jamClassBuilderCreateClassfileBuilder = createClassfileBuilder(jamServiceContext);
        if (logger.isVerbose(this)) {
            logger.verbose("added classbuilder for custom classpath");
        }
        if (jamClassBuilderCreateClassfileBuilder != null) {
            arrayList.add(jamClassBuilderCreateClassfileBuilder);
        }
        ClassLoader[] reflectionClassLoaders = jamServiceContext.getReflectionClassLoaders();
        for (int i10 = 0; i10 < reflectionClassLoaders.length; i10++) {
            if (logger.isVerbose(this)) {
                StringBuffer stringBuffer = new StringBuffer("added classbuilder for classloader ");
                stringBuffer.append(reflectionClassLoaders[i10].getClass());
                logger.verbose(stringBuffer.toString());
            }
            arrayList.add(new ReflectClassBuilder(reflectionClassLoaders[i10]));
        }
        int size = arrayList.size();
        JamClassBuilder[] jamClassBuilderArr = new JamClassBuilder[size];
        arrayList.toArray(jamClassBuilderArr);
        CompositeJamClassBuilder compositeJamClassBuilder = new CompositeJamClassBuilder(jamClassBuilderArr);
        compositeJamClassBuilder.init((ElementContext) jamServiceContext);
        if (logger.isVerbose(this)) {
            StringBuffer stringBuffer2 = new StringBuffer("returning a composite of ");
            stringBuffer2.append(size);
            stringBuffer2.append(" class builders.");
            logger.verbose(stringBuffer2.toString());
            compositeJamClassBuilder.build("java.lang", "Object");
            compositeJamClassBuilder.build("javax.ejb", "SessionBean");
        }
        return compositeJamClassBuilder;
    }

    public JamClassLoader createClassLoader(JamServiceContext jamServiceContext) throws IOException {
        return new JamClassLoaderImpl((ElementContext) jamServiceContext, createBuilder(jamServiceContext), jamServiceContext.getInitializer());
    }

    public JamClassBuilder createClassfileBuilder(JamServiceContext jamServiceContext) throws IOException {
        ResourcePath inputClasspath = jamServiceContext.getInputClasspath();
        if (inputClasspath == null) {
            return null;
        }
        return new ReflectClassBuilder(new URLClassLoader(inputClasspath.toUrlPath()));
    }

    @Override // org.apache.xmlbeans.impl.jam.JamServiceFactory
    public JamClassLoader createJamClassLoader(ClassLoader classLoader) {
        JamServiceParams jamServiceParamsCreateServiceParams = createServiceParams();
        jamServiceParamsCreateServiceParams.setUseSystemClasspath(false);
        jamServiceParamsCreateServiceParams.setPropertyInitializer(null);
        jamServiceParamsCreateServiceParams.addClassLoader(classLoader);
        try {
            return createService(jamServiceParamsCreateServiceParams).getClassLoader();
        } catch (IOException e) {
            e.printStackTrace();
            throw new IllegalStateException(e.getMessage());
        }
    }

    @Override // org.apache.xmlbeans.impl.jam.JamServiceFactory
    public JamService createService(JamServiceParams jamServiceParams) throws IOException {
        if (!(jamServiceParams instanceof JamServiceContextImpl)) {
            throw new IllegalArgumentException("JamServiceParams must be instantiated by this JamServiceFactory.");
        }
        JamServiceContextImpl jamServiceContextImpl = (JamServiceContextImpl) jamServiceParams;
        jamServiceContextImpl.setClassLoader(createClassLoader(jamServiceContextImpl));
        return new JamServiceImpl((ElementContext) jamServiceParams, getSpecifiedClasses(jamServiceContextImpl));
    }

    @Override // org.apache.xmlbeans.impl.jam.JamServiceFactory
    public JamServiceParams createServiceParams() {
        return new JamServiceContextImpl();
    }

    public JamClassBuilder createSourceBuilder(JamServiceContext jamServiceContext) throws IOException {
        File[] sourceFiles = jamServiceContext.getSourceFiles();
        if (sourceFiles != null && sourceFiles.length != 0) {
            return jamServiceContext.getProperty(USE_NEW_PARSER) == null ? new JavadocClassBuilder() : new ParserClassBuilder(jamServiceContext);
        }
        if (!jamServiceContext.isVerbose(this)) {
            return null;
        }
        jamServiceContext.verbose("[JamServiceFactoryImpl]no source files present, skipping source ClassBuilder");
        return null;
    }

    @Override // org.apache.xmlbeans.impl.jam.JamServiceFactory
    public JamClassLoader createSystemJamClassLoader() {
        JamServiceParams jamServiceParamsCreateServiceParams = createServiceParams();
        jamServiceParamsCreateServiceParams.setUseSystemClasspath(true);
        try {
            return createService(jamServiceParamsCreateServiceParams).getClassLoader();
        } catch (IOException e) {
            e.printStackTrace();
            throw new IllegalStateException(e.getMessage());
        }
    }

    public String[] getSpecifiedClasses(JamServiceContext jamServiceContext) throws IOException {
        return jamServiceContext.getAllClassnames();
    }
}

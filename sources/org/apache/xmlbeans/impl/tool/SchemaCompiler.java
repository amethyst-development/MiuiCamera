package org.apache.xmlbeans.impl.tool;

import A.C0542c0;
import A.W;
import A.X;
import V1.A;
import com.faceunity.pta_helper.auth.BuildConfig;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import org.apache.xmlbeans.ResourceLoader;
import org.apache.xmlbeans.SchemaCodePrinter;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.SchemaTypeSystem;
import org.apache.xmlbeans.SimpleValue;
import org.apache.xmlbeans.SystemProperties;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlErrorCodes;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.IOUtil;
import org.apache.xmlbeans.impl.common.JarHelper;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.apache.xmlbeans.impl.common.ResolverUtil;
import org.apache.xmlbeans.impl.common.XmlErrorPrinter;
import org.apache.xmlbeans.impl.common.XmlErrorWatcher;
import org.apache.xmlbeans.impl.config.BindingConfigImpl;
import org.apache.xmlbeans.impl.schema.PathResourceLoader;
import org.apache.xmlbeans.impl.schema.SchemaTypeLoaderImpl;
import org.apache.xmlbeans.impl.schema.SchemaTypeSystemCompiler;
import org.apache.xmlbeans.impl.schema.SchemaTypeSystemImpl;
import org.apache.xmlbeans.impl.schema.StscState;
import org.apache.xmlbeans.impl.tool.Extension;
import org.apache.xmlbeans.impl.util.FilerImpl;
import org.apache.xmlbeans.impl.values.XmlListImpl;
import org.apache.xmlbeans.impl.xb.substwsdl.DefinitionsDocument;
import org.apache.xmlbeans.impl.xb.xmlconfig.ConfigDocument;
import org.apache.xmlbeans.impl.xb.xmlconfig.Extensionconfig;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;
import org.xml.sax.EntityResolver;
import uj.a;

/* JADX INFO: loaded from: classes7.dex */
public class SchemaCompiler {
    private static final String COMPATIBILITY_CONFIG_URI = "http://www.bea.com/2002/09/xbean/config";
    private static final String CONFIG_URI = "http://xml.apache.org/xmlbeans/2004/02/xbean/config";
    private static final Map MAP_COMPATIBILITY_CONFIG_URIS;
    static /* synthetic */ Class class$org$apache$xmlbeans$SchemaTypeSystem;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$xb$xsdschema$SchemaDocument;

    public static class Parameters {
        private File baseDir;
        private String catalogFile;
        private File classesDir;
        private File[] classpath;
        private String compiler;
        private File[] configFiles;
        private boolean debug;
        private boolean download;
        private EntityResolver entityResolver;
        private Collection errorListener;
        private boolean incrementalSrcGen;
        private File[] javaFiles;
        private String javasource;
        private String memoryInitialSize;
        private String memoryMaximumSize;
        private String name;
        private boolean noAnn;
        private boolean noExt;
        private boolean noPvr;
        private boolean noUpa;
        private boolean noVDoc;
        private boolean nojavac;
        private File outputJar;
        private boolean quiet;
        private String repackage;
        private SchemaCodePrinter schemaCodePrinter;
        private File srcDir;
        private URL[] urlFiles;
        private boolean verbose;
        private File[] wsdlFiles;
        private File[] xsdFiles;
        private List extensions = Collections.EMPTY_LIST;
        private Set mdefNamespaces = Collections.EMPTY_SET;

        public File getBaseDir() {
            return this.baseDir;
        }

        public String getCatalogFile() {
            return this.catalogFile;
        }

        public File getClassesDir() {
            return this.classesDir;
        }

        public File[] getClasspath() {
            return this.classpath;
        }

        public String getCompiler() {
            return this.compiler;
        }

        public File[] getConfigFiles() {
            return this.configFiles;
        }

        public EntityResolver getEntityResolver() {
            return this.entityResolver;
        }

        public Collection getErrorListener() {
            return this.errorListener;
        }

        public List getExtensions() {
            return this.extensions;
        }

        public String getJar() {
            return null;
        }

        public File[] getJavaFiles() {
            return this.javaFiles;
        }

        public String getJavaSource() {
            return this.javasource;
        }

        public Set getMdefNamespaces() {
            return this.mdefNamespaces;
        }

        public String getMemoryInitialSize() {
            return this.memoryInitialSize;
        }

        public String getMemoryMaximumSize() {
            return this.memoryMaximumSize;
        }

        public String getName() {
            return this.name;
        }

        public File getOutputJar() {
            return this.outputJar;
        }

        public String getRepackage() {
            return this.repackage;
        }

        public SchemaCodePrinter getSchemaCodePrinter() {
            return this.schemaCodePrinter;
        }

        public File getSrcDir() {
            return this.srcDir;
        }

        public URL[] getUrlFiles() {
            return this.urlFiles;
        }

        public File[] getWsdlFiles() {
            return this.wsdlFiles;
        }

        public File[] getXsdFiles() {
            return this.xsdFiles;
        }

        public boolean isDebug() {
            return this.debug;
        }

        public boolean isDownload() {
            return this.download;
        }

        public boolean isIncrementalSrcGen() {
            return this.incrementalSrcGen;
        }

        public boolean isNoAnn() {
            return this.noAnn;
        }

        public boolean isNoExt() {
            return this.noExt;
        }

        public boolean isNoPvr() {
            return this.noPvr;
        }

        public boolean isNoUpa() {
            return this.noUpa;
        }

        public boolean isNoVDoc() {
            return this.noVDoc;
        }

        public boolean isNojavac() {
            return this.nojavac;
        }

        public boolean isQuiet() {
            return this.quiet;
        }

        public boolean isVerbose() {
            return this.verbose;
        }

        public void setBaseDir(File file) {
            this.baseDir = file;
        }

        public void setCatalogFile(String str) {
            this.catalogFile = str;
        }

        public void setClassesDir(File file) {
            this.classesDir = file;
        }

        public void setClasspath(File[] fileArr) {
            this.classpath = fileArr;
        }

        public void setCompiler(String str) {
            this.compiler = str;
        }

        public void setConfigFiles(File[] fileArr) {
            this.configFiles = fileArr;
        }

        public void setDebug(boolean z4) {
            this.debug = z4;
        }

        public void setDownload(boolean z4) {
            this.download = z4;
        }

        public void setEntityResolver(EntityResolver entityResolver) {
            this.entityResolver = entityResolver;
        }

        public void setErrorListener(Collection collection) {
            this.errorListener = collection;
        }

        public void setExtensions(List list) {
            this.extensions = list;
        }

        public void setIncrementalSrcGen(boolean z4) {
            this.incrementalSrcGen = z4;
        }

        public void setJar(String str) {
        }

        public void setJavaFiles(File[] fileArr) {
            this.javaFiles = fileArr;
        }

        public void setJavaSource(String str) {
            this.javasource = str;
        }

        public void setMdefNamespaces(Set set) {
            this.mdefNamespaces = set;
        }

        public void setMemoryInitialSize(String str) {
            this.memoryInitialSize = str;
        }

        public void setMemoryMaximumSize(String str) {
            this.memoryMaximumSize = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setNoAnn(boolean z4) {
            this.noAnn = z4;
        }

        public void setNoExt(boolean z4) {
            this.noExt = z4;
        }

        public void setNoPvr(boolean z4) {
            this.noPvr = z4;
        }

        public void setNoUpa(boolean z4) {
            this.noUpa = z4;
        }

        public void setNoVDoc(boolean z4) {
            this.noVDoc = z4;
        }

        public void setNojavac(boolean z4) {
            this.nojavac = z4;
        }

        public void setOutputJar(File file) {
            this.outputJar = file;
        }

        public void setQuiet(boolean z4) {
            this.quiet = z4;
        }

        public void setRepackage(String str) {
            this.repackage = str;
        }

        public void setSchemaCodePrinter(SchemaCodePrinter schemaCodePrinter) {
            this.schemaCodePrinter = schemaCodePrinter;
        }

        public void setSrcDir(File file) {
            this.srcDir = file;
        }

        public void setUrlFiles(URL[] urlArr) {
            this.urlFiles = urlArr;
        }

        public void setVerbose(boolean z4) {
            this.verbose = z4;
        }

        public void setWsdlFiles(File[] fileArr) {
            this.wsdlFiles = fileArr;
        }

        public void setXsdFiles(File[] fileArr) {
            this.xsdFiles = fileArr;
        }
    }

    static {
        HashMap map = new HashMap();
        MAP_COMPATIBILITY_CONFIG_URIS = map;
        map.put(COMPATIBILITY_CONFIG_URI, CONFIG_URI);
    }

    private static void addSchema(String str, SchemaDocument schemaDocument, XmlErrorWatcher xmlErrorWatcher, boolean z4, List list) {
        StringBuffer stringBuffer = new StringBuffer("Loading schema file ");
        stringBuffer.append(str);
        StscState.addInfo(xmlErrorWatcher, stringBuffer.toString());
        XmlOptions errorListener = new XmlOptions().setErrorListener(xmlErrorWatcher);
        if (z4) {
            errorListener.setValidateTreatLaxAsSkip();
        }
        if (schemaDocument.validate(errorListener)) {
            list.add(schemaDocument.getSchema());
        }
    }

    private static void addWsdlSchemas(String str, DefinitionsDocument definitionsDocument, XmlErrorWatcher xmlErrorWatcher, boolean z4, List list) {
        if (wsdlContainsEncoded(definitionsDocument)) {
            StscState.addWarning(xmlErrorWatcher, X.i("The WSDL ", str, " uses SOAP encoding. SOAP encoding is not compatible with literal XML Schema."), 60, definitionsDocument);
        }
        StringBuffer stringBuffer = new StringBuffer("Loading wsdl file ");
        stringBuffer.append(str);
        StscState.addInfo(xmlErrorWatcher, stringBuffer.toString());
        XmlOptions errorListener = new XmlOptions().setErrorListener(xmlErrorWatcher);
        if (z4) {
            errorListener.setValidateTreatLaxAsSkip();
        }
        int i10 = 0;
        for (XmlObject xmlObject : definitionsDocument.getDefinitions().getTypesArray()) {
            XmlObject[] xmlObjectArrSelectPath = xmlObject.selectPath("declare namespace xs=\"http://www.w3.org/2001/XMLSchema\" xs:schema");
            if (xmlObjectArrSelectPath.length == 0) {
                StscState.addWarning(xmlErrorWatcher, X.i("The WSDL ", str, " did not have any schema documents in namespace 'http://www.w3.org/2001/XMLSchema'"), 60, definitionsDocument);
            } else {
                for (int i11 = 0; i11 < xmlObjectArrSelectPath.length; i11++) {
                    XmlObject xmlObject2 = xmlObjectArrSelectPath[i11];
                    if ((xmlObject2 instanceof SchemaDocument.Schema) && xmlObject2.validate(errorListener)) {
                        i10++;
                        list.add(xmlObjectArrSelectPath[i11]);
                    }
                }
            }
        }
        StringBuffer stringBuffer2 = new StringBuffer("Processing ");
        stringBuffer2.append(i10);
        stringBuffer2.append(" schema(s) in ");
        stringBuffer2.append(str);
        StscState.addInfo(xmlErrorWatcher, stringBuffer2.toString());
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x02a3 A[PHI: r2
      0x02a3: PHI (r2v2 boolean) = (r2v1 boolean), (r2v1 boolean), (r2v4 boolean), (r2v4 boolean), (r2v5 boolean), (r2v5 boolean) binds: [B:26:0x019a, B:27:0x019c, B:45:0x020a, B:46:0x020c, B:58:0x025d, B:60:0x0261] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean compile(Parameters parameters) throws Throwable {
        String str;
        boolean z4;
        String str2;
        File file;
        File file2;
        File baseDir = parameters.getBaseDir();
        File[] xsdFiles = parameters.getXsdFiles();
        File[] wsdlFiles = parameters.getWsdlFiles();
        URL[] urlFiles = parameters.getUrlFiles();
        File[] javaFiles = parameters.getJavaFiles();
        File[] configFiles = parameters.getConfigFiles();
        File[] classpath = parameters.getClasspath();
        File outputJar = parameters.getOutputJar();
        String name = parameters.getName();
        File srcDir = parameters.getSrcDir();
        File classesDir = parameters.getClassesDir();
        String compiler = parameters.getCompiler();
        String javaSource = parameters.getJavaSource();
        String memoryInitialSize = parameters.getMemoryInitialSize();
        String memoryMaximumSize = parameters.getMemoryMaximumSize();
        boolean zIsNojavac = parameters.isNojavac();
        boolean zIsDebug = parameters.isDebug();
        boolean zIsVerbose = parameters.isVerbose();
        boolean zIsQuiet = parameters.isQuiet();
        boolean zIsDownload = parameters.isDownload();
        boolean zIsNoUpa = parameters.isNoUpa();
        boolean zIsNoPvr = parameters.isNoPvr();
        boolean zIsNoAnn = parameters.isNoAnn();
        boolean zIsNoVDoc = parameters.isNoVDoc();
        boolean zIsNoExt = parameters.isNoExt();
        boolean zIsIncrementalSrcGen = parameters.isIncrementalSrcGen();
        Collection errorListener = parameters.getErrorListener();
        String repackage = parameters.getRepackage();
        if (repackage != null) {
            SchemaTypeLoaderImpl.METADATA_PACKAGE_LOAD = SchemaTypeSystemImpl.METADATA_PACKAGE_GEN;
            Class clsClass$ = class$org$apache$xmlbeans$SchemaTypeSystem;
            if (clsClass$ == null) {
                clsClass$ = class$("org.apache.xmlbeans.SchemaTypeSystem");
                class$org$apache$xmlbeans$SchemaTypeSystem = clsClass$;
            }
            str2 = javaSource;
            String name2 = clsClass$.getPackage().getName();
            file = outputJar;
            str = repackage;
            z4 = zIsNoPvr;
            SchemaTypeSystemImpl.METADATA_PACKAGE_GEN = new a(repackage).b(new StringBuffer(name2)).toString().replace(NameUtil.PERIOD, NameUtil.USCORE);
            PrintStream printStream = System.out;
            StringBuffer stringBufferF = androidx.constraintlayout.core.a.f("\n\n\n", name2, ".SchemaCompiler  Metadata LOAD:");
            stringBufferF.append(SchemaTypeLoaderImpl.METADATA_PACKAGE_LOAD);
            stringBufferF.append(" GEN:");
            stringBufferF.append(SchemaTypeSystemImpl.METADATA_PACKAGE_GEN);
            printStream.println(stringBufferF.toString());
        } else {
            str = repackage;
            z4 = zIsNoPvr;
            str2 = javaSource;
            file = outputJar;
        }
        SchemaCodePrinter schemaCodePrinter = parameters.getSchemaCodePrinter();
        List extensions = parameters.getExtensions();
        Set mdefNamespaces = parameters.getMdefNamespaces();
        EntityResolver entityResolverResolverForCatalog = parameters.getEntityResolver() == null ? ResolverUtil.resolverForCatalog(parameters.getCatalogFile()) : parameters.getEntityResolver();
        if (srcDir == null || classesDir == null) {
            throw new IllegalArgumentException("src and class gen directories may not be null.");
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (baseDir == null) {
            baseDir = new File(SystemProperties.getProperty("user.dir"));
        }
        HashMap map = new HashMap();
        PathResourceLoader pathResourceLoader = classpath != null ? new PathResourceLoader(classpath) : null;
        StringBuffer stringBuffer = new StringBuffer("schema");
        stringBuffer.append(SchemaTypeSystemImpl.METADATA_PACKAGE_GEN);
        stringBuffer.append("/src");
        File fileCreateDir = IOUtil.createDir(classesDir, stringBuffer.toString());
        XmlErrorWatcher xmlErrorWatcher = new XmlErrorWatcher(errorListener);
        String str3 = str;
        boolean z7 = z4;
        String str4 = str2;
        File file3 = file;
        SchemaTypeSystem schemaTypeSystemLoadTypeSystem = loadTypeSystem(name, xsdFiles, wsdlFiles, urlFiles, configFiles, javaFiles, pathResourceLoader, zIsDownload, zIsNoUpa, z7, zIsNoAnn, zIsNoVDoc, zIsNoExt, mdefNamespaces, baseDir, map, xmlErrorWatcher, fileCreateDir, entityResolverResolverForCatalog, classpath, str2);
        boolean zHasError = xmlErrorWatcher.hasError();
        boolean zGenerateTypes = !zHasError;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (!zIsQuiet) {
            PrintStream printStream2 = System.out;
            StringBuffer stringBuffer2 = new StringBuffer("Time to build schema type system: ");
            stringBuffer2.append((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0d);
            stringBuffer2.append(" seconds");
            printStream2.println(stringBuffer2.toString());
        }
        if (zHasError || schemaTypeSystemLoadTypeSystem == null) {
            file2 = classesDir;
        } else {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            FilerImpl filerImpl = new FilerImpl(classesDir, srcDir, str3 == null ? null : new a(str3), zIsVerbose, zIsIncrementalSrcGen);
            XmlOptions xmlOptions = new XmlOptions();
            if (schemaCodePrinter != null) {
                xmlOptions.setSchemaCodePrinter(schemaCodePrinter);
            }
            if (str4 != null) {
                xmlOptions.setGenerateJavaVersion(str4);
            }
            schemaTypeSystemLoadTypeSystem.save(filerImpl);
            zGenerateTypes &= SchemaTypeSystemCompiler.generateTypes(schemaTypeSystemLoadTypeSystem, filerImpl, xmlOptions);
            if (zIsIncrementalSrcGen) {
                SchemaCodeGenerator.deleteObsoleteFiles(srcDir, srcDir, new HashSet(filerImpl.getSourceFiles()));
            }
            if (zGenerateTypes) {
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                if (!zIsQuiet) {
                    PrintStream printStream3 = System.out;
                    StringBuffer stringBuffer3 = new StringBuffer("Time to generate code: ");
                    stringBuffer3.append((jCurrentTimeMillis4 - jCurrentTimeMillis3) / 1000.0d);
                    stringBuffer3.append(" seconds");
                    printStream3.println(stringBuffer3.toString());
                }
            }
            if (zGenerateTypes && !zIsNojavac) {
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                List sourceFiles = filerImpl.getSourceFiles();
                if (javaFiles != null) {
                    sourceFiles.addAll(Arrays.asList(javaFiles));
                }
                if (!CodeGenUtil.externalCompile(sourceFiles, classesDir, classpath, zIsDebug, compiler, str4, memoryInitialSize, memoryMaximumSize, zIsQuiet, zIsVerbose)) {
                    zGenerateTypes = false;
                }
                long jCurrentTimeMillis6 = System.currentTimeMillis();
                if (zGenerateTypes && !parameters.isQuiet()) {
                    PrintStream printStream4 = System.out;
                    StringBuffer stringBuffer4 = new StringBuffer("Time to compile code: ");
                    stringBuffer4.append((jCurrentTimeMillis6 - jCurrentTimeMillis5) / 1000.0d);
                    stringBuffer4.append(" seconds");
                    printStream4.println(stringBuffer4.toString());
                }
                if (zGenerateTypes && file3 != null) {
                    try {
                        file2 = classesDir;
                    } catch (IOException e) {
                        e = e;
                        file2 = classesDir;
                    }
                    try {
                        new JarHelper().jarDir(file2, file3);
                    } catch (IOException e2) {
                        e = e2;
                        PrintStream printStream5 = System.err;
                        StringBuffer stringBuffer5 = new StringBuffer("IO Error ");
                        stringBuffer5.append(e);
                        printStream5.println(stringBuffer5.toString());
                        zGenerateTypes = false;
                    }
                    if (zGenerateTypes && !parameters.isQuiet()) {
                        PrintStream printStream6 = System.out;
                        StringBuffer stringBuffer6 = new StringBuffer("Compiled types to: ");
                        stringBuffer6.append(file3);
                        printStream6.println(stringBuffer6.toString());
                    }
                }
            }
        }
        if (zGenerateTypes || zIsQuiet) {
            runExtensions(extensions, schemaTypeSystemLoadTypeSystem, file2);
        } else {
            System.out.println("BUILD FAILED");
        }
        if (pathResourceLoader != null) {
            pathResourceLoader.close();
        }
        return zGenerateTypes;
    }

    private static SchemaTypeSystem loadTypeSystem(String str, File[] fileArr, File[] fileArr2, URL[] urlArr, File[] fileArr3, File[] fileArr4, ResourceLoader resourceLoader, boolean z4, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13, Set set, File file, Map map, Collection collection, File file2, EntityResolver entityResolver, File[] fileArr5, String str2) throws Throwable {
        String str3;
        XmlObject xmlObject;
        String str4;
        String str5 = "xsd config";
        XmlErrorWatcher xmlErrorWatcher = new XmlErrorWatcher(collection);
        StscState.start().setErrorListener(xmlErrorWatcher);
        Class clsClass$ = class$org$apache$xmlbeans$impl$xb$xsdschema$SchemaDocument;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument");
            class$org$apache$xmlbeans$impl$xb$xsdschema$SchemaDocument = clsClass$;
        }
        SchemaTypeLoader schemaTypeLoaderTypeLoaderForClassLoader = XmlBeans.typeLoaderForClassLoader(clsClass$.getClassLoader());
        ArrayList arrayList = new ArrayList();
        if (fileArr != null) {
            int i10 = 0;
            while (i10 < fileArr.length) {
                try {
                    XmlOptions xmlOptions = new XmlOptions();
                    xmlOptions.setLoadLineNumbers();
                    xmlOptions.setLoadMessageDigest();
                    xmlOptions.setEntityResolver(entityResolver);
                    str4 = str5;
                    try {
                        XmlObject xmlObject2 = schemaTypeLoaderTypeLoaderForClassLoader.parse(fileArr[i10], (SchemaType) null, xmlOptions);
                        if (xmlObject2 instanceof SchemaDocument) {
                            addSchema(fileArr[i10].toString(), (SchemaDocument) xmlObject2, xmlErrorWatcher, z12, arrayList);
                        } else {
                            StscState.addError(xmlErrorWatcher, XmlErrorCodes.INVALID_DOCUMENT_TYPE, new Object[]{fileArr[i10], "schema"}, xmlObject2);
                        }
                    } catch (XmlException e) {
                        e = e;
                        xmlErrorWatcher.add(e.getError());
                    } catch (Exception e2) {
                        e = e2;
                        StscState.addError(xmlErrorWatcher, XmlErrorCodes.CANNOT_LOAD_FILE, new Object[]{"xsd", fileArr[i10], e.getMessage()}, fileArr[i10]);
                    }
                } catch (XmlException e4) {
                    e = e4;
                    str4 = str5;
                } catch (Exception e7) {
                    e = e7;
                    str4 = str5;
                }
                i10++;
                str5 = str4;
            }
        }
        String str6 = str5;
        if (fileArr2 != null) {
            for (int i11 = 0; i11 < fileArr2.length; i11++) {
                try {
                    XmlOptions xmlOptions2 = new XmlOptions();
                    xmlOptions2.setLoadLineNumbers();
                    xmlOptions2.setLoadSubstituteNamespaces(Collections.singletonMap("http://schemas.xmlsoap.org/wsdl/", "http://www.apache.org/internal/xmlbeans/wsdlsubst"));
                    xmlOptions2.setEntityResolver(entityResolver);
                    XmlObject xmlObject3 = schemaTypeLoaderTypeLoaderForClassLoader.parse(fileArr2[i11], (SchemaType) null, xmlOptions2);
                    if (xmlObject3 instanceof DefinitionsDocument) {
                        addWsdlSchemas(fileArr2[i11].toString(), (DefinitionsDocument) xmlObject3, xmlErrorWatcher, z12, arrayList);
                    } else {
                        StscState.addError(xmlErrorWatcher, XmlErrorCodes.INVALID_DOCUMENT_TYPE, new Object[]{fileArr2[i11], "wsdl"}, xmlObject3);
                    }
                } catch (XmlException e10) {
                    xmlErrorWatcher.add(e10.getError());
                } catch (Exception e11) {
                    StscState.addError(xmlErrorWatcher, XmlErrorCodes.CANNOT_LOAD_FILE, new Object[]{"wsdl", fileArr2[i11], e11.getMessage()}, fileArr2[i11]);
                }
            }
        }
        if (urlArr != null) {
            for (int i12 = 0; i12 < urlArr.length; i12++) {
                try {
                    XmlOptions xmlOptions3 = new XmlOptions();
                    xmlOptions3.setLoadLineNumbers();
                    xmlOptions3.setLoadSubstituteNamespaces(Collections.singletonMap("http://schemas.xmlsoap.org/wsdl/", "http://www.apache.org/internal/xmlbeans/wsdlsubst"));
                    xmlOptions3.setEntityResolver(entityResolver);
                    XmlObject xmlObject4 = schemaTypeLoaderTypeLoaderForClassLoader.parse(urlArr[i12], (SchemaType) null, xmlOptions3);
                    if (xmlObject4 instanceof DefinitionsDocument) {
                        addWsdlSchemas(urlArr[i12].toString(), (DefinitionsDocument) xmlObject4, xmlErrorWatcher, z12, arrayList);
                    } else if (xmlObject4 instanceof SchemaDocument) {
                        addSchema(urlArr[i12].toString(), (SchemaDocument) xmlObject4, xmlErrorWatcher, z12, arrayList);
                    } else {
                        StscState.addError(xmlErrorWatcher, XmlErrorCodes.INVALID_DOCUMENT_TYPE, new Object[]{urlArr[i12], "wsdl or schema"}, xmlObject4);
                    }
                } catch (XmlException e12) {
                    xmlErrorWatcher.add(e12.getError());
                } catch (Exception e13) {
                    StscState.addError(xmlErrorWatcher, XmlErrorCodes.CANNOT_LOAD_FILE, new Object[]{"url", urlArr[i12], e13.getMessage()}, urlArr[i12]);
                }
            }
        }
        SchemaDocument.Schema[] schemaArr = (SchemaDocument.Schema[]) arrayList.toArray(new SchemaDocument.Schema[arrayList.size()]);
        ArrayList arrayList2 = new ArrayList();
        if (fileArr3 != null) {
            if (z13) {
                System.out.println("Pre/Post and Interface extensions will be ignored.");
            }
            int i13 = 0;
            while (i13 < fileArr3.length) {
                try {
                    XmlOptions xmlOptions4 = new XmlOptions();
                    xmlOptions4.put(XmlOptions.LOAD_LINE_NUMBERS);
                    xmlOptions4.setEntityResolver(entityResolver);
                    xmlOptions4.setLoadSubstituteNamespaces(MAP_COMPATIBILITY_CONFIG_URIS);
                    xmlObject = schemaTypeLoaderTypeLoaderForClassLoader.parse(fileArr3[i13], (SchemaType) null, xmlOptions4);
                } catch (XmlException e14) {
                    e = e14;
                    str3 = str6;
                } catch (Exception e15) {
                    e = e15;
                    str3 = str6;
                }
                if (xmlObject instanceof ConfigDocument) {
                    str3 = str6;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Loading config file ");
                    stringBuffer.append(fileArr3[i13]);
                    StscState.addInfo(xmlErrorWatcher, stringBuffer.toString());
                    if (xmlObject.validate(new XmlOptions().setErrorListener(xmlErrorWatcher))) {
                        ConfigDocument.Config config = ((ConfigDocument) xmlObject).getConfig();
                        arrayList2.add(config);
                        if (z13) {
                            try {
                                config.setExtensionArray(new Extensionconfig[0]);
                            } catch (XmlException e16) {
                                e = e16;
                                xmlErrorWatcher.add(e.getError());
                            } catch (Exception e17) {
                                e = e17;
                                StscState.addError(xmlErrorWatcher, XmlErrorCodes.CANNOT_LOAD_FILE, new Object[]{str3, fileArr3[i13], e.getMessage()}, fileArr3[i13]);
                            }
                        }
                    }
                    i13++;
                    str6 = str3;
                } else {
                    str3 = str6;
                    try {
                        StscState.addError(xmlErrorWatcher, XmlErrorCodes.INVALID_DOCUMENT_TYPE, new Object[]{fileArr3[i13], str3}, xmlObject);
                    } catch (XmlException e18) {
                        e = e18;
                        xmlErrorWatcher.add(e.getError());
                    } catch (Exception e19) {
                        e = e19;
                        StscState.addError(xmlErrorWatcher, XmlErrorCodes.CANNOT_LOAD_FILE, new Object[]{str3, fileArr3[i13], e.getMessage()}, fileArr3[i13]);
                    }
                }
                i13++;
                str6 = str3;
            }
        }
        ConfigDocument.Config[] configArr = (ConfigDocument.Config[]) arrayList2.toArray(new ConfigDocument.Config[arrayList2.size()]);
        SchemaTypeLoader schemaTypeLoaderBuild = SchemaTypeLoaderImpl.build(null, resourceLoader, null);
        URI uri = file != null ? file.toURI() : null;
        XmlOptions xmlOptions5 = new XmlOptions();
        if (z4) {
            xmlOptions5.setCompileDownloadUrls();
        }
        if (z7) {
            xmlOptions5.setCompileNoUpaRule();
        }
        if (z10) {
            xmlOptions5.setCompileNoPvrRule();
        }
        if (z11) {
            xmlOptions5.setCompileNoAnnotations();
        }
        if (set != null) {
            xmlOptions5.setCompileMdefNamespaces(set);
        }
        xmlOptions5.setCompileNoValidation();
        xmlOptions5.setEntityResolver(entityResolver);
        if (str2 != null) {
            xmlOptions5.setGenerateJavaVersion(str2);
        }
        SchemaTypeSystemCompiler.Parameters parameters = new SchemaTypeSystemCompiler.Parameters();
        parameters.setName(str);
        parameters.setSchemas(schemaArr);
        parameters.setConfig(BindingConfigImpl.forConfigDocuments(configArr, fileArr4, fileArr5));
        parameters.setLinkTo(schemaTypeLoaderBuild);
        parameters.setOptions(xmlOptions5);
        parameters.setErrorListener(xmlErrorWatcher);
        parameters.setJavaize(true);
        parameters.setBaseURI(uri);
        parameters.setSourcesToCopyMap(map);
        parameters.setSchemasDir(file2);
        return SchemaTypeSystemCompiler.compile(parameters);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ab A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0351 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02ba A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void main(String[] strArr) throws Throwable {
        SchemaCodePrinter schemaCodePrinter;
        String str;
        boolean z4;
        String str2;
        boolean z7;
        String str3;
        boolean z10;
        String str4;
        boolean z11;
        String str5;
        boolean z12;
        String str6;
        boolean z13;
        String str7;
        boolean z14;
        Set set;
        String str8;
        boolean z15;
        Extension extension;
        String opt;
        String str9;
        File fileCreateDir;
        String opt2;
        boolean z16;
        File fileCreateDir2;
        ArrayList arrayList;
        boolean z17;
        File fileCreateTempDir;
        String opt3;
        File file;
        File[] fileArrSystemClasspath;
        File[] fileArrFilesEndingWith;
        File[] fileArrFilesEndingWith2;
        URL[] uRLs;
        File baseDir;
        URI uri;
        String str10;
        boolean zCompile;
        StringTokenizer stringTokenizer;
        if (strArr.length == 0) {
            printUsage();
            System.exit(0);
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("license");
        hashSet.add("quiet");
        A.k(hashSet, "verbose", "version", "dl", "noupa");
        A.k(hashSet, "nopvr", "noann", "novdoc", "noext");
        hashSet.add("srconly");
        hashSet.add(BuildConfig.BUILD_TYPE);
        HashSet hashSet2 = new HashSet();
        hashSet2.add("out");
        hashSet2.add("name");
        A.k(hashSet2, "src", "d", "cp", "compiler");
        A.k(hashSet2, "javasource", "jar", "ms", "mx");
        A.k(hashSet2, "repackage", "schemaCodePrinter", "extension", "extensionParms");
        hashSet2.add("allowmdef");
        hashSet2.add("catalog");
        CommandLine commandLine = new CommandLine(strArr, hashSet, hashSet2);
        if (commandLine.getOpt("h") != null || commandLine.getOpt("help") != null || commandLine.getOpt("usage") != null) {
            printUsage();
            System.exit(0);
            return;
        }
        String[] badOpts = commandLine.getBadOpts();
        if (badOpts.length > 0) {
            for (String str11 : badOpts) {
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer("Unrecognized option: ");
                stringBuffer.append(str11);
                printStream.println(stringBuffer.toString());
            }
            printUsage();
            System.exit(0);
            return;
        }
        if (commandLine.getOpt("license") != null) {
            CommandLine.printLicense();
            System.exit(0);
            return;
        }
        if (commandLine.getOpt("version") != null) {
            CommandLine.printVersion();
            System.exit(0);
            return;
        }
        commandLine.args();
        boolean z18 = commandLine.getOpt("verbose") != null;
        boolean z19 = z18 ? false : commandLine.getOpt("quiet") != null;
        if (z18) {
            CommandLine.printVersion();
        }
        String opt4 = commandLine.getOpt("out");
        String opt5 = commandLine.getOpt("repackage");
        String opt6 = commandLine.getOpt("schemaCodePrinter");
        if (opt6 != null) {
            try {
                schemaCodePrinter = (SchemaCodePrinter) Class.forName(opt6).newInstance();
            } catch (Exception unused) {
                PrintStream printStream2 = System.err;
                StringBuffer stringBuffer2 = new StringBuffer("Failed to load SchemaCodePrinter class ");
                stringBuffer2.append(opt6);
                stringBuffer2.append("; proceeding with default printer");
                printStream2.println(stringBuffer2.toString());
                schemaCodePrinter = null;
            }
        } else {
            schemaCodePrinter = null;
        }
        String opt7 = commandLine.getOpt("name");
        if (commandLine.getOpt("dl") != null) {
            str = "noupa";
            z4 = true;
        } else {
            str = "noupa";
            z4 = false;
        }
        if (commandLine.getOpt(str) != null) {
            str2 = "nopvr";
            z7 = true;
        } else {
            str2 = "nopvr";
            z7 = false;
        }
        if (commandLine.getOpt(str2) != null) {
            str3 = "noann";
            z10 = true;
        } else {
            str3 = "noann";
            z10 = false;
        }
        if (commandLine.getOpt(str3) != null) {
            str4 = "novdoc";
            z11 = true;
        } else {
            str4 = "novdoc";
            z11 = false;
        }
        if (commandLine.getOpt(str4) != null) {
            str5 = "noext";
            z12 = true;
        } else {
            str5 = "noext";
            z12 = false;
        }
        if (commandLine.getOpt(str5) != null) {
            str6 = "srconly";
            z13 = true;
        } else {
            str6 = "srconly";
            z13 = false;
        }
        if (commandLine.getOpt(str6) != null) {
            str7 = BuildConfig.BUILD_TYPE;
            z14 = true;
        } else {
            str7 = BuildConfig.BUILD_TYPE;
            z14 = false;
        }
        boolean z20 = commandLine.getOpt(str7) != null;
        String opt8 = commandLine.getOpt("allowmdef");
        Set hashSet3 = opt8 == null ? Collections.EMPTY_SET : new HashSet(Arrays.asList(XmlListImpl.split_list(opt8)));
        SchemaCodePrinter schemaCodePrinter2 = schemaCodePrinter;
        ArrayList arrayList2 = new ArrayList();
        if (commandLine.getOpt("extension") != null) {
            try {
                extension = new Extension();
                set = hashSet3;
                try {
                    str8 = opt5;
                } catch (ClassNotFoundException unused2) {
                    str8 = opt5;
                    z15 = z12;
                    PrintStream printStream3 = System.err;
                    StringBuffer stringBuffer3 = new StringBuffer("Could not find extension class: ");
                    stringBuffer3.append(commandLine.getOpt("extension"));
                    stringBuffer3.append("  Is it on your classpath?");
                    printStream3.println(stringBuffer3.toString());
                    System.exit(1);
                    if (arrayList2.size() > 0) {
                        Extension extension2 = (Extension) arrayList2.get(0);
                        stringTokenizer = new StringTokenizer(commandLine.getOpt("extensionParms"), ";");
                        while (stringTokenizer.hasMoreTokens()) {
                        }
                    }
                    opt = commandLine.getOpt("d");
                    if (opt != null) {
                    }
                    opt2 = commandLine.getOpt(str9);
                    if (opt2 != null) {
                    }
                    if (z16) {
                        fileCreateDir2 = fileCreateDir;
                    }
                    if (fileCreateDir2 == null) {
                        try {
                            fileCreateTempDir = SchemaCodeGenerator.createTempDir();
                            arrayList = arrayList2;
                            z17 = z11;
                        } catch (IOException e) {
                            PrintStream printStream4 = System.err;
                            arrayList = arrayList2;
                            z17 = z11;
                            StringBuffer stringBuffer4 = new StringBuffer("Error creating temp dir ");
                            stringBuffer4.append(e);
                            printStream4.println(stringBuffer4.toString());
                            System.exit(1);
                            fileCreateTempDir = null;
                        }
                    }
                    if (opt4 == null) {
                    }
                    if (opt4 == null) {
                    }
                    if (fileCreateDir2 == null) {
                    }
                    if (fileCreateDir == null) {
                    }
                    opt3 = commandLine.getOpt("cp");
                    if (opt3 == null) {
                    }
                    String opt9 = commandLine.getOpt("javasource");
                    String opt10 = commandLine.getOpt("compiler");
                    String opt11 = commandLine.getOpt("jar");
                    if (z18) {
                    }
                    String opt12 = commandLine.getOpt("ms");
                    String opt13 = commandLine.getOpt("mx");
                    boolean z21 = z10;
                    fileArrFilesEndingWith = commandLine.filesEndingWith(".xsd");
                    boolean z22 = z7;
                    fileArrFilesEndingWith2 = commandLine.filesEndingWith(".wsdl");
                    boolean z23 = z4;
                    File[] fileArrFilesEndingWith3 = commandLine.filesEndingWith(".java");
                    boolean z24 = z19;
                    File[] fileArrFilesEndingWith4 = commandLine.filesEndingWith(".xsdconfig");
                    boolean z25 = z16;
                    uRLs = commandLine.getURLs();
                    if (fileArrFilesEndingWith.length + fileArrFilesEndingWith2.length + uRLs.length == 0) {
                    }
                    baseDir = commandLine.getBaseDir();
                    if (baseDir != null) {
                    }
                    XmlErrorPrinter xmlErrorPrinter = new XmlErrorPrinter(z18, uri);
                    String opt14 = commandLine.getOpt("catalog");
                    Parameters parameters = new Parameters();
                    parameters.setBaseDir(baseDir);
                    parameters.setXsdFiles(fileArrFilesEndingWith);
                    parameters.setWsdlFiles(fileArrFilesEndingWith2);
                    parameters.setJavaFiles(fileArrFilesEndingWith3);
                    parameters.setConfigFiles(fileArrFilesEndingWith4);
                    parameters.setUrlFiles(uRLs);
                    parameters.setClasspath(fileArrSystemClasspath);
                    parameters.setOutputJar(file);
                    parameters.setName(opt7);
                    parameters.setSrcDir(fileCreateDir2);
                    parameters.setClassesDir(fileCreateDir);
                    parameters.setCompiler(opt10);
                    parameters.setJavaSource(str10);
                    parameters.setMemoryInitialSize(opt12);
                    parameters.setMemoryMaximumSize(opt13);
                    parameters.setNojavac(z25);
                    parameters.setQuiet(z24);
                    parameters.setVerbose(z18);
                    parameters.setDownload(z23);
                    parameters.setNoUpa(z22);
                    parameters.setNoPvr(z21);
                    parameters.setNoAnn(z17);
                    parameters.setNoVDoc(z15);
                    parameters.setNoExt(z13);
                    parameters.setDebug(z20);
                    parameters.setErrorListener(xmlErrorPrinter);
                    parameters.setRepackage(str8);
                    parameters.setExtensions(arrayList);
                    parameters.setMdefNamespaces(set);
                    parameters.setCatalogFile(opt14);
                    parameters.setSchemaCodePrinter(schemaCodePrinter2);
                    zCompile = compile(parameters);
                    if (file != null) {
                    }
                    if (!zCompile) {
                    }
                    System.exit(0);
                }
                try {
                    z15 = z12;
                } catch (ClassNotFoundException unused3) {
                    z15 = z12;
                    PrintStream printStream32 = System.err;
                    StringBuffer stringBuffer32 = new StringBuffer("Could not find extension class: ");
                    stringBuffer32.append(commandLine.getOpt("extension"));
                    stringBuffer32.append("  Is it on your classpath?");
                    printStream32.println(stringBuffer32.toString());
                    System.exit(1);
                    if (arrayList2.size() > 0) {
                    }
                    opt = commandLine.getOpt("d");
                    if (opt != null) {
                    }
                    opt2 = commandLine.getOpt(str9);
                    if (opt2 != null) {
                    }
                    if (z16) {
                    }
                    if (fileCreateDir2 == null) {
                    }
                    if (opt4 == null) {
                    }
                    if (opt4 == null) {
                    }
                    if (fileCreateDir2 == null) {
                    }
                    if (fileCreateDir == null) {
                    }
                    opt3 = commandLine.getOpt("cp");
                    if (opt3 == null) {
                    }
                    String opt92 = commandLine.getOpt("javasource");
                    String opt102 = commandLine.getOpt("compiler");
                    String opt112 = commandLine.getOpt("jar");
                    if (z18) {
                    }
                    String opt122 = commandLine.getOpt("ms");
                    String opt132 = commandLine.getOpt("mx");
                    boolean z212 = z10;
                    fileArrFilesEndingWith = commandLine.filesEndingWith(".xsd");
                    boolean z222 = z7;
                    fileArrFilesEndingWith2 = commandLine.filesEndingWith(".wsdl");
                    boolean z232 = z4;
                    File[] fileArrFilesEndingWith32 = commandLine.filesEndingWith(".java");
                    boolean z242 = z19;
                    File[] fileArrFilesEndingWith42 = commandLine.filesEndingWith(".xsdconfig");
                    boolean z252 = z16;
                    uRLs = commandLine.getURLs();
                    if (fileArrFilesEndingWith.length + fileArrFilesEndingWith2.length + uRLs.length == 0) {
                    }
                    baseDir = commandLine.getBaseDir();
                    if (baseDir != null) {
                    }
                    XmlErrorPrinter xmlErrorPrinter2 = new XmlErrorPrinter(z18, uri);
                    String opt142 = commandLine.getOpt("catalog");
                    Parameters parameters2 = new Parameters();
                    parameters2.setBaseDir(baseDir);
                    parameters2.setXsdFiles(fileArrFilesEndingWith);
                    parameters2.setWsdlFiles(fileArrFilesEndingWith2);
                    parameters2.setJavaFiles(fileArrFilesEndingWith32);
                    parameters2.setConfigFiles(fileArrFilesEndingWith42);
                    parameters2.setUrlFiles(uRLs);
                    parameters2.setClasspath(fileArrSystemClasspath);
                    parameters2.setOutputJar(file);
                    parameters2.setName(opt7);
                    parameters2.setSrcDir(fileCreateDir2);
                    parameters2.setClassesDir(fileCreateDir);
                    parameters2.setCompiler(opt102);
                    parameters2.setJavaSource(str10);
                    parameters2.setMemoryInitialSize(opt122);
                    parameters2.setMemoryMaximumSize(opt132);
                    parameters2.setNojavac(z252);
                    parameters2.setQuiet(z242);
                    parameters2.setVerbose(z18);
                    parameters2.setDownload(z232);
                    parameters2.setNoUpa(z222);
                    parameters2.setNoPvr(z212);
                    parameters2.setNoAnn(z17);
                    parameters2.setNoVDoc(z15);
                    parameters2.setNoExt(z13);
                    parameters2.setDebug(z20);
                    parameters2.setErrorListener(xmlErrorPrinter2);
                    parameters2.setRepackage(str8);
                    parameters2.setExtensions(arrayList);
                    parameters2.setMdefNamespaces(set);
                    parameters2.setCatalogFile(opt142);
                    parameters2.setSchemaCodePrinter(schemaCodePrinter2);
                    zCompile = compile(parameters2);
                    if (file != null) {
                    }
                    if (!zCompile) {
                    }
                    System.exit(0);
                }
            } catch (ClassNotFoundException unused4) {
                set = hashSet3;
            }
            try {
                extension.setClassName(Class.forName(commandLine.getOpt("extension"), false, Thread.currentThread().getContextClassLoader()));
                arrayList2.add(extension);
            } catch (ClassNotFoundException unused5) {
                PrintStream printStream322 = System.err;
                StringBuffer stringBuffer322 = new StringBuffer("Could not find extension class: ");
                stringBuffer322.append(commandLine.getOpt("extension"));
                stringBuffer322.append("  Is it on your classpath?");
                printStream322.println(stringBuffer322.toString());
                System.exit(1);
            }
        } else {
            set = hashSet3;
            str8 = opt5;
            z15 = z12;
        }
        if (arrayList2.size() > 0 && commandLine.getOpt("extensionParms") != null) {
            Extension extension22 = (Extension) arrayList2.get(0);
            stringTokenizer = new StringTokenizer(commandLine.getOpt("extensionParms"), ";");
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf < 0) {
                    System.err.println("extensionParms should be name=value;name=value");
                    System.exit(1);
                }
                String strSubstring = strNextToken.substring(0, iIndexOf);
                String strSubstring2 = strNextToken.substring(iIndexOf + 1);
                Extension.Param paramCreateParam = extension22.createParam();
                paramCreateParam.setName(strSubstring);
                paramCreateParam.setValue(strSubstring2);
            }
        }
        opt = commandLine.getOpt("d");
        if (opt != null) {
            fileCreateDir = new File(opt);
            str9 = "src";
        } else {
            str9 = "src";
            fileCreateDir = null;
        }
        opt2 = commandLine.getOpt(str9);
        if (opt2 != null) {
            fileCreateDir2 = new File(opt2);
            z16 = z14;
        } else {
            z16 = z14;
            fileCreateDir2 = null;
        }
        if (z16 && opt2 == null && fileCreateDir != null) {
            fileCreateDir2 = fileCreateDir;
        }
        if (fileCreateDir2 == null || fileCreateDir == null) {
            fileCreateTempDir = SchemaCodeGenerator.createTempDir();
            arrayList = arrayList2;
            z17 = z11;
            if (opt4 == null && fileCreateDir == null && !z16) {
                opt4 = "xmltypes.jar";
            }
            File file2 = opt4 == null ? new File(opt4) : null;
            if (fileCreateDir2 == null) {
                fileCreateDir2 = IOUtil.createDir(fileCreateTempDir, str9);
            }
            if (fileCreateDir == null) {
                fileCreateDir = IOUtil.createDir(fileCreateTempDir, "classes");
            }
            opt3 = commandLine.getOpt("cp");
            if (opt3 == null) {
                String[] strArrSplit = opt3.split(File.pathSeparator);
                ArrayList arrayList3 = new ArrayList();
                int i10 = 0;
                while (i10 < strArrSplit.length) {
                    arrayList3.add(new File(strArrSplit[i10]));
                    i10++;
                    fileCreateTempDir = fileCreateTempDir;
                }
                file = fileCreateTempDir;
                fileArrSystemClasspath = (File[]) arrayList3.toArray(new File[arrayList3.size()]);
            } else {
                file = fileCreateTempDir;
                fileArrSystemClasspath = CodeGenUtil.systemClasspath();
            }
            String opt922 = commandLine.getOpt("javasource");
            String opt1022 = commandLine.getOpt("compiler");
            String opt1122 = commandLine.getOpt("jar");
            if (z18 && opt1122 != null) {
                System.out.println("The 'jar' option is no longer supported.");
            }
            String opt1222 = commandLine.getOpt("ms");
            String opt1322 = commandLine.getOpt("mx");
            boolean z2122 = z10;
            fileArrFilesEndingWith = commandLine.filesEndingWith(".xsd");
            boolean z2222 = z7;
            fileArrFilesEndingWith2 = commandLine.filesEndingWith(".wsdl");
            boolean z2322 = z4;
            File[] fileArrFilesEndingWith322 = commandLine.filesEndingWith(".java");
            boolean z2422 = z19;
            File[] fileArrFilesEndingWith422 = commandLine.filesEndingWith(".xsdconfig");
            boolean z2522 = z16;
            uRLs = commandLine.getURLs();
            if (fileArrFilesEndingWith.length + fileArrFilesEndingWith2.length + uRLs.length == 0) {
                System.out.println("Could not find any xsd or wsdl files to process.");
                System.exit(0);
            }
            baseDir = commandLine.getBaseDir();
            if (baseDir != null) {
                str10 = opt922;
                uri = null;
            } else {
                uri = baseDir.toURI();
                str10 = opt922;
            }
            XmlErrorPrinter xmlErrorPrinter22 = new XmlErrorPrinter(z18, uri);
            String opt1422 = commandLine.getOpt("catalog");
            Parameters parameters22 = new Parameters();
            parameters22.setBaseDir(baseDir);
            parameters22.setXsdFiles(fileArrFilesEndingWith);
            parameters22.setWsdlFiles(fileArrFilesEndingWith2);
            parameters22.setJavaFiles(fileArrFilesEndingWith322);
            parameters22.setConfigFiles(fileArrFilesEndingWith422);
            parameters22.setUrlFiles(uRLs);
            parameters22.setClasspath(fileArrSystemClasspath);
            parameters22.setOutputJar(file2);
            parameters22.setName(opt7);
            parameters22.setSrcDir(fileCreateDir2);
            parameters22.setClassesDir(fileCreateDir);
            parameters22.setCompiler(opt1022);
            parameters22.setJavaSource(str10);
            parameters22.setMemoryInitialSize(opt1222);
            parameters22.setMemoryMaximumSize(opt1322);
            parameters22.setNojavac(z2522);
            parameters22.setQuiet(z2422);
            parameters22.setVerbose(z18);
            parameters22.setDownload(z2322);
            parameters22.setNoUpa(z2222);
            parameters22.setNoPvr(z2122);
            parameters22.setNoAnn(z17);
            parameters22.setNoVDoc(z15);
            parameters22.setNoExt(z13);
            parameters22.setDebug(z20);
            parameters22.setErrorListener(xmlErrorPrinter22);
            parameters22.setRepackage(str8);
            parameters22.setExtensions(arrayList);
            parameters22.setMdefNamespaces(set);
            parameters22.setCatalogFile(opt1422);
            parameters22.setSchemaCodePrinter(schemaCodePrinter2);
            zCompile = compile(parameters22);
            if (file != null) {
                SchemaCodeGenerator.tryHardToDelete(file);
            }
            if (!zCompile) {
                System.exit(1);
            }
            System.exit(0);
        }
        arrayList = arrayList2;
        z17 = z11;
        fileCreateTempDir = null;
        if (opt4 == null) {
            opt4 = "xmltypes.jar";
        }
        if (opt4 == null) {
        }
        if (fileCreateDir2 == null) {
        }
        if (fileCreateDir == null) {
        }
        opt3 = commandLine.getOpt("cp");
        if (opt3 == null) {
        }
        String opt9222 = commandLine.getOpt("javasource");
        String opt10222 = commandLine.getOpt("compiler");
        String opt11222 = commandLine.getOpt("jar");
        if (z18) {
            System.out.println("The 'jar' option is no longer supported.");
        }
        String opt12222 = commandLine.getOpt("ms");
        String opt13222 = commandLine.getOpt("mx");
        boolean z21222 = z10;
        fileArrFilesEndingWith = commandLine.filesEndingWith(".xsd");
        boolean z22222 = z7;
        fileArrFilesEndingWith2 = commandLine.filesEndingWith(".wsdl");
        boolean z23222 = z4;
        File[] fileArrFilesEndingWith3222 = commandLine.filesEndingWith(".java");
        boolean z24222 = z19;
        File[] fileArrFilesEndingWith4222 = commandLine.filesEndingWith(".xsdconfig");
        boolean z25222 = z16;
        uRLs = commandLine.getURLs();
        if (fileArrFilesEndingWith.length + fileArrFilesEndingWith2.length + uRLs.length == 0) {
        }
        baseDir = commandLine.getBaseDir();
        if (baseDir != null) {
        }
        XmlErrorPrinter xmlErrorPrinter222 = new XmlErrorPrinter(z18, uri);
        String opt14222 = commandLine.getOpt("catalog");
        Parameters parameters222 = new Parameters();
        parameters222.setBaseDir(baseDir);
        parameters222.setXsdFiles(fileArrFilesEndingWith);
        parameters222.setWsdlFiles(fileArrFilesEndingWith2);
        parameters222.setJavaFiles(fileArrFilesEndingWith3222);
        parameters222.setConfigFiles(fileArrFilesEndingWith4222);
        parameters222.setUrlFiles(uRLs);
        parameters222.setClasspath(fileArrSystemClasspath);
        parameters222.setOutputJar(file2);
        parameters222.setName(opt7);
        parameters222.setSrcDir(fileCreateDir2);
        parameters222.setClassesDir(fileCreateDir);
        parameters222.setCompiler(opt10222);
        parameters222.setJavaSource(str10);
        parameters222.setMemoryInitialSize(opt12222);
        parameters222.setMemoryMaximumSize(opt13222);
        parameters222.setNojavac(z25222);
        parameters222.setQuiet(z24222);
        parameters222.setVerbose(z18);
        parameters222.setDownload(z23222);
        parameters222.setNoUpa(z22222);
        parameters222.setNoPvr(z21222);
        parameters222.setNoAnn(z17);
        parameters222.setNoVDoc(z15);
        parameters222.setNoExt(z13);
        parameters222.setDebug(z20);
        parameters222.setErrorListener(xmlErrorPrinter222);
        parameters222.setRepackage(str8);
        parameters222.setExtensions(arrayList);
        parameters222.setMdefNamespaces(set);
        parameters222.setCatalogFile(opt14222);
        parameters222.setSchemaCodePrinter(schemaCodePrinter2);
        zCompile = compile(parameters222);
        if (file != null) {
        }
        if (!zCompile) {
        }
        System.exit(0);
    }

    public static void printUsage() {
        PrintStream printStream = System.out;
        W.j(printStream, "Compiles a schema into XML Bean classes and metadata.", "Usage: scomp [opts] [dirs]* [schema.xsd]* [service.wsdl]* [config.xsdconfig]*", "Options include:", "    -cp [a;b;c] - classpath");
        W.j(printStream, "    -d [dir] - target binary directory for .class and .xsb files", "    -src [dir] - target directory for generated .java files", "    -srconly - do not compile .java files or jar the output.", "    -out [xmltypes.jar] - the name of the output jar");
        W.j(printStream, "    -dl - permit network downloads for imports and includes (default is off)", "    -noupa - do not enforce the unique particle attribution rule", "    -nopvr - do not enforce the particle valid (restriction) rule", "    -noann - ignore annotations");
        printStream.println("    -novdoc - do not validate contents of <documentation>");
        printStream.println("    -noext - ignore all extension (Pre/Post and Interface) found in .xsdconfig files");
        printStream.println("    -compiler - path to external java compiler");
        printStream.println("    -javasource [version] - generate java source compatible for a Java version (1.4 or 1.5)");
        StringBuffer stringBuffer = new StringBuffer("    -ms - initial memory for external java compiler (default '");
        stringBuffer.append(CodeGenUtil.DEFAULT_MEM_START);
        stringBuffer.append("')");
        printStream.println(stringBuffer.toString());
        StringBuffer stringBuffer2 = new StringBuffer("    -mx - maximum memory for external java compiler (default '");
        stringBuffer2.append(CodeGenUtil.DEFAULT_MEM_MAX);
        stringBuffer2.append("')");
        printStream.println(stringBuffer2.toString());
        printStream.println("    -debug - compile with debug symbols");
        W.j(printStream, "    -quiet - print fewer informational messages", "    -verbose - print more informational messages", "    -version - prints version information", "    -license - prints license information");
        printStream.println("    -allowmdef \"[ns] [ns] [ns]\" - ignores multiple defs in given namespaces (use ##local for no-namespace)");
        printStream.println("    -catalog [file] -  catalog file for org.apache.xml.resolver.tools.CatalogResolver. (Note: needs resolver.jar from http://xml.apache.org/commons/components/resolver/index.html)");
        printStream.println();
    }

    private static void runExtensions(List list, SchemaTypeSystem schemaTypeSystem, File file) {
        String absolutePath;
        if (list == null || list.size() <= 0) {
            return;
        }
        Iterator it = list.iterator();
        try {
            absolutePath = file.getCanonicalPath();
        } catch (IOException unused) {
            System.out.println("WARNING: Unable to get the path for schema jar file");
            absolutePath = file.getAbsolutePath();
        }
        while (it.hasNext()) {
            Extension extension = (Extension) it.next();
            try {
                SchemaCompilerExtension schemaCompilerExtension = (SchemaCompilerExtension) extension.getClassName().newInstance();
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer("Running Extension: ");
                stringBuffer.append(schemaCompilerExtension.getExtensionName());
                printStream.println(stringBuffer.toString());
                HashMap map = new HashMap();
                for (Extension.Param param : extension.getParams()) {
                    map.put(param.getName(), param.getValue());
                }
                map.put("classesDir", absolutePath);
                schemaCompilerExtension.schemaCompilerExtension(schemaTypeSystem, map);
            } catch (IllegalAccessException unused2) {
                PrintStream printStream2 = System.out;
                printStream2.println("ILLEGAL ACCESS Exception when attempting to instantiate schema compiler extension: ".concat(extension.getClassName().getName()));
                printStream2.println("EXTENSION Class was not run");
                return;
            } catch (InstantiationException unused3) {
                PrintStream printStream3 = System.out;
                printStream3.println("UNABLE to instantiate schema compiler extension:".concat(extension.getClassName().getName()));
                printStream3.println("EXTENSION Class was not run");
                return;
            }
        }
    }

    private static boolean wsdlContainsEncoded(XmlObject xmlObject) {
        for (XmlObject xmlObject2 : xmlObject.selectPath("declare namespace soap='http://schemas.xmlsoap.org/wsdl/soap/' .//soap:body/@use|.//soap:header/@use|.//soap:fault/@use")) {
            if ("encoded".equals(((SimpleValue) xmlObject2).getStringValue())) {
                return true;
            }
        }
        return false;
    }
}

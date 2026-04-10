package org.apache.xmlbeans.impl.schema;

import A.X;
import V1.A;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Reader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.SchemaTypeLoader;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.IOUtil;
import org.apache.xmlbeans.impl.common.XmlEncodingSniffer;
import org.apache.xmlbeans.impl.xb.xsdschema.ImportDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.IncludeDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.RedefineDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes7.dex */
public class StscImporter {
    private static final String PROJECT_URL_PREFIX = "project://local";

    public static class SchemaToProcess {
        private String chameleonNamespace;
        private List includes;
        private Set indirectIncludedBy;
        private Set indirectIncludes;
        private List redefineObjects;
        private List redefines;
        private SchemaDocument.Schema schema;

        public SchemaToProcess(SchemaDocument.Schema schema, String str) {
            this.schema = schema;
            this.chameleonNamespace = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addInclude(SchemaToProcess schemaToProcess) {
            if (this.includes == null) {
                this.includes = new ArrayList();
            }
            this.includes.add(schemaToProcess);
        }

        private void addIndirectIncludes(SchemaToProcess schemaToProcess) {
            if (this.indirectIncludes == null) {
                this.indirectIncludes = new HashSet();
            }
            this.indirectIncludes.add(schemaToProcess);
            if (schemaToProcess.indirectIncludedBy == null) {
                schemaToProcess.indirectIncludedBy = new HashSet();
            }
            schemaToProcess.indirectIncludedBy.add(this);
            addIndirectIncludesHelper(this, schemaToProcess);
            Set<SchemaToProcess> set = this.indirectIncludedBy;
            if (set != null) {
                for (SchemaToProcess schemaToProcess2 : set) {
                    schemaToProcess2.indirectIncludes.add(schemaToProcess);
                    schemaToProcess.indirectIncludedBy.add(schemaToProcess2);
                    addIndirectIncludesHelper(schemaToProcess2, schemaToProcess);
                }
            }
        }

        private static void addIndirectIncludesHelper(SchemaToProcess schemaToProcess, SchemaToProcess schemaToProcess2) {
            Set<SchemaToProcess> set = schemaToProcess2.indirectIncludes;
            if (set != null) {
                for (SchemaToProcess schemaToProcess3 : set) {
                    schemaToProcess.indirectIncludes.add(schemaToProcess3);
                    schemaToProcess3.indirectIncludedBy.add(schemaToProcess);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addRedefine(SchemaToProcess schemaToProcess, RedefineDocument.Redefine redefine) {
            if (this.redefines == null || this.redefineObjects == null) {
                this.redefines = new ArrayList();
                this.redefineObjects = new ArrayList();
            }
            this.redefines.add(schemaToProcess);
            this.redefineObjects.add(redefine);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void buildIndirectReferences() {
            if (this.includes != null) {
                for (int i10 = 0; i10 < this.includes.size(); i10++) {
                    addIndirectIncludes((SchemaToProcess) this.includes.get(i10));
                }
            }
            if (this.redefines != null) {
                for (int i11 = 0; i11 < this.redefines.size(); i11++) {
                    addIndirectIncludes((SchemaToProcess) this.redefines.get(i11));
                }
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SchemaToProcess)) {
                return false;
            }
            SchemaToProcess schemaToProcess = (SchemaToProcess) obj;
            String str = this.chameleonNamespace;
            if (str == null ? schemaToProcess.chameleonNamespace == null : str.equals(schemaToProcess.chameleonNamespace)) {
                return this.schema == schemaToProcess.schema;
            }
            return false;
        }

        public String getChameleonNamespace() {
            return this.chameleonNamespace;
        }

        public List getRedefineObjects() {
            return this.redefineObjects;
        }

        public List getRedefines() {
            return this.redefines;
        }

        public SchemaDocument.Schema getSchema() {
            return this.schema;
        }

        public String getSourceName() {
            return this.schema.documentProperties().getSourceName();
        }

        public int hashCode() {
            int iHashCode = this.schema.hashCode() * 29;
            String str = this.chameleonNamespace;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public boolean indirectIncludes(SchemaToProcess schemaToProcess) {
            Set set = this.indirectIncludes;
            return set != null && set.contains(schemaToProcess);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String baseURLForDoc(XmlObject xmlObject) {
        String sourceName = xmlObject.documentProperties().getSourceName();
        if (sourceName == null) {
            return null;
        }
        if (sourceName.startsWith("/")) {
            StringBuffer stringBuffer = new StringBuffer(PROJECT_URL_PREFIX);
            stringBuffer.append(sourceName.replace('\\', '/'));
            return stringBuffer.toString();
        }
        int iIndexOf = sourceName.indexOf(58);
        if (iIndexOf > 1 && sourceName.substring(0, iIndexOf).matches("^\\w+$")) {
            return sourceName;
        }
        StringBuffer stringBuffer2 = new StringBuffer("project://local/");
        stringBuffer2.append(sourceName.replace('\\', '/'));
        return stringBuffer2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static URI parseURI(String str) {
        if (str == null) {
            return null;
        }
        try {
            return new URI(str);
        } catch (URISyntaxException unused) {
            return null;
        }
    }

    public static URI resolve(URI uri, String str) throws URISyntaxException {
        URI uri2 = new URI(str);
        URI uriResolve = uri.resolve(uri2);
        if (!uri2.equals(uriResolve) || uri2.isAbsolute() || (!uri.getScheme().equals("jar") && !uri.getScheme().equals("zip"))) {
            if (!"file".equals(uriResolve.getScheme()) || str.equals(uriResolve) || !uri.getPath().startsWith("//") || uriResolve.getPath().startsWith("//")) {
                return uriResolve;
            }
            try {
                return new URI("file", null, "///".concat(uriResolve.getPath()), uriResolve.getQuery(), uriResolve.getFragment());
            } catch (URISyntaxException unused) {
                return uriResolve;
            }
        }
        String string = uri.toString();
        int iLastIndexOf = string.lastIndexOf(47);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(string.substring(0, iLastIndexOf));
        stringBuffer.append("/");
        stringBuffer.append(uri2);
        String string2 = stringBuffer.toString();
        int iLastIndexOf2 = string2.lastIndexOf("!/");
        if (iLastIndexOf2 > 0) {
            for (int iIndexOf = string2.indexOf("/..", iLastIndexOf2); iIndexOf > 0; iIndexOf = string2.indexOf("/..", iLastIndexOf2)) {
                int iLastIndexOf3 = string2.lastIndexOf("/", iIndexOf - 1);
                if (iLastIndexOf3 >= iLastIndexOf2) {
                    string2 = string2.substring(0, iLastIndexOf3).concat(string2.substring(iIndexOf + 3));
                }
            }
        }
        return URI.create(string2);
    }

    public static SchemaToProcess[] resolveImportsAndIncludes(SchemaDocument.Schema[] schemaArr, boolean z4) {
        return new DownloadTable(schemaArr).resolveImportsAndIncludes(z4);
    }

    public static class DownloadTable {
        private Map schemaByNsLocPair = new HashMap();
        private Map schemaByDigestKey = new HashMap();
        private LinkedList scanNeeded = new LinkedList();
        private Set emptyNamespaceSchemas = new HashSet();
        private Map scannedAlready = new HashMap();
        private Set failedDownloads = new HashSet();

        public static class DigestKey {
            byte[] _digest;
            int _hashCode;

            public DigestKey(byte[] bArr) {
                this._digest = bArr;
                for (int i10 = 0; i10 < 4 && i10 < bArr.length; i10++) {
                    int i11 = this._hashCode << 8;
                    this._hashCode = i11;
                    this._hashCode = i11 + bArr[i10];
                }
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof DigestKey) {
                    return Arrays.equals(this._digest, ((DigestKey) obj)._digest);
                }
                return false;
            }

            public int hashCode() {
                return this._hashCode;
            }
        }

        public static class NsLocPair {
            private String locationURL;
            private String namespaceURI;

            public NsLocPair(String str, String str2) {
                this.namespaceURI = str;
                this.locationURL = str2;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof NsLocPair)) {
                    return false;
                }
                NsLocPair nsLocPair = (NsLocPair) obj;
                String str = this.locationURL;
                if (str == null ? nsLocPair.locationURL != null : !str.equals(nsLocPair.locationURL)) {
                    return false;
                }
                String str2 = this.namespaceURI;
                return str2 == null ? nsLocPair.namespaceURI == null : str2.equals(nsLocPair.namespaceURI);
            }

            public String getLocationURL() {
                return this.locationURL;
            }

            public String getNamespaceURI() {
                return this.namespaceURI;
            }

            public int hashCode() {
                String str = this.namespaceURI;
                int iHashCode = (str != null ? str.hashCode() : 0) * 29;
                String str2 = this.locationURL;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }
        }

        public DownloadTable(SchemaDocument.Schema[] schemaArr) {
            for (int i10 = 0; i10 < schemaArr.length; i10++) {
                String targetNamespace = schemaArr[i10].getTargetNamespace();
                addSuccessfulDownload(new NsLocPair(targetNamespace, StscImporter.baseURLForDoc(schemaArr[i10])), schemaArr[i10]);
                if (targetNamespace != null) {
                    addScanNeeded(new SchemaToProcess(schemaArr[i10], null));
                } else {
                    addEmptyNamespaceSchema(schemaArr[i10]);
                }
            }
        }

        private void addEmptyNamespaceSchema(SchemaDocument.Schema schema) {
            this.emptyNamespaceSchemas.add(schema);
        }

        private void addFailedDownload(String str) {
            this.failedDownloads.add(str);
        }

        private SchemaToProcess addScanNeeded(SchemaToProcess schemaToProcess) {
            if (this.scannedAlready.containsKey(schemaToProcess)) {
                return (SchemaToProcess) this.scannedAlready.get(schemaToProcess);
            }
            this.scannedAlready.put(schemaToProcess, schemaToProcess);
            this.scanNeeded.add(schemaToProcess);
            return schemaToProcess;
        }

        private void addSuccessfulDownload(NsLocPair nsLocPair, SchemaDocument.Schema schema) {
            byte[] messageDigest = schema.documentProperties().getMessageDigest();
            if (messageDigest == null) {
                StscState.get().addSchemaDigest(null);
            } else {
                if (!this.schemaByDigestKey.containsKey(new DigestKey(messageDigest))) {
                    this.schemaByDigestKey.put(new DigestKey(messageDigest), schema);
                    StscState.get().addSchemaDigest(messageDigest);
                }
            }
            this.schemaByNsLocPair.put(nsLocPair, schema);
            NsLocPair nsLocPair2 = new NsLocPair(nsLocPair.getNamespaceURI(), null);
            if (!this.schemaByNsLocPair.containsKey(nsLocPair2)) {
                this.schemaByNsLocPair.put(nsLocPair2, schema);
            }
            NsLocPair nsLocPair3 = new NsLocPair(null, nsLocPair.getLocationURL());
            if (this.schemaByNsLocPair.containsKey(nsLocPair3)) {
                return;
            }
            this.schemaByNsLocPair.put(nsLocPair3, schema);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private static ByteArrayInputStream copy(InputStream inputStream) throws IOException {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i10 = inputStream.read(bArr, 0, 1024);
                if (i10 <= 0) {
                    return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                }
                byteArrayOutputStream.write(bArr, 0, i10);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private static Reader copySchemaSource(String str, Reader reader, StscState stscState) {
            if (stscState.getSchemasDir() == null) {
                return reader;
            }
            File file = new File(stscState.getSchemasDir(), stscState.sourceNameForUri(str));
            if (file.exists()) {
                return reader;
            }
            try {
                IOUtil.createDir(new File(file.getParent()), null);
                CharArrayReader charArrayReaderCopy = copy(reader);
                IOUtil.copyCompletely(charArrayReaderCopy, new OutputStreamWriter(new FileOutputStream(file), new XmlEncodingSniffer(charArrayReaderCopy, (String) null).getXmlEncoding()));
                charArrayReaderCopy.reset();
                return charArrayReaderCopy;
            } catch (IOException e) {
                PrintStream printStream = System.err;
                StringBuffer stringBuffer = new StringBuffer("IO Error ");
                stringBuffer.append(e);
                printStream.println(stringBuffer.toString());
                return reader;
            }
        }

        public static XmlObject downloadDocument(SchemaTypeLoader schemaTypeLoader, String str, String str2) throws XmlException, IOException {
            StscState stscState = StscState.get();
            EntityResolver entityResolver = stscState.getEntityResolver();
            if (entityResolver != null) {
                try {
                    InputSource inputSourceResolveEntity = entityResolver.resolveEntity(str, str2);
                    if (inputSourceResolveEntity != null) {
                        stscState.addSourceUri(str2, null);
                        Reader characterStream = inputSourceResolveEntity.getCharacterStream();
                        if (characterStream != null) {
                            Reader readerCopySchemaSource = copySchemaSource(str2, characterStream, stscState);
                            XmlOptions xmlOptions = new XmlOptions();
                            xmlOptions.setLoadLineNumbers();
                            xmlOptions.setDocumentSourceName(str2);
                            return schemaTypeLoader.parse(readerCopySchemaSource, (SchemaType) null, xmlOptions);
                        }
                        InputStream byteStream = inputSourceResolveEntity.getByteStream();
                        if (byteStream != null) {
                            InputStream inputStreamCopySchemaSource = copySchemaSource(str2, byteStream, stscState);
                            String encoding = inputSourceResolveEntity.getEncoding();
                            XmlOptions xmlOptions2 = new XmlOptions();
                            xmlOptions2.setLoadLineNumbers();
                            xmlOptions2.setLoadMessageDigest();
                            xmlOptions2.setDocumentSourceName(str2);
                            if (encoding != null) {
                                xmlOptions2.setCharacterEncoding(encoding);
                            }
                            return schemaTypeLoader.parse(inputStreamCopySchemaSource, (SchemaType) null, xmlOptions2);
                        }
                        String systemId = inputSourceResolveEntity.getSystemId();
                        if (systemId == null) {
                            throw new IOException(A.f("EntityResolver unable to resolve ", str2, " (for namespace ", str, ")"));
                        }
                        copySchemaSource(str2, stscState, false);
                        XmlOptions xmlOptions3 = new XmlOptions();
                        xmlOptions3.setLoadLineNumbers();
                        xmlOptions3.setLoadMessageDigest();
                        xmlOptions3.setDocumentSourceName(str2);
                        return schemaTypeLoader.parse(new URL(systemId), (SchemaType) null, xmlOptions3);
                    }
                } catch (SAXException e) {
                    throw new XmlException(e);
                }
            }
            stscState.addSourceUri(str2, null);
            copySchemaSource(str2, stscState, false);
            XmlOptions xmlOptions4 = new XmlOptions();
            xmlOptions4.setLoadLineNumbers();
            xmlOptions4.setLoadMessageDigest();
            return schemaTypeLoader.parse(new URL(str2), (SchemaType) null, xmlOptions4);
        }

        private SchemaDocument.Schema downloadSchema(XmlObject xmlObject, String str, String str2) {
            XmlObject xmlObjectDownloadDocument;
            SchemaDocument.Schema schemaFindMatchByDigest;
            String strRelativize;
            SchemaDocument.Schema schema;
            SchemaDocument.Schema schema2;
            SchemaDocument.Schema schema3;
            if (str2 == null) {
                return null;
            }
            StscState stscState = StscState.get();
            URI uri = StscImporter.parseURI(StscImporter.baseURLForDoc(xmlObject));
            if (uri != null) {
                try {
                    str2 = StscImporter.resolve(uri, str2).toString();
                } catch (URISyntaxException e) {
                    StringBuffer stringBuffer = new StringBuffer("Could not find resource - invalid location URL: ");
                    stringBuffer.append(e.getMessage());
                    stscState.error(stringBuffer.toString(), 56, xmlObject);
                    return null;
                }
            }
            if (stscState.isFileProcessed(str2)) {
                return null;
            }
            if (str2 != null && str != null && (schema3 = (SchemaDocument.Schema) this.schemaByNsLocPair.get(new NsLocPair(str, str2))) != null) {
                return schema3;
            }
            if (str != null && !str.equals("")) {
                if (!stscState.shouldDownloadURI(str2) && (schema2 = (SchemaDocument.Schema) this.schemaByNsLocPair.get(new NsLocPair(str, null))) != null) {
                    return schema2;
                }
                if (stscState.linkerDefinesNamespace(str)) {
                    return null;
                }
            }
            if (str2 != null && (schema = (SchemaDocument.Schema) this.schemaByNsLocPair.get(new NsLocPair(null, str2))) != null) {
                return schema;
            }
            if (str2 == null) {
                stscState.error("Could not find resource - no valid location URL.", 56, xmlObject);
                return null;
            }
            if (previouslyFailedToDownload(str2)) {
                return null;
            }
            if (!stscState.shouldDownloadURI(str2)) {
                stscState.error(X.i("Could not load resource \"", str2, "\" (network downloads disabled)."), 56, xmlObject);
                addFailedDownload(str2);
                return null;
            }
            try {
                xmlObjectDownloadDocument = downloadDocument(stscState.getS4SLoader(), str, str2);
                schemaFindMatchByDigest = findMatchByDigest(xmlObjectDownloadDocument);
                strRelativize = stscState.relativize(str2);
            } catch (MalformedURLException unused) {
                stscState.error(X.i("URL \"", str2, "\" is not well-formed"), 56, xmlObject);
            } catch (IOException e2) {
                stscState.error(e2.toString(), 56, xmlObject);
            } catch (XmlException e4) {
                StringBuffer stringBuffer2 = new StringBuffer("Problem parsing referenced XML resource - ");
                stringBuffer2.append(e4.getMessage());
                stscState.error(stringBuffer2.toString(), 56, xmlObject);
            }
            if (schemaFindMatchByDigest == null) {
                XmlOptions xmlOptions = new XmlOptions();
                xmlOptions.setErrorListener(stscState.getErrorListener());
                if ((xmlObjectDownloadDocument instanceof SchemaDocument) && xmlObjectDownloadDocument.validate(xmlOptions)) {
                    schemaFindMatchByDigest = ((SchemaDocument) xmlObjectDownloadDocument).getSchema();
                    StringBuffer stringBuffer3 = new StringBuffer("Loading referenced file ");
                    stringBuffer3.append(strRelativize);
                    stscState.info(stringBuffer3.toString());
                }
                stscState.error("Referenced document is not a valid schema", 56, xmlObject);
                addFailedDownload(str2);
                return null;
            }
            String strRelativize2 = stscState.relativize(schemaFindMatchByDigest.documentProperties().getSourceName());
            if (strRelativize2 != null) {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(strRelativize);
                stringBuffer4.append(" is the same as ");
                stringBuffer4.append(strRelativize2);
                stringBuffer4.append(" (ignoring the duplicate file)");
                stscState.info(stringBuffer4.toString());
            } else {
                StringBuffer stringBuffer5 = new StringBuffer();
                stringBuffer5.append(strRelativize);
                stringBuffer5.append(" is the same as another schema");
                stscState.info(stringBuffer5.toString());
            }
            addSuccessfulDownload(new NsLocPair(emptyStringIfNull(schemaFindMatchByDigest.getTargetNamespace()), str2), schemaFindMatchByDigest);
            return schemaFindMatchByDigest;
        }

        private static String emptyStringIfNull(String str) {
            return str == null ? "" : str;
        }

        private boolean fetchRemainingEmptyNamespaceSchemas() {
            if (this.emptyNamespaceSchemas.isEmpty()) {
                return false;
            }
            Iterator it = this.emptyNamespaceSchemas.iterator();
            while (it.hasNext()) {
                addScanNeeded(new SchemaToProcess((SchemaDocument.Schema) it.next(), null));
            }
            this.emptyNamespaceSchemas.clear();
            return true;
        }

        private SchemaDocument.Schema findMatchByDigest(XmlObject xmlObject) {
            byte[] messageDigest = xmlObject.documentProperties().getMessageDigest();
            if (messageDigest == null) {
                return null;
            }
            return (SchemaDocument.Schema) this.schemaByDigestKey.get(new DigestKey(messageDigest));
        }

        private boolean hasNextToScan() {
            return !this.scanNeeded.isEmpty();
        }

        private SchemaToProcess nextToScan() {
            return (SchemaToProcess) this.scanNeeded.removeFirst();
        }

        private static boolean nullableStringsMatch(String str, String str2) {
            if (str == null && str2 == null) {
                return true;
            }
            if (str == null || str2 == null) {
                return false;
            }
            return str.equals(str2);
        }

        private boolean previouslyFailedToDownload(String str) {
            return this.failedDownloads.contains(str);
        }

        private void usedEmptyNamespaceSchema(SchemaDocument.Schema schema) {
            this.emptyNamespaceSchemas.remove(schema);
        }

        public SchemaToProcess[] resolveImportsAndIncludes(boolean z4) {
            StscState stscState = StscState.get();
            ArrayList arrayList = new ArrayList();
            boolean z7 = false;
            while (true) {
                if (!hasNextToScan()) {
                    if (!fetchRemainingEmptyNamespaceSchemas()) {
                        break;
                    }
                } else {
                    SchemaToProcess schemaToProcessNextToScan = nextToScan();
                    String sourceName = schemaToProcessNextToScan.getSourceName();
                    String str = null;
                    stscState.addSourceUri(sourceName, null);
                    arrayList.add(schemaToProcessNextToScan);
                    copySchemaSource(sourceName, stscState, z4);
                    ImportDocument.Import[] importArray = schemaToProcessNextToScan.getSchema().getImportArray();
                    for (int i10 = 0; i10 < importArray.length; i10++) {
                        ImportDocument.Import r10 = importArray[i10];
                        SchemaDocument.Schema schemaDownloadSchema = downloadSchema(r10, emptyStringIfNull(r10.getNamespace()), importArray[i10].getSchemaLocation());
                        if (schemaDownloadSchema != null) {
                            if (nullableStringsMatch(schemaDownloadSchema.getTargetNamespace(), importArray[i10].getNamespace())) {
                                addScanNeeded(new SchemaToProcess(schemaDownloadSchema, null));
                            } else {
                                StscState stscState2 = StscState.get();
                                StringBuffer stringBuffer = new StringBuffer("Imported schema has a target namespace \"");
                                stringBuffer.append(schemaDownloadSchema.getTargetNamespace());
                                stringBuffer.append("\" that does not match the specified \"");
                                stringBuffer.append(importArray[i10].getNamespace());
                                stringBuffer.append("\"");
                                stscState2.error(stringBuffer.toString(), 4, importArray[i10]);
                            }
                        }
                    }
                    IncludeDocument.Include[] includeArray = schemaToProcessNextToScan.getSchema().getIncludeArray();
                    String chameleonNamespace = schemaToProcessNextToScan.getChameleonNamespace();
                    if (chameleonNamespace == null) {
                        chameleonNamespace = emptyStringIfNull(schemaToProcessNextToScan.getSchema().getTargetNamespace());
                    }
                    int i11 = 0;
                    while (i11 < includeArray.length) {
                        IncludeDocument.Include include = includeArray[i11];
                        SchemaDocument.Schema schemaDownloadSchema2 = downloadSchema(include, str, include.getSchemaLocation());
                        if (schemaDownloadSchema2 != null) {
                            if (emptyStringIfNull(schemaDownloadSchema2.getTargetNamespace()).equals(chameleonNamespace)) {
                                schemaToProcessNextToScan.addInclude(addScanNeeded(new SchemaToProcess(schemaDownloadSchema2, str)));
                            } else if (schemaDownloadSchema2.getTargetNamespace() != null) {
                                StscState stscState3 = StscState.get();
                                StringBuffer stringBuffer2 = new StringBuffer("Included schema has a target namespace \"");
                                stringBuffer2.append(schemaDownloadSchema2.getTargetNamespace());
                                stringBuffer2.append("\" that does not match the source namespace \"");
                                stringBuffer2.append(chameleonNamespace);
                                stringBuffer2.append("\"");
                                stscState3.error(stringBuffer2.toString(), 4, includeArray[i11]);
                            } else {
                                schemaToProcessNextToScan.addInclude(addScanNeeded(new SchemaToProcess(schemaDownloadSchema2, chameleonNamespace)));
                                usedEmptyNamespaceSchema(schemaDownloadSchema2);
                            }
                        }
                        i11++;
                        str = null;
                    }
                    RedefineDocument.Redefine[] redefineArray = schemaToProcessNextToScan.getSchema().getRedefineArray();
                    String chameleonNamespace2 = schemaToProcessNextToScan.getChameleonNamespace();
                    if (chameleonNamespace2 == null) {
                        chameleonNamespace2 = emptyStringIfNull(schemaToProcessNextToScan.getSchema().getTargetNamespace());
                    }
                    for (int i12 = 0; i12 < redefineArray.length; i12++) {
                        RedefineDocument.Redefine redefine = redefineArray[i12];
                        SchemaDocument.Schema schemaDownloadSchema3 = downloadSchema(redefine, null, redefine.getSchemaLocation());
                        if (schemaDownloadSchema3 != null) {
                            if (emptyStringIfNull(schemaDownloadSchema3.getTargetNamespace()).equals(chameleonNamespace2)) {
                                schemaToProcessNextToScan.addRedefine(addScanNeeded(new SchemaToProcess(schemaDownloadSchema3, null)), redefineArray[i12]);
                            } else if (schemaDownloadSchema3.getTargetNamespace() != null) {
                                StscState stscState4 = StscState.get();
                                StringBuffer stringBuffer3 = new StringBuffer("Redefined schema has a target namespace \"");
                                stringBuffer3.append(schemaDownloadSchema3.getTargetNamespace());
                                stringBuffer3.append("\" that does not match the source namespace \"");
                                stringBuffer3.append(chameleonNamespace2);
                                stringBuffer3.append("\"");
                                stscState4.error(stringBuffer3.toString(), 4, redefineArray[i12]);
                            } else {
                                schemaToProcessNextToScan.addRedefine(addScanNeeded(new SchemaToProcess(schemaDownloadSchema3, chameleonNamespace2)), redefineArray[i12]);
                                usedEmptyNamespaceSchema(schemaDownloadSchema3);
                            }
                            z7 = true;
                        }
                    }
                }
            }
            if (z7) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    ((SchemaToProcess) arrayList.get(i13)).buildIndirectReferences();
                }
            }
            return (SchemaToProcess[]) arrayList.toArray(new SchemaToProcess[arrayList.size()]);
        }

        private static CharArrayReader copy(Reader reader) throws IOException {
            char[] cArr = new char[1024];
            CharArrayWriter charArrayWriter = new CharArrayWriter();
            while (true) {
                int i10 = reader.read(cArr, 0, 1024);
                if (i10 > 0) {
                    charArrayWriter.write(cArr, 0, i10);
                } else {
                    return new CharArrayReader(charArrayWriter.toCharArray());
                }
            }
        }

        private static InputStream copySchemaSource(String str, InputStream inputStream, StscState stscState) {
            if (stscState.getSchemasDir() == null) {
                return inputStream;
            }
            File file = new File(stscState.getSchemasDir(), stscState.sourceNameForUri(str));
            if (file.exists()) {
                return inputStream;
            }
            try {
                IOUtil.createDir(new File(file.getParent()), null);
                ByteArrayInputStream byteArrayInputStreamCopy = copy(inputStream);
                IOUtil.copyCompletely(byteArrayInputStreamCopy, new FileOutputStream(file));
                byteArrayInputStreamCopy.reset();
                return byteArrayInputStreamCopy;
            } catch (IOException e) {
                PrintStream printStream = System.err;
                StringBuffer stringBuffer = new StringBuffer("IO Error ");
                stringBuffer.append(e);
                printStream.println(stringBuffer.toString());
                return inputStream;
            }
        }

        private static void copySchemaSource(String str, StscState stscState, boolean z4) {
            if (stscState.getSchemasDir() != null) {
                File file = new File(stscState.getSchemasDir(), stscState.sourceNameForUri(str));
                if (z4 || !file.exists()) {
                    try {
                        InputStream inputStreamOpenStream = null;
                        IOUtil.createDir(new File(file.getParent()), null);
                        try {
                            inputStreamOpenStream = new URL(str).openStream();
                        } catch (FileNotFoundException e) {
                            if (z4 && file.exists()) {
                                file.delete();
                            } else {
                                throw e;
                            }
                        }
                        if (inputStreamOpenStream != null) {
                            IOUtil.copyCompletely(inputStreamOpenStream, new FileOutputStream(file));
                        }
                    } catch (IOException e2) {
                        PrintStream printStream = System.err;
                        StringBuffer stringBuffer = new StringBuffer("IO Error ");
                        stringBuffer.append(e2);
                        printStream.println(stringBuffer.toString());
                    }
                }
            }
        }
    }
}

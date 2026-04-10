package org.apache.xmlbeans.impl.tool;

import A.S;
import A.X;
import V1.A;
import androidx.constraintlayout.core.a;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.common.IOUtil;
import org.apache.xmlbeans.impl.tool.SchemaImportResolver;
import org.apache.xmlbeans.impl.util.HexBin;
import org.apache.xmlbeans.impl.xb.xsdownload.DownloadedSchemaEntry;
import org.apache.xmlbeans.impl.xb.xsdownload.DownloadedSchemasDocument;
import org.apache.xmlbeans.impl.xb.xsdschema.SchemaDocument;

/* JADX INFO: loaded from: classes7.dex */
public abstract class BaseSchemaResourceManager extends SchemaImportResolver {
    private static final String USER_AGENT;
    private String _defaultCopyDirectory;
    private DownloadedSchemasDocument _importsDoc;
    private Map _resourceForFilename = new HashMap();
    private Map _resourceForURL = new HashMap();
    private Map _resourceForNamespace = new HashMap();
    private Map _resourceForDigest = new HashMap();
    private Map _resourceForCacheEntry = new HashMap();
    private Set _redownloadSet = new HashSet();

    public class SchemaResource implements SchemaImportResolver.SchemaResource {
        DownloadedSchemaEntry _cacheEntry;

        public SchemaResource(DownloadedSchemaEntry downloadedSchemaEntry) {
            this._cacheEntry = downloadedSchemaEntry;
        }

        public void addSchemaLocation(String str) {
            this._cacheEntry.addSchemaLocation(str);
        }

        public boolean equals(Object obj) {
            return this == obj || getFilename().equals(((SchemaResource) obj).getFilename());
        }

        public String getFilename() {
            return this._cacheEntry.getFilename();
        }

        @Override // org.apache.xmlbeans.impl.tool.SchemaImportResolver.SchemaResource
        public String getNamespace() {
            return this._cacheEntry.getNamespace();
        }

        @Override // org.apache.xmlbeans.impl.tool.SchemaImportResolver.SchemaResource
        public SchemaDocument.Schema getSchema() {
            if (!BaseSchemaResourceManager.this.fileExists(getFilename())) {
                BaseSchemaResourceManager.this.redownloadResource(this);
            }
            try {
                return SchemaDocument.Factory.parse(BaseSchemaResourceManager.this.inputStreamForFile(getFilename())).getSchema();
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // org.apache.xmlbeans.impl.tool.SchemaImportResolver.SchemaResource
        public String getSchemaLocation() {
            if (this._cacheEntry.sizeOfSchemaLocationArray() > 0) {
                return this._cacheEntry.getSchemaLocationArray(0);
            }
            return null;
        }

        public String[] getSchemaLocationArray() {
            return this._cacheEntry.getSchemaLocationArray();
        }

        public String getSha1() {
            return this._cacheEntry.getSha1();
        }

        public int hashCode() {
            return getFilename().hashCode();
        }

        public void setFilename(String str) {
            this._cacheEntry.setFilename(str);
        }

        public void setNamespace(String str) {
            this._cacheEntry.setNamespace(str);
        }
    }

    static {
        StringBuffer stringBuffer = new StringBuffer("XMLBeans/");
        stringBuffer.append(XmlBeans.getVersion());
        stringBuffer.append(" (");
        stringBuffer.append(XmlBeans.getTitle());
        stringBuffer.append(")");
        USER_AGENT = stringBuffer.toString();
    }

    private DownloadedSchemaEntry addNewEntry() {
        return this._importsDoc.getDownloadedSchemas().addNewEntry();
    }

    private SchemaResource copyOrIdentifyDuplicateURL(String str, String str2) {
        try {
            String strUniqueFilenameForURI = uniqueFilenameForURI(str);
            try {
                DigestInputStream digestInputStream = digestInputStream(new URL(str).openStream());
                writeInputStreamToFile(digestInputStream, strUniqueFilenameForURI);
                String strBytesToString = HexBin.bytesToString(digestInputStream.getMessageDigest().digest());
                SchemaResource schemaResource = (SchemaResource) this._resourceForDigest.get(strBytesToString);
                if (schemaResource != null) {
                    deleteFile(strUniqueFilenameForURI);
                    schemaResource.addSchemaLocation(str);
                    if (!this._resourceForURL.containsKey(str)) {
                        this._resourceForURL.put(str, schemaResource);
                    }
                    return schemaResource;
                }
                StringBuffer stringBuffer = new StringBuffer("Downloaded ");
                stringBuffer.append(str);
                stringBuffer.append(" to ");
                stringBuffer.append(strUniqueFilenameForURI);
                warning(stringBuffer.toString());
                DownloadedSchemaEntry downloadedSchemaEntryAddNewEntry = addNewEntry();
                downloadedSchemaEntryAddNewEntry.setFilename(strUniqueFilenameForURI);
                downloadedSchemaEntryAddNewEntry.setSha1(strBytesToString);
                if (str2 != null) {
                    downloadedSchemaEntryAddNewEntry.setNamespace(str2);
                }
                downloadedSchemaEntryAddNewEntry.addSchemaLocation(str);
                return updateResource(downloadedSchemaEntryAddNewEntry);
            } catch (Exception e) {
                StringBuffer stringBufferF = a.f("Could not copy remote resource ", str, ":");
                stringBufferF.append(e.getMessage());
                warning(stringBufferF.toString());
                return null;
            }
        } catch (IOException e2) {
            StringBuffer stringBufferF2 = a.f("Could not create local file for ", str, ":");
            stringBufferF2.append(e2.getMessage());
            warning(stringBufferF2.toString());
            return null;
        } catch (URISyntaxException e4) {
            StringBuffer stringBufferF3 = a.f("Invalid URI '", str, "':");
            stringBufferF3.append(e4.getMessage());
            warning(stringBufferF3.toString());
            return null;
        }
    }

    private void deleteResourcesInSet(Set set, boolean z4) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            hashSet.add(((SchemaResource) it.next())._cacheEntry);
        }
        DownloadedSchemasDocument.DownloadedSchemas downloadedSchemas = this._importsDoc.getDownloadedSchemas();
        int i10 = 0;
        while (i10 < downloadedSchemas.sizeOfEntryArray()) {
            DownloadedSchemaEntry entryArray = downloadedSchemas.getEntryArray(i10);
            if (hashSet.contains(entryArray) == z4) {
                SchemaResource schemaResource = (SchemaResource) this._resourceForCacheEntry.get(entryArray);
                StringBuffer stringBuffer = new StringBuffer("Removing obsolete cache entry for ");
                stringBuffer.append(schemaResource.getFilename());
                warning(stringBuffer.toString());
                this._resourceForCacheEntry.remove(entryArray);
                if (schemaResource == this._resourceForFilename.get(schemaResource.getFilename())) {
                    this._resourceForFilename.remove(schemaResource.getFilename());
                }
                if (schemaResource == this._resourceForDigest.get(schemaResource.getSha1())) {
                    this._resourceForDigest.remove(schemaResource.getSha1());
                }
                if (schemaResource == this._resourceForNamespace.get(schemaResource.getNamespace())) {
                    this._resourceForNamespace.remove(schemaResource.getNamespace());
                }
                String[] schemaLocationArray = schemaResource.getSchemaLocationArray();
                for (int i11 = 0; i11 < schemaLocationArray.length; i11++) {
                    if (schemaResource == this._resourceForURL.get(schemaLocationArray[i11])) {
                        this._resourceForURL.remove(schemaLocationArray[i11]);
                    }
                }
                downloadedSchemas.removeEntry(i10);
                i10--;
            }
            i10++;
        }
    }

    private static DigestInputStream digestInputStream(InputStream inputStream) {
        try {
            return new DigestInputStream(inputStream, MessageDigest.getInstance("SHA"));
        } catch (NoSuchAlgorithmException e) {
            throw ((IllegalStateException) new IllegalStateException().initCause(e));
        }
    }

    private SchemaResource fetchFromCache(String str, String str2) {
        SchemaResource schemaResource;
        SchemaResource schemaResource2;
        if (str2 != null && (schemaResource2 = (SchemaResource) this._resourceForURL.get(str2)) != null) {
            return schemaResource2;
        }
        if (str == null || (schemaResource = (SchemaResource) this._resourceForNamespace.get(str)) == null) {
            return null;
        }
        return schemaResource;
    }

    private void redownloadEntries(SchemaResource[] schemaResourceArr) {
        for (SchemaResource schemaResource : schemaResourceArr) {
            redownloadResource(schemaResource);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void redownloadResource(SchemaResource schemaResource) {
        Set set = this._redownloadSet;
        if (set != null) {
            if (set.contains(schemaResource)) {
                return;
            } else {
                this._redownloadSet.add(schemaResource);
            }
        }
        String filename = schemaResource.getFilename();
        String schemaLocation = schemaResource.getSchemaLocation();
        if (schemaLocation == null || filename == null) {
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            URLConnection uRLConnectionOpenConnection = new URL(schemaLocation).openConnection();
            uRLConnectionOpenConnection.addRequestProperty("User-Agent", USER_AGENT);
            uRLConnectionOpenConnection.addRequestProperty("Accept", "application/xml, text/xml, */*");
            DigestInputStream digestInputStream = digestInputStream(uRLConnectionOpenConnection.getInputStream());
            IOUtil.copyCompletely(digestInputStream, byteArrayOutputStream);
            if (HexBin.bytesToString(digestInputStream.getMessageDigest().digest()).equals(schemaResource.getSha1()) && fileExists(filename)) {
                warning(A.f("Resource ", filename, " is unchanged from ", schemaLocation, "."));
                return;
            }
            try {
                writeInputStreamToFile(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), filename);
                StringBuffer stringBuffer = new StringBuffer("Refreshed ");
                stringBuffer.append(filename);
                stringBuffer.append(" from ");
                stringBuffer.append(schemaLocation);
                warning(stringBuffer.toString());
            } catch (IOException e) {
                StringBuffer stringBuffer2 = new StringBuffer("Could not write to file ");
                stringBuffer2.append(filename);
                stringBuffer2.append(" for ");
                stringBuffer2.append(schemaLocation);
                stringBuffer2.append(":");
                stringBuffer2.append(e.getMessage());
                warning(stringBuffer2.toString());
            }
        } catch (Exception e2) {
            StringBuffer stringBufferF = a.f("Could not copy remote resource ", schemaLocation, ":");
            stringBufferF.append(e2.getMessage());
            warning(stringBufferF.toString());
        }
    }

    private String shaDigestForFile(String str) throws IOException {
        DigestInputStream digestInputStream = digestInputStream(inputStreamForFile(str));
        byte[] bArr = new byte[4096];
        for (int i10 = 1; i10 > 0; i10 = digestInputStream.read(bArr)) {
        }
        digestInputStream.close();
        return HexBin.bytesToString(digestInputStream.getMessageDigest().digest());
    }

    private String uniqueFilenameForURI(String str) throws URISyntaxException, IOException {
        String rawPath = new URI(str).getRawPath();
        int iLastIndexOf = rawPath.lastIndexOf(47);
        int i10 = 1;
        if (iLastIndexOf >= 0) {
            rawPath = rawPath.substring(iLastIndexOf + 1);
        }
        if (rawPath.endsWith(".xsd")) {
            rawPath = S.i(rawPath, 4, 0);
        }
        if (rawPath.length() == 0) {
            rawPath = "schema";
        }
        String string = rawPath;
        while (i10 < 1000) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(this._defaultCopyDirectory);
            stringBuffer.append("/");
            stringBuffer.append(string);
            stringBuffer.append(".xsd");
            String string2 = stringBuffer.toString();
            if (!fileExists(string2)) {
                return string2;
            }
            i10++;
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(rawPath);
            stringBuffer2.append(i10);
            string = stringBuffer2.toString();
        }
        throw new IOException(X.i("Problem with filename ", rawPath, ".xsd"));
    }

    private SchemaResource updateResource(DownloadedSchemaEntry downloadedSchemaEntry) {
        String filename = downloadedSchemaEntry.getFilename();
        if (filename == null) {
            return null;
        }
        SchemaResource schemaResource = new SchemaResource(downloadedSchemaEntry);
        this._resourceForCacheEntry.put(downloadedSchemaEntry, schemaResource);
        if (!this._resourceForFilename.containsKey(filename)) {
            this._resourceForFilename.put(filename, schemaResource);
        }
        String sha1 = schemaResource.getSha1();
        if (sha1 != null && !this._resourceForDigest.containsKey(sha1)) {
            this._resourceForDigest.put(sha1, schemaResource);
        }
        String namespace = schemaResource.getNamespace();
        if (namespace != null && !this._resourceForNamespace.containsKey(namespace)) {
            this._resourceForNamespace.put(namespace, schemaResource);
        }
        String[] schemaLocationArray = schemaResource.getSchemaLocationArray();
        for (int i10 = 0; i10 < schemaLocationArray.length; i10++) {
            if (!this._resourceForURL.containsKey(schemaLocationArray[i10])) {
                this._resourceForURL.put(schemaLocationArray[i10], schemaResource);
            }
        }
        return schemaResource;
    }

    public abstract void deleteFile(String str);

    public abstract boolean fileExists(String str);

    public abstract String[] getAllXSDFilenames();

    public String getDefaultSchemaDir() {
        return "./schema";
    }

    public String getIndexFilename() {
        return "./xsdownload.xml";
    }

    public final void init() {
        if (fileExists(getIndexFilename())) {
            try {
                this._importsDoc = DownloadedSchemasDocument.Factory.parse(inputStreamForFile(getIndexFilename()));
            } catch (IOException unused) {
                this._importsDoc = null;
            } catch (Exception e) {
                throw ((IllegalStateException) new IllegalStateException("Problem reading xsdownload.xml: please fix or delete this file").initCause(e));
            }
        }
        if (this._importsDoc == null) {
            try {
                StringBuffer stringBuffer = new StringBuffer("<dls:downloaded-schemas xmlns:dls='http://www.bea.com/2003/01/xmlbean/xsdownload' defaultDirectory='");
                stringBuffer.append(getDefaultSchemaDir());
                stringBuffer.append("'/>");
                this._importsDoc = DownloadedSchemasDocument.Factory.parse(stringBuffer.toString());
            } catch (Exception e2) {
                throw ((IllegalStateException) new IllegalStateException().initCause(e2));
            }
        }
        String defaultDirectory = this._importsDoc.getDownloadedSchemas().getDefaultDirectory();
        if (defaultDirectory == null) {
            defaultDirectory = getDefaultSchemaDir();
        }
        this._defaultCopyDirectory = defaultDirectory;
        for (DownloadedSchemaEntry downloadedSchemaEntry : this._importsDoc.getDownloadedSchemas().getEntryArray()) {
            updateResource(downloadedSchemaEntry);
        }
    }

    public abstract InputStream inputStreamForFile(String str) throws IOException;

    @Override // org.apache.xmlbeans.impl.tool.SchemaImportResolver
    public SchemaImportResolver.SchemaResource lookupResource(String str, String str2) {
        SchemaResource schemaResourceFetchFromCache = fetchFromCache(str, str2);
        if (schemaResourceFetchFromCache != null) {
            if (this._redownloadSet != null) {
                redownloadResource(schemaResourceFetchFromCache);
            }
            return schemaResourceFetchFromCache;
        }
        if (str2 == null) {
            StringBuffer stringBuffer = new StringBuffer("No cached schema for namespace '");
            stringBuffer.append(str);
            stringBuffer.append("', and no url specified");
            warning(stringBuffer.toString());
            return null;
        }
        SchemaResource schemaResourceCopyOrIdentifyDuplicateURL = copyOrIdentifyDuplicateURL(str2, str);
        Set set = this._redownloadSet;
        if (set != null) {
            set.add(schemaResourceCopyOrIdentifyDuplicateURL);
        }
        return schemaResourceCopyOrIdentifyDuplicateURL;
    }

    public final void process(String[] strArr, String[] strArr2, boolean z4, boolean z7, boolean z10) {
        if (z7) {
            this._redownloadSet = new HashSet();
        } else {
            this._redownloadSet = null;
        }
        if (strArr2.length > 0) {
            syncCacheWithLocalXsdFiles(strArr2, true);
        } else if (z4) {
            syncCacheWithLocalXsdFiles(getAllXSDFilenames(), false);
        }
        HashSet hashSet = new HashSet();
        for (String str : strArr) {
            SchemaResource schemaResource = (SchemaResource) lookupResource(null, str);
            if (schemaResource != null) {
                hashSet.add(schemaResource);
            }
        }
        for (int i10 = 0; i10 < strArr2.length; i10++) {
            SchemaResource schemaResource2 = (SchemaResource) this._resourceForFilename.get(strArr2);
            if (schemaResource2 != null) {
                hashSet.add(schemaResource2);
            }
        }
        SchemaResource[] schemaResourceArr = (SchemaResource[]) hashSet.toArray(new SchemaResource[0]);
        if (z7) {
            redownloadEntries(schemaResourceArr);
        }
        if (z10) {
            resolveImports(schemaResourceArr);
        }
        this._redownloadSet = null;
    }

    public final void processAll(boolean z4, boolean z7, boolean z10) {
        if (z7) {
            this._redownloadSet = new HashSet();
        } else {
            this._redownloadSet = null;
        }
        String[] allXSDFilenames = getAllXSDFilenames();
        if (z4) {
            syncCacheWithLocalXsdFiles(allXSDFilenames, false);
        }
        SchemaResource[] schemaResourceArr = (SchemaResource[]) this._resourceForFilename.values().toArray(new SchemaResource[0]);
        if (z7) {
            redownloadEntries(schemaResourceArr);
        }
        if (z10) {
            resolveImports(schemaResourceArr);
        }
        this._redownloadSet = null;
    }

    @Override // org.apache.xmlbeans.impl.tool.SchemaImportResolver
    public void reportActualNamespace(SchemaImportResolver.SchemaResource schemaResource, String str) {
        SchemaResource schemaResource2 = (SchemaResource) schemaResource;
        String namespace = schemaResource2.getNamespace();
        if (namespace != null && this._resourceForNamespace.get(namespace) == schemaResource2) {
            this._resourceForNamespace.remove(namespace);
        }
        if (!this._resourceForNamespace.containsKey(str)) {
            this._resourceForNamespace.put(str, schemaResource2);
        }
        schemaResource2.setNamespace(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0081 A[PHI: r5
      0x0081: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v5 java.lang.String), (r5v5 java.lang.String), (r5v5 java.lang.String) binds: [B:23:0x0080, B:33:0x0081, B:13:0x0037, B:15:0x0041] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void syncCacheWithLocalXsdFiles(String[] strArr, boolean z4) {
        String strShaDigestForFile;
        SchemaResource schemaResource;
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (String str : strArr) {
            SchemaResource schemaResource2 = (SchemaResource) this._resourceForFilename.get(str);
            if (schemaResource2 == null) {
                try {
                    strShaDigestForFile = shaDigestForFile(str);
                    try {
                        schemaResource = (SchemaResource) this._resourceForDigest.get(strShaDigestForFile);
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    strShaDigestForFile = null;
                }
                if (schemaResource != null) {
                    String filename = schemaResource.getFilename();
                    if (fileExists(filename)) {
                        DownloadedSchemaEntry downloadedSchemaEntryAddNewEntry = addNewEntry();
                        downloadedSchemaEntryAddNewEntry.setFilename(str);
                        StringBuffer stringBuffer = new StringBuffer("Caching information on new local file ");
                        stringBuffer.append(str);
                        warning(stringBuffer.toString());
                        if (strShaDigestForFile != null) {
                            downloadedSchemaEntryAddNewEntry.setSha1(strShaDigestForFile);
                        }
                        hashSet.add(updateResource(downloadedSchemaEntryAddNewEntry));
                    } else {
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("File ");
                        stringBuffer2.append(str);
                        stringBuffer2.append(" is a rename of ");
                        stringBuffer2.append(filename);
                        warning(stringBuffer2.toString());
                        schemaResource.setFilename(str);
                        hashSet.add(schemaResource);
                        if (this._resourceForFilename.get(filename) == schemaResource) {
                            this._resourceForFilename.remove(filename);
                        }
                        if (this._resourceForFilename.containsKey(str)) {
                            this._resourceForFilename.put(str, schemaResource);
                        }
                    }
                }
            } else if (fileExists(str)) {
                hashSet.add(schemaResource2);
            } else {
                hashSet2.add(schemaResource2);
            }
        }
        if (z4) {
            deleteResourcesInSet(hashSet2, true);
        } else {
            deleteResourcesInSet(hashSet, false);
        }
    }

    public abstract void warning(String str);

    public final void writeCache() throws IOException {
        writeInputStreamToFile(this._importsDoc.newInputStream(new XmlOptions().setSavePrettyPrint()), getIndexFilename());
    }

    public abstract void writeInputStreamToFile(InputStream inputStream, String str) throws IOException;
}

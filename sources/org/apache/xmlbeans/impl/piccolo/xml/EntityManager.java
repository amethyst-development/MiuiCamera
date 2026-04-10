package org.apache.xmlbeans.impl.piccolo.xml;

import Mf.f;
import java.io.CharArrayReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import org.apache.xmlbeans.impl.piccolo.util.RecursionException;
import org.xml.sax.EntityResolver;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes7.dex */
public class EntityManager {
    public static final int GENERAL = 0;
    public static final int PARAMETER = 1;
    private Map entitiesByURI;
    private Map[] entityMaps;
    private EntityResolver resolver;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public EntityManager() {
        this(null);
    }

    public static String resolveSystemID(String str, String str2) throws MalformedURLException {
        return (str != null ? new URL(new URL(str), str2) : new URL(str2)).toString();
    }

    public void clear() {
        this.entityMaps[0].clear();
        this.entityMaps[1].clear();
        this.entitiesByURI.clear();
    }

    public Entity getByID(Entity entity, String str, String str2) throws MalformedURLException {
        Entity entity2;
        String strResolveSystemID = resolveSystemID(entity.getSystemID(), str2);
        Entity entity3 = (Entity) this.entitiesByURI.get(strResolveSystemID);
        if (entity3 != null) {
            return entity3;
        }
        if (str != null && str.length() > 0 && (entity2 = (Entity) this.entitiesByURI.get(str)) != null) {
            return entity2;
        }
        Entry entry = new Entry(this, str, strResolveSystemID);
        if (str != null && str.length() > 0) {
            this.entitiesByURI.put(str, entry);
        }
        this.entitiesByURI.put(strResolveSystemID, entry);
        return entry;
    }

    public Entity getByName(String str, int i10) {
        return (Entry) this.entityMaps[i10].get(str);
    }

    public EntityResolver getResolver() {
        return this.resolver;
    }

    public boolean putExternal(Entity entity, String str, String str2, String str3, int i10) throws MalformedURLException {
        if (this.entityMaps[i10].get(str) != null) {
            return false;
        }
        String strResolveSystemID = resolveSystemID(entity.getSystemID(), str3);
        Entry entry = new Entry(this, str2, strResolveSystemID);
        this.entityMaps[i10].put(str, entry);
        if (str2 != null && str2.length() > 0) {
            this.entitiesByURI.put(str2, entry);
        }
        this.entitiesByURI.put(strResolveSystemID, entry);
        return true;
    }

    public boolean putInternal(String str, String str2, int i10) {
        if (this.entityMaps[i10].get(str) != null) {
            return false;
        }
        this.entityMaps[i10].put(str, new Entry(str2));
        return true;
    }

    public boolean putUnparsed(Entity entity, String str, String str2, String str3, String str4, int i10) throws MalformedURLException {
        if (this.entityMaps[i10].get(str) != null) {
            return false;
        }
        this.entityMaps[i10].put(str, new Entry(str2, str3, str4));
        return true;
    }

    public void setResolver(EntityResolver entityResolver) {
        this.resolver = entityResolver;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public EntityManager(EntityResolver entityResolver) {
        this.entityMaps = new HashMap[]{new HashMap(), new HashMap()};
        this.entitiesByURI = new HashMap();
        setResolver(entityResolver);
    }

    public final class Entry implements Entity {
        boolean isOpen;
        boolean isStandalone;
        String ndata;
        String pubID;
        XMLInputReader reader;
        String sysID;
        char[] value;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Entry(String str) {
            this.isOpen = false;
            this.reader = null;
            this.isStandalone = false;
            this.ndata = null;
            this.sysID = null;
            this.pubID = null;
            this.value = str.toCharArray();
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public char[] charArrayValue() {
            return this.value;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public void close() {
            this.isOpen = false;
            this.reader = null;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public String getDeclaredEncoding() {
            XMLInputReader xMLInputReader = this.reader;
            if (xMLInputReader != null) {
                return xMLInputReader.getXMLDeclaredEncoding();
            }
            return null;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public String getPublicID() {
            return this.pubID;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public Reader getReader() {
            return isInternal() ? new CharArrayReader(this.value) : this.reader;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public String getSystemID() {
            return this.sysID;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public String getXMLVersion() {
            XMLInputReader xMLInputReader = this.reader;
            if (xMLInputReader != null) {
                return xMLInputReader.getXMLVersion();
            }
            return null;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public boolean isInternal() {
            return this.sysID == null;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public boolean isOpen() {
            return this.isOpen;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public boolean isParsed() {
            return this.ndata == null;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public boolean isStandalone() {
            return this.isStandalone;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public boolean isStandaloneDeclared() {
            XMLInputReader xMLInputReader = this.reader;
            if (xMLInputReader != null) {
                return xMLInputReader.isXMLStandaloneDeclared();
            }
            return false;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public void open() throws RecursionException, SAXException, IOException {
            InputSource inputSourceResolveEntity;
            if (this.ndata != null) {
                throw new FatalParsingException(f.f(new StringBuffer("Cannot reference entity; unknown NDATA type '"), this.ndata, "'"));
            }
            if (this.isOpen) {
                throw new RecursionException();
            }
            if (!isInternal()) {
                if (EntityManager.this.resolver == null || (inputSourceResolveEntity = EntityManager.this.resolver.resolveEntity(this.pubID, this.sysID)) == null) {
                    this.reader = new XMLStreamReader(new URL(this.sysID).openStream(), true);
                } else {
                    Reader characterStream = inputSourceResolveEntity.getCharacterStream();
                    if (characterStream != null) {
                        this.reader = new XMLReaderReader(characterStream, true);
                    } else {
                        InputStream byteStream = inputSourceResolveEntity.getByteStream();
                        if (byteStream != null) {
                            this.reader = new XMLStreamReader(byteStream, inputSourceResolveEntity.getEncoding(), true);
                        } else {
                            this.reader = new XMLStreamReader(new URL(inputSourceResolveEntity.getSystemId()).openStream(), inputSourceResolveEntity.getEncoding(), true);
                        }
                    }
                }
                this.isStandalone = this.reader.isXMLStandalone();
            }
            this.isOpen = true;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public void setStandalone(boolean z4) {
            this.isStandalone = z4;
        }

        @Override // org.apache.xmlbeans.impl.piccolo.xml.Entity
        public String stringValue() {
            return new String(this.value);
        }

        public Entry(EntityManager entityManager, String str, String str2) {
            this(str, str2, null);
        }

        public Entry(String str, String str2, String str3) {
            this.isOpen = false;
            this.reader = null;
            this.isStandalone = false;
            this.pubID = str;
            this.sysID = str2;
            this.ndata = str3;
        }
    }
}

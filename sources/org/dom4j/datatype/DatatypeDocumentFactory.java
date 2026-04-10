package org.dom4j.datatype;

import A.W;
import java.io.PrintStream;
import org.apache.poi.openxml4j.opc.internal.PackagePropertiesPart;
import org.dom4j.Attribute;
import org.dom4j.Document;
import org.dom4j.DocumentFactory;
import org.dom4j.Element;
import org.dom4j.Namespace;
import org.dom4j.QName;
import org.dom4j.io.SAXReader;
import org.xml.sax.EntityResolver;

/* JADX INFO: loaded from: classes7.dex */
public class DatatypeDocumentFactory extends DocumentFactory {
    private static final boolean DO_INTERN_QNAME = false;
    private static final Namespace XSI_NAMESPACE;
    private static final QName XSI_NO_SCHEMA_LOCATION;
    private static final QName XSI_SCHEMA_LOCATION;
    protected static transient DatatypeDocumentFactory singleton = new DatatypeDocumentFactory();
    private SAXReader xmlSchemaReader = new SAXReader();
    private boolean autoLoadSchema = true;
    private SchemaParser schemaBuilder = new SchemaParser(this);

    static {
        Namespace namespace = Namespace.get("xsi", PackagePropertiesPart.NAMESPACE_XSI_URI);
        XSI_NAMESPACE = namespace;
        XSI_SCHEMA_LOCATION = QName.get("schemaLocation", namespace);
        XSI_NO_SCHEMA_LOCATION = QName.get("noNamespaceSchemaLocation", namespace);
    }

    public static DocumentFactory getInstance() {
        return singleton;
    }

    @Override // org.dom4j.DocumentFactory
    public Attribute createAttribute(Element element, QName qName, String str) {
        if (this.autoLoadSchema && qName.equals(XSI_NO_SCHEMA_LOCATION)) {
            loadSchema(element != null ? element.getDocument() : null, str);
        } else if (this.autoLoadSchema && qName.equals(XSI_SCHEMA_LOCATION)) {
            loadSchema(element != null ? element.getDocument() : null, str.substring(str.indexOf(32) + 1), element.getNamespaceForURI(str.substring(0, str.indexOf(32))));
        }
        return super.createAttribute(element, qName, str);
    }

    public DatatypeElementFactory getElementFactory(QName qName) {
        DocumentFactory documentFactory = qName.getDocumentFactory();
        if (documentFactory instanceof DatatypeElementFactory) {
            return (DatatypeElementFactory) documentFactory;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void loadSchema(Document document) {
        this.schemaBuilder.build(document);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void loadSchema(Document document, Namespace namespace) {
        this.schemaBuilder.build(document, namespace);
    }

    public void loadSchema(Document document, String str) {
        try {
            EntityResolver entityResolver = document.getEntityResolver();
            if (entityResolver == null) {
                StringBuffer stringBuffer = new StringBuffer("No EntityResolver available for resolving URI: ");
                stringBuffer.append(str);
                throw new InvalidSchemaException(stringBuffer.toString());
            }
            loadSchema(this.xmlSchemaReader.read(entityResolver.resolveEntity(null, str)));
        } catch (Exception e) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer2 = new StringBuffer("Failed to load schema: ");
            stringBuffer2.append(str);
            printStream.println(stringBuffer2.toString());
            StringBuffer stringBuffer3 = new StringBuffer("Caught: ");
            stringBuffer3.append(e);
            printStream.println(stringBuffer3.toString());
            e.printStackTrace();
            throw new InvalidSchemaException(W.f("Failed to load schema: ", str));
        }
    }

    public void loadSchema(Document document, String str, Namespace namespace) {
        try {
            EntityResolver entityResolver = document.getEntityResolver();
            if (entityResolver == null) {
                StringBuffer stringBuffer = new StringBuffer("No EntityResolver available for resolving URI: ");
                stringBuffer.append(str);
                throw new InvalidSchemaException(stringBuffer.toString());
            }
            loadSchema(this.xmlSchemaReader.read(entityResolver.resolveEntity(null, str)), namespace);
        } catch (Exception e) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer2 = new StringBuffer("Failed to load schema: ");
            stringBuffer2.append(str);
            printStream.println(stringBuffer2.toString());
            StringBuffer stringBuffer3 = new StringBuffer("Caught: ");
            stringBuffer3.append(e);
            printStream.println(stringBuffer3.toString());
            e.printStackTrace();
            throw new InvalidSchemaException(W.f("Failed to load schema: ", str));
        }
    }
}

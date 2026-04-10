package org.apache.poi.xssf.eventusermodel;

import com.xiaomi.onetrack.h.b.a;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.xssf.usermodel.XSSFRelation;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;

/* JADX INFO: loaded from: classes7.dex */
public class ReadOnlySharedStringsTable extends DefaultHandler {
    private StringBuffer characters;
    private int count;
    private List<String> strings;
    private boolean tIsOpen;
    private int uniqueCount;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ReadOnlySharedStringsTable(OPCPackage oPCPackage) throws SAXException, IOException {
        ArrayList<PackagePart> partsByContentType = oPCPackage.getPartsByContentType(XSSFRelation.SHARED_STRINGS.getContentType());
        if (partsByContentType.size() > 0) {
            readFrom(partsByContentType.get(0).getInputStream());
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void characters(char[] cArr, int i10, int i11) throws SAXException {
        if (this.tIsOpen) {
            this.characters.append(cArr, i10, i11);
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void endElement(String str, String str2, String str3) throws SAXException {
        if ("si".equals(str3)) {
            this.strings.add(this.characters.toString());
        } else if ("t".equals(str3)) {
            this.tIsOpen = false;
        }
    }

    public int getCount() {
        return this.count;
    }

    public String getEntryAt(int i10) {
        return this.strings.get(i10);
    }

    public List<String> getItems() {
        return this.strings;
    }

    public int getUniqueCount() {
        return this.uniqueCount;
    }

    public void readFrom(InputStream inputStream) throws SAXException, IOException {
        InputSource inputSource = new InputSource(inputStream);
        try {
            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
            xMLReader.setContentHandler(this);
            xMLReader.parse(inputSource);
        } catch (ParserConfigurationException e) {
            throw new RuntimeException("SAX parser appears to be broken - " + e.getMessage());
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        if (!"sst".equals(str3)) {
            if ("si".equals(str3)) {
                this.characters.setLength(0);
                return;
            } else {
                if ("t".equals(str3)) {
                    this.tIsOpen = true;
                    return;
                }
                return;
            }
        }
        String value = attributes.getValue(a.f20280h);
        if (value != null) {
            this.count = Integer.parseInt(value);
        }
        String value2 = attributes.getValue("uniqueCount");
        if (value2 != null) {
            this.uniqueCount = Integer.parseInt(value2);
        }
        this.strings = new ArrayList(this.uniqueCount);
        this.characters = new StringBuffer();
    }

    public ReadOnlySharedStringsTable(PackagePart packagePart, PackageRelationship packageRelationship) throws SAXException, IOException {
        readFrom(packagePart.getInputStream());
    }
}

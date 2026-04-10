package org.apache.poi.xwpf.model;

import Cj.c;
import Cj.e;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Iterator;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackageNamespaces;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFFactory;
import org.apache.poi.xwpf.usermodel.XWPFFooter;
import org.apache.poi.xwpf.usermodel.XWPFHeader;
import org.apache.poi.xwpf.usermodel.XWPFHeaderFooter;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRelation;
import org.apache.xmlbeans.XmlBeans;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHdrFtr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHdrFtrRef;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTP;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.FtrDocument;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.HdrDocument;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHdrFtr;

/* JADX INFO: loaded from: classes7.dex */
public class XWPFHeaderFooterPolicy {
    public static final STHdrFtr.Enum DEFAULT = STHdrFtr.DEFAULT;
    public static final STHdrFtr.Enum EVEN = STHdrFtr.EVEN;
    public static final STHdrFtr.Enum FIRST = STHdrFtr.FIRST;
    private XWPFFooter defaultFooter;
    private XWPFHeader defaultHeader;
    private XWPFDocument doc;
    private XWPFFooter evenPageFooter;
    private XWPFHeader evenPageHeader;
    private XWPFFooter firstPageFooter;
    private XWPFHeader firstPageHeader;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XWPFHeaderFooterPolicy(XWPFDocument xWPFDocument) throws XmlException, IOException {
        this(xWPFDocument, xWPFDocument.getDocument().getBody().getSectPr());
    }

    private void assignFooter(XWPFFooter xWPFFooter, STHdrFtr.Enum r32) {
        if (r32 == STHdrFtr.FIRST) {
            this.firstPageFooter = xWPFFooter;
        } else if (r32 == STHdrFtr.EVEN) {
            this.evenPageFooter = xWPFFooter;
        } else {
            this.defaultFooter = xWPFFooter;
        }
    }

    private void assignHeader(XWPFHeader xWPFHeader, STHdrFtr.Enum r32) {
        if (r32 == STHdrFtr.FIRST) {
            this.firstPageHeader = xWPFHeader;
        } else if (r32 == STHdrFtr.EVEN) {
            this.evenPageHeader = xWPFHeader;
        } else {
            this.defaultHeader = xWPFHeader;
        }
    }

    private CTHdrFtr buildFtr(STHdrFtr.Enum r12, String str, XWPFHeaderFooter xWPFHeaderFooter, XWPFParagraph[] xWPFParagraphArr) {
        CTHdrFtr cTHdrFtrBuildHdrFtr = buildHdrFtr(str, xWPFParagraphArr, xWPFHeaderFooter);
        setFooterReference(r12, xWPFHeaderFooter);
        return cTHdrFtrBuildHdrFtr;
    }

    private CTHdrFtr buildHdr(STHdrFtr.Enum r12, String str, XWPFHeaderFooter xWPFHeaderFooter, XWPFParagraph[] xWPFParagraphArr) {
        CTHdrFtr cTHdrFtrBuildHdrFtr = buildHdrFtr(str, xWPFParagraphArr, xWPFHeaderFooter);
        setHeaderReference(r12, xWPFHeaderFooter);
        return cTHdrFtrBuildHdrFtr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private CTHdrFtr buildHdrFtr(String str, XWPFParagraph[] xWPFParagraphArr) {
        CTHdrFtr cTHdrFtrNewInstance = CTHdrFtr.Factory.newInstance();
        if (xWPFParagraphArr != null) {
            for (int i10 = 0; i10 < xWPFParagraphArr.length; i10++) {
                cTHdrFtrNewInstance.addNewP();
                cTHdrFtrNewInstance.setPArray(i10, xWPFParagraphArr[i10].getCTP());
            }
        } else {
            CTP ctpAddNewP = cTHdrFtrNewInstance.addNewP();
            byte[] rsidR = this.doc.getDocument().getBody().getPArray(0).getRsidR();
            byte[] rsidRDefault = this.doc.getDocument().getBody().getPArray(0).getRsidRDefault();
            ctpAddNewP.setRsidP(rsidR);
            ctpAddNewP.setRsidRDefault(rsidRDefault);
            ctpAddNewP.addNewPPr().addNewPStyle().setVal(str);
        }
        return cTHdrFtrNewInstance;
    }

    private XmlOptions commit(XWPFHeaderFooter xWPFHeaderFooter) {
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        HashMap map = new HashMap();
        map.put("http://schemas.openxmlformats.org/officeDocument/2006/math", "m");
        map.put("urn:schemas-microsoft-com:office:office", "o");
        map.put("http://schemas.openxmlformats.org/officeDocument/2006/relationships", "r");
        map.put("urn:schemas-microsoft-com:vml", "v");
        map.put(PackageNamespaces.MARKUP_COMPATIBILITY, "ve");
        map.put("http://schemas.openxmlformats.org/wordprocessingml/2006/main", "w");
        map.put("urn:schemas-microsoft-com:office:word", "w10");
        map.put("http://schemas.microsoft.com/office/word/2006/wordml", "wne");
        map.put("http://schemas.openxmlformats.org/drawingml/2006/wordprocessingDrawing", "wp");
        xmlOptions.setSaveSuggestedPrefixes(map);
        return xmlOptions;
    }

    private int getRelationIndex(XWPFRelation xWPFRelation) {
        Iterator<POIXMLDocumentPart> it = this.doc.getRelations().iterator();
        int i10 = 1;
        while (it.hasNext()) {
            if (it.next().getPackageRelationship().getRelationshipType().equals(xWPFRelation.getRelation())) {
                i10++;
            }
        }
        return i10;
    }

    private XWPFParagraph getWatermarkParagraph(String str, int i10) {
        CTP ctpNewInstance = CTP.Factory.newInstance();
        byte[] rsidR = this.doc.getDocument().getBody().getPArray(0).getRsidR();
        byte[] rsidRDefault = this.doc.getDocument().getBody().getPArray(0).getRsidRDefault();
        ctpNewInstance.setRsidP(rsidR);
        ctpNewInstance.setRsidRDefault(rsidRDefault);
        ctpNewInstance.addNewPPr().addNewPStyle().setVal("Header");
        CTR ctrAddNewR = ctpNewInstance.addNewR();
        ctrAddNewR.addNewRPr().addNewNoProof();
        ctrAddNewR.addNewPict();
        e eVarI = ((c) XmlBeans.getContextTypeLoader().newInstance(c.f1829C, null)).i();
        eVarI.setId("_x0000_t136");
        eVarI.f();
        eVarI.a();
        eVarI.k();
        eVarI.l();
        eVarI.d();
        throw null;
    }

    private void setFooterReference(STHdrFtr.Enum r12, XWPFHeaderFooter xWPFHeaderFooter) {
        CTHdrFtrRef cTHdrFtrRefAddNewFooterReference = this.doc.getDocument().getBody().getSectPr().addNewFooterReference();
        cTHdrFtrRefAddNewFooterReference.setType(r12);
        cTHdrFtrRefAddNewFooterReference.setId(xWPFHeaderFooter.getPackageRelationship().getId());
    }

    private void setHeaderReference(STHdrFtr.Enum r12, XWPFHeaderFooter xWPFHeaderFooter) {
        CTHdrFtrRef cTHdrFtrRefAddNewHeaderReference = this.doc.getDocument().getBody().getSectPr().addNewHeaderReference();
        cTHdrFtrRefAddNewHeaderReference.setType(r12);
        cTHdrFtrRefAddNewHeaderReference.setId(xWPFHeaderFooter.getPackageRelationship().getId());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XWPFFooter createFooter(STHdrFtr.Enum r22) throws IOException {
        return createFooter(r22, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XWPFHeader createHeader(STHdrFtr.Enum r22) throws IOException {
        return createHeader(r22, null);
    }

    public void createWatermark(String str) {
        XWPFParagraph[] xWPFParagraphArr = new XWPFParagraph[1];
        try {
            xWPFParagraphArr[0] = getWatermarkParagraph(str, 1);
            createHeader(DEFAULT, xWPFParagraphArr);
            xWPFParagraphArr[0] = getWatermarkParagraph(str, 2);
            createHeader(FIRST, xWPFParagraphArr);
            xWPFParagraphArr[0] = getWatermarkParagraph(str, 3);
            createHeader(EVEN, xWPFParagraphArr);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public XWPFFooter getDefaultFooter() {
        return this.defaultFooter;
    }

    public XWPFHeader getDefaultHeader() {
        return this.defaultHeader;
    }

    public XWPFFooter getEvenPageFooter() {
        return this.evenPageFooter;
    }

    public XWPFHeader getEvenPageHeader() {
        return this.evenPageHeader;
    }

    public XWPFFooter getFirstPageFooter() {
        return this.firstPageFooter;
    }

    public XWPFHeader getFirstPageHeader() {
        return this.firstPageHeader;
    }

    public XWPFFooter getFooter(int i10) {
        XWPFFooter xWPFFooter;
        XWPFFooter xWPFFooter2;
        return (i10 != 1 || (xWPFFooter2 = this.firstPageFooter) == null) ? (i10 % 2 != 0 || (xWPFFooter = this.evenPageFooter) == null) ? this.defaultFooter : xWPFFooter : xWPFFooter2;
    }

    public XWPFHeader getHeader(int i10) {
        XWPFHeader xWPFHeader;
        XWPFHeader xWPFHeader2;
        return (i10 != 1 || (xWPFHeader2 = this.firstPageHeader) == null) ? (i10 % 2 != 0 || (xWPFHeader = this.evenPageHeader) == null) ? this.defaultHeader : xWPFHeader : xWPFHeader2;
    }

    public XWPFFooter getOddPageFooter() {
        return this.defaultFooter;
    }

    public XWPFHeader getOddPageHeader() {
        return this.defaultHeader;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XWPFHeaderFooterPolicy(XWPFDocument xWPFDocument, CTSectPr cTSectPr) throws XmlException, IOException {
        this.doc = xWPFDocument;
        int i10 = 0;
        while (true) {
            XWPFHeader xWPFHeader = null;
            if (i10 >= cTSectPr.sizeOfHeaderReferenceArray()) {
                break;
            }
            CTHdrFtrRef headerReferenceArray = cTSectPr.getHeaderReferenceArray(i10);
            POIXMLDocumentPart relationById = xWPFDocument.getRelationById(headerReferenceArray.getId());
            if (relationById != null && (relationById instanceof XWPFHeader)) {
                xWPFHeader = (XWPFHeader) relationById;
            }
            assignHeader(xWPFHeader, headerReferenceArray.getType());
            i10++;
        }
        for (int i11 = 0; i11 < cTSectPr.sizeOfFooterReferenceArray(); i11++) {
            CTHdrFtrRef footerReferenceArray = cTSectPr.getFooterReferenceArray(i11);
            POIXMLDocumentPart relationById2 = xWPFDocument.getRelationById(footerReferenceArray.getId());
            assignFooter((relationById2 == null || !(relationById2 instanceof XWPFFooter)) ? null : (XWPFFooter) relationById2, footerReferenceArray.getType());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XWPFFooter createFooter(STHdrFtr.Enum r62, XWPFParagraph[] xWPFParagraphArr) throws IOException {
        XWPFRelation xWPFRelation = XWPFRelation.FOOTER;
        int relationIndex = getRelationIndex(xWPFRelation);
        FtrDocument ftrDocumentNewInstance = FtrDocument.Factory.newInstance();
        XWPFFooter xWPFFooter = (XWPFFooter) this.doc.createRelationship(xWPFRelation, XWPFFactory.getInstance(), relationIndex);
        CTHdrFtr cTHdrFtrBuildFtr = buildFtr(r62, "Footer", xWPFFooter, xWPFParagraphArr);
        xWPFFooter.setHeaderFooter(cTHdrFtrBuildFtr);
        OutputStream outputStream = xWPFFooter.getPackagePart().getOutputStream();
        ftrDocumentNewInstance.setFtr(cTHdrFtrBuildFtr);
        XmlOptions xmlOptionsCommit = commit(xWPFFooter);
        assignFooter(xWPFFooter, r62);
        ftrDocumentNewInstance.save(outputStream, xmlOptionsCommit);
        outputStream.close();
        return xWPFFooter;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XWPFHeader createHeader(STHdrFtr.Enum r62, XWPFParagraph[] xWPFParagraphArr) throws IOException {
        XWPFRelation xWPFRelation = XWPFRelation.HEADER;
        int relationIndex = getRelationIndex(xWPFRelation);
        HdrDocument hdrDocumentNewInstance = HdrDocument.Factory.newInstance();
        XWPFHeader xWPFHeader = (XWPFHeader) this.doc.createRelationship(xWPFRelation, XWPFFactory.getInstance(), relationIndex);
        CTHdrFtr cTHdrFtrBuildHdr = buildHdr(r62, "Header", xWPFHeader, xWPFParagraphArr);
        xWPFHeader.setHeaderFooter(cTHdrFtrBuildHdr);
        OutputStream outputStream = xWPFHeader.getPackagePart().getOutputStream();
        hdrDocumentNewInstance.setHdr(cTHdrFtrBuildHdr);
        XmlOptions xmlOptionsCommit = commit(xWPFHeader);
        assignHeader(xWPFHeader, r62);
        hdrDocumentNewInstance.save(outputStream, xmlOptionsCommit);
        outputStream.close();
        return xWPFHeader;
    }

    private CTHdrFtr buildHdrFtr(String str, XWPFParagraph[] xWPFParagraphArr, XWPFHeaderFooter xWPFHeaderFooter) {
        CTHdrFtr cTHdrFtr_getHdrFtr = xWPFHeaderFooter._getHdrFtr();
        if (xWPFParagraphArr != null) {
            for (int i10 = 0; i10 < xWPFParagraphArr.length; i10++) {
                cTHdrFtr_getHdrFtr.addNewP();
                cTHdrFtr_getHdrFtr.setPArray(i10, xWPFParagraphArr[i10].getCTP());
            }
        } else {
            CTP ctpAddNewP = cTHdrFtr_getHdrFtr.addNewP();
            byte[] rsidR = this.doc.getDocument().getBody().getPArray(0).getRsidR();
            byte[] rsidRDefault = this.doc.getDocument().getBody().getPArray(0).getRsidRDefault();
            ctpAddNewP.setRsidP(rsidR);
            ctpAddNewP.setRsidRDefault(rsidRDefault);
            ctpAddNewP.addNewPPr().addNewPStyle().setVal(str);
        }
        return cTHdrFtr_getHdrFtr;
    }
}

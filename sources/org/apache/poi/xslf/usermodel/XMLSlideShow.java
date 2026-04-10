package org.apache.poi.xslf.usermodel;

import java.awt.Dimension;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.apache.poi.POIXMLDocument;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.POIXMLException;
import org.apache.poi.POIXMLRelation;
import org.apache.poi.openxml4j.exceptions.OpenXML4JException;
import org.apache.poi.openxml4j.opc.OPCPackage;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.TargetMode;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.Internal;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.apache.poi.util.PackageHelper;
import org.apache.poi.util.Units;
import org.apache.poi.xslf.XSLFSlideShow;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlObject;
import org.apache.xmlbeans.XmlOptions;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraphProperties;
import org.openxmlformats.schemas.officeDocument.x2006.relationships.STRelationshipId;
import org.openxmlformats.schemas.presentationml.x2006.main.CTPresentation;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdList;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideIdListEntry;
import org.openxmlformats.schemas.presentationml.x2006.main.CTSlideSize;
import org.openxmlformats.schemas.presentationml.x2006.main.PresentationDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XMLSlideShow extends POIXMLDocument {
    private static POILogger _logger = POILogFactory.getLogger(XMLSlideShow.class);
    private XSLFCommentAuthors _commentAuthors;
    private Map<String, XSLFSlideMaster> _masters;
    private XSLFNotesMaster _notesMaster;
    private List<XSLFPictureData> _pictures;
    private CTPresentation _presentation;
    private List<XSLFSlide> _slides;
    private XSLFTableStyles _tableStyles;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XMLSlideShow() {
        this(empty());
    }

    public static final OPCPackage empty() {
        InputStream resourceAsStream = XMLSlideShow.class.getResourceAsStream("empty.pptx");
        if (resourceAsStream == null) {
            throw new RuntimeException("Missing resource 'empty.pptx'");
        }
        try {
            return OPCPackage.open(resourceAsStream);
        } catch (Exception e) {
            throw new POIXMLException(e);
        }
    }

    @Deprecated
    public XSLFSlideShow _getXSLFSlideShow() throws XmlException, OpenXML4JException, IOException {
        return new XSLFSlideShow(getPackage());
    }

    public int addPicture(byte[] bArr, int i10) {
        XSLFPictureData xSLFPictureDataFindPictureData = findPictureData(bArr);
        POIXMLRelation[] pOIXMLRelationArr = XSLFPictureData.RELATIONS;
        POIXMLRelation pOIXMLRelation = pOIXMLRelationArr[i10];
        if (xSLFPictureDataFindPictureData != null) {
            return this._pictures.indexOf(xSLFPictureDataFindPictureData);
        }
        XSLFPictureData xSLFPictureData = (XSLFPictureData) createRelationship(pOIXMLRelationArr[i10], XSLFFactory.getInstance(), this._pictures.size() + 1, true);
        this._pictures.add(xSLFPictureData);
        try {
            OutputStream outputStream = xSLFPictureData.getPackagePart().getOutputStream();
            outputStream.write(bArr);
            outputStream.close();
            return this._pictures.size() - 1;
        } catch (IOException e) {
            throw new POIXMLException(e);
        }
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        XmlOptions xmlOptions = new XmlOptions(POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
        HashMap map = new HashMap();
        map.put(STRelationshipId.type.getName().getNamespaceURI(), "r");
        xmlOptions.setSaveSuggestedPrefixes(map);
        OutputStream outputStream = getPackagePart().getOutputStream();
        this._presentation.save(outputStream, xmlOptions);
        outputStream.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSLFSlide createSlide(XSLFSlideLayout xSLFSlideLayout) {
        CTSlideIdList sldIdLst;
        int iMax = 256;
        int i10 = 1;
        if (this._presentation.isSetSldIdLst()) {
            sldIdLst = this._presentation.getSldIdLst();
            Iterator<CTSlideIdListEntry> it = sldIdLst.getSldIdList().iterator();
            while (it.hasNext()) {
                iMax = (int) Math.max(it.next().getId() + 1, iMax);
                i10++;
            }
        } else {
            sldIdLst = this._presentation.addNewSldIdLst();
        }
        XSLFSlide xSLFSlide = (XSLFSlide) createRelationship(XSLFRelation.SLIDE, XSLFFactory.getInstance(), i10);
        CTSlideIdListEntry cTSlideIdListEntryAddNewSldId = sldIdLst.addNewSldId();
        cTSlideIdListEntryAddNewSldId.setId(iMax);
        cTSlideIdListEntryAddNewSldId.setId2(xSLFSlide.getPackageRelationship().getId());
        xSLFSlideLayout.copyLayout(xSLFSlide);
        xSLFSlide.addRelation(xSLFSlideLayout.getPackageRelationship().getId(), xSLFSlideLayout);
        xSLFSlide.getPackagePart().addRelationship(xSLFSlideLayout.getPackagePart().getPartName(), TargetMode.INTERNAL, xSLFSlideLayout.getPackageRelationship().getRelationshipType());
        this._slides.add(xSLFSlide);
        return xSLFSlide;
    }

    public XSLFPictureData findPictureData(byte[] bArr) {
        long jCalculateChecksum = IOUtils.calculateChecksum(bArr);
        for (XSLFPictureData xSLFPictureData : getAllPictures()) {
            if (xSLFPictureData.getChecksum() == jCalculateChecksum) {
                return xSLFPictureData;
            }
        }
        return null;
    }

    @Override // org.apache.poi.POIXMLDocument
    public List<PackagePart> getAllEmbedds() throws OpenXML4JException {
        return Collections.unmodifiableList(getPackage().getPartsByName(Pattern.compile("/ppt/embeddings/.*?")));
    }

    public List<XSLFPictureData> getAllPictures() {
        if (this._pictures == null) {
            List<PackagePart> partsByName = getPackage().getPartsByName(Pattern.compile("/ppt/media/.*?"));
            this._pictures = new ArrayList(partsByName.size());
            Iterator<PackagePart> it = partsByName.iterator();
            while (it.hasNext()) {
                this._pictures.add(new XSLFPictureData(it.next(), null));
            }
        }
        return Collections.unmodifiableList(this._pictures);
    }

    @Internal
    public CTPresentation getCTPresentation() {
        return this._presentation;
    }

    public XSLFCommentAuthors getCommentAuthors() {
        return this._commentAuthors;
    }

    public CTTextParagraphProperties getDefaultParagraphStyle(int i10) {
        XmlObject[] xmlObjectArrSelectPath = this._presentation.selectPath("declare namespace p='http://schemas.openxmlformats.org/presentationml/2006/main' declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' .//p:defaultTextStyle/a:lvl" + (i10 + 1) + "pPr");
        if (xmlObjectArrSelectPath.length == 1) {
            return (CTTextParagraphProperties) xmlObjectArrSelectPath[0];
        }
        return null;
    }

    public XSLFNotesMaster getNotesMaster() {
        return this._notesMaster;
    }

    public Dimension getPageSize() {
        CTSlideSize sldSz = this._presentation.getSldSz();
        return new Dimension((int) Units.toPoints(sldSz.getCx()), (int) Units.toPoints(sldSz.getCy()));
    }

    public XSLFSlideMaster[] getSlideMasters() {
        return (XSLFSlideMaster[]) this._masters.values().toArray(new XSLFSlideMaster[this._masters.size()]);
    }

    public XSLFSlide[] getSlides() {
        List<XSLFSlide> list = this._slides;
        return (XSLFSlide[]) list.toArray(new XSLFSlide[list.size()]);
    }

    public XSLFTableStyles getTableStyles() {
        return this._tableStyles;
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void onDocumentRead() throws IOException {
        try {
            this._presentation = PresentationDocument.Factory.parse(getCorePart().getInputStream()).getPresentation();
            HashMap map = new HashMap();
            this._masters = new HashMap();
            for (POIXMLDocumentPart pOIXMLDocumentPart : getRelations()) {
                if (pOIXMLDocumentPart instanceof XSLFSlide) {
                    map.put(pOIXMLDocumentPart.getPackageRelationship().getId(), (XSLFSlide) pOIXMLDocumentPart);
                } else if (pOIXMLDocumentPart instanceof XSLFSlideMaster) {
                    this._masters.put(pOIXMLDocumentPart.getPackageRelationship().getId(), (XSLFSlideMaster) pOIXMLDocumentPart);
                } else if (pOIXMLDocumentPart instanceof XSLFTableStyles) {
                    this._tableStyles = (XSLFTableStyles) pOIXMLDocumentPart;
                } else if (pOIXMLDocumentPart instanceof XSLFNotesMaster) {
                    this._notesMaster = (XSLFNotesMaster) pOIXMLDocumentPart;
                } else if (pOIXMLDocumentPart instanceof XSLFCommentAuthors) {
                    this._commentAuthors = (XSLFCommentAuthors) pOIXMLDocumentPart;
                }
            }
            this._slides = new ArrayList();
            if (this._presentation.isSetSldIdLst()) {
                for (CTSlideIdListEntry cTSlideIdListEntry : this._presentation.getSldIdLst().getSldIdList()) {
                    XSLFSlide xSLFSlide = (XSLFSlide) map.get(cTSlideIdListEntry.getId2());
                    if (xSLFSlide == null) {
                        _logger.log(5, "Slide with r:id " + cTSlideIdListEntry.getId() + " was defined, but didn't exist in package, skipping");
                    } else {
                        this._slides.add(xSLFSlide);
                    }
                }
            }
        } catch (XmlException e) {
            throw new POIXMLException(e);
        }
    }

    public XSLFSlide removeSlide(int i10) {
        XSLFSlide xSLFSlideRemove = this._slides.remove(i10);
        removeRelation(xSLFSlideRemove);
        this._presentation.getSldIdLst().getSldIdList().remove(i10);
        return xSLFSlideRemove;
    }

    public void setPageSize(Dimension dimension) {
        CTSlideSize cTSlideSizeNewInstance = CTSlideSize.Factory.newInstance();
        cTSlideSizeNewInstance.setCx(Units.toEMU(dimension.getWidth()));
        cTSlideSizeNewInstance.setCy(Units.toEMU(dimension.getHeight()));
        this._presentation.setSldSz(cTSlideSizeNewInstance);
    }

    public void setSlideOrder(XSLFSlide xSLFSlide, int i10) {
        int iIndexOf = this._slides.indexOf(xSLFSlide);
        if (iIndexOf == -1) {
            throw new IllegalArgumentException("Slide not found");
        }
        List<XSLFSlide> list = this._slides;
        list.add(i10, list.remove(iIndexOf));
        List<CTSlideIdListEntry> sldIdList = this._presentation.getSldIdLst().getSldIdList();
        CTSlideIdListEntry cTSlideIdListEntry = sldIdList.get(iIndexOf);
        sldIdList.add(i10, cTSlideIdListEntry);
        sldIdList.remove(cTSlideIdListEntry);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XMLSlideShow(OPCPackage oPCPackage) {
        super(oPCPackage);
        try {
            if (getCorePart().getContentType().equals(XSLFRelation.THEME_MANAGER.getContentType())) {
                rebase(getPackage());
            }
            load(XSLFFactory.getInstance());
        } catch (Exception e) {
            throw new POIXMLException(e);
        }
    }

    public XMLSlideShow(InputStream inputStream) throws IOException {
        this(PackageHelper.open(inputStream));
    }

    public XSLFSlide createSlide() {
        XSLFSlideLayout layout = this._masters.get(this._presentation.getSldMasterIdLst().getSldMasterIdArray(0).getId2()).getLayout(SlideLayout.BLANK);
        if (layout != null) {
            return createSlide(layout);
        }
        throw new IllegalArgumentException("Blank layout was not found");
    }
}

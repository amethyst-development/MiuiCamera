package org.apache.poi.hwpf.converter;

import A.N2;
import A.P;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.apache.poi.hpsf.SummaryInformation;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.HWPFDocumentCore;
import org.apache.poi.hwpf.converter.FontReplacer;
import org.apache.poi.hwpf.usermodel.Bookmark;
import org.apache.poi.hwpf.usermodel.CharacterRun;
import org.apache.poi.hwpf.usermodel.OfficeDrawing;
import org.apache.poi.hwpf.usermodel.Paragraph;
import org.apache.poi.hwpf.usermodel.Picture;
import org.apache.poi.hwpf.usermodel.Range;
import org.apache.poi.hwpf.usermodel.Section;
import org.apache.poi.hwpf.usermodel.Table;
import org.apache.poi.hwpf.usermodel.TableCell;
import org.apache.poi.hwpf.usermodel.TableRow;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* JADX INFO: loaded from: classes7.dex */
public class WordToFoConverter extends AbstractWordConverter {
    private static final POILogger logger = POILogFactory.getLogger(WordToFoConverter.class);
    protected final FoDocumentFacade foDocumentFacade;
    private List<Element> endnotes = new ArrayList(0);
    private AtomicInteger internalLinkCounter = new AtomicInteger(0);
    private boolean outputCharactersLanguage = false;
    private Set<String> usedIds = new LinkedHashSet();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WordToFoConverter(Document document) {
        this.foDocumentFacade = new FoDocumentFacade(document);
    }

    public static void main(String[] strArr) {
        if (strArr.length < 2) {
            System.err.println("Usage: WordToFoConverter <inputFile.doc> <saveTo.fo>");
            return;
        }
        PrintStream printStream = System.out;
        printStream.println("Converting " + strArr[0]);
        printStream.println("Saving output to " + strArr[1]);
        try {
            Document documentProcess = process(new File(strArr[0]));
            FileWriter fileWriter = new FileWriter(strArr[1]);
            DOMSource dOMSource = new DOMSource(documentProcess);
            StreamResult streamResult = new StreamResult(fileWriter);
            Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
            transformerNewTransformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformerNewTransformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformerNewTransformer.transform(dOMSource, streamResult);
            fileWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Document process(File file) throws Exception {
        HWPFDocumentCore hWPFDocumentCoreLoadDoc = AbstractWordUtils.loadDoc(file);
        WordToFoConverter wordToFoConverter = new WordToFoConverter(DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument());
        wordToFoConverter.processDocument(hWPFDocumentCoreLoadDoc);
        return wordToFoConverter.getDocument();
    }

    public Element createNoteInline(String str) {
        Element elementCreateInline = this.foDocumentFacade.createInline();
        elementCreateInline.setTextContent(str);
        elementCreateInline.setAttribute("baseline-shift", "super");
        elementCreateInline.setAttribute("font-size", "smaller");
        return elementCreateInline;
    }

    public String createPageMaster(Section section, String str, int i10) {
        float marginRight = section.getMarginRight() / 1440.0f;
        float marginTop = section.getMarginTop() / 1440.0f;
        float marginBottom = section.getMarginBottom() / 1440.0f;
        String strC = P.c(i10, str, "-page");
        Element elementAddSimplePageMaster = this.foDocumentFacade.addSimplePageMaster(strC);
        elementAddSimplePageMaster.setAttribute("page-height", (section.getPageHeight() / 1440.0f) + "in");
        elementAddSimplePageMaster.setAttribute("page-width", (section.getPageWidth() / 1440.0f) + "in");
        Element elementAddRegionBody = this.foDocumentFacade.addRegionBody(elementAddSimplePageMaster);
        elementAddRegionBody.setAttribute("margin", marginTop + "in " + marginRight + "in " + marginBottom + "in " + (section.getMarginLeft() / 1440.0f) + "in");
        if (section.getNumColumns() > 1) {
            elementAddRegionBody.setAttribute("column-count", "" + section.getNumColumns());
            if (section.isColumnsEvenlySpaced()) {
                elementAddRegionBody.setAttribute("column-gap", (section.getDistanceBetweenColumns() / 1440.0f) + "in");
            } else {
                elementAddRegionBody.setAttribute("column-gap", "0.25in");
            }
        }
        return strC;
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public Document getDocument() {
        return this.foDocumentFacade.getDocument();
    }

    public boolean isOutputCharactersLanguage() {
        return this.outputCharactersLanguage;
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void outputCharacters(Element element, CharacterRun characterRun, String str) {
        Element elementCreateInline = this.foDocumentFacade.createInline();
        FontReplacer.Triplet characterRunTriplet = getCharacterRunTriplet(characterRun);
        if (AbstractWordUtils.isNotEmpty(characterRunTriplet.fontName)) {
            WordToFoUtils.setFontFamily(elementCreateInline, characterRunTriplet.fontName);
        }
        WordToFoUtils.setBold(elementCreateInline, characterRunTriplet.bold);
        WordToFoUtils.setItalic(elementCreateInline, characterRunTriplet.italic);
        WordToFoUtils.setFontSize(elementCreateInline, characterRun.getFontSize() / 2);
        WordToFoUtils.setCharactersProperties(characterRun, elementCreateInline);
        if (isOutputCharactersLanguage()) {
            WordToFoUtils.setLanguage(characterRun, elementCreateInline);
        }
        element.appendChild(elementCreateInline);
        elementCreateInline.appendChild(this.foDocumentFacade.createText(str));
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processBookmarks(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, List<Bookmark> list) {
        for (Bookmark bookmark : list) {
            Element elementCreateInline = this.foDocumentFacade.createInline();
            if (setId(elementCreateInline, "bookmark_" + bookmark.getName())) {
                element.appendChild(elementCreateInline);
                element = elementCreateInline;
            }
        }
        if (range != null) {
            processCharacters(hWPFDocumentCore, i10, range, element);
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processDocumentInformation(SummaryInformation summaryInformation) {
        if (AbstractWordUtils.isNotEmpty(summaryInformation.getTitle())) {
            this.foDocumentFacade.setTitle(summaryInformation.getTitle());
        }
        if (AbstractWordUtils.isNotEmpty(summaryInformation.getAuthor())) {
            this.foDocumentFacade.setCreator(summaryInformation.getAuthor());
        }
        if (AbstractWordUtils.isNotEmpty(summaryInformation.getKeywords())) {
            this.foDocumentFacade.setKeywords(summaryInformation.getKeywords());
        }
        if (AbstractWordUtils.isNotEmpty(summaryInformation.getComments())) {
            this.foDocumentFacade.setDescription(summaryInformation.getComments());
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processDrawnObject(HWPFDocument hWPFDocument, CharacterRun characterRun, OfficeDrawing officeDrawing, String str, Element element) {
        element.appendChild(this.foDocumentFacade.createExternalGraphic(str));
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processEndnoteAutonumbered(HWPFDocument hWPFDocument, int i10, Element element, Range range) {
        String strValueOf = String.valueOf(this.internalLinkCounter.incrementAndGet());
        String strG = N2.g("endnote_", strValueOf);
        String strG2 = N2.g("endnote_back_", strValueOf);
        Element elementCreateBasicLinkInternal = this.foDocumentFacade.createBasicLinkInternal(strG);
        elementCreateBasicLinkInternal.appendChild(createNoteInline(strValueOf));
        setId(elementCreateBasicLinkInternal, strG2);
        element.appendChild(elementCreateBasicLinkInternal);
        Element elementCreateBlock = this.foDocumentFacade.createBlock();
        Element elementCreateBasicLinkInternal2 = this.foDocumentFacade.createBasicLinkInternal(strG2);
        elementCreateBasicLinkInternal2.appendChild(createNoteInline(strValueOf + " "));
        setId(elementCreateBasicLinkInternal2, strG);
        elementCreateBlock.appendChild(elementCreateBasicLinkInternal2);
        processCharacters(hWPFDocument, Integer.MIN_VALUE, range, elementCreateBlock);
        WordToFoUtils.compactInlines(elementCreateBlock);
        this.endnotes.add(elementCreateBlock);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processFootnoteAutonumbered(HWPFDocument hWPFDocument, int i10, Element element, Range range) {
        String strValueOf = String.valueOf(this.internalLinkCounter.incrementAndGet());
        String strG = N2.g("footnote_", strValueOf);
        String strG2 = N2.g("footnote_back_", strValueOf);
        Element elementCreateFootnote = this.foDocumentFacade.createFootnote();
        element.appendChild(elementCreateFootnote);
        Element elementCreateInline = this.foDocumentFacade.createInline();
        Element elementCreateBasicLinkInternal = this.foDocumentFacade.createBasicLinkInternal(strG);
        elementCreateBasicLinkInternal.appendChild(createNoteInline(strValueOf));
        setId(elementCreateBasicLinkInternal, strG2);
        elementCreateInline.appendChild(elementCreateBasicLinkInternal);
        elementCreateFootnote.appendChild(elementCreateInline);
        Element elementCreateFootnoteBody = this.foDocumentFacade.createFootnoteBody();
        Element elementCreateBlock = this.foDocumentFacade.createBlock();
        Element elementCreateBasicLinkInternal2 = this.foDocumentFacade.createBasicLinkInternal(strG2);
        elementCreateBasicLinkInternal2.appendChild(createNoteInline(strValueOf + " "));
        setId(elementCreateBasicLinkInternal2, strG);
        elementCreateBlock.appendChild(elementCreateBasicLinkInternal2);
        elementCreateFootnoteBody.appendChild(elementCreateBlock);
        elementCreateFootnote.appendChild(elementCreateFootnoteBody);
        processCharacters(hWPFDocument, Integer.MIN_VALUE, range, elementCreateBlock);
        WordToFoUtils.compactInlines(elementCreateBlock);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processHyperlink(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, String str) {
        Element elementCreateBasicLinkExternal = this.foDocumentFacade.createBasicLinkExternal(str);
        element.appendChild(elementCreateBasicLinkExternal);
        if (range != null) {
            processCharacters(hWPFDocumentCore, i10, range, elementCreateBasicLinkExternal);
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processImage(Element element, boolean z4, Picture picture, String str) {
        Element elementCreateExternalGraphic = this.foDocumentFacade.createExternalGraphic(str);
        WordToFoUtils.setPictureProperties(picture, elementCreateExternalGraphic);
        element.appendChild(elementCreateExternalGraphic);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processImageWithoutPicturesManager(Element element, boolean z4, Picture picture) {
        element.appendChild(this.foDocumentFacade.document.createComment("Image link to '" + picture.suggestFullFileName() + "' can be here"));
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processLineBreak(Element element, CharacterRun characterRun) {
        element.appendChild(this.foDocumentFacade.createBlock());
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void processPageBreak(HWPFDocumentCore hWPFDocumentCore, Element element) {
        Element elementCreateBlock;
        NodeList childNodes = element.getChildNodes();
        if (childNodes.getLength() > 0) {
            Node nodeItem = childNodes.item(childNodes.getLength() - 1);
            if (nodeItem instanceof Element) {
                elementCreateBlock = (Element) nodeItem;
                if (elementCreateBlock.hasAttribute("break-after")) {
                    elementCreateBlock = null;
                }
            }
        }
        if (elementCreateBlock == null) {
            elementCreateBlock = this.foDocumentFacade.createBlock();
            element.appendChild(elementCreateBlock);
        }
        elementCreateBlock.setAttribute("break-after", "page");
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processPageref(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, String str) {
        Element elementCreateBasicLinkInternal = this.foDocumentFacade.createBasicLinkInternal("bookmark_" + str);
        element.appendChild(elementCreateBasicLinkInternal);
        if (range != null) {
            processCharacters(hWPFDocumentCore, i10, range, elementCreateBasicLinkInternal);
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processParagraph(HWPFDocumentCore hWPFDocumentCore, Element element, int i10, Paragraph paragraph, String str) {
        Element elementCreateBlock = this.foDocumentFacade.createBlock();
        element.appendChild(elementCreateBlock);
        WordToFoUtils.setParagraphProperties(paragraph, elementCreateBlock);
        if (paragraph.numCharacterRuns() == 0) {
            return;
        }
        if (AbstractWordUtils.isNotEmpty(str)) {
            Element elementCreateInline = this.foDocumentFacade.createInline();
            elementCreateBlock.appendChild(elementCreateInline);
            elementCreateInline.appendChild(this.foDocumentFacade.createText(str));
            str.trim().length();
        }
        if (!processCharacters(hWPFDocumentCore, i10, paragraph, elementCreateBlock)) {
            elementCreateBlock.appendChild(this.foDocumentFacade.createLeader());
        }
        WordToFoUtils.compactInlines(elementCreateBlock);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processSection(HWPFDocumentCore hWPFDocumentCore, Section section, int i10) {
        Element elementAddFlowToPageSequence = this.foDocumentFacade.addFlowToPageSequence(this.foDocumentFacade.addPageSequence(createPageMaster(section, "page", i10)), "xsl-region-body");
        processParagraphes(hWPFDocumentCore, elementAddFlowToPageSequence, section, Integer.MIN_VALUE);
        List<Element> list = this.endnotes;
        if (list == null || list.isEmpty()) {
            return;
        }
        Iterator<Element> it = this.endnotes.iterator();
        while (it.hasNext()) {
            elementAddFlowToPageSequence.appendChild(it.next());
        }
        this.endnotes.clear();
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processTable(HWPFDocumentCore hWPFDocumentCore, Element element, Table table) {
        int i10;
        boolean z4;
        Element element2;
        int i11;
        int i12;
        Element element3;
        TableRow tableRow;
        Table table2 = table;
        Element elementCreateTableHeader = this.foDocumentFacade.createTableHeader();
        Element elementCreateTableBody = this.foDocumentFacade.createTableBody();
        int[] iArrBuildTableCellEdgesArray = AbstractWordUtils.buildTableCellEdgesArray(table);
        int iNumRows = table.numRows();
        int iMax = Integer.MIN_VALUE;
        for (int i13 = 0; i13 < iNumRows; i13++) {
            iMax = Math.max(iMax, table2.getRow(i13).numCells());
        }
        int i14 = 0;
        while (i14 < iNumRows) {
            TableRow row = table2.getRow(i14);
            Element elementCreateTableRow = this.foDocumentFacade.createTableRow();
            WordToFoUtils.setTableRowProperties(row, elementCreateTableRow);
            int iNumCells = row.numCells();
            int numberColumnsSpanned = 0;
            int i15 = 0;
            while (i15 < iNumCells) {
                TableCell cell = row.getCell(i15);
                if (!cell.isVerticallyMerged() || cell.isFirstVerticallyMerged()) {
                    Element elementCreateTableCell = this.foDocumentFacade.createTableCell();
                    boolean z7 = i14 == 0;
                    boolean z10 = i14 == iNumRows + (-1);
                    boolean z11 = i15 == 0;
                    if (i15 == iNumCells - 1) {
                        i10 = 1;
                        z4 = true;
                    } else {
                        i10 = 1;
                        z4 = false;
                    }
                    WordToFoUtils.setTableCellProperties(row, cell, elementCreateTableCell, z7, z10, z11, z4);
                    int numberColumnsSpanned2 = getNumberColumnsSpanned(iArrBuildTableCellEdgesArray, numberColumnsSpanned, cell);
                    int i16 = numberColumnsSpanned + numberColumnsSpanned2;
                    if (numberColumnsSpanned2 == 0) {
                        i11 = i15;
                        i12 = iNumCells;
                        element3 = elementCreateTableRow;
                        tableRow = row;
                    } else {
                        if (numberColumnsSpanned2 != i10) {
                            element2 = elementCreateTableCell;
                            element2.setAttribute("number-columns-spanned", String.valueOf(numberColumnsSpanned2));
                        } else {
                            element2 = elementCreateTableCell;
                        }
                        i11 = i15;
                        i12 = iNumCells;
                        element3 = elementCreateTableRow;
                        tableRow = row;
                        int numberRowsSpanned = getNumberRowsSpanned(table, iArrBuildTableCellEdgesArray, i14, i11, cell);
                        if (numberRowsSpanned > 1) {
                            element2.setAttribute("number-rows-spanned", String.valueOf(numberRowsSpanned));
                        }
                        processParagraphes(hWPFDocumentCore, element2, cell, table.getTableLevel());
                        if (!element2.hasChildNodes()) {
                            element2.appendChild(this.foDocumentFacade.createBlock());
                        }
                        element3.appendChild(element2);
                    }
                    numberColumnsSpanned = i16;
                } else {
                    numberColumnsSpanned = getNumberColumnsSpanned(iArrBuildTableCellEdgesArray, numberColumnsSpanned, cell) + numberColumnsSpanned;
                    i11 = i15;
                    i12 = iNumCells;
                    element3 = elementCreateTableRow;
                    tableRow = row;
                }
                i15 = i11 + 1;
                elementCreateTableRow = element3;
                iNumCells = i12;
                row = tableRow;
            }
            Element element4 = elementCreateTableRow;
            TableRow tableRow2 = row;
            if (element4.hasChildNodes()) {
                if (tableRow2.isTableHeader()) {
                    elementCreateTableHeader.appendChild(element4);
                } else {
                    elementCreateTableBody.appendChild(element4);
                }
            }
            i14++;
            table2 = table;
        }
        Element elementCreateTable = this.foDocumentFacade.createTable();
        elementCreateTable.setAttribute("table-layout", "fixed");
        if (elementCreateTableHeader.hasChildNodes()) {
            elementCreateTable.appendChild(elementCreateTableHeader);
        }
        if (elementCreateTableBody.hasChildNodes()) {
            elementCreateTable.appendChild(elementCreateTableBody);
            element.appendChild(elementCreateTable);
            return;
        }
        logger.log(5, "Table without body starting on offset " + table.getStartOffset() + " -- " + table.getEndOffset());
    }

    public boolean setId(Element element, String str) {
        if (this.usedIds.contains(str)) {
            logger.log(5, "Tried to create element with same ID '", str, "'. Skipped");
            return false;
        }
        element.setAttribute(TtmlNode.ATTR_ID, str);
        this.usedIds.add(str);
        return true;
    }

    public void setOutputCharactersLanguage(boolean z4) {
        this.outputCharactersLanguage = z4;
    }

    public WordToFoConverter(FoDocumentFacade foDocumentFacade) {
        this.foDocumentFacade = foDocumentFacade;
    }
}

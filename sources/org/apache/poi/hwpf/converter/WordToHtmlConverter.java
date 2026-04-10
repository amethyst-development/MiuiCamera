package org.apache.poi.hwpf.converter;

import A.B2;
import A3.H2;
import K2.j;
import androidx.concurrent.futures.a;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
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

/* JADX INFO: loaded from: classes7.dex */
public class WordToHtmlConverter extends AbstractWordConverter {
    private static final POILogger logger = POILogFactory.getLogger(WordToHtmlConverter.class);
    private final HtmlDocumentFacade htmlDocumentFacade;
    private final Stack<BlockProperies> blocksProperies = new Stack<>();
    private Element notes = null;

    public static class BlockProperies {
        final String pFontName;
        final int pFontSize;

        public BlockProperies(String str, int i10) {
            this.pFontName = str;
            this.pFontSize = i10;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WordToHtmlConverter(Document document) {
        this.htmlDocumentFacade = new HtmlDocumentFacade(document);
    }

    private static String getSectionStyle(Section section) {
        float marginTop = section.getMarginTop() / 1440.0f;
        StringBuilder sbJ = j.j("margin: ", marginTop, "in ", section.getMarginRight() / 1440.0f, "in ");
        sbJ.append(section.getMarginBottom() / 1440.0f);
        sbJ.append("in ");
        sbJ.append(section.getMarginLeft() / 1440.0f);
        sbJ.append("in;");
        String string = sbJ.toString();
        if (section.getNumColumns() <= 1) {
            return string;
        }
        StringBuilder sbI = H2.i(string, "column-count: ");
        sbI.append(section.getNumColumns());
        sbI.append(";");
        String string2 = sbI.toString();
        if (!section.isColumnsEvenlySpaced()) {
            return a.g(string2, "column-gap: 0.25in;");
        }
        return string2 + "column-gap: " + (section.getDistanceBetweenColumns() / 1440.0f) + "in;";
    }

    public static void main(String[] strArr) {
        if (strArr.length < 2) {
            System.err.println("Usage: WordToHtmlConverter <inputFile.doc> <saveTo.html>");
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
            transformerNewTransformer.setOutputProperty("method", "html");
            transformerNewTransformer.transform(dOMSource, streamResult);
            fileWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Document process(File file) throws Exception {
        HWPFDocumentCore hWPFDocumentCoreLoadDoc = AbstractWordUtils.loadDoc(file);
        WordToHtmlConverter wordToHtmlConverter = new WordToHtmlConverter(DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument());
        wordToHtmlConverter.processDocument(hWPFDocumentCoreLoadDoc);
        return wordToHtmlConverter.getDocument();
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void afterProcess() {
        if (this.notes != null) {
            this.htmlDocumentFacade.getBody().appendChild(this.notes);
        }
        this.htmlDocumentFacade.updateStylesheet();
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public Document getDocument() {
        return this.htmlDocumentFacade.getDocument();
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void outputCharacters(Element element, CharacterRun characterRun, String str) {
        Element elementCreateElement = this.htmlDocumentFacade.document.createElement(TtmlNode.TAG_SPAN);
        element.appendChild(elementCreateElement);
        StringBuilder sb2 = new StringBuilder();
        BlockProperies blockProperiesPeek = this.blocksProperies.peek();
        FontReplacer.Triplet characterRunTriplet = getCharacterRunTriplet(characterRun);
        if (AbstractWordUtils.isNotEmpty(characterRunTriplet.fontName) && !AbstractWordUtils.equals(characterRunTriplet.fontName, blockProperiesPeek.pFontName)) {
            sb2.append("font-family:" + characterRunTriplet.fontName + ";");
        }
        if (characterRun.getFontSize() / 2 != blockProperiesPeek.pFontSize) {
            sb2.append("font-size:" + (characterRun.getFontSize() / 2) + "pt;");
        }
        if (characterRunTriplet.bold) {
            sb2.append("font-weight:bold;");
        }
        if (characterRunTriplet.italic) {
            sb2.append("font-style:italic;");
        }
        WordToHtmlUtils.addCharactersProperties(characterRun, sb2);
        if (sb2.length() != 0) {
            this.htmlDocumentFacade.addStyleClass(elementCreateElement, "s", sb2.toString());
        }
        elementCreateElement.appendChild(this.htmlDocumentFacade.createText(str));
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processBookmarks(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, List<Bookmark> list) {
        Iterator<Bookmark> it = list.iterator();
        while (it.hasNext()) {
            Element elementCreateBookmark = this.htmlDocumentFacade.createBookmark(it.next().getName());
            element.appendChild(elementCreateBookmark);
            element = elementCreateBookmark;
        }
        if (range != null) {
            processCharacters(hWPFDocumentCore, i10, range, element);
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processDocumentInformation(SummaryInformation summaryInformation) {
        if (AbstractWordUtils.isNotEmpty(summaryInformation.getTitle())) {
            this.htmlDocumentFacade.setTitle(summaryInformation.getTitle());
        }
        if (AbstractWordUtils.isNotEmpty(summaryInformation.getAuthor())) {
            this.htmlDocumentFacade.addAuthor(summaryInformation.getAuthor());
        }
        if (AbstractWordUtils.isNotEmpty(summaryInformation.getKeywords())) {
            this.htmlDocumentFacade.addKeywords(summaryInformation.getKeywords());
        }
        if (AbstractWordUtils.isNotEmpty(summaryInformation.getComments())) {
            this.htmlDocumentFacade.addDescription(summaryInformation.getComments());
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processDocumentPart(HWPFDocumentCore hWPFDocumentCore, Range range) {
        super.processDocumentPart(hWPFDocumentCore, range);
        afterProcess();
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processDrawnObject(HWPFDocument hWPFDocument, CharacterRun characterRun, OfficeDrawing officeDrawing, String str, Element element) {
        element.appendChild(this.htmlDocumentFacade.createImage(str));
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processDropDownList(Element element, CharacterRun characterRun, String[] strArr, int i10) {
        Element elementCreateSelect = this.htmlDocumentFacade.createSelect();
        int i11 = 0;
        while (i11 < strArr.length) {
            elementCreateSelect.appendChild(this.htmlDocumentFacade.createOption(strArr[i11], i10 == i11));
            i11++;
        }
        element.appendChild(elementCreateSelect);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processEndnoteAutonumbered(HWPFDocument hWPFDocument, int i10, Element element, Range range) {
        processNoteAutonumbered(hWPFDocument, TtmlNode.END, i10, element, range);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processFootnoteAutonumbered(HWPFDocument hWPFDocument, int i10, Element element, Range range) {
        processNoteAutonumbered(hWPFDocument, "foot", i10, element, range);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processHyperlink(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, String str) {
        Element elementCreateHyperlink = this.htmlDocumentFacade.createHyperlink(str);
        element.appendChild(elementCreateHyperlink);
        if (range != null) {
            processCharacters(hWPFDocumentCore, i10, range, elementCreateHyperlink);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processImage(Element element, boolean z4, Picture picture, String str) {
        float dxaGoal;
        float dxaCropRight;
        float dxaCropLeft;
        float dyaGoal;
        float dyaCropTop;
        float dyaCropBottom;
        Node node;
        Element elementCreateImage;
        int horizontalScalingFactor = picture.getHorizontalScalingFactor();
        int verticalScalingFactor = picture.getVerticalScalingFactor();
        if (horizontalScalingFactor > 0) {
            dxaGoal = ((picture.getDxaGoal() * horizontalScalingFactor) / 1000) / 1440.0f;
            dxaCropRight = ((picture.getDxaCropRight() * horizontalScalingFactor) / 1000) / 1440.0f;
            dxaCropLeft = (picture.getDxaCropLeft() * horizontalScalingFactor) / 1000;
        } else {
            dxaGoal = picture.getDxaGoal() / 1440.0f;
            dxaCropRight = picture.getDxaCropRight() / 1440.0f;
            dxaCropLeft = picture.getDxaCropLeft();
        }
        float f10 = dxaCropLeft / 1440.0f;
        if (verticalScalingFactor > 0) {
            dyaGoal = ((picture.getDyaGoal() * verticalScalingFactor) / 1000) / 1440.0f;
            dyaCropTop = ((picture.getDyaCropTop() * verticalScalingFactor) / 1000) / 1440.0f;
            dyaCropBottom = (picture.getDyaCropBottom() * verticalScalingFactor) / 1000;
        } else {
            dyaGoal = picture.getDyaGoal() / 1440.0f;
            dyaCropTop = picture.getDyaCropTop() / 1440.0f;
            dyaCropBottom = picture.getDyaCropBottom();
        }
        float f11 = dyaCropBottom / 1440.0f;
        if (dyaCropTop == 0.0f && dxaCropRight == 0.0f && f11 == 0.0f && f10 == 0.0f) {
            elementCreateImage = this.htmlDocumentFacade.createImage(str);
            elementCreateImage.setAttribute("style", "width:" + dxaGoal + "in;height:" + dyaGoal + "in;vertical-align:text-bottom;");
            node = element;
        } else {
            float fMax = Math.max(0.0f, (dxaGoal - f10) - dxaCropRight);
            float fMax2 = Math.max(0.0f, (dyaGoal - dyaCropTop) - f11);
            Element elementCreateBlock = this.htmlDocumentFacade.createBlock();
            this.htmlDocumentFacade.addStyleClass(elementCreateBlock, "d", "vertical-align:text-bottom;width:" + fMax + "in;height:" + fMax2 + "in;");
            Element elementCreateBlock2 = this.htmlDocumentFacade.createBlock();
            this.htmlDocumentFacade.addStyleClass(elementCreateBlock2, "d", "position:relative;width:" + fMax + "in;height:" + fMax2 + "in;overflow:hidden;");
            elementCreateBlock.appendChild(elementCreateBlock2);
            Element elementCreateImage2 = this.htmlDocumentFacade.createImage(str);
            HtmlDocumentFacade htmlDocumentFacade = this.htmlDocumentFacade;
            StringBuilder sbJ = j.j("position:absolute;left:-", f10, ";top:-", dyaCropTop, ";width:");
            sbJ.append(dxaGoal);
            sbJ.append("in;height:");
            sbJ.append(dyaGoal);
            sbJ.append("in;");
            htmlDocumentFacade.addStyleClass(elementCreateImage2, "i", sbJ.toString());
            elementCreateBlock2.appendChild(elementCreateImage2);
            node = element;
            elementCreateImage = elementCreateBlock;
        }
        node.appendChild(elementCreateImage);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processImageWithoutPicturesManager(Element element, boolean z4, Picture picture) {
        element.appendChild(this.htmlDocumentFacade.document.createComment("Image link to '" + picture.suggestFullFileName() + "' can be here"));
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processLineBreak(Element element, CharacterRun characterRun) {
        element.appendChild(this.htmlDocumentFacade.createLineBreak());
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void processNoteAutonumbered(HWPFDocument hWPFDocument, String str, int i10, Element element, Range range) {
        String strValueOf = String.valueOf(i10 + 1);
        String orCreateCssClass = this.htmlDocumentFacade.getOrCreateCssClass("a", "vertical-align:super;font-size:smaller;");
        String strG = B2.g(str, "note_", strValueOf);
        String strG2 = B2.g(str, "note_back_", strValueOf);
        Element elementCreateHyperlink = this.htmlDocumentFacade.createHyperlink("#" + strG);
        elementCreateHyperlink.setAttribute("name", strG2);
        elementCreateHyperlink.setAttribute("class", orCreateCssClass + " " + str + "noteanchor");
        elementCreateHyperlink.setTextContent(strValueOf);
        element.appendChild(elementCreateHyperlink);
        if (this.notes == null) {
            Element elementCreateBlock = this.htmlDocumentFacade.createBlock();
            this.notes = elementCreateBlock;
            elementCreateBlock.setAttribute("class", "notes");
        }
        Element elementCreateBlock2 = this.htmlDocumentFacade.createBlock();
        elementCreateBlock2.setAttribute("class", str + "note");
        this.notes.appendChild(elementCreateBlock2);
        Element elementCreateBookmark = this.htmlDocumentFacade.createBookmark(strG);
        elementCreateBookmark.setAttribute("href", "#" + strG2);
        elementCreateBookmark.setTextContent(strValueOf);
        elementCreateBookmark.setAttribute("class", orCreateCssClass + " " + str + "noteindex");
        elementCreateBlock2.appendChild(elementCreateBookmark);
        elementCreateBlock2.appendChild(this.htmlDocumentFacade.createText(" "));
        Element elementCreateElement = this.htmlDocumentFacade.getDocument().createElement(TtmlNode.TAG_SPAN);
        elementCreateElement.setAttribute("class", str + "notetext");
        elementCreateBlock2.appendChild(elementCreateElement);
        this.blocksProperies.add(new BlockProperies("", -1));
        try {
            processCharacters(hWPFDocument, Integer.MIN_VALUE, range, elementCreateElement);
        } finally {
            this.blocksProperies.pop();
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processPageBreak(HWPFDocumentCore hWPFDocumentCore, Element element) {
        element.appendChild(this.htmlDocumentFacade.createLineBreak());
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processPageref(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, String str) {
        Element elementCreateHyperlink = this.htmlDocumentFacade.createHyperlink("#" + str);
        element.appendChild(elementCreateHyperlink);
        if (range != null) {
            processCharacters(hWPFDocumentCore, i10, range, elementCreateHyperlink);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processParagraph(HWPFDocumentCore hWPFDocumentCore, Element element, int i10, Paragraph paragraph, String str) {
        int fontSize;
        String str2;
        Element elementCreateParagraph = this.htmlDocumentFacade.createParagraph();
        element.appendChild(elementCreateParagraph);
        StringBuilder sb2 = new StringBuilder();
        WordToHtmlUtils.addParagraphProperties(paragraph, sb2);
        if (paragraph.numCharacterRuns() == 0) {
            return;
        }
        CharacterRun characterRun = paragraph.getCharacterRun(0);
        if (characterRun != null) {
            FontReplacer.Triplet characterRunTriplet = getCharacterRunTriplet(characterRun);
            fontSize = characterRun.getFontSize() / 2;
            str2 = characterRunTriplet.fontName;
            WordToHtmlUtils.addFontFamily(str2, sb2);
            WordToHtmlUtils.addFontSize(fontSize, sb2);
        } else {
            fontSize = -1;
            str2 = "";
        }
        this.blocksProperies.push(new BlockProperies(str2, fontSize));
        try {
            if (AbstractWordUtils.isNotEmpty(str)) {
                if (str.endsWith("\t")) {
                    float fCeil = ((float) (Math.ceil(r4 / 720.0f) * 720.0d)) - ((paragraph.getIndentFromLeft() + paragraph.getFirstLineIndent()) + 20);
                    Element elementCreateElement = this.htmlDocumentFacade.getDocument().createElement(TtmlNode.TAG_SPAN);
                    this.htmlDocumentFacade.addStyleClass(elementCreateElement, "s", "display: inline-block; text-indent: 0; min-width: " + (fCeil / 1440.0f) + "in;");
                    elementCreateParagraph.appendChild(elementCreateElement);
                    elementCreateElement.appendChild(this.htmlDocumentFacade.createText(str.substring(0, str.length() - 1) + "\u200b "));
                } else {
                    elementCreateParagraph.appendChild(this.htmlDocumentFacade.createText(str.substring(0, str.length() - 1)));
                }
            }
            processCharacters(hWPFDocumentCore, i10, paragraph, elementCreateParagraph);
            this.blocksProperies.pop();
            if (sb2.length() > 0) {
                this.htmlDocumentFacade.addStyleClass(elementCreateParagraph, TtmlNode.TAG_P, sb2.toString());
            }
            WordToHtmlUtils.compactSpans(elementCreateParagraph);
        } catch (Throwable th2) {
            this.blocksProperies.pop();
            throw th2;
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processSection(HWPFDocumentCore hWPFDocumentCore, Section section, int i10) {
        Element elementCreateBlock = this.htmlDocumentFacade.createBlock();
        this.htmlDocumentFacade.addStyleClass(elementCreateBlock, "d", getSectionStyle(section));
        this.htmlDocumentFacade.body.appendChild(elementCreateBlock);
        processParagraphes(hWPFDocumentCore, elementCreateBlock, section, Integer.MIN_VALUE);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processSingleSection(HWPFDocumentCore hWPFDocumentCore, Section section) {
        HtmlDocumentFacade htmlDocumentFacade = this.htmlDocumentFacade;
        htmlDocumentFacade.addStyleClass(htmlDocumentFacade.body, "b", getSectionStyle(section));
        processParagraphes(hWPFDocumentCore, this.htmlDocumentFacade.body, section, Integer.MIN_VALUE);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processTable(HWPFDocumentCore hWPFDocumentCore, Element element, Table table) {
        TableCell tableCell;
        boolean z4;
        int i10;
        int i11;
        StringBuilder sb2;
        int[] iArr;
        Element element2;
        TableRow tableRow;
        Table table2 = table;
        Element elementCreateTableHeader = this.htmlDocumentFacade.createTableHeader();
        Element elementCreateTableBody = this.htmlDocumentFacade.createTableBody();
        int[] iArrBuildTableCellEdgesArray = AbstractWordUtils.buildTableCellEdgesArray(table);
        int iNumRows = table.numRows();
        int iMax = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iNumRows; i12++) {
            iMax = Math.max(iMax, table2.getRow(i12).numCells());
        }
        int i13 = 0;
        while (i13 < iNumRows) {
            TableRow row = table2.getRow(i13);
            Element elementCreateTableRow = this.htmlDocumentFacade.createTableRow();
            StringBuilder sb3 = new StringBuilder();
            WordToHtmlUtils.addTableRowProperties(row, sb3);
            int iNumCells = row.numCells();
            int numberColumnsSpanned = 0;
            int i14 = 0;
            while (i14 < iNumCells) {
                TableCell cell = row.getCell(i14);
                if (!cell.isVerticallyMerged() || cell.isFirstVerticallyMerged()) {
                    Element elementCreateTableHeaderCell = row.isTableHeader() ? this.htmlDocumentFacade.createTableHeaderCell() : this.htmlDocumentFacade.createTableCell();
                    StringBuilder sb4 = new StringBuilder();
                    boolean z7 = i13 == 0;
                    boolean z10 = i13 == iNumRows + (-1);
                    boolean z11 = i14 == 0;
                    if (i14 == iNumCells - 1) {
                        tableCell = cell;
                        z4 = true;
                    } else {
                        tableCell = cell;
                        z4 = false;
                    }
                    WordToHtmlUtils.addTableCellProperties(row, tableCell, z7, z10, z11, z4, sb4);
                    int numberColumnsSpanned2 = getNumberColumnsSpanned(iArrBuildTableCellEdgesArray, numberColumnsSpanned, tableCell);
                    int i15 = numberColumnsSpanned + numberColumnsSpanned2;
                    if (numberColumnsSpanned2 == 0) {
                        i10 = i14;
                        i11 = iNumCells;
                        sb2 = sb3;
                        tableRow = row;
                        iArr = iArrBuildTableCellEdgesArray;
                        element2 = elementCreateTableRow;
                    } else {
                        if (numberColumnsSpanned2 != 1) {
                            elementCreateTableHeaderCell.setAttribute("colspan", String.valueOf(numberColumnsSpanned2));
                        }
                        i10 = i14;
                        i11 = iNumCells;
                        sb2 = sb3;
                        iArr = iArrBuildTableCellEdgesArray;
                        element2 = elementCreateTableRow;
                        tableRow = row;
                        int numberRowsSpanned = getNumberRowsSpanned(table, iArrBuildTableCellEdgesArray, i13, i10, tableCell);
                        if (numberRowsSpanned > 1) {
                            elementCreateTableHeaderCell.setAttribute("rowspan", String.valueOf(numberRowsSpanned));
                        }
                        processParagraphes(hWPFDocumentCore, elementCreateTableHeaderCell, tableCell, table.getTableLevel());
                        if (!elementCreateTableHeaderCell.hasChildNodes()) {
                            elementCreateTableHeaderCell.appendChild(this.htmlDocumentFacade.createParagraph());
                        }
                        if (sb4.length() > 0) {
                            this.htmlDocumentFacade.addStyleClass(elementCreateTableHeaderCell, elementCreateTableHeaderCell.getTagName(), sb4.toString());
                        }
                        element2.appendChild(elementCreateTableHeaderCell);
                    }
                    numberColumnsSpanned = i15;
                } else {
                    i11 = iNumCells;
                    sb2 = sb3;
                    tableRow = row;
                    iArr = iArrBuildTableCellEdgesArray;
                    numberColumnsSpanned = getNumberColumnsSpanned(iArrBuildTableCellEdgesArray, numberColumnsSpanned, cell) + numberColumnsSpanned;
                    i10 = i14;
                    element2 = elementCreateTableRow;
                }
                i14 = i10 + 1;
                elementCreateTableRow = element2;
                iNumCells = i11;
                sb3 = sb2;
                iArrBuildTableCellEdgesArray = iArr;
                row = tableRow;
            }
            StringBuilder sb5 = sb3;
            TableRow tableRow2 = row;
            int[] iArr2 = iArrBuildTableCellEdgesArray;
            Element element3 = elementCreateTableRow;
            if (sb5.length() > 0) {
                element3.setAttribute("class", this.htmlDocumentFacade.getOrCreateCssClass("r", sb5.toString()));
            }
            if (tableRow2.isTableHeader()) {
                elementCreateTableHeader.appendChild(element3);
            } else {
                elementCreateTableBody.appendChild(element3);
            }
            i13++;
            table2 = table;
            iArrBuildTableCellEdgesArray = iArr2;
        }
        Element elementCreateTable = this.htmlDocumentFacade.createTable();
        elementCreateTable.setAttribute("class", this.htmlDocumentFacade.getOrCreateCssClass("t", "table-layout:fixed;border-collapse:collapse;border-spacing:0;"));
        if (elementCreateTableHeader.hasChildNodes()) {
            elementCreateTable.appendChild(elementCreateTableHeader);
        }
        if (!elementCreateTableBody.hasChildNodes()) {
            logger.log(5, "Table without body starting at [", Integer.valueOf(table.getStartOffset()), "; ", Integer.valueOf(table.getEndOffset()), ")");
        } else {
            elementCreateTable.appendChild(elementCreateTableBody);
            element.appendChild(elementCreateTable);
        }
    }

    public WordToHtmlConverter(HtmlDocumentFacade htmlDocumentFacade) {
        this.htmlDocumentFacade = htmlDocumentFacade;
    }
}

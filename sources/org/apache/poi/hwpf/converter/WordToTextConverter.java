package org.apache.poi.hwpf.converter;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintStream;
import java.io.StringWriter;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.apache.poi.extractor.ExtractorFactory;
import org.apache.poi.hpsf.SummaryInformation;
import org.apache.poi.hwpf.HWPFDocument;
import org.apache.poi.hwpf.HWPFDocumentCore;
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
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.Entry;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* JADX INFO: loaded from: classes7.dex */
public class WordToTextConverter extends AbstractWordConverter {
    private static final POILogger logger = POILogFactory.getLogger(WordToTextConverter.class);
    private AtomicInteger noteCounters;
    private Element notes;
    private boolean outputSummaryInformation;
    private final TextDocumentFacade textDocumentFacade;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public WordToTextConverter() throws ParserConfigurationException {
        this.noteCounters = new AtomicInteger(1);
        this.notes = null;
        this.outputSummaryInformation = false;
        this.textDocumentFacade = new TextDocumentFacade(DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getText(DirectoryNode directoryNode) throws Exception {
        return getText(AbstractWordUtils.loadDoc(directoryNode));
    }

    public static void main(String[] strArr) {
        if (strArr.length < 2) {
            System.err.println("Usage: WordToTextConverter <inputFile.doc> <saveTo.txt>");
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
            transformerNewTransformer.setOutputProperty(OutputKeys.INDENT, "no");
            transformerNewTransformer.setOutputProperty("method", "text");
            transformerNewTransformer.transform(dOMSource, streamResult);
            fileWriter.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Document process(File file) throws Exception {
        HWPFDocumentCore hWPFDocumentCoreLoadDoc = AbstractWordUtils.loadDoc(file);
        WordToTextConverter wordToTextConverter = new WordToTextConverter(DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument());
        wordToTextConverter.processDocument(hWPFDocumentCoreLoadDoc);
        return wordToTextConverter.getDocument();
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void afterProcess() {
        if (this.notes != null) {
            this.textDocumentFacade.getBody().appendChild(this.notes);
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public Document getDocument() {
        return this.textDocumentFacade.getDocument();
    }

    public boolean isOutputSummaryInformation() {
        return this.outputSummaryInformation;
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void outputCharacters(Element element, CharacterRun characterRun, String str) {
        element.appendChild(this.textDocumentFacade.createText(str));
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processBookmarks(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, List<Bookmark> list) {
        processCharacters(hWPFDocumentCore, i10, range, element);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processDocumentInformation(SummaryInformation summaryInformation) {
        if (isOutputSummaryInformation()) {
            if (AbstractWordUtils.isNotEmpty(summaryInformation.getTitle())) {
                this.textDocumentFacade.setTitle(summaryInformation.getTitle());
            }
            if (AbstractWordUtils.isNotEmpty(summaryInformation.getAuthor())) {
                this.textDocumentFacade.addAuthor(summaryInformation.getAuthor());
            }
            if (AbstractWordUtils.isNotEmpty(summaryInformation.getComments())) {
                this.textDocumentFacade.addDescription(summaryInformation.getComments());
            }
            if (AbstractWordUtils.isNotEmpty(summaryInformation.getKeywords())) {
                this.textDocumentFacade.addKeywords(summaryInformation.getKeywords());
            }
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processDocumentPart(HWPFDocumentCore hWPFDocumentCore, Range range) {
        super.processDocumentPart(hWPFDocumentCore, range);
        afterProcess();
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processDrawnObject(HWPFDocument hWPFDocument, CharacterRun characterRun, OfficeDrawing officeDrawing, String str, Element element) {
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processEndnoteAutonumbered(HWPFDocument hWPFDocument, int i10, Element element, Range range) {
        processNote(hWPFDocument, element, range);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processFootnoteAutonumbered(HWPFDocument hWPFDocument, int i10, Element element, Range range) {
        processNote(hWPFDocument, element, range);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processHyperlink(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, String str) {
        processCharacters(hWPFDocumentCore, i10, range, element);
        element.appendChild(this.textDocumentFacade.createText(" (\u200b" + str.replaceAll("\\/", "\u200b\\/\u200b") + "\u200b)"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processImage(Element element, boolean z4, Picture picture) {
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processImageWithoutPicturesManager(Element element, boolean z4, Picture picture) {
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processLineBreak(Element element, CharacterRun characterRun) {
        element.appendChild(this.textDocumentFacade.createText("\n"));
    }

    public void processNote(HWPFDocument hWPFDocument, Element element, Range range) {
        int andIncrement = this.noteCounters.getAndIncrement();
        element.appendChild(this.textDocumentFacade.createText("\u200b[" + andIncrement + "]\u200b"));
        if (this.notes == null) {
            this.notes = this.textDocumentFacade.createBlock();
        }
        Element elementCreateBlock = this.textDocumentFacade.createBlock();
        this.notes.appendChild(elementCreateBlock);
        elementCreateBlock.appendChild(this.textDocumentFacade.createText("^" + andIncrement + "\t "));
        processCharacters(hWPFDocument, Integer.MIN_VALUE, range, elementCreateBlock);
        elementCreateBlock.appendChild(this.textDocumentFacade.createText("\n"));
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public boolean processOle2(HWPFDocument hWPFDocument, Element element, Entry entry) throws Exception {
        if (!(entry instanceof DirectoryNode)) {
            return false;
        }
        DirectoryNode directoryNode = (DirectoryNode) entry;
        if (directoryNode.hasEntry("WordDocument")) {
            String text = getText(directoryNode);
            element.appendChild(this.textDocumentFacade.createText("\u200b" + text + (char) 8203));
            return true;
        }
        try {
            String str = ExtractorFactory.CORE_DOCUMENT_REL;
            Object objInvoke = ExtractorFactory.class.getMethod("createExtractor", DirectoryNode.class).invoke(null, directoryNode);
            try {
                String str2 = (String) objInvoke.getClass().getMethod("getText", null).invoke(objInvoke, null);
                element.appendChild(this.textDocumentFacade.createText("\u200b" + str2 + (char) 8203));
                return true;
            } catch (Exception e) {
                logger.log(7, (Object) "Unable to extract text from OLE entry '", (Object) entry.getName(), (Object) "': ", (Object) e, (Throwable) e);
                return false;
            }
        } catch (Error e2) {
            logger.log(5, "There is an OLE object entry '", entry.getName(), "', but there is no text extractor for this object type ", "or text extractor factory is not available: ", "" + e2);
            return false;
        }
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processPageBreak(HWPFDocumentCore hWPFDocumentCore, Element element) {
        Element elementCreateBlock = this.textDocumentFacade.createBlock();
        elementCreateBlock.appendChild(this.textDocumentFacade.createText("\n"));
        element.appendChild(elementCreateBlock);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processPageref(HWPFDocumentCore hWPFDocumentCore, Element element, Range range, int i10, String str) {
        processCharacters(hWPFDocumentCore, i10, range, element);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processParagraph(HWPFDocumentCore hWPFDocumentCore, Element element, int i10, Paragraph paragraph, String str) {
        Element elementCreateParagraph = this.textDocumentFacade.createParagraph();
        elementCreateParagraph.appendChild(this.textDocumentFacade.createText(str));
        processCharacters(hWPFDocumentCore, i10, paragraph, elementCreateParagraph);
        elementCreateParagraph.appendChild(this.textDocumentFacade.createText("\n"));
        element.appendChild(elementCreateParagraph);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processSection(HWPFDocumentCore hWPFDocumentCore, Section section, int i10) {
        Element elementCreateBlock = this.textDocumentFacade.createBlock();
        processParagraphes(hWPFDocumentCore, elementCreateBlock, section, Integer.MIN_VALUE);
        elementCreateBlock.appendChild(this.textDocumentFacade.createText("\n"));
        this.textDocumentFacade.body.appendChild(elementCreateBlock);
    }

    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processTable(HWPFDocumentCore hWPFDocumentCore, Element element, Table table) {
        int iNumRows = table.numRows();
        for (int i10 = 0; i10 < iNumRows; i10++) {
            TableRow row = table.getRow(i10);
            Element elementCreateTableRow = this.textDocumentFacade.createTableRow();
            int iNumCells = row.numCells();
            for (int i11 = 0; i11 < iNumCells; i11++) {
                TableCell cell = row.getCell(i11);
                Element elementCreateTableCell = this.textDocumentFacade.createTableCell();
                if (i11 != 0) {
                    elementCreateTableCell.appendChild(this.textDocumentFacade.createText("\t"));
                }
                processCharacters(hWPFDocumentCore, table.getTableLevel(), cell, elementCreateTableCell);
                elementCreateTableRow.appendChild(elementCreateTableCell);
            }
            elementCreateTableRow.appendChild(this.textDocumentFacade.createText("\n"));
            element.appendChild(elementCreateTableRow);
        }
    }

    public void setOutputSummaryInformation(boolean z4) {
        this.outputSummaryInformation = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.hwpf.converter.AbstractWordConverter
    public void processImage(Element element, boolean z4, Picture picture, String str) {
    }

    public static String getText(File file) throws Exception {
        return getText(AbstractWordUtils.loadDoc(file));
    }

    public static String getText(HWPFDocumentCore hWPFDocumentCore) throws Exception {
        WordToTextConverter wordToTextConverter = new WordToTextConverter(DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument());
        wordToTextConverter.processDocument(hWPFDocumentCore);
        return wordToTextConverter.getText();
    }

    public WordToTextConverter(Document document) {
        this.noteCounters = new AtomicInteger(1);
        this.notes = null;
        this.outputSummaryInformation = false;
        this.textDocumentFacade = new TextDocumentFacade(document);
    }

    public String getText() throws Exception {
        StringWriter stringWriter = new StringWriter();
        DOMSource dOMSource = new DOMSource(getDocument());
        StreamResult streamResult = new StreamResult(stringWriter);
        Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
        transformerNewTransformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformerNewTransformer.setOutputProperty(OutputKeys.INDENT, "no");
        transformerNewTransformer.setOutputProperty("method", "text");
        transformerNewTransformer.transform(dOMSource, streamResult);
        return stringWriter.toString();
    }

    public WordToTextConverter(TextDocumentFacade textDocumentFacade) {
        this.noteCounters = new AtomicInteger(1);
        this.notes = null;
        this.outputSummaryInformation = false;
        this.textDocumentFacade = textDocumentFacade;
    }
}

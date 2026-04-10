package org.apache.poi.hslf.extractor;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.apache.poi.POIOLE2TextExtractor;
import org.apache.poi.hslf.HSLFSlideShow;
import org.apache.poi.hslf.model.Comment;
import org.apache.poi.hslf.model.HeadersFooters;
import org.apache.poi.hslf.model.MasterSheet;
import org.apache.poi.hslf.model.Notes;
import org.apache.poi.hslf.model.OLEShape;
import org.apache.poi.hslf.model.Shape;
import org.apache.poi.hslf.model.Slide;
import org.apache.poi.hslf.model.SlideMaster;
import org.apache.poi.hslf.model.TextRun;
import org.apache.poi.hslf.model.TextShape;
import org.apache.poi.hslf.usermodel.SlideShow;
import org.apache.poi.poifs.filesystem.DirectoryNode;
import org.apache.poi.poifs.filesystem.NPOIFSFileSystem;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;

/* JADX INFO: loaded from: classes7.dex */
public final class PowerPointExtractor extends POIOLE2TextExtractor {
    private boolean _commentsByDefault;
    private HSLFSlideShow _hslfshow;
    private boolean _masterByDefault;
    private boolean _notesByDefault;
    private SlideShow _show;
    private Slide[] _slides;
    private boolean _slidesByDefault;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public PowerPointExtractor(String str) throws IOException {
        this(new FileInputStream(str));
    }

    public static void main(String[] strArr) throws IOException {
        String str;
        boolean z4;
        if (strArr.length < 1) {
            PrintStream printStream = System.err;
            printStream.println("Useage:");
            printStream.println("\tPowerPointExtractor [-notes] <file>");
            System.exit(1);
        }
        boolean z7 = false;
        if (strArr.length > 1) {
            str = strArr[1];
            if (strArr.length > 2) {
                z4 = true;
                z7 = true;
            } else {
                z4 = false;
                z7 = true;
            }
        } else {
            str = strArr[0];
            z4 = false;
        }
        System.out.println(new PowerPointExtractor(str).getText(true, z7, z4, true));
    }

    private void textRunsToText(StringBuffer stringBuffer, TextRun[] textRunArr) {
        if (textRunArr == null) {
            return;
        }
        for (TextRun textRun : textRunArr) {
            if (textRun != null) {
                String text = textRun.getText();
                stringBuffer.append(text);
                if (!text.endsWith("\n")) {
                    stringBuffer.append("\n");
                }
            }
        }
    }

    public String getNotes() {
        return getText(false, true);
    }

    public List<OLEShape> getOLEShapes() {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        while (true) {
            Slide[] slideArr = this._slides;
            if (i10 >= slideArr.length) {
                return arrayList;
            }
            for (Shape shape : slideArr[i10].getShapes()) {
                if (shape instanceof OLEShape) {
                    arrayList.add((OLEShape) shape);
                }
            }
            i10++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.POITextExtractor
    public String getText() {
        return getText(this._slidesByDefault, this._notesByDefault, this._commentsByDefault, this._masterByDefault);
    }

    public void setCommentsByDefault(boolean z4) {
        this._commentsByDefault = z4;
    }

    public void setMasterByDefault(boolean z4) {
        this._masterByDefault = z4;
    }

    public void setNotesByDefault(boolean z4) {
        this._notesByDefault = z4;
    }

    public void setSlidesByDefault(boolean z4) {
        this._slidesByDefault = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public PowerPointExtractor(InputStream inputStream) throws IOException {
        this(new POIFSFileSystem(inputStream));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public String getText(boolean z4, boolean z7) {
        return getText(z4, z7, this._commentsByDefault, this._masterByDefault);
    }

    public PowerPointExtractor(POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(pOIFSFileSystem.getRoot());
    }

    public String getText(boolean z4, boolean z7, boolean z10, boolean z11) {
        StringBuffer stringBuffer = new StringBuffer();
        int i10 = 0;
        if (z4) {
            if (z11) {
                for (SlideMaster slideMaster : this._show.getSlidesMasters()) {
                    for (Shape shape : slideMaster.getShapes()) {
                        if ((shape instanceof TextShape) && !MasterSheet.isPlaceholder(shape)) {
                            String text = ((TextShape) shape).getText();
                            stringBuffer.append(text);
                            if (!text.endsWith("\n")) {
                                stringBuffer.append("\n");
                            }
                        }
                    }
                }
            }
            int i11 = 0;
            while (true) {
                Slide[] slideArr = this._slides;
                if (i11 >= slideArr.length) {
                    break;
                }
                Slide slide = slideArr[i11];
                HeadersFooters headersFooters = slide.getHeadersFooters();
                if (headersFooters != null && headersFooters.isHeaderVisible() && headersFooters.getHeaderText() != null) {
                    stringBuffer.append(headersFooters.getHeaderText() + "\n");
                }
                textRunsToText(stringBuffer, slide.getTextRuns());
                if (headersFooters != null && headersFooters.isFooterVisible() && headersFooters.getFooterText() != null) {
                    stringBuffer.append(headersFooters.getFooterText() + "\n");
                }
                if (z10) {
                    Comment[] comments = slide.getComments();
                    for (int i12 = 0; i12 < comments.length; i12++) {
                        stringBuffer.append(comments[i12].getAuthor() + " - " + comments[i12].getText() + "\n");
                    }
                }
                i11++;
            }
            if (z7) {
                stringBuffer.append("\n");
            }
        }
        if (z7) {
            HashSet hashSet = new HashSet();
            HeadersFooters notesHeadersFooters = this._show.getNotesHeadersFooters();
            while (true) {
                Slide[] slideArr2 = this._slides;
                if (i10 >= slideArr2.length) {
                    break;
                }
                Notes notesSheet = slideArr2[i10].getNotesSheet();
                if (notesSheet != null) {
                    Integer numValueOf = Integer.valueOf(notesSheet._getSheetNumber());
                    if (!hashSet.contains(numValueOf)) {
                        hashSet.add(numValueOf);
                        if (notesHeadersFooters != null && notesHeadersFooters.isHeaderVisible() && notesHeadersFooters.getHeaderText() != null) {
                            stringBuffer.append(notesHeadersFooters.getHeaderText() + "\n");
                        }
                        textRunsToText(stringBuffer, notesSheet.getTextRuns());
                        if (notesHeadersFooters != null && notesHeadersFooters.isFooterVisible() && notesHeadersFooters.getFooterText() != null) {
                            stringBuffer.append(notesHeadersFooters.getFooterText() + "\n");
                        }
                    }
                }
                i10++;
            }
        }
        return stringBuffer.toString();
    }

    public PowerPointExtractor(NPOIFSFileSystem nPOIFSFileSystem) throws IOException {
        this(nPOIFSFileSystem.getRoot());
    }

    public PowerPointExtractor(DirectoryNode directoryNode) throws IOException {
        this(new HSLFSlideShow(directoryNode));
    }

    @Deprecated
    public PowerPointExtractor(DirectoryNode directoryNode, POIFSFileSystem pOIFSFileSystem) throws IOException {
        this(new HSLFSlideShow(directoryNode, pOIFSFileSystem));
    }

    public PowerPointExtractor(HSLFSlideShow hSLFSlideShow) {
        super(hSLFSlideShow);
        this._slidesByDefault = true;
        this._notesByDefault = false;
        this._commentsByDefault = false;
        this._masterByDefault = false;
        this._hslfshow = hSLFSlideShow;
        SlideShow slideShow = new SlideShow(hSLFSlideShow);
        this._show = slideShow;
        this._slides = slideShow.getSlides();
    }
}

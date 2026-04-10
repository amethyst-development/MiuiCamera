package org.apache.poi.xslf.usermodel;

import org.apache.xmlbeans.XmlCursor;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRegularTextRun;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextLineBreak;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;

/* JADX INFO: loaded from: classes7.dex */
public class DrawingParagraph {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final CTTextParagraph f27293p;

    public DrawingParagraph(CTTextParagraph cTTextParagraph) {
        this.f27293p = cTTextParagraph;
    }

    public CharSequence getText() {
        StringBuilder sb2 = new StringBuilder();
        XmlCursor xmlCursorNewCursor = this.f27293p.newCursor();
        xmlCursorNewCursor.selectPath("./*");
        while (xmlCursorNewCursor.toNextSelection()) {
            XmlObject object = xmlCursorNewCursor.getObject();
            if (object instanceof CTRegularTextRun) {
                sb2.append(((CTRegularTextRun) object).getT());
            } else if (object instanceof CTTextLineBreak) {
                sb2.append('\n');
            }
        }
        xmlCursorNewCursor.dispose();
        return sb2;
    }
}

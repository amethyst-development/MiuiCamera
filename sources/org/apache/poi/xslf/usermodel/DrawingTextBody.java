package org.apache.poi.xslf.usermodel;

import java.util.List;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBody;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextParagraph;

/* JADX INFO: loaded from: classes7.dex */
public class DrawingTextBody {
    private final CTTextBody textBody;

    public DrawingTextBody(CTTextBody cTTextBody) {
        this.textBody = cTTextBody;
    }

    public DrawingParagraph[] getParagraphs() {
        List<CTTextParagraph> pList = this.textBody.getPList();
        int size = pList.size();
        DrawingParagraph[] drawingParagraphArr = new DrawingParagraph[size];
        for (int i10 = 0; i10 < size; i10++) {
            drawingParagraphArr[i10] = new DrawingParagraph(pList.get(i10));
        }
        return drawingParagraphArr;
    }
}

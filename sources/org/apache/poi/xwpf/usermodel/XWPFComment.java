package org.apache.poi.xwpf.usermodel;

import java.util.Iterator;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTComment;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTP;

/* JADX INFO: loaded from: classes7.dex */
public class XWPFComment {
    protected String author;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    protected String f27295id;
    protected StringBuffer text = new StringBuffer();

    public XWPFComment(CTComment cTComment, XWPFDocument xWPFDocument) {
        this.f27295id = cTComment.getId().toString();
        this.author = cTComment.getAuthor();
        Iterator<CTP> it = cTComment.getPList().iterator();
        while (it.hasNext()) {
            this.text.append(new XWPFParagraph(it.next(), xWPFDocument).getText());
        }
    }

    public String getAuthor() {
        return this.author;
    }

    public String getId() {
        return this.f27295id;
    }

    public String getText() {
        return this.text.toString();
    }
}

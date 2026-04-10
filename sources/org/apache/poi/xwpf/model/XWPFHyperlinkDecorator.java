package org.apache.poi.xwpf.model;

import java.util.Iterator;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTHyperlink;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTR;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTText;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public class XWPFHyperlinkDecorator extends XWPFParagraphDecorator {
    private StringBuffer hyperlinkText;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XWPFHyperlinkDecorator(XWPFParagraphDecorator xWPFParagraphDecorator, boolean z4) {
        this(xWPFParagraphDecorator.paragraph, xWPFParagraphDecorator, z4);
    }

    @Override // org.apache.poi.xwpf.model.XWPFParagraphDecorator
    public String getText() {
        return super.getText() + ((Object) this.hyperlinkText);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public XWPFHyperlinkDecorator(XWPFParagraph xWPFParagraph, XWPFParagraphDecorator xWPFParagraphDecorator, boolean z4) {
        super(xWPFParagraph, xWPFParagraphDecorator);
        this.hyperlinkText = new StringBuffer();
        for (CTHyperlink cTHyperlink : this.paragraph.getCTP().getHyperlinkList()) {
            Iterator<CTR> it = cTHyperlink.getRList().iterator();
            while (it.hasNext()) {
                Iterator<CTText> it2 = it.next().getTList().iterator();
                while (it2.hasNext()) {
                    this.hyperlinkText.append(it2.next().getStringValue());
                }
            }
            if (z4 && this.paragraph.getDocument().getHyperlinkByID(cTHyperlink.getId()) != null) {
                this.hyperlinkText.append(" <" + this.paragraph.getDocument().getHyperlinkByID(cTHyperlink.getId()).getURL() + ">");
            }
        }
    }
}

package org.apache.poi.xssf.usermodel;

import Cj.d;
import java.math.BigInteger;
import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.RichTextString;
import org.apache.poi.ss.util.CellReference;
import org.apache.poi.xssf.model.CommentsTable;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTComment;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFComment implements Comment {
    private final CTComment _comment;
    private final CommentsTable _comments;
    private XSSFRichTextString _str;
    private final d _vmlShape;

    public XSSFComment(CommentsTable commentsTable, CTComment cTComment, d dVar) {
        this._comment = cTComment;
        this._comments = commentsTable;
        this._vmlShape = dVar;
    }

    @Override // org.apache.poi.ss.usermodel.Comment
    public String getAuthor() {
        return this._comments.getAuthor((int) this._comment.getAuthorId());
    }

    public CTComment getCTComment() {
        return this._comment;
    }

    public d getCTShape() {
        return this._vmlShape;
    }

    @Override // org.apache.poi.ss.usermodel.Comment
    public int getColumn() {
        return new CellReference(this._comment.getRef()).getCol();
    }

    @Override // org.apache.poi.ss.usermodel.Comment
    public int getRow() {
        return new CellReference(this._comment.getRef()).getRow();
    }

    @Override // org.apache.poi.ss.usermodel.Comment
    public boolean isVisible() {
        String style;
        d dVar = this._vmlShape;
        return (dVar == null || (style = dVar.getStyle()) == null || style.indexOf("visibility:visible") == -1) ? false : true;
    }

    @Override // org.apache.poi.ss.usermodel.Comment
    public void setAuthor(String str) {
        this._comment.setAuthorId(this._comments.findAuthor(str));
    }

    @Override // org.apache.poi.ss.usermodel.Comment
    public void setColumn(int i10) {
        String ref = this._comment.getRef();
        this._comment.setRef(new CellReference(getRow(), i10).formatAsString());
        this._comments.referenceUpdated(ref, this._comment);
        d dVar = this._vmlShape;
        if (dVar == null) {
            return;
        }
        dVar.g();
        new BigInteger(String.valueOf(i10));
        throw null;
    }

    @Override // org.apache.poi.ss.usermodel.Comment
    public void setRow(int i10) {
        String ref = this._comment.getRef();
        this._comment.setRef(new CellReference(i10, getColumn()).formatAsString());
        this._comments.referenceUpdated(ref, this._comment);
        d dVar = this._vmlShape;
        if (dVar == null) {
            return;
        }
        dVar.g();
        new BigInteger(String.valueOf(i10));
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.usermodel.Comment
    public void setString(RichTextString richTextString) {
        if (!(richTextString instanceof XSSFRichTextString)) {
            throw new IllegalArgumentException("Only XSSFRichTextString argument is supported");
        }
        XSSFRichTextString xSSFRichTextString = (XSSFRichTextString) richTextString;
        this._str = xSSFRichTextString;
        this._comment.setText(xSSFRichTextString.getCTRst());
    }

    @Override // org.apache.poi.ss.usermodel.Comment
    public void setVisible(boolean z4) {
        d dVar = this._vmlShape;
        if (dVar != null) {
            dVar.j();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getString()Lorg/apache/poi/ss/usermodel/RichTextString; */
    @Override // org.apache.poi.ss.usermodel.Comment
    public XSSFRichTextString getString() {
        if (this._str == null && this._comment.getText() != null) {
            this._str = new XSSFRichTextString(this._comment.getText());
        }
        return this._str;
    }

    public void setString(String str) {
        setString(new XSSFRichTextString(str));
    }
}

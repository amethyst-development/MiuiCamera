package org.apache.poi.xssf.model;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.xssf.usermodel.XSSFComment;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTComment;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTCommentList;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTComments;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CommentsDocument;

/* JADX INFO: loaded from: classes7.dex */
public class CommentsTable extends POIXMLDocumentPart {
    private Map<String, CTComment> commentRefs;
    private CTComments comments;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CommentsTable() {
        CTComments cTCommentsNewInstance = CTComments.Factory.newInstance();
        this.comments = cTCommentsNewInstance;
        cTCommentsNewInstance.addNewCommentList();
        this.comments.addNewAuthors().addAuthor("");
    }

    private int addNewAuthor(String str) {
        int iSizeOfAuthorArray = this.comments.getAuthors().sizeOfAuthorArray();
        this.comments.getAuthors().insertAuthor(iSizeOfAuthorArray, str);
        return iSizeOfAuthorArray;
    }

    @Override // org.apache.poi.POIXMLDocumentPart
    public void commit() throws IOException {
        OutputStream outputStream = getPackagePart().getOutputStream();
        writeTo(outputStream);
        outputStream.close();
    }

    public int findAuthor(String str) {
        for (int i10 = 0; i10 < this.comments.getAuthors().sizeOfAuthorArray(); i10++) {
            if (this.comments.getAuthors().getAuthorArray(i10).equals(str)) {
                return i10;
            }
        }
        return addNewAuthor(str);
    }

    public XSSFComment findCellComment(String str) {
        CTComment cTComment = getCTComment(str);
        if (cTComment == null) {
            return null;
        }
        return new XSSFComment(this, cTComment, null);
    }

    public String getAuthor(long j10) {
        return this.comments.getAuthors().getAuthorArray((int) j10);
    }

    public CTComment getCTComment(String str) {
        if (this.commentRefs == null) {
            this.commentRefs = new HashMap();
            for (CTComment cTComment : this.comments.getCommentList().getCommentArray()) {
                this.commentRefs.put(cTComment.getRef(), cTComment);
            }
        }
        return this.commentRefs.get(str);
    }

    public CTComments getCTComments() {
        return this.comments;
    }

    public int getNumberOfAuthors() {
        return this.comments.getAuthors().sizeOfAuthorArray();
    }

    public int getNumberOfComments() {
        return this.comments.getCommentList().sizeOfCommentArray();
    }

    public CTComment newComment() {
        CTComment cTCommentAddNewComment = this.comments.getCommentList().addNewComment();
        cTCommentAddNewComment.setRef("A1");
        cTCommentAddNewComment.setAuthorId(0L);
        Map<String, CTComment> map = this.commentRefs;
        if (map != null) {
            map.put(cTCommentAddNewComment.getRef(), cTCommentAddNewComment);
        }
        return cTCommentAddNewComment;
    }

    public void readFrom(InputStream inputStream) throws IOException {
        try {
            this.comments = CommentsDocument.Factory.parse(inputStream).getComments();
        } catch (XmlException e) {
            throw new IOException(e.getLocalizedMessage());
        }
    }

    public void referenceUpdated(String str, CTComment cTComment) {
        Map<String, CTComment> map = this.commentRefs;
        if (map != null) {
            map.remove(str);
            this.commentRefs.put(cTComment.getRef(), cTComment);
        }
    }

    public boolean removeComment(String str) {
        CTCommentList commentList = this.comments.getCommentList();
        if (commentList != null) {
            for (int i10 = 0; i10 < commentList.sizeOfCommentArray(); i10++) {
                if (str.equals(commentList.getCommentArray(i10).getRef())) {
                    commentList.removeComment(i10);
                    Map<String, CTComment> map = this.commentRefs;
                    if (map == null) {
                        return true;
                    }
                    map.remove(str);
                    return true;
                }
            }
        }
        return false;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        CommentsDocument commentsDocumentNewInstance = CommentsDocument.Factory.newInstance();
        commentsDocumentNewInstance.setComments(this.comments);
        commentsDocumentNewInstance.save(outputStream, POIXMLDocumentPart.DEFAULT_XML_OPTIONS);
    }

    public CommentsTable(PackagePart packagePart, PackageRelationship packageRelationship) throws IOException {
        super(packagePart, packageRelationship);
        readFrom(packagePart.getInputStream());
    }
}

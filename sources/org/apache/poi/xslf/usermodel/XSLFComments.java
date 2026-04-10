package org.apache.poi.xslf.usermodel;

import java.io.IOException;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.presentationml.x2006.main.CTComment;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentList;
import org.openxmlformats.schemas.presentationml.x2006.main.CmLstDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFComments extends POIXMLDocumentPart {
    private final CTCommentList _comments;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSLFComments() {
        this._comments = CmLstDocument.Factory.newInstance().addNewCmLst();
    }

    public CTCommentList getCTCommentsList() {
        return this._comments;
    }

    public CTComment getCommentAt(int i10) {
        return this._comments.getCmList().get(i10);
    }

    public int getNumberOfComments() {
        return this._comments.sizeOfCmArray();
    }

    public XSLFComments(PackagePart packagePart, PackageRelationship packageRelationship) throws XmlException, IOException {
        super(packagePart, packageRelationship);
        this._comments = CmLstDocument.Factory.parse(getPackagePart().getInputStream()).getCmLst();
    }
}

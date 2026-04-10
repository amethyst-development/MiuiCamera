package org.apache.poi.xslf.usermodel;

import java.io.IOException;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthor;
import org.openxmlformats.schemas.presentationml.x2006.main.CTCommentAuthorList;
import org.openxmlformats.schemas.presentationml.x2006.main.CmAuthorLstDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFCommentAuthors extends POIXMLDocumentPart {
    private final CTCommentAuthorList _authors;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSLFCommentAuthors() {
        this._authors = CmAuthorLstDocument.Factory.newInstance().addNewCmAuthorLst();
    }

    public CTCommentAuthor getAuthorById(long j10) {
        for (CTCommentAuthor cTCommentAuthor : this._authors.getCmAuthorList()) {
            if (cTCommentAuthor.getId() == j10) {
                return cTCommentAuthor;
            }
        }
        return null;
    }

    public CTCommentAuthorList getCTCommentAuthorsList() {
        return this._authors;
    }

    public XSLFCommentAuthors(PackagePart packagePart, PackageRelationship packageRelationship) throws XmlException, IOException {
        super(packagePart, packageRelationship);
        this._authors = CmAuthorLstDocument.Factory.parse(getPackagePart().getInputStream()).getCmAuthorLst();
    }
}

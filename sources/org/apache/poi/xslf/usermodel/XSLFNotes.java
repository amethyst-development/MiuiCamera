package org.apache.poi.xslf.usermodel;

import java.io.IOException;
import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.xmlbeans.XmlException;
import org.openxmlformats.schemas.presentationml.x2006.main.CTNotesSlide;
import org.openxmlformats.schemas.presentationml.x2006.main.NotesDocument;

/* JADX INFO: loaded from: classes7.dex */
public final class XSLFNotes extends XSLFSheet {
    private CTNotesSlide _notes;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSLFNotes() {
        CTNotesSlide cTNotesSlidePrototype = prototype();
        this._notes = cTNotesSlidePrototype;
        setCommonSlideData(cTNotesSlidePrototype.getCSld());
    }

    private static CTNotesSlide prototype() {
        CTNotesSlide cTNotesSlideNewInstance = CTNotesSlide.Factory.newInstance();
        cTNotesSlideNewInstance.addNewCSld();
        return cTNotesSlideNewInstance;
    }

    @Override // org.apache.poi.xslf.usermodel.XSLFSheet
    public String getRootElementName() {
        return "notes";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getMasterSheet()Lorg/apache/poi/xslf/usermodel/XSLFSheet; */
    @Override // org.apache.poi.xslf.usermodel.XSLFSheet
    public XSLFNotesMaster getMasterSheet() {
        for (POIXMLDocumentPart pOIXMLDocumentPart : getRelations()) {
            if (pOIXMLDocumentPart instanceof XSLFNotesMaster) {
                return (XSLFNotesMaster) pOIXMLDocumentPart;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getXmlObject()Lorg/apache/xmlbeans/XmlObject; */
    @Override // org.apache.poi.xslf.usermodel.XSLFSheet
    public CTNotesSlide getXmlObject() {
        return this._notes;
    }

    public XSLFNotes(PackagePart packagePart, PackageRelationship packageRelationship) throws XmlException, IOException {
        super(packagePart, packageRelationship);
        CTNotesSlide notes = NotesDocument.Factory.parse(getPackagePart().getInputStream()).getNotes();
        this._notes = notes;
        setCommonSlideData(notes.getCSld());
    }
}

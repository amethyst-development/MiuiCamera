package org.apache.poi.xssf.usermodel;

import org.apache.poi.POIXMLDocumentPart;
import org.apache.poi.POIXMLException;
import org.apache.poi.POIXMLFactory;
import org.apache.poi.POIXMLRelation;
import org.apache.poi.openxml4j.opc.PackagePart;
import org.apache.poi.openxml4j.opc.PackageRelationship;
import org.apache.poi.util.POILogFactory;
import org.apache.poi.util.POILogger;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFFactory extends POIXMLFactory {
    private static final POILogger logger = POILogFactory.getLogger(XSSFFactory.class);
    private static final XSSFFactory inst = new XSSFFactory();

    private XSSFFactory() {
    }

    public static XSSFFactory getInstance() {
        return inst;
    }

    @Override // org.apache.poi.POIXMLFactory
    public POIXMLDocumentPart createDocumentPart(POIXMLDocumentPart pOIXMLDocumentPart, PackageRelationship packageRelationship, PackagePart packagePart) {
        XSSFRelation xSSFRelation = XSSFRelation.getInstance(packageRelationship.getRelationshipType());
        if (xSSFRelation != null && xSSFRelation.getRelationClass() != null) {
            try {
                return xSSFRelation.getRelationClass().getDeclaredConstructor(PackagePart.class, PackageRelationship.class).newInstance(packagePart, packageRelationship);
            } catch (Exception e) {
                throw new POIXMLException(e);
            }
        }
        logger.log(1, "using default POIXMLDocumentPart for " + packageRelationship.getRelationshipType());
        return new POIXMLDocumentPart(packagePart, packageRelationship);
    }

    @Override // org.apache.poi.POIXMLFactory
    public POIXMLDocumentPart newDocumentPart(POIXMLRelation pOIXMLRelation) {
        try {
            return pOIXMLRelation.getRelationClass().getDeclaredConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new POIXMLException(e);
        }
    }
}

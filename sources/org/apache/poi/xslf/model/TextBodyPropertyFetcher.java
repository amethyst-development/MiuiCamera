package org.apache.poi.xslf.model;

import org.apache.poi.xslf.usermodel.XSLFSimpleShape;
import org.apache.xmlbeans.XmlObject;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextBodyProperties;

/* JADX INFO: loaded from: classes7.dex */
public abstract class TextBodyPropertyFetcher<T> extends PropertyFetcher<T> {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.xslf.model.PropertyFetcher
    public boolean fetch(XSLFSimpleShape xSLFSimpleShape) {
        XmlObject[] xmlObjectArrSelectPath = xSLFSimpleShape.getXmlObject().selectPath("declare namespace p='http://schemas.openxmlformats.org/presentationml/2006/main' declare namespace a='http://schemas.openxmlformats.org/drawingml/2006/main' .//p:txBody/a:bodyPr");
        if (xmlObjectArrSelectPath.length == 1) {
            return fetch((CTTextBodyProperties) xmlObjectArrSelectPath[0]);
        }
        return false;
    }

    public abstract boolean fetch(CTTextBodyProperties cTTextBodyProperties);
}

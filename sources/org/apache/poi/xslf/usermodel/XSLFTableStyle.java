package org.apache.poi.xslf.usermodel;

import org.openxmlformats.schemas.drawingml.x2006.main.CTTableStyle;

/* JADX INFO: loaded from: classes7.dex */
public class XSLFTableStyle {
    private CTTableStyle _tblStyle;

    public XSLFTableStyle(CTTableStyle cTTableStyle) {
        this._tblStyle = cTTableStyle;
    }

    public String getStyleId() {
        return this._tblStyle.getStyleId();
    }

    public String getStyleName() {
        return this._tblStyle.getStyleName();
    }

    public CTTableStyle getXmlObject() {
        return this._tblStyle;
    }
}

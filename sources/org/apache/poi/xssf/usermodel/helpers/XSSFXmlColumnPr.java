package org.apache.poi.xssf.usermodel.helpers;

import A3.H2;
import org.apache.poi.xssf.usermodel.XSSFTable;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTTableColumn;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTXmlColumnPr;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STXmlDataType;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFXmlColumnPr {
    private CTTableColumn ctTableColumn;
    private CTXmlColumnPr ctXmlColumnPr;
    private XSSFTable table;

    public XSSFXmlColumnPr(XSSFTable xSSFTable, CTTableColumn cTTableColumn, CTXmlColumnPr cTXmlColumnPr) {
        this.table = xSSFTable;
        this.ctTableColumn = cTTableColumn;
        this.ctXmlColumnPr = cTXmlColumnPr;
    }

    public long getId() {
        return this.ctTableColumn.getId();
    }

    public String getLocalXPath() {
        String[] strArrSplit = this.ctXmlColumnPr.getXpath().split("/");
        String string = "";
        for (int length = this.table.getCommonXpath().split("/").length - 1; length < strArrSplit.length; length++) {
            StringBuilder sbI = H2.i(string, "/");
            sbI.append(strArrSplit[length]);
            string = sbI.toString();
        }
        return string;
    }

    public long getMapId() {
        return this.ctXmlColumnPr.getMapId();
    }

    public String getXPath() {
        return this.ctXmlColumnPr.getXpath();
    }

    public STXmlDataType.Enum getXmlDataType() {
        return this.ctXmlColumnPr.getXmlDataType();
    }
}

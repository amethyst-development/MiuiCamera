package org.apache.poi.xssf.usermodel;

import A.P;
import A.Q;
import K2.j;
import Mf.f;
import org.apache.poi.ss.formula.FormulaParser;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.usermodel.Name;
import org.apache.poi.ss.util.AreaReference;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.CTDefinedName;

/* JADX INFO: loaded from: classes7.dex */
public final class XSSFName implements Name {
    public static final String BUILTIN_CONSOLIDATE_AREA = "_xlnm.Consolidate_Area";
    public static final String BUILTIN_CRITERIA = "_xlnm.Criteria:";
    public static final String BUILTIN_DATABASE = "_xlnm.Database";
    public static final String BUILTIN_EXTRACT = "_xlnm.Extract:";
    public static final String BUILTIN_FILTER_DB = "_xlnm._FilterDatabase";
    public static final String BUILTIN_PRINT_AREA = "_xlnm.Print_Area";
    public static final String BUILTIN_PRINT_TITLE = "_xlnm.Print_Titles";
    public static final String BUILTIN_SHEET_TITLE = "_xlnm.Sheet_Title";
    private CTDefinedName _ctName;
    private XSSFWorkbook _workbook;

    public XSSFName(CTDefinedName cTDefinedName, XSSFWorkbook xSSFWorkbook) {
        this._workbook = xSSFWorkbook;
        this._ctName = cTDefinedName;
    }

    private static void validateName(String str) {
        if (str.length() == 0) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        char cCharAt = str.charAt(0);
        if ((cCharAt != '_' && !Character.isLetter(cCharAt)) || str.indexOf(32) != -1) {
            throw new IllegalArgumentException(Q.e("Invalid name: '", str, "'; Names must begin with a letter or underscore and not contain spaces"));
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof XSSFName) {
            return this._ctName.toString().equals(((XSSFName) obj).getCTName().toString());
        }
        return false;
    }

    public CTDefinedName getCTName() {
        return this._ctName;
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public String getComment() {
        return this._ctName.getComment();
    }

    public boolean getFunction() {
        return this._ctName.getFunction();
    }

    public int getFunctionGroupId() {
        return (int) this._ctName.getFunctionGroupId();
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public String getNameName() {
        return this._ctName.getName();
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public String getRefersToFormula() {
        String stringValue = this._ctName.getStringValue();
        if (stringValue == null || stringValue.length() < 1) {
            return null;
        }
        return stringValue;
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public int getSheetIndex() {
        if (this._ctName.isSetLocalSheetId()) {
            return (int) this._ctName.getLocalSheetId();
        }
        return -1;
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public String getSheetName() {
        if (!this._ctName.isSetLocalSheetId()) {
            return new AreaReference(getRefersToFormula()).getFirstCell().getSheetName();
        }
        return this._workbook.getSheetName((int) this._ctName.getLocalSheetId());
    }

    public int hashCode() {
        return this._ctName.toString().hashCode();
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public boolean isDeleted() {
        String refersToFormula = getRefersToFormula();
        if (refersToFormula == null) {
            return false;
        }
        return Ptg.doesFormulaReferToDeletedCell(FormulaParser.parse(refersToFormula, XSSFEvaluationWorkbook.create(this._workbook), 4, getSheetIndex()));
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public boolean isFunctionName() {
        return getFunction();
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public void setComment(String str) {
        this._ctName.setComment(str);
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public void setFunction(boolean z4) {
        this._ctName.setFunction(z4);
    }

    public void setFunctionGroupId(int i10) {
        this._ctName.setFunctionGroupId(i10);
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public void setNameName(String str) {
        validateName(str);
        int sheetIndex = getSheetIndex();
        for (int i10 = 0; i10 < this._workbook.getNumberOfNames(); i10++) {
            XSSFName nameAt = this._workbook.getNameAt(i10);
            if (nameAt != this && str.equalsIgnoreCase(nameAt.getNameName()) && sheetIndex == nameAt.getSheetIndex()) {
                throw new IllegalArgumentException(P.f(new StringBuilder("The "), sheetIndex == -1 ? "workbook" : "sheet", " already contains this name: ", str));
            }
        }
        this._ctName.setName(str);
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public void setRefersToFormula(String str) {
        FormulaParser.parse(str, XSSFEvaluationWorkbook.create(this._workbook), 4, getSheetIndex());
        this._ctName.setStringValue(str);
    }

    @Override // org.apache.poi.ss.usermodel.Name
    public void setSheetIndex(int i10) {
        int numberOfSheets = this._workbook.getNumberOfSheets() - 1;
        if (i10 < -1 || i10 > numberOfSheets) {
            StringBuilder sbG = f.g(i10, "Sheet index (", ") is out of range");
            sbG.append(numberOfSheets == -1 ? "" : j.g(numberOfSheets, " (0..", ")"));
            throw new IllegalArgumentException(sbG.toString());
        }
        if (i10 != -1) {
            this._ctName.setLocalSheetId(i10);
        } else if (this._ctName.isSetLocalSheetId()) {
            this._ctName.unsetLocalSheetId();
        }
    }
}

package org.apache.poi.xssf.usermodel;

import com.xiaomi.onetrack.util.ab;
import java.util.Arrays;
import org.apache.poi.ss.usermodel.DataValidationConstraint;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataValidationOperator;
import org.openxmlformats.schemas.spreadsheetml.x2006.main.STDataValidationType;

/* JADX INFO: loaded from: classes7.dex */
public class XSSFDataValidationConstraint implements DataValidationConstraint {
    private String[] explicitListOfValues;
    private String formula1;
    private String formula2;
    private int operator;
    private int validationType;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public XSSFDataValidationConstraint(String[] strArr) {
        this.validationType = -1;
        this.operator = -1;
        if (strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException("List validation with explicit values must specify at least one value");
        }
        this.validationType = 3;
        setExplicitListValues(strArr);
        validate();
    }

    @Override // org.apache.poi.ss.usermodel.DataValidationConstraint
    public String[] getExplicitListValues() {
        return this.explicitListOfValues;
    }

    @Override // org.apache.poi.ss.usermodel.DataValidationConstraint
    public String getFormula1() {
        return this.formula1;
    }

    @Override // org.apache.poi.ss.usermodel.DataValidationConstraint
    public String getFormula2() {
        return this.formula2;
    }

    @Override // org.apache.poi.ss.usermodel.DataValidationConstraint
    public int getOperator() {
        return this.operator;
    }

    @Override // org.apache.poi.ss.usermodel.DataValidationConstraint
    public int getValidationType() {
        return this.validationType;
    }

    public boolean isFormulaEmpty(String str) {
        return str == null || str.trim().length() == 0;
    }

    public String prettyPrint() {
        StringBuilder sb2 = new StringBuilder();
        STDataValidationType.Enum r12 = XSSFDataValidation.validationTypeMappings.get(Integer.valueOf(this.validationType));
        STDataValidationOperator.Enum r22 = XSSFDataValidation.operatorTypeMappings.get(Integer.valueOf(this.operator));
        sb2.append(r12);
        sb2.append(' ');
        int i10 = this.validationType;
        if (i10 != 0) {
            if (i10 != 3 && i10 != 0 && i10 != 7) {
                sb2.append(ab.b);
                sb2.append(r22);
                sb2.append(", ");
            }
            if (this.validationType != 3 || this.explicitListOfValues == null) {
                sb2.append("");
                sb2.append(this.formula1);
                sb2.append(" ");
            } else {
                sb2.append("");
                sb2.append(Arrays.asList(this.explicitListOfValues));
                sb2.append(" ");
            }
            if (this.formula2 != null) {
                sb2.append("");
                sb2.append(this.formula2);
                sb2.append(" ");
            }
        }
        return sb2.toString();
    }

    public String removeLeadingEquals(String str) {
        return (!isFormulaEmpty(str) && str.charAt(0) == '=') ? str.substring(1) : str;
    }

    @Override // org.apache.poi.ss.usermodel.DataValidationConstraint
    public void setExplicitListValues(String[] strArr) {
        this.explicitListOfValues = strArr;
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        StringBuilder sb2 = new StringBuilder("\"");
        for (String str : strArr) {
            if (sb2.length() > 1) {
                sb2.append(ab.b);
            }
            sb2.append(str);
        }
        sb2.append("\"");
        setFormula1(sb2.toString());
    }

    @Override // org.apache.poi.ss.usermodel.DataValidationConstraint
    public void setFormula1(String str) {
        this.formula1 = removeLeadingEquals(str);
    }

    @Override // org.apache.poi.ss.usermodel.DataValidationConstraint
    public void setFormula2(String str) {
        this.formula2 = removeLeadingEquals(str);
    }

    @Override // org.apache.poi.ss.usermodel.DataValidationConstraint
    public void setOperator(int i10) {
        this.operator = i10;
    }

    public void validate() {
        int i10 = this.validationType;
        if (i10 == 0) {
            return;
        }
        if (i10 == 3) {
            if (isFormulaEmpty(this.formula1)) {
                throw new IllegalArgumentException("A valid formula or a list of values must be specified for list validation.");
            }
            return;
        }
        if (isFormulaEmpty(this.formula1)) {
            throw new IllegalArgumentException("Formula is not specified. Formula is required for all validation types except explicit list validation.");
        }
        if (this.validationType != 7) {
            int i11 = this.operator;
            if (i11 == -1) {
                throw new IllegalArgumentException("This validation type requires an operator to be specified.");
            }
            if ((i11 == 0 || i11 == 1) && isFormulaEmpty(this.formula2)) {
                throw new IllegalArgumentException("Between and not between comparisons require two formulae to be specified.");
            }
        }
    }

    public XSSFDataValidationConstraint(int i10, String str) {
        this.validationType = -1;
        this.operator = -1;
        setFormula1(str);
        this.validationType = i10;
        validate();
    }

    public XSSFDataValidationConstraint(int i10, int i11, String str) {
        this.validationType = -1;
        this.operator = -1;
        setFormula1(str);
        this.validationType = i10;
        this.operator = i11;
        validate();
    }

    public XSSFDataValidationConstraint(int i10, int i11, String str, String str2) {
        this.validationType = -1;
        this.operator = -1;
        setFormula1(str);
        setFormula2(str2);
        this.validationType = i10;
        this.operator = i11;
        validate();
        if (3 == i10) {
            this.explicitListOfValues = str.split(ab.b);
        }
    }
}

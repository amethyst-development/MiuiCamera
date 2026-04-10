package org.apache.poi.ss.formula.eval;

import A.X;
import K2.j;
import org.apache.poi.ss.usermodel.ErrorConstants;

/* JADX INFO: loaded from: classes7.dex */
public final class ErrorEval implements ValueEval {
    private static final ErrorConstants EC = null;
    private static final int FUNCTION_NOT_IMPLEMENTED_CODE = -30;
    private int _errorCode;
    public static final ErrorEval NULL_INTERSECTION = new ErrorEval(0);
    public static final ErrorEval DIV_ZERO = new ErrorEval(7);
    public static final ErrorEval VALUE_INVALID = new ErrorEval(15);
    public static final ErrorEval REF_INVALID = new ErrorEval(23);
    public static final ErrorEval NAME_INVALID = new ErrorEval(29);
    public static final ErrorEval NUM_ERROR = new ErrorEval(36);
    public static final ErrorEval NA = new ErrorEval(42);
    private static final int CIRCULAR_REF_ERROR_CODE = -60;
    public static final ErrorEval CIRCULAR_REF_ERROR = new ErrorEval(CIRCULAR_REF_ERROR_CODE);

    private ErrorEval(int i10) {
        this._errorCode = i10;
    }

    public static String getText(int i10) {
        return ErrorConstants.isValidCode(i10) ? ErrorConstants.getText(i10) : i10 != CIRCULAR_REF_ERROR_CODE ? i10 != FUNCTION_NOT_IMPLEMENTED_CODE ? j.g(i10, "~non~std~err(", ")~") : "~FUNCTION~NOT~IMPLEMENTED~" : "~CIRCULAR~REF~";
    }

    public static ErrorEval valueOf(int i10) {
        if (i10 == CIRCULAR_REF_ERROR_CODE) {
            return CIRCULAR_REF_ERROR;
        }
        if (i10 == 0) {
            return NULL_INTERSECTION;
        }
        if (i10 == 7) {
            return DIV_ZERO;
        }
        if (i10 == 15) {
            return VALUE_INVALID;
        }
        if (i10 == 23) {
            return REF_INVALID;
        }
        if (i10 == 29) {
            return NAME_INVALID;
        }
        if (i10 == 36) {
            return NUM_ERROR;
        }
        if (i10 == 42) {
            return NA;
        }
        throw new RuntimeException(j.g(i10, "Unexpected error code (", ")"));
    }

    public int getErrorCode() {
        return this._errorCode;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer(64);
        X.l(ErrorEval.class, stringBuffer, " [");
        stringBuffer.append(getText(this._errorCode));
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}

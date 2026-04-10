package org.apache.poi.ss.formula.ptg;

import A.C0542c0;
import K2.j;
import org.apache.poi.ss.formula.function.FunctionMetadata;
import org.apache.poi.ss.formula.function.FunctionMetadataRegistry;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractFunctionPtg extends OperationPtg {
    private static final short FUNCTION_INDEX_EXTERNAL = 255;
    public static final String FUNCTION_NAME_IF = "IF";
    private final short _functionIndex;
    private final byte _numberOfArgs;
    private final byte[] paramClass;
    private final byte returnClass;

    public AbstractFunctionPtg(int i10, int i11, byte[] bArr, int i12) {
        this._numberOfArgs = (byte) i12;
        this._functionIndex = (short) i10;
        this.returnClass = (byte) i11;
        this.paramClass = bArr;
    }

    private static void appendArgs(StringBuilder sb2, int i10, String[] strArr) {
        sb2.append('(');
        for (int i11 = i10; i11 < strArr.length; i11++) {
            if (i11 > i10) {
                sb2.append(',');
            }
            sb2.append(strArr[i11]);
        }
        sb2.append(")");
    }

    public static final boolean isBuiltInFunctionName(String str) {
        return FunctionMetadataRegistry.lookupIndexByName(str.toUpperCase()) >= 0;
    }

    public static short lookupIndex(String str) {
        short sLookupIndexByName = FunctionMetadataRegistry.lookupIndexByName(str.toUpperCase());
        if (sLookupIndexByName < 0) {
            return (short) 255;
        }
        return sLookupIndexByName;
    }

    @Override // org.apache.poi.ss.formula.ptg.OperationPtg, org.apache.poi.ss.formula.ptg.Ptg
    public byte getDefaultOperandClass() {
        return this.returnClass;
    }

    public final short getFunctionIndex() {
        return this._functionIndex;
    }

    public final String getName() {
        return lookupName(this._functionIndex);
    }

    @Override // org.apache.poi.ss.formula.ptg.OperationPtg
    public final int getNumberOfOperands() {
        return this._numberOfArgs;
    }

    public final byte getParameterClass(int i10) {
        byte[] bArr = this.paramClass;
        return i10 >= bArr.length ? bArr[bArr.length - 1] : bArr[i10];
    }

    @Override // org.apache.poi.ss.formula.ptg.Ptg
    public abstract int getSize();

    @Override // org.apache.poi.ss.formula.ptg.Ptg
    public final boolean isBaseToken() {
        return false;
    }

    public final boolean isExternalFunction() {
        return this._functionIndex == 255;
    }

    public final String lookupName(short s9) {
        if (s9 == 255) {
            return "#external#";
        }
        FunctionMetadata functionByIndex = FunctionMetadataRegistry.getFunctionByIndex(s9);
        if (functionByIndex != null) {
            return functionByIndex.getName();
        }
        throw new RuntimeException(j.g(s9, "bad function index (", ")"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.apache.poi.ss.formula.ptg.Ptg
    public final String toFormulaString() {
        return getName();
    }

    @Override // org.apache.poi.ss.formula.ptg.Ptg
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(getClass().getName());
        sb2.append(" [");
        sb2.append(lookupName(this._functionIndex));
        sb2.append(" nArgs=");
        return C0542c0.k(sb2, "]", this._numberOfArgs);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // org.apache.poi.ss.formula.ptg.OperationPtg
    public String toFormulaString(String[] strArr) {
        StringBuilder sb2 = new StringBuilder();
        if (isExternalFunction()) {
            sb2.append(strArr[0]);
            appendArgs(sb2, 1, strArr);
        } else {
            sb2.append(getName());
            appendArgs(sb2, 0, strArr);
        }
        return sb2.toString();
    }
}

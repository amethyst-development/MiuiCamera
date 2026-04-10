package org.apache.poi.ss.formula.ptg;

import com.xiaomi.camera.cloudfilter.entity.CloudFilterItem;

/* JADX INFO: loaded from: classes7.dex */
public final class MultiplyPtg extends ValueOperatorPtg {
    public static final ValueOperatorPtg instance = new MultiplyPtg();
    public static final byte sid = 5;

    private MultiplyPtg() {
    }

    @Override // org.apache.poi.ss.formula.ptg.OperationPtg
    public int getNumberOfOperands() {
        return 2;
    }

    @Override // org.apache.poi.ss.formula.ptg.ValueOperatorPtg
    public byte getSid() {
        return (byte) 5;
    }

    @Override // org.apache.poi.ss.formula.ptg.OperationPtg
    public String toFormulaString(String[] strArr) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(strArr[0]);
        stringBuffer.append(CloudFilterItem.FILTER_TYPE_ALL);
        stringBuffer.append(strArr[1]);
        return stringBuffer.toString();
    }
}

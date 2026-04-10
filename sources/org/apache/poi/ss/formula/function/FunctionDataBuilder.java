package org.apache.poi.ss.formula.function;

import A.Q;
import K2.j;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
final class FunctionDataBuilder {
    private final Map _functionDataByIndex;
    private final Map _functionDataByName;
    private int _maxFunctionIndex = -1;
    private final Set _mutatingFunctionIndexes = new HashSet();

    public FunctionDataBuilder(int i10) {
        int i11 = (i10 * 3) / 2;
        this._functionDataByName = new HashMap(i11);
        this._functionDataByIndex = new HashMap(i11);
    }

    public void add(int i10, String str, int i11, int i12, byte b, byte[] bArr, boolean z4) {
        FunctionMetadata functionMetadata = new FunctionMetadata(i10, str, i11, i12, b, bArr);
        Integer numValueOf = Integer.valueOf(i10);
        if (i10 > this._maxFunctionIndex) {
            this._maxFunctionIndex = i10;
        }
        FunctionMetadata functionMetadata2 = (FunctionMetadata) this._functionDataByName.get(str);
        if (functionMetadata2 != null) {
            if (!z4 || !this._mutatingFunctionIndexes.contains(numValueOf)) {
                throw new RuntimeException(Q.e("Multiple entries for function name '", str, "'"));
            }
            this._functionDataByIndex.remove(Integer.valueOf(functionMetadata2.getIndex()));
        }
        FunctionMetadata functionMetadata3 = (FunctionMetadata) this._functionDataByIndex.get(numValueOf);
        if (functionMetadata3 != null) {
            if (!z4 || !this._mutatingFunctionIndexes.contains(numValueOf)) {
                throw new RuntimeException(j.g(i10, "Multiple entries for function index (", ")"));
            }
            this._functionDataByName.remove(functionMetadata3.getName());
        }
        if (z4) {
            this._mutatingFunctionIndexes.add(numValueOf);
        }
        this._functionDataByIndex.put(numValueOf, functionMetadata);
        this._functionDataByName.put(str, functionMetadata);
    }

    public FunctionMetadataRegistry build() {
        int size = this._functionDataByName.size();
        FunctionMetadata[] functionMetadataArr = new FunctionMetadata[size];
        this._functionDataByName.values().toArray(functionMetadataArr);
        FunctionMetadata[] functionMetadataArr2 = new FunctionMetadata[this._maxFunctionIndex + 1];
        for (int i10 = 0; i10 < size; i10++) {
            FunctionMetadata functionMetadata = functionMetadataArr[i10];
            functionMetadataArr2[functionMetadata.getIndex()] = functionMetadata;
        }
        return new FunctionMetadataRegistry(functionMetadataArr2, this._functionDataByName);
    }
}

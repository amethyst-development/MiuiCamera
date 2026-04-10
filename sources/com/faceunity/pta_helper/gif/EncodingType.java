package com.faceunity.pta_helper.gif;

/* JADX INFO: loaded from: classes2.dex */
public enum EncodingType {
    ENCODING_TYPE_SIMPLE_FAST(0),
    ENCODING_TYPE_FAST(1),
    ENCODING_TYPE_NORMAL_LOW_MEMORY(2),
    ENCODING_TYPE_STABLE_HIGH_MEMORY(3);

    int encodingTypeId;

    EncodingType(int i10) {
        this.encodingTypeId = i10;
    }
}

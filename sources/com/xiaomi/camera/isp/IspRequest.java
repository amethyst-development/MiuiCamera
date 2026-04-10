package com.xiaomi.camera.isp;

import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public class IspRequest {
    public int[] cropRegion;
    public int flipMode;
    public int functionType;
    public ArrayList<IspBuffer> inputBuffers;
    public int orientation;
    public int remosaic;
    public int requestNumber;
    public Parcelable settings;

    public IspRequest(int i10, int i11, Parcelable parcelable, ArrayList<IspBuffer> arrayList, int[] iArr, int i12, int i13, int i14) {
        this.requestNumber = i10;
        this.flipMode = i11;
        this.settings = parcelable;
        this.inputBuffers = arrayList;
        this.cropRegion = iArr;
        this.functionType = i12;
        this.orientation = i13;
        this.remosaic = i14;
    }
}

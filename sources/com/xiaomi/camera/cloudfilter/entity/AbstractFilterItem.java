package com.xiaomi.camera.cloudfilter.entity;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0014\b&\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0004\u001a\u00020\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0010\u001a\u00020\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u0012\u0010\u0013\u001a\u00020\u0005X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0007R\u0012\u0010\u0015\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\rR\u0018\u0010\u0017\u001a\u00020\u0005X¦\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0007\"\u0004\b\u0019\u0010\tR\u0012\u0010\u001a\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\rR\u0012\u0010\u001c\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/xiaomi/camera/cloudfilter/entity/AbstractFilterItem;", "", "<init>", "()V", "cameraId", "", "getCameraId", "()I", "setCameraId", "(I)V", "modeName", "", "getModeName", "()Ljava/lang/String;", "setModeName", "(Ljava/lang/String;)V", "modeType", "getModeType", "setModeType", TtmlNode.ATTR_ID, "getId", "name", "getName", "categoryType", "getCategoryType", "setCategoryType", "initValue", "getInitValue", "renderType", "getRenderType", "Companion", "cloud-filter_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class AbstractFilterItem {
    public static final String TAG = "AbstractFilterItem";

    public abstract int getCameraId();

    public abstract int getCategoryType();

    public abstract int getId();

    public abstract String getInitValue();

    public abstract String getModeName();

    public abstract int getModeType();

    public abstract String getName();

    public abstract String getRenderType();

    public abstract void setCameraId(int i10);

    public abstract void setCategoryType(int i10);

    public abstract void setModeName(String str);

    public abstract void setModeType(int i10);
}

package com.faceunity.core.model;

import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUFeaturesData;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000e\u001a\u00020\u000bH ¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0001H\u0004¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0012\u001a\u00020\u00062\"\u0010\u0016\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u0014j\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0001`\u0015H\u0004¢\u0006\u0004\b\u0012\u0010\u0017J#\u0010\u001b\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u0018H\u0004¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u00020\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010$\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\n\"\u0004\b'\u0010\bR\"\u0010(\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010%\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010\bR\u0014\u0010.\u001a\u00020+8 X \u0004¢\u0006\u0006\u001a\u0004\b,\u0010-¨\u0006/"}, d2 = {"Lcom/faceunity/core/model/BaseSingleModel;", "", "<init>", "()V", "", "enable", "LWe/s;", "setEnable", "(Z)V", "getEnable", "()Z", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "()Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData", "", "key", "value", "setItemParam", "(Ljava/lang/String;Ljava/lang/Object;)V", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "params", "(Ljava/util/LinkedHashMap;)V", "Lcom/faceunity/core/entity/FUBundleData;", "currentBundle", "targetBundle", "replaceItemBundle", "(Lcom/faceunity/core/entity/FUBundleData;Lcom/faceunity/core/entity/FUBundleData;)V", "", "mModelId", "J", "getMModelId$lib_core_release", "()J", "setMModelId$lib_core_release", "(J)V", "hasLoaded", "Z", "getHasLoaded$lib_core_release", "setHasLoaded$lib_core_release", "mIsEnable", "getMIsEnable$lib_core_release", "setMIsEnable$lib_core_release", "Lcom/faceunity/core/controller/BaseSingleController;", "getMModelController$lib_core_release", "()Lcom/faceunity/core/controller/BaseSingleController;", "mModelController", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public abstract class BaseSingleModel {
    private boolean hasLoaded;
    private long mModelId = System.nanoTime();
    private boolean mIsEnable = true;

    public abstract FUFeaturesData buildFUFeaturesData$lib_core_release();

    /* JADX INFO: renamed from: getEnable, reason: from getter */
    public final boolean getMIsEnable() {
        return this.mIsEnable;
    }

    /* JADX INFO: renamed from: getHasLoaded$lib_core_release, reason: from getter */
    public final boolean getHasLoaded() {
        return this.hasLoaded;
    }

    public final boolean getMIsEnable$lib_core_release() {
        return this.mIsEnable;
    }

    public abstract BaseSingleController getMModelController$lib_core_release();

    /* JADX INFO: renamed from: getMModelId$lib_core_release, reason: from getter */
    public final long getMModelId() {
        return this.mModelId;
    }

    public final void replaceItemBundle(FUBundleData currentBundle, FUBundleData targetBundle) {
        if (this.hasLoaded) {
            if (currentBundle == null && targetBundle == null) {
                return;
            }
            if (currentBundle == null || targetBundle == null || !targetBundle.isEqual(currentBundle)) {
                getMModelController$lib_core_release().replaceChildBundleData(this.mModelId, currentBundle, targetBundle);
            }
        }
    }

    public final void setEnable(boolean enable) {
        this.mIsEnable = enable;
        if (this.hasLoaded) {
            getMModelController$lib_core_release().setBundleEnable(this.mModelId, enable);
        }
    }

    public final void setHasLoaded$lib_core_release(boolean z4) {
        this.hasLoaded = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setItemParam(String key, Object value) {
        l.f(key, "key");
        l.f(value, "value");
        if (this.hasLoaded) {
            getMModelController$lib_core_release().setItemParam(this.mModelId, key, value);
        }
    }

    public final void setMIsEnable$lib_core_release(boolean z4) {
        this.mIsEnable = z4;
    }

    public final void setMModelId$lib_core_release(long j10) {
        this.mModelId = j10;
    }

    public final void setItemParam(LinkedHashMap<String, Object> params) {
        l.f(params, "params");
        if (this.hasLoaded) {
            getMModelController$lib_core_release().setItemParam(this.mModelId, params);
        }
    }
}

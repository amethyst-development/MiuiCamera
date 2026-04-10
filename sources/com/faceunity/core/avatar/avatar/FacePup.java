package com.faceunity.core.avatar.avatar;

import We.s;
import androidx.annotation.Nullable;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J?\u0010\u001e\u001a\u00020\u000f2.\u0010\u001b\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00190\u0018j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u0019`\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\"\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u0000H\u0000¢\u0006\u0004\b \u0010!R&\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060#8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\n8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\f\"\u0004\b+\u0010,¨\u0006-"}, d2 = {"Lcom/faceunity/core/avatar/avatar/FacePup;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "<init>", "()V", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getFacePupCache", "()Ljava/util/HashMap;", "", "getEnableFacePup", "()Ljava/lang/Boolean;", "enable", "needBackgroundThread", "LWe/s;", "setEnableFacePup", "(ZZ)V", "name", "intensity", "setFacePupParam", "(Ljava/lang/String;FZ)V", "getFacePupParam", "(Ljava/lang/String;)F", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "facePup", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/FacePup;)V", "clone", "Ljava/util/concurrent/ConcurrentHashMap;", "mFacePupCache", "Ljava/util/concurrent/ConcurrentHashMap;", "getMFacePupCache$lib_core_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "mEnableFacePup", "Ljava/lang/Boolean;", "getMEnableFacePup$lib_core_release", "setMEnableFacePup$lib_core_release", "(Ljava/lang/Boolean;)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FacePup extends BaseAvatarAttribute {
    private Boolean mEnableFacePup;
    private final ConcurrentHashMap<String, Float> mFacePupCache = new ConcurrentHashMap<>();

    public static /* synthetic */ void setEnableFacePup$default(FacePup facePup, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        facePup.setEnableFacePup(z4, z7);
    }

    public static /* synthetic */ void setFacePupParam$default(FacePup facePup, String str, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        facePup.setFacePupParam(str, f10, z4);
    }

    public final void clone$lib_core_release(FacePup facePup) {
        l.f(facePup, "facePup");
        this.mEnableFacePup = facePup.mEnableFacePup;
        this.mFacePupCache.clear();
        this.mFacePupCache.putAll(facePup.mFacePupCache);
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableFacePup, reason: from getter */
    public final Boolean getMEnableFacePup() {
        return this.mEnableFacePup;
    }

    public final HashMap<String, Float> getFacePupCache() {
        return new HashMap<>(this.mFacePupCache);
    }

    public final float getFacePupParam(String name) {
        l.f(name, "name");
        return getMFUAvatarController$lib_core_release().getInstanceFaceUpOriginalValue(getMAvatarId(), name);
    }

    public final Boolean getMEnableFacePup$lib_core_release() {
        return this.mEnableFacePup;
    }

    public final ConcurrentHashMap<String, Float> getMFacePupCache$lib_core_release() {
        return this.mFacePupCache;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        Boolean bool = this.mEnableFacePup;
        if (bool != null) {
            params.put(getMAvatarId() + "_enableInstanceFaceUpMode", new FacePup$loadParams$$inlined$let$lambda$1(bool.booleanValue(), this, params));
        }
        for (Map.Entry<String, Float> entry : this.mFacePupCache.entrySet()) {
            String key = entry.getKey();
            params.put(getMAvatarId() + "_setInstanceFaceUp_" + key, new FacePup$loadParams$$inlined$forEach$lambda$1(key, entry.getValue().floatValue(), this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableFacePup(boolean z4) {
        setEnableFacePup$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setFacePupParam(String str, float f10) {
        setFacePupParam$default(this, str, f10, false, 4, null);
    }

    public final void setMEnableFacePup$lib_core_release(Boolean bool) {
        this.mEnableFacePup = bool;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableFacePup(boolean enable, boolean needBackgroundThread) {
        this.mEnableFacePup = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableInstanceFaceUpMode(getMAvatarId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setFacePupParam(String name, float intensity, boolean needBackgroundThread) {
        l.f(name, "name");
        this.mFacePupCache.put(name, Float.valueOf(intensity));
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceFacePup(getMAvatarId(), name, intensity, needBackgroundThread);
        }
    }
}

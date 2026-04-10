package com.faceunity.core.avatar.avatar;

import We.s;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0017\u001a\u00020\u000e2.\u0010\u0014\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u00120\u0011j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0012`\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u001c8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/faceunity/core/avatar/avatar/Deformation;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "<init>", "()V", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "getDeformationCache", "()Ljava/util/HashMap;", "key", "intensity", "", "needBackgroundThread", "LWe/s;", "setDeformation", "(Ljava/lang/String;FZ)V", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "deformation", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/Deformation;)V", "clone", "Ljava/util/concurrent/ConcurrentHashMap;", "mDeformationCache", "Ljava/util/concurrent/ConcurrentHashMap;", "getMDeformationCache$lib_core_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class Deformation extends BaseAvatarAttribute {
    private final ConcurrentHashMap<String, Float> mDeformationCache = new ConcurrentHashMap<>();

    public static /* synthetic */ void setDeformation$default(Deformation deformation, String str, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        deformation.setDeformation(str, f10, z4);
    }

    public final void clone$lib_core_release(Deformation deformation) {
        l.f(deformation, "deformation");
        this.mDeformationCache.clear();
        this.mDeformationCache.putAll(deformation.mDeformationCache);
    }

    public final HashMap<String, Float> getDeformationCache() {
        return new HashMap<>(this.mDeformationCache);
    }

    public final ConcurrentHashMap<String, Float> getMDeformationCache$lib_core_release() {
        return this.mDeformationCache;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        for (Map.Entry<String, Float> entry : this.mDeformationCache.entrySet()) {
            String key = entry.getKey();
            params.put(getMAvatarId() + "_setInstanceDeformation_" + key, new Deformation$loadParams$$inlined$forEach$lambda$1(key, entry.getValue().floatValue(), this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setDeformation(String str, float f10) {
        setDeformation$default(this, str, f10, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setDeformation(String key, float intensity, boolean needBackgroundThread) {
        l.f(key, "key");
        this.mDeformationCache.put(key, Float.valueOf(intensity));
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceDeformation(getMAvatarId(), key, intensity, needBackgroundThread);
        }
    }
}

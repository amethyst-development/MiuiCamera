package com.faceunity.core.avatar.avatar;

import We.s;
import com.faceunity.core.avatar.base.BaseAvatarAttribute;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.toolbox.utils.FULogger;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 02\u00020\u0001:\u00010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\n\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0\u0006j\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f`\t¢\u0006\u0004\b\r\u0010\u000bJ)\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\u0006j\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0004\b\u000f\u0010\u000bJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u001a\u0010\u0016J?\u0010!\u001a\u00020\u00142.\u0010\u001e\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001c0\u001bj\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u001c`\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010%\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020\u0000H\u0000¢\u0006\u0004\b#\u0010$R&\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R&\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b+\u0010(\u001a\u0004\b,\u0010*R&\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b.\u0010*R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/¨\u00061"}, d2 = {"Lcom/faceunity/core/avatar/avatar/Color;", "Lcom/faceunity/core/avatar/base/BaseAvatarAttribute;", "Lcom/faceunity/core/avatar/model/Avatar;", "avatar", "<init>", "(Lcom/faceunity/core/avatar/model/Avatar;)V", "Ljava/util/HashMap;", "", "Lcom/faceunity/core/entity/FUColorRGBData;", "Lkotlin/collections/HashMap;", "getColorCache", "()Ljava/util/HashMap;", "", "getColorIntensityCache", "Lcom/faceunity/core/entity/FUBundleData;", "getComponentColorCache", "name", "color", "", "needBackgroundThread", "LWe/s;", "setColor", "(Ljava/lang/String;Lcom/faceunity/core/entity/FUColorRGBData;Z)V", "intensity", "setColorIntensity", "(Ljava/lang/String;FZ)V", "setComponentColorByName", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;)V", "loadParams", "avatarColor", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/avatar/Color;)V", "clone", "Ljava/util/concurrent/ConcurrentHashMap;", "mColorCache", "Ljava/util/concurrent/ConcurrentHashMap;", "getMColorCache$lib_core_release", "()Ljava/util/concurrent/ConcurrentHashMap;", "mColorIntensityCache", "getMColorIntensityCache$lib_core_release", "mComponentColorCache", "getMComponentColorCache$lib_core_release", "Lcom/faceunity/core/avatar/model/Avatar;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class Color extends BaseAvatarAttribute {
    public static final String TAG = "KIT_AvatarColor";
    private final Avatar avatar;
    private final ConcurrentHashMap<String, FUColorRGBData> mColorCache;
    private final ConcurrentHashMap<String, Float> mColorIntensityCache;
    private final ConcurrentHashMap<FUBundleData, FUColorRGBData> mComponentColorCache;

    public Color(Avatar avatar) {
        l.f(avatar, "avatar");
        this.avatar = avatar;
        this.mColorCache = new ConcurrentHashMap<>();
        this.mColorIntensityCache = new ConcurrentHashMap<>();
        this.mComponentColorCache = new ConcurrentHashMap<>();
    }

    public static /* synthetic */ void setColor$default(Color color, String str, FUColorRGBData fUColorRGBData, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        color.setColor(str, fUColorRGBData, z4);
    }

    public static /* synthetic */ void setColorIntensity$default(Color color, String str, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        color.setColorIntensity(str, f10, z4);
    }

    public static /* synthetic */ void setComponentColorByName$default(Color color, String str, FUColorRGBData fUColorRGBData, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        color.setComponentColorByName(str, fUColorRGBData, z4);
    }

    public final void clone$lib_core_release(Color avatarColor) {
        l.f(avatarColor, "avatarColor");
        this.mColorCache.clear();
        this.mColorIntensityCache.clear();
        this.mComponentColorCache.clear();
        this.mColorCache.putAll(avatarColor.mColorCache);
        this.mColorIntensityCache.putAll(avatarColor.mColorIntensityCache);
        for (Map.Entry<FUBundleData, FUColorRGBData> entry : avatarColor.mComponentColorCache.entrySet()) {
            FUBundleData key = entry.getKey();
            FUColorRGBData value = entry.getValue();
            FUBundleData component = avatarColor.avatar.getComponent(key.getName());
            if (component != null) {
                this.mComponentColorCache.put(component, value.clone());
            }
        }
    }

    public final HashMap<String, FUColorRGBData> getColorCache() {
        return new HashMap<>(this.mColorCache);
    }

    public final HashMap<String, Float> getColorIntensityCache() {
        return new HashMap<>(this.mColorIntensityCache);
    }

    public final HashMap<FUBundleData, FUColorRGBData> getComponentColorCache() {
        return new HashMap<>(this.mComponentColorCache);
    }

    public final ConcurrentHashMap<String, FUColorRGBData> getMColorCache$lib_core_release() {
        return this.mColorCache;
    }

    public final ConcurrentHashMap<String, Float> getMColorIntensityCache$lib_core_release() {
        return this.mColorIntensityCache;
    }

    public final ConcurrentHashMap<FUBundleData, FUColorRGBData> getMComponentColorCache$lib_core_release() {
        return this.mComponentColorCache;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params) {
        l.f(params, "params");
        for (Map.Entry<String, FUColorRGBData> entry : this.mColorCache.entrySet()) {
            String key = entry.getKey();
            params.put(getMAvatarId() + "_setInstanceColor_" + key, new Color$loadParams$$inlined$forEach$lambda$1(key, entry.getValue(), this, params));
        }
        for (Map.Entry<String, Float> entry2 : this.mColorIntensityCache.entrySet()) {
            String key2 = entry2.getKey();
            params.put(getMAvatarId() + "_setInstanceColorIntensity_" + key2, new Color$loadParams$$inlined$forEach$lambda$2(key2, entry2.getValue().floatValue(), this, params));
        }
        for (Map.Entry<FUBundleData, FUColorRGBData> entry3 : this.mComponentColorCache.entrySet()) {
            FUBundleData key3 = entry3.getKey();
            params.put(getMAvatarId() + "_setInstanceFaceBeautyColor_" + key3.getName(), new Color$loadParams$$inlined$forEach$lambda$3(key3, entry3.getValue(), this, params));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setColor(String str, FUColorRGBData fUColorRGBData) {
        setColor$default(this, str, fUColorRGBData, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setColorIntensity(String str, float f10) {
        setColorIntensity$default(this, str, f10, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setComponentColorByName(String str, FUColorRGBData fUColorRGBData) {
        setComponentColorByName$default(this, str, fUColorRGBData, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setColor(String name, FUColorRGBData color, boolean needBackgroundThread) {
        l.f(name, "name");
        l.f(color, "color");
        this.mColorCache.put(name, color);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceColor(getMAvatarId(), name, color, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setColorIntensity(String name, float intensity, boolean needBackgroundThread) {
        l.f(name, "name");
        this.mColorIntensityCache.put(name, Float.valueOf(intensity));
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceColorIntensity(getMAvatarId(), name, intensity, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setComponentColorByName(String name, FUColorRGBData color, boolean needBackgroundThread) {
        l.f(name, "name");
        l.f(color, "color");
        FUBundleData component = this.avatar.getComponent(name);
        if (component == null) {
            FULogger.e(TAG, "has not loaded component which name is ".concat(name));
            return;
        }
        this.mComponentColorCache.put(component, color);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceFaceBeautyColor(getMAvatarId(), component, color, needBackgroundThread);
        }
    }
}

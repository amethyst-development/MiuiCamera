package com.faceunity.core.avatar.scene;

import We.s;
import com.faceunity.core.avatar.base.BaseSceneAttribute;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 :2\u00020\u0001:\u0001:B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00132\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0014J)\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0015J)\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u000bJ\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u001dJo\u0010%\u001a\u00020\t2.\u0010!\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f0\u001ej\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f` 2.\u0010\"\u001a*\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f0\u001ej\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f` H\u0000¢\u0006\u0004\b#\u0010$J\u0017\u0010)\u001a\u00020\t2\u0006\u0010&\u001a\u00020\u0000H\u0000¢\u0006\u0004\b'\u0010(R$\u0010*\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00100\u001a\u0004\u0018\u00010\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b0\u0010+\u001a\u0004\b1\u0010-\"\u0004\b2\u0010/R6\u00106\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020403j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u000204`58\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/faceunity/core/avatar/scene/CameraAnimationGraph;", "Lcom/faceunity/core/avatar/base/BaseSceneAttribute;", "<init>", "()V", "", "graphJson", "logicJson", "", "needBackgroundThread", "LWe/s;", "setAnimationGraphAndLogic", "(Ljava/lang/String;Ljava/lang/String;Z)V", "clearAnimationGraphAndLogic", "(Z)V", "paramName", "", "paramValue", "setAnimationGraphParam", "(Ljava/lang/String;IZ)V", "", "(Ljava/lang/String;FZ)V", "(Ljava/lang/String;ZZ)V", "getAnimationGraphParamInt", "(Ljava/lang/String;)Ljava/lang/Integer;", "getAnimationGraphParamFloat", "(Ljava/lang/String;)Ljava/lang/Float;", "getAnimationGraphParamString", "(Ljava/lang/String;)Ljava/lang/String;", "getAnimationGraphParamBoolean", "(Ljava/lang/String;)Ljava/lang/Boolean;", "Ljava/util/LinkedHashMap;", "Lkotlin/Function0;", "Lkotlin/collections/LinkedHashMap;", "params", "priorityParams", "loadParams$lib_core_release", "(Ljava/util/LinkedHashMap;Ljava/util/LinkedHashMap;)V", "loadParams", "cameraAnimationGraph", "clone$lib_core_release", "(Lcom/faceunity/core/avatar/scene/CameraAnimationGraph;)V", "clone", "mGraphJson", "Ljava/lang/String;", "getMGraphJson$lib_core_release", "()Ljava/lang/String;", "setMGraphJson$lib_core_release", "(Ljava/lang/String;)V", "mLogicJson", "getMLogicJson$lib_core_release", "setMLogicJson$lib_core_release", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "mGraphParamsMap", "Ljava/util/HashMap;", "getMGraphParamsMap$lib_core_release", "()Ljava/util/HashMap;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class CameraAnimationGraph extends BaseSceneAttribute {
    public static final String TAG = "KIT_CameraAnimationGraph";
    private String mGraphJson;
    private final HashMap<String, Object> mGraphParamsMap = new HashMap<>();
    private String mLogicJson;

    public static /* synthetic */ void clearAnimationGraphAndLogic$default(CameraAnimationGraph cameraAnimationGraph, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z4 = true;
        }
        cameraAnimationGraph.clearAnimationGraphAndLogic(z4);
    }

    public static /* synthetic */ void setAnimationGraphAndLogic$default(CameraAnimationGraph cameraAnimationGraph, String str, String str2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        cameraAnimationGraph.setAnimationGraphAndLogic(str, str2, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ void setAnimationGraphParam$default(CameraAnimationGraph cameraAnimationGraph, String str, int i10, boolean z4, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z4 = true;
        }
        cameraAnimationGraph.setAnimationGraphParam(str, i10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void clearAnimationGraphAndLogic() {
        clearAnimationGraphAndLogic$default(this, false, 1, null);
    }

    public final void clone$lib_core_release(CameraAnimationGraph cameraAnimationGraph) {
        l.f(cameraAnimationGraph, "cameraAnimationGraph");
        this.mGraphJson = cameraAnimationGraph.mGraphJson;
        this.mLogicJson = cameraAnimationGraph.mLogicJson;
        this.mGraphParamsMap.clear();
        this.mGraphParamsMap.putAll(cameraAnimationGraph.mGraphParamsMap);
    }

    public final Boolean getAnimationGraphParamBoolean(String paramName) {
        l.f(paramName, "paramName");
        return getMFUAvatarController$lib_core_release().getCameraAnimationGraphParamBoolean(getMSceneId(), paramName);
    }

    public final Float getAnimationGraphParamFloat(String paramName) {
        l.f(paramName, "paramName");
        return getMFUAvatarController$lib_core_release().getCameraAnimationGraphParamFloat(getMSceneId(), paramName);
    }

    public final Integer getAnimationGraphParamInt(String paramName) {
        l.f(paramName, "paramName");
        return getMFUAvatarController$lib_core_release().getCameraAnimationGraphParamInt(getMSceneId(), paramName);
    }

    public final String getAnimationGraphParamString(String paramName) {
        l.f(paramName, "paramName");
        return getMFUAvatarController$lib_core_release().getCameraAnimationGraphParamString(getMSceneId(), paramName);
    }

    /* JADX INFO: renamed from: getMGraphJson$lib_core_release, reason: from getter */
    public final String getMGraphJson() {
        return this.mGraphJson;
    }

    public final HashMap<String, Object> getMGraphParamsMap$lib_core_release() {
        return this.mGraphParamsMap;
    }

    /* JADX INFO: renamed from: getMLogicJson$lib_core_release, reason: from getter */
    public final String getMLogicJson() {
        return this.mLogicJson;
    }

    public final void loadParams$lib_core_release(LinkedHashMap<String, InterfaceC2906a<s>> params, LinkedHashMap<String, InterfaceC2906a<s>> priorityParams) {
        String str;
        l.f(params, "params");
        l.f(priorityParams, "priorityParams");
        String str2 = this.mGraphJson;
        if (str2 != null && (str = this.mLogicJson) != null) {
            priorityParams.put(getMSceneId() + "_setCameraAnimationGraphAndLogic", new CameraAnimationGraph$loadParams$$inlined$let$lambda$1(str, str2, this, priorityParams));
        }
        if (!this.mGraphParamsMap.isEmpty()) {
            params.put(getMSceneId() + "_setCameraAnimationGraphParam", new CameraAnimationGraph$loadParams$2(this));
        }
        setHasLoaded$lib_core_release(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAnimationGraphAndLogic(String str, String str2) {
        setAnimationGraphAndLogic$default(this, str, str2, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setAnimationGraphParam(String str, float f10) {
        setAnimationGraphParam$default(this, str, f10, false, 4, (Object) null);
    }

    public final void setMGraphJson$lib_core_release(String str) {
        this.mGraphJson = str;
    }

    public final void setMLogicJson$lib_core_release(String str) {
        this.mLogicJson = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static /* synthetic */ void setAnimationGraphParam$default(CameraAnimationGraph cameraAnimationGraph, String str, float f10, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        cameraAnimationGraph.setAnimationGraphParam(str, f10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void clearAnimationGraphAndLogic(boolean needBackgroundThread) {
        this.mGraphJson = null;
        this.mLogicJson = null;
        getMFUAvatarController$lib_core_release().clearCameraAnimationGraphAndLogic(getMSceneId(), needBackgroundThread);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setAnimationGraphAndLogic(String graphJson, String logicJson, boolean needBackgroundThread) {
        l.f(graphJson, "graphJson");
        l.f(logicJson, "logicJson");
        this.mGraphJson = graphJson;
        this.mLogicJson = logicJson;
        getMFUAvatarController$lib_core_release().setCameraAnimationGraphAndLogic(getMSceneId(), graphJson, logicJson, needBackgroundThread);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setAnimationGraphParam(String str, int i10) {
        setAnimationGraphParam$default(this, str, i10, false, 4, (Object) null);
    }

    public static /* synthetic */ void setAnimationGraphParam$default(CameraAnimationGraph cameraAnimationGraph, String str, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z7 = true;
        }
        cameraAnimationGraph.setAnimationGraphParam(str, z4, z7);
    }

    public final void setAnimationGraphParam(String str, String str2) {
        setAnimationGraphParam$default(this, str, str2, false, 4, (Object) null);
    }

    public static /* synthetic */ void setAnimationGraphParam$default(CameraAnimationGraph cameraAnimationGraph, String str, String str2, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        cameraAnimationGraph.setAnimationGraphParam(str, str2, z4);
    }

    public final void setAnimationGraphParam(String str, boolean z4) {
        setAnimationGraphParam$default(this, str, z4, false, 4, (Object) null);
    }

    public final void setAnimationGraphParam(String paramName, int paramValue, boolean needBackgroundThread) {
        l.f(paramName, "paramName");
        this.mGraphParamsMap.put(paramName, Integer.valueOf(paramValue));
        getMFUAvatarController$lib_core_release().setCameraAnimationGraphParam(getMSceneId(), paramName, paramValue, needBackgroundThread);
    }

    public final void setAnimationGraphParam(String paramName, float paramValue, boolean needBackgroundThread) {
        l.f(paramName, "paramName");
        this.mGraphParamsMap.put(paramName, Float.valueOf(paramValue));
        getMFUAvatarController$lib_core_release().setCameraAnimationGraphParam(getMSceneId(), paramName, paramValue, needBackgroundThread);
    }

    public final void setAnimationGraphParam(String paramName, boolean paramValue, boolean needBackgroundThread) {
        l.f(paramName, "paramName");
        this.mGraphParamsMap.put(paramName, Boolean.valueOf(paramValue));
        getMFUAvatarController$lib_core_release().setCameraAnimationGraphParam(getMSceneId(), paramName, paramValue, needBackgroundThread);
    }

    public final void setAnimationGraphParam(String paramName, String paramValue, boolean needBackgroundThread) {
        l.f(paramName, "paramName");
        l.f(paramValue, "paramValue");
        this.mGraphParamsMap.put(paramName, paramValue);
        getMFUAvatarController$lib_core_release().setCameraAnimationGraphParam(getMSceneId(), paramName, paramValue, needBackgroundThread);
    }
}

package com.faceunity.core.model.littleMakeup;

import com.faceunity.core.controller.BaseSingleController;
import com.faceunity.core.controller.littleMakeup.LightMakeupParam;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.entity.FUFeaturesData;
import com.faceunity.core.model.BaseSingleModel;
import com.faceunity.core.support.FURenderBridge;
import com.xiaomi.onetrack.api.al;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\bS\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0006H\u0010¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\u00020\u00108\u0010X\u0090\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001dR\u0016\u0010\u001f\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010 \u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001dR\u0016\u0010!\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001dR\u0016\u0010#\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010\u001dR\u0016\u0010$\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010\u001dR\u0016\u0010&\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010(\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010\u0017R\u0018\u0010)\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010*R\u0018\u0010,\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010*R\u0018\u00100\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00101\u001a\u0004\b2\u00103R$\u00109\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R$\u0010>\u001a\u00020\u00182\u0006\u00104\u001a\u00020\u00188F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010C\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR$\u0010F\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bD\u0010@\"\u0004\bE\u0010BR$\u0010I\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bG\u0010@\"\u0004\bH\u0010BR$\u0010L\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010@\"\u0004\bK\u0010BR$\u0010O\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bM\u0010@\"\u0004\bN\u0010BR$\u0010R\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bP\u0010@\"\u0004\bQ\u0010BR$\u0010U\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bS\u0010@\"\u0004\bT\u0010BR$\u0010X\u001a\u00020\u001b2\u0006\u00104\u001a\u00020\u001b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010@\"\u0004\bW\u0010BR$\u0010]\u001a\u00020%2\u0006\u00104\u001a\u00020%8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010`\u001a\u00020\u00152\u0006\u00104\u001a\u00020\u00158F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b^\u00106\"\u0004\b_\u00108R(\u0010e\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR(\u0010h\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bf\u0010b\"\u0004\bg\u0010dR(\u0010k\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bi\u0010b\"\u0004\bj\u0010dR(\u0010n\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bl\u0010b\"\u0004\bm\u0010dR(\u0010q\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bo\u0010b\"\u0004\bp\u0010dR(\u0010t\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\br\u0010b\"\u0004\bs\u0010dR(\u0010w\u001a\u0004\u0018\u00010\n2\b\u00104\u001a\u0004\u0018\u00010\n8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\bu\u0010b\"\u0004\bv\u0010d¨\u0006x"}, d2 = {"Lcom/faceunity/core/model/littleMakeup/LightMakeup;", "Lcom/faceunity/core/model/BaseSingleModel;", "Lcom/faceunity/core/entity/FUBundleData;", "controlBundle", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;)V", "Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData$lib_core_release", "()Lcom/faceunity/core/entity/FUFeaturesData;", "buildFUFeaturesData", "", "name", al.f19770I, "LWe/s;", "updateItemTex", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/faceunity/core/controller/BaseSingleController;", "mModelController", "Lcom/faceunity/core/controller/BaseSingleController;", "getMModelController$lib_core_release", "()Lcom/faceunity/core/controller/BaseSingleController;", "", "mEnableUserFixLandmark", "Z", "", "mFixLandmarkArray", "[F", "", "mMakeupIntensity", "D", "mLipIntensity", "mEyeLineIntensity", "mBlusherIntensity", "mPupilIntensity", "mEyeBrowIntensity", "mEyeShadowIntensity", "mEyeLashIntensity", "Lcom/faceunity/core/entity/FUColorRGBData;", "mLipColor", "Lcom/faceunity/core/entity/FUColorRGBData;", "mEnableLibMask", "mEyeBrowTex", "Ljava/lang/String;", "mEyeShadowTex", "mPupilTex", "mEyeLashTex", "mEyeLinerTex", "mBlusherTex", "mHighLightTex", "Lcom/faceunity/core/entity/FUBundleData;", "getControlBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "value", "getEnableUserFixLandmark", "()Z", "setEnableUserFixLandmark", "(Z)V", "enableUserFixLandmark", "getFixLandmarkArray", "()[F", "setFixLandmarkArray", "([F)V", "fixLandmarkArray", "getMakeupIntensity", "()D", "setMakeupIntensity", "(D)V", "makeupIntensity", "getLipIntensity", "setLipIntensity", "lipIntensity", "getEyeLineIntensity", "setEyeLineIntensity", "eyeLineIntensity", "getBlusherIntensity", "setBlusherIntensity", "blusherIntensity", "getPupilIntensity", "setPupilIntensity", "pupilIntensity", "getEyeBrowIntensity", "setEyeBrowIntensity", "eyeBrowIntensity", "getEyeShadowIntensity", "setEyeShadowIntensity", "eyeShadowIntensity", "getEyeLashIntensity", "setEyeLashIntensity", "eyeLashIntensity", "getLipColor", "()Lcom/faceunity/core/entity/FUColorRGBData;", "setLipColor", "(Lcom/faceunity/core/entity/FUColorRGBData;)V", "lipColor", "getEnableLibMask", "setEnableLibMask", "enableLibMask", "getEyeBrowTex", "()Ljava/lang/String;", "setEyeBrowTex", "(Ljava/lang/String;)V", "eyeBrowTex", "getEyeShadowTex", "setEyeShadowTex", "eyeShadowTex", "getPupilTex", "setPupilTex", "pupilTex", "getEyeLashTex", "setEyeLashTex", "eyeLashTex", "getEyeLinerTex", "setEyeLinerTex", "eyeLinerTex", "getBlusherTex", "setBlusherTex", "blusherTex", "getHighLightTex", "setHighLightTex", "highLightTex", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class LightMakeup extends BaseSingleModel {
    private final FUBundleData controlBundle;
    private double mBlusherIntensity;
    private String mBlusherTex;
    private boolean mEnableLibMask;
    private boolean mEnableUserFixLandmark;
    private double mEyeBrowIntensity;
    private String mEyeBrowTex;
    private double mEyeLashIntensity;
    private String mEyeLashTex;
    private double mEyeLineIntensity;
    private String mEyeLinerTex;
    private double mEyeShadowIntensity;
    private String mEyeShadowTex;
    private float[] mFixLandmarkArray;
    private String mHighLightTex;
    private FUColorRGBData mLipColor;
    private double mLipIntensity;
    private double mMakeupIntensity;
    private final BaseSingleController mModelController;
    private double mPupilIntensity;
    private String mPupilTex;

    public LightMakeup(FUBundleData controlBundle) {
        l.f(controlBundle, "controlBundle");
        this.controlBundle = controlBundle;
        this.mModelController = FURenderBridge.INSTANCE.getInstance$lib_core_release().getMLightMakeupController$lib_core_release();
        this.mFixLandmarkArray = new float[0];
        this.mMakeupIntensity = 1.0d;
        this.mLipColor = new FUColorRGBData(0.0d, 0.0d, 0.0d, 0.0d);
        this.mEnableLibMask = true;
    }

    private final void updateItemTex(String name, String path) {
        getMModelController().updateItemTex(getMModelId(), name, path);
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    public FUFeaturesData buildFUFeaturesData$lib_core_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap.put(LightMakeupParam.REVERSE_ALPHA, Double.valueOf(1.0d));
        linkedHashMap.put(LightMakeupParam.IS_USER_FIX, Double.valueOf(this.mEnableUserFixLandmark ? 1.0d : 0.0d));
        float[] fArr = this.mFixLandmarkArray;
        if (!(fArr.length == 0)) {
            linkedHashMap.put(LightMakeupParam.FIX_MAKEUP_DATA, fArr);
        }
        linkedHashMap.put("makeup_intensity", Double.valueOf(this.mMakeupIntensity));
        linkedHashMap.put("makeup_intensity_lip", Double.valueOf(this.mLipIntensity));
        linkedHashMap.put("makeup_intensity_eyeLiner", Double.valueOf(this.mEyeLineIntensity));
        linkedHashMap.put("makeup_intensity_blusher", Double.valueOf(this.mBlusherIntensity));
        linkedHashMap.put("makeup_intensity_pupil", Double.valueOf(this.mPupilIntensity));
        linkedHashMap.put("makeup_intensity_eyeBrow", Double.valueOf(this.mEyeBrowIntensity));
        linkedHashMap.put("makeup_intensity_eye", Double.valueOf(this.mEyeShadowIntensity));
        linkedHashMap.put("makeup_intensity_eyelash", Double.valueOf(this.mEyeLashIntensity));
        String str = this.mEyeBrowTex;
        if (str != null) {
            linkedHashMap2.put("tex_brow", str);
        }
        String str2 = this.mEyeShadowTex;
        if (str2 != null) {
            linkedHashMap2.put("tex_eye", str2);
        }
        String str3 = this.mPupilTex;
        if (str3 != null) {
            linkedHashMap2.put("tex_pupil", str3);
        }
        String str4 = this.mEyeLashTex;
        if (str4 != null) {
            linkedHashMap2.put("tex_eyeLash", str4);
        }
        String str5 = this.mEyeLinerTex;
        if (str5 != null) {
            linkedHashMap2.put("tex_eyeLiner", str5);
        }
        String str6 = this.mBlusherTex;
        if (str6 != null) {
            linkedHashMap2.put("tex_blusher", str6);
        }
        String str7 = this.mHighLightTex;
        if (str7 != null) {
            linkedHashMap2.put("tex_highlight", str7);
        }
        linkedHashMap.put("makeup_lip_color", this.mLipColor.toScaleRGBArray());
        linkedHashMap.put(LightMakeupParam.MAKEUP_LIP_MASK, Double.valueOf(this.mEnableLibMask ? 1.0d : 0.0d));
        setHasLoaded$lib_core_release(true);
        return new FUFeaturesData(getMModelId(), this.controlBundle, linkedHashMap, linkedHashMap2, null, getMIsEnable$lib_core_release(), 16, null);
    }

    /* JADX INFO: renamed from: getBlusherIntensity, reason: from getter */
    public final double getMBlusherIntensity() {
        return this.mBlusherIntensity;
    }

    /* JADX INFO: renamed from: getBlusherTex, reason: from getter */
    public final String getMBlusherTex() {
        return this.mBlusherTex;
    }

    public final FUBundleData getControlBundle() {
        return this.controlBundle;
    }

    /* JADX INFO: renamed from: getEnableLibMask, reason: from getter */
    public final boolean getMEnableLibMask() {
        return this.mEnableLibMask;
    }

    /* JADX INFO: renamed from: getEnableUserFixLandmark, reason: from getter */
    public final boolean getMEnableUserFixLandmark() {
        return this.mEnableUserFixLandmark;
    }

    /* JADX INFO: renamed from: getEyeBrowIntensity, reason: from getter */
    public final double getMEyeBrowIntensity() {
        return this.mEyeBrowIntensity;
    }

    /* JADX INFO: renamed from: getEyeBrowTex, reason: from getter */
    public final String getMEyeBrowTex() {
        return this.mEyeBrowTex;
    }

    /* JADX INFO: renamed from: getEyeLashIntensity, reason: from getter */
    public final double getMEyeLashIntensity() {
        return this.mEyeLashIntensity;
    }

    /* JADX INFO: renamed from: getEyeLashTex, reason: from getter */
    public final String getMEyeLashTex() {
        return this.mEyeLashTex;
    }

    /* JADX INFO: renamed from: getEyeLineIntensity, reason: from getter */
    public final double getMEyeLineIntensity() {
        return this.mEyeLineIntensity;
    }

    /* JADX INFO: renamed from: getEyeLinerTex, reason: from getter */
    public final String getMEyeLinerTex() {
        return this.mEyeLinerTex;
    }

    /* JADX INFO: renamed from: getEyeShadowIntensity, reason: from getter */
    public final double getMEyeShadowIntensity() {
        return this.mEyeShadowIntensity;
    }

    /* JADX INFO: renamed from: getEyeShadowTex, reason: from getter */
    public final String getMEyeShadowTex() {
        return this.mEyeShadowTex;
    }

    /* JADX INFO: renamed from: getFixLandmarkArray, reason: from getter */
    public final float[] getMFixLandmarkArray() {
        return this.mFixLandmarkArray;
    }

    /* JADX INFO: renamed from: getHighLightTex, reason: from getter */
    public final String getMHighLightTex() {
        return this.mHighLightTex;
    }

    /* JADX INFO: renamed from: getLipColor, reason: from getter */
    public final FUColorRGBData getMLipColor() {
        return this.mLipColor;
    }

    /* JADX INFO: renamed from: getLipIntensity, reason: from getter */
    public final double getMLipIntensity() {
        return this.mLipIntensity;
    }

    @Override // com.faceunity.core.model.BaseSingleModel
    /* JADX INFO: renamed from: getMModelController$lib_core_release, reason: from getter */
    public BaseSingleController getMModelController() {
        return this.mModelController;
    }

    /* JADX INFO: renamed from: getMakeupIntensity, reason: from getter */
    public final double getMMakeupIntensity() {
        return this.mMakeupIntensity;
    }

    /* JADX INFO: renamed from: getPupilIntensity, reason: from getter */
    public final double getMPupilIntensity() {
        return this.mPupilIntensity;
    }

    /* JADX INFO: renamed from: getPupilTex, reason: from getter */
    public final String getMPupilTex() {
        return this.mPupilTex;
    }

    public final void setBlusherIntensity(double d) {
        this.mBlusherIntensity = d;
        setItemParam("makeup_intensity_blusher", Double.valueOf(d));
    }

    public final void setBlusherTex(String str) {
        this.mBlusherTex = str;
        updateItemTex("tex_blusher", str);
    }

    public final void setEnableLibMask(boolean z4) {
        this.mEnableLibMask = z4;
        setItemParam(LightMakeupParam.MAKEUP_LIP_MASK, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setEnableUserFixLandmark(boolean z4) {
        this.mEnableUserFixLandmark = z4;
        setItemParam(LightMakeupParam.IS_USER_FIX, Double.valueOf(z4 ? 1.0d : 0.0d));
    }

    public final void setEyeBrowIntensity(double d) {
        this.mEyeBrowIntensity = d;
        setItemParam("makeup_intensity_eyeBrow", Double.valueOf(d));
    }

    public final void setEyeBrowTex(String str) {
        this.mEyeBrowTex = str;
        updateItemTex("tex_brow", str);
    }

    public final void setEyeLashIntensity(double d) {
        this.mEyeLashIntensity = d;
        setItemParam("makeup_intensity_eyelash", Double.valueOf(d));
    }

    public final void setEyeLashTex(String str) {
        this.mEyeLashTex = str;
        updateItemTex("tex_eyeLash", str);
    }

    public final void setEyeLineIntensity(double d) {
        this.mEyeLineIntensity = d;
        setItemParam("makeup_intensity_eyeLiner", Double.valueOf(d));
    }

    public final void setEyeLinerTex(String str) {
        this.mEyeLinerTex = str;
        updateItemTex("tex_eyeLiner", str);
    }

    public final void setEyeShadowIntensity(double d) {
        this.mEyeShadowIntensity = d;
        setItemParam("makeup_intensity_eye", Double.valueOf(d));
    }

    public final void setEyeShadowTex(String str) {
        this.mEyeShadowTex = str;
        updateItemTex("tex_eye", str);
    }

    public final void setFixLandmarkArray(float[] value) {
        l.f(value, "value");
        this.mFixLandmarkArray = value;
        setItemParam(LightMakeupParam.FIX_MAKEUP_DATA, value);
    }

    public final void setHighLightTex(String str) {
        this.mHighLightTex = str;
        updateItemTex("tex_highlight", str);
    }

    public final void setLipColor(FUColorRGBData value) {
        l.f(value, "value");
        this.mLipColor = value;
        setItemParam("makeup_lip_color", value.toScaleRGBArray());
    }

    public final void setLipIntensity(double d) {
        this.mLipIntensity = d;
        setItemParam("makeup_intensity_lip", Double.valueOf(d));
    }

    public final void setMakeupIntensity(double d) {
        this.mMakeupIntensity = d;
        setItemParam("makeup_intensity", Double.valueOf(d));
    }

    public final void setPupilIntensity(double d) {
        this.mPupilIntensity = d;
        setItemParam("makeup_intensity_pupil", Double.valueOf(d));
    }

    public final void setPupilTex(String str) {
        this.mPupilTex = str;
        updateItemTex("tex_pupil", str);
    }
}

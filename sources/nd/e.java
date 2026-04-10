package nd;

import A.O;
import Bg.l;
import I2.p;
import Jg.i;
import Tc.v;
import Tg.s;
import Xb.t;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import be.C1370a;
import com.android.camera.log.Log;
import com.faceunity.core.avatar.avatar.Animation;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUCoordinate3DData;
import com.faceunity.core.entity.FULogicNodeEnum;
import com.faceunity.core.enumeration.FUAIHumanAvatarFollowModeEnum;
import com.faceunity.core.enumeration.FUAITypeEnum;
import com.faceunity.core.faceunity.FUAIKit;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.faceunity.FUSceneKit;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import j2.C2789c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import jd.EnumC2816a;
import kd.C2848a;
import ld.C2903a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wd.C3600a;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f26757a;
    public final Scene b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3600a f26758c;
    public final Kd.f d;
    public volatile Hd.c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<Runnable> f26759f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicBoolean f26760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f26761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f26762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap f26763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public sd.c f26764k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final FUAIKit f26765l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f26766m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f26767n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f26768o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f26769p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f26770q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public C2903a f26771r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f26772s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f26773t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Handler f26774u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f26775v;

    /* JADX WARN: Removed duplicated region for block: B:15:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e(int i10) {
        Kd.f fVar;
        C3600a c3600a = new C3600a();
        this.f26758c = c3600a;
        this.f26759f = new ArrayList<>();
        this.f26760g = new AtomicBoolean(false);
        this.f26761h = new AtomicBoolean(false);
        this.f26762i = true;
        this.f26765l = FUAIKit.getInstance();
        this.f26769p = -1;
        this.f26770q = true;
        this.f26775v = 0;
        this.f26768o = i10;
        this.f26774u = new Handler(Looper.getMainLooper());
        Scene sceneA = c3600a.a();
        this.b = sceneA;
        this.f26757a = (v) Z.a.d().a(v.class);
        if (sceneA == null) {
            return;
        }
        sceneA.camera.setEnableRenderCamera(true);
        this.e = c3600a.b(i10);
        Kd.a aVarD = c3600a.f29915a.d((Avatar) this.e.b);
        if (aVarD == null) {
            Cc.b.b(4, "SceneAvatarData", "getSceneStateBean mAnimationParseBean isEmpty");
        } else {
            Kd.f fVar2 = (Kd.f) aVarD.f4366c.get("main".toLowerCase(Locale.ENGLISH));
            if (fVar2 != null) {
                fVar = new Kd.f();
                fVar.f4375a = fVar2.f4375a;
                fVar.b = fVar2.b;
                fVar.f4376c = fVar2.f4376c;
                this.d = fVar;
                if (fVar == null) {
                    fVar.f4375a = null;
                    fVar.f4376c = null;
                    FUAnimationBundleData fUAnimationBundleData = fVar.b;
                    if (fUAnimationBundleData != null) {
                        sceneA.setLightingBundle(fUAnimationBundleData);
                    }
                    FUAnimationBundleData fUAnimationBundleData2 = fVar.f4375a;
                    if (fUAnimationBundleData2 != null) {
                        sceneA.cameraAnimation.setAnimation(fUAnimationBundleData2);
                    }
                    this.e.b = l((Avatar) this.e.b);
                    Avatar avatar = (Avatar) this.e.b;
                    if (avatar == null) {
                        Cc.b.b(4, "SceneAvatarData", "bindAvatar scene or avatar isEmpty");
                    } else {
                        ArrayList arrayList = new ArrayList();
                        StringBuilder sb2 = new StringBuilder();
                        for (int i11 = 0; i11 < avatar.getComponents().size(); i11++) {
                            FUBundleData fUBundleData = avatar.getComponents().get(i11);
                            if (fUBundleData != null && !TextUtils.isEmpty(fUBundleData.getPath()) && !t.i(fUBundleData.getPath())) {
                                arrayList.add(Integer.valueOf(i11));
                                sb2.append(" " + (fUBundleData.getName() + ":" + fUBundleData.getPath() + " isFileNotExists"));
                            }
                        }
                        String string = sb2.toString();
                        if (TextUtils.isEmpty(string)) {
                            sceneA.addAvatar(avatar, new O());
                        } else {
                            Cc.b.b(4, "FaceUnityHelper", "checkAvatarIsLegal:" + string);
                        }
                    }
                    od.a.b.getClass();
                    HashMap map = new HashMap();
                    try {
                        String strA = C1370a.a("demo/human_drive_animation.json");
                        if (strA != null) {
                            JSONArray jSONArray = new JSONArray(strA);
                            for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i12);
                                map.put(jSONObjectOptJSONObject.optString("name"), new FUAnimationBundleData(i.u(jSONObjectOptJSONObject.optString("bundle")), "", FULogicNodeEnum.DEFAULT.getNodeName(), jSONObjectOptJSONObject.optInt("looper") == 1));
                            }
                        }
                    } catch (JSONException e) {
                        Log.e("DriveSourceRepo", "getAnimations: " + e.getMessage(), new Object[0]);
                    }
                    this.f26763j = map;
                    return;
                }
                return;
            }
            Cc.b.b(4, "SceneAvatarData", "getSceneStateBean sceneAvatarBean isEmpty");
        }
        fVar = null;
        this.d = fVar;
        if (fVar == null) {
        }
    }

    public static Avatar l(@NonNull Avatar avatar) {
        Avatar avatarClone = avatar.clone();
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (EnumC2816a enumC2816a : EnumC2816a.values()) {
            hashSet.add(enumC2816a.name());
        }
        for (FUBundleData fUBundleData : avatarClone.getComponents()) {
            if (!hashSet.contains(fUBundleData.getName())) {
                arrayList.add(fUBundleData);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            avatarClone.removeComponent((FUBundleData) it.next());
        }
        arrayList.clear();
        hashSet.clear();
        avatarClone.blendShape.setEnableExpressionBlend(false);
        return avatarClone;
    }

    public final void a(int i10) {
        if (this.f26760g.get()) {
            this.f26768o = i10;
            this.e = this.f26758c.b(i10);
            if (((Avatar) this.e.b) == null) {
                return;
            }
            ((Avatar) this.e.b).animation.resetCurrentAnimation(false);
            ((Avatar) this.e.b).animationGraph.setAnimationGraphParam("DefaultStateBlendTime", 0.0f, false);
            String str = this.f26757a.f8617r;
            if (TtmlNode.TAG_HEAD.equals(str)) {
                this.e.b = l((Avatar) this.e.b);
                ((Avatar) this.e.b).animationGraph.setAnimationGraphParam("ItemAnimActive", true, false);
            } else {
                Animation animation = ((Avatar) this.e.b).animation;
                FUAnimationBundleData fUAnimationBundleData = (FUAnimationBundleData) this.f26763j.get("no_human");
                Objects.requireNonNull(fUAnimationBundleData);
                animation.playAnimation(fUAnimationBundleData, false);
            }
            if (!this.b.getAvatars().isEmpty()) {
                this.b.getAvatars().get(0).animation.resetCurrentAnimation(false);
                Scene scene = this.b;
                scene.replaceAvatar(scene.getAvatars().get(0), (Avatar) this.e.b, new c2.c(5, this, str), false);
            } else {
                if (!TtmlNode.TAG_BODY.equals(str)) {
                    e();
                    return;
                }
                this.f26761h.set(true);
                if (i10 != -1) {
                    this.f26768o = i10;
                }
                FUSceneKit.getInstance().executeGLAction(new d(this, 0), false);
            }
        }
    }

    public final void b(AvatarItem avatarItem) {
        if (this.f26760g.get()) {
            this.e.b = l(Gd.d.f3091h.e(avatarItem));
            if (((Avatar) this.e.b) == null) {
                return;
            }
            ((Avatar) this.e.b).animation.resetCurrentAnimation(false);
            this.e.f3500a = avatarItem;
            if (this.b.getAvatars().isEmpty()) {
                this.b.addAvatar((Avatar) this.e.b, null, false);
            } else {
                this.b.getAvatars().get(0).animation.resetCurrentAnimation(false);
                Scene scene = this.b;
                scene.replaceAvatar(scene.getAvatars().get(0), (Avatar) this.e.b, null, false);
            }
            if (this.f26769p == 9) {
                n(0);
            }
        }
    }

    public final void c() {
        FUSceneKit.getInstance().executeGLAction(new C2789c(this, 1), false);
    }

    public final void d() {
        FURenderKit.getInstance().setInputCameraTextureCacheCount(0);
        this.b.processorConfig.setEnableHumanProcessor(false, false);
        if (((Avatar) this.e.b) != null) {
            ((Avatar) this.e.b).animation.removeAllAnimations(false);
            ((Avatar) this.e.b).animation.resetCurrentAnimation(false);
            ((Avatar) this.e.b).processorConfig.setInstanceEnableHumanAnimDriver(false, false);
            ((Avatar) this.e.b).processorConfig.setInstanceHeadRotationZRange(-180.0f, 180.0f, false);
            ((Avatar) this.e.b).processorConfig.setInstanceEyeRotationRange(-180.0f, -180.0f, -180.0f, 180.0f, 180.0f, 180.0f, false);
            ((Avatar) this.e.b).transForm.setPosition(new FUCoordinate3DData(0.0f, 0.0f, 0.0f), false);
            sd.c cVar = this.f26764k;
            if (cVar != null) {
                l.u(CameraSchedulers.sMainThreadScheduler, new i1.f(cVar, 7));
            }
        }
        if (this.f26775v == 2) {
            this.f26775v = 1;
        }
    }

    public final void e() {
        this.f26761h.set(true);
        FUSceneKit.getInstance().executeGLAction(new s(this, 1), false);
    }

    public final void f(boolean z4) {
        this.f26772s = z4;
        if (z4) {
            this.f26765l.loadAIProcessor(Id.b.b, FUAITypeEnum.FUAITYPE_FACEPROCESSOR);
            this.f26765l.setMaxFaces(1);
        }
        this.f26765l.setFaceProcessorUseCaptureEyeLookCam(z4);
        this.b.processorConfig.setEnableFaceProcessor(z4, false);
        this.b.processorConfig.setEnableFaceProcessorTransitionWhenLostFace(z4, false);
        this.b.processorConfig.setEnableFaceProcessorTransitionWhenDetectFace(z4, false);
        if (((Avatar) this.e.b) != null) {
            ((Avatar) this.e.b).blendShape.setEnableExpressionBlend(false, false);
            ((Avatar) this.e.b).eyeFocusToCamera.setEnableEyeFocusToCamera(!z4, false);
            if (z4) {
                ((Avatar) this.e.b).processorConfig.setInstanceEyeRotationRange(-6.0f, -180.0f, -180.0f, 6.0f, 180.0f, 180.0f, false);
            } else {
                ((Avatar) this.e.b).eyeFocusToCamera.setInstanceFocusEyeToCameraParams(0.0f, 0.0f, 0.5f, false);
            }
        }
    }

    public final FUCoordinate3DData g() {
        int i10 = this.f26775v;
        if (i10 == 0) {
            FUCoordinate3DData fUCoordinate3DData = C2848a.f23318a;
            return new FUCoordinate3DData(fUCoordinate3DData.getX(), fUCoordinate3DData.getY(), fUCoordinate3DData.getZ());
        }
        if (i10 != 2) {
            FUCoordinate3DData fUCoordinate3DData2 = C2848a.b;
            return new FUCoordinate3DData(fUCoordinate3DData2.getX(), fUCoordinate3DData2.getY(), fUCoordinate3DData2.getZ());
        }
        FUCoordinate3DData fUCoordinate3DData3 = C2848a.f23319c;
        return new FUCoordinate3DData(fUCoordinate3DData3.getX(), fUCoordinate3DData3.getY(), fUCoordinate3DData3.getZ());
    }

    public final void h() {
        this.f26774u.postDelayed(new gd.i(this, 4), 40L);
    }

    public final void i() {
        this.b.businessSupport.setEnableTrigger(true, false);
        this.b.processorConfig.setEnableFaceProcessor(true, false);
        this.b.processorConfig.setEnableFaceProcessorTransitionWhenLostFace(true, false);
        this.b.processorConfig.setEnableFaceProcessorTransitionWhenDetectFace(true, false);
        if (((Avatar) this.e.b) != null) {
            this.e.b = l((Avatar) this.e.b);
            ((Avatar) this.e.b).animation.removeAllAnimations(false);
            ((Avatar) this.e.b).animation.resetCurrentAnimation(false);
            ((Avatar) this.e.b).animationGraph.setAnimationGraphParam("ItemAnimActive", true, false);
            ((Avatar) this.e.b).eyeFocusToCamera.setEnableEyeFocusToCamera(false, false);
            this.b.getAvatars();
            if (this.b.getAvatars().isEmpty()) {
                this.b.addAvatar((Avatar) this.e.b, new p(this, 9), false);
            } else {
                Scene scene = this.b;
                scene.replaceAvatar(scene.getAvatars().get(0), (Avatar) this.e.b, new p(this, 9), false);
            }
        }
    }

    public final void j(FUCoordinate3DData fUCoordinate3DData) {
        this.b.cameraAnimation.setAnimation(null, false);
        this.b.processorConfig.setEnableHumanProcessor(this.f26770q, false);
        this.f26765l.setHumanProcessorEnableBVHOutput(false);
        this.b.cameraAnimationGraph.setAnimationGraphParam("BaseBlendNodeBlendTime0", 0.0f, false);
        if (((Avatar) this.e.b) != null) {
            this.e = this.f26758c.b(this.f26768o);
            ((Avatar) this.e.b).processorConfig.setInstanceRiggingRetargeterAvatarFollowMode(FUAIHumanAvatarFollowModeEnum.FUAIHUMAN_FOLLOW_MODE_STAGE, false);
            ((Avatar) this.e.b).processorConfig.setInstanceEnableHumanAnimDriver(true, false);
            ((Avatar) this.e.b).processorConfig.setInstanceHumanProcessorFaceProcessorRotationWeight(0.0f, false);
            ((Avatar) this.e.b).processorConfig.setInstanceHeadRotationZRange(-70.0f, 70.0f, false);
            ((Avatar) this.e.b).transForm.setPosition(fUCoordinate3DData, false);
            ((Avatar) this.e.b).animation.resetCurrentAnimation(false);
            ((Avatar) this.e.b).animationGraph.setAnimationGraphParam("DefaultStateBlendTime", 0.0f, false);
            Animation animation = ((Avatar) this.e.b).animation;
            FUAnimationBundleData fUAnimationBundleData = (FUAnimationBundleData) this.f26763j.get("no_human");
            Objects.requireNonNull(fUAnimationBundleData);
            animation.playAnimation(fUAnimationBundleData, false);
            this.b.getAvatars();
            if (this.b.getAvatars().isEmpty()) {
                this.b.addAvatar((Avatar) this.e.b, new Fc.a(this, 9), false);
            } else {
                Scene scene = this.b;
                scene.replaceAvatar(scene.getAvatars().get(0), (Avatar) this.e.b, new Fc.a(this, 9), false);
            }
        }
    }

    public final void k() {
        sd.c cVar = this.f26764k;
        if (cVar != null) {
            HashMap map = this.f26763j;
            FUAnimationBundleData fUAnimationBundleData = (FUAnimationBundleData) map.get("no_human");
            cVar.b = fUAnimationBundleData;
            Avatar avatar = cVar.f28335a;
            if (avatar != null) {
                avatar.animation.addAnimation(fUAnimationBundleData, false);
            }
            this.f26764k.a((FUAnimationBundleData) map.get(com.xiaomi.onetrack.h.d.a.f20301j));
            this.f26766m = false;
        }
    }

    public final void m(int i10) {
        this.f26775v = i10;
        if (i10 != 0) {
            if (i10 == 1 || i10 == 2) {
                this.b.camera.setEnableRenderCamera(false, false);
                this.b.cameraAnimation.setAnimation(null, false);
            }
        } else if (this.d != null) {
            this.b.camera.setEnableRenderCamera(true, false);
            this.b.cameraAnimation.setAnimation(null, false);
            this.d.f4376c = null;
        }
        if (((Avatar) this.e.b) != null) {
            ((Avatar) this.e.b).transForm.setPosition(g(), false);
        }
    }

    public final void n(int i10) {
        if (this.f26760g.get()) {
            this.f26769p = i10;
            if (i10 >= 0) {
                if (this.f26771r == null) {
                    this.f26771r = new C2903a(new FUBundleData("demo/fuzzytoonfilter.bundle"));
                    FURenderKit.getInstance().getPropContainer().addProp(this.f26771r);
                }
                this.f26771r.setItemParam("style", Integer.valueOf(i10));
                return;
            }
            if (this.f26771r != null) {
                FURenderKit.getInstance().getPropContainer().removeProp(this.f26771r);
                this.f26771r = null;
            }
        }
    }
}

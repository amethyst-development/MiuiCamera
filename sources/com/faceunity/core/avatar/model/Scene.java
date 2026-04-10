package com.faceunity.core.avatar.model;

import V1.A;
import We.s;
import Xe.m;
import androidx.annotation.Nullable;
import com.faceunity.core.avatar.base.BaseSceneAttribute;
import com.faceunity.core.avatar.control.AvatarController;
import com.faceunity.core.avatar.entity.FUAAvatarData;
import com.faceunity.core.avatar.entity.FUASceneData;
import com.faceunity.core.avatar.scene.BusinessSupport;
import com.faceunity.core.avatar.scene.Camera;
import com.faceunity.core.avatar.scene.CameraAnimation;
import com.faceunity.core.avatar.scene.CameraAnimationGraph;
import com.faceunity.core.avatar.scene.ProcessorConfig;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUColorRGBData;
import com.faceunity.core.entity.FUSceneCustomTextureBundleData;
import com.faceunity.core.listener.OnExecuteListener;
import com.faceunity.toolbox.utils.FULogger;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.onetrack.b.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.C;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b%\u0018\u0000 {2\u00020\u0001:\u0001{B\u001f\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\b\u0010\tJ#\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0016\u0010\tJ#\u0010\u0017\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0017\u0010\u000fJ\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0007¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u00020\r2\u0006\u0010 \u001a\u00020\u001d2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0004\b#\u0010\u0019J\u001f\u0010$\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b$\u0010\u001cJ\u0011\u0010%\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b%\u0010\tJ#\u0010&\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b&\u0010\u000fJ\u001d\u0010*\u001a\u0012\u0012\u0004\u0012\u00020(0'j\b\u0012\u0004\u0012\u00020(`)¢\u0006\u0004\b*\u0010+J\u0015\u0010-\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020(¢\u0006\u0004\b-\u0010.J-\u00101\u001a\u00020\r2\u0006\u0010,\u001a\u00020(2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b1\u00102J-\u00103\u001a\u00020\r2\u0006\u0010,\u001a\u00020(2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b3\u00102J%\u00104\u001a\u00020\r2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b4\u00105J9\u00108\u001a\u00020\r2\b\u00106\u001a\u0004\u0018\u00010(2\b\u00107\u001a\u0004\u0018\u00010(2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b8\u00109J\u000f\u0010=\u001a\u00020:H\u0000¢\u0006\u0004\b;\u0010<J\r\u0010>\u001a\u00020\u0000¢\u0006\u0004\b>\u0010?J\u001d\u0010D\u001a\u00020\r2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020\r0@H\u0000¢\u0006\u0004\bB\u0010CR\u0014\u0010F\u001a\u00020E8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010I\u001a\u00020H8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u0014\u0010L\u001a\u00020K8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010O\u001a\u00020N8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010R\u001a\u00020Q8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\bR\u0010SR*\u0010T\u001a\u0012\u0012\u0004\u0012\u00020(0'j\b\u0012\u0004\u0012\u00020(`)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010+R\u0014\u0010X\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR$\u0010Z\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010\t\"\u0004\b]\u0010^R$\u0010_\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010\u0012\"\u0004\bb\u0010cR$\u0010d\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bd\u0010[\u001a\u0004\be\u0010\t\"\u0004\bf\u0010^R$\u0010g\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010\u0019\"\u0004\bj\u0010kR$\u0010l\u001a\u0004\u0018\u00010\u001d8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010\u001f\"\u0004\bo\u0010pR$\u0010q\u001a\u0004\u0018\u00010\u000b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bq\u0010h\u001a\u0004\br\u0010\u0019\"\u0004\bs\u0010kR$\u0010t\u001a\u0004\u0018\u00010\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bt\u0010[\u001a\u0004\bu\u0010\t\"\u0004\bv\u0010^R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010[\u001a\u0004\bw\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010x\u001a\u0004\by\u0010z¨\u0006|"}, d2 = {"Lcom/faceunity/core/avatar/model/Scene;", "Lcom/faceunity/core/avatar/base/BaseSceneAttribute;", "Lcom/faceunity/core/entity/FUBundleData;", "avatarConfigBundle", "", "itemListJson", "<init>", "(Lcom/faceunity/core/entity/FUBundleData;Ljava/lang/String;)V", "getBackgroundBundle", "()Lcom/faceunity/core/entity/FUBundleData;", "bundleData", "", "needBackgroundThread", "LWe/s;", "setBackgroundBundle", "(Lcom/faceunity/core/entity/FUBundleData;Z)V", "Lcom/faceunity/core/entity/FUColorRGBData;", "getBackgroundColor", "()Lcom/faceunity/core/entity/FUColorRGBData;", TtmlNode.ATTR_TTS_BACKGROUND_COLOR, "setBackgroundColor", "(Lcom/faceunity/core/entity/FUColorRGBData;Z)V", "getForegroundBundle", "setForegroundBundle", "getEnableShadow", "()Ljava/lang/Boolean;", "enable", "setEnableShadow", "(ZZ)V", "", "getShadowPCFLevel", "()Ljava/lang/Integer;", a.d, "setShadowPCFLevel", "(IZ)V", "getEnableLowQualityLighting", "setEnableLowQualityLighting", "getLightingBundle", "setLightingBundle", "Ljava/util/ArrayList;", "Lcom/faceunity/core/avatar/model/Avatar;", "Lkotlin/collections/ArrayList;", "getAvatars", "()Ljava/util/ArrayList;", "avatar", "containsAvatar", "(Lcom/faceunity/core/avatar/model/Avatar;)Z", "Lcom/faceunity/core/listener/OnExecuteListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "addAvatar", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/listener/OnExecuteListener;Z)V", "removeAvatar", "removeAllAvatar", "(Lcom/faceunity/core/listener/OnExecuteListener;Z)V", "oldAvatar", "newAvatar", "replaceAvatar", "(Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/avatar/model/Avatar;Lcom/faceunity/core/listener/OnExecuteListener;Z)V", "Lcom/faceunity/core/avatar/entity/FUASceneData;", "buildFUASceneData$lib_core_release", "()Lcom/faceunity/core/avatar/entity/FUASceneData;", "buildFUASceneData", "clone", "()Lcom/faceunity/core/avatar/model/Scene;", "Lkotlin/Function0;", "unit", "reentrantLock$lib_core_release", "(Llf/a;)V", "reentrantLock", "Lcom/faceunity/core/avatar/scene/Camera;", "camera", "Lcom/faceunity/core/avatar/scene/Camera;", "Lcom/faceunity/core/avatar/scene/ProcessorConfig;", "processorConfig", "Lcom/faceunity/core/avatar/scene/ProcessorConfig;", "Lcom/faceunity/core/avatar/scene/CameraAnimationGraph;", "cameraAnimationGraph", "Lcom/faceunity/core/avatar/scene/CameraAnimationGraph;", "Lcom/faceunity/core/avatar/scene/CameraAnimation;", "cameraAnimation", "Lcom/faceunity/core/avatar/scene/CameraAnimation;", "Lcom/faceunity/core/avatar/scene/BusinessSupport;", "businessSupport", "Lcom/faceunity/core/avatar/scene/BusinessSupport;", "mAvatars", "Ljava/util/ArrayList;", "getMAvatars$lib_core_release", "Ljava/util/concurrent/locks/ReentrantLock;", "mAvatarsLock", "Ljava/util/concurrent/locks/ReentrantLock;", "mBackgroundBundle", "Lcom/faceunity/core/entity/FUBundleData;", "getMBackgroundBundle$lib_core_release", "setMBackgroundBundle$lib_core_release", "(Lcom/faceunity/core/entity/FUBundleData;)V", "mBackgroundColor", "Lcom/faceunity/core/entity/FUColorRGBData;", "getMBackgroundColor$lib_core_release", "setMBackgroundColor$lib_core_release", "(Lcom/faceunity/core/entity/FUColorRGBData;)V", "mForegroundBundle", "getMForegroundBundle$lib_core_release", "setMForegroundBundle$lib_core_release", "mEnableShadow", "Ljava/lang/Boolean;", "getMEnableShadow$lib_core_release", "setMEnableShadow$lib_core_release", "(Ljava/lang/Boolean;)V", "mShadowPCFLevel", "Ljava/lang/Integer;", "getMShadowPCFLevel$lib_core_release", "setMShadowPCFLevel$lib_core_release", "(Ljava/lang/Integer;)V", "mEnableLowQualityLighting", "getMEnableLowQualityLighting$lib_core_release", "setMEnableLowQualityLighting$lib_core_release", "mLightingBundle", "getMLightingBundle$lib_core_release", "setMLightingBundle$lib_core_release", "getAvatarConfigBundle", "Ljava/lang/String;", "getItemListJson", "()Ljava/lang/String;", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class Scene extends BaseSceneAttribute {
    public static final String TAG = "KIT_Scene";
    private final FUBundleData avatarConfigBundle;
    public final BusinessSupport businessSupport;
    public final Camera camera;
    public final CameraAnimation cameraAnimation;
    public final CameraAnimationGraph cameraAnimationGraph;
    private final String itemListJson;
    private final ArrayList<Avatar> mAvatars;
    private final ReentrantLock mAvatarsLock;
    private FUBundleData mBackgroundBundle;
    private FUColorRGBData mBackgroundColor;
    private Boolean mEnableLowQualityLighting;
    private Boolean mEnableShadow;
    private FUBundleData mForegroundBundle;
    private FUBundleData mLightingBundle;
    private Integer mShadowPCFLevel;
    public final ProcessorConfig processorConfig;

    /* JADX INFO: renamed from: com.faceunity.core.avatar.model.Scene$removeAllAvatar$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class AnonymousClass1 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ ArrayList $removeData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ArrayList arrayList) {
            super(0);
            this.$removeData = arrayList;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ArrayList arrayList = this.$removeData;
            ArrayList<Avatar> mAvatars$lib_core_release = Scene.this.getMAvatars$lib_core_release();
            ArrayList arrayList2 = new ArrayList(m.y(mAvatars$lib_core_release, 10));
            Iterator<T> it = mAvatars$lib_core_release.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Avatar) it.next()).buildFUAAvatarData$lib_core_release());
            }
            arrayList.addAll(arrayList2);
            Scene.this.getMAvatars$lib_core_release().clear();
        }
    }

    /* JADX INFO: renamed from: com.faceunity.core.avatar.model.Scene$replaceAvatar$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"LWe/s;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 4, 2})
    public static final class C18581 extends Lambda implements InterfaceC2906a<s> {
        final /* synthetic */ C $addAvatar;
        final /* synthetic */ Avatar $newAvatar;
        final /* synthetic */ Avatar $oldAvatar;
        final /* synthetic */ C $removeAvatar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18581(Avatar avatar, C c6, Avatar avatar2, C c10) {
            super(0);
            this.$oldAvatar = avatar;
            this.$removeAvatar = c6;
            this.$newAvatar = avatar2;
            this.$addAvatar = c10;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public /* bridge */ /* synthetic */ s invoke() {
            invoke2();
            return s.f9920a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.util.ArrayList<com.faceunity.core.avatar.model.Avatar> */
        /* JADX DEBUG: Possible override for method lf.a.invoke()Ljava/lang/Object; */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v0, types: [T, com.faceunity.core.avatar.base.BaseAvatarAttribute, com.faceunity.core.avatar.model.Avatar, java.lang.Object] */
        /* JADX WARN: Type inference failed for: r0v1, types: [T, com.faceunity.core.avatar.base.BaseAvatarAttribute, com.faceunity.core.avatar.model.Avatar, java.lang.Object] */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ?? r02 = this.$oldAvatar;
            if (r02 != 0) {
                if (Scene.this.getMAvatars$lib_core_release().contains(r02)) {
                    this.$removeAvatar.f23410a = r02;
                    Scene.this.getMAvatars$lib_core_release().remove((Object) r02);
                } else {
                    FULogger.w(Scene.TAG, "has not loaded this Avatar oldAvatar:" + r02.getMAvatarId());
                }
            }
            ?? r03 = this.$newAvatar;
            if (r03 != 0) {
                if (!Scene.this.getMAvatars$lib_core_release().contains(r03)) {
                    this.$addAvatar.f23410a = r03;
                    Scene.this.getMAvatars$lib_core_release().add(r03);
                } else {
                    FULogger.w(Scene.TAG, "same newAvatar  already exists newAvatar:" + r03.getMAvatarId());
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public Scene(FUBundleData fUBundleData) {
        this(fUBundleData, null, 2, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void addAvatar$default(Scene scene, Avatar avatar, OnExecuteListener onExecuteListener, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            onExecuteListener = null;
        }
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        scene.addAvatar(avatar, onExecuteListener, z4);
    }

    public static /* synthetic */ void removeAllAvatar$default(Scene scene, OnExecuteListener onExecuteListener, boolean z4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            onExecuteListener = null;
        }
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        scene.removeAllAvatar(onExecuteListener, z4);
    }

    public static /* synthetic */ void removeAvatar$default(Scene scene, Avatar avatar, OnExecuteListener onExecuteListener, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            onExecuteListener = null;
        }
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        scene.removeAvatar(avatar, onExecuteListener, z4);
    }

    public static /* synthetic */ void replaceAvatar$default(Scene scene, Avatar avatar, Avatar avatar2, OnExecuteListener onExecuteListener, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            onExecuteListener = null;
        }
        if ((i10 & 8) != 0) {
            z4 = true;
        }
        scene.replaceAvatar(avatar, avatar2, onExecuteListener, z4);
    }

    public static /* synthetic */ void setBackgroundBundle$default(Scene scene, FUBundleData fUBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        scene.setBackgroundBundle(fUBundleData, z4);
    }

    public static /* synthetic */ void setBackgroundColor$default(Scene scene, FUColorRGBData fUColorRGBData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        scene.setBackgroundColor(fUColorRGBData, z4);
    }

    public static /* synthetic */ void setEnableLowQualityLighting$default(Scene scene, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        scene.setEnableLowQualityLighting(z4, z7);
    }

    public static /* synthetic */ void setEnableShadow$default(Scene scene, boolean z4, boolean z7, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z7 = true;
        }
        scene.setEnableShadow(z4, z7);
    }

    public static /* synthetic */ void setForegroundBundle$default(Scene scene, FUBundleData fUBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        scene.setForegroundBundle(fUBundleData, z4);
    }

    public static /* synthetic */ void setLightingBundle$default(Scene scene, FUBundleData fUBundleData, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        scene.setLightingBundle(fUBundleData, z4);
    }

    public static /* synthetic */ void setShadowPCFLevel$default(Scene scene, int i10, boolean z4, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z4 = true;
        }
        scene.setShadowPCFLevel(i10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addAvatar(Avatar avatar) {
        addAvatar$default(this, avatar, null, false, 6, null);
    }

    public final FUASceneData buildFUASceneData$lib_core_release() {
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap = new LinkedHashMap<>();
        LinkedHashMap<String, InterfaceC2906a<s>> linkedHashMap2 = new LinkedHashMap<>();
        ArrayList arrayList = new ArrayList();
        ArrayList<FUAnimationBundleData> arrayList2 = new ArrayList<>();
        ArrayList arrayList3 = new ArrayList();
        String str = this.itemListJson;
        if (str != null) {
            linkedHashMap2.put(A.e(this, new StringBuilder(), "_bindItemListJsonToScene"), new Scene$buildFUASceneData$$inlined$let$lambda$1(str, this, linkedHashMap2));
        }
        FUBundleData fUBundleData = this.mBackgroundBundle;
        if (fUBundleData != null) {
            arrayList.add(fUBundleData);
        }
        FUColorRGBData fUColorRGBData = this.mBackgroundColor;
        if (fUColorRGBData != null) {
            linkedHashMap.put(A.e(this, new StringBuilder(), "_enableBackgroundColor"), new Scene$buildFUASceneData$$inlined$let$lambda$2(this, linkedHashMap));
            linkedHashMap.put(A.e(this, new StringBuilder(), "_setBackgroundColor"), new Scene$buildFUASceneData$$inlined$let$lambda$3(fUColorRGBData, this, linkedHashMap));
        }
        FUBundleData fUBundleData2 = this.mForegroundBundle;
        if (fUBundleData2 != null) {
            arrayList.add(fUBundleData2);
        }
        Boolean bool = this.mEnableShadow;
        if (bool != null) {
            linkedHashMap.put(A.e(this, new StringBuilder(), "_enableShadow"), new Scene$buildFUASceneData$$inlined$let$lambda$4(bool.booleanValue(), this, linkedHashMap));
        }
        Integer num = this.mShadowPCFLevel;
        if (num != null) {
            linkedHashMap.put(A.e(this, new StringBuilder(), "_setInstanceShadowPCFLevel"), new Scene$buildFUASceneData$$inlined$let$lambda$5(num.intValue(), this, linkedHashMap));
        }
        Boolean bool2 = this.mEnableLowQualityLighting;
        if (bool2 != null) {
            linkedHashMap.put(A.e(this, new StringBuilder(), "_enableLowQualityLighting"), new Scene$buildFUASceneData$$inlined$let$lambda$6(bool2.booleanValue(), this, linkedHashMap));
        }
        FUBundleData fUBundleData3 = this.mLightingBundle;
        if (fUBundleData3 != null) {
            arrayList.add(fUBundleData3);
        }
        this.camera.loadParams$lib_core_release(linkedHashMap);
        this.processorConfig.loadParams$lib_core_release(linkedHashMap);
        this.cameraAnimationGraph.loadParams$lib_core_release(linkedHashMap, linkedHashMap2);
        this.cameraAnimation.loadParams$lib_core_release(arrayList2);
        this.businessSupport.loadParams$lib_core_release(linkedHashMap);
        Iterator<T> it = getAvatars().iterator();
        while (it.hasNext()) {
            arrayList3.add(((Avatar) it.next()).buildFUAAvatarData$lib_core_release());
        }
        setHasLoaded$lib_core_release(true);
        return new FUASceneData(getMSceneId(), this.avatarConfigBundle, arrayList, arrayList2, arrayList3, linkedHashMap, linkedHashMap2);
    }

    public final Scene clone() {
        FUBundleData fUBundleData = this.avatarConfigBundle;
        Scene scene = new Scene(fUBundleData != null ? fUBundleData.clone() : null, this.itemListJson);
        Iterator<T> it = getAvatars().iterator();
        while (it.hasNext()) {
            scene.mAvatars.add(((Avatar) it.next()).clone());
        }
        FUBundleData fUBundleData2 = this.mBackgroundBundle;
        scene.mBackgroundBundle = fUBundleData2 != null ? fUBundleData2.clone() : null;
        FUColorRGBData fUColorRGBData = this.mBackgroundColor;
        scene.mBackgroundColor = fUColorRGBData != null ? fUColorRGBData.clone() : null;
        FUBundleData fUBundleData3 = this.mForegroundBundle;
        scene.mForegroundBundle = fUBundleData3 != null ? fUBundleData3.clone() : null;
        scene.mEnableShadow = this.mEnableShadow;
        scene.mShadowPCFLevel = this.mShadowPCFLevel;
        FUBundleData fUBundleData4 = this.mLightingBundle;
        scene.mLightingBundle = fUBundleData4 != null ? fUBundleData4.clone() : null;
        scene.mEnableLowQualityLighting = this.mEnableLowQualityLighting;
        scene.camera.clone$lib_core_release(this.camera);
        scene.cameraAnimationGraph.clone$lib_core_release(this.cameraAnimationGraph);
        scene.cameraAnimation.clone$lib_core_release(this.cameraAnimation);
        scene.processorConfig.clone$lib_core_release(this.processorConfig);
        scene.businessSupport.clone$lib_core_release(this.businessSupport);
        return scene;
    }

    public final boolean containsAvatar(Avatar avatar) {
        l.f(avatar, "avatar");
        this.mAvatarsLock.lock();
        try {
            return this.mAvatars.contains(avatar);
        } finally {
            this.mAvatarsLock.unlock();
        }
    }

    public final FUBundleData getAvatarConfigBundle() {
        return this.avatarConfigBundle;
    }

    public final ArrayList<Avatar> getAvatars() {
        this.mAvatarsLock.lock();
        try {
            return new ArrayList<>(this.mAvatars);
        } finally {
            this.mAvatarsLock.unlock();
        }
    }

    @Nullable
    /* JADX INFO: renamed from: getBackgroundBundle, reason: from getter */
    public final FUBundleData getMBackgroundBundle() {
        return this.mBackgroundBundle;
    }

    @Nullable
    /* JADX INFO: renamed from: getBackgroundColor, reason: from getter */
    public final FUColorRGBData getMBackgroundColor() {
        return this.mBackgroundColor;
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableLowQualityLighting, reason: from getter */
    public final Boolean getMEnableLowQualityLighting() {
        return this.mEnableLowQualityLighting;
    }

    @Nullable
    /* JADX INFO: renamed from: getEnableShadow, reason: from getter */
    public final Boolean getMEnableShadow() {
        return this.mEnableShadow;
    }

    @Nullable
    /* JADX INFO: renamed from: getForegroundBundle, reason: from getter */
    public final FUBundleData getMForegroundBundle() {
        return this.mForegroundBundle;
    }

    public final String getItemListJson() {
        return this.itemListJson;
    }

    @Nullable
    /* JADX INFO: renamed from: getLightingBundle, reason: from getter */
    public final FUBundleData getMLightingBundle() {
        return this.mLightingBundle;
    }

    public final ArrayList<Avatar> getMAvatars$lib_core_release() {
        return this.mAvatars;
    }

    public final FUBundleData getMBackgroundBundle$lib_core_release() {
        return this.mBackgroundBundle;
    }

    public final FUColorRGBData getMBackgroundColor$lib_core_release() {
        return this.mBackgroundColor;
    }

    public final Boolean getMEnableLowQualityLighting$lib_core_release() {
        return this.mEnableLowQualityLighting;
    }

    public final Boolean getMEnableShadow$lib_core_release() {
        return this.mEnableShadow;
    }

    public final FUBundleData getMForegroundBundle$lib_core_release() {
        return this.mForegroundBundle;
    }

    public final FUBundleData getMLightingBundle$lib_core_release() {
        return this.mLightingBundle;
    }

    /* JADX INFO: renamed from: getMShadowPCFLevel$lib_core_release, reason: from getter */
    public final Integer getMShadowPCFLevel() {
        return this.mShadowPCFLevel;
    }

    @Nullable
    public final Integer getShadowPCFLevel() {
        return this.mShadowPCFLevel;
    }

    public final void reentrantLock$lib_core_release(InterfaceC2906a<s> unit) {
        l.f(unit, "unit");
        this.mAvatarsLock.lock();
        try {
            unit.invoke();
        } finally {
            this.mAvatarsLock.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeAllAvatar() {
        removeAllAvatar$default(this, null, false, 3, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeAvatar(Avatar avatar) {
        removeAvatar$default(this, avatar, null, false, 6, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void replaceAvatar(Avatar avatar, Avatar avatar2) {
        replaceAvatar$default(this, avatar, avatar2, null, false, 12, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setBackgroundBundle(FUBundleData fUBundleData) {
        setBackgroundBundle$default(this, fUBundleData, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setBackgroundColor(FUColorRGBData fUColorRGBData) {
        setBackgroundColor$default(this, fUColorRGBData, false, 2, null);
    }

    public final void setEnableLowQualityLighting(boolean enable, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableLowQualityLighting(getMSceneId(), enable, needBackgroundThread);
        }
        this.mEnableLowQualityLighting = Boolean.valueOf(enable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setEnableShadow(boolean z4) {
        setEnableShadow$default(this, z4, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setForegroundBundle(FUBundleData fUBundleData) {
        setForegroundBundle$default(this, fUBundleData, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setLightingBundle(FUBundleData fUBundleData) {
        setLightingBundle$default(this, fUBundleData, false, 2, null);
    }

    public final void setMBackgroundBundle$lib_core_release(FUBundleData fUBundleData) {
        this.mBackgroundBundle = fUBundleData;
    }

    public final void setMBackgroundColor$lib_core_release(FUColorRGBData fUColorRGBData) {
        this.mBackgroundColor = fUColorRGBData;
    }

    public final void setMEnableLowQualityLighting$lib_core_release(Boolean bool) {
        this.mEnableLowQualityLighting = bool;
    }

    public final void setMEnableShadow$lib_core_release(Boolean bool) {
        this.mEnableShadow = bool;
    }

    public final void setMForegroundBundle$lib_core_release(FUBundleData fUBundleData) {
        this.mForegroundBundle = fUBundleData;
    }

    public final void setMLightingBundle$lib_core_release(FUBundleData fUBundleData) {
        this.mLightingBundle = fUBundleData;
    }

    public final void setMShadowPCFLevel$lib_core_release(Integer num) {
        this.mShadowPCFLevel = num;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setShadowPCFLevel(int i10) {
        setShadowPCFLevel$default(this, i10, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public Scene(FUBundleData fUBundleData, String str) {
        this.avatarConfigBundle = fUBundleData;
        this.itemListJson = str;
        Camera camera = new Camera();
        this.camera = camera;
        ProcessorConfig processorConfig = new ProcessorConfig();
        this.processorConfig = processorConfig;
        CameraAnimationGraph cameraAnimationGraph = new CameraAnimationGraph();
        this.cameraAnimationGraph = cameraAnimationGraph;
        CameraAnimation cameraAnimation = new CameraAnimation();
        this.cameraAnimation = cameraAnimation;
        BusinessSupport businessSupport = new BusinessSupport();
        this.businessSupport = businessSupport;
        this.mAvatars = new ArrayList<>();
        this.mAvatarsLock = new ReentrantLock(true);
        setMSceneId$lib_core_release(System.nanoTime());
        camera.setMSceneId$lib_core_release(getMSceneId());
        processorConfig.setMSceneId$lib_core_release(getMSceneId());
        cameraAnimationGraph.setMSceneId$lib_core_release(getMSceneId());
        cameraAnimation.setMSceneId$lib_core_release(getMSceneId());
        businessSupport.setMSceneId$lib_core_release(getMSceneId());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void addAvatar(Avatar avatar, OnExecuteListener onExecuteListener) {
        addAvatar$default(this, avatar, onExecuteListener, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void removeAllAvatar(OnExecuteListener onExecuteListener) {
        removeAllAvatar$default(this, onExecuteListener, false, 2, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void removeAvatar(Avatar avatar, OnExecuteListener onExecuteListener) {
        removeAvatar$default(this, avatar, onExecuteListener, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void replaceAvatar(Avatar avatar, Avatar avatar2, OnExecuteListener onExecuteListener) {
        replaceAvatar$default(this, avatar, avatar2, onExecuteListener, false, 8, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setBackgroundBundle(FUBundleData bundleData, boolean needBackgroundThread) {
        FUBundleData fUBundleData = this.mBackgroundBundle;
        if (fUBundleData instanceof FUSceneCustomTextureBundleData) {
            ((FUSceneCustomTextureBundleData) fUBundleData).setMSceneId$lib_core_release(-1L);
        }
        if (bundleData instanceof FUSceneCustomTextureBundleData) {
            FUSceneCustomTextureBundleData fUSceneCustomTextureBundleData = (FUSceneCustomTextureBundleData) bundleData;
            fUSceneCustomTextureBundleData.setMSceneId$lib_core_release(getMSceneId());
            fUSceneCustomTextureBundleData.setForeground$lib_core_release(false);
        }
        this.mBackgroundBundle = bundleData;
        if (getHasLoaded()) {
            if (fUBundleData == null && bundleData != null) {
                getMFUAvatarController$lib_core_release().loadSceneItemBundle(getMSceneId(), bundleData, needBackgroundThread);
                return;
            }
            if (fUBundleData != null && bundleData != null && !l.a(fUBundleData.getPath(), bundleData.getPath())) {
                getMFUAvatarController$lib_core_release().replaceSceneItemBundle(getMSceneId(), fUBundleData, bundleData, needBackgroundThread);
            } else {
                if (fUBundleData == null || bundleData != null) {
                    return;
                }
                getMFUAvatarController$lib_core_release().removeSceneItemBundle(getMSceneId(), fUBundleData, needBackgroundThread);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setBackgroundColor(FUColorRGBData backgroundColor, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            if (backgroundColor != null) {
                getMFUAvatarController$lib_core_release().enableBackgroundColor(getMSceneId(), true, needBackgroundThread);
                getMFUAvatarController$lib_core_release().setBackgroundColor(getMSceneId(), backgroundColor, needBackgroundThread);
            } else {
                getMFUAvatarController$lib_core_release().enableBackgroundColor(getMSceneId(), false, needBackgroundThread);
            }
        }
        this.mBackgroundColor = backgroundColor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setEnableShadow(boolean enable, boolean needBackgroundThread) {
        this.mEnableShadow = Boolean.valueOf(enable);
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().enableShadow(getMSceneId(), enable, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setForegroundBundle(FUBundleData bundleData, boolean needBackgroundThread) {
        FUBundleData fUBundleData = this.mForegroundBundle;
        if (fUBundleData instanceof FUSceneCustomTextureBundleData) {
            ((FUSceneCustomTextureBundleData) fUBundleData).setMSceneId$lib_core_release(-1L);
        }
        if (bundleData instanceof FUSceneCustomTextureBundleData) {
            FUSceneCustomTextureBundleData fUSceneCustomTextureBundleData = (FUSceneCustomTextureBundleData) bundleData;
            fUSceneCustomTextureBundleData.setMSceneId$lib_core_release(getMSceneId());
            fUSceneCustomTextureBundleData.setForeground$lib_core_release(true);
        }
        this.mForegroundBundle = bundleData;
        if (getHasLoaded()) {
            if (fUBundleData == null && bundleData != null) {
                getMFUAvatarController$lib_core_release().loadSceneItemBundle(getMSceneId(), bundleData, needBackgroundThread);
                return;
            }
            if (fUBundleData != null && bundleData != null && !l.a(fUBundleData.getPath(), bundleData.getPath())) {
                getMFUAvatarController$lib_core_release().replaceSceneItemBundle(getMSceneId(), fUBundleData, bundleData, needBackgroundThread);
            } else {
                if (fUBundleData == null || bundleData != null) {
                    return;
                }
                getMFUAvatarController$lib_core_release().removeSceneItemBundle(getMSceneId(), fUBundleData, needBackgroundThread);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setLightingBundle(FUBundleData bundleData, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            FUBundleData fUBundleData = this.mLightingBundle;
            if (fUBundleData == null && bundleData != null) {
                getMFUAvatarController$lib_core_release().loadSceneItemBundle(getMSceneId(), bundleData, needBackgroundThread);
            } else if (fUBundleData != null && bundleData != null && !l.a(fUBundleData.getPath(), bundleData.getPath())) {
                getMFUAvatarController$lib_core_release().replaceSceneItemBundle(getMSceneId(), fUBundleData, bundleData, needBackgroundThread);
            } else if (fUBundleData != null && bundleData == null) {
                getMFUAvatarController$lib_core_release().removeSceneItemBundle(getMSceneId(), fUBundleData, needBackgroundThread);
            }
        }
        this.mLightingBundle = bundleData;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setShadowPCFLevel(int level, boolean needBackgroundThread) {
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().setInstanceShadowPCFLevel(getMSceneId(), level, needBackgroundThread);
        }
        this.mShadowPCFLevel = Integer.valueOf(level);
    }

    public final void addAvatar(Avatar avatar, OnExecuteListener listener, boolean needBackgroundThread) {
        l.f(avatar, "avatar");
        replaceAvatar(null, avatar, listener, needBackgroundThread);
    }

    public final void removeAllAvatar(OnExecuteListener listener, boolean needBackgroundThread) {
        ArrayList arrayList = new ArrayList();
        reentrantLock$lib_core_release(new AnonymousClass1(arrayList));
        if (getHasLoaded()) {
            getMFUAvatarController$lib_core_release().removeAvatar$lib_core_release(getMSceneId(), arrayList, listener, needBackgroundThread);
        }
    }

    public final void removeAvatar(Avatar avatar, OnExecuteListener listener, boolean needBackgroundThread) {
        l.f(avatar, "avatar");
        replaceAvatar(avatar, null, listener, needBackgroundThread);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v4, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r9v1, resolved type: com.faceunity.core.avatar.entity.FUAAvatarData */
    /* JADX WARN: Multi-variable type inference failed */
    public final void replaceAvatar(Avatar oldAvatar, Avatar newAvatar, OnExecuteListener listener, boolean needBackgroundThread) {
        if (l.a(oldAvatar, newAvatar)) {
            StringBuilder sb2 = new StringBuilder("replaceAvatar failed  oldAvatar == newAvatar   oldAvatar:");
            sb2.append(oldAvatar != null ? Long.valueOf(oldAvatar.getMAvatarId()) : null);
            FULogger.w(TAG, sb2.toString());
            return;
        }
        C c6 = new C();
        c6.f23410a = null;
        C c10 = new C();
        c10.f23410a = null;
        reentrantLock$lib_core_release(new C18581(oldAvatar, c6, newAvatar, c10));
        if (l.a((Avatar) c6.f23410a, (Avatar) c10.f23410a) || !getHasLoaded()) {
            return;
        }
        AvatarController mFUAvatarController$lib_core_release = getMFUAvatarController$lib_core_release();
        long mSceneId = getMSceneId();
        Avatar avatar = (Avatar) c6.f23410a;
        FUAAvatarData fUAAvatarDataBuildFUAAvatarData$lib_core_release = avatar != null ? avatar.buildFUAAvatarData$lib_core_release() : null;
        Avatar avatar2 = (Avatar) c10.f23410a;
        mFUAvatarController$lib_core_release.replaceAvatar$lib_core_release(mSceneId, fUAAvatarDataBuildFUAAvatarData$lib_core_release, avatar2 != null ? avatar2.buildFUAAvatarData$lib_core_release() : null, listener, needBackgroundThread);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0005: CONSTRUCTOR 
      (r1v0 com.faceunity.core.entity.FUBundleData)
      (wrap:java.lang.String:?: TERNARY null = ((wrap:int:0x0000: ARITH (r3v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null java.lang.String) : (r2v0 java.lang.String))
     A[MD:(com.faceunity.core.entity.FUBundleData, java.lang.String):void (m)] (LINE:16) call: com.faceunity.core.avatar.model.Scene.<init>(com.faceunity.core.entity.FUBundleData, java.lang.String):void type: THIS */
    public /* synthetic */ Scene(FUBundleData fUBundleData, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fUBundleData, (i10 & 2) != 0 ? null : str);
    }
}

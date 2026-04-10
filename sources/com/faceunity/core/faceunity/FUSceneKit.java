package com.faceunity.core.faceunity;

import Ag.a;
import We.f;
import We.s;
import com.faceunity.core.avatar.business.FrameActionExecutor;
import com.faceunity.core.avatar.control.AvatarController;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUAvatarAnimFilterParams;
import com.faceunity.core.entity.FUAvatarComponentModifyResult;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.listener.OnExecuteListener;
import com.faceunity.core.support.FUSDKController;
import com.faceunity.toolbox.utils.FULogger;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.onetrack.api.al;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 J2\u00020\u0001:\u0001JB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0010J5\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0018j\b\u0012\u0004\u0012\u00020\t`\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\bJ\u0015\u0010 \u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\u0006¢\u0006\u0004\b\"\u0010\u0003J\u0015\u0010#\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b&\u0010!J\u000f\u0010'\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b'\u0010%J\r\u0010(\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u0003J-\u0010+\u001a\u00020\u00062\u0006\u0010*\u001a\u00020)2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020\u00062\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060-2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b/\u00100J\u0015\u00103\u001a\u00020\u00062\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J/\u0010:\u001a\u0004\u0018\u0001092\u0006\u00105\u001a\u00020\u00042\u0006\u00106\u001a\u00020\u001e2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u001e07H\u0007¢\u0006\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020<8@X\u0080\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u001a\u0010C\u001a\b\u0012\u0004\u0012\u00020\t0B8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u0018\u0010E\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010G\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0018\u0010I\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010H¨\u0006K"}, d2 = {"Lcom/faceunity/core/faceunity/FUSceneKit;", "", "<init>", "()V", "Lcom/faceunity/core/entity/FUBundleData;", "bundleData", "LWe/s;", "bindControlBundle", "(Lcom/faceunity/core/entity/FUBundleData;)V", "Lcom/faceunity/core/avatar/model/Scene;", "scene", "Lcom/faceunity/core/listener/OnExecuteListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "needBackgroundThread", "addScene", "(Lcom/faceunity/core/avatar/model/Scene;Lcom/faceunity/core/listener/OnExecuteListener;Z)V", "removeScene", "oldScene", "newScene", "replaceScene", "(Lcom/faceunity/core/avatar/model/Scene;Lcom/faceunity/core/avatar/model/Scene;Lcom/faceunity/core/listener/OnExecuteListener;Z)V", "setCurrentScene", "(Lcom/faceunity/core/avatar/model/Scene;Z)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getAllScene", "()Ljava/util/ArrayList;", "bundle", "preloadBundle", "", al.f19770I, "removePreLoadedBundle", "(Ljava/lang/String;)V", "release", "setProgramBinaryDirectory", "getProgramBinaryDirectory", "()Ljava/lang/String;", "setBundleExternalStorageCacheDirectory", "getBundleExternalStorageCacheDirectory", "cacheBundleToExternalStorage", "Lcom/faceunity/core/avatar/business/FrameActionExecutor;", "executor", "executeFrameAction", "(Lcom/faceunity/core/avatar/business/FrameActionExecutor;Lcom/faceunity/core/listener/OnExecuteListener;Z)V", "Lkotlin/Function0;", "block", "executeGLAction", "(Llf/a;Z)V", "Lcom/faceunity/core/entity/FUAvatarAnimFilterParams;", "filter", "setAvatarAnimFilterParams", "(Lcom/faceunity/core/entity/FUAvatarAnimFilterParams;)V", "configBundle", "itemListJson", "", "componentFileIds", "Lcom/faceunity/core/entity/FUAvatarComponentModifyResult;", "getComponentModifyResult", "(Lcom/faceunity/core/entity/FUBundleData;Ljava/lang/String;Ljava/util/List;)Lcom/faceunity/core/entity/FUAvatarComponentModifyResult;", "Lcom/faceunity/core/avatar/control/AvatarController;", "mFUAvatarController$delegate", "LWe/f;", "getMFUAvatarController$lib_core_release", "()Lcom/faceunity/core/avatar/control/AvatarController;", "mFUAvatarController", "Ljava/util/concurrent/CopyOnWriteArraySet;", "mSceneCacheSet", "Ljava/util/concurrent/CopyOnWriteArraySet;", "controlBundle", "Lcom/faceunity/core/entity/FUBundleData;", "mProgramBinaryDirectory", "Ljava/lang/String;", "mBundleExternalStorageCacheDirectory", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUSceneKit {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile FUSceneKit INSTANCE = null;
    public static final String TAG = "KIT_FUSceneKit";
    private volatile FUBundleData controlBundle;
    private volatile String mBundleExternalStorageCacheDirectory;

    /* JADX INFO: renamed from: mFUAvatarController$delegate, reason: from kotlin metadata */
    private final f mFUAvatarController;
    private volatile String mProgramBinaryDirectory;
    private final CopyOnWriteArraySet<Scene> mSceneCacheSet;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/faceunity/core/faceunity/FUSceneKit$Companion;", "", "()V", "INSTANCE", "Lcom/faceunity/core/faceunity/FUSceneKit;", "TAG", "", "getInstance", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final FUSceneKit getInstance() {
            if (FUSceneKit.INSTANCE == null) {
                synchronized (this) {
                    try {
                        if (FUSceneKit.INSTANCE == null) {
                            FUSceneKit.INSTANCE = new FUSceneKit(null);
                        }
                        s sVar = s.f9920a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            FUSceneKit fUSceneKit = FUSceneKit.INSTANCE;
            l.c(fUSceneKit);
            return fUSceneKit;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.core.faceunity.FUSceneKit.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private FUSceneKit() {
        this.mFUAvatarController = a.w(FUSceneKit$mFUAvatarController$2.INSTANCE);
        this.mSceneCacheSet = new CopyOnWriteArraySet<>();
    }

    public static /* synthetic */ void addScene$default(FUSceneKit fUSceneKit, Scene scene, OnExecuteListener onExecuteListener, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            onExecuteListener = null;
        }
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        fUSceneKit.addScene(scene, onExecuteListener, z4);
    }

    public static /* synthetic */ void executeFrameAction$default(FUSceneKit fUSceneKit, FrameActionExecutor frameActionExecutor, OnExecuteListener onExecuteListener, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            onExecuteListener = null;
        }
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        fUSceneKit.executeFrameAction(frameActionExecutor, onExecuteListener, z4);
    }

    public static /* synthetic */ void executeGLAction$default(FUSceneKit fUSceneKit, InterfaceC2906a interfaceC2906a, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        fUSceneKit.executeGLAction(interfaceC2906a, z4);
    }

    public static final FUSceneKit getInstance() {
        return INSTANCE.getInstance();
    }

    public static /* synthetic */ void removeScene$default(FUSceneKit fUSceneKit, Scene scene, OnExecuteListener onExecuteListener, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            onExecuteListener = null;
        }
        if ((i10 & 4) != 0) {
            z4 = true;
        }
        fUSceneKit.removeScene(scene, onExecuteListener, z4);
    }

    public static /* synthetic */ void replaceScene$default(FUSceneKit fUSceneKit, Scene scene, Scene scene2, OnExecuteListener onExecuteListener, boolean z4, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            onExecuteListener = null;
        }
        if ((i10 & 8) != 0) {
            z4 = true;
        }
        fUSceneKit.replaceScene(scene, scene2, onExecuteListener, z4);
    }

    public static /* synthetic */ void setCurrentScene$default(FUSceneKit fUSceneKit, Scene scene, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = true;
        }
        fUSceneKit.setCurrentScene(scene, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void addScene(Scene scene) {
        addScene$default(this, scene, null, false, 6, null);
    }

    public final void bindControlBundle(FUBundleData bundleData) {
        l.f(bundleData, "bundleData");
        this.controlBundle = bundleData;
    }

    public final void cacheBundleToExternalStorage() {
        getMFUAvatarController$lib_core_release().cacheBundleToExternalStorage();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void executeFrameAction(FrameActionExecutor frameActionExecutor) {
        executeFrameAction$default(this, frameActionExecutor, null, false, 6, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void executeGLAction(InterfaceC2906a<s> interfaceC2906a) {
        executeGLAction$default(this, interfaceC2906a, false, 2, null);
    }

    public final ArrayList<Scene> getAllScene() {
        ArrayList<Scene> arrayList = new ArrayList<>();
        Iterator<T> it = this.mSceneCacheSet.iterator();
        while (it.hasNext()) {
            arrayList.add((Scene) it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: getBundleExternalStorageCacheDirectory, reason: from getter */
    public final String getMBundleExternalStorageCacheDirectory() {
        return this.mBundleExternalStorageCacheDirectory;
    }

    public final FUAvatarComponentModifyResult getComponentModifyResult(FUBundleData configBundle, String itemListJson, List<String> componentFileIds) {
        l.f(configBundle, "configBundle");
        l.f(itemListJson, "itemListJson");
        l.f(componentFileIds, "componentFileIds");
        FUBundleData fUBundleData = this.controlBundle;
        if (fUBundleData != null) {
            return getMFUAvatarController$lib_core_release().getAvatarComponentModifyResult(fUBundleData, configBundle, itemListJson, componentFileIds);
        }
        FULogger.e(TAG, "getComponentModifyResult failed, please bindControlBundle first");
        return null;
    }

    public final AvatarController getMFUAvatarController$lib_core_release() {
        return (AvatarController) this.mFUAvatarController.getValue();
    }

    /* JADX INFO: renamed from: getProgramBinaryDirectory, reason: from getter */
    public final String getMProgramBinaryDirectory() {
        return this.mProgramBinaryDirectory;
    }

    public final void preloadBundle(FUBundleData bundle) {
        l.f(bundle, "bundle");
        getMFUAvatarController$lib_core_release().preloadBundle(bundle);
    }

    public final void release() {
        getMFUAvatarController$lib_core_release().release$lib_core_release();
        this.mSceneCacheSet.clear();
    }

    public final void removePreLoadedBundle(String path) {
        l.f(path, "path");
        getMFUAvatarController$lib_core_release().removePreLoadedBundle(path);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void removeScene(Scene scene) {
        removeScene$default(this, scene, null, false, 6, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void replaceScene(Scene scene, Scene scene2) {
        replaceScene$default(this, scene, scene2, null, false, 12, null);
    }

    public final void setAvatarAnimFilterParams(FUAvatarAnimFilterParams filter) {
        l.f(filter, "filter");
        FUSDKController.INSTANCE.humanProcessorSetAvatarAnimFilterParams(filter.getNBufferFrames(), filter.getPos(), filter.getAngle());
    }

    public final void setBundleExternalStorageCacheDirectory(String path) {
        l.f(path, "path");
        this.mBundleExternalStorageCacheDirectory = path;
        getMFUAvatarController$lib_core_release().setBundleExternalStorageCacheDirectory(path);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void setCurrentScene(Scene scene) {
        setCurrentScene$default(this, scene, false, 2, null);
    }

    public final void setProgramBinaryDirectory(String path) {
        l.f(path, "path");
        this.mProgramBinaryDirectory = path;
        getMFUAvatarController$lib_core_release().setBinaryShaderProgramDirectory(path);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void addScene(Scene scene, OnExecuteListener onExecuteListener) {
        addScene$default(this, scene, onExecuteListener, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void executeFrameAction(FrameActionExecutor frameActionExecutor, OnExecuteListener onExecuteListener) {
        executeFrameAction$default(this, frameActionExecutor, onExecuteListener, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void executeGLAction(InterfaceC2906a<s> block, boolean needBackgroundThread) {
        l.f(block, "block");
        getMFUAvatarController$lib_core_release().doGLAction$lib_core_release(block, needBackgroundThread);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void removeScene(Scene scene, OnExecuteListener onExecuteListener) {
        removeScene$default(this, scene, onExecuteListener, false, 4, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void replaceScene(Scene scene, Scene scene2, OnExecuteListener onExecuteListener) {
        replaceScene$default(this, scene, scene2, onExecuteListener, false, 8, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void setCurrentScene(Scene scene, boolean needBackgroundThread) {
        l.f(scene, "scene");
        if (this.mSceneCacheSet.contains(scene)) {
            getMFUAvatarController$lib_core_release().setCurrentScene(scene.getMSceneId(), needBackgroundThread);
        } else {
            FULogger.e(TAG, "setCurrentScene failed, this scene has not loaded");
        }
    }

    public final void addScene(Scene scene, OnExecuteListener listener, boolean needBackgroundThread) {
        l.f(scene, "scene");
        if (this.controlBundle == null) {
            FULogger.e(TAG, "addScene failed, please bindControlBundle first");
            return;
        }
        if (this.mSceneCacheSet.contains(scene)) {
            FULogger.e(TAG, "addScene failed this scene has been loaded");
            return;
        }
        this.mSceneCacheSet.add(scene);
        FUBundleData fUBundleData = this.controlBundle;
        if (fUBundleData != null) {
            getMFUAvatarController$lib_core_release().doAddScene$lib_core_release(fUBundleData, scene.buildFUASceneData$lib_core_release(), listener, needBackgroundThread);
        }
    }

    public final void executeFrameAction(FrameActionExecutor executor, OnExecuteListener listener, boolean needBackgroundThread) {
        l.f(executor, "executor");
        getMFUAvatarController$lib_core_release().doFrameAction$lib_core_release(executor.getMFUACompareData(), listener, needBackgroundThread);
    }

    public final void removeScene(Scene scene, OnExecuteListener listener, boolean needBackgroundThread) {
        l.f(scene, "scene");
        if (this.controlBundle == null) {
            FULogger.e(TAG, "removeScene failed, please bindControlBundle first");
        } else if (!this.mSceneCacheSet.contains(scene)) {
            FULogger.e(TAG, "removeScene failed, this scene has not loaded");
        } else {
            this.mSceneCacheSet.remove(scene);
            getMFUAvatarController$lib_core_release().doRemoveScene$lib_core_release(scene.buildFUASceneData$lib_core_release(), listener, needBackgroundThread);
        }
    }

    public final void replaceScene(Scene oldScene, Scene newScene, OnExecuteListener listener, boolean needBackgroundThread) {
        l.f(oldScene, "oldScene");
        l.f(newScene, "newScene");
        if (this.controlBundle == null) {
            FULogger.e(TAG, "replaceScene failed, please bindControlBundle first");
            return;
        }
        if (oldScene.equals(newScene)) {
            FULogger.e(TAG, "replaceScene failed, oldScene and newScene is same");
            return;
        }
        if (!this.mSceneCacheSet.contains(oldScene)) {
            FULogger.e(TAG, "replaceScene failed, oldScene has not loaded, so do addScene");
            addScene(newScene, listener, needBackgroundThread);
        } else if (this.mSceneCacheSet.contains(newScene)) {
            FULogger.e(TAG, "replaceScene failed, currentScene has loaded, so do removeScene");
            removeScene(oldScene, listener, needBackgroundThread);
        } else {
            this.mSceneCacheSet.remove(oldScene);
            this.mSceneCacheSet.add(newScene);
            getMFUAvatarController$lib_core_release().doReplaceScene$lib_core_release(oldScene.buildFUASceneData$lib_core_release(), newScene.buildFUASceneData$lib_core_release(), listener, needBackgroundThread);
        }
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:4) call: com.faceunity.core.faceunity.FUSceneKit.<init>():void type: THIS */
    public /* synthetic */ FUSceneKit(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}

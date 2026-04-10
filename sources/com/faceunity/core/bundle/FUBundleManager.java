package com.faceunity.core.bundle;

import We.s;
import Xe.u;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.support.FUSDKController;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.xiaomi.onetrack.api.al;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 82\u00020\u0001:\u00018B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\bJ\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\bJ\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0012\u0010\bJ'\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\nJ\u001d\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001d\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u0004¢\u0006\u0004\b\u001d\u0010\nJ\u0015\u0010 \u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b \u0010!J\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\"\u0010\bJ\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b\"\u0010%J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b&\u0010'J\r\u0010(\u001a\u00020\u0006¢\u0006\u0004\b(\u0010\u0003R\u0016\u0010*\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010,\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010.\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001c\u00101\u001a\b\u0012\u0004\u0012\u00020\u0004008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00103\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00107\u001a\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00069"}, d2 = {"Lcom/faceunity/core/bundle/FUBundleManager;", "", "<init>", "()V", "", "handle", "LWe/s;", "renderBundlesAdd", "(I)V", "index", "(II)V", "renderBundlesRemove", "renderBundlesClear", "", "isFaceBeauty", "bindControllerBundle", "(IZ)V", "unbindControllerBundle", "unbindAndDestroyControllerBundle", "oldHandle", "newHandle", "updateControllerBundle", "(IIZ)V", "controlHandle", "", "items", "bindControllerItem", "(I[I)V", "item", "unbindControllerItem", "Lcom/faceunity/core/entity/FUBundleData;", "bundle", "loadBundle", "(Lcom/faceunity/core/entity/FUBundleData;)I", "destroyBundle", "", al.f19770I, "(Ljava/lang/String;)V", "getBundleHandle", "(Ljava/lang/String;)I", "release", "Lcom/faceunity/core/bundle/FUBundleFactory;", "mFUBundleFactory", "Lcom/faceunity/core/bundle/FUBundleFactory;", "mRenderBundleUpdateFlag", "Z", "mListLock", "Ljava/lang/Object;", "Ljava/util/LinkedList;", "mRenderBundlesList", "Ljava/util/LinkedList;", "_renderBindBundles", "[I", "getRenderBindBundles$lib_core_release", "()[I", "renderBindBundles", "Companion", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class FUBundleManager {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile FUBundleManager INSTANCE = null;
    public static final String TAG = "KIT_FUBundleManager";
    private int[] _renderBindBundles;
    private FUBundleFactory mFUBundleFactory;
    private final Object mListLock;
    private volatile boolean mRenderBundleUpdateFlag;
    private LinkedList<Integer> mRenderBundlesList;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\r\u0010\u0007\u001a\u00020\u0004H\u0001¢\u0006\u0002\b\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/faceunity/core/bundle/FUBundleManager$Companion;", "", "()V", "INSTANCE", "Lcom/faceunity/core/bundle/FUBundleManager;", "TAG", "", "getInstance", "getInstance$lib_core_release", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public static final class Companion {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        private Companion() {
        }

        public final FUBundleManager getInstance$lib_core_release() {
            if (FUBundleManager.INSTANCE == null) {
                synchronized (this) {
                    try {
                        if (FUBundleManager.INSTANCE == null) {
                            FUBundleManager.INSTANCE = new FUBundleManager(null);
                        }
                        s sVar = s.f9920a;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            FUBundleManager fUBundleManager = FUBundleManager.INSTANCE;
            l.c(fUBundleManager);
            return fUBundleManager;
        }

        /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:2) call: com.faceunity.core.bundle.FUBundleManager.Companion.<init>():void type: THIS */
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private FUBundleManager() {
        this.mFUBundleFactory = new FUBundleFactory();
        this.mListLock = new Object();
        this.mRenderBundlesList = new LinkedList<>();
        this._renderBindBundles = new int[0];
    }

    public static /* synthetic */ void bindControllerBundle$default(FUBundleManager fUBundleManager, int i10, boolean z4, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z4 = false;
        }
        fUBundleManager.bindControllerBundle(i10, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void renderBundlesAdd(int handle) {
        synchronized (this.mListLock) {
            try {
                if (!this.mRenderBundlesList.contains(Integer.valueOf(handle))) {
                    this.mRenderBundlesList.add(Integer.valueOf(handle));
                    this.mRenderBundleUpdateFlag = true;
                }
                s sVar = s.f9920a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private final void renderBundlesClear() {
        synchronized (this.mListLock) {
            this.mRenderBundlesList.clear();
            this.mRenderBundleUpdateFlag = true;
            s sVar = s.f9920a;
        }
    }

    private final void renderBundlesRemove(int handle) {
        synchronized (this.mListLock) {
            try {
                if (this.mRenderBundlesList.contains(Integer.valueOf(handle))) {
                    this.mRenderBundlesList.remove(Integer.valueOf(handle));
                    this.mRenderBundleUpdateFlag = true;
                }
                s sVar = s.f9920a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static /* synthetic */ void updateControllerBundle$default(FUBundleManager fUBundleManager, int i10, int i11, boolean z4, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z4 = false;
        }
        fUBundleManager.updateControllerBundle(i10, i11, z4);
    }

    public final void bindControllerBundle(int handle, boolean isFaceBeauty) {
        if (handle <= 0) {
            return;
        }
        if (isFaceBeauty) {
            renderBundlesAdd(0, handle);
        } else {
            renderBundlesAdd(handle);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bindControllerItem(int controlHandle, int[] items) {
        l.f(items, "items");
        if (controlHandle > 0) {
            if (items.length == 0) {
                return;
            }
            FUSDKController.INSTANCE.bindItems(controlHandle, items);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void destroyBundle(int handle) {
        if (handle <= 0) {
            return;
        }
        this.mFUBundleFactory.destroyBundle(handle);
    }

    public final int getBundleHandle(String path) {
        l.f(path, "path");
        return this.mFUBundleFactory.getBundleHandle(path);
    }

    public final int[] getRenderBindBundles$lib_core_release() {
        int[] iArrR0;
        if (!this.mRenderBundleUpdateFlag) {
            return this._renderBindBundles;
        }
        synchronized (this.mListLock) {
            this.mRenderBundleUpdateFlag = false;
            iArrR0 = u.r0(this.mRenderBundlesList);
            this._renderBindBundles = iArrR0;
            s sVar = s.f9920a;
        }
        return iArrR0;
    }

    public final int loadBundle(FUBundleData bundle) {
        l.f(bundle, "bundle");
        return this.mFUBundleFactory.loadBundleFile(bundle);
    }

    public final void release() {
        FULogger.i(TAG, "release");
        renderBundlesClear();
        this.mFUBundleFactory.clear();
        FUSDKController.INSTANCE.destroyAllItems();
    }

    public final void unbindAndDestroyControllerBundle(int handle) {
        unbindControllerBundle(handle);
        destroyBundle(handle);
    }

    public final void unbindControllerBundle(int handle) {
        if (handle <= 0) {
            return;
        }
        renderBundlesRemove(handle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void unbindControllerItem(int controlHandle, int[] items) {
        l.f(items, "items");
        FUSDKController.INSTANCE.unBindItems(controlHandle, items);
    }

    public final void updateControllerBundle(int oldHandle, int newHandle, boolean isFaceBeauty) {
        if (oldHandle != newHandle) {
            unbindAndDestroyControllerBundle(oldHandle);
            bindControllerBundle(newHandle, isFaceBeauty);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void destroyBundle(String path) {
        l.f(path, "path");
        if (FUVerifyUtils.isNotBlank(path)) {
            this.mFUBundleFactory.destroyBundle(path);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final void unbindControllerItem(int controlHandle, int item) {
        unbindControllerItem(controlHandle, new int[]{item});
    }

    public final void bindControllerItem(int controlHandle, int item) {
        bindControllerItem(controlHandle, new int[]{item});
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CONSTRUCTOR  A[MD:():void (m)] (LINE:6) call: com.faceunity.core.bundle.FUBundleManager.<init>():void type: THIS */
    public /* synthetic */ FUBundleManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final void renderBundlesAdd(int index, int handle) {
        synchronized (this.mListLock) {
            try {
                if (!this.mRenderBundlesList.contains(Integer.valueOf(handle))) {
                    this.mRenderBundlesList.add(index, Integer.valueOf(handle));
                    this.mRenderBundleUpdateFlag = true;
                }
                s sVar = s.f9920a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

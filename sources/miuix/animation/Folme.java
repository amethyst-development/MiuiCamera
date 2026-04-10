package miuix.animation;

import A.C0542c0;
import A.C0644w3;
import A.N2;
import Ph.b;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.provider.Settings;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AbsListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.FolmeBlink;
import miuix.animation.controller.FolmeFont;
import miuix.animation.controller.FolmeHover;
import miuix.animation.controller.FolmeTouch;
import miuix.animation.controller.FolmeVisible;
import miuix.animation.controller.ListViewTouchListener;
import miuix.animation.controller.StateComposer;
import miuix.animation.internal.TargetHandler;
import miuix.animation.internal.ThreadPoolUtil;
import miuix.animation.listener.EngineListener;
import miuix.animation.physics.AnimationHandler;
import miuix.animation.property.FloatProperty;
import miuix.animation.utils.CommonUtils;
import miuix.animation.utils.LogUtils;

/* JADX INFO: loaded from: classes6.dex */
public class Folme {
    private static final float DEFAULT_FRICTION = 0.4761905f;
    private static float DEFAULT_THRESHOLD_VELOCITY = 0.0f;
    private static final long DELAY_TIME = 20000;
    private static final long DELAY_TIME_MSG_TARGET_CLEAN_DIE_MUCH = 1000;
    private static final long DELAY_TIME_MSG_TARGET_CLEAN_UI_FREE = 20000;
    public static final int LOG_DESIGN = 16;
    public static final int LOG_DETAIL = 4;
    public static final int LOG_FRAME = 8;
    public static final int LOG_MAIN = 1;
    public static final int LOG_MORE = 2;
    public static final int LOG_OFF = 0;
    private static final int MSG_TARGET = 1;
    private static final int MSG_TARGET_CLEAN_DIE_MUCH = 2;
    private static final int MSG_TARGET_CLEAN_UI_FREE = 1;
    private static final long THRESHOLD_LIMIT = 1024;
    private static final double USE_PHY_MIN_VELOCITY = 1000.0d;

    @Nullable
    public static Context appContext;
    private static boolean sEnableSleep;
    private static final ConcurrentHashMap<IAnimTarget, FolmeImpl> sImplMap;
    private static volatile Handler sMainHandler;
    private static volatile Looper sMainUiLooper;
    private static final ConcurrentHashMap<IAnimTarget, FolmeImpl> sSleepImplMap;
    private static AtomicReference<Float> sTimeRatio;
    private static volatile Map<Long, Looper> sUiLooperMap = new ConcurrentHashMap();
    private static volatile Map<Long, Handler> sUiHandlerMap = new ConcurrentHashMap();

    public static class FolmeImpl implements IFolme {
        private IBlinkStyle mBlink;
        private IHoverStyle mHover;
        private IStateStyle mState;
        private IAnimTarget[] mTargets;
        private ITouchStyle mTouch;
        private IVisibleStyle mVisible;

        @Override // miuix.animation.FolmeStyle
        public IStateStyle autoSetTo(Object... objArr) {
            return state().autoSetTo(objArr);
        }

        @Override // miuix.animation.IFolme
        public IBlinkStyle blink() {
            if (this.mBlink == null) {
                this.mBlink = new FolmeBlink(this.mTargets);
            }
            return this.mBlink;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.ICancelableStyle
        public void cancel() {
            state().cancel();
        }

        @Override // miuix.animation.FolmeStyle
        public void clean() {
            ITouchStyle iTouchStyle = this.mTouch;
            if (iTouchStyle != null) {
                iTouchStyle.clean();
            }
            IVisibleStyle iVisibleStyle = this.mVisible;
            if (iVisibleStyle != null) {
                iVisibleStyle.clean();
            }
            IStateStyle iStateStyle = this.mState;
            if (iStateStyle != null) {
                iStateStyle.clean();
            }
            IHoverStyle iHoverStyle = this.mHover;
            if (iHoverStyle != null) {
                iHoverStyle.clean();
            }
            IBlinkStyle iBlinkStyle = this.mBlink;
            if (iBlinkStyle != null) {
                iBlinkStyle.clean();
            }
            for (IAnimTarget iAnimTarget : this.mTargets) {
                FolmeFactory.clean(iAnimTarget);
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public void end() {
            ITouchStyle iTouchStyle = this.mTouch;
            if (iTouchStyle != null) {
                iTouchStyle.end(new Object[0]);
            }
            IVisibleStyle iVisibleStyle = this.mVisible;
            if (iVisibleStyle != null) {
                iVisibleStyle.end(new Object[0]);
            }
            IStateStyle iStateStyle = this.mState;
            if (iStateStyle != null) {
                iStateStyle.end();
            }
            IHoverStyle iHoverStyle = this.mHover;
            if (iHoverStyle != null) {
                iHoverStyle.end(new Object[0]);
            }
            IBlinkStyle iBlinkStyle = this.mBlink;
            if (iBlinkStyle != null) {
                iBlinkStyle.end(new Object[0]);
            }
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle fromTo(Object obj, Object obj2, AnimConfig... animConfigArr) {
            return state().fromTo(obj, obj2, animConfigArr);
        }

        @Override // miuix.animation.FolmeStyle
        @NonNull
        public IAnimTarget getTarget() {
            return this.mTargets[0];
        }

        @Override // miuix.animation.IFolme
        public IHoverStyle hover() {
            if (this.mHover == null) {
                this.mHover = new FolmeHover(this.mTargets);
            }
            return this.mHover;
        }

        @Override // miuix.animation.FolmeStyle
        public long predictDuration(Object... objArr) {
            return state().predictDuration(objArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle resetTo(Object obj) {
            return state().resetTo(obj);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle setFlags(long j10) {
            return state().setFlags(j10);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle setTo(Object obj) {
            return state().setTo(obj);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle setup(Object obj) {
            return state().setup(obj);
        }

        @Override // miuix.animation.IFolme
        public IStateStyle state() {
            if (this.mState == null) {
                this.mState = StateComposer.composeStyle(this.mTargets);
            }
            return this.mState;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle then(Object obj, AnimConfig... animConfigArr) {
            return state().then(obj, animConfigArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle to(AnimConfig... animConfigArr) {
            return state().to(animConfigArr);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle toWithInit(Object... objArr) {
            return state().toWithInit(objArr);
        }

        @Override // miuix.animation.IFolme
        public ITouchStyle touch() {
            if (this.mTouch == null) {
                FolmeTouch folmeTouch = new FolmeTouch(this.mTargets);
                folmeTouch.setFontStyle(new FolmeFont());
                this.mTouch = folmeTouch;
            }
            return this.mTouch;
        }

        @Override // miuix.animation.IFolme
        public IVisibleStyle visible() {
            if (this.mVisible == null) {
                this.mVisible = new FolmeVisible(this.mTargets);
            }
            return this.mVisible;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private FolmeImpl(IAnimTarget... iAnimTargetArr) {
            this.mTargets = iAnimTargetArr;
            Folme.sendToTargetMessage(false);
            Folme.performTargetCleanForTooMuchInvalid();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.ICancelableStyle
        public void cancel(FloatProperty... floatPropertyArr) {
            state().cancel(floatPropertyArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle resetTo(Object obj, AnimConfig... animConfigArr) {
            return state().resetTo(obj, animConfigArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle setTo(Object obj, AnimConfig... animConfigArr) {
            return state().setTo(obj, animConfigArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle then(Object... objArr) {
            return state().then(objArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle to(Object obj, AnimConfig... animConfigArr) {
            return state().to(obj, animConfigArr);
        }

        @Override // miuix.animation.ICancelableStyle
        public void cancel(String... strArr) {
            state().cancel(strArr);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle resetTo(Object... objArr) {
            return state().resetTo(objArr);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle setTo(Object... objArr) {
            return state().setTo(objArr);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle to(Object... objArr) {
            return state().to(objArr);
        }

        @Override // miuix.animation.ICancelableStyle
        public void end(Object... objArr) {
            state().end(objArr);
        }
    }

    public interface FontType {
        public static final int MITYPE = 1;
        public static final int MITYPE_MONO = 2;
        public static final int MIUI = 0;
    }

    public interface FontWeight {
        public static final int BOLD = 8;
        public static final int DEMI_BOLD = 6;
        public static final int EXTRA_LIGHT = 1;
        public static final int HEAVY = 9;
        public static final int LIGHT = 2;
        public static final int MEDIUM = 5;
        public static final int NORMAL = 3;
        public static final int REGULAR = 4;
        public static final int SEMI_BOLD = 7;
        public static final int THIN = 0;
    }

    public static class ObjectFolmeImpl extends SimpleFolmeImpl {
        @Override // miuix.animation.Folme.SimpleFolmeImpl, miuix.animation.IFolme
        @Nullable
        @Deprecated
        public IBlinkStyle blink() {
            return null;
        }

        @Override // miuix.animation.Folme.SimpleFolmeImpl, miuix.animation.IFolme
        @Nullable
        @Deprecated
        public IHoverStyle hover() {
            return null;
        }

        @Override // miuix.animation.Folme.SimpleFolmeImpl, miuix.animation.IFolme
        @Nullable
        @Deprecated
        public ITouchStyle touch() {
            return null;
        }

        @Override // miuix.animation.Folme.SimpleFolmeImpl, miuix.animation.IFolme
        @Nullable
        @Deprecated
        public IVisibleStyle visible() {
            return null;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private ObjectFolmeImpl(IAnimTarget iAnimTarget) {
            super(iAnimTarget);
        }
    }

    public static class SimpleFolmeImpl implements IFolme {

        @Nullable
        private IBlinkStyle mBlink;

        @Nullable
        private IHoverStyle mHover;
        private IStateStyle mState;
        private IAnimTarget mTarget;

        @Nullable
        private ITouchStyle mTouch;

        @Nullable
        private IVisibleStyle mVisible;

        @Override // miuix.animation.FolmeStyle
        public IStateStyle autoSetTo(Object... objArr) {
            return state().autoSetTo(objArr);
        }

        @Override // miuix.animation.IFolme
        @Nullable
        public IBlinkStyle blink() {
            IAnimTarget iAnimTarget = this.mTarget;
            if ((iAnimTarget instanceof ViewTarget) && this.mBlink == null) {
                this.mBlink = new FolmeBlink(iAnimTarget);
            }
            return this.mBlink;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.ICancelableStyle
        public void cancel() {
            state().cancel();
        }

        @Override // miuix.animation.FolmeStyle
        public void clean() {
            ITouchStyle iTouchStyle = this.mTouch;
            if (iTouchStyle != null) {
                iTouchStyle.clean();
            }
            IVisibleStyle iVisibleStyle = this.mVisible;
            if (iVisibleStyle != null) {
                iVisibleStyle.clean();
            }
            IStateStyle iStateStyle = this.mState;
            if (iStateStyle != null) {
                iStateStyle.clean();
            }
            IHoverStyle iHoverStyle = this.mHover;
            if (iHoverStyle != null) {
                iHoverStyle.clean();
            }
            IBlinkStyle iBlinkStyle = this.mBlink;
            if (iBlinkStyle != null) {
                iBlinkStyle.clean();
            }
            IAnimTarget iAnimTarget = this.mTarget;
            if (iAnimTarget != null) {
                iAnimTarget.clean();
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public void end() {
            ITouchStyle iTouchStyle = this.mTouch;
            if (iTouchStyle != null) {
                iTouchStyle.end(new Object[0]);
            }
            IVisibleStyle iVisibleStyle = this.mVisible;
            if (iVisibleStyle != null) {
                iVisibleStyle.end(new Object[0]);
            }
            IStateStyle iStateStyle = this.mState;
            if (iStateStyle != null) {
                iStateStyle.end();
            }
            IHoverStyle iHoverStyle = this.mHover;
            if (iHoverStyle != null) {
                iHoverStyle.end(new Object[0]);
            }
            IBlinkStyle iBlinkStyle = this.mBlink;
            if (iBlinkStyle != null) {
                iBlinkStyle.end(new Object[0]);
            }
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle fromTo(Object obj, Object obj2, AnimConfig... animConfigArr) {
            return state().fromTo(obj, obj2, animConfigArr);
        }

        @Override // miuix.animation.FolmeStyle
        @NonNull
        public IAnimTarget getTarget() {
            return this.mTarget;
        }

        @Override // miuix.animation.IFolme
        public IHoverStyle hover() {
            if (this.mHover == null) {
                this.mHover = new FolmeHover(this.mTarget);
            }
            return this.mHover;
        }

        @Override // miuix.animation.FolmeStyle
        public long predictDuration(Object... objArr) {
            return state().predictDuration(objArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle resetTo(Object obj) {
            return state().resetTo(obj);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle setFlags(long j10) {
            return state().setFlags(j10);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle setTo(Object obj) {
            return state().setTo(obj);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle setup(Object obj) {
            return state().setup(obj);
        }

        @Override // miuix.animation.IFolme
        @NonNull
        public IStateStyle state() {
            if (this.mState == null) {
                this.mState = StateComposer.composeStyle(this.mTarget);
            }
            return this.mState;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle then(Object obj, AnimConfig... animConfigArr) {
            return state().then(obj, animConfigArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle to(AnimConfig... animConfigArr) {
            return state().to(animConfigArr);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle toWithInit(Object... objArr) {
            return state().toWithInit(objArr);
        }

        @Override // miuix.animation.IFolme
        @Nullable
        public ITouchStyle touch() {
            if ((this.mTarget instanceof ViewTarget) && this.mTouch == null) {
                FolmeTouch folmeTouch = new FolmeTouch(this.mTarget);
                folmeTouch.setFontStyle(new FolmeFont());
                this.mTouch = folmeTouch;
            }
            return this.mTouch;
        }

        @Override // miuix.animation.IFolme
        @Nullable
        public IVisibleStyle visible() {
            IAnimTarget iAnimTarget = this.mTarget;
            if ((iAnimTarget instanceof ViewTarget) && this.mVisible == null) {
                this.mVisible = new FolmeVisible(iAnimTarget);
            }
            return this.mVisible;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private SimpleFolmeImpl(IAnimTarget iAnimTarget) {
            this.mTarget = iAnimTarget;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.ICancelableStyle
        public void cancel(FloatProperty... floatPropertyArr) {
            state().cancel(floatPropertyArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle resetTo(Object obj, AnimConfig... animConfigArr) {
            return state().resetTo(obj, animConfigArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle setTo(Object obj, AnimConfig... animConfigArr) {
            return state().setTo(obj, animConfigArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle then(Object... objArr) {
            return state().then(objArr);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // miuix.animation.FolmeStyle
        public IStateStyle to(Object obj, AnimConfig... animConfigArr) {
            return state().to(obj, animConfigArr);
        }

        @Override // miuix.animation.ICancelableStyle
        public void cancel(String... strArr) {
            state().cancel(strArr);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle resetTo(Object... objArr) {
            return state().resetTo(objArr);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle setTo(Object... objArr) {
            return state().setTo(objArr);
        }

        @Override // miuix.animation.FolmeStyle
        public IStateStyle to(Object... objArr) {
            return state().to(objArr);
        }

        @Override // miuix.animation.ICancelableStyle
        public void end(Object... objArr) {
            state().end(objArr);
        }
    }

    static {
        ThreadPoolUtil.post(new Runnable() { // from class: miuix.animation.Folme.1
            @Override // java.lang.Runnable
            public void run() {
                LogUtils.getLogEnableInfo();
            }
        });
        sMainUiLooper = Looper.getMainLooper();
        registerUiLooper(sMainUiLooper);
        sTimeRatio = new AtomicReference<>(Float.valueOf(1.0f));
        appContext = null;
        sImplMap = new ConcurrentHashMap<>();
        sEnableSleep = true;
        sSleepImplMap = new ConcurrentHashMap<>();
        DEFAULT_THRESHOLD_VELOCITY = 12.5f;
    }

    public static void addEngineListener(EngineListener engineListener) {
        FolmeFactory.getEngine().addEngineListener(engineListener);
    }

    public static float afterFrictionValue(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        float f12 = f10 >= 0.0f ? 1.0f : -1.0f;
        float fMin = Math.min(Math.abs(f10) / f11, 1.0f);
        float f13 = fMin * fMin;
        return ((((f13 * fMin) / 3.0f) - f13) + fMin) * f12 * f11;
    }

    @SafeVarargs
    public static <T> void awake(T... tArr) {
        if (CommonUtils.isArrayEmpty(tArr)) {
            return;
        }
        for (T t10 : tArr) {
            doAwake(t10);
        }
    }

    private static void awakeAnimTarget(final IAnimTarget iAnimTarget) {
        final FolmeImpl folmeImplRemove;
        if (iAnimTarget == null || !iAnimTarget.isSleep() || (folmeImplRemove = sSleepImplMap.remove(iAnimTarget)) == null) {
            return;
        }
        iAnimTarget.post(new Runnable() { // from class: miuix.animation.Folme.3
            @Override // java.lang.Runnable
            public void run() {
                iAnimTarget.awake();
                if (LogUtils.isLogMainEnabled()) {
                    LogUtils.debug("awakeAnimTarget: sImplMap.put " + iAnimTarget + LogUtils.getStackTrace(4), new Object[0]);
                }
                Folme.sImplMap.put(iAnimTarget, folmeImplRemove);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void clean(@Nullable View view) {
        if (view == null) {
            Log.w(CommonUtils.TAG, "Folme.clean(View) view is null！！\ntrace:" + Log.getStackTraceString(new Throwable()));
            return;
        }
        IFolme iFolme = get(view);
        if (LogUtils.isLogMainEnabled()) {
            LogUtils.debug("Folme.clean view=" + view + "\nfolmeImpl=" + iFolme + "\ntrace:" + Log.getStackTraceString(new Throwable()), new Object[0]);
        }
        if (iFolme instanceof SimpleFolmeImpl) {
            remove(view);
        } else {
            doClean(view);
        }
    }

    private static void cleanAnimTarget(IAnimTarget iAnimTarget) {
        if (iAnimTarget != null) {
            final FolmeImpl folmeImplRemove = sImplMap.remove(iAnimTarget);
            Runnable runnable = new Runnable() { // from class: miuix.animation.Folme.4
                @Override // java.lang.Runnable
                public void run() {
                    FolmeImpl folmeImpl = folmeImplRemove;
                    if (folmeImpl != null) {
                        folmeImpl.clean();
                    }
                }
            };
            TargetHandler handler = iAnimTarget.getHandler();
            if (handler == null || handler.isInTargetThread()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearInvalidTargets(List<IAnimTarget> list) {
        for (IAnimTarget iAnimTarget : list) {
            if (iAnimTarget.canClearInvalid()) {
                clean(iAnimTarget);
            }
        }
    }

    private static void clearTargetMessage(int i10) {
        Handler mainHandler = getMainHandler();
        if (mainHandler != null) {
            mainHandler.removeMessages(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void clearTargets() {
        for (IAnimTarget iAnimTarget : sImplMap.keySet()) {
            if (iAnimTarget.canClear()) {
                clean(iAnimTarget);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private static <T> IAnimTarget createTarget(T t10, ITargetCreator<T> iTargetCreator) {
        if (t10 == 0) {
            return null;
        }
        if (t10 instanceof IAnimTarget) {
            return (IAnimTarget) t10;
        }
        if (iTargetCreator != null) {
            return iTargetCreator.createTarget(t10);
        }
        return null;
    }

    private static Handler createUiHandler(@NonNull Looper looper) {
        return new Handler(looper) { // from class: miuix.animation.Folme.5
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i10 = message.what;
                if (i10 == 1) {
                    Folme.clearTargets();
                    Folme.sendToTargetMessage(true);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    Folme.clearInvalidTargets((List) message.obj);
                }
            }
        };
    }

    private static <T> void doAwake(T t10) {
        awakeAnimTarget(getTarget(t10, null));
    }

    private static <T> void doClean(T t10) {
        cleanAnimTarget(getTarget(t10, null));
    }

    private static <T> void doSleep(T t10) {
        sleepAnimTarget(getTarget(t10, null));
    }

    public static boolean enableSleep() {
        return sEnableSleep;
    }

    public static <T> void end(T... tArr) {
        FolmeImpl folmeImpl;
        for (T t10 : tArr) {
            IAnimTarget target = getTarget(t10, null);
            if (target != null && (folmeImpl = sImplMap.get(target)) != null) {
                folmeImpl.end();
            }
        }
    }

    private static FolmeImpl fillTargetArrayAndGetImpl(View[] viewArr, IAnimTarget[] iAnimTargetArr) {
        boolean z4 = false;
        FolmeImpl folmeImpl = null;
        for (int i10 = 0; i10 < viewArr.length; i10++) {
            IAnimTarget target = getTarget(viewArr[i10], ViewTarget.sCreator);
            iAnimTargetArr[i10] = target;
            FolmeImpl folmeImpl2 = sImplMap.get(target);
            if (folmeImpl == null) {
                folmeImpl = folmeImpl2;
            } else if (folmeImpl != folmeImpl2) {
                z4 = true;
            }
        }
        if (z4) {
            return null;
        }
        return folmeImpl;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Nullable
    public static IFolme get(@NonNull View view) {
        if (view == null) {
            return null;
        }
        Object tag = view.getTag(b.folme_tag_animator);
        if (tag instanceof IFolme) {
            return (IFolme) tag;
        }
        return null;
    }

    public static float getDefaultThresholdVelocity() {
        return DEFAULT_THRESHOLD_VELOCITY;
    }

    public static Handler getHandler() {
        Handler handler = sUiHandlerMap.get(Long.valueOf(Thread.currentThread().getId()));
        return handler == null ? getMainHandler() : handler;
    }

    public static Looper getLooper() {
        if (sMainUiLooper == null) {
            sMainUiLooper = Looper.getMainLooper();
            registerUiLooper(sMainUiLooper);
        }
        return sMainUiLooper;
    }

    @Nullable
    public static Handler getMainHandler() {
        return sMainHandler;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static float getPredict(float f10, float f11) {
        return (-f10) / (f11 * (-4.2f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float getPredictDistance(float f10) {
        return getPredict(f10, DEFAULT_FRICTION);
    }

    public static float getPredictDistanceWithFriction(float f10, float f11, float... fArr) {
        return (fArr == null || fArr.length <= 0) ? getPredict(f10, f11) : getPredict(f10, f11, fArr[0]);
    }

    public static float getPredictFriction(float f10, float f11, float f12, float... fArr) {
        float f13 = f11 - f10;
        if (f12 * f13 <= 0.0f) {
            return -1.0f;
        }
        float fAbs = Math.abs(getDefaultThresholdVelocity()) * Math.signum(f12);
        if (fArr != null && fArr.length > 0) {
            fAbs = Math.abs(fArr[0]) * Math.signum(f12);
        }
        return (f12 - fAbs) / (f13 * 4.2f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @NonNull
    public static ViewTarget getTarget(@NonNull View view) {
        return (ViewTarget) use(view).getTarget();
    }

    public static IAnimTarget getTargetById(int i10) {
        for (IAnimTarget iAnimTarget : sImplMap.keySet()) {
            if (iAnimTarget.f24372id == i10) {
                return iAnimTarget;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Collection<IAnimTarget> getTargets() {
        if (LogUtils.isLogMainEnabled()) {
            Iterator<IAnimTarget> it = sImplMap.keySet().iterator();
            int i10 = 0;
            while (it.hasNext()) {
                if (!it.next().isValid()) {
                    i10++;
                }
            }
            LogUtils.debug("current sImplMap total:" + sImplMap.size(), C0644w3.i("invalid count:", i10));
            if (LogUtils.isLogMoreEnable()) {
                printAllTargets();
            }
        }
        return sImplMap.keySet();
    }

    public static float getTimeRatio() {
        return sTimeRatio.get().floatValue();
    }

    @Nullable
    public static synchronized Looper getUiLooperByTid(long j10) {
        return sUiLooperMap.get(Long.valueOf(j10));
    }

    public static <T> ValueTarget getValueTarget(T t10) {
        return (ValueTarget) getTarget(t10, ValueTarget.sCreator);
    }

    public static boolean isInDraggingState(View view) {
        return view.getTag(b.miuix_animation_tag_is_dragging) != null;
    }

    public static void onListViewTouchEvent(AbsListView absListView, MotionEvent motionEvent) {
        ListViewTouchListener listViewTouchListener = FolmeTouch.getListViewTouchListener(absListView);
        if (listViewTouchListener != null) {
            listViewTouchListener.onTouch(absListView, motionEvent);
        }
    }

    public static float perFromValue(float f10, float f11, float f12) {
        if (f12 == f11) {
            return 0.0f;
        }
        return (f10 - f11) / (f12 - f11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void performTargetCleanForTooMuchInvalid() {
        ConcurrentHashMap<IAnimTarget, FolmeImpl> concurrentHashMap = sImplMap;
        if (concurrentHashMap.size() <= 0 || ((long) concurrentHashMap.size()) % 1024 != 0) {
            return;
        }
        ThreadPoolUtil.post(new Runnable() { // from class: miuix.animation.Folme.6
            @Override // java.lang.Runnable
            public void run() {
                ArrayList arrayList = new ArrayList();
                for (IAnimTarget iAnimTarget : Folme.sImplMap.keySet()) {
                    if (!iAnimTarget.isValid()) {
                        arrayList.add(iAnimTarget);
                    }
                }
                Handler mainHandler = Folme.getMainHandler();
                if (mainHandler == null || arrayList.size() <= 0) {
                    return;
                }
                Message messageObtain = Message.obtain();
                messageObtain.obj = arrayList;
                messageObtain.what = 2;
                mainHandler.sendMessageDelayed(messageObtain, 1000L);
            }
        });
    }

    public static <T> void post(T t10, Runnable runnable) {
        IAnimTarget target = getTarget(t10, null);
        if (target != null) {
            target.post(runnable);
        }
    }

    public static synchronized void printAllTargets() {
        try {
            StringBuilder sb2 = new StringBuilder();
            ConcurrentHashMap<IAnimTarget, FolmeImpl> concurrentHashMap = sImplMap;
            if (concurrentHashMap.isEmpty()) {
                sb2.append("Folme has no target now.");
            } else {
                sb2.append("Folme targets:\n");
                Iterator<IAnimTarget> it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    sb2.append(String.format("|-- %s\n", it.next()));
                }
            }
            Log.d(CommonUtils.TAG, sb2.toString());
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void registerUiLooper(@NonNull Looper looper) {
        sUiLooperMap.put(Long.valueOf(looper.getThread().getId()), looper);
        Handler handlerCreateUiHandler = createUiHandler(looper);
        sUiHandlerMap.put(Long.valueOf(looper.getThread().getId()), handlerCreateUiHandler);
        if (looper == sMainUiLooper) {
            sMainHandler = handlerCreateUiHandler;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Nullable
    public static void remove(@NonNull View view) {
        if (view == null) {
            return;
        }
        int i10 = b.folme_tag_animator;
        Object tag = view.getTag(i10);
        if (tag instanceof IFolme) {
            ((IFolme) tag).clean();
        }
        view.setTag(i10, null);
    }

    public static void removeEngineListener(EngineListener engineListener) {
        FolmeFactory.getEngine().removeEngineListener(engineListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void sendToTargetMessage(boolean z4) {
        clearTargetMessage(1);
        if (z4 && LogUtils.isLogMainEnabled()) {
            StringBuilder sb2 = new StringBuilder();
            ConcurrentHashMap<IAnimTarget, FolmeImpl> concurrentHashMap = sImplMap;
            if (concurrentHashMap.isEmpty()) {
                sb2.append("Folme.sendToTargetMessage has no target.");
            } else {
                sb2.append(String.format("Folme.sendToTargetMessage fromAuto=%s count=%d\n", Boolean.valueOf(z4), Integer.valueOf(concurrentHashMap.size())));
                Iterator<IAnimTarget> it = concurrentHashMap.keySet().iterator();
                while (it.hasNext()) {
                    sb2.append(String.format(" |-exist target=%s\n", it.next()));
                }
            }
            LogUtils.debug(sb2.toString(), new Object[0]);
        }
        if (sImplMap.size() <= 0) {
            clearTargetMessage(1);
            return;
        }
        Handler mainHandler = getMainHandler();
        if (mainHandler != null) {
            mainHandler.sendEmptyMessageDelayed(1, SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
        }
    }

    public static void setAnimPlayRatio(float f10) {
        sTimeRatio.set(Float.valueOf(f10));
    }

    public static void setDraggingState(View view, boolean z4) {
        if (z4) {
            view.setTag(b.miuix_animation_tag_is_dragging, Boolean.TRUE);
        } else {
            view.setTag(b.miuix_animation_tag_is_dragging, null);
        }
    }

    public static void setEnableSleep(boolean z4) {
        sEnableSleep = z4;
    }

    public static void setLogLevel(int i10) {
        LogUtils.setLogLevel(i10);
    }

    public static void setLooper(Looper looper) {
        if (sMainUiLooper != null) {
            unregisterUiLooper(sMainUiLooper);
        }
        sMainUiLooper = looper;
        registerUiLooper(sMainUiLooper);
        AnimationHandler.getInstance().recreateProvider();
    }

    public static void setThreadPriority(int i10) {
        try {
            Iterator<Looper> it = sUiLooperMap.values().iterator();
            while (it.hasNext()) {
                Process.setThreadPriority((int) it.next().getThread().getId(), i10);
            }
            ThreadPoolUtil.setThreadPriority(i10);
            Log.w(CommonUtils.TAG, "setThreadPriority " + i10 + " success");
        } catch (IllegalArgumentException e) {
            Log.w(CommonUtils.TAG, "setThreadPriority " + i10 + " failed: " + e);
        } catch (SecurityException e2) {
            Log.w(CommonUtils.TAG, "setThreadPriority " + i10 + " failed: " + e2);
        }
    }

    @SafeVarargs
    public static <T> void sleep(T... tArr) {
        if (CommonUtils.isArrayEmpty(tArr)) {
            return;
        }
        for (T t10 : tArr) {
            doSleep(t10);
        }
    }

    private static void sleepAnimTarget(final IAnimTarget iAnimTarget) {
        final FolmeImpl folmeImplRemove;
        if (iAnimTarget == null || iAnimTarget.isSleep() || (folmeImplRemove = sImplMap.remove(iAnimTarget)) == null) {
            return;
        }
        iAnimTarget.post(new Runnable() { // from class: miuix.animation.Folme.2
            @Override // java.lang.Runnable
            public void run() {
                iAnimTarget.sleep();
                Folme.sSleepImplMap.put(iAnimTarget, folmeImplRemove);
            }
        });
    }

    public static synchronized void unregisterUiLooper(@NonNull Looper looper) {
        sUiLooperMap.remove(Long.valueOf(looper.getThread().getId()));
        sUiHandlerMap.remove(Long.valueOf(looper.getThread().getId()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Nullable
    public static IFolme use(@NonNull Object obj) {
        return obj instanceof View ? use((View) obj) : obj instanceof FolmeObject ? use((FolmeObject) obj) : useAt(getTarget(obj, ValueTarget.sCreator));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static IFolme useAt(IAnimTarget iAnimTarget) {
        if (LogUtils.isLogMoreEnable()) {
            LogUtils.debug("Folme.useAt", "target=" + iAnimTarget, N2.c(6, new StringBuilder("\ntrace:")));
        }
        ConcurrentHashMap<IAnimTarget, FolmeImpl> concurrentHashMap = sImplMap;
        FolmeImpl folmeImpl = concurrentHashMap.get(iAnimTarget);
        if (folmeImpl != null) {
            return folmeImpl;
        }
        FolmeImpl folmeImpl2 = new FolmeImpl(new IAnimTarget[]{iAnimTarget});
        if (LogUtils.isLogMainEnabled()) {
            StringBuilder sb2 = new StringBuilder("useAt target: sImplMap.put ");
            sb2.append(iAnimTarget);
            LogUtils.debug(N2.c(4, sb2), new Object[0]);
        }
        FolmeImpl folmeImplPutIfAbsent = concurrentHashMap.putIfAbsent(iAnimTarget, folmeImpl2);
        return folmeImplPutIfAbsent != null ? folmeImplPutIfAbsent : folmeImpl2;
    }

    public static void useSystemAnimatorDurationScale(Context context) {
        sTimeRatio.set(Float.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f)));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: miuix.animation.IAnimTarget */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    public static IFolme useTarget(@NonNull IAnimTarget iAnimTarget) {
        View targetObject;
        if (iAnimTarget instanceof FolmeObject) {
            return use((FolmeObject) iAnimTarget);
        }
        if (!(iAnimTarget instanceof ViewTarget) || (targetObject = ((ViewTarget) iAnimTarget).getTargetObject()) == null) {
            return null;
        }
        return use(targetObject);
    }

    public static IStateStyle useValue(Object... objArr) {
        IFolme iFolmeUseAt;
        if (objArr == null) {
            Log.e(CommonUtils.TAG, "error!! You can't useValue for a null targetObj!!" + Log.getStackTraceString(new Throwable()));
            return null;
        }
        if (objArr.length > 0) {
            if (LogUtils.isLogMoreEnable()) {
                LogUtils.debug("Folme.useValue", "targetObj.length=" + objArr.length, "targetObj[0]=" + objArr[0], LogUtils.getStackTrace(5));
            }
            Object obj = objArr[0];
            if (obj == null) {
                Log.e(CommonUtils.TAG, "error!! targetObj[0] is null, You can't useValue for a null targetObj!! the stack trace:" + Log.getStackTraceString(new Throwable()));
                return null;
            }
            if (objArr.length == 1 && (obj instanceof FolmeObject)) {
                return use((FolmeObject) obj).state();
            }
            iFolmeUseAt = useAt(getTarget(obj, ValueTarget.sCreator));
        } else {
            if (LogUtils.isLogMainEnabled()) {
                LogUtils.debug("Folme.useValue targetObj.length is 0", new Object[0]);
            }
            ValueTarget valueTarget = new ValueTarget();
            valueTarget.setFlags(1L);
            iFolmeUseAt = useAt(valueTarget);
        }
        return iFolmeUseAt.state();
    }

    public static IVarFontStyle useVarFontAt(TextView textView, int i10, int i11) {
        return new FolmeFont().useAt(textView, i10, i11);
    }

    public static float valueFromPer(float f10, float f11, float f12) {
        return C0542c0.d(f12, f11, f10, f11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static float getPredict(float f10, float f11, float f12) {
        return getPredict(f10, f11) - getPredict(f12, f11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static float getPredictDistance(float f10, float... fArr) {
        return (fArr == null || fArr.length <= 0) ? getPredict(f10, DEFAULT_FRICTION) : getPredict(f10, DEFAULT_FRICTION, fArr[0]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @NonNull
    public static IAnimTarget getTarget(@NonNull FolmeObject folmeObject) {
        return use(folmeObject).getTarget();
    }

    public static <T> IAnimTarget getTarget(T t10) {
        return getTarget(t10, null);
    }

    @Nullable
    public static IFolme get(@NonNull FolmeObject folmeObject) {
        return folmeObject.folme();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> IAnimTarget getTarget(T t10, ITargetCreator<T> iTargetCreator) {
        IAnimTarget iAnimTargetCreateTarget;
        IFolme iFolme;
        IFolme iFolme2;
        if (t10 == 0) {
            return null;
        }
        if ((t10 instanceof View) && (iFolme2 = get((View) t10)) != null) {
            return iFolme2.getTarget();
        }
        if ((t10 instanceof FolmeObject) && (iFolme = get((FolmeObject) t10)) != null) {
            return iFolme.getTarget();
        }
        if (t10 instanceof IAnimTarget) {
            return (IAnimTarget) t10;
        }
        for (IAnimTarget iAnimTarget : sImplMap.keySet()) {
            Object targetObject = iAnimTarget.getTargetObject();
            if (targetObject != null && targetObject.equals(t10)) {
                return iAnimTarget;
            }
        }
        if (iTargetCreator == null || (iAnimTargetCreateTarget = iTargetCreator.createTarget(t10)) == null) {
            return null;
        }
        useAt(iAnimTargetCreateTarget);
        return iAnimTargetCreateTarget;
    }

    @Nullable
    public static void remove(@NonNull FolmeObject folmeObject) {
        if (folmeObject == null) {
            return;
        }
        ObjectFolmeImpl objectFolmeImplFolme = folmeObject.folme();
        if (objectFolmeImplFolme != null) {
            objectFolmeImplFolme.clean();
        }
        folmeObject.setFolmeImpl(null);
    }

    @NonNull
    public static IFolme use(@NonNull View view) {
        int i10 = b.folme_tag_animator;
        Object tag = view.getTag(i10);
        if (!(tag instanceof IFolme)) {
            SimpleFolmeImpl simpleFolmeImpl = new SimpleFolmeImpl(createTarget(view, ViewTarget.sSimpleCreator));
            view.setTag(i10, simpleFolmeImpl);
            tag = simpleFolmeImpl;
        }
        return (IFolme) tag;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    public static <T> void clean(T... tArr) {
        if (LogUtils.isLogMainEnabled()) {
            LogUtils.debug("Folme.clean targetObjects " + tArr + "\ntrace:" + Log.getStackTraceString(new Throwable()), new Object[0]);
        }
        if (CommonUtils.isArrayEmpty(tArr)) {
            Iterator<IAnimTarget> it = sImplMap.keySet().iterator();
            while (it.hasNext()) {
                cleanAnimTarget(it.next());
            }
            return;
        }
        for (Object[] objArr : tArr) {
            if (objArr instanceof View) {
                clean((View) objArr);
            } else {
                doClean(objArr);
            }
        }
    }

    @NonNull
    public static ObjectFolmeImpl use(@NonNull FolmeObject folmeObject) {
        ObjectFolmeImpl objectFolmeImplFolme = folmeObject.folme();
        if (objectFolmeImplFolme != null) {
            return objectFolmeImplFolme;
        }
        ObjectFolmeImpl objectFolmeImpl = new ObjectFolmeImpl(createTarget(folmeObject, ValueTarget.sCreator));
        folmeObject.setFolmeImpl(objectFolmeImpl);
        return objectFolmeImpl;
    }

    @Deprecated
    public static void getTargets(Collection<IAnimTarget> collection) {
        for (IAnimTarget iAnimTarget : sImplMap.keySet()) {
            if (iAnimTarget.isValid() && (!iAnimTarget.hasFlags(1L) || !iAnimTarget.isIdle())) {
                collection.add(iAnimTarget);
            } else {
                clean(iAnimTarget);
            }
        }
    }

    @Deprecated
    public static IFolme useAt(View... viewArr) {
        if (viewArr.length != 0) {
            if (viewArr.length == 1) {
                return use(viewArr[0]);
            }
            int length = viewArr.length;
            IAnimTarget[] iAnimTargetArr = new IAnimTarget[length];
            FolmeImpl folmeImplFillTargetArrayAndGetImpl = fillTargetArrayAndGetImpl(viewArr, iAnimTargetArr);
            if (folmeImplFillTargetArrayAndGetImpl == null) {
                folmeImplFillTargetArrayAndGetImpl = new FolmeImpl(iAnimTargetArr);
                for (int i10 = 0; i10 < length; i10++) {
                    IAnimTarget iAnimTarget = iAnimTargetArr[i10];
                    if (LogUtils.isLogMainEnabled()) {
                        StringBuilder sb2 = new StringBuilder("useAt views: sImplMap.put ");
                        sb2.append(iAnimTarget);
                        LogUtils.debug(N2.c(4, sb2), new Object[0]);
                    }
                    FolmeImpl folmeImplPut = sImplMap.put(iAnimTarget, folmeImplFillTargetArrayAndGetImpl);
                    if (folmeImplPut != null) {
                        folmeImplPut.clean();
                    }
                }
            }
            return folmeImplFillTargetArrayAndGetImpl;
        }
        throw new IllegalArgumentException("useAt can not be applied to empty views array");
    }
}

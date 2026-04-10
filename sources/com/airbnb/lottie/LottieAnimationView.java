package com.airbnb.lottie;

import A.N2;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.view.ViewCompat;
import com.google.android.material.color.utilities.Contrast;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.lang.ref.WeakReference;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLException;
import m.C2929a;
import m.C2931c;
import m.C2932d;
import m.C2933e;
import m.C2938j;
import m.CallableC2934f;
import m.CallableC2935g;
import m.CallableC2936h;
import m.CallableC2937i;
import m.InterfaceC2930b;
import m.k;
import m.l;
import m.m;
import m.n;
import m.o;
import m.p;
import m.s;
import m.t;
import m.u;
import m.v;
import m.w;
import m.x;
import q.C3169a;
import r.C3203e;
import y.C3647b;
import y.C3648c;
import y.ChoreographerFrameCallbackC3649d;
import y.f;
import y.g;
import z.e;

/* JADX INFO: loaded from: classes.dex */
public class LottieAnimationView extends AppCompatImageView {
    private static final n<Throwable> DEFAULT_FAILURE_LISTENER = new a();
    private static final String TAG = "LottieAnimationView";
    private String animationName;

    @RawRes
    private int animationResId;
    private boolean autoPlay;
    private int buildDrawingCacheDepth;
    private boolean cacheComposition;

    @Nullable
    private C2932d composition;

    @Nullable
    private s<C2932d> compositionTask;

    @Nullable
    private n<Throwable> failureListener;

    @DrawableRes
    private int fallbackResource;
    private boolean isInitialized;
    private final n<C2932d> loadedListener;
    private final C2938j lottieDrawable;
    private Set<o> lottieOnCompositionLoadedListeners;
    private v renderMode;
    private boolean wasAnimatingWhenDetached;
    private boolean wasAnimatingWhenNotShown;
    private final n<Throwable> wrappedFailureListener;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11944a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f11945c;
        public boolean d;
        public String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f11946f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11947g;

        public class a implements Parcelable.Creator<SavedState> {
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState createFromParcel(Parcel parcel) {
                SavedState savedState = new SavedState(parcel);
                savedState.f11944a = parcel.readString();
                savedState.f11945c = parcel.readFloat();
                savedState.d = parcel.readInt() == 1;
                savedState.e = parcel.readString();
                savedState.f11946f = parcel.readInt();
                savedState.f11947g = parcel.readInt();
                return savedState;
            }

            /* JADX DEBUG: Return type fixed from 'java.lang.Object[]' to match base method */
            @Override // android.os.Parcelable.Creator
            public final SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeString(this.f11944a);
            parcel.writeFloat(this.f11945c);
            parcel.writeInt(this.d ? 1 : 0);
            parcel.writeString(this.e);
            parcel.writeInt(this.f11946f);
            parcel.writeInt(this.f11947g);
        }
    }

    public class a implements n<Throwable> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // m.n
        public final void onResult(Throwable th2) {
            Throwable th3 = th2;
            PathMeasure pathMeasure = g.f30220a;
            if (!(th3 instanceof SocketException) && !(th3 instanceof ClosedChannelException) && !(th3 instanceof InterruptedIOException) && !(th3 instanceof ProtocolException) && !(th3 instanceof SSLException) && !(th3 instanceof UnknownHostException) && !(th3 instanceof UnknownServiceException)) {
                throw new IllegalStateException("Unable to parse composition", th3);
            }
            C3648c.f30210a.getClass();
            HashSet hashSet = C3647b.f30209a;
            if (hashSet.contains("Unable to load composition.")) {
                return;
            }
            Log.w("LOTTIE", "Unable to load composition.", th3);
            hashSet.add("Unable to load composition.");
        }
    }

    public class b implements n<C2932d> {
        public b() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // m.n
        public final void onResult(C2932d c2932d) {
            LottieAnimationView.this.setComposition(c2932d);
        }
    }

    public class c implements n<Throwable> {
        public c() {
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // m.n
        public final void onResult(Throwable th2) {
            Throwable th3 = th2;
            LottieAnimationView lottieAnimationView = LottieAnimationView.this;
            if (lottieAnimationView.fallbackResource != 0) {
                lottieAnimationView.setImageResource(lottieAnimationView.fallbackResource);
            }
            (lottieAnimationView.failureListener == null ? LottieAnimationView.DEFAULT_FAILURE_LISTENER : lottieAnimationView.failureListener).onResult(th3);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public class d<T> extends z.c<T> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ e f11950c;

        public d(e eVar) {
            this.f11950c = eVar;
        }

        @Override // z.c
        public final T a(z.b<T> bVar) {
            return (T) this.f11950c.d(bVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LottieAnimationView(Context context) {
        super(context);
        this.loadedListener = new b();
        this.wrappedFailureListener = new c();
        this.fallbackResource = 0;
        this.lottieDrawable = new C2938j();
        this.wasAnimatingWhenNotShown = false;
        this.wasAnimatingWhenDetached = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.renderMode = v.f23995a;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        this.buildDrawingCacheDepth = 0;
        init(null);
    }

    private void cancelLoaderTask() {
        s<C2932d> sVar = this.compositionTask;
        if (sVar != null) {
            n<C2932d> nVar = this.loadedListener;
            synchronized (sVar) {
                sVar.f23990a.remove(nVar);
            }
            s<C2932d> sVar2 = this.compositionTask;
            n<Throwable> nVar2 = this.wrappedFailureListener;
            synchronized (sVar2) {
                sVar2.b.remove(nVar2);
            }
        }
    }

    private void clearComposition() {
        this.composition = null;
        this.lottieDrawable.c();
    }

    private void enableOrDisableHardwareLayer() {
        C2932d c2932d;
        int iOrdinal = this.renderMode.ordinal();
        int i10 = 2;
        if (iOrdinal == 0 ? !((c2932d = this.composition) == null || c2932d.f23916n <= 4) : iOrdinal != 1) {
            i10 = 1;
        }
        if (i10 != getLayerType()) {
            setLayerType(i10, null);
        }
    }

    private void init(@Nullable AttributeSet attributeSet) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, u.LottieAnimationView);
        if (!isInEditMode()) {
            this.cacheComposition = typedArrayObtainStyledAttributes.getBoolean(u.LottieAnimationView_lottie_cacheComposition, true);
            int i10 = u.LottieAnimationView_lottie_rawRes;
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i10);
            int i11 = u.LottieAnimationView_lottie_fileName;
            boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(i11);
            int i12 = u.LottieAnimationView_lottie_url;
            boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(i12);
            if (zHasValue && zHasValue2) {
                throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
            }
            if (zHasValue) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, 0);
                if (resourceId != 0) {
                    setAnimation(resourceId);
                }
            } else if (zHasValue2) {
                String string2 = typedArrayObtainStyledAttributes.getString(i11);
                if (string2 != null) {
                    setAnimation(string2);
                }
            } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(i12)) != null) {
                setAnimationFromUrl(string);
            }
            setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(u.LottieAnimationView_lottie_fallbackRes, 0));
        }
        if (typedArrayObtainStyledAttributes.getBoolean(u.LottieAnimationView_lottie_autoPlay, false)) {
            this.wasAnimatingWhenDetached = true;
            this.autoPlay = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(u.LottieAnimationView_lottie_loop, false)) {
            this.lottieDrawable.t(-1);
        }
        int i13 = u.LottieAnimationView_lottie_repeatMode;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(i13, 1));
        }
        int i14 = u.LottieAnimationView_lottie_repeatCount;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(i14, -1));
        }
        int i15 = u.LottieAnimationView_lottie_speed;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(i15, 1.0f));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(u.LottieAnimationView_lottie_imageAssetsFolder));
        setProgress(typedArrayObtainStyledAttributes.getFloat(u.LottieAnimationView_lottie_progress, 0.0f));
        enableMergePathsForKitKatAndAbove(typedArrayObtainStyledAttributes.getBoolean(u.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        int i16 = u.LottieAnimationView_lottie_colorFilter;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            addValueCallback(new C3203e("**"), p.f23986y, (z.c<ColorFilter>) new z.c(new w(typedArrayObtainStyledAttributes.getColor(i16, 0), PorterDuff.Mode.SRC_ATOP)));
        }
        int i17 = u.LottieAnimationView_lottie_scale;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            this.lottieDrawable.u(typedArrayObtainStyledAttributes.getFloat(i17, 1.0f));
        }
        int i18 = u.LottieAnimationView_lottie_renderMode;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            int i19 = typedArrayObtainStyledAttributes.getInt(i18, 0);
            if (i19 >= v.values().length) {
                i19 = 0;
            }
            setRenderMode(v.values()[i19]);
        }
        if (getScaleType() != null) {
            this.lottieDrawable.f23932i = getScaleType();
        }
        typedArrayObtainStyledAttributes.recycle();
        C2938j c2938j = this.lottieDrawable;
        Context context = getContext();
        PathMeasure pathMeasure = g.f30220a;
        boolean z4 = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) != 0.0f;
        c2938j.getClass();
        c2938j.e = z4;
        enableOrDisableHardwareLayer();
        this.isInitialized = true;
    }

    private void setCompositionTask(s<C2932d> sVar) {
        clearComposition();
        cancelLoaderTask();
        sVar.b(this.loadedListener);
        sVar.a(this.wrappedFailureListener);
        this.compositionTask = sVar;
    }

    public void addAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.f23928c.addListener(animatorListener);
    }

    public void addAnimatorUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.f23928c.addUpdateListener(animatorUpdateListener);
    }

    public boolean addLottieOnCompositionLoadedListener(@NonNull o oVar) {
        if (this.composition != null) {
            oVar.a();
        }
        return this.lottieOnCompositionLoadedListeners.add(oVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public <T> void addValueCallback(C3203e c3203e, T t10, z.c<T> cVar) {
        this.lottieDrawable.a(c3203e, t10, cVar);
    }

    @Override // android.view.View
    public void buildDrawingCache(boolean z4) {
        this.buildDrawingCacheDepth++;
        super.buildDrawingCache(z4);
        if (this.buildDrawingCacheDepth == 1 && getWidth() > 0 && getHeight() > 0 && getLayerType() == 1 && getDrawingCache(z4) == null) {
            setRenderMode(v.b);
        }
        this.buildDrawingCacheDepth--;
        C2931c.a();
    }

    @MainThread
    public void cancelAnimation() {
        this.wasAnimatingWhenNotShown = false;
        C2938j c2938j = this.lottieDrawable;
        c2938j.f23930g.clear();
        c2938j.f23928c.cancel();
        enableOrDisableHardwareLayer();
    }

    public void disableExtraScaleModeInFitXY() {
        this.lottieDrawable.f23941r = false;
    }

    public void enableMergePathsForKitKatAndAbove(boolean z4) {
        C2938j c2938j = this.lottieDrawable;
        if (c2938j.f23936m == z4) {
            return;
        }
        c2938j.f23936m = z4;
        if (c2938j.b != null) {
            c2938j.b();
        }
    }

    @Nullable
    public C2932d getComposition() {
        return this.composition;
    }

    public long getDuration() {
        C2932d c2932d = this.composition;
        if (c2932d != null) {
            return (long) c2932d.b();
        }
        return 0L;
    }

    public int getFrame() {
        return (int) this.lottieDrawable.f23928c.f30212f;
    }

    @Nullable
    public String getImageAssetsFolder() {
        return this.lottieDrawable.f23934k;
    }

    public float getMaxFrame() {
        return this.lottieDrawable.f23928c.b();
    }

    public float getMinFrame() {
        return this.lottieDrawable.f23928c.d();
    }

    @Nullable
    public t getPerformanceTracker() {
        C2932d c2932d = this.lottieDrawable.b;
        if (c2932d != null) {
            return c2932d.f23906a;
        }
        return null;
    }

    @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN)
    public float getProgress() {
        return this.lottieDrawable.f23928c.a();
    }

    public int getRepeatCount() {
        return this.lottieDrawable.f23928c.getRepeatCount();
    }

    public int getRepeatMode() {
        return this.lottieDrawable.f23928c.getRepeatMode();
    }

    public float getScale() {
        return this.lottieDrawable.d;
    }

    public float getSpeed() {
        return this.lottieDrawable.f23928c.f30211c;
    }

    public boolean hasMasks() {
        u.c cVar = this.lottieDrawable.f23937n;
        return cVar != null && cVar.p();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean hasMatte() {
        boolean zBooleanValue;
        u.c cVar = this.lottieDrawable.f23937n;
        if (cVar != null) {
            if (cVar.f28613A != null) {
                zBooleanValue = cVar.f28613A.booleanValue();
                if (zBooleanValue) {
                    return true;
                }
            } else {
                if (cVar.f28607p != null) {
                    cVar.f28613A = Boolean.TRUE;
                } else {
                    ArrayList arrayList = cVar.f28616w;
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (((u.b) arrayList.get(size)).f28607p != null) {
                            cVar.f28613A = Boolean.TRUE;
                        }
                    }
                    cVar.f28613A = Boolean.FALSE;
                    zBooleanValue = cVar.f28613A.booleanValue();
                    if (zBooleanValue) {
                    }
                }
                zBooleanValue = true;
                if (zBooleanValue) {
                }
            }
        }
        return false;
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        C2938j c2938j = this.lottieDrawable;
        if (drawable2 == c2938j) {
            super.invalidateDrawable(c2938j);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    public boolean isAnimating() {
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.lottieDrawable.f23928c;
        if (choreographerFrameCallbackC3649d == null) {
            return false;
        }
        return choreographerFrameCallbackC3649d.f30217k;
    }

    public boolean isMergePathsEnabledForKitKatAndAbove() {
        return this.lottieDrawable.f23936m;
    }

    @Deprecated
    public void loop(boolean z4) {
        this.lottieDrawable.t(z4 ? -1 : 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.autoPlay || this.wasAnimatingWhenDetached) {
            playAnimation();
            this.autoPlay = false;
            this.wasAnimatingWhenDetached = false;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        if (isAnimating()) {
            cancelAnimation();
            this.wasAnimatingWhenDetached = true;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        String str = savedState.f11944a;
        this.animationName = str;
        if (!TextUtils.isEmpty(str)) {
            setAnimation(this.animationName);
        }
        int i10 = savedState.b;
        this.animationResId = i10;
        if (i10 != 0) {
            setAnimation(i10);
        }
        setProgress(savedState.f11945c);
        if (savedState.d) {
            playAnimation();
        }
        this.lottieDrawable.f23934k = savedState.e;
        setRepeatMode(savedState.f11946f);
        setRepeatCount(savedState.f11947g);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f11944a = this.animationName;
        savedState.b = this.animationResId;
        savedState.f11945c = this.lottieDrawable.f23928c.a();
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.lottieDrawable.f23928c;
        boolean z4 = false;
        if ((choreographerFrameCallbackC3649d == null ? false : choreographerFrameCallbackC3649d.f30217k) || (!ViewCompat.isAttachedToWindow(this) && this.wasAnimatingWhenDetached)) {
            z4 = true;
        }
        savedState.d = z4;
        C2938j c2938j = this.lottieDrawable;
        savedState.e = c2938j.f23934k;
        savedState.f11946f = c2938j.f23928c.getRepeatMode();
        savedState.f11947g = this.lottieDrawable.f23928c.getRepeatCount();
        return savedState;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i10) {
        if (this.isInitialized) {
            if (isShown()) {
                if (this.wasAnimatingWhenNotShown) {
                    resumeAnimation();
                    this.wasAnimatingWhenNotShown = false;
                    return;
                }
                return;
            }
            if (isAnimating()) {
                pauseAnimation();
                this.wasAnimatingWhenNotShown = true;
            }
        }
    }

    @MainThread
    public void pauseAnimation() {
        this.autoPlay = false;
        this.wasAnimatingWhenDetached = false;
        this.wasAnimatingWhenNotShown = false;
        C2938j c2938j = this.lottieDrawable;
        c2938j.f23930g.clear();
        c2938j.f23928c.g(true);
        enableOrDisableHardwareLayer();
    }

    @MainThread
    public void playAnimation() {
        if (!isShown()) {
            this.wasAnimatingWhenNotShown = true;
        } else {
            this.lottieDrawable.f();
            enableOrDisableHardwareLayer();
        }
    }

    public void removeAllAnimatorListeners() {
        this.lottieDrawable.f23928c.removeAllListeners();
    }

    public void removeAllLottieOnCompositionLoadedListener() {
        this.lottieOnCompositionLoadedListeners.clear();
    }

    public void removeAllUpdateListeners() {
        C2938j c2938j = this.lottieDrawable;
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = c2938j.f23928c;
        choreographerFrameCallbackC3649d.removeAllUpdateListeners();
        choreographerFrameCallbackC3649d.addUpdateListener(c2938j.f23931h);
    }

    public void removeAnimatorListener(Animator.AnimatorListener animatorListener) {
        this.lottieDrawable.f23928c.removeListener(animatorListener);
    }

    public boolean removeLottieOnCompositionLoadedListener(@NonNull o oVar) {
        return this.lottieOnCompositionLoadedListeners.remove(oVar);
    }

    public void removeUpdateListener(ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        this.lottieDrawable.f23928c.removeUpdateListener(animatorUpdateListener);
    }

    public List<C3203e> resolveKeyPath(C3203e c3203e) {
        return this.lottieDrawable.g(c3203e);
    }

    @MainThread
    public void resumeAnimation() {
        if (!isShown()) {
            this.wasAnimatingWhenNotShown = true;
        } else {
            this.lottieDrawable.h();
            enableOrDisableHardwareLayer();
        }
    }

    public void reverseAnimationSpeed() {
        ChoreographerFrameCallbackC3649d choreographerFrameCallbackC3649d = this.lottieDrawable.f23928c;
        choreographerFrameCallbackC3649d.f30211c = -choreographerFrameCallbackC3649d.f30211c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setAnimation(InputStream inputStream, @Nullable String str) {
        setCompositionTask(C2933e.a(str, new CallableC2937i(inputStream, str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public void setAnimationFromJson(String str) {
        setAnimationFromJson(str, null);
    }

    public void setAnimationFromUrl(String str) {
        s<C2932d> sVarA;
        if (this.cacheComposition) {
            Context context = getContext();
            HashMap map = C2933e.f23917a;
            sVarA = C2933e.a(N2.g("url_", str), new CallableC2934f(context, str));
        } else {
            sVarA = C2933e.a(null, new CallableC2934f(getContext(), str));
        }
        setCompositionTask(sVarA);
    }

    public void setApplyingOpacityToLayersEnabled(boolean z4) {
        this.lottieDrawable.f23940q = z4;
    }

    public void setCacheComposition(boolean z4) {
        this.cacheComposition = z4;
    }

    public void setComposition(@NonNull C2932d c2932d) {
        this.lottieDrawable.setCallback(this);
        this.composition = c2932d;
        boolean zI = this.lottieDrawable.i(c2932d);
        enableOrDisableHardwareLayer();
        if (getDrawable() != this.lottieDrawable || zI) {
            setImageDrawable(null);
            setImageDrawable(this.lottieDrawable);
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<o> it = this.lottieOnCompositionLoadedListeners.iterator();
            while (it.hasNext()) {
                it.next().a();
            }
        }
    }

    public void setFailureListener(@Nullable n<Throwable> nVar) {
        this.failureListener = nVar;
    }

    public void setFallbackResource(@DrawableRes int i10) {
        this.fallbackResource = i10;
    }

    public void setFontAssetDelegate(C2929a c2929a) {
        C3169a c3169a = this.lottieDrawable.f23935l;
    }

    public void setFrame(int i10) {
        this.lottieDrawable.j(i10);
    }

    public void setImageAssetDelegate(InterfaceC2930b interfaceC2930b) {
        q.b bVar = this.lottieDrawable.f23933j;
    }

    public void setImageAssetsFolder(String str) {
        this.lottieDrawable.f23934k = str;
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        cancelLoaderTask();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        cancelLoaderTask();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i10) {
        cancelLoaderTask();
        super.setImageResource(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setMaxFrame(int i10) {
        this.lottieDrawable.k(i10);
    }

    public void setMaxProgress(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        C2938j c2938j = this.lottieDrawable;
        C2932d c2932d = c2938j.b;
        if (c2932d == null) {
            c2938j.f23930g.add(new l(c2938j, f10));
        } else {
            c2938j.k((int) f.d(c2932d.f23913k, c2932d.f23914l, f10));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setMinAndMaxFrame(String str) {
        this.lottieDrawable.n(str);
    }

    public void setMinAndMaxProgress(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10, @FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f11) {
        this.lottieDrawable.p(f10, f11);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setMinFrame(int i10) {
        this.lottieDrawable.q(i10);
    }

    public void setMinProgress(float f10) {
        C2938j c2938j = this.lottieDrawable;
        C2932d c2932d = c2938j.b;
        if (c2932d == null) {
            c2938j.f23930g.add(new k(c2938j, f10));
        } else {
            c2938j.q((int) f.d(c2932d.f23913k, c2932d.f23914l, f10));
        }
    }

    public void setPerformanceTrackingEnabled(boolean z4) {
        C2938j c2938j = this.lottieDrawable;
        c2938j.f23939p = z4;
        C2932d c2932d = c2938j.b;
        if (c2932d != null) {
            c2932d.f23906a.f23993a = z4;
        }
    }

    public void setProgress(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        this.lottieDrawable.s(f10);
    }

    public void setRenderMode(v vVar) {
        this.renderMode = vVar;
        enableOrDisableHardwareLayer();
    }

    public void setRepeatCount(int i10) {
        this.lottieDrawable.t(i10);
    }

    public void setRepeatMode(int i10) {
        this.lottieDrawable.f23928c.setRepeatMode(i10);
    }

    public void setSafeMode(boolean z4) {
        this.lottieDrawable.f23929f = z4;
    }

    public void setScale(float f10) {
        this.lottieDrawable.u(f10);
        if (getDrawable() == this.lottieDrawable) {
            setImageDrawable(null);
            setImageDrawable(this.lottieDrawable);
        }
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        super.setScaleType(scaleType);
        C2938j c2938j = this.lottieDrawable;
        if (c2938j != null) {
            c2938j.f23932i = scaleType;
        }
    }

    public void setSpeed(float f10) {
        this.lottieDrawable.f23928c.f30211c = f10;
    }

    public void setTextDelegate(x xVar) {
        this.lottieDrawable.getClass();
    }

    @Nullable
    public Bitmap updateBitmap(String str, @Nullable Bitmap bitmap) {
        C2938j c2938j = this.lottieDrawable;
        q.b bVarE = c2938j.e();
        Bitmap bitmap2 = null;
        if (bVarE == null) {
            C3648c.b("Cannot update bitmap. Most likely the drawable is not added to a View which prevents Lottie from getting a Context.");
        } else {
            HashMap map = bVarE.f27593c;
            if (bitmap == null) {
                m mVar = (m) map.get(str);
                Bitmap bitmap3 = mVar.d;
                mVar.d = null;
                bitmap2 = bitmap3;
            } else {
                bitmap2 = ((m) map.get(str)).d;
                bVarE.a(bitmap, str);
            }
            c2938j.invalidateSelf();
        }
        return bitmap2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public <T> void addValueCallback(C3203e c3203e, T t10, e<T> eVar) {
        this.lottieDrawable.a(c3203e, t10, new d(eVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setAnimationFromJson(String str, @Nullable String str2) {
        setAnimation(new ByteArrayInputStream(str.getBytes()), str2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setMaxFrame(String str) {
        this.lottieDrawable.l(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setMinAndMaxFrame(String str, String str2, boolean z4) {
        this.lottieDrawable.o(str, str2, z4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setMinFrame(String str) {
        this.lottieDrawable.r(str);
    }

    public void setAnimation(@RawRes int i10) {
        s<C2932d> sVarA;
        this.animationResId = i10;
        this.animationName = null;
        if (this.cacheComposition) {
            Context context = getContext();
            sVarA = C2933e.a(C2933e.f(context, i10), new CallableC2936h(new WeakReference(context), context.getApplicationContext(), i10));
        } else {
            Context context2 = getContext();
            HashMap map = C2933e.f23917a;
            sVarA = C2933e.a(null, new CallableC2936h(new WeakReference(context2), context2.getApplicationContext(), i10));
        }
        setCompositionTask(sVarA);
    }

    public void setMinAndMaxFrame(int i10, int i11) {
        this.lottieDrawable.m(i10, i11);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.loadedListener = new b();
        this.wrappedFailureListener = new c();
        this.fallbackResource = 0;
        this.lottieDrawable = new C2938j();
        this.wasAnimatingWhenNotShown = false;
        this.wasAnimatingWhenDetached = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.renderMode = v.f23995a;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        this.buildDrawingCacheDepth = 0;
        init(attributeSet);
    }

    public void setAnimation(String str) {
        s<C2932d> sVarA;
        this.animationName = str;
        this.animationResId = 0;
        if (this.cacheComposition) {
            Context context = getContext();
            HashMap map = C2933e.f23917a;
            String strG = N2.g("asset_", str);
            sVarA = C2933e.a(strG, new CallableC2935g(context.getApplicationContext(), str, strG));
        } else {
            Context context2 = getContext();
            HashMap map2 = C2933e.f23917a;
            sVarA = C2933e.a(null, new CallableC2935g(context2.getApplicationContext(), str, null));
        }
        setCompositionTask(sVarA);
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.loadedListener = new b();
        this.wrappedFailureListener = new c();
        this.fallbackResource = 0;
        this.lottieDrawable = new C2938j();
        this.wasAnimatingWhenNotShown = false;
        this.wasAnimatingWhenDetached = false;
        this.autoPlay = false;
        this.cacheComposition = true;
        this.renderMode = v.f23995a;
        this.lottieOnCompositionLoadedListeners = new HashSet();
        this.buildDrawingCacheDepth = 0;
        init(attributeSet);
    }
}

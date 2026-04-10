package miuix.androidbasewidget.widget;

import ai.C1204b;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewDebug;
import android.widget.SeekBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.view.ViewCompat;
import java.lang.ref.WeakReference;
import java.util.Collection;
import jh.C2820a;
import jh.f;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.FolmeObject;
import miuix.animation.IHoverStyle;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.physics.DynamicAnimation;
import miuix.animation.physics.SpringAnimation;
import miuix.animation.property.IntValueProperty;
import miuix.view.HapticCompat;
import miuix.view.g;

/* JADX INFO: loaded from: classes6.dex */
public class SeekBar extends AppCompatSeekBar {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final IntValueProperty f24308A0 = new IntValueProperty("drawProgress", 0.001f);

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final IntValueProperty f24309B0 = new IntValueProperty("progress", 0.1f);

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public ColorStateList f24310V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final int f24311W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f24312a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f24313a0;
    public final float b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f24314b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f24315c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final boolean f24316c0;
    public final float d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public boolean f24317d0;
    public boolean e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f24318e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24319f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f24320f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f24321g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final float f24322g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f24323h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final SpringAnimation f24324h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f24325i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final SpringAnimation f24326i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f24327j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public Drawable f24328j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f24329k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f24330k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f24331l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public int f24332l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f24333m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int f24334m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f24335n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int f24336n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f24337o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final GradientDrawable f24338o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f24339p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Drawable f24340p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f24341q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Drawable f24342q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f24343r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Drawable f24344r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f24345s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Rect f24346s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f24347t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public float f24348t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f24349u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f24350u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f24351v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final c f24352w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f24353w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final c f24354x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final boolean f24355x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public SeekBar.OnSeekBarChangeListener f24356y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final Paint f24357y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final a f24358z0;

    public class a implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ti.a f24359a;

        /* JADX INFO: renamed from: miuix.androidbasewidget.widget.SeekBar$a$a, reason: collision with other inner class name */
        public class C0342a extends TransitionListener {
            public C0342a() {
            }

            @Override // miuix.animation.listener.TransitionListener
            public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
                UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, SeekBar.f24309B0);
                if (updateInfoFindBy != null) {
                    SeekBar.this.setProgress(updateInfoFindBy.getIntValue());
                }
            }
        }

        public class b extends TransitionListener {
            public b() {
            }

            @Override // miuix.animation.listener.TransitionListener
            public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
                UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, SeekBar.f24308A0);
                if (updateInfoFindBy != null) {
                    a aVar = a.this;
                    SeekBar.this.f24348t0 = updateInfoFindBy.getFloatValue();
                    SeekBar.this.invalidate();
                }
            }
        }

        public class c extends TransitionListener {
            public c() {
            }

            @Override // miuix.animation.listener.TransitionListener
            public final void onComplete(Object obj) {
                a aVar = a.this;
                int progress = SeekBar.this.getProgress();
                SeekBar seekBar = SeekBar.this;
                int i10 = seekBar.f24341q;
                if (progress != i10) {
                    seekBar.setProgress(i10);
                }
            }

            @Override // miuix.animation.listener.TransitionListener
            public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
                UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, SeekBar.f24308A0);
                if (updateInfoFindBy != null) {
                    a aVar = a.this;
                    SeekBar.this.f24348t0 = updateInfoFindBy.getFloatValue();
                    SeekBar.this.f24348t0 = Math.max(r3.getMinWrapper(), Math.min(SeekBar.this.getMax(), SeekBar.this.f24348t0));
                    SeekBar.this.invalidate();
                }
            }
        }

        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(android.widget.SeekBar seekBar, int i10, boolean z4) {
            int i11 = i10;
            SeekBar seekBar2 = SeekBar.this;
            if (!seekBar2.f24312a && seekBar2.e && z4) {
                int max = seekBar2.getMax() - seekBar2.getMinWrapper();
                float f10 = max;
                int iRound = Math.round(f10 * 0.5f);
                float minWrapper = max > 0 ? (i11 - seekBar2.getMinWrapper()) / f10 : 0.0f;
                float f11 = seekBar2.f24315c;
                c cVar = seekBar2.f24354x;
                if (minWrapper <= f11 || minWrapper >= seekBar2.d) {
                    seekBar2.f24341q = i11;
                    cVar.f24364a.setTo(SeekBar.f24309B0, Integer.valueOf(i10));
                } else {
                    seekBar2.f24341q = iRound;
                }
                int progress = seekBar2.getProgress();
                int i12 = seekBar2.f24341q;
                if (progress != i12) {
                    cVar.f24364a.to(SeekBar.f24309B0, Integer.valueOf(i12), new AnimConfig().setEase(FolmeEase.spring(0.9f, 0.15f)).addListeners(new C0342a()));
                }
            }
            int iB = seekBar2.b(seekBar2.f24321g);
            int iB2 = seekBar2.b(seekBar2.f24323h);
            if (i11 < iB) {
                seekBar2.setProgress(iB);
                i11 = iB;
            } else if (i11 > iB2) {
                seekBar2.setProgress(iB2);
                i11 = iB2;
            }
            if (seekBar2.f24312a) {
                if (z4) {
                    if (seekBar2.e) {
                        int max2 = seekBar2.getMax() - seekBar2.getMinWrapper();
                        float f12 = max2;
                        int minWrapper2 = seekBar2.getMinWrapper() + Math.round(0.5f * f12);
                        float minWrapper3 = max2 > 0 ? (i11 - seekBar2.getMinWrapper()) / f12 : 0.0f;
                        if (minWrapper3 > seekBar2.f24315c && minWrapper3 < seekBar2.d) {
                            i11 = minWrapper2;
                        }
                    }
                    boolean z7 = seekBar2.f24350u0;
                    c cVar2 = seekBar2.f24352w;
                    if (z7) {
                        seekBar2.f24341q = i11;
                        if (seekBar2.f24353w0) {
                            cVar2.f24364a.to(SeekBar.f24308A0, Integer.valueOf(i11), new AnimConfig().setEase(FolmeEase.spring(0.96f, 0.35f)).addListeners(new b()));
                        } else {
                            float f13 = i11;
                            seekBar2.f24348t0 = f13;
                            cVar2.f24364a.setTo(SeekBar.f24308A0, Float.valueOf(f13));
                        }
                    } else {
                        seekBar2.f24341q = i11;
                        if (seekBar2.f24351v0 || seekBar2.e) {
                            cVar2.f24364a.to(SeekBar.f24308A0, Integer.valueOf(i11), new AnimConfig().setEase(FolmeEase.spring(0.9f, 0.15f)).addListeners(new c()));
                        } else {
                            float f14 = i11;
                            seekBar2.f24348t0 = f14;
                            cVar2.f24364a.setTo(SeekBar.f24308A0, Float.valueOf(f14));
                        }
                    }
                    seekBar2.f24350u0 = false;
                } else {
                    seekBar2.f24348t0 = i11;
                }
            }
            boolean z10 = i11 == iB || i11 == iB2;
            if (z4) {
                if (!z10 || seekBar2.f24319f) {
                    if (!seekBar2.f24319f && HapticCompat.f26590a.equals("2.0")) {
                        HapticCompat.performHapticFeedback(seekBar, g.f26598B);
                    }
                } else if (!HapticCompat.f26590a.equals("2.0")) {
                    HapticCompat.performHapticFeedback(seekBar, g.f26610k);
                } else if (i11 == iB2) {
                    if (this.f24359a == null) {
                        this.f24359a = new Ti.a(seekBar2.getContext());
                    }
                    this.f24359a.a(203);
                } else {
                    if (this.f24359a == null) {
                        this.f24359a = new Ti.a(seekBar2.getContext());
                    }
                    this.f24359a.a(202);
                }
            }
            seekBar2.f24319f = z10;
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = seekBar2.f24356y;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onProgressChanged(seekBar, i11, z4);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(android.widget.SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = SeekBar.this.f24356y;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(android.widget.SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = SeekBar.this.f24356y;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStopTrackingTouch(seekBar);
            }
        }
    }

    public static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<SeekBar> f24363a;

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<SeekBar> weakReference = this.f24363a;
            SeekBar seekBar = weakReference == null ? null : weakReference.get();
            if (seekBar != null) {
                IntValueProperty intValueProperty = SeekBar.f24308A0;
                seekBar.c();
            }
        }
    }

    public static class c implements FolmeObject {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Folme.ObjectFolmeImpl f24364a;

        @Override // miuix.animation.FolmeObject
        public final Folme.ObjectFolmeImpl folme() {
            return this.f24364a;
        }

        @Override // miuix.animation.FolmeObject
        public final void setFolmeImpl(Folme.ObjectFolmeImpl objectFolmeImpl) {
            this.f24364a = objectFolmeImpl;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SeekBar(Context context, AttributeSet attributeSet) {
        int i10 = C2820a.seekBarStyle;
        super(context, attributeSet, i10);
        this.f24312a = true;
        this.f24320f0 = 1.0f;
        this.f24350u0 = false;
        a aVar = new a();
        this.f24358z0 = aVar;
        setForceDarkAllowed(false);
        this.f24311W = ViewConfiguration.get(context).getScaledTouchSlop();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, jh.g.SeekBar, i10, f.Widget_SeekBar_Thumb_DayNight);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(jh.g.SeekBar_useCustomDrawables, false);
        if (getThumb() == null || z4) {
            this.f24312a = false;
        } else {
            this.f24312a = true;
            Drawable thumb = getThumb();
            this.f24328j0 = thumb;
            if ((thumb instanceof LayerDrawable) && ((LayerDrawable) thumb).getNumberOfLayers() > 0 && ((LayerDrawable) this.f24328j0).getDrawable(0) != null) {
                this.f24355x0 = true;
                Drawable drawable = ((LayerDrawable) this.f24328j0).getDrawable(0);
                if (drawable instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable = (GradientDrawable) drawable;
                    this.f24338o0 = gradientDrawable;
                    this.f24334m0 = gradientDrawable.getIntrinsicWidth();
                    this.f24336n0 = gradientDrawable.getIntrinsicHeight();
                }
            }
            this.f24330k0 = this.f24328j0.getIntrinsicWidth();
            this.f24332l0 = this.f24328j0.getIntrinsicHeight();
            setThumb(null);
        }
        Resources resources = context.getResources();
        int i11 = jh.b.miuix_appcompat_progress_primary_colors_light;
        int color = resources.getColor(i11);
        this.f24343r = color;
        Resources resources2 = context.getResources();
        int i12 = jh.b.miuix_appcompat_progress_disable_color_light;
        int color2 = resources2.getColor(i12);
        this.f24345s = color2;
        int color3 = context.getResources().getColor(i11);
        int color4 = context.getResources().getColor(i12);
        int color5 = context.getResources().getColor(jh.b.miuix_appcompat_seekbar_background_normal_color);
        this.f24347t = color5;
        int color6 = context.getResources().getColor(jh.b.miuix_appcompat_seekbar_background_disabled_color);
        this.f24349u = color6;
        this.f24337o = context.getResources().getColor(jh.b.miuix_appcompat_seekbar_scale_primary_color);
        this.f24339p = context.getResources().getColor(jh.b.miuix_appcompat_seekbar_scale_secondary_color);
        int color7 = context.getResources().getColor(jh.b.miuix_appcompat_progress_background_icon_light);
        this.e = typedArrayObtainStyledAttributes.getBoolean(jh.g.SeekBar_middleEnabled, false);
        this.f24316c0 = typedArrayObtainStyledAttributes.getBoolean(jh.g.SeekBar_scaleEnable, false);
        this.f24317d0 = typedArrayObtainStyledAttributes.getBoolean(jh.g.SeekBar_balanceEnable, false);
        this.f24325i = typedArrayObtainStyledAttributes.getColor(jh.g.SeekBar_foregroundPrimaryColor, color);
        this.f24327j = typedArrayObtainStyledAttributes.getColor(jh.g.SeekBar_foregroundPrimaryDisableColor, color2);
        typedArrayObtainStyledAttributes.getColor(jh.g.SeekBar_progressPrimaryColor, color3);
        typedArrayObtainStyledAttributes.getColor(jh.g.SeekBar_progressPrimaryDisableColor, color4);
        this.f24329k = typedArrayObtainStyledAttributes.getColor(jh.g.SeekBar_backgroundPrimaryColor, color5);
        this.f24331l = typedArrayObtainStyledAttributes.getColor(jh.g.SeekBar_backgroundPrimaryDisableColor, color6);
        this.f24335n = typedArrayObtainStyledAttributes.getColor(jh.g.SeekBar_iconPrimaryColor, color7);
        this.b = typedArrayObtainStyledAttributes.getFloat(jh.g.SeekBar_disabledProgressAlpha, 0.5f);
        float f10 = typedArrayObtainStyledAttributes.getFloat(jh.g.SeekBar_minMiddle, 0.46f);
        this.f24315c = f10;
        float f11 = typedArrayObtainStyledAttributes.getFloat(jh.g.SeekBar_maxMiddle, 0.54f);
        this.d = f11;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(jh.g.SeekBar_draggableMinPercentProgress);
        this.f24321g = (typedValuePeekValue == null || typedValuePeekValue.type != 6) ? 0.0f : typedValuePeekValue.getFraction(1.0f, 1.0f);
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(jh.g.SeekBar_draggableMaxPercentProgress);
        this.f24323h = (typedValuePeekValue2 == null || typedValuePeekValue2.type != 6) ? 1.0f : typedValuePeekValue2.getFraction(1.0f, 1.0f);
        this.f24351v0 = typedArrayObtainStyledAttributes.getBoolean(jh.g.SeekBar_dragAnimationEnable, true);
        this.f24353w0 = typedArrayObtainStyledAttributes.getBoolean(jh.g.SeekBar_touchAnimationEnable, true);
        this.f24318e0 = typedArrayObtainStyledAttributes.getInteger(jh.g.SeekBar_balanceProgress, 0);
        if (getProgressDrawable() != null) {
            Drawable progressDrawable = getProgressDrawable();
            this.f24340p0 = progressDrawable;
            if (progressDrawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
                this.f24342q0 = layerDrawable.findDrawableByLayerId(R.id.background);
                this.f24344r0 = layerDrawable.findDrawableByLayerId(R.id.progress);
            }
        }
        setDraggableMinPercentProgress(this.f24321g);
        setDraggableMaxPercentProcess(this.f24323h);
        typedArrayObtainStyledAttributes.recycle();
        this.f24333m = context.getResources().getColor(jh.b.miuix_appcompat_transparent);
        if (f10 > 0.5f || f10 < 0.0f) {
            this.f24315c = 0.46f;
        }
        if (f11 < 0.5f || f11 > 1.0f) {
            this.d = 0.54f;
        }
        this.f24341q = getProgress();
        this.f24348t0 = getProgress();
        c cVar = new c();
        this.f24352w = cVar;
        c cVar2 = new c();
        this.f24354x = cVar2;
        Folme.use((FolmeObject) cVar);
        Folme.use((FolmeObject) cVar2);
        cVar.f24364a.setTo(f24308A0, Float.valueOf(this.f24348t0));
        cVar2.f24364a.setTo(f24309B0, Integer.valueOf(this.f24341q));
        setOnSeekBarChangeListener(aVar);
        b bVar = new b();
        bVar.f24363a = new WeakReference<>(this);
        post(bVar);
        Folme.useAt(this).hover().setEffect(IHoverStyle.HoverEffect.NORMAL).handleHoverOf(this, new AnimConfig[0]);
        if (this.e) {
            int max = getMax() - getMinWrapper();
            float progress = max > 0 ? (getProgress() - getMinWrapper()) / max : 0.0f;
            if (progress > this.f24315c && progress < this.d) {
                int iRound = Math.round(max * 0.5f) + getMinWrapper();
                this.f24341q = iRound;
                setProgress(iRound);
            }
        }
        if (!this.f24312a || this.f24328j0 == null) {
            return;
        }
        Paint paint = new Paint();
        this.f24357y0 = paint;
        paint.setAntiAlias(true);
        if (this.f24355x0) {
            float f12 = this.f24334m0;
            float f13 = this.f24320f0;
            this.f24334m0 = (int) (f12 * f13);
            this.f24336n0 = (int) (this.f24336n0 * f13);
        }
        this.f24322g0 = getContext().getResources().getDimensionPixelSize(jh.c.miuix_appcompat_seekbar_icon_size) / 2.0f;
        setThumb(null);
        if (this.f24355x0) {
            lh.c cVar3 = new lh.c("ThumbScale");
            SpringAnimation springAnimation = new SpringAnimation(this, cVar3, 1.127f);
            this.f24324h0 = springAnimation;
            springAnimation.getSpring().setStiffness(986.96f);
            this.f24324h0.getSpring().setDampingRatio(0.6f);
            this.f24324h0.setMinimumVisibleChange(0.002f);
            this.f24324h0.addUpdateListener(new C1204b(this, 1));
            SpringAnimation springAnimation2 = new SpringAnimation(this, cVar3, 1.0f);
            this.f24326i0 = springAnimation2;
            springAnimation2.getSpring().setStiffness(986.96f);
            this.f24326i0.getSpring().setDampingRatio(0.6f);
            this.f24326i0.setMinimumVisibleChange(0.002f);
            this.f24326i0.addUpdateListener(new DynamicAnimation.OnAnimationUpdateListener() { // from class: lh.b
                @Override // miuix.animation.physics.DynamicAnimation.OnAnimationUpdateListener
                public final void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f14, float f15) {
                    IntValueProperty intValueProperty = miuix.androidbasewidget.widget.SeekBar.f24308A0;
                    this.f23886a.invalidate();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMinWrapper() {
        return super.getMin();
    }

    private synchronized int getRange() {
        return getMax() - getMinWrapper();
    }

    public final synchronized int b(float f10) {
        return ((int) (f10 * getRange())) + getMinWrapper();
    }

    public final void c() {
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.background);
            int i10 = this.f24343r;
            int i11 = this.f24345s;
            int i12 = this.f24325i;
            int i13 = this.f24327j;
            if (drawableFindDrawableByLayerId != null && (drawableFindDrawableByLayerId instanceof GradientDrawable)) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawableFindDrawableByLayerId;
                ColorStateList color = gradientDrawable.getColor();
                if (this.f24310V == null && color != null) {
                    this.f24310V = color;
                }
                ColorStateList colorStateList = this.f24310V;
                if (colorStateList != null && (colorStateList.getColorForState(new int[]{-16842910}, i11) != i13 || this.f24310V.getColorForState(android.widget.SeekBar.ENABLED_STATE_SET, i10) != i12)) {
                    GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.mutate();
                    ColorStateList colorStateList2 = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{i13, i12});
                    this.f24310V = colorStateList2;
                    gradientDrawable2.setColor(colorStateList2);
                }
            }
            boolean z4 = drawableFindDrawableByLayerId instanceof ClipDrawable;
            boolean z7 = this.f24312a;
            if (z4) {
                Drawable drawable = ((ClipDrawable) drawableFindDrawableByLayerId).getDrawable();
                if (drawable instanceof GradientDrawable) {
                    GradientDrawable gradientDrawable3 = (GradientDrawable) drawable;
                    ColorStateList color2 = gradientDrawable3.getColor();
                    if (this.f24310V == null && color2 != null) {
                        this.f24310V = color2;
                    }
                    ColorStateList colorStateList3 = this.f24310V;
                    if (colorStateList3 != null && ((colorStateList3.getColorForState(new int[]{-16842910}, i11) != i13 || this.f24310V.getColorForState(android.widget.SeekBar.ENABLED_STATE_SET, i10) != i12) && !z7)) {
                        GradientDrawable gradientDrawable4 = (GradientDrawable) gradientDrawable3.mutate();
                        ColorStateList colorStateList4 = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{i13, i12});
                        this.f24310V = colorStateList4;
                        gradientDrawable4.setColor(colorStateList4);
                    }
                }
            }
            if (drawableFindDrawableByLayerId2 != null && (drawableFindDrawableByLayerId2 instanceof GradientDrawable)) {
                GradientDrawable gradientDrawable5 = (GradientDrawable) drawableFindDrawableByLayerId2;
                ColorStateList color3 = gradientDrawable5.getColor();
                if (this.f24310V == null && color3 != null) {
                    this.f24310V = color3;
                }
                ColorStateList colorStateList5 = this.f24310V;
                if (colorStateList5 != null) {
                    int colorForState = colorStateList5.getColorForState(new int[]{-16842910}, this.f24349u);
                    int i14 = this.f24329k;
                    int i15 = this.f24331l;
                    if (colorForState != i15 || this.f24310V.getColorForState(android.widget.SeekBar.ENABLED_STATE_SET, this.f24347t) != i14) {
                        GradientDrawable gradientDrawable6 = (GradientDrawable) gradientDrawable5.mutate();
                        ColorStateList colorStateList6 = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{i15, i14});
                        this.f24310V = colorStateList6;
                        gradientDrawable6.setColor(colorStateList6);
                    }
                }
            }
            if (z7) {
                invalidate();
                return;
            }
            Drawable drawableFindDrawableByLayerId3 = layerDrawable.findDrawableByLayerId(R.id.icon);
            if (drawableFindDrawableByLayerId3 instanceof GradientDrawable) {
                drawableFindDrawableByLayerId3.setColorFilter(this.e ? this.f24335n : this.f24333m, PorterDuff.Mode.SRC);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        c();
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setAlpha(isEnabled() ? 255 : (int) (this.b * 255.0f));
        }
    }

    @ViewDebug.ExportedProperty(category = "draggableProgress")
    public synchronized float getDraggableMaxPercentProgress() {
        return this.f24323h;
    }

    @ViewDebug.ExportedProperty(category = "draggableProgress")
    public synchronized float getDraggableMinPercentProgress() {
        return this.f24321g;
    }

    public float getThumbScale() {
        return this.f24320f0;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x02c0 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x000d, B:10:0x0013, B:13:0x001e, B:14:0x0025, B:18:0x002f, B:20:0x0058, B:21:0x007a, B:23:0x009b, B:26:0x00a1, B:29:0x00e7, B:31:0x00fc, B:40:0x012b, B:42:0x014d, B:45:0x0153, B:49:0x015b, B:59:0x01ad, B:50:0x0165, B:51:0x0170, B:52:0x0182, B:56:0x018a, B:57:0x0194, B:58:0x019f, B:60:0x01b2, B:62:0x01b6, B:64:0x01ba, B:66:0x01c6, B:68:0x01d9, B:70:0x01dd, B:72:0x01f7, B:74:0x01fb, B:76:0x0202, B:88:0x0240, B:90:0x0253, B:89:0x024b, B:80:0x0211, B:81:0x0217, B:83:0x0220, B:85:0x0228, B:86:0x0238, B:91:0x025f, B:93:0x0265, B:108:0x02df, B:110:0x02e3, B:95:0x0269, B:97:0x0270, B:99:0x0279, B:100:0x0292, B:102:0x02a1, B:104:0x02b1, B:105:0x02c0, B:107:0x02d1, B:34:0x0103, B:36:0x0107, B:27:0x00c6, B:22:0x007d, B:111:0x02fc), top: B:116:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02e3 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x000d, B:10:0x0013, B:13:0x001e, B:14:0x0025, B:18:0x002f, B:20:0x0058, B:21:0x007a, B:23:0x009b, B:26:0x00a1, B:29:0x00e7, B:31:0x00fc, B:40:0x012b, B:42:0x014d, B:45:0x0153, B:49:0x015b, B:59:0x01ad, B:50:0x0165, B:51:0x0170, B:52:0x0182, B:56:0x018a, B:57:0x0194, B:58:0x019f, B:60:0x01b2, B:62:0x01b6, B:64:0x01ba, B:66:0x01c6, B:68:0x01d9, B:70:0x01dd, B:72:0x01f7, B:74:0x01fb, B:76:0x0202, B:88:0x0240, B:90:0x0253, B:89:0x024b, B:80:0x0211, B:81:0x0217, B:83:0x0220, B:85:0x0228, B:86:0x0238, B:91:0x025f, B:93:0x0265, B:108:0x02df, B:110:0x02e3, B:95:0x0269, B:97:0x0270, B:99:0x0279, B:100:0x0292, B:102:0x02a1, B:104:0x02b1, B:105:0x02c0, B:107:0x02d1, B:34:0x0103, B:36:0x0107, B:27:0x00c6, B:22:0x007d, B:111:0x02fc), top: B:116:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01dd A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x000d, B:10:0x0013, B:13:0x001e, B:14:0x0025, B:18:0x002f, B:20:0x0058, B:21:0x007a, B:23:0x009b, B:26:0x00a1, B:29:0x00e7, B:31:0x00fc, B:40:0x012b, B:42:0x014d, B:45:0x0153, B:49:0x015b, B:59:0x01ad, B:50:0x0165, B:51:0x0170, B:52:0x0182, B:56:0x018a, B:57:0x0194, B:58:0x019f, B:60:0x01b2, B:62:0x01b6, B:64:0x01ba, B:66:0x01c6, B:68:0x01d9, B:70:0x01dd, B:72:0x01f7, B:74:0x01fb, B:76:0x0202, B:88:0x0240, B:90:0x0253, B:89:0x024b, B:80:0x0211, B:81:0x0217, B:83:0x0220, B:85:0x0228, B:86:0x0238, B:91:0x025f, B:93:0x0265, B:108:0x02df, B:110:0x02e3, B:95:0x0269, B:97:0x0270, B:99:0x0279, B:100:0x0292, B:102:0x02a1, B:104:0x02b1, B:105:0x02c0, B:107:0x02d1, B:34:0x0103, B:36:0x0107, B:27:0x00c6, B:22:0x007d, B:111:0x02fc), top: B:116:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0269 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x000d, B:10:0x0013, B:13:0x001e, B:14:0x0025, B:18:0x002f, B:20:0x0058, B:21:0x007a, B:23:0x009b, B:26:0x00a1, B:29:0x00e7, B:31:0x00fc, B:40:0x012b, B:42:0x014d, B:45:0x0153, B:49:0x015b, B:59:0x01ad, B:50:0x0165, B:51:0x0170, B:52:0x0182, B:56:0x018a, B:57:0x0194, B:58:0x019f, B:60:0x01b2, B:62:0x01b6, B:64:0x01ba, B:66:0x01c6, B:68:0x01d9, B:70:0x01dd, B:72:0x01f7, B:74:0x01fb, B:76:0x0202, B:88:0x0240, B:90:0x0253, B:89:0x024b, B:80:0x0211, B:81:0x0217, B:83:0x0220, B:85:0x0228, B:86:0x0238, B:91:0x025f, B:93:0x0265, B:108:0x02df, B:110:0x02e3, B:95:0x0269, B:97:0x0270, B:99:0x0279, B:100:0x0292, B:102:0x02a1, B:104:0x02b1, B:105:0x02c0, B:107:0x02d1, B:34:0x0103, B:36:0x0107, B:27:0x00c6, B:22:0x007d, B:111:0x02fc), top: B:116:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0270 A[Catch: all -> 0x001b, TryCatch #0 {all -> 0x001b, blocks: (B:4:0x0005, B:6:0x0009, B:8:0x000d, B:10:0x0013, B:13:0x001e, B:14:0x0025, B:18:0x002f, B:20:0x0058, B:21:0x007a, B:23:0x009b, B:26:0x00a1, B:29:0x00e7, B:31:0x00fc, B:40:0x012b, B:42:0x014d, B:45:0x0153, B:49:0x015b, B:59:0x01ad, B:50:0x0165, B:51:0x0170, B:52:0x0182, B:56:0x018a, B:57:0x0194, B:58:0x019f, B:60:0x01b2, B:62:0x01b6, B:64:0x01ba, B:66:0x01c6, B:68:0x01d9, B:70:0x01dd, B:72:0x01f7, B:74:0x01fb, B:76:0x0202, B:88:0x0240, B:90:0x0253, B:89:0x024b, B:80:0x0211, B:81:0x0217, B:83:0x0220, B:85:0x0228, B:86:0x0238, B:91:0x025f, B:93:0x0265, B:108:0x02df, B:110:0x02e3, B:95:0x0269, B:97:0x0270, B:99:0x0279, B:100:0x0292, B:102:0x02a1, B:104:0x02b1, B:105:0x02c0, B:107:0x02d1, B:34:0x0103, B:36:0x0107, B:27:0x00c6, B:22:0x007d, B:111:0x02fc), top: B:116:0x0005 }] */
    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    @SuppressLint({"DrawAllocation"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void onDraw(Canvas canvas) {
        float paddingStart;
        int paddingStart2;
        int i10;
        float f10;
        int i11;
        float f11;
        Drawable drawable;
        int i12;
        try {
            if (this.f24312a) {
                if (this.f24338o0 != null) {
                    if (isEnabled()) {
                        this.f24338o0.setAlpha(255);
                    } else {
                        this.f24338o0.setAlpha(178);
                    }
                }
                boolean z4 = ViewCompat.getLayoutDirection(this) == 1;
                float width = getWidth();
                float maxHeight = getMaxHeight();
                float width2 = getWidth();
                float dimensionPixelSize = getResources().getDimensionPixelSize(jh.c.miuix_appcompat_seekbar_progress_custom_bg_radius);
                float paddingTop = getPaddingTop();
                float f12 = paddingTop + maxHeight;
                int minWrapper = getMinWrapper();
                if (z4) {
                    paddingStart = ((width - getPaddingStart()) - getPaddingEnd()) * ((getMax() - this.f24348t0) / ((getMax() - minWrapper) * 1.0f));
                    paddingStart2 = getPaddingEnd();
                } else {
                    paddingStart = ((width - getPaddingStart()) - getPaddingEnd()) * ((this.f24348t0 - minWrapper) / (getMax() - minWrapper));
                    paddingStart2 = getPaddingStart();
                }
                float f13 = paddingStart + paddingStart2;
                float paddingStart3 = this.f24317d0 ? z4 ? (((width - getPaddingStart()) - getPaddingEnd()) * ((getMax() - this.f24318e0) / ((getMax() - minWrapper) * 1.0f))) + getPaddingEnd() : getPaddingStart() + (((width - getPaddingStart()) - getPaddingEnd()) * ((this.f24318e0 - minWrapper) / (getMax() - minWrapper))) : 0.0f;
                int i13 = this.f24337o;
                int i14 = this.f24339p;
                float f14 = (maxHeight / 2.0f) + paddingTop;
                int i15 = (int) (f14 - (this.f24332l0 / 2.0f));
                Drawable drawable2 = this.f24342q0;
                if (drawable2 == null) {
                    i10 = i15;
                    if (this.f24344r0 == null) {
                        Drawable drawable3 = this.f24340p0;
                        if (drawable3 != null) {
                            drawable3.setBounds((int) (getPaddingStart() - dimensionPixelSize), (int) paddingTop, (int) ((width - getPaddingEnd()) + dimensionPixelSize), (int) f12);
                            this.f24340p0.draw(canvas);
                        }
                        f10 = f14;
                        i11 = i13;
                        if (this.e || this.f24317d0 || this.f24341q >= ((getMax() - minWrapper) / 2) + minWrapper) {
                            f11 = f10;
                        } else {
                            this.f24357y0.setColor(i14);
                            f11 = f10;
                            canvas.drawCircle(width / 2.0f, f11, this.f24322g0, this.f24357y0);
                        }
                        if (this.f24316c0) {
                            int max = getMax();
                            float paddingStart4 = ((width - getPaddingStart()) - getPaddingEnd()) / max;
                            int layoutDirection = getLayoutDirection();
                            int i16 = 0;
                            while (i16 <= max) {
                                int i17 = this.f24341q;
                                if (i16 != i17) {
                                    float f15 = i16;
                                    float f16 = this.f24348t0;
                                    if (f15 < f16) {
                                        i12 = i11;
                                        this.f24357y0.setColor(i12);
                                    } else {
                                        i12 = i11;
                                        if (f15 > f16) {
                                            this.f24357y0.setColor(i14);
                                        }
                                    }
                                } else {
                                    i12 = i11;
                                    float f17 = i17;
                                    float f18 = this.f24348t0;
                                    if (f17 > f18) {
                                        this.f24357y0.setColor(i14);
                                    } else if (f17 == f18) {
                                        this.f24357y0.setColor(getResources().getColor(jh.b.miuix_appcompat_transparent));
                                    } else {
                                        this.f24357y0.setColor(i12);
                                    }
                                }
                                canvas.drawCircle(layoutDirection == 1 ? (width - getPaddingEnd()) - (i16 * paddingStart4) : getPaddingStart() + (i16 * paddingStart4), f11, this.f24322g0, this.f24357y0);
                                i16++;
                                i11 = i12;
                            }
                        }
                        int i18 = i11;
                        if (!this.e || this.f24317d0) {
                            if (!this.f24317d0) {
                                float f19 = this.f24348t0;
                                if (f19 == this.f24318e0) {
                                    this.f24357y0.setColor(getResources().getColor(jh.b.miuix_appcompat_transparent));
                                    canvas.drawCircle(width / 2.0f, f11, this.f24322g0, this.f24357y0);
                                } else {
                                    float f20 = minWrapper;
                                    if (f19 > ((getMax() - minWrapper) / 2.0f) + f20 + 0.2f || this.f24348t0 < (((getMax() - minWrapper) / 2.0f) + f20) - 0.2f) {
                                        this.f24357y0.setColor(i18);
                                        canvas.drawCircle(width / 2.0f, f11, this.f24322g0, this.f24357y0);
                                    }
                                }
                            } else if (this.f24348t0 > ((getMax() - minWrapper) / 2.0f) + minWrapper + 0.2f) {
                                this.f24357y0.setColor(i18);
                                canvas.drawCircle(width / 2.0f, f11, this.f24322g0, this.f24357y0);
                            }
                        }
                        drawable = this.f24328j0;
                        if (drawable != null) {
                            float f21 = this.f24330k0 / 2.0f;
                            drawable.setBounds((int) (f13 - f21), i10, (int) (f21 + f13), i10 + this.f24332l0);
                            this.f24328j0.draw(canvas);
                        }
                    }
                } else {
                    i10 = i15;
                }
                if (drawable2 != null) {
                    i11 = i13;
                    f10 = f14;
                    drawable2.setBounds((int) (getPaddingStart() - dimensionPixelSize), (int) paddingTop, (int) ((width2 - getPaddingEnd()) + dimensionPixelSize), (int) f12);
                    this.f24342q0.draw(canvas);
                } else {
                    f10 = f14;
                    i11 = i13;
                }
                Drawable drawable4 = this.f24344r0;
                if (drawable4 != null) {
                    if (z4) {
                        if (!this.f24317d0) {
                            drawable4.setBounds((int) (f13 - dimensionPixelSize), (int) paddingTop, (int) ((width - getPaddingEnd()) + dimensionPixelSize), (int) f12);
                        } else if (f13 > paddingStart3) {
                            drawable4.setBounds((int) (paddingStart3 - dimensionPixelSize), (int) paddingTop, (int) (dimensionPixelSize + f13), (int) f12);
                        } else {
                            drawable4.setBounds((int) (f13 - dimensionPixelSize), (int) paddingTop, (int) (paddingStart3 + dimensionPixelSize), (int) f12);
                        }
                    } else if (!this.f24317d0) {
                        drawable4.setBounds((int) (getPaddingStart() - dimensionPixelSize), (int) paddingTop, (int) (dimensionPixelSize + f13), (int) f12);
                    } else if (f13 > paddingStart3) {
                        drawable4.setBounds((int) (paddingStart3 - dimensionPixelSize), (int) paddingTop, (int) (dimensionPixelSize + f13), (int) f12);
                    } else {
                        drawable4.setBounds((int) (f13 - dimensionPixelSize), (int) paddingTop, (int) (paddingStart3 + dimensionPixelSize), (int) f12);
                    }
                    this.f24344r0.draw(canvas);
                }
                if (this.e) {
                    f11 = f10;
                    if (this.f24316c0) {
                    }
                    int i182 = i11;
                    if (!this.e) {
                        if (!this.f24317d0) {
                        }
                        drawable = this.f24328j0;
                        if (drawable != null) {
                        }
                    }
                }
            } else {
                super.onDraw(canvas);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Rect rect;
        if (!isEnabled()) {
            return false;
        }
        boolean z4 = this.f24355x0;
        boolean z7 = this.f24312a;
        if (z7 && z4) {
            this.f24346s0 = this.f24328j0.copyBounds();
        }
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f24314b0 = false;
            float x2 = motionEvent.getX();
            this.f24313a0 = x2;
            if (z7 && z4 && (rect = this.f24346s0) != null && rect.contains((int) x2, (int) y10)) {
                if (this.f24326i0.isRunning()) {
                    this.f24326i0.cancel();
                }
                if (!this.f24324h0.isRunning()) {
                    this.f24324h0.start();
                }
            }
        } else if (action == 1) {
            if (z7 && z4) {
                this.f24350u0 = true;
                if (this.f24324h0.isRunning()) {
                    this.f24324h0.cancel();
                }
                if (!this.f24326i0.isRunning()) {
                    this.f24326i0.start();
                }
            }
            if (this.f24314b0) {
                this.f24314b0 = false;
            }
        } else if (action != 2) {
            if (action == 3) {
            }
        } else if (!this.f24314b0) {
            float x6 = motionEvent.getX();
            if (Math.abs(x6 - this.f24313a0) > this.f24311W) {
                this.f24314b0 = true;
                if (getParent() != null) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                }
            }
            if (z7 && z4 && this.f24346s0.contains((int) x6, (int) y10)) {
                if (this.f24326i0.isRunning()) {
                    this.f24326i0.cancel();
                }
                if (!this.f24324h0.isRunning()) {
                    this.f24324h0.start();
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setBalanceEnabled(boolean z4) {
        this.f24317d0 = z4;
        invalidate();
    }

    public void setBalanceProgress(int i10) {
        this.f24318e0 = i10;
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[Catch: all -> 0x0013, TryCatch #0 {all -> 0x0013, blocks: (B:5:0x000a, B:12:0x0022, B:14:0x0028, B:16:0x0031, B:18:0x003d, B:11:0x001a), top: B:23:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #0 {all -> 0x0013, blocks: (B:5:0x000a, B:12:0x0022, B:14:0x0028, B:16:0x0031, B:18:0x003d, B:11:0x001a), top: B:23:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void setDraggableMaxPercentProcess(float f10) {
        int iB;
        float f11 = 1.0f;
        try {
            if (f10 > 1.0d) {
                Log.e("SeekBar", "The draggableMaxPercentProcess value should not be higher than the max value, reset to 1.0");
            } else {
                if (f10 < 0.0f) {
                    Log.e("SeekBar", "The draggableMaxPercentProcess value should not be lower than the min value, reset to 1.0");
                }
                if (f10 >= this.f24321g) {
                    Log.e("SeekBar", "The draggableMaxPercentProcess value should not be lower than draggableMinPercentProcess value, reset to 1.0");
                } else {
                    f11 = f10;
                }
                this.f24323h = f11;
                iB = b(f11);
                if (getProgress() > iB) {
                    setProgress(iB);
                }
            }
            f10 = 1.0f;
            if (f10 >= this.f24321g) {
            }
            this.f24323h = f11;
            iB = b(f11);
            if (getProgress() > iB) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[Catch: all -> 0x0012, TryCatch #0 {all -> 0x0012, blocks: (B:5:0x0009, B:12:0x0022, B:14:0x0028, B:16:0x0031, B:18:0x003d, B:11:0x001a), top: B:23:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d A[Catch: all -> 0x0012, TRY_LEAVE, TryCatch #0 {all -> 0x0012, blocks: (B:5:0x0009, B:12:0x0022, B:14:0x0028, B:16:0x0031, B:18:0x003d, B:11:0x001a), top: B:23:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void setDraggableMinPercentProgress(float f10) {
        int iB;
        double d = f10;
        float f11 = 0.0f;
        try {
            if (d > 1.0d) {
                Log.e("SeekBar", "The draggableMinPercentProgress value should not be higher than 1.0, reset to 0.0");
            } else {
                if (d < 0.0d) {
                    Log.e("SeekBar", "The draggableMinPercentProgress value should not be lower than 0.0, reset to 0.0");
                }
                if (f10 <= this.f24323h) {
                    Log.e("SeekBar", "The draggableMinPercentProgress value should not be higher than draggableMaxPercentProcess value, reset to 0.0");
                } else {
                    f11 = f10;
                }
                this.f24321g = f11;
                iB = b(f11);
                if (getProgress() < iB) {
                    setProgress(iB);
                }
            }
            f10 = 0.0f;
            if (f10 <= this.f24323h) {
            }
            this.f24321g = f11;
            iB = b(f11);
            if (getProgress() < iB) {
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void setDraggedAnimationEnable(boolean z4) {
        this.f24351v0 = z4;
    }

    public void setIconPrimaryColor(int i10) {
        this.f24335n = i10;
        c();
    }

    public void setMiddleEnabled(boolean z4) {
        if (z4 != this.e) {
            this.e = z4;
            c();
        }
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        a aVar = this.f24358z0;
        if (onSeekBarChangeListener == aVar) {
            super.setOnSeekBarChangeListener(aVar);
        } else {
            this.f24356y = onSeekBarChangeListener;
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i10) {
        super.setProgress(i10);
        if (this.f24312a && i10 >= getMinWrapper() && i10 <= getMax()) {
            this.f24341q = i10;
            this.f24352w.f24364a.setTo(f24308A0, Integer.valueOf(i10));
            this.f24354x.f24364a.setTo(f24309B0, Integer.valueOf(i10));
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        super.setProgressDrawable(drawable);
        if (this.f24312a) {
            this.f24340p0 = drawable;
            if (!(drawable instanceof LayerDrawable)) {
                this.f24342q0 = null;
                this.f24344r0 = null;
            } else {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                this.f24342q0 = layerDrawable.findDrawableByLayerId(R.id.background);
                this.f24344r0 = layerDrawable.findDrawableByLayerId(R.id.progress);
            }
        }
    }

    @Override // android.widget.AbsSeekBar
    public void setThumb(Drawable drawable) {
        super.setThumb(drawable);
        if (!this.f24312a || drawable == null) {
            return;
        }
        this.f24328j0 = drawable;
        int intrinsicWidth = drawable.getIntrinsicWidth();
        this.f24330k0 = intrinsicWidth;
        if (intrinsicWidth % 2 != 0) {
            this.f24330k0 = intrinsicWidth + 1;
        }
        this.f24332l0 = this.f24328j0.getIntrinsicHeight();
    }

    public void setThumbScale(float f10) {
        this.f24320f0 = f10;
        int i10 = (int) (this.f24334m0 * f10);
        int i11 = (int) (this.f24336n0 * f10);
        GradientDrawable gradientDrawable = this.f24338o0;
        if (gradientDrawable != null) {
            gradientDrawable.setSize(i10, i11);
            LayerDrawable layerDrawable = (LayerDrawable) this.f24328j0;
            layerDrawable.setDrawable(0, gradientDrawable);
            setThumb(layerDrawable);
        }
    }

    public void setTouchAnimationEnable(boolean z4) {
        this.f24353w0 = z4;
    }
}

package miuix.miuixbasewidget.widget;

import Ih.k;
import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.SeekBar;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.view.ViewCompat;
import di.C2249a;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Scanner;
import miuix.animation.Folme;
import miuix.animation.FolmeEase;
import miuix.animation.FolmeObject;
import miuix.animation.base.AnimConfig;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;
import miuix.animation.property.IntValueProperty;
import miuix.view.HapticCompat;

/* JADX INFO: loaded from: classes6.dex */
public class HyperProgressSeekBar extends AppCompatSeekBar {

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final IntValueProperty f25804B0 = new IntValueProperty("progressHeight", 0.001f);

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final IntValueProperty f25805C0 = new IntValueProperty("headAlpha", 0.1f);

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final IntValueProperty f25806D0 = new IntValueProperty("progressAlpha", 0.1f);

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final g f25807A0;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f25808V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f25809W;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f25810a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f25811a0;
    public final RuntimeShader b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public boolean f25812b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float[] f25813c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f25814c0;
    public final float[] d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final int f25815d0;
    public final float[] e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f25816e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float[] f25817f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f25818f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f25819g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public Drawable f25820g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BitmapShader f25821h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public Drawable f25822h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25823i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public boolean f25824i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25825j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final int f25826j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f25827k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final int f25828k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final j f25829l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final int f25830l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final j f25831m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public final int f25832m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public SeekBar.OnSeekBarChangeListener f25833n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final int f25834n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f25835o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public float f25836o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f25837p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public float f25838p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f25839q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f25840q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25841r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f25842r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f25843s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public float f25844s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f25845t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public float f25846t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f25847u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public float f25848u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final RectF f25849v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f25850w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final RectF f25851w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f25852x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final Path f25853x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f25854y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final float f25855y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final int f25856z0;

    public class a extends TransitionListener {
        public a() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, HyperProgressSeekBar.f25805C0);
            if (updateInfoFindBy != null) {
                float floatValue = updateInfoFindBy.getFloatValue();
                HyperProgressSeekBar hyperProgressSeekBar = HyperProgressSeekBar.this;
                hyperProgressSeekBar.f25819g = floatValue;
                if (Build.VERSION.SDK_INT >= 33) {
                    hyperProgressSeekBar.b.setFloatUniform("uHeadGlowAlpha", floatValue);
                }
                hyperProgressSeekBar.invalidate();
            }
        }
    }

    public class b extends TransitionListener {
        public b() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, HyperProgressSeekBar.f25806D0);
            if (updateInfoFindBy != null) {
                int intValue = updateInfoFindBy.getIntValue();
                HyperProgressSeekBar hyperProgressSeekBar = HyperProgressSeekBar.this;
                hyperProgressSeekBar.f25816e0 = intValue;
                hyperProgressSeekBar.invalidate();
            }
        }
    }

    public class c extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f25859a;
        public final /* synthetic */ int b;

        public c(int i10, int i11) {
            this.f25859a = i10;
            this.b = i11;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, HyperProgressSeekBar.f25804B0);
            if (updateInfoFindBy != null) {
                int intValue = updateInfoFindBy.getIntValue();
                if (intValue % 2 != 0 && intValue > this.f25859a && intValue < this.b) {
                    intValue++;
                }
                HyperProgressSeekBar hyperProgressSeekBar = HyperProgressSeekBar.this;
                hyperProgressSeekBar.f25841r = intValue;
                int i10 = hyperProgressSeekBar.f25856z0;
                if (i10 == 0 || i10 == 1) {
                    hyperProgressSeekBar.setMinHeight(intValue);
                    hyperProgressSeekBar.setMaxHeight(hyperProgressSeekBar.f25841r);
                    hyperProgressSeekBar.setPadding(hyperProgressSeekBar.getPaddingLeft(), (hyperProgressSeekBar.getHeight() - hyperProgressSeekBar.f25841r) / 2, hyperProgressSeekBar.getPaddingRight(), (hyperProgressSeekBar.getHeight() - hyperProgressSeekBar.f25841r) / 2);
                }
                hyperProgressSeekBar.invalidate();
            }
        }
    }

    public class d extends TransitionListener {
        public d() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, HyperProgressSeekBar.f25805C0);
            if (updateInfoFindBy != null) {
                float floatValue = updateInfoFindBy.getFloatValue();
                HyperProgressSeekBar hyperProgressSeekBar = HyperProgressSeekBar.this;
                hyperProgressSeekBar.f25819g = floatValue;
                if (Build.VERSION.SDK_INT >= 33) {
                    hyperProgressSeekBar.b.setFloatUniform("uHeadGlowAlpha", floatValue);
                }
                hyperProgressSeekBar.invalidate();
            }
        }
    }

    public class e extends TransitionListener {
        public e() {
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, HyperProgressSeekBar.f25806D0);
            if (updateInfoFindBy != null) {
                int intValue = updateInfoFindBy.getIntValue();
                HyperProgressSeekBar hyperProgressSeekBar = HyperProgressSeekBar.this;
                hyperProgressSeekBar.f25816e0 = intValue;
                hyperProgressSeekBar.invalidate();
            }
        }
    }

    public class f extends TransitionListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int f25863a;

        public f(int i10) {
            this.f25863a = i10;
        }

        @Override // miuix.animation.listener.TransitionListener
        public final void onUpdate(Object obj, Collection<UpdateInfo> collection) {
            UpdateInfo updateInfoFindBy = UpdateInfo.findBy(collection, HyperProgressSeekBar.f25804B0);
            if (updateInfoFindBy != null) {
                int intValue = updateInfoFindBy.getIntValue();
                int i10 = intValue % 2;
                int i11 = this.f25863a;
                if (i10 != 0 && intValue > i11) {
                    intValue--;
                }
                int iMax = Math.max(i11, intValue);
                HyperProgressSeekBar hyperProgressSeekBar = HyperProgressSeekBar.this;
                hyperProgressSeekBar.f25841r = iMax;
                int i12 = hyperProgressSeekBar.f25856z0;
                if (i12 == 0 || i12 == 1) {
                    hyperProgressSeekBar.setMinHeight(hyperProgressSeekBar.f25841r);
                    hyperProgressSeekBar.setMaxHeight(hyperProgressSeekBar.f25841r);
                    hyperProgressSeekBar.setPadding(hyperProgressSeekBar.getPaddingLeft(), (hyperProgressSeekBar.getHeight() - hyperProgressSeekBar.f25841r) / 2, hyperProgressSeekBar.getPaddingRight(), (hyperProgressSeekBar.getHeight() - hyperProgressSeekBar.f25841r) / 2);
                }
                hyperProgressSeekBar.invalidate();
            }
        }
    }

    public class g implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Ti.a f25864a;

        public g() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z4) {
            HyperProgressSeekBar hyperProgressSeekBar = HyperProgressSeekBar.this;
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = hyperProgressSeekBar.f25833n;
            if (onSeekBarChangeListener != null) {
                if (hyperProgressSeekBar.f25824i0) {
                    hyperProgressSeekBar.f25824i0 = false;
                    onSeekBarChangeListener.onProgressChanged(seekBar, i10, false);
                    return;
                }
                boolean z7 = i10 == hyperProgressSeekBar.getMinWrapper() || i10 == hyperProgressSeekBar.getMax();
                if (z7 && !hyperProgressSeekBar.f25818f0) {
                    if (!HapticCompat.f26590a.equals("2.0")) {
                        HapticCompat.performHapticFeedback(seekBar, miuix.view.g.f26610k);
                    } else if (i10 == hyperProgressSeekBar.getMax()) {
                        if (this.f25864a == null) {
                            this.f25864a = new Ti.a(hyperProgressSeekBar.getContext());
                        }
                        this.f25864a.a(203);
                    } else {
                        if (this.f25864a == null) {
                            this.f25864a = new Ti.a(hyperProgressSeekBar.getContext());
                        }
                        this.f25864a.a(202);
                    }
                }
                hyperProgressSeekBar.f25818f0 = z7;
                hyperProgressSeekBar.f25833n.onProgressChanged(seekBar, i10, true);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = HyperProgressSeekBar.this.f25833n;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStartTrackingTouch(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            SeekBar.OnSeekBarChangeListener onSeekBarChangeListener = HyperProgressSeekBar.this.f25833n;
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.onStopTrackingTouch(seekBar);
            }
        }
    }

    public static class h implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public WeakReference<HyperProgressSeekBar> f25865a;

        @Override // java.lang.Runnable
        public final void run() {
            WeakReference<HyperProgressSeekBar> weakReference = this.f25865a;
            HyperProgressSeekBar hyperProgressSeekBar = weakReference == null ? null : weakReference.get();
            if (hyperProgressSeekBar != null) {
                IntValueProperty intValueProperty = HyperProgressSeekBar.f25804B0;
                hyperProgressSeekBar.g();
            }
        }
    }

    public interface i {
    }

    public static class j implements FolmeObject {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Folme.ObjectFolmeImpl f25866a;

        @Override // miuix.animation.FolmeObject
        public final Folme.ObjectFolmeImpl folme() {
            return this.f25866a;
        }

        @Override // miuix.animation.FolmeObject
        public final void setFolmeImpl(Folme.ObjectFolmeImpl objectFolmeImpl) {
            this.f25866a = objectFolmeImpl;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public HyperProgressSeekBar(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        int i10 = C2249a.miuixProgressSeekBarStyle;
        super(context, attributeSet, i10);
        this.f25813c = new float[]{272.0f, 38.0f};
        this.d = new float[]{12.0f, 19.0f};
        this.e = new float[]{220.0f, 6.0f};
        this.f25817f = new float[]{75.0f, 38.0f};
        this.f25819g = 1.0f;
        this.f25823i = 0.0f;
        this.f25825j = 0;
        this.f25836o0 = 1.0f;
        this.f25856z0 = 0;
        g gVar = new g();
        this.f25807A0 = gVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, di.j.HyperProgressSeekBar, i10, di.i.Widget_HyperProgressSeekBar_DayNight);
        int i11 = typedArrayObtainStyledAttributes.getInt(di.j.HyperProgressSeekBar_progressBarMode, -1);
        int color = context.getResources().getColor(di.b.miuix_appcompat_hyper_progress_seekbar_shadow_default_color);
        float dimension = context.getResources().getDimension(di.c.miuix_appcompat_hyper_progress_seekbar_shadow_radius);
        this.f25838p0 = typedArrayObtainStyledAttributes.getDimension(di.j.HyperProgressSeekBar_shadowDx, 0.0f);
        this.f25840q0 = typedArrayObtainStyledAttributes.getDimension(di.j.HyperProgressSeekBar_shadowDy, 0.0f);
        this.f25848u0 = typedArrayObtainStyledAttributes.getDimension(di.j.HyperProgressSeekBar_shadowHorizontalExtend, 5.0f);
        this.f25846t0 = typedArrayObtainStyledAttributes.getDimension(di.j.HyperProgressSeekBar_shadowVerticalExtend, 0.0f);
        int i12 = di.j.HyperProgressSeekBar_shadowRadius;
        this.f25844s0 = typedArrayObtainStyledAttributes.getDimension(i12, 0.0f);
        this.f25842r0 = typedArrayObtainStyledAttributes.getColor(di.j.HyperProgressSeekBar_shadowColor, color);
        this.f25844s0 = typedArrayObtainStyledAttributes.getDimension(i12, dimension);
        this.f25855y0 = context.getResources().getDimension(di.c.miuix_appcompat_hyper_progress_seekbar_shadow_clip_radius);
        this.f25849v0 = new RectF();
        this.f25851w0 = new RectF();
        this.f25853x0 = new Path();
        Paint paint = new Paint();
        this.f25810a = paint;
        paint.setAntiAlias(true);
        this.f25839q = ViewConfiguration.get(context).getScaledTouchSlop();
        j jVar = new j();
        this.f25827k = jVar;
        Folme.use((FolmeObject) jVar);
        this.f25828k0 = getResources().getDimensionPixelSize(di.c.miuix_appcompat_hyper_progress_seekbar_min_height);
        this.f25830l0 = getResources().getDimensionPixelSize(di.c.miuix_appcompat_hyper_progress_seekbar_height);
        this.f25834n0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(di.j.HyperProgressSeekBar_progressSeekBarMinHeight, this.f25828k0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(di.j.HyperProgressSeekBar_progressSeekBarMaxHeight, this.f25830l0);
        this.f25832m0 = dimensionPixelSize;
        if (dimensionPixelSize % 2 != 0) {
            this.f25832m0 = dimensionPixelSize - 1;
        }
        int i13 = this.f25834n0;
        if (i13 % 2 != 0) {
            this.f25834n0 = i13 - 1;
        }
        int i14 = this.f25834n0;
        this.f25841r = i14;
        setMinHeight(i14);
        setMaxHeight(this.f25841r);
        this.f25827k.f25866a.setTo(f25804B0, Integer.valueOf(this.f25841r));
        this.f25826j0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(di.j.HyperProgressSeekBar_paddingOffset, getResources().getDimensionPixelSize(di.c.miuix_appcompat_hyper_progress_seekbar_padding_offset));
        setOnSeekBarChangeListener(gVar);
        int i15 = Build.VERSION.SDK_INT;
        if (i15 < 33) {
            this.f25856z0 = 0;
        } else if (i11 == -1) {
            int iB = Lh.a.b();
            this.f25856z0 = iB;
            if (iB == -1) {
                this.f25856z0 = 0;
            }
        } else {
            this.f25856z0 = i11;
        }
        int i16 = this.f25856z0;
        if (i16 == 0) {
            d();
        } else if (i16 == 1) {
            d();
            if (i15 >= 33) {
                ei.d.a();
                this.b = Dh.h.a(f(getContext().getResources(), di.g.music_player_tracker_middle));
                e();
            }
        } else if (i16 == 2 && i15 >= 33) {
            ei.d.a();
            this.b = Dh.h.a(f(getContext().getResources(), di.g.music_player_tracker));
            e();
        }
        int i17 = this.f25856z0;
        if (i17 == 0 || i17 == 1) {
            int color2 = context.getResources().getColor(di.b.miuix_appcompat_hyper_progress_seekbar_foreground_normal_color_light);
            this.f25843s = color2;
            int color3 = context.getResources().getColor(di.b.miuix_appcompat_hyper_progress_seekbar_background_disabled_color_light);
            this.f25845t = color3;
            int color4 = context.getResources().getColor(di.b.miuix_appcompat_hyper_progress_seekbar_background_normal_color_light);
            this.f25847u = color4;
            int color5 = context.getResources().getColor(di.b.miuix_appcompat_hyper_progress_seekbar_background_disabled_color_dark);
            this.f25850w = color5;
            this.f25852x = typedArrayObtainStyledAttributes.getColor(di.j.HyperProgressSeekBar_foregroundPrimaryColor, color2);
            this.f25854y = typedArrayObtainStyledAttributes.getColor(di.j.HyperProgressSeekBar_foregroundPrimaryDisableColor, color3);
            this.f25808V = typedArrayObtainStyledAttributes.getColor(di.j.HyperProgressSeekBar_backgroundPrimaryColor, color4);
            this.f25809W = typedArrayObtainStyledAttributes.getColor(di.j.HyperProgressSeekBar_backgroundPrimaryDisableColor, color5);
            int i18 = typedArrayObtainStyledAttributes.getInt(di.j.HyperProgressSeekBar_progressAlpha, 255);
            this.f25814c0 = i18;
            this.f25815d0 = typedArrayObtainStyledAttributes.getInt(di.j.HyperProgressSeekBar_progressPressedAlpha, 255);
            j jVar2 = new j();
            this.f25831m = jVar2;
            Folme.use((FolmeObject) jVar2);
            jVar2.f25866a.setTo(f25806D0, Integer.valueOf(i18));
            this.f25816e0 = i18;
            h hVar = new h();
            hVar.f25865a = new WeakReference<>(this);
            post(hVar);
        }
        int i19 = this.f25856z0;
        if (i19 == 2 || i19 == 1) {
            j jVar3 = new j();
            this.f25829l = jVar3;
            Folme.use((FolmeObject) jVar3);
            jVar3.f25866a.setTo(f25805C0, Float.valueOf(1.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static String f(Resources resources, int i10) {
        Scanner scanner = new Scanner(resources.openRawResource(i10));
        StringBuilder sb2 = new StringBuilder();
        while (scanner.hasNextLine()) {
            sb2.append(scanner.nextLine());
            sb2.append("\n");
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getMinWrapper() {
        return super.getMin();
    }

    public final void b(Canvas canvas) {
        float f10 = this.f25841r;
        float[] fArr = this.e;
        fArr[1] = f10;
        if (Build.VERSION.SDK_INT >= 33) {
            this.b.setFloatUniform("uTrackSize", fArr);
            this.b.setFloatUniform("uTrackProgress", (getProgress() - getMinWrapper()) / (getMax() - getMinWrapper()));
        }
        float[] fArr2 = this.f25813c;
        canvas.drawRect(0.0f, 0.0f, fArr2[0], fArr2[1], this.f25810a);
    }

    public final void c(Canvas canvas) {
        float progress;
        float width = getWidth();
        float maxHeight = getMaxHeight();
        float paddingTop = getPaddingTop();
        float f10 = paddingTop + maxHeight;
        int minWrapper = getMinWrapper();
        if (ViewCompat.getLayoutDirection(this) == 1) {
            progress = ((width - this.f25826j0) - (maxHeight / 2.0f)) - (((width - (this.f25826j0 * 2)) - maxHeight) * ((getProgress() - minWrapper) / (getMax() - minWrapper)));
        } else {
            float progress2 = (getProgress() - minWrapper) / (getMax() - minWrapper);
            progress = (maxHeight / 2.0f) + (((width - (r4 * 2)) - maxHeight) * progress2) + this.f25826j0;
        }
        if (this.f25844s0 > 0.0f && this.f25856z0 == 0) {
            canvas.save();
            RectF rectF = this.f25851w0;
            rectF.set(this.f25826j0, (int) paddingTop, (int) (width - r8), (int) f10);
            Path path = this.f25853x0;
            path.reset();
            float f11 = this.f25855y0;
            path.addRoundRect(rectF, f11, f11, Path.Direction.CW);
            canvas.clipOutPath(path);
            this.f25810a.setShadowLayer(this.f25844s0, this.f25838p0, this.f25840q0, this.f25842r0);
            this.f25810a.setColor(getResources().getColor(di.b.miuix_color_transparent));
            int height = (getHeight() - this.f25832m0) / 2;
            RectF rectF2 = this.f25849v0;
            rectF2.set(this.f25826j0 - this.f25848u0, height - this.f25846t0, (getWidth() - this.f25826j0) + this.f25848u0, (getHeight() - height) + this.f25846t0);
            canvas.drawRect(rectF2, this.f25810a);
            canvas.restore();
        }
        Drawable drawable = this.f25820g0;
        if (drawable != null) {
            drawable.setAlpha(255);
            Drawable drawable2 = this.f25820g0;
            int i10 = this.f25826j0;
            drawable2.setBounds(i10, (int) paddingTop, (int) (width - i10), (int) f10);
            this.f25820g0.draw(canvas);
        }
        if (this.f25822h0 != null) {
            if (ViewCompat.getLayoutDirection(this) == 1) {
                this.f25822h0.setBounds((int) (progress - (maxHeight / 2.0f)), (int) paddingTop, (int) (width - this.f25826j0), (int) f10);
            } else {
                this.f25822h0.setBounds(this.f25826j0, (int) paddingTop, (int) ((maxHeight / 2.0f) + progress), (int) f10);
            }
            this.f25822h0.setAlpha(this.f25816e0);
            this.f25822h0.draw(canvas);
        }
    }

    public final void d() {
        if (getProgressDrawable() != null) {
            Drawable progressDrawable = getProgressDrawable();
            if (progressDrawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
                this.f25820g0 = layerDrawable.findDrawableByLayerId(R.id.background);
                this.f25822h0 = layerDrawable.findDrawableByLayerId(R.id.progress);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int i10 = this.f25856z0;
        if (i10 == 0 || i10 == 1) {
            g();
        }
    }

    public final void e() {
        if (Build.VERSION.SDK_INT >= 33) {
            Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(getContext().getResources(), di.d.miuix_hyper_progressbar_light_head);
            float width = bitmapDecodeResource.getWidth();
            float[] fArr = this.f25817f;
            fArr[0] = width;
            fArr[1] = bitmapDecodeResource.getHeight();
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            this.f25821h = new BitmapShader(bitmapDecodeResource, tileMode, tileMode);
            this.f25810a.setShader(this.b);
            this.b.setInputShader("uTex", this.f25821h);
            this.b.setFloatUniform("uHeadSize", fArr);
            this.b.setFloatUniform("uHeadGlowAlpha", this.f25819g);
            Context context = getContext();
            float[] fArr2 = this.d;
            fArr2[0] = k.c(context, (int) fArr2[0]);
            fArr2[0] = this.f25826j0;
            fArr2[1] = k.c(getContext(), (int) fArr2[1]);
            Context context2 = getContext();
            float[] fArr3 = this.e;
            fArr3[0] = k.c(context2, (int) fArr3[0]);
            fArr3[1] = k.c(getContext(), (int) fArr3[1]);
            this.b.setFloatUniform("uTrackPosition", fArr2);
            this.b.setFloatUniform("uTrackSize", fArr3);
        }
    }

    public final void g() {
        Drawable progressDrawable = getProgressDrawable();
        if (progressDrawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) progressDrawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.progress);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.background);
            if (drawableFindDrawableByLayerId != null && (drawableFindDrawableByLayerId instanceof GradientDrawable)) {
                GradientDrawable gradientDrawable = (GradientDrawable) drawableFindDrawableByLayerId;
                ColorStateList color = gradientDrawable.getColor();
                if (this.f25811a0 == null && color != null) {
                    this.f25811a0 = color;
                }
                ColorStateList colorStateList = this.f25811a0;
                if (colorStateList != null && (colorStateList.getColorForState(new int[]{-16842910}, this.f25845t) != this.f25854y || this.f25811a0.getColorForState(SeekBar.ENABLED_STATE_SET, this.f25843s) != this.f25852x)) {
                    GradientDrawable gradientDrawable2 = (GradientDrawable) gradientDrawable.mutate();
                    ColorStateList colorStateList2 = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{this.f25854y, this.f25852x});
                    this.f25811a0 = colorStateList2;
                    gradientDrawable2.setColor(colorStateList2);
                }
            }
            if (drawableFindDrawableByLayerId2 == null || !(drawableFindDrawableByLayerId2 instanceof GradientDrawable)) {
                return;
            }
            GradientDrawable gradientDrawable3 = (GradientDrawable) drawableFindDrawableByLayerId2;
            ColorStateList color2 = gradientDrawable3.getColor();
            if (this.f25811a0 == null && color2 != null) {
                this.f25811a0 = color2;
            }
            ColorStateList colorStateList3 = this.f25811a0;
            if (colorStateList3 != null) {
                if (colorStateList3.getColorForState(new int[]{-16842910}, this.f25850w) == this.f25809W && this.f25811a0.getColorForState(SeekBar.ENABLED_STATE_SET, this.f25847u) == this.f25808V) {
                    return;
                }
                GradientDrawable gradientDrawable4 = (GradientDrawable) gradientDrawable3.mutate();
                ColorStateList colorStateList4 = new ColorStateList(new int[][]{new int[]{-16842910}, new int[0]}, new int[]{this.f25809W, this.f25808V});
                this.f25811a0 = colorStateList4;
                gradientDrawable4.setColor(colorStateList4);
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatSeekBar, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    @SuppressLint({"DrawAllocation"})
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int i10 = this.f25856z0;
            if (i10 == 2) {
                b(canvas);
            } else if (i10 == 0) {
                c(canvas);
            } else if (i10 == 1) {
                c(canvas);
                b(canvas);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        int i14 = this.f25856z0;
        if ((i14 == 2 || i14 == 1) && Build.VERSION.SDK_INT >= 33) {
            float width = getWidth() - (this.d[0] * 2.0f);
            float[] fArr = this.e;
            fArr[0] = width;
            this.b.setFloatUniform("uTrackSize", fArr);
            this.b.setIntUniform("uIsRtl", ViewCompat.getLayoutDirection(this) != 1 ? 0 : 1);
        }
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        int i14 = this.f25856z0;
        if ((i14 == 2 || i14 == 1) && Build.VERSION.SDK_INT >= 33) {
            float[] fArr = this.f25813c;
            fArr[0] = i10;
            fArr[1] = i11;
            this.b.setFloatUniform("uTrackCanvasSize", fArr);
            this.b.setFloatUniform("uResolution", fArr);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (r7 != 3) goto L21;
     */
    @Override // android.widget.AbsSeekBar, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int i10 = this.f25832m0;
        j jVar = this.f25827k;
        int i11 = this.f25834n0;
        int i12 = this.f25826j0;
        int i13 = this.f25856z0;
        if (!isEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        IntValueProperty intValueProperty = f25804B0;
        IntValueProperty intValueProperty2 = f25806D0;
        j jVar2 = this.f25831m;
        IntValueProperty intValueProperty3 = f25805C0;
        j jVar3 = this.f25829l;
        if (action == 0) {
            if (i13 == 2 || i13 == 1) {
                float x2 = motionEvent.getX();
                float[] fArr = this.d;
                if (x2 < fArr[0] || motionEvent.getX() > fArr[0] + this.e[0]) {
                    return false;
                }
            } else if (i13 == 0 && (motionEvent.getX() < i12 || motionEvent.getX() > getWidth() - i12)) {
                return false;
            }
            if (i13 == 2 || i13 == 1) {
                jVar3.f25866a.to(intValueProperty3, Float.valueOf(0.0f), new AnimConfig().setEase(FolmeEase.spring(0.95f, 0.35f)).addListeners(new a()));
            }
            if (i13 == 0 || i13 == 1) {
                jVar2.f25866a.to(intValueProperty2, Integer.valueOf(this.f25815d0), new AnimConfig().setEase(FolmeEase.spring(0.95f, 0.35f)).addListeners(new b()));
            }
            jVar.f25866a.to(intValueProperty, Integer.valueOf(i10), new AnimConfig().setEase(FolmeEase.spring(0.95f, 0.35f)).addListeners(new c(i11, i10)));
            this.f25835o = false;
            this.f25837p = motionEvent.getX();
            return true;
        }
        g gVar = this.f25807A0;
        if (action != 1) {
            if (action == 2) {
                if (this.f25835o) {
                    if (!this.f25812b0) {
                        gVar.onStartTrackingTouch(this);
                        this.f25812b0 = true;
                    }
                    float x6 = (motionEvent.getX() - this.f25823i) * this.f25836o0;
                    if (ViewCompat.getLayoutDirection(this) == 1) {
                        x6 = -x6;
                    }
                    int iMax = Math.max(0, Math.min((int) (this.f25825j + (getWidth() > 0 ? (x6 / (getWidth() - (i12 * 2))) * (getMax() - getMinWrapper()) : 0.0f)), getMax()));
                    if (iMax != getProgress()) {
                        super.setProgress(iMax);
                    }
                    return true;
                }
                if (Math.abs(motionEvent.getX() - this.f25837p) > this.f25839q) {
                    this.f25835o = true;
                    this.f25823i = motionEvent.getX();
                    this.f25825j = getProgress();
                    if (getParent() != null) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                }
                this.f25812b0 = false;
            }
            return true;
        }
        if (i13 == 2 || i13 == 1) {
            jVar3.f25866a.to(intValueProperty3, Float.valueOf(1.0f), new AnimConfig().setEase(FolmeEase.spring(0.95f, 0.35f)).addListeners(new d()));
        }
        if (i13 == 0 || i13 == 1) {
            jVar2.f25866a.to(intValueProperty2, Integer.valueOf(this.f25814c0), new AnimConfig().setEase(FolmeEase.spring(0.95f, 0.35f)).addListeners(new e()));
        }
        jVar.f25866a.to(intValueProperty, Integer.valueOf(i11), new AnimConfig().setEase(FolmeEase.spring(0.95f, 0.35f)).addListeners(new f(i11)));
        this.f25836o0 = 1.0f;
        this.f25835o = false;
        if (this.f25812b0) {
            gVar.onStopTrackingTouch(this);
            this.f25812b0 = false;
        }
        return true;
    }

    public void setBackgroundPrimaryColor(@ColorInt int i10) {
        int i11 = this.f25856z0;
        if (i11 == 0 || i11 == 1) {
            this.f25808V = i10;
            g();
        }
    }

    public void setBackgroundPrimaryDisableColor(@ColorInt int i10) {
        int i11 = this.f25856z0;
        if (i11 == 0 || i11 == 1) {
            this.f25809W = i10;
            g();
        }
    }

    public void setDistanceScale(float f10) {
        this.f25836o0 = f10;
    }

    public void setFirstDistance(float f10) {
    }

    public void setForegroundPrimaryColor(@ColorInt int i10) {
        int i11 = this.f25856z0;
        if (i11 == 0 || i11 == 1) {
            this.f25852x = i10;
            g();
        }
    }

    public void setForegroundPrimaryColorRes(@ColorRes int i10) {
        int i11 = this.f25856z0;
        if (i11 == 0 || i11 == 1) {
            this.f25852x = getContext().getResources().getColor(i10);
            g();
        }
    }

    public void setForegroundPrimaryDisableColor(@ColorInt int i10) {
        int i11 = this.f25856z0;
        if (i11 == 0 || i11 == 1) {
            this.f25854y = i10;
            g();
        }
    }

    public void setOnRangeChangedListener(i iVar) {
    }

    @Override // android.widget.SeekBar
    public void setOnSeekBarChangeListener(SeekBar.OnSeekBarChangeListener onSeekBarChangeListener) {
        g gVar = this.f25807A0;
        if (onSeekBarChangeListener == gVar) {
            super.setOnSeekBarChangeListener(gVar);
        } else {
            this.f25833n = onSeekBarChangeListener;
        }
    }

    @Override // android.widget.ProgressBar
    public void setProgress(int i10) {
        this.f25824i0 = true;
        super.setProgress(i10);
    }

    public void setSecondDistance(float f10) {
    }

    public void setShadowColor(int i10) {
        if (this.f25842r0 != i10) {
            this.f25842r0 = i10;
            invalidate();
        }
    }

    public void setShadowHorizontalExtend(float f10) {
        if (this.f25848u0 != f10) {
            this.f25848u0 = f10;
            invalidate();
        }
    }

    public void setShadowRadius(float f10) {
        if (this.f25844s0 != f10) {
            this.f25844s0 = f10;
            invalidate();
        }
    }

    public void setShadowVerticalExtend(float f10) {
        if (this.f25846t0 != f10) {
            this.f25846t0 = f10;
            invalidate();
        }
    }

    public void setShadowX(float f10) {
        if (this.f25838p0 != f10) {
            this.f25838p0 = f10;
            invalidate();
        }
    }

    public void setShadowY(float f10) {
        if (this.f25840q0 != f10) {
            this.f25840q0 = f10;
            invalidate();
        }
    }
}

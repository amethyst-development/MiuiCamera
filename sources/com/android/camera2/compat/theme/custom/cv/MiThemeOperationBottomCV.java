package com.android.camera2.compat.theme.custom.cv;

import A3.C0671c2;
import M.i;
import U1.b;
import Ui.j;
import V1.D;
import Y.d;
import android.content.Context;
import android.graphics.LightingColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.core.view.ViewCompat;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import com.android.camera.features.mode.capture.A;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.L;
import com.android.camera.ui.CameraSnapView;
import com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface;
import com.google.mlkit.common.MlKitException;
import f0.v0;
import g6.C2634a;
import h5.AbstractC2686c;
import l5.C2882b;
import l5.G;
import l5.p;
import l5.q;
import l5.r;
import l5.w;
import l5.y;
import r5.c;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class MiThemeOperationBottomCV implements MiThemeOperationBottomInterface {
    protected int externalMargin;
    protected int textItemWidth;

    private int getFitCenterWidth(Context context) {
        return C3290b.e() ? C3290b.l() - (c.k(context) * 2) : C3290b.l();
    }

    private Drawable getIconDrawable(Context context, int i10) {
        return context.getDrawable(i10);
    }

    private int getTextItemWidth(Context context) {
        return (int) ((TextView) LayoutInflater.from(context).inflate(R.layout.mode_select_item, (ViewGroup) null, false).findViewById(R.id.mode_select_item)).getPaint().measureText("拍照");
    }

    private void onLongExposeFinish(b bVar, C2882b c2882b) {
        for (AbstractC2686c abstractC2686c : c2882b.f23663k) {
            abstractC2686c.k(abstractC2686c.f22349h);
            abstractC2686c.m(abstractC2686c.f22348g).i(abstractC2686c.f22350i);
        }
        w wVar = c2882b.d;
        wVar.t(wVar.f23794Y);
        w wVar2 = c2882b.d;
        wVar2.s(wVar2.f23798c0);
        p pVar = c2882b.f23658f;
        pVar.f23718S = pVar.f23719T;
        pVar.f23720U = 0;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void adjustCompareLayout(Context context, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        marginLayoutParams.setMarginStart(0);
        marginLayoutParams.setMarginEnd(this.externalMargin - ((marginLayoutParams.width - this.textItemWidth) / 2));
        view.setLayoutParams(marginLayoutParams);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void adjustMiLiveTintColor(ImageView imageView, ImageView imageView2, ImageView imageView3, Context context) {
        int iA = d.f10231c.a(R.color.vector_picker_cv, true);
        Y.a aVar = Y.a.f10219f;
        if (!aVar.b) {
            imageView.clearColorFilter();
            imageView2.clearColorFilter();
            imageView3.clearColorFilter();
        }
        imageView.setImageDrawable(getIconDrawable(context, R.drawable.ic_vector_share));
        imageView2.setImageDrawable(getIconDrawable(context, R.drawable.ic_vector_close));
        imageView3.setImageDrawable(getIconDrawable(context, R.drawable.ic_vector_play));
        if (aVar.b) {
            imageView2.setColorFilter(iA);
            imageView.setColorFilter(iA);
            imageView3.setColorFilter(iA);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void adjustProgress(int i10, CameraSnapView cameraSnapView, LottieAnimationView lottieAnimationView) {
        if (cameraSnapView == null || lottieAnimationView == null) {
            return;
        }
        if (cameraSnapView.getCameraSnapAnimateDrawable() != null) {
            C2882b cameraSnapAnimateDrawable = cameraSnapView.getCameraSnapAnimateDrawable();
            cameraSnapAnimateDrawable.f23658f.e = 8;
            cameraSnapAnimateDrawable.invalidateSelf();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lottieAnimationView.getLayoutParams();
        int iMin = ((int) (Math.min(cameraSnapView.getLayoutParams().width, cameraSnapView.getLayoutParams().height) * 0.735f)) + 4;
        marginLayoutParams.width = iMin;
        marginLayoutParams.height = iMin;
        lottieAnimationView.setScale(1.0f);
        lottieAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public Drawable adjustProgressAndGetDrawable(int i10, CameraSnapView cameraSnapView, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int iMin = ((int) (Math.min(cameraSnapView.getLayoutParams().width, cameraSnapView.getLayoutParams().height) * 0.735f)) + 4;
        marginLayoutParams.width = iMin;
        marginLayoutParams.height = iMin;
        return Y.a.f10219f.b ? view.getContext().getDrawable(R.drawable.post_process_progress_gray_cv_light) : view.getContext().getDrawable(R.drawable.post_process_progress_gray_cv);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void adjustSnapAndPreViewNext(boolean z4, CameraSnapView cameraSnapView, ImageView imageView) {
        q qVar = cameraSnapView.getCameraSnapAnimateDrawable().f23659g;
        w wVar = cameraSnapView.getCameraSnapAnimateDrawable().d;
        if (!z4) {
            wVar.f22350i = 255;
            wVar.i(255);
            wVar.h();
            qVar.e = 0;
            cameraSnapView.invalidate();
            return;
        }
        wVar.f22350i = 0;
        wVar.i(0);
        wVar.h();
        qVar.e = 8;
        cameraSnapView.invalidate();
        imageView.setImageResource(R.drawable.ic_vv_start_cv);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean adjustThumbBg(Context context, ImageView imageView) {
        Drawable background = imageView.getBackground();
        if (background != null) {
            background.clearColorFilter();
        }
        Drawable drawable = context.getResources().getDrawable(R.drawable.ic_vector_thumb_bg_cv, null);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        if (Y.a.f10219f.b) {
            imageView.setBackground(drawable);
            imageView.getBackground().setColorFilter(new LightingColorFilter(0, context.getResources().getColor(R.color.vector_picker_cv_light)));
            return false;
        }
        Drawable drawable2 = context.getResources().getDrawable(R.drawable.ic_vector_thumb_bg_cv_bg, null);
        drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        Log.d("CAM_BottomCV", "adjustThumbBg " + imageView, new Object[0]);
        imageView.setBackground(new LayerDrawable(new Drawable[]{drawable2, drawable}));
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean adjustThumbLoading(Context context, ProgressBar progressBar) {
        progressBar.setBackground(null);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) progressBar.getLayoutParams();
        marginLayoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.bdn) / 2;
        marginLayoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.bdn) / 2;
        progressBar.setIndeterminateDrawable(context.getDrawable(R.drawable.waiting_progress_cv));
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void alignSnapBottomByIntent(Context context, int i10, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 17;
            layoutParams.topMargin = i10 - (layoutParams.height / 2);
            layoutParams.bottomMargin = 0;
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void alignSnapLeftByDefault(Context context, View... viewArr) {
        initMargin(context);
        for (View view : viewArr) {
            if (view != null) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
                layoutParams.gravity = 8388627;
                layoutParams.setMarginStart(this.externalMargin - ((layoutParams.width - this.textItemWidth) / 2));
                layoutParams.setMarginEnd(0);
                view.setLayoutParams(layoutParams);
            }
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void alignSnapRightByDefault(Context context, View... viewArr) {
        initMargin(context);
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 8388629;
            layoutParams.setMarginStart(0);
            layoutParams.setMarginEnd(this.externalMargin - ((layoutParams.width - this.textItemWidth) / 2));
            view.setLayoutParams(layoutParams);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void alignSnapTopByIntent(Context context, int i10, View... viewArr) {
        for (View view : viewArr) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.gravity = 17;
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = i10 - (layoutParams.height / 2);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoForceIgnore
    public boolean customModify() {
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean fitThumbnailLayout(Context context, CardView cardView, boolean z4) {
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (z4) {
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.bee);
            layoutParams.width = dimensionPixelOffset;
            layoutParams.height = dimensionPixelOffset;
        }
        cardView.setRadius(context.getResources().getDimension(R.dimen.d86));
        cardView.setLayoutParams(layoutParams);
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getAlignMargin(Context context) {
        initMargin(context);
        return this.externalMargin;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getAlphaFrom(View view) {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public Interpolator getAnimationInterpolator() {
        return new j();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public int getBeautyLensIcon(String str, int i10) {
        str.getClass();
        switch (str) {
            case "0":
                return R.drawable.ic_layer_drawable_beauty_lens_1;
            case "1":
                return R.drawable.ic_layer_drawable_beauty_lens_3;
            case "2":
                return R.drawable.ic_layer_drawable_beauty_lens_2;
            case "3":
                return R.drawable.ic_layer_drawable_beauty_lens_4;
            case "4":
                return R.drawable.ic_vector_bokeh_cv;
            default:
                return i10;
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoForceIgnore
    public int getBottomResOverlay(int i10) {
        return i10;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getLeftMargin(Context context) {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.bf5);
        return (dimensionPixelSize / 2) + getSnapLeftDefaultMarginStart(context, dimensionPixelSize);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getScaleRatioFrom(View view) {
        return 0.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getScaleRatioTo(View view) {
        if (view.getTag().equals(3)) {
            return 1.0f;
        }
        if (!C3290b.b()) {
            return 1.4615384f;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        return C3593b.T() ? 1.1538461f : 1.4615384f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getScaleSize(float f10) {
        return 0.38f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getSnapLeftDefaultMarginStart(Context context, int i10) {
        initMargin(context);
        return this.externalMargin - ((i10 - this.textItemWidth) / 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public float getTransFrom(View view, boolean z4) {
        int width;
        if (C3290b.b()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            width = C3593b.T() ? -view.getWidth() : view.getWidth() * 3;
        }
        return width / 13.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public float getTransTo(View view, boolean z4) {
        if (C3290b.b()) {
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.T()) {
                return (-view.getWidth()) / 13.0f;
            }
        }
        int width = view.getWidth();
        if (z4) {
            width = -width;
        }
        return (width * 3) / 13.0f;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getVideoSwitcherDefaultMarginEnd(Context context, int i10) {
        initMargin(context);
        return (((c.k(context) + this.textItemWidth) * 2) + this.externalMargin) - (context.getResources().getDimensionPixelSize(R.dimen.bed) / 2);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getViewBackgroundColor(boolean z4, int i10, int i11) {
        return z4 ? R.color.halfscreen_prime_cv : R.color.fullscreen_prime_cv;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public int getViewBackgroundIconRes(boolean z4, int i10, int i11) {
        return Y.a.f10219f.b ? R.drawable.bg_thumbnail_background_cv_light : z4 ? R.drawable.bg_thumbnail_background_half_cv : R.drawable.bg_thumbnail_background_full_cv;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleIntoPattern(v0 v0Var, C2882b c2882b) {
        c2882b.f23662j = 0.19f;
        w wVar = c2882b.d;
        wVar.r(wVar.f22348g, 0);
        c2882b.f23658f.o(0);
        boolean z4 = Y.c.f10229c.f10230a == 1;
        int i10 = z4 ? -13421773 : -1;
        int i11 = z4 ? 1296319556 : -1;
        int i12 = z4 ? 3355443 : -1;
        int i13 = v0Var.f21978a;
        y yVar = c2882b.e;
        float f10 = 0.735f;
        switch (i13) {
            case 161:
            case 162:
            case 164:
            case 169:
            case 172:
            case 179:
            case 180:
            case 183:
            case 185:
            case 189:
            case MlKitException.CODE_SCANNER_GOOGLE_PLAY_SERVICES_VERSION_TOO_OLD /* 207 */:
            case 208:
            case 212:
            case 213:
            case 214:
            case 219:
                if (i13 == 164 && !C3290b.b()) {
                    c2882b.f23662j = 0.1406f;
                    f10 = 0.5468f;
                }
                c2882b.f23657c.l(0.7f, C3294f.b(4.4f), i11, 0);
                c2882b.d.r(f10, i10);
                c2882b.d.l(c2882b.f23662j, 15.0f, -2024677, 255);
                yVar.l(f10, 3.0f, -1, 0);
                yVar.o();
                c2882b.f23658f.l(f10, 3.0f, i12, 51);
                p pVar = c2882b.f23658f;
                pVar.e = 0;
                pVar.o(z4 ? 0 : 620756992);
                return true;
            case 163:
            case 166:
            case 167:
            case 171:
            case 173:
            case 175:
            case 176:
            case 182:
            case 186:
            case 187:
            case 188:
            case 191:
            case MlKitException.CODE_SCANNER_PIPELINE_INITIALIZATION_ERROR /* 205 */:
            case 225:
            case 226:
                c2882b.f23657c.l(0.7f, C3294f.b(4.4f), i11, 0);
                c2882b.d.r(0.735f, i10);
                c2882b.d.l(c2882b.f23662j * 0.7f, 15.0f, i10, 0);
                yVar.l(0.735f, 3.0f, -1, 0);
                yVar.o();
                if (C0671c2.C(v0Var.e, false)) {
                    c2882b.f23658f.l(0.735f, 3.0f, 788529151, 46);
                } else {
                    c2882b.f23658f.l(0.735f, 3.0f, i12, 51);
                }
                c2882b.f23658f.o(z4 ? 0 : 620756992);
                return true;
            case 165:
            case 168:
            case 170:
            case 174:
            case 177:
            case 178:
            case 181:
            case 190:
            case 192:
            case 193:
            case 194:
            case 195:
            case 196:
            case 197:
            case 198:
            case 199:
            case 200:
            case 201:
            case 202:
            case 206:
            case 215:
            case 216:
            case 217:
            case 218:
            case 221:
            case 222:
            case 223:
            case 224:
            default:
                c2882b.d.q();
                return false;
            case 184:
            case 203:
                if (v0Var.d) {
                    c2882b.f23657c.l(0.7f, C3294f.b(4.4f), i11, 0);
                    c2882b.d.r(0.735f, i10);
                    c2882b.d.l(c2882b.f23662j, 15.0f, -2024677, 255);
                    yVar.l(0.735f, 3.0f, -1, 0);
                    yVar.o();
                    c2882b.f23658f.l(0.735f, 3.0f, i12, 51);
                    p pVar2 = c2882b.f23658f;
                    pVar2.e = 0;
                    pVar2.o(z4 ? 0 : 620756992);
                    return true;
                }
                c2882b.f23657c.l(0.7f, C3294f.b(4.4f), i11, 0);
                c2882b.d.r(0.735f, i10);
                c2882b.d.l(c2882b.f23662j * 0.7f, 15.0f, -1, 0);
                yVar.l(0.735f, 3.0f, -1, 0);
                yVar.o();
                if (C0671c2.C(v0Var.e, false)) {
                    c2882b.f23658f.l(0.735f, 3.0f, 788529151, 46);
                } else {
                    c2882b.f23658f.l(0.735f, 3.0f, i12, 51);
                }
                p pVar3 = c2882b.f23658f;
                pVar3.e = 0;
                pVar3.o(z4 ? 0 : 620756992);
                return true;
            case 204:
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.n0();
                c2882b.f23657c.l(0.7f, C3294f.b(4.4f), i11, 0);
                c2882b.d.r(0.735f, i10);
                c2882b.d.l(c2882b.f23662j, 15.0f, -2024677, 255);
                yVar.l(0.735f, 3.0f, -1, 0);
                yVar.o();
                c2882b.f23658f.l(0.735f, 3.0f, i12, 51);
                c2882b.f23658f.o(z4 ? 0 : 620756992);
                return true;
            case 209:
            case 210:
            case 211:
            case 220:
                c2882b.f23657c.l(0.7f, C3294f.b(4.4f), -1, 0);
                c2882b.d.r(0.735f, -1);
                c2882b.d.l(c2882b.f23662j * 0.7f, 15.0f, -1, 0);
                yVar.l(0.735f, 3.0f, -1, 0);
                yVar.o();
                if (C0671c2.C(v0Var.e, false)) {
                    c2882b.f23658f.l(0.735f, 3.0f, 788529151, 46);
                } else {
                    c2882b.f23658f.l(0.735f, 3.0f, -1, 33);
                }
                c2882b.f23658f.o(z4 ? 0 : 620756992);
                q qVar = c2882b.f23659g;
                qVar.i(255);
                qVar.e = 0;
                qVar.p(c2882b.f23664l, R.drawable.ic_vv_start_cv);
                return true;
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleLongExposeCaptureCompleted(b bVar, C2882b c2882b) {
        if (bVar.f8733a != 167) {
            return false;
        }
        if (!bVar.f8740k) {
            return true;
        }
        c2882b.f23658f.s(0);
        c2882b.invalidateSelf();
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x025a  */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handlePrepareRecording(b bVar, C2882b c2882b) {
        float f10;
        int i10 = bVar.f8733a;
        if (i10 == 166) {
            c2882b.d.j(3355443);
            c2882b.d.h();
            c2882b.d.i(255);
            w wVar = c2882b.d;
            wVar.u(wVar.f22348g / 0.7f);
            c2882b.d.v(0.21f);
            c2882b.f23663k.add(c2882b.f23658f);
        } else if (i10 != 167) {
            if (i10 == 169) {
                w wVar2 = c2882b.d;
                wVar2.u(wVar2.f22348g);
                w wVar3 = c2882b.d;
                wVar3.t(wVar3.f23794Y * 1.0f);
                c2882b.f23657c.p(false);
                r rVar = c2882b.f23657c;
                rVar.m(rVar.f22348g * 1.0f);
                p pVar = c2882b.f23658f;
                pVar.m(pVar.f22348g * 1.0f);
                c2882b.f23658f.q(C3294f.b(2.75f));
                c2882b.f23663k.add(c2882b.f23657c);
                c2882b.f23663k.add(c2882b.f23658f);
            } else if (i10 == 176) {
                c2882b.d.j(d.f10231c.a(R.color.snap_round_paint_item_target_color, true));
                c2882b.d.h();
                c2882b.d.i(255);
                w wVar4 = c2882b.d;
                wVar4.u(wVar4.f22348g / 0.7f);
                c2882b.d.v(0.21f);
                c2882b.f23663k.add(c2882b.f23658f);
            } else if (i10 == 183 || i10 == 185) {
                w wVar5 = c2882b.d;
                wVar5.t(wVar5.f23794Y * 1.0f);
                c2882b.d.s(0);
                w wVar6 = c2882b.d;
                wVar6.u(wVar6.f22348g);
                c2882b.d.v(0.21f);
                c2882b.f23657c.p(true);
                r rVar2 = c2882b.f23657c;
                rVar2.f23741O = 0;
                rVar2.k(C3294f.b(2.75f));
                float fB = c2882b.f23657c.f22357p - C3294f.b(2.75f);
                r rVar3 = c2882b.f23657c;
                rVar3.m((((fB / rVar3.f22337A) / 4.0f) + 1.0f) * rVar3.f22348g);
                c2882b.f23657c.o();
                c2882b.f23663k.add(c2882b.f23657c);
            } else if (i10 == 187) {
                if (bVar.d) {
                    c2882b.d.j(3355443);
                    c2882b.d.h();
                    c2882b.d.i(255);
                    w wVar7 = c2882b.d;
                    wVar7.u(wVar7.f22348g / 0.7f);
                    c2882b.d.v(0.21f);
                } else if (isLongExposeByDuration(bVar.f8736g)) {
                    onLongExposePrepare(bVar, c2882b);
                } else {
                    bVar.f8744o = true;
                }
            } else if (i10 != 189) {
                if (i10 != 191) {
                    if (i10 == 219) {
                        onLongExposePrepare(bVar, c2882b);
                        c2882b.f23659g.q(0.2f);
                        c2882b.f23659g.i(0);
                        q qVar = c2882b.f23659g;
                        qVar.b = true;
                        c2882b.f23663k.add(qVar);
                    } else if (i10 == 179) {
                        onLongExposePrepare(bVar, c2882b);
                        c2882b.f23659g.i(0);
                        q qVar2 = c2882b.f23659g;
                        qVar2.b = true;
                        qVar2.f23733K.setFakeBoldText(true);
                        c2882b.f23663k.add(c2882b.f23659g);
                    } else if (i10 != 180) {
                        if (i10 != 203) {
                            if (i10 != 204 && i10 != 207 && i10 != 208) {
                                if (i10 != 225 && i10 != 226) {
                                    switch (i10) {
                                        case 161:
                                            break;
                                        case 162:
                                        case 164:
                                            break;
                                        case 163:
                                            break;
                                        default:
                                            switch (i10) {
                                                case 171:
                                                case 173:
                                                    break;
                                                case 172:
                                                    if (!bVar.e) {
                                                        w wVar8 = c2882b.d;
                                                        wVar8.u(wVar8.f22348g);
                                                        w wVar9 = c2882b.d;
                                                        wVar9.t(wVar9.f23794Y * 1.0f);
                                                        c2882b.f23657c.p(false);
                                                        r rVar4 = c2882b.f23657c;
                                                        rVar4.m(rVar4.f22348g * 1.0f);
                                                        p pVar2 = c2882b.f23658f;
                                                        pVar2.m(pVar2.f22348g * 1.0f);
                                                        c2882b.f23658f.q(C3294f.b(2.75f));
                                                        c2882b.f23663k.add(c2882b.f23657c);
                                                        c2882b.f23663k.add(c2882b.f23658f);
                                                    } else {
                                                        w wVar10 = c2882b.d;
                                                        wVar10.t(wVar10.f23794Y * 1.0f);
                                                        c2882b.d.s(0);
                                                        w wVar11 = c2882b.d;
                                                        wVar11.u(wVar11.f22348g);
                                                        c2882b.d.v(0.21f);
                                                        c2882b.f23657c.p(true);
                                                        r rVar5 = c2882b.f23657c;
                                                        rVar5.f23736I = 0.0f;
                                                        rVar5.f23741O = 102;
                                                        rVar5.k(C3294f.b(2.75f));
                                                        float fB2 = c2882b.f23657c.f22357p - C3294f.b(2.75f);
                                                        r rVar6 = c2882b.f23657c;
                                                        rVar6.m((((fB2 / rVar6.f22337A) / 4.0f) + 1.0f) * rVar6.f22348g);
                                                        c2882b.f23657c.o();
                                                        c2882b.f23663k.add(c2882b.f23657c);
                                                    }
                                                    break;
                                                default:
                                                    switch (i10) {
                                                        case 212:
                                                        case 213:
                                                            break;
                                                        case 214:
                                                            break;
                                                        default:
                                                            return false;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                } else if (bVar.f8741l) {
                                    onLongExposePrepare(bVar, c2882b);
                                } else {
                                    if (bVar.f8745p) {
                                        p pVar3 = c2882b.f23658f;
                                        pVar3.f23718S = pVar3.f23719T;
                                        pVar3.f23720U = 255;
                                        pVar3.f23726a0 = pVar3.f23727b0;
                                        pVar3.f23728c0 = 1.0f;
                                        pVar3.h();
                                    }
                                    f10 = bVar.f8743n ? 1.07f : 1.49f;
                                    p pVar4 = c2882b.f23658f;
                                    pVar4.f23716Q = null;
                                    pVar4.m(pVar4.f22348g * f10);
                                    c2882b.f23658f.q(C3294f.b(2.75f));
                                    c2882b.f23657c.p(false);
                                    r rVar7 = c2882b.f23657c;
                                    rVar7.m(rVar7.f22348g * f10);
                                    c2882b.f23657c.i(0);
                                    w wVar12 = c2882b.d;
                                    wVar12.t(wVar12.f23794Y * f10);
                                    c2882b.d.s(0);
                                    c2882b.d.f23786Q = true;
                                    c2882b.f23663k.add(c2882b.f23657c);
                                    c2882b.f23663k.add(c2882b.f23658f);
                                }
                            }
                        }
                    }
                }
            }
        } else if (bVar.f8741l) {
            onLongExposePrepare(bVar, c2882b);
            if (bVar.f8740k) {
                w wVar13 = c2882b.d;
                wVar13.f23786Q = false;
                wVar13.j(-1);
                c2882b.d.h();
                c2882b.d.i(255);
                w wVar14 = c2882b.d;
                wVar14.u(wVar14.f22348g / 0.7f);
                c2882b.d.v(0.21f);
            }
        } else {
            f10 = bVar.f8743n ? 1.07f : 1.49f;
            p pVar5 = c2882b.f23658f;
            pVar5.f23716Q = null;
            pVar5.m(pVar5.f22348g * f10);
            c2882b.f23658f.q(C3294f.b(2.75f));
            c2882b.f23657c.p(false);
            r rVar8 = c2882b.f23657c;
            rVar8.m(rVar8.f22348g * f10);
            c2882b.f23657c.i(0);
            w wVar15 = c2882b.d;
            wVar15.t(wVar15.f23794Y * f10);
            c2882b.d.s(0);
            c2882b.d.f23786Q = true;
            c2882b.f23663k.add(c2882b.f23657c);
            c2882b.f23663k.add(c2882b.f23658f);
        }
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleScaleDown(int i10, C2882b c2882b) {
        r rVar = c2882b.f23657c;
        rVar.m(rVar.f22348g * 0.95f);
        w wVar = c2882b.d;
        wVar.m(wVar.f22348g * 0.95f);
        w wVar2 = c2882b.d;
        wVar2.t(wVar2.f23794Y * 0.95f);
        p pVar = c2882b.f23658f;
        if (pVar.f22356o == 0) {
            return true;
        }
        pVar.m(pVar.f22348g * 0.95f);
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleScaleUp(int i10, C2882b c2882b) {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleStartRecording(b bVar, C2882b c2882b) {
        int i10 = bVar.f8733a;
        if (i10 != 162 && i10 != 164 && i10 != 169) {
            if (i10 != 172) {
                if (i10 != 180) {
                    if (i10 == 187 || i10 == 191) {
                        return !isLongExposeByDuration((long) bVar.f8736g);
                    }
                    if (i10 != 204 && i10 != 214 && i10 != 207 && i10 != 208) {
                        return false;
                    }
                }
            } else if (bVar.e) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f6 A[LOOP:1: B:54:0x00f0->B:56:0x00f6, LOOP_END] */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleStopRecording(b bVar, C2882b c2882b) {
        int i10 = bVar.f8733a;
        if (i10 == 166) {
            p pVar = c2882b.f23658f;
            pVar.m(pVar.f22348g);
            c2882b.d.i(0);
            w wVar = c2882b.d;
            wVar.w(wVar.f22348g / 0.7f);
            c2882b.d.v(0.21f);
            return true;
        }
        if (i10 == 167) {
            onLongExposeFinish(bVar, c2882b);
            if (!bVar.f8740k) {
                return true;
            }
            c2882b.d.i(0);
            w wVar2 = c2882b.d;
            wVar2.w(wVar2.f22348g / 0.7f);
            c2882b.d.v(0.21f);
            return true;
        }
        if (i10 != 169) {
            if (i10 == 176) {
                p pVar2 = c2882b.f23658f;
                pVar2.m(pVar2.f22348g);
                c2882b.d.i(0);
                w wVar3 = c2882b.d;
                wVar3.w(wVar3.f22348g / 0.7f);
                c2882b.d.v(0.21f);
                return true;
            }
            if (i10 != 183 && i10 != 185) {
                if (i10 != 187) {
                    if (i10 != 189) {
                        if (i10 != 191) {
                            if (i10 != 219 && i10 != 179) {
                                if (i10 != 180) {
                                    if (i10 != 203) {
                                        if (i10 != 204 && i10 != 207 && i10 != 208) {
                                            if (i10 != 225 && i10 != 226) {
                                                switch (i10) {
                                                    case 161:
                                                        break;
                                                    case 162:
                                                    case 164:
                                                        break;
                                                    case 163:
                                                        break;
                                                    default:
                                                        switch (i10) {
                                                            case 171:
                                                            case 173:
                                                                break;
                                                            default:
                                                                switch (i10) {
                                                                    case 212:
                                                                    case 213:
                                                                        break;
                                                                    case 214:
                                                                        break;
                                                                    default:
                                                                        return false;
                                                                }
                                                            case 172:
                                                                if (bVar.f8734c) {
                                                                    c2882b.d.i(0);
                                                                }
                                                                w wVar4 = c2882b.d;
                                                                wVar4.u(wVar4.f22348g);
                                                                w wVar5 = c2882b.d;
                                                                wVar5.m(wVar5.f22348g);
                                                                w wVar6 = c2882b.d;
                                                                wVar6.t(wVar6.f23794Y);
                                                                w wVar7 = c2882b.d;
                                                                wVar7.s(wVar7.f23798c0);
                                                                p pVar3 = c2882b.f23658f;
                                                                pVar3.m(pVar3.f22348g);
                                                                for (AbstractC2686c abstractC2686c : c2882b.f23663k) {
                                                                    abstractC2686c.m(abstractC2686c.f22348g);
                                                                    abstractC2686c.i(abstractC2686c.f22350i);
                                                                }
                                                                return true;
                                                        }
                                                        break;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                for (AbstractC2686c abstractC2686c2 : c2882b.f23663k) {
                                    abstractC2686c2.k(abstractC2686c2.f22349h);
                                    abstractC2686c2.m(abstractC2686c2.f22348g).i(abstractC2686c2.f22350i);
                                }
                                w wVar8 = c2882b.d;
                                wVar8.s(wVar8.f23798c0);
                                return true;
                            }
                        }
                    }
                }
                onLongExposeFinish(bVar, c2882b);
                return true;
            }
            r rVar = c2882b.f23657c;
            rVar.k(rVar.f22349h);
            w wVar9 = c2882b.d;
            wVar9.s(wVar9.f23798c0);
            w wVar10 = c2882b.d;
            wVar10.u(wVar10.f22348g);
            return true;
        }
        if (bVar.f8734c) {
        }
        w wVar42 = c2882b.d;
        wVar42.u(wVar42.f22348g);
        w wVar52 = c2882b.d;
        wVar52.m(wVar52.f22348g);
        w wVar62 = c2882b.d;
        wVar62.t(wVar62.f23794Y);
        w wVar72 = c2882b.d;
        wVar72.s(wVar72.f23798c0);
        p pVar32 = c2882b.f23658f;
        pVar32.m(pVar32.f22348g);
        while (r5.hasNext()) {
        }
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public boolean handleSuspendShutterIntoPattern(v0 v0Var, G g2) {
        if (!L.a(v0Var.f21978a)) {
            return false;
        }
        g2.d.q();
        g2.f23657c.l(0.735f, 2.0f, ViewCompat.MEASURED_STATE_MASK, 25);
        g2.d.i(0);
        g2.f23658f.l(0.735f, 3.0f, -1, 255);
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "supportSuspendShutter", type = 0)
    public boolean handleSuspendShutterScaleDown(G g2) {
        r rVar = g2.f23657c;
        rVar.m(rVar.f22348g * 0.95f);
        p pVar = g2.f23658f;
        if (pVar.f22356o == 0) {
            return true;
        }
        pVar.m(pVar.f22348g * 0.95f);
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean handleThemeChanged(boolean z4, v0 v0Var, C2882b c2882b) {
        if (v0Var.f21978a != 183) {
            return false;
        }
        boolean z7 = Y.c.f10229c.f10230a == 1;
        int i10 = z7 ? -13421773 : -1;
        int i11 = z7 ? 1296319556 : -1;
        int i12 = z7 ? 3355443 : -1;
        r rVar = c2882b.f23657c;
        rVar.j(i11);
        rVar.i(c2882b.f23657c.f22356o);
        rVar.h();
        w wVar = c2882b.d;
        wVar.r(wVar.f23795Z, i10);
        w wVar2 = c2882b.d;
        wVar2.s(0);
        wVar2.h();
        p pVar = c2882b.f23658f;
        pVar.j(i12);
        pVar.i(c2882b.f23658f.f22356o);
        pVar.h();
        c2882b.f23658f.o(z7 ? 0 : 620756992);
        c2882b.invalidateSelf();
        return true;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void handleTouch(View... viewArr) {
        i.j(0.98f, viewArr);
    }

    public void initMargin(Context context) {
        if (this.externalMargin == 0) {
            int fitCenterWidth = getFitCenterWidth(context);
            int textItemWidth = getTextItemWidth(context);
            this.textItemWidth = textItemWidth;
            this.externalMargin = (int) (((fitCenterWidth / 2.0f) - (textItemWidth * 3.5f)) - (c.k(context) * 6));
        }
    }

    public boolean isLongExposeByDuration(long j10) {
        return j10 >= 400;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean isNeedBackground(int i10) {
        switch (i10) {
            case 192:
            case 193:
            case 194:
            case 195:
            case 197:
            case 200:
            case 202:
            case 203:
                return false;
            case 196:
            case 198:
            case 199:
            case 201:
            default:
                return true;
        }
    }

    public void onLongExposePrepare(b bVar, C2882b c2882b) {
        c2882b.f23658f.getClass();
        p pVar = c2882b.f23658f;
        pVar.m(pVar.f22348g * 1.0f);
        c2882b.f23658f.q(C3294f.b(2.75f));
        c2882b.f23657c.p(false);
        r rVar = c2882b.f23657c;
        rVar.m(rVar.f22348g * 1.0f);
        c2882b.f23657c.i(0);
        c2882b.f23657c.h();
        w wVar = c2882b.d;
        wVar.t(wVar.f23794Y * 1.0f);
        c2882b.d.s(0);
        c2882b.d.f23786Q = true;
        c2882b.f23663k.add(c2882b.f23658f);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean pickerNeedAnimation() {
        return false;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public boolean pickerNeedBackGround(int i10, boolean z4) {
        return z4;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void playPickersAnimation(D d) {
        d.b();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public void setBeautyIconBg(View view) {
        A.e(view);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void setDualVideoCancelView(Context context, ImageView imageView) {
        imageView.setImageResource(R.drawable.ic_vector_close_cv);
        imageView.setBackgroundResource(R.drawable.bg_thumbnail_background_full_cv);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) imageView.getLayoutParams();
        layoutParams.leftMargin = context.getResources().getDimensionPixelOffset(R.dimen.bpx);
        imageView.setLayoutParams(layoutParams);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoIgnore(ignore = false, key = "isSupportDualVideoCameraChoose", type = 0)
    public void setDualVideoConfirmIV(Context context, ImageView imageView) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.bpy);
        imageView.getLayoutParams().width = dimensionPixelOffset;
        imageView.getLayoutParams().height = dimensionPixelOffset;
        imageView.setBackgroundResource(R.drawable.bg_dual_video_select_confirm_cv);
        imageView.setImageResource(R.drawable.ic_dual_video_select_confirm_cv);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setDualVideoRectBtn(Rect rect) {
        rect.offset(40, 24);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setExitViewRecourseAndColor(Context context, ImageView imageView) {
        imageView.clearColorFilter();
        Drawable drawable = context.getResources().getDrawable(R.drawable.ic_vector_close_mimoji_cv, null);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        if (Y.a.f10219f.b) {
            imageView.setImageDrawable(drawable);
            imageView.setColorFilter(d.f10231c.a(R.color.vector_picker_cv_light, true));
        } else {
            drawable.setTint(context.getResources().getColor(R.color.vector_picker_cv, null));
            Drawable drawable2 = context.getResources().getDrawable(R.drawable.ic_vector_close_mimoji_cv_bg, null);
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
            imageView.setImageDrawable(new LayerDrawable(new Drawable[]{drawable2, drawable}));
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setMoreModePopUpIconColor(ImageView imageView) {
        d.f10231c.f(imageView, R.color.more_menu_pop_up_icon_bg, true);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setMoreModePopUpTextColor(TextView textView) {
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setNullBackground(ImageView... imageViewArr) {
        for (ImageView imageView : imageViewArr) {
            imageView.setBackground(null);
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setPausePlaySwitchTarget(Boolean bool, LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setScale(0.38f);
        if (Y.a.f10219f.b) {
            lottieAnimationView.setAnimation(bool.booleanValue() ? R.raw.switch_pause_play_cv_light : R.raw.switch_play_pause_cv_light);
        } else {
            lottieAnimationView.setAnimation(bool.booleanValue() ? R.raw.switch_pause_play_cv : R.raw.switch_play_pause_cv);
        }
        lottieAnimationView.setProgress(1.0f);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setPickersAnimation(LottieAnimationView lottieAnimationView) {
        lottieAnimationView.setScale(0.38f);
        if (Y.a.f10219f.b) {
            lottieAnimationView.setAnimation(R.raw.recording_snap_light);
        } else {
            lottieAnimationView.setAnimation(R.raw.recording_snap);
        }
        lottieAnimationView.setProgress(1.0f);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setPickersRecordReverseColor(LottieAnimationView lottieAnimationView) {
        setPickersSwitchCameraColor(lottieAnimationView);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void setPickersSwitchCameraColor(LottieAnimationView lottieAnimationView) {
        if (Y.a.f10219f.b) {
            lottieAnimationView.setColorFilter(d.f10231c.a(R.color.vector_picker_cv, true));
        }
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    @JacocoForceIgnore
    public void setTextShadow(TextView textView) {
        textView.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationBottomInterface
    public void updateTipNightLayout(View view, boolean z4) {
        ImageView imageView = (ImageView) view.findViewById(R.id.tip_image);
        TextView textView = (TextView) view.findViewById(R.id.tip_text);
        C2634a.i(textView, null, 700);
        if (!z4) {
            A.e(view);
            imageView.setImageResource(R.drawable.ic_layer_drawable_night_tip);
            textView.setTextColor(-1);
            return;
        }
        A.e(view);
        d dVar = d.f10231c;
        Drawable drawable = view.getContext().getDrawable(R.drawable.ic_vector_night_tip_cv);
        boolean z7 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        int i10 = c3593b.v1() ? -1 : -16777216;
        dVar.getClass();
        imageView.setImageDrawable(d.b(drawable, i10));
        textView.setTextColor(c3593b.v1() ? -1 : -16777216);
    }
}

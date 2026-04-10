package com.android.camera.fragment.presentation;

import A.B2;
import A.C0581k;
import A.C0594m2;
import A.S;
import A.W3;
import D5.f;
import S3.g;
import V3.InterfaceC1064d;
import V3.InterfaceC1089p0;
import android.annotation.SuppressLint;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.MiThemeCompat;
import l4.w;
import t2.c;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public class MainScreenSelfieFragment extends BaseFragment implements InterfaceC1089p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public FrameLayout f14532a;
    public CardView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f14533c;
    public LinearLayout d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayout f14534f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f14535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f14536h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f14537i = new a();

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return true;
            }
            MainScreenSelfieFragment mainScreenSelfieFragment = MainScreenSelfieFragment.this;
            if (mainScreenSelfieFragment.f14533c != view) {
                return false;
            }
            MainScreenSelfieFragment.wc(mainScreenSelfieFragment);
            return true;
        }
    }

    public class b extends ViewPropertyAnimatorListenerAdapter {
        public b() {
        }

        @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
        public final void onAnimationCancel(View view) {
            super.onAnimationCancel(view);
            MainScreenSelfieFragment mainScreenSelfieFragment = MainScreenSelfieFragment.this;
            mainScreenSelfieFragment.b.setAlpha(1.0f);
            mainScreenSelfieFragment.b.setScaleX(1.0f);
            mainScreenSelfieFragment.b.setScaleY(1.0f);
        }
    }

    public static void wc(MainScreenSelfieFragment mainScreenSelfieFragment) {
        mainScreenSelfieFragment.getClass();
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.e.getClass();
        Log.w(mainScreenSelfieFragment.TAG, "enterGallery2: isSupportGallery2Mode false", new Object[0]);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 2560;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ebm;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "MainScreenSelfieFragment";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    @SuppressLint({"ClickableViewAccessibility"})
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.d = (LinearLayout) view.findViewById(R.id.ll_selfie_content);
        this.e = (ImageView) view.findViewById(R.id.iv_logo_xiaomi);
        this.f14534f = (LinearLayout) view.findViewById(R.id.ll_desc_view);
        this.f14535g = (TextView) view.findViewById(R.id.selfie_text);
        this.f14536h = (ImageView) view.findViewById(R.id.iv_logo_leica);
        this.f14532a = (FrameLayout) view.findViewById(R.id.thumbnail_container);
        this.b = (CardView) view.findViewById(R.id.v9_thumbnail_layout);
        ImageView imageView = (ImageView) view.findViewById(R.id.v9_thumbnail_image);
        this.f14533c = imageView;
        imageView.setFocusableInTouchMode(true);
        this.f14533c.setOnTouchListener(this.f14537i);
        ImageView imageView2 = this.f14533c;
        Drawable background = imageView2.getBackground();
        if (background != null) {
            background.clearColorFilter();
        }
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), MiThemeCompat.getImpl().getOperationBottom().getBottomResOverlay(R.drawable.ic_vector_thumb_bg_cv), null);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        imageView2.setBackground(drawable);
        InterfaceC1064d.impl().map(new C0581k(24)).ifPresent(new w(this, 4));
        ImageView imageView3 = this.e;
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        Drawable drawableC = f.c(c3593b.p());
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cbx);
        String str = " " + c3593b.q();
        Size size = c.f28474s;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = Ae.c.f920a;
        Typeface typefaceA = Ae.c.a(1, Ae.c.f920a, "'wght' 600", "sans-serif-medium");
        TextPaint textPaint = new TextPaint(1);
        textPaint.setTextSize(dimensionPixelSize);
        textPaint.setColor(-1);
        textPaint.setTypeface(typefaceA);
        textPaint.setShadowLayer(1.0f, 0.0f, 0.0f, Integer.MIN_VALUE);
        textPaint.setStyle(Paint.Style.FILL);
        Paint.FontMetricsInt fontMetricsInt = textPaint.getFontMetricsInt();
        int iCeil = (int) Math.ceil(textPaint.measureText(str));
        int i10 = fontMetricsInt.descent - fontMetricsInt.ascent;
        Size size2 = new Size(iCeil, i10);
        Log.i("DeviceNameTexture", B2.e(iCeil, i10, "productSize = ", " x "), new Object[0]);
        float f10 = i10 * 0.94f;
        Size size3 = c.f28474s;
        Size size4 = new Size((int) ((size3.getWidth() * f10) / size3.getHeight()), (int) f10);
        int width = size4.getWidth();
        int height = size4.getHeight();
        Log.i("DeviceNameTexture", B2.e(width, height, "logoSize = ", " x "), new Object[0]);
        int i11 = width + iCeil;
        int iMax = Math.max(height, i10);
        Log.i("DeviceNameTexture", B2.e(i11, iMax, "the size of the devices = ", " x "), new Object[0]);
        c cVar = new c(i11, iMax, drawableC, size4, size2, str, textPaint);
        Log.d("DeviceNameTexture", C0594m2.d(jCurrentTimeMillis, new StringBuilder("cost = ")), new Object[0]);
        imageView3.setImageBitmap(cVar.m());
        if (getActivity().getDisplay().getDisplayId() == 1) {
            this.f14532a.setVisibility(8);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(-1, -2);
            }
            layoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.dfs);
            layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.dfr));
            layoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.dfr));
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.e.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            }
            layoutParams2.width = getResources().getDimensionPixelSize(R.dimen.dfq);
            layoutParams2.height = getResources().getDimensionPixelSize(R.dimen.dfp);
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.f14534f.getLayoutParams();
            if (layoutParams3 == null) {
                layoutParams3 = new LinearLayout.LayoutParams(-2, -2);
            }
            layoutParams3.topMargin = getResources().getDimensionPixelSize(R.dimen.dfn);
            this.f14535g.setTextSize(0, getResources().getDimensionPixelSize(R.dimen.dfo));
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.f14536h.getLayoutParams();
            if (layoutParams4 == null) {
                layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
            }
            layoutParams4.width = getResources().getDimensionPixelSize(R.dimen.dfm);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        ((g) fVar).a(InterfaceC1089p0.class, this);
    }

    @Override // V3.InterfaceC1089p0
    public final void u5(float f10) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            Log.w(this.TAG, "activity is null", new Object[0]);
            return;
        }
        Window window = activity.getWindow();
        if (window == null) {
            Log.w(this.TAG, "window is null", new Object[0]);
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = f10;
        window.setAttributes(attributes);
        Log.d(this.TAG, S.e(f10, "setBrightness: "), new Object[0]);
    }

    @Override // V3.InterfaceC1089p0
    public final void uc(@Nullable W3 w32, boolean z4) {
        if (isAdded()) {
            if (w32 == null) {
                Log.d(this.TAG, "updateThumbnail: remove image", new Object[0]);
                this.f14533c.setImageDrawable(null);
                ((FrameLayout.LayoutParams) this.b.getLayoutParams()).setMargins(0, 0, 0, 0);
                return;
            }
            Log.d(this.TAG, "updateThumbnail: update image: " + w32, new Object[0]);
            this.f14533c.setImageBitmap(w32.b);
            int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bey);
            ((FrameLayout.LayoutParams) this.b.getLayoutParams()).setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
            if (z4) {
                this.b.setAlpha(0.3f);
                this.b.setScaleX(1.3f);
                this.b.setScaleY(1.3f);
                ViewCompat.animate(this.b).alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setListener(new b()).setDuration(80L).start();
            }
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        ((g) fVar).b(InterfaceC1089p0.class, this);
    }
}

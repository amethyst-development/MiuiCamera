package com.android.camera.fragment.smartComposition;

import M.i;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.airbnb.lottie.LottieAnimationView;
import com.android.camera.R;
import d3.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public class SmartCompositionPipView extends ViewGroup implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f14617a;
    public final LottieAnimationView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f14618c;
    public final ArrayList d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f14619f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f14620g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14621h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f14622i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f14623j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public b f14624k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f14625l;

    public static class a extends View {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public C0211a[] f14626a;

        /* JADX INFO: renamed from: com.android.camera.fragment.smartComposition.SmartCompositionPipView$a$a, reason: collision with other inner class name */
        public static class C0211a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public Rect f14627a;
            public Paint b;
        }

        @Override // android.view.View
        public final void onDraw(@NonNull Canvas canvas) {
            super.onDraw(canvas);
            C0211a[] c0211aArr = this.f14626a;
            if (c0211aArr == null || c0211aArr.length <= 0) {
                return;
            }
            Arrays.stream(c0211aArr).forEach(new e(canvas, 5));
        }
    }

    public interface b {
    }

    public SmartCompositionPipView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        setOnClickListener(this);
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.din);
        this.f14623j = dimensionPixelSize;
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.dii);
        this.e = dimensionPixelSize2;
        this.f14620g = getResources().getDimensionPixelSize(R.dimen.dim);
        this.f14621h = getResources().getDimensionPixelSize(R.dimen.dip);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.dio);
        ImageView imageView = new ImageView(context);
        this.f14618c = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(context, attributeSet);
        layoutParams.width = -1;
        layoutParams.height = this.f14621h;
        imageView.setLayoutParams(layoutParams);
        addView(imageView);
        int color = getResources().getColor(R.color.alpha20_black, null);
        int color2 = getResources().getColor(R.color.transparent, null);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, dimensionPixelSize3, color, color2, tileMode);
        Paint paint2 = new Paint();
        paint2.setShader(linearGradient);
        a.C0211a c0211a = new a.C0211a();
        c0211a.f14627a = new Rect(0, 0, this.f14620g, dimensionPixelSize3);
        c0211a.b = paint2;
        LinearGradient linearGradient2 = new LinearGradient(0.0f, r12 - dimensionPixelSize3, 0.0f, this.f14621h, getResources().getColor(R.color.transparent, null), getResources().getColor(R.color.alpha20_black, null), tileMode);
        Paint paint3 = new Paint();
        paint3.setShader(linearGradient2);
        a.C0211a c0211a2 = new a.C0211a();
        int i10 = this.f14621h;
        c0211a2.f14627a = new Rect(0, i10 - dimensionPixelSize3, this.f14620g, i10);
        c0211a2.b = paint3;
        a aVar = new a(context, null);
        this.f14619f = aVar;
        aVar.f14626a = new a.C0211a[]{c0211a, c0211a2};
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(context, attributeSet);
        layoutParams2.width = -1;
        layoutParams2.height = this.f14621h;
        aVar.setLayoutParams(layoutParams2);
        addView(aVar);
        ImageView imageView2 = new ImageView(context);
        this.f14617a = imageView2;
        imageView2.setRotation(this.f14625l);
        imageView2.setId(R.id.smart_composition_close);
        imageView2.setOnClickListener(this);
        imageView2.setImageResource(R.drawable.ic_smart_composition_pip_close);
        imageView2.setContentDescription(context.getString(R.string.ew5));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(context, attributeSet);
        layoutParams3.width = dimensionPixelSize2;
        layoutParams3.height = dimensionPixelSize2;
        imageView2.setLayoutParams(layoutParams3);
        addView(imageView2);
        arrayList.add(imageView2);
        i.f(imageView2, null);
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        this.b = lottieAnimationView;
        lottieAnimationView.setRotation(this.f14625l);
        lottieAnimationView.setId(R.id.smart_composition_refresh);
        lottieAnimationView.setOnClickListener(this);
        lottieAnimationView.setAnimation(R.raw.anim_smart_composition_refresh);
        lottieAnimationView.setContentDescription(context.getString(R.string.ew7));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(context, attributeSet);
        layoutParams4.width = dimensionPixelSize2;
        layoutParams4.height = dimensionPixelSize2;
        lottieAnimationView.setLayoutParams(layoutParams4);
        addView(lottieAnimationView);
        arrayList.add(lottieAnimationView);
        i.f(lottieAnimationView, null);
        Path path = new Path();
        this.f14622i = path;
        path.reset();
        float f10 = dimensionPixelSize;
        path.addRoundRect(0.0f, 0.0f, this.f14620g, this.f14621h, f10, f10, Path.Direction.CCW);
        path.close();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(this.f14620g, this.f14621h);
        gradientDrawable.setCornerRadius(f10);
        setBackground(gradientDrawable);
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        int iSave = canvas.save();
        canvas.clipPath(this.f14622i);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) {
        switch (view.getId()) {
            case R.id.smart_composition_close /* 2131429295 */:
                b bVar = this.f14624k;
                if (bVar != null) {
                    ((FragmentSmartComposition) bVar).Ac();
                }
                break;
            case R.id.smart_composition_refresh /* 2131429296 */:
                LottieAnimationView lottieAnimationView = this.b;
                if (lottieAnimationView != null) {
                    lottieAnimationView.cancelAnimation();
                    lottieAnimationView.setProgress(0.0f);
                    lottieAnimationView.playAnimation();
                }
                b bVar2 = this.f14624k;
                if (bVar2 != null) {
                    ((FragmentSmartComposition) bVar2).Zc();
                }
                break;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        this.f14618c.layout(0, 0, this.f14620g, this.f14621h);
        this.f14619f.layout(0, 0, this.f14620g, this.f14621h);
        int i14 = this.f14621h;
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i15 = this.e;
        int size2 = (i14 - (size * i15)) / (arrayList.size() - 1);
        Iterator it = arrayList.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            ((ImageView) it.next()).layout(0, i16, i15, i16 + i15);
            i16 += size2 + i15;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f14620g, mode);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(this.f14621h, mode2);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            measureChild(getChildAt(i12), iMakeMeasureSpec, iMakeMeasureSpec2);
        }
    }

    public void setDegree(int i10) {
        this.f14625l = i10;
        this.f14617a.setRotation(i10);
        this.b.setRotation(this.f14625l);
        invalidate();
    }

    public void setImageBitmap(Bitmap bitmap) {
        ImageView imageView;
        if ((bitmap == null || !bitmap.isRecycled()) && (imageView = this.f14618c) != null) {
            imageView.setImageBitmap(bitmap);
        }
    }

    public void setPIPSmartCompositionClickListener(b bVar) {
        this.f14624k = bVar;
    }

    public void setRefreshViewVisibility(int i10) {
        LottieAnimationView lottieAnimationView = this.b;
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(i10);
        }
    }
}

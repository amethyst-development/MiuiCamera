package com.android.camera.ui;

import A.C0628t2;
import A.RunnableC0616r0;
import V3.InterfaceC1067e0;
import android.animation.AnimatorSet;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import c3.C1418b;
import com.android.camera.R;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.LogU;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
@JacocoIgnore(ignore = false, key = "isSupportVideoTag", type = 0)
public final class B0 implements View.OnClickListener, InterfaceC1067e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15936a;
    public StringBuilder b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f15937c;
    public long d;
    public long e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15938f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f15939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f15940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FrameLayout f15941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f15942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ImageView f15943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f15944l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Context f15945m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f15946n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f15947o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AnimatorSet f15948p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AnimatorSet f15949q;

    public class a implements TypeEvaluator<PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PointF f15950a;
        public PointF b;

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [float, java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.animation.TypeEvaluator
        public final PointF evaluate(float f10, PointF pointF, PointF pointF2) {
            PointF pointF3 = pointF;
            PointF pointF4 = pointF2;
            float f11 = 1.0f - f10;
            float f12 = pointF3.x * f11 * f11 * f11;
            PointF pointF5 = this.f15950a;
            float f13 = (pointF5.x * 3.0f * f10 * f11 * f11) + f12;
            PointF pointF6 = this.b;
            return new PointF((pointF4.x * f10 * f10 * f10) + (pointF6.x * 3.0f * f10 * f10 * f11) + f13, (pointF4.y * f10 * f10 * f10) + (pointF6.y * 3.0f * f10 * f10 * f11) + (pointF5.y * 3.0f * f10 * f11 * f11) + (pointF3.y * f11 * f11 * f11));
        }
    }

    public class b implements TypeEvaluator<PointF> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public PointF f15951a;
        public PointF b;

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [float, java.lang.Object, java.lang.Object] */
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // android.animation.TypeEvaluator
        public final PointF evaluate(float f10, PointF pointF, PointF pointF2) {
            PointF pointF3 = pointF;
            PointF pointF4 = pointF2;
            float f11 = 1.0f - f10;
            float f12 = pointF3.x * f11 * f11 * f11;
            PointF pointF5 = this.f15951a;
            float f13 = (pointF5.x * 3.0f * f10 * f11 * f11) + f12;
            PointF pointF6 = this.b;
            return new PointF((pointF4.x * f10 * f10 * f10) + (pointF6.x * 3.0f * f10 * f10 * f11) + f13, (pointF4.y * f10 * f10 * f10) + (pointF6.y * 3.0f * f10 * f10 * f11) + (pointF5.y * 3.0f * f10 * f11 * f11) + (pointF3.y * f11 * f11 * f11));
        }
    }

    public final String a(long j10) {
        long j11 = (j10 - this.e) - this.d;
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss,SSS", Locale.ENGLISH);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+00:00"));
        return simpleDateFormat.format(Long.valueOf(j11));
    }

    public final void b() {
        if (this.f15939g) {
            this.f15941i.setVisibility(0);
        } else {
            this.f15941i.setVisibility(8);
        }
        this.f15941i.setEnabled(true);
    }

    public final void c(int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f15946n.getLayoutParams();
        layoutParams.width = i10;
        this.f15946n.setLayoutParams(layoutParams);
        if (!this.f15944l) {
            b();
        } else if (this.f15942j.getVisibility() != 0) {
            this.f15942j.setVisibility(0);
        }
    }

    public final void d(TextView textView) {
        int i10 = 0;
        int i11 = 1;
        StringBuilder sb2 = new StringBuilder();
        if (this.f15936a < 10) {
            sb2.append(" ");
        }
        sb2.append(this.f15936a);
        textView.setText(sb2.toString());
        this.f15946n.setContentDescription(this.f15946n.getContext().getString(R.string.gwd) + sb2.toString());
        if (C0628t2.f402f.d) {
            this.f15946n.postDelayed(new RunnableC0616r0(this, 24), 100L);
        }
        float fMeasureText = textView.getPaint().measureText(sb2.toString());
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f15942j.getLayoutParams();
        marginLayoutParams.width = (int) fMeasureText;
        marginLayoutParams.setMarginEnd(-this.f15947o);
        this.f15942j.setLayoutParams(marginLayoutParams);
        if (this.f15948p == null) {
            a aVar = new a();
            aVar.f15950a = new PointF(0.2f, 1.6f);
            aVar.b = new PointF(0.2f, 1.0f);
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(aVar, new PointF(0.0f, 0.0f), new PointF(1.0f, 1.0f));
            valueAnimatorOfObject.setInterpolator(new Ui.j());
            valueAnimatorOfObject.addUpdateListener(new C1418b(this, 2));
            b bVar = new b();
            bVar.f15951a = new PointF(0.2f, 1.6f);
            bVar.b = new PointF(0.2f, 1.0f);
            ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(bVar, new PointF(0.0f, 0.0f), new PointF(1.0f, 1.0f));
            valueAnimatorOfObject2.setInterpolator(new Ui.j());
            valueAnimatorOfObject2.addUpdateListener(new C(this, i11));
            AnimatorSet animatorSet = new AnimatorSet();
            this.f15948p = animatorSet;
            animatorSet.playTogether(valueAnimatorOfObject, valueAnimatorOfObject2);
            this.f15948p.setDuration(200L);
        }
        if (this.f15949q == null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setInterpolator(new Ui.j());
            valueAnimatorOfFloat.addUpdateListener(new z0(this, i10));
            valueAnimatorOfFloat.addListener(new A0(this));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setInterpolator(new Ui.j());
            valueAnimatorOfFloat2.addUpdateListener(new Nc.d(this, i11));
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f15949q = animatorSet2;
            animatorSet2.setDuration(200L);
            this.f15949q.setStartDelay(1000L);
            this.f15949q.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        AnimatorSet animatorSet3 = this.f15948p;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
        AnimatorSet animatorSet4 = this.f15949q;
        if (animatorSet4 != null) {
            animatorSet4.start();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String strA;
        if (this.e == 0) {
            LogU.i("VideoTagView", "click video tag, not start");
            return;
        }
        this.f15944l = true;
        this.f15941i.setEnabled(false);
        if (this.f15938f) {
            int i10 = this.f15940h;
            if (i10 != 0) {
                d(this.f15942j);
                return;
            } else {
                this.f15940h = i10 + 1;
                strA = a(this.f15937c);
            }
        } else {
            strA = a(System.currentTimeMillis());
        }
        this.f15936a++;
        this.b.append(this.f15936a + "\n");
        this.b.append(strA + "\n");
        this.b.append("\n");
        LogU.i("VideoTagView", "video tag number: " + this.f15936a);
        d(this.f15942j);
    }
}

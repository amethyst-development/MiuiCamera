package com.android.camera.ui.drawable.focus.trackfocus;

import A.O;
import Ui.g;
import V9.a;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.data.data.o;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.google.android.exoplayer2.C;
import d5.C2197a;
import d5.m;
import i5.w;
import j5.C2793a;
import j5.C2794b;
import j5.C2795c;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class TrackFocusView extends View {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f16902i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f16903a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f16904c;
    public ValueAnimator d;
    public final C2793a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2795c f16905f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C2197a f16906g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SuppressLint({"HandlerLeak"})
    public final a f16907h;

    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            int i10 = message.what;
            TrackFocusView trackFocusView = TrackFocusView.this;
            if (i10 == 1) {
                C2795c c2795c = trackFocusView.f16905f;
                c2795c.getClass();
                c2795c.f22954m = true;
            } else if (i10 == 2) {
                trackFocusView.f16905f.f22954m = false;
                sendEmptyMessageDelayed(1, C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            } else {
                if (i10 != 3) {
                    return;
                }
                C2795c c2795c2 = trackFocusView.f16905f;
                c2795c2.e.setEmpty();
                c2795c2.f22954m = false;
            }
        }
    }

    public class b extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ m f16909a;

        public b(m mVar) {
            this.f16909a = mVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            int i10 = TrackFocusView.f16902i;
            TrackFocusView trackFocusView = TrackFocusView.this;
            trackFocusView.b(this.f16909a);
            trackFocusView.setAlpha(1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            int i10 = TrackFocusView.f16902i;
            TrackFocusView trackFocusView = TrackFocusView.this;
            trackFocusView.b(this.f16909a);
            trackFocusView.setAlpha(1.0f);
        }
    }

    public TrackFocusView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16904c = new Rect();
        this.d = null;
        this.f16907h = new a(Looper.getMainLooper());
        C2793a c2793a = new C2793a(context);
        c2793a.b.l(1.0f, C3294f.b(1.33f), -1, 255);
        w wVar = c2793a.b;
        wVar.e(255);
        wVar.i(255);
        c2793a.b.h();
        this.e = c2793a;
        this.f16905f = new C2795c(context);
    }

    public final void a() {
        this.f16903a = null;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            setVisibility(8);
        } else {
            postInvalidate();
        }
    }

    public final void b(m mVar) {
        boolean z4 = this.b;
        a aVar = this.f16907h;
        if (z4 || mVar == null) {
            aVar.removeMessages(2);
            aVar.sendEmptyMessage(3);
            return;
        }
        if (!mVar.a()) {
            setVisibility(8);
        } else if (getVisibility() != 0) {
            Log.d("TrackFocusView", "set visible " + mVar, new Object[0]);
            setVisibility(0);
        }
        if (mVar.e != null) {
            C2795c c2795c = this.f16905f;
            if (c2795c.f22955n) {
                c2795c.f22955n = false;
                LogC.v("TrackFocusView", "setTrackResult consume refresh", new Object[0]);
                aVar.removeMessages(2);
                aVar.removeMessages(1);
                aVar.sendEmptyMessage(1);
            }
        } else {
            aVar.removeMessages(2);
            aVar.sendEmptyMessage(3);
        }
        LogC.v("TrackFocusView", "setTrackResult " + mVar, new Object[0]);
        this.f16903a = mVar;
        postInvalidate();
    }

    @JacocoForceIgnore
    public C2793a getDrawable() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        m mVar = this.f16903a;
        if (this.b || mVar == null) {
            return;
        }
        canvas.save();
        if (mVar.e != null) {
            int[] iArr = this.f16903a.e;
            if (iArr != null && iArr.length >= 9) {
                int i10 = iArr[0];
                int i11 = iArr[1];
                int i12 = iArr[2];
                int i13 = iArr[3];
                Rect rect = this.f16904c;
                rect.set(i10, i11, i12, i13);
                C2795c c2795c = this.f16905f;
                int i14 = iArr[4];
                int i15 = iArr[5];
                int i16 = iArr[6];
                int i17 = iArr[7];
                byte[] bArr = new byte[16];
                for (int i18 = 0; i18 < 16; i18++) {
                    bArr[i18] = (byte) ((i17 >> i18) & 1);
                }
                c2795c.getClass();
                int iB = (int) C2795c.b(i16);
                C2795c.a aVar = c2795c.f22950i;
                aVar.f22956a = bArr;
                aVar.b = i14;
                aVar.f22957c = i15;
                aVar.d = iB;
                RectF rectF = c2795c.d;
                RectF rectF2 = c2795c.e;
                rectF.set(rectF2);
                rectF2.set(rect);
                boolean z4 = Math.abs(rectF2.left - rectF.left) <= 120.0f && Math.abs(rectF2.top - rectF.top) <= 120.0f;
                LogC.v("TrackSaliencyDrawable", O.b("setSaliencyInfo: stable: ", z4), new Object[0]);
                if (!z4 && !c2795c.f22955n) {
                    c2795c.f22955n = true;
                }
                this.f16905f.draw(canvas);
            }
        } else {
            C2793a c2793a = this.e;
            if (mVar.f20684c == 1) {
                w wVar = c2793a.b;
                int i19 = c2793a.f22608a;
                wVar.f(i19);
                wVar.j(i19);
            } else {
                w wVar2 = c2793a.b;
                wVar2.f(-1);
                wVar2.j(-1);
            }
            w wVar3 = c2793a.b;
            Rect rect2 = mVar.f20683a;
            wVar3.r(rect2.centerX(), rect2.centerY(), rect2.width() / 2.0f, rect2.height() / 2.0f, C3294f.b(18.0f), C3294f.b(18.0f), C3294f.b(2.0f), C3294f.b(8.0f));
            c2793a.b.h();
            this.e.draw(canvas);
        }
        canvas.restore();
        C2197a c2197a = this.f16906g;
        if (c2197a != null) {
            c2197a.a(mVar);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        this.f16905f.f22948g.set(0.0f, 0.0f, i10, i11);
    }

    public void setCameraTrackInfo(C2197a c2197a) {
        this.f16906g = c2197a;
    }

    public void setSkipDraw(boolean z4) {
        this.b = z4;
        a();
        Log.d("TrackFocusView", "setSkipDraw " + z4, new Object[0]);
    }

    public void setTrackResult(m mVar) {
        m mVar2;
        if (this.b || (mVar2 = this.f16903a) == null || !mVar2.a() || (mVar != null && mVar.a())) {
            ValueAnimator valueAnimator = this.d;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.d.cancel();
            }
            b(mVar);
            setAlpha(1.0f);
            return;
        }
        ValueAnimator valueAnimator2 = this.d;
        if (valueAnimator2 == null || !valueAnimator2.isRunning()) {
            b bVar = new b(mVar);
            if (this.d == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.d = valueAnimator3;
                valueAnimator3.setFloatValues(getAlpha(), 0.0f);
                valueAnimator3.setDuration(300L);
                valueAnimator3.setInterpolator(new g());
                valueAnimator3.addUpdateListener(new C2794b(this, 0));
            }
            this.d.removeAllListeners();
            this.d.addListener(bVar);
            this.d.start();
        }
    }

    @Override // android.view.View
    @JacocoIgnore(ignore = false, key = "isSupportOCR", type = 0)
    public void setVisibility(int i10) {
        if (o.S() && getVisibility() != i10) {
            if (i10 == 0) {
                a.c.f9023t.a();
            } else {
                a.c.f9023t.b(true);
            }
        }
        super.setVisibility(i10);
    }
}

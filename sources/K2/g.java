package K2;

import A.C0627t1;
import A3.U;
import V3.InterfaceC1064d;
import We.s;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.RectEvaluator;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import b0.C1327v;
import com.android.camera.fragment.watermark.wmSettingV2.imageCrop.WmFragmentSignatureCrop;
import com.android.camera.log.Log;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.mode.doc.ui.widgets.DocTransitionView;
import f0.o0;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g implements lf.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4220a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f4221c;

    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        this.f4220a = i10;
        this.b = obj;
        this.f4221c = obj2;
    }

    @Override // lf.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f4221c;
        Object obj3 = this.b;
        switch (this.f4220a) {
            case 0:
                Log.e("WmFragmentSignatureCrop", "Error in audit process: ", (Throwable) obj);
                ((WmFragmentSignatureCrop) obj3).Ma((Uri) obj2);
                return s.f9920a;
            case 1:
                return C1327v.k((C1327v) obj3, (List) obj2, (o0) obj);
            default:
                Rect endRect = (Rect) obj;
                int i10 = DocTransitionView.f18523k;
                kotlin.jvm.internal.l.f(endRect, "endRect");
                final DocTransitionView docTransitionView = (DocTransitionView) obj3;
                docTransitionView.getClass();
                final DocTransitionView.a aVar = (DocTransitionView.a) obj2;
                Za.b bVar = aVar.f18528a;
                Rect rect = (Rect) InterfaceC1064d.impl().map(new U(5)).orElse(new Rect());
                if (endRect.width() > endRect.height()) {
                    int iWidth = ((int) (((endRect.width() * rect.height()) / endRect.height()) - rect.width())) / 2;
                    rect.left -= iWidth;
                    rect.right += iWidth;
                } else {
                    int iHeight = ((int) (((endRect.height() * rect.width()) / endRect.width()) - rect.height())) / 2;
                    rect.top -= iHeight;
                    rect.bottom += iHeight;
                }
                Log.d("DocTransitionView", "animOut: startRect=" + endRect + ", endRect=" + rect, new Object[0]);
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new RectEvaluator(new Rect()), endRect, rect);
                valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: db.b
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator anim) {
                        int i11 = DocTransitionView.f18523k;
                        l.f(anim, "anim");
                        Object animatedValue = anim.getAnimatedValue();
                        l.d(animatedValue, "null cannot be cast to non-null type android.graphics.Rect");
                        Rect rect2 = (Rect) animatedValue;
                        DocTransitionView docTransitionView2 = docTransitionView;
                        Matrix matrix = docTransitionView2.d;
                        float[] fArr = aVar.d;
                        RectF rectF = new RectF(rect2);
                        float f10 = rectF.left;
                        float f11 = rectF.top;
                        float f12 = rectF.right;
                        float f13 = rectF.bottom;
                        matrix.setPolyToPoly(fArr, 0, new float[]{f10, f11, f12, f11, f12, f13, f10, f13}, 0, 4);
                        float animatedFraction = anim.getAnimatedFraction();
                        float fFloatValue = ((Float) InterfaceC1064d.impl().map(new C0627t1(10)).orElse(Float.valueOf(0.0f))).floatValue();
                        float fWidth = rect2.width();
                        float fHeight = rect2.height();
                        float fMin = fFloatValue > 0.0f ? fFloatValue * animatedFraction : (float) ((Math.min(fWidth, fHeight) / ((double) 2.0f)) * ((double) animatedFraction));
                        Path path = docTransitionView2.e;
                        path.reset();
                        float fAbs = (float) (Math.abs(fWidth - fHeight) / ((double) 2.0f));
                        if (fWidth > fHeight) {
                            float f14 = fAbs * animatedFraction;
                            path.addRoundRect(rect2.left + f14, rect2.top, rect2.right - f14, rect2.bottom, fMin, fMin, Path.Direction.CW);
                        } else {
                            float f15 = fAbs * animatedFraction;
                            path.addRoundRect(rect2.left, rect2.top + f15, rect2.right, rect2.bottom - f15, fMin, fMin, Path.Direction.CW);
                        }
                        docTransitionView2.invalidate();
                    }
                });
                valueAnimatorOfObject.setInterpolator(new FastOutSlowInInterpolator());
                ObjectAnimator objectAnimatorOfArgb = ObjectAnimator.ofArgb(docTransitionView, TtmlNode.ATTR_TTS_BACKGROUND_COLOR, 1912602624, 0);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.addListener(new com.xiaomi.camera.mode.doc.ui.widgets.b(docTransitionView, aVar));
                animatorSet.playTogether(valueAnimatorOfObject, objectAnimatorOfArgb);
                animatorSet.setStartDelay(DocTransitionView.f18521i);
                animatorSet.setDuration(DocTransitionView.f18522j);
                animatorSet.start();
                docTransitionView.f18526f = animatorSet;
                return s.f9920a;
        }
    }
}

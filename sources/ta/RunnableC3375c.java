package ta;

import A.C0535a3;
import android.animation.ValueAnimator;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.media.MediaMuxer;
import android.util.Pair;
import com.android.camera.log.Log;
import com.xiaomi.camera.features.ocr.ui.fragments.FragmentOCRContent;
import com.xiaomi.camera.features.ocr.ui.widgets.OCRTransitionView;
import java.io.FileDescriptor;
import tv.danmaku.ijk.media.player.IMediaPlayer;
import vb.k;

/* JADX INFO: renamed from: ta.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class RunnableC3375c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28532a;
    public final /* synthetic */ Object b;

    public /* synthetic */ RunnableC3375c(Object obj, int i10) {
        this.f28532a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MediaMuxer mediaMuxer;
        switch (this.f28532a) {
            case 0:
                FragmentOCRContent fragmentOCRContent = (FragmentOCRContent) this.b;
                final OCRTransitionView oCRTransitionView = fragmentOCRContent.e;
                Rect rect = new Rect(fragmentOCRContent.f18383k.getLeft(), fragmentOCRContent.f18383k.getTop(), fragmentOCRContent.f18383k.getRight(), fragmentOCRContent.f18383k.getBottom());
                ValueAnimator valueAnimator = oCRTransitionView.f18435i;
                if ((valueAnimator == null || !valueAnimator.isStarted()) && oCRTransitionView.f18434h != null) {
                    PointF pointFR = C0535a3.r(rect.left, rect.top, rect.right, rect.bottom);
                    int width = oCRTransitionView.f18434h.getWidth();
                    int height = oCRTransitionView.f18434h.getHeight();
                    float fA = oCRTransitionView.a(rect);
                    Log.d("OCRTransitionView", "adjustBound: newBound=" + rect + ", endPos=" + pointFR + ", scaleBmpRatio=" + fA, new Object[0]);
                    Matrix matrix = oCRTransitionView.d;
                    matrix.reset();
                    matrix.postTranslate(((float) (-width)) / 2.0f, ((float) (-height)) / 2.0f);
                    matrix.postScale(fA, fA);
                    matrix.postTranslate(pointFR.x, pointFR.y);
                    int alpha = oCRTransitionView.f18431c.getAlpha();
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, alpha);
                    oCRTransitionView.f18435i = valueAnimatorOfInt;
                    valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: va.c
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                            int i10 = OCRTransitionView.f18429k;
                            OCRTransitionView oCRTransitionView2 = oCRTransitionView;
                            oCRTransitionView2.getClass();
                            oCRTransitionView2.f18431c.setAlpha(((Integer) valueAnimator2.getAnimatedValue()).intValue());
                            oCRTransitionView2.invalidate();
                        }
                    });
                    oCRTransitionView.f18435i.addListener(new com.xiaomi.camera.features.ocr.ui.widgets.b(oCRTransitionView, fragmentOCRContent, width, fA, height, pointFR, alpha));
                    oCRTransitionView.f18435i.setDuration(330L);
                    oCRTransitionView.f18435i.start();
                    return;
                }
                return;
            default:
                k kVar = (k) this.b;
                if (kVar.f29309z == null || kVar.f29293j) {
                    kVar.r(0L, 0L, null);
                    kVar.f29253c.post(new N9.b(kVar, IMediaPlayer.MEDIA_INFO_NOT_SEEKABLE, 2));
                    return;
                }
                kVar.f29265B = false;
                kVar.s();
                kVar.i(0L, null);
                String str = kVar.f29289f;
                if (kVar.f29264A == null) {
                    try {
                        if (kVar.f29309z != null) {
                            Log.d(str, "prepareNext()  mNextOutputFile = " + kVar.f29309z, new Object[0]);
                            kVar.f29264A = new MediaMuxer(kVar.f29309z.getPath(), kVar.e.f29348l);
                        } else {
                            Log.d(str, "prepareNext()  mNextOutputFileDescriptor = null", new Object[0]);
                            kVar.f29264A = new MediaMuxer((FileDescriptor) null, kVar.e.f29348l);
                        }
                        int i10 = kVar.e.f29353q;
                        if (i10 != -1) {
                            kVar.f29264A.setOrientationHint(i10);
                        }
                        Pair<Float, Float> pair = kVar.e.f29350n;
                        if (pair != null) {
                            kVar.f29264A.setLocation(((Float) pair.first).floatValue(), ((Float) kVar.e.f29350n.second).floatValue());
                        }
                        kVar.f29301r = kVar.f29264A.addTrack(kVar.f29299p);
                        kVar.f29302s = kVar.f29264A.addTrack(kVar.f29300q);
                    } catch (Exception e) {
                        Log.w(str, "MediaMuxer create failed", e);
                        kVar.a(90001);
                    }
                    break;
                }
                Log.d(kVar.f29289f, "startNextMuxer " + kVar.f29264A, new Object[0]);
                synchronized (kVar.f29272I) {
                    if (!kVar.f29293j && (mediaMuxer = kVar.f29264A) == null) {
                        kVar.f29291h = mediaMuxer;
                        kVar.f29264A = null;
                        kVar.f29297n = kVar.f29301r;
                        kVar.f29298o = kVar.f29302s;
                        if (mediaMuxer != null) {
                            try {
                                mediaMuxer.start();
                                kVar.f29292i = true;
                                kVar.f29265B = true;
                                kVar.f29293j = true;
                                Log.d(kVar.f29289f, "startNextMuxer starteD", new Object[0]);
                                kVar.o();
                                kVar.f29253c.post(new N9.b(kVar, 803, 2));
                            } catch (IllegalStateException e2) {
                                Log.w(kVar.f29289f, "MediaMuxer start failed", e2);
                                kVar.a(90002);
                            }
                            break;
                        }
                        return;
                    }
                    return;
                }
        }
    }
}

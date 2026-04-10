package d7;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import com.github.chrisbanes.photoview.PhotoView;
import d7.j;
import d7.j.d;

/* JADX INFO: renamed from: d7.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2220b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21469a = -1;
    public int b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScaleGestureDetector f21470c;
    public VelocityTracker d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f21471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f21472g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f21473h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f21474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final j.a f21475j;

    public C2220b(Context context, j.a aVar) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f21474i = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f21473h = viewConfiguration.getScaledTouchSlop();
        this.f21475j = aVar;
        this.f21470c = new ScaleGestureDetector(context, new ScaleGestureDetectorOnScaleGestureListenerC2219a(this));
    }

    public final void a(MotionEvent motionEvent) {
        float x2;
        float y10;
        float x6;
        float y11;
        RectF rectF;
        int iRound;
        int i10;
        int iRound2;
        int i11;
        float x10;
        float y12;
        int i12;
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            j.a aVar = this.f21475j;
            if (action == 1) {
                this.f21469a = -1;
                if (this.e && this.d != null) {
                    try {
                        x6 = motionEvent.getX(this.b);
                    } catch (Exception unused) {
                        x6 = motionEvent.getX();
                    }
                    this.f21471f = x6;
                    try {
                        y11 = motionEvent.getY(this.b);
                    } catch (Exception unused2) {
                        y11 = motionEvent.getY();
                    }
                    this.f21472g = y11;
                    this.d.addMovement(motionEvent);
                    this.d.computeCurrentVelocity(1000);
                    float xVelocity = this.d.getXVelocity();
                    float yVelocity = this.d.getYVelocity();
                    if (Math.max(Math.abs(xVelocity), Math.abs(yVelocity)) >= this.f21474i) {
                        j jVar = j.this;
                        j.d dVar = jVar.new d(jVar.f21480h.getContext());
                        jVar.f21490r = dVar;
                        PhotoView photoView = jVar.f21480h;
                        int width = (photoView.getWidth() - photoView.getPaddingLeft()) - photoView.getPaddingRight();
                        int height = (photoView.getHeight() - photoView.getPaddingTop()) - photoView.getPaddingBottom();
                        int i13 = (int) (-xVelocity);
                        int i14 = (int) (-yVelocity);
                        jVar.b();
                        Matrix matrixC = jVar.c();
                        if (jVar.f21480h.getDrawable() != null) {
                            rectF = jVar.f21486n;
                            rectF.set(0.0f, 0.0f, r12.getIntrinsicWidth(), r12.getIntrinsicHeight());
                            matrixC.mapRect(rectF);
                        } else {
                            rectF = null;
                        }
                        if (rectF != null) {
                            int iRound3 = Math.round(-rectF.left);
                            float f10 = width;
                            if (f10 < rectF.width()) {
                                iRound = Math.round(rectF.width() - f10);
                                i10 = 0;
                            } else {
                                iRound = iRound3;
                                i10 = iRound;
                            }
                            int iRound4 = Math.round(-rectF.top);
                            float f11 = height;
                            if (f11 < rectF.height()) {
                                iRound2 = Math.round(rectF.height() - f11);
                                i11 = 0;
                            } else {
                                iRound2 = iRound4;
                                i11 = iRound2;
                            }
                            dVar.b = iRound3;
                            dVar.f21502c = iRound4;
                            if (iRound3 != iRound || iRound4 != iRound2) {
                                dVar.f21501a.fling(iRound3, iRound4, i13, i14, i10, iRound, i11, iRound2, 0, 0);
                            }
                        }
                        photoView.post(jVar.f21490r);
                    }
                }
                VelocityTracker velocityTracker = this.d;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.d = null;
                }
            } else if (action == 2) {
                try {
                    x10 = motionEvent.getX(this.b);
                } catch (Exception unused3) {
                    x10 = motionEvent.getX();
                }
                try {
                    y12 = motionEvent.getY(this.b);
                } catch (Exception unused4) {
                    y12 = motionEvent.getY();
                }
                float f12 = x10 - this.f21471f;
                float f13 = y12 - this.f21472g;
                if (!this.e) {
                    this.e = Math.sqrt((double) ((f13 * f13) + (f12 * f12))) >= ((double) this.f21473h);
                }
                if (this.e) {
                    j jVar2 = j.this;
                    if (!jVar2.f21482j.f21470c.isInProgress()) {
                        jVar2.f21485m.postTranslate(f12, f13);
                        jVar2.a();
                        ViewParent parent = jVar2.f21480h.getParent();
                        if (jVar2.f21478f && !jVar2.f21482j.f21470c.isInProgress() && !jVar2.f21479g) {
                            int i15 = jVar2.f21491s;
                            if ((i15 == 2 || ((i15 == 0 && f12 >= 1.0f) || ((i15 == 1 && f12 <= -1.0f) || (((i12 = jVar2.f21492t) == 0 && f13 >= 1.0f) || (i12 == 1 && f13 <= -1.0f))))) && parent != null) {
                                parent.requestDisallowInterceptTouchEvent(false);
                            }
                        } else if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    this.f21471f = x10;
                    this.f21472g = y12;
                    VelocityTracker velocityTracker2 = this.d;
                    if (velocityTracker2 != null) {
                        velocityTracker2.addMovement(motionEvent);
                    }
                }
            } else if (action == 3) {
                this.f21469a = -1;
                VelocityTracker velocityTracker3 = this.d;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.d = null;
                }
            } else if (action == 6) {
                int action2 = (motionEvent.getAction() & 65280) >> 8;
                if (motionEvent.getPointerId(action2) == this.f21469a) {
                    int i16 = action2 != 0 ? 0 : 1;
                    this.f21469a = motionEvent.getPointerId(i16);
                    this.f21471f = motionEvent.getX(i16);
                    this.f21472g = motionEvent.getY(i16);
                }
            }
        } else {
            this.f21469a = motionEvent.getPointerId(0);
            VelocityTracker velocityTrackerObtain = VelocityTracker.obtain();
            this.d = velocityTrackerObtain;
            if (velocityTrackerObtain != null) {
                velocityTrackerObtain.addMovement(motionEvent);
            }
            try {
                x2 = motionEvent.getX(this.b);
            } catch (Exception unused5) {
                x2 = motionEvent.getX();
            }
            this.f21471f = x2;
            try {
                y10 = motionEvent.getY(this.b);
            } catch (Exception unused6) {
                y10 = motionEvent.getY();
            }
            this.f21472g = y10;
            this.e = false;
        }
        int i17 = this.f21469a;
        this.b = motionEvent.findPointerIndex(i17 != -1 ? i17 : 0);
    }
}

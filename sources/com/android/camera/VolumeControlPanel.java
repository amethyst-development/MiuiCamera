package com.android.camera;

import A.E3;
import A.N0;
import Ib.g;
import Ib.i;
import S3.g;
import V3.InterfaceC1093s;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import b0.C1298g;
import com.android.camera.data.data.j;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import e0.q;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public class VolumeControlPanel extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f12740a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f12741c;
    public Paint d;
    public float e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f12742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f12744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12745i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f12746j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f12747k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f12748l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f12749m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f12750n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f12751o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Path f12752p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final RectF f12753q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f12754r;

    public interface a {
        void putVolumeControlValue(float f10);

        void removePostDelayedTime();

        void setPostDelayedTime();

        void setSilenceUpSwitchTarget(boolean z4);
    }

    public VolumeControlPanel(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12752p = new Path();
        this.f12753q = new RectF();
    }

    public final void a(float f10) {
        if (this.f12741c) {
            this.f12746j = f10 * this.e;
        } else {
            this.f12743g = this.f12750n - (f10 * this.e);
        }
        float f11 = this.f12740a;
        if (f11 == 0.0f) {
            j.s0(false);
            this.f12751o.setSilenceUpSwitchTarget(true);
        } else if (f11 > 0.0f) {
            j.s0(true);
            this.f12751o.setSilenceUpSwitchTarget(false);
        }
        invalidate();
    }

    public final void b(Context context) {
        setClipToOutline(true);
        q qVarF = Z.a.f();
        this.f12740a = j.l(qVarF.B(qVarF.f21573r));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, E3.VolumeControl);
        this.b = typedArrayObtainStyledAttributes.getBoolean(3, true);
        this.f12742f = typedArrayObtainStyledAttributes.getColor(0, -1);
        if (this.f12741c) {
            this.f12743g = getResources().getDimensionPixelSize(R.dimen.dt5);
            this.f12744h = getResources().getDimensionPixelSize(R.dimen.dmq);
            this.f12745i = getResources().getDimensionPixelSize(R.dimen.dt5);
            float dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dmw);
            this.f12749m = dimensionPixelSize;
            float f10 = dimensionPixelSize / 100.0f;
            this.e = f10;
            this.f12746j = f10 * 50.0f;
        } else {
            float dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dt6);
            this.f12750n = dimensionPixelSize2;
            this.f12744h = dimensionPixelSize2;
            this.f12745i = getResources().getDimensionPixelSize(R.dimen.dt5);
            this.f12746j = getResources().getDimensionPixelSize(R.dimen.dt7);
            float f11 = this.f12750n;
            float f12 = f11 / 100.0f;
            this.e = f12;
            this.f12743g = f11 - (f12 * 50.0f);
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.d = paint;
        paint.setAntiAlias(this.b);
        this.d.setColor(this.f12742f);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int iSave = canvas.save();
        Path path = this.f12752p;
        path.reset();
        RectF rectF = this.f12753q;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        float f10 = this.f12754r;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CCW);
        path.close();
        canvas.clipPath(path);
        canvas.drawRect(this.f12745i, this.f12743g, this.f12746j, this.f12744h, this.d);
        canvas.restoreToCount(iSave);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x2 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            LogU.i("VolumeControlPanel", "onTouchEvent:ACTION_DOWN");
            this.f12748l = y10;
            this.f12747k = x2;
            this.f12751o.removePostDelayedTime();
            G4.a.e("attr_audio_map", "adjusted", "slide", "none");
            return true;
        }
        if (action == 1) {
            i iVar = new i();
            iVar.f3746a = "M_proVideo_";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(1, "attr_pro_mode_adjust_volume_control_click");
            iVar.c(Float.valueOf(this.f12740a), "attr_pro_mode_adjust_volume_control_value");
            iVar.d();
            this.f12751o.setPostDelayedTime();
        } else if (action == 2) {
            if (this.f12741c) {
                float f10 = this.f12747k - x2;
                this.f12747k = x2;
                if (this.f12746j - f10 <= this.f12745i && j.q()) {
                    j.s0(false);
                    this.f12751o.setSilenceUpSwitchTarget(true);
                } else if (this.f12746j - f10 > this.f12745i && !j.q()) {
                    j.s0(true);
                    this.f12751o.setSilenceUpSwitchTarget(false);
                }
                setValue(f10);
            } else {
                float f11 = y10 - this.f12748l;
                this.f12748l = y10;
                if (this.f12743g + f11 >= this.f12744h && j.q()) {
                    j.s0(false);
                    this.f12751o.setSilenceUpSwitchTarget(true);
                } else if (this.f12743g + f11 < this.f12744h && !j.q()) {
                    j.s0(true);
                    this.f12751o.setSilenceUpSwitchTarget(false);
                }
                setValue(f11);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setIsHorizontal(boolean z4) {
        this.f12741c = z4;
    }

    public void setOnVolumeControlListener(a aVar) {
        Log.d("VolumeControlPanel", "setOnVolumeListener()", new Object[0]);
        this.f12751o = aVar;
    }

    public void setRoundRadius(float f10) {
        this.f12754r = f10;
    }

    @JacocoForceIgnore
    public void setValue(float f10) {
        if (this.f12741c) {
            float f11 = this.f12746j - f10;
            this.f12746j = f11;
            float f12 = this.f12749m;
            if (f11 > f12) {
                this.f12746j = f12;
            } else if (f11 <= 0.0f) {
                this.f12746j = 0.0f;
            }
            float f13 = this.f12746j / this.e;
            this.f12740a = f13 > 0.1f ? f13 : 0.0f;
        } else {
            float f14 = this.f12743g + f10;
            this.f12743g = f14;
            float f15 = this.f12750n;
            if (f14 > f15) {
                this.f12743g = f15;
            } else if (f14 <= 0.0f) {
                this.f12743g = 0.0f;
            }
            float f16 = (f15 - this.f12743g) / this.e;
            this.f12740a = f16 > 0.1f ? f16 : 0.0f;
        }
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        if (iB == 180 || iB == 164) {
            ((C1298g) Z.a.a().v(C1298g.class)).setComponentValue(iB, String.valueOf(this.f12740a - 50.0f));
            g.a.f8386a.d(InterfaceC1093s.class).ifPresent(new N0(this, 1));
            this.f12751o.putVolumeControlValue(this.f12740a);
        }
        invalidate();
    }
}

package com.faceunity.core.weight;

import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001eB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001c\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, d2 = {"Lcom/faceunity/core/weight/ScaleGLTextureView;", "Lcom/faceunity/core/weight/GLTextureView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/faceunity/core/weight/ScaleGLTextureView$OnTouchListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "LWe/s;", "setOnTouchListener", "(Lcom/faceunity/core/weight/ScaleGLTextureView$OnTouchListener;)V", "Landroid/view/MotionEvent;", "event", "", "onTouchEvent", "(Landroid/view/MotionEvent;)Z", "mPointFlag", "Z", "Landroid/graphics/PointF;", "mPointF", "Landroid/graphics/PointF;", "", "mDistance", "F", "mOnTouchListener", "Lcom/faceunity/core/weight/ScaleGLTextureView$OnTouchListener;", "OnTouchListener", "lib_core_release"}, k = 1, mv = {1, 4, 2})
public final class ScaleGLTextureView extends GLTextureView {
    private float mDistance;
    private OnTouchListener mOnTouchListener;
    private final PointF mPointF;
    private boolean mPointFlag;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/faceunity/core/weight/ScaleGLTextureView$OnTouchListener;", "", "", "scale", "LWe/s;", "onScale", "(F)V", "deltaX", "deltaY", "onMove", "(FF)V", "lib_core_release"}, k = 1, mv = {1, 4, 2})
    public interface OnTouchListener {
        void onMove(float deltaX, float deltaY);

        void onScale(float scale);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ScaleGLTextureView(Context context) {
        this(context, null, 0, 6, null);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        l.f(event, "event");
        if (event.getAction() == 0) {
            this.mPointFlag = true;
            this.mPointF.x = event.getX();
            this.mPointF.y = event.getY();
        } else if (event.getAction() == 261) {
            this.mPointFlag = false;
            this.mDistance = (float) Math.sqrt(Math.pow(event.getY(0) - event.getY(1), 2.0d) + Math.pow(event.getX(0) - event.getX(1), 2.0d));
        } else if (event.getAction() == 2) {
            if (this.mPointFlag && event.getPointerCount() == 1) {
                float x2 = event.getX();
                float y10 = event.getY();
                PointF pointF = this.mPointF;
                float f10 = x2 - pointF.x;
                float f11 = y10 - pointF.y;
                pointF.x = x2;
                pointF.y = y10;
                OnTouchListener onTouchListener = this.mOnTouchListener;
                if (onTouchListener != null) {
                    onTouchListener.onMove(f10 / getWidth(), f11 / getHeight());
                }
            } else if (!this.mPointFlag && event.getPointerCount() == 2) {
                float fSqrt = (float) Math.sqrt(Math.pow(event.getY(0) - event.getY(1), 2.0d) + Math.pow(event.getX(0) - event.getX(1), 2.0d));
                float f12 = fSqrt / this.mDistance;
                this.mDistance = fSqrt;
                OnTouchListener onTouchListener2 = this.mOnTouchListener;
                if (onTouchListener2 != null) {
                    onTouchListener2.onScale(f12 - 1);
                }
            }
        }
        return true;
    }

    public final void setOnTouchListener(OnTouchListener listener) {
        l.f(listener, "listener");
        this.mOnTouchListener = listener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ScaleGLTextureView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x000a: CONSTRUCTOR 
      (r1v0 android.content.Context)
      (wrap:android.util.AttributeSet:?: TERNARY null = ((wrap:int:0x0000: ARITH (r4v0 int) & (2 int) A[WRAPPED]) != (0 int)) ? (null android.util.AttributeSet) : (r2v0 android.util.AttributeSet))
      (wrap:int:?: TERNARY null = ((wrap:int:0x0005: ARITH (r4v0 int) & (4 int) A[WRAPPED]) != (0 int)) ? (0 int) : (r3v0 int))
     A[MD:(android.content.Context, android.util.AttributeSet, int):void (m)] (LINE:3) call: com.faceunity.core.weight.ScaleGLTextureView.<init>(android.content.Context, android.util.AttributeSet, int):void type: THIS */
    public /* synthetic */ ScaleGLTextureView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleGLTextureView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        l.f(context, "context");
        this.mPointFlag = true;
        this.mPointF = new PointF();
    }
}

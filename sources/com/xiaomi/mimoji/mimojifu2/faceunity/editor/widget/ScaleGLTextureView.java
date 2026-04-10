package com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget;

import Ed.b;
import android.content.Context;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.faceunity.core.avatar.avatar.TransForm;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.weight.GLTextureView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import fe.C2591b;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0018B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011J\u0010\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/xiaomi/mimoji/mimojifu2/faceunity/editor/widget/ScaleGLTextureView;", "Lcom/faceunity/core/weight/GLTextureView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mPointFlag", "", "mPointF", "Landroid/graphics/PointF;", "mDistance", "", "mOnTouchListener", "Lcom/xiaomi/mimoji/mimojifu2/faceunity/editor/widget/ScaleGLTextureView$OnTouchListener;", "setOnTouchListener", "", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "onTouchEvent", "event", "Landroid/view/MotionEvent;", "OnTouchListener", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ScaleGLTextureView extends GLTextureView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f19513a;
    public final PointF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f19514c;

    public interface a {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaleGLTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        l.f(context, "context");
        l.f(context, "context");
        this.f19513a = true;
        this.b = new PointF();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        l.f(event, "event");
        int action = event.getAction();
        PointF pointF = this.b;
        if (action == 0) {
            this.f19513a = true;
            pointF.x = event.getX();
            pointF.y = event.getY();
        } else if (event.getAction() == 261) {
            this.f19513a = false;
            Math.sqrt(Math.pow(event.getY(0) - event.getY(1), 2.0d) + Math.pow(event.getX(0) - event.getX(1), 2.0d));
        } else if (event.getAction() == 2) {
            if (this.f19513a && event.getPointerCount() == 1) {
                float x2 = event.getX();
                float y10 = event.getY();
                float f10 = x2 - pointF.x;
                pointF.x = x2;
                pointF.y = y10;
                a aVar = this.f19514c;
                if (aVar != null) {
                    float width = f10 / getWidth();
                    getHeight();
                    ce.l lVar = ((C2591b) aVar).f22150a.f19526a;
                    if (lVar.f11800c == null) {
                        l.n("mDataAnalyzeHelper");
                        throw null;
                    }
                    Scene scene = lVar.f11809n;
                    if (scene == null) {
                        l.n("mPreviewScene");
                        throw null;
                    }
                    Avatar avatarB = b.b(scene);
                    if (avatarB != null && width != 0.0f) {
                        TransForm.setRotDelta$default(avatarB.transForm, width, false, 2, null);
                    }
                }
            } else if (!this.f19513a && event.getPointerCount() == 2) {
                Math.sqrt(Math.pow(event.getY(0) - event.getY(1), 2.0d) + Math.pow(event.getX(0) - event.getX(1), 2.0d));
            }
        }
        return true;
    }

    public final void setOnTouchListener(a listener) {
        l.f(listener, "listener");
        this.f19514c = listener;
    }
}

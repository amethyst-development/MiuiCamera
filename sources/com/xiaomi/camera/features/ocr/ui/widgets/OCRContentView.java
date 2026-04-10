package com.xiaomi.camera.features.ocr.ui.widgets;

import A.C0535a3;
import Yb.e;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.core.content.res.ResourcesCompat;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import com.xiaomi.camera.features.ocr.ui.utils.OCRContentAccessHelper;
import com.xiaomi.ocr.sdk_ocr.OCRData;
import java.util.ArrayList;
import java.util.Collections;
import miuix.smartaction.SmartAction;
import pa.C3150a;
import pa.C3151b;
import pa.C3152c;
import ra.C3233a;
import ua.C3413a;
import ua.c;

/* JADX INFO: loaded from: classes5.dex */
public class OCRContentView extends View implements SmartAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18399a;
    public final C3233a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OCRContentAccessHelper f18400c;
    public final C3413a d;
    public final Paint e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f18401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RectF f18402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f18403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final PointF f18404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Drawable f18405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Drawable f18406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final float f18407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f18408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AnimatorSet f18409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f18410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f18411p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f18412q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f18413r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f18414s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f18415t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public C3233a.c f18416u;

    public interface a {
        void x0(String str);
    }

    public OCRContentView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        int color = getResources().getColor(C3150a.ocr_content_highlight_color, null);
        this.f18399a = color;
        float dimensionPixelSize = getResources().getDimensionPixelSize(C3151b.ocr_selector_width);
        this.f18407l = dimensionPixelSize;
        float dimensionPixelSize2 = getResources().getDimensionPixelSize(C3151b.ocr_selector_height);
        this.f18408m = dimensionPixelSize2;
        C3233a c3233a = new C3233a(dimensionPixelSize, dimensionPixelSize2);
        this.b = c3233a;
        this.f18400c = new OCRContentAccessHelper(this, c3233a);
        this.d = new C3413a(this, this);
        Paint paint = new Paint(1);
        this.e = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(color);
        this.f18401f = new Path();
        this.f18402g = new RectF();
        this.f18403h = new RectF();
        this.f18404i = new PointF();
        Drawable drawable = ResourcesCompat.getDrawable(getResources(), C3152c.ic_ocr_selector_start, null);
        this.f18405j = drawable;
        Drawable drawable2 = ResourcesCompat.getDrawable(getResources(), C3152c.ic_ocr_selector_end, null);
        this.f18406k = drawable2;
        this.f18415t = true;
        this.f18416u = C3233a.c.f27900a;
        if (drawable != null) {
            drawable.setBounds(new Rect(0, 0, (int) dimensionPixelSize, (int) dimensionPixelSize2));
        }
        if (drawable2 != null) {
            drawable2.setBounds(new Rect(0, 0, (int) dimensionPixelSize, (int) dimensionPixelSize2));
        }
    }

    private String getSelectedText() {
        return this.b.b();
    }

    public final void a() {
        C3233a c3233a = this.b;
        if (c3233a.d()) {
            C3233a.b bVar = c3233a.f27890c;
            bVar.f27899a = -1;
            bVar.b = -1;
            C3233a.b bVar2 = c3233a.d;
            bVar2.f27899a = -1;
            bVar2.b = -1;
            c3233a.j();
            a aVar = this.f18410o;
            if (aVar != null) {
                aVar.x0("");
            }
            ActionMode actionMode = this.d.f28778i;
            if (actionMode != null) {
                actionMode.finish();
                Log.d("OCRContextMenu", "hide: context menu dismissed", new Object[0]);
            }
            invalidate();
        }
    }

    public final void b(Canvas canvas, boolean z4) {
        C3233a.e eVar;
        Drawable drawable;
        C3233a c3233a = this.b;
        if (z4) {
            eVar = c3233a.f27895j;
            drawable = this.f18405j;
        } else {
            eVar = c3233a.f27896k;
            drawable = this.f18406k;
        }
        if (eVar == null || drawable == null) {
            return;
        }
        float[] fArr = eVar.f27904a;
        float f10 = fArr[2];
        float f11 = fArr[3];
        canvas.save();
        canvas.translate(f10, f11);
        canvas.rotate(eVar.b);
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void c() {
        C3233a c3233a = this.b;
        if (c3233a.e()) {
            return;
        }
        ActionMode actionMode = this.d.f28778i;
        if (actionMode != null) {
            actionMode.finish();
            Log.d("OCRContextMenu", "hide: context menu dismissed", new Object[0]);
        }
        c3233a.h();
        a aVar = this.f18410o;
        if (aVar != null) {
            aVar.x0(getSelectedText());
        }
        invalidate();
        d();
        c.a("ocr_selectall_click");
    }

    @Override // miuix.smartaction.SmartAction
    @JacocoForceIgnore
    public final void clearState() {
    }

    public final void d() {
        C3413a c3413a = this.d;
        ActionMode actionMode = c3413a.f28778i;
        if (actionMode != null && actionMode != null) {
            actionMode.finish();
            Log.d("OCRContextMenu", "hide: context menu dismissed", new Object[0]);
        }
        C3233a c3233a = this.b;
        float[] fArr = (c3233a.c() && c3233a.d()) ? c3233a.f27889a.get(c3233a.f27890c.f27899a).b : new float[0];
        if (fArr.length > 0) {
            c3413a.f28779j = C0535a3.u(fArr);
            boolean zE = c3233a.e();
            if ((c3413a.f28778i != null) || c3413a.f28779j == null) {
                Log.d("OCRContextMenu", "show: context menu displaying, or content rect is null, return", new Object[0]);
                return;
            }
            c3413a.f28780k = zE;
            c3413a.f28778i = c3413a.b.startActionMode(c3413a.f28773a, 1);
            Log.d("OCRContextMenu", "show: context menu launched", new Object[0]);
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.f18400c.dispatchHoverEvent(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f18400c.dispatchKeyEvent(keyEvent) || super.dispatchKeyEvent(keyEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01dd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        a aVar;
        C3233a.b bVar;
        float x2 = motionEvent.getX();
        float y10 = motionEvent.getY();
        int actionMasked = motionEvent.getActionMasked();
        C3233a.c cVar = C3233a.c.f27901c;
        C3233a.c cVar2 = C3233a.c.b;
        C3233a.c cVar3 = C3233a.c.f27900a;
        PointF pointF = this.f18404i;
        C3233a c3233a = this.b;
        if (actionMasked == 0) {
            if (e.b(this.f18409n)) {
                this.f18409n.end();
            }
            pointF.set(x2, y10);
            this.f18411p = this.f18403h.contains(x2, y10);
            Log.d("OCRContentView", "onActionDown: mIsInWorkspace=" + this.f18411p, new Object[0]);
            ActionMode actionMode = this.d.f28778i;
            if (actionMode != null) {
                actionMode.finish();
                Log.d("OCRContextMenu", "hide: context menu dismissed", new Object[0]);
            }
            if (!this.f18411p) {
                return c3233a.d();
            }
            if (!c3233a.c() || !c3233a.d() || c3233a.f27895j == null || c3233a.f27896k == null) {
                cVar = cVar3;
            } else {
                PointF pointF2 = new PointF(x2, y10);
                float[] fArr = c3233a.f27895j.f27904a;
                float fK = C0535a3.k(C0535a3.r(fArr[0], fArr[1], fArr[4], fArr[5]), pointF2);
                float f10 = c3233a.f27894i;
                if (fK <= f10) {
                    cVar = cVar2;
                } else {
                    float[] fArr2 = c3233a.f27896k.f27904a;
                    if (C0535a3.k(C0535a3.r(fArr2[0], fArr2[1], fArr2[4], fArr2[5]), pointF2) > f10) {
                    }
                }
            }
            this.f18416u = cVar;
            Log.d("OCRContentView", "onActionDown: mDragState=" + this.f18416u, new Object[0]);
            return true;
        }
        if (actionMasked == 1) {
            Log.d("OCRContentView", "onActionUp: enter", new Object[0]);
            if (!this.f18411p) {
                this.f18412q = false;
                this.f18415t = true;
                this.f18416u = cVar3;
                if (this.f18413r) {
                    this.f18413r = false;
                    if (c3233a.d()) {
                        invalidate();
                        d();
                    }
                    Log.d("OCRContentView", "onActionUp: dragging end", new Object[0]);
                } else if (this.f18414s) {
                    z4 = false;
                    aVar = this.f18410o;
                    if (aVar != null && z4) {
                        aVar.x0(getSelectedText());
                    }
                } else {
                    C3233a.f fVarI = c3233a.i(pointF.x, pointF.y);
                    int i10 = fVarI.f27905a;
                    if (i10 < 0) {
                        a();
                    } else {
                        if (fVarI.b) {
                            if (c3233a.c()) {
                                C3233a.d dVar = c3233a.f27889a.get(i10);
                                C3233a.b bVar2 = c3233a.f27890c;
                                bVar2.f27899a = i10;
                                bVar2.b = 0;
                                int size = dVar.f27902a.size() - 1;
                                C3233a.b bVar3 = c3233a.d;
                                bVar3.f27899a = i10;
                                bVar3.b = size;
                                c3233a.j();
                            }
                            invalidate();
                        }
                        if (c3233a.d()) {
                            d();
                        }
                    }
                    Log.d("OCRContentView", "onActionUp: trigger tap", new Object[0]);
                }
                z4 = true;
                aVar = this.f18410o;
                if (aVar != null) {
                    aVar.x0(getSelectedText());
                }
            } else if (!this.f18414s) {
                a();
            }
            this.f18411p = false;
            this.f18414s = false;
        } else if (actionMasked != 2) {
            if (actionMasked != 3) {
                Log.v("OCRContentView", "dispatchTouchEvent: unsupported action " + motionEvent.getActionMasked());
                return false;
            }
            Log.d("OCRContentView", "onActionUp: enter", new Object[0]);
            if (!this.f18411p) {
            }
            this.f18411p = false;
            this.f18414s = false;
        } else if (motionEvent.getPointerCount() == 1) {
            float fAbs = Math.abs(x2 - pointF.x);
            float fAbs2 = Math.abs(y10 - pointF.y);
            LogC.v("OCRContentView", "isValidMovement: deltaX=" + fAbs + ", deltaY=" + fAbs2, new Object[0]);
            if (fAbs > 10.0f || fAbs2 > 10.0f) {
                this.f18414s = true;
                if (this.f18411p) {
                    if (!c3233a.d()) {
                        this.f18412q = true;
                        this.f18415t = false;
                    }
                    boolean z7 = this.f18412q;
                    if (z7 || this.f18416u != cVar3) {
                        C3233a.c cVar4 = this.f18416u;
                        if (c3233a.c()) {
                            ArrayList<C3233a.d> arrayList = c3233a.f27889a;
                            C3233a.b bVar4 = c3233a.d;
                            C3233a.b bVar5 = c3233a.f27890c;
                            if (z7) {
                                int i11 = 0;
                                while (true) {
                                    if (i11 >= arrayList.size()) {
                                        bVar = new C3233a.b();
                                        break;
                                    }
                                    C3233a.d dVar2 = arrayList.get(i11);
                                    if (C0535a3.x(x2, y10, dVar2.b)) {
                                        int i12 = 0;
                                        while (true) {
                                            ArrayList arrayList2 = dVar2.f27902a;
                                            if (i12 >= arrayList2.size()) {
                                                i12 = -1;
                                                break;
                                            }
                                            if (C0535a3.x(x2, y10, ((C3233a.C0393a) arrayList2.get(i12)).f27898a)) {
                                                break;
                                            }
                                            i12++;
                                        }
                                        if (i12 >= 0) {
                                            bVar = new C3233a.b(i11, i12);
                                            break;
                                        }
                                    }
                                    i11++;
                                }
                                if (bVar.f27899a != -1 && bVar.b != -1) {
                                    boolean zD = c3233a.d();
                                    C3233a.b bVar6 = c3233a.e;
                                    if (!zD) {
                                        bVar5.getClass();
                                        int i13 = bVar.f27899a;
                                        int i14 = bVar.b;
                                        bVar5.f27899a = i13;
                                        bVar5.b = i14;
                                        bVar4.getClass();
                                        int i15 = bVar.f27899a;
                                        int i16 = bVar.b;
                                        bVar4.f27899a = i15;
                                        bVar4.b = i16;
                                        bVar6.getClass();
                                        int i17 = bVar.f27899a;
                                        int i18 = bVar.b;
                                        bVar6.f27899a = i17;
                                        bVar6.b = i18;
                                    } else if (bVar.compareTo(bVar6) < 0) {
                                        bVar5.getClass();
                                        int i19 = bVar.f27899a;
                                        int i20 = bVar.b;
                                        bVar5.f27899a = i19;
                                        bVar5.b = i20;
                                        bVar4.getClass();
                                        int i21 = bVar6.f27899a;
                                        int i22 = bVar6.b;
                                        bVar4.f27899a = i21;
                                        bVar4.b = i22;
                                    } else {
                                        bVar5.getClass();
                                        int i23 = bVar6.f27899a;
                                        int i24 = bVar6.b;
                                        bVar5.f27899a = i23;
                                        bVar5.b = i24;
                                        bVar4.getClass();
                                        int i25 = bVar.f27899a;
                                        int i26 = bVar.b;
                                        bVar4.f27899a = i25;
                                        bVar4.b = i26;
                                    }
                                    cVar = cVar4;
                                    c3233a.j();
                                    cVar4 = cVar;
                                }
                            } else {
                                int iOrdinal = cVar4.ordinal();
                                if (iOrdinal == 1) {
                                    int iA = c3233a.a(x2, y10, bVar5.f27899a);
                                    int iB = arrayList.get(iA).b(cVar4, x2, y10);
                                    if (!bVar5.a(iA, iB)) {
                                        int i27 = bVar4.f27899a;
                                        if (iA > i27 || (iA == i27 && iB > bVar4.b)) {
                                            C3233a.b bVarG = c3233a.g(bVar4, 1);
                                            int i28 = bVarG.f27899a;
                                            int i29 = bVarG.b;
                                            bVar5.f27899a = i28;
                                            bVar5.b = i29;
                                            bVar4.f27899a = iA;
                                            bVar4.b = iB;
                                            c3233a.j();
                                            cVar4 = cVar;
                                        } else {
                                            bVar5.f27899a = iA;
                                            bVar5.b = iB;
                                            cVar = cVar4;
                                            c3233a.j();
                                            cVar4 = cVar;
                                        }
                                    }
                                } else if (iOrdinal == 2) {
                                    int iA2 = c3233a.a(x2, y10, bVar4.f27899a);
                                    int iB2 = arrayList.get(iA2).b(cVar4, x2, y10);
                                    if (!bVar4.a(iA2, iB2)) {
                                        int i30 = bVar5.f27899a;
                                        if (iA2 < i30 || (iA2 == i30 && iB2 < bVar5.b)) {
                                            C3233a.b bVarG2 = c3233a.g(bVar5, -1);
                                            int i31 = bVarG2.f27899a;
                                            int i32 = bVarG2.b;
                                            bVar4.f27899a = i31;
                                            bVar4.b = i32;
                                            bVar5.f27899a = iA2;
                                            bVar5.b = iB2;
                                            cVar = cVar2;
                                            c3233a.j();
                                            cVar4 = cVar;
                                        } else {
                                            bVar4.f27899a = iA2;
                                            bVar4.b = iB2;
                                            cVar = cVar4;
                                            c3233a.j();
                                            cVar4 = cVar;
                                        }
                                    }
                                }
                            }
                        }
                        this.f18416u = cVar4;
                        invalidate();
                        this.f18413r = true;
                    }
                }
            }
        }
        return true;
    }

    public final void e(RectF rectF) {
        Matrix matrix = new Matrix();
        matrix.setRectToRect(this.f18402g, rectF, Matrix.ScaleToFit.CENTER);
        RectF rectF2 = this.f18403h;
        float f10 = rectF.left;
        float f11 = this.f18407l;
        float fMax = Math.max(f10 - f11, 0.0f);
        float f12 = rectF.top;
        float f13 = this.f18408m;
        rectF2.set(fMax, Math.max(f12 - f13, 0.0f), Math.min(rectF.right + f11, getWidth()), Math.min(rectF.bottom + f13, getHeight()));
        this.b.f27891f.set(matrix);
        rectF.round(this.f18400c.d);
        Log.d("OCRContentView", "updateDisplayInfo: displayMatrix=" + matrix + ", mWorkspaceRectF=" + rectF2, new Object[0]);
    }

    @Override // miuix.smartaction.SmartAction
    public String getContextData() {
        return getSelectedText();
    }

    @Override // miuix.smartaction.SmartAction
    @JacocoForceIgnore
    public Object getObjectForClassify() {
        return null;
    }

    @Override // miuix.smartaction.SmartAction
    public String getSelectData() {
        return getSelectedText();
    }

    @Override // miuix.smartaction.SmartAction
    @JacocoForceIgnore
    public View getView() {
        return this;
    }

    @Override // miuix.smartaction.SmartAction
    @JacocoForceIgnore
    public final void insertContentToView(String str) {
    }

    @Override // miuix.smartaction.SmartAction
    @JacocoForceIgnore
    public final boolean isPasswordInputType() {
        return false;
    }

    @Override // miuix.smartaction.SmartAction
    @JacocoForceIgnore
    public final void isSmartAction() {
    }

    @Override // miuix.smartaction.SmartAction
    public final boolean isSupportFeature(String str) {
        return (TextUtils.equals(SmartAction.Feature.PHRASE, str) || TextUtils.equals(SmartAction.Feature.SELECT, str)) ? false : true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        C3233a c3233a = this.b;
        for (float[] fArr : Collections.unmodifiableList(c3233a.b)) {
            Path path = this.f18401f;
            path.reset();
            path.moveTo(fArr[0], fArr[1]);
            path.lineTo(fArr[2], fArr[3]);
            path.lineTo(fArr[4], fArr[5]);
            path.lineTo(fArr[6], fArr[7]);
            path.close();
            canvas.drawPath(path, this.e);
        }
        if (c3233a.d() && this.f18415t) {
            if (this.f18416u != C3233a.c.b) {
                b(canvas, true);
            }
            if (this.f18416u != C3233a.c.f27901c) {
                b(canvas, false);
            }
        }
    }

    @Override // android.view.View
    @JacocoForceIgnore
    public final void onFocusChanged(boolean z4, int i10, Rect rect) {
        super.onFocusChanged(z4, i10, rect);
        this.f18400c.onFocusChanged(z4, i10, rect);
    }

    @Override // miuix.smartaction.SmartAction
    @JacocoForceIgnore
    public final boolean selectAllText() {
        return false;
    }

    @Override // miuix.smartaction.SmartAction
    @JacocoForceIgnore
    public final boolean selectCurrentWord() {
        return false;
    }

    public void setEventListener(a aVar) {
        this.f18410o = aVar;
    }

    public void setOCRResult(OCRData.OCRResult oCRResult) {
        this.b.f27897l = oCRResult;
    }

    @Override // miuix.smartaction.SmartAction
    @JacocoForceIgnore
    public final void update() {
    }
}

package miuix.appcompat.internal.widget;

import A.C0589l2;
import A.W;
import Ih.o;
import Zh.d;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import miuix.smooth.c;
import oh.C3113a;
import th.e;

/* JADX INFO: loaded from: classes6.dex */
public class DialogParentPanel2 extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f25489a;
    public final RectF b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f25490c;
    public float d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f25491f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f25492g;

    public interface a {
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f25493a;
        public final Point b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f25494c;
        public boolean d;
        public int e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public e f25495f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public TypedValue f25496g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public TypedValue f25497h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public TypedValue f25498i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public TypedValue f25499j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public TypedValue f25500k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public TypedValue f25501l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public TypedValue f25502m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public TypedValue f25503n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f25504o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f25505p;

        public b(Context context, AttributeSet attributeSet) {
            Point point = new Point();
            this.b = point;
            this.f25493a = context;
            if (attributeSet != null) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.Window);
                int i10 = C3113a.m.Window_windowFixedWidthMinor;
                if (typedArrayObtainStyledAttributes.hasValue(i10)) {
                    TypedValue typedValue = new TypedValue();
                    this.f25496g = typedValue;
                    typedArrayObtainStyledAttributes.getValue(i10, typedValue);
                }
                int i11 = C3113a.m.Window_windowFixedHeightMajor;
                if (typedArrayObtainStyledAttributes.hasValue(i11)) {
                    TypedValue typedValue2 = new TypedValue();
                    this.f25497h = typedValue2;
                    typedArrayObtainStyledAttributes.getValue(i11, typedValue2);
                }
                int i12 = C3113a.m.Window_windowFixedWidthMajor;
                if (typedArrayObtainStyledAttributes.hasValue(i12)) {
                    TypedValue typedValue3 = new TypedValue();
                    this.f25498i = typedValue3;
                    typedArrayObtainStyledAttributes.getValue(i12, typedValue3);
                }
                int i13 = C3113a.m.Window_windowFixedHeightMinor;
                if (typedArrayObtainStyledAttributes.hasValue(i13)) {
                    TypedValue typedValue4 = new TypedValue();
                    this.f25499j = typedValue4;
                    typedArrayObtainStyledAttributes.getValue(i13, typedValue4);
                }
                int i14 = C3113a.m.Window_windowMaxWidthMinor;
                if (typedArrayObtainStyledAttributes.hasValue(i14)) {
                    TypedValue typedValue5 = new TypedValue();
                    this.f25500k = typedValue5;
                    typedArrayObtainStyledAttributes.getValue(i14, typedValue5);
                }
                int i15 = C3113a.m.Window_windowMaxWidthMajor;
                if (typedArrayObtainStyledAttributes.hasValue(i15)) {
                    TypedValue typedValue6 = new TypedValue();
                    this.f25501l = typedValue6;
                    typedArrayObtainStyledAttributes.getValue(i15, typedValue6);
                }
                int i16 = C3113a.m.Window_windowMaxHeightMajor;
                if (typedArrayObtainStyledAttributes.hasValue(i16)) {
                    TypedValue typedValue7 = new TypedValue();
                    this.f25503n = typedValue7;
                    typedArrayObtainStyledAttributes.getValue(i16, typedValue7);
                }
                int i17 = C3113a.m.Window_windowMaxHeightMinor;
                if (typedArrayObtainStyledAttributes.hasValue(i17)) {
                    TypedValue typedValue8 = new TypedValue();
                    this.f25502m = typedValue8;
                    typedArrayObtainStyledAttributes.getValue(i17, typedValue8);
                }
                int i18 = C3113a.m.Window_windowFullHeightMajor;
                if (typedArrayObtainStyledAttributes.hasValue(i18)) {
                    typedArrayObtainStyledAttributes.getValue(i18, new TypedValue());
                }
                typedArrayObtainStyledAttributes.recycle();
            }
            o.b(context, point);
            this.f25494c = (int) (point.y / context.getResources().getDisplayMetrics().density);
            this.d = Ih.a.f(context);
        }

        public final int[] a(TypedValue typedValue, TypedValue typedValue2, TypedValue typedValue3, TypedValue typedValue4, boolean z4) {
            boolean zE = true;
            boolean z7 = this.f25504o || this.d;
            e eVar = this.f25495f;
            Point point = this.b;
            int i10 = point.x;
            Context context = this.f25493a;
            boolean zE2 = (i10 == 0 && point.y == 0) ? o.e(context) : i10 < point.y;
            int i11 = this.f25494c;
            eVar.getClass();
            if (z7 || (!zE2 && i11 < 500)) {
                typedValue = typedValue2;
            }
            int iB = b(typedValue, z4);
            e eVar2 = this.f25495f;
            int i12 = point.x;
            if (i12 == 0 && point.y == 0) {
                zE = o.e(context);
            } else if (i12 >= point.y) {
                zE = false;
            }
            int i13 = this.f25494c;
            eVar2.getClass();
            if (z7 || (!zE && i13 < 500)) {
                typedValue3 = typedValue4;
            }
            return new int[]{iB, b(typedValue3, z4)};
        }

        public final int b(TypedValue typedValue, boolean z4) {
            int i10;
            float fraction;
            if (typedValue != null && (i10 = typedValue.type) != 0) {
                if (i10 == 5) {
                    fraction = typedValue.getDimension(this.f25493a.getResources().getDisplayMetrics());
                } else if (i10 == 6) {
                    Point point = this.b;
                    float f10 = z4 ? point.x : point.y;
                    fraction = typedValue.getFraction(f10, f10);
                }
                return (int) fraction;
            }
            return 0;
        }
    }

    public DialogParentPanel2(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = new RectF();
        this.f25490c = new Path();
        this.f25491f = -1;
        this.f25492g = -1;
        setSmoothCornerEnable(true);
        Resources resources = getResources();
        setCornerRadius(resources.getDimension(C3113a.f.miuix_appcompat_dialog_bg_corner_radius));
        this.e = resources.getDisplayMetrics().densityDpi;
        b bVar = new b(context, attributeSet);
        this.f25489a = bVar;
        bVar.f25495f = new e();
    }

    private void setSmoothCornerEnable(boolean z4) {
        c.b(this, z4);
    }

    public final void a() {
        b bVar = this.f25489a;
        Context context = bVar.f25493a;
        o.b(context, bVar.b);
        int i10 = (int) (r1.y / context.getResources().getDisplayMetrics().density);
        int i11 = bVar.f25494c;
        Context context2 = bVar.f25493a;
        if (i11 != i10) {
            bVar.f25496g = d.j(context2, C3113a.c.windowFixedWidthMinor);
            bVar.f25497h = d.j(context2, C3113a.c.windowFixedHeightMajor);
            bVar.f25498i = d.j(context2, C3113a.c.windowFixedWidthMajor);
            bVar.f25499j = d.j(context2, C3113a.c.windowFixedHeightMinor);
            bVar.f25500k = d.j(context2, C3113a.c.windowMaxWidthMinor);
            bVar.f25501l = d.j(context2, C3113a.c.windowMaxWidthMajor);
            bVar.f25502m = d.j(context2, C3113a.c.windowMaxHeightMinor);
            d.j(context2, C3113a.c.windowFullHeightMajor);
            bVar.f25503n = d.j(context2, C3113a.c.windowMaxHeightMajor);
            bVar.f25494c = i10;
        }
        bVar.d = Ih.a.f(context2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchConfigurationChanged(Configuration configuration) {
        super.dispatchConfigurationChanged(configuration);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int iSave = canvas.save();
        Path path = this.f25490c;
        path.reset();
        RectF rectF = this.b;
        float f10 = this.d;
        path.addRoundRect(rectF, f10, f10, Path.Direction.CW);
        canvas.clipPath(path);
        super.draw(canvas);
        canvas.restoreToCount(iSave);
    }

    public int getPanelMaxLimitHeight() {
        return this.f25489a.e;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        int i10 = configuration.densityDpi;
        if (i10 != this.e) {
            this.e = i10;
            setCornerRadius(getResources().getDimension(C3113a.f.miuix_appcompat_dialog_bg_corner_radius));
        }
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00df  */
    @Override // android.widget.LinearLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        boolean z4;
        int iMakeMeasureSpec3;
        int iMakeMeasureSpec4;
        a();
        int i12 = this.f25492g;
        b bVar = this.f25489a;
        int i13 = 1073741824;
        if (i12 > 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
        } else {
            int[] iArrA = bVar.a(bVar.f25496g, bVar.f25498i, bVar.f25500k, bVar.f25501l, true);
            e eVar = bVar.f25495f;
            int i14 = iArrA[0];
            int i15 = iArrA[1];
            eVar.getClass();
            if (View.MeasureSpec.getMode(i10) == Integer.MIN_VALUE) {
                if (i14 > 0) {
                    i13 = 1073741824;
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i14, 1073741824);
                } else {
                    i13 = 1073741824;
                    if (i15 > 0) {
                        iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.min(i15, View.MeasureSpec.getSize(i10)), Integer.MIN_VALUE);
                    }
                }
                if (bVar.f25505p) {
                    StringBuilder sbB = C0589l2.b(iMakeMeasureSpec, View.MeasureSpec.getSize(i10), "getWidthMeasureSpecForDialog: measuredValue = ", ", size = ", ", fixedValue = ");
                    sbB.append(iArrA[0]);
                    sbB.append(", maxValue = ");
                    W.l(sbB, "DialogParentPanel2", iArrA[1]);
                }
                iMakeMeasureSpec2 = iMakeMeasureSpec;
            } else {
                i13 = 1073741824;
            }
            iMakeMeasureSpec = i10;
            if (bVar.f25505p) {
            }
            iMakeMeasureSpec2 = iMakeMeasureSpec;
        }
        int i16 = this.f25491f;
        if (i16 > 0) {
            iMakeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(i16, i13);
        } else {
            boolean z7 = bVar.f25504o || bVar.d;
            int[] iArrA2 = bVar.a(bVar.f25499j, bVar.f25497h, bVar.f25502m, bVar.f25503n, false);
            e eVar2 = bVar.f25495f;
            int i17 = iArrA2[0];
            int i18 = iArrA2[1];
            int i19 = bVar.e;
            eVar2.getClass();
            if (View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE) {
                if (i17 > 0) {
                    iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(i17, 1073741824);
                    z4 = z7;
                } else {
                    z4 = z7;
                    if (z4) {
                        i18 = i19;
                    }
                    int iMin = Math.min(i18, i19);
                    if (iMin > 0) {
                        iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(Math.min(iMin, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
                    }
                }
                if (bVar.f25505p) {
                    StringBuilder sbB2 = C0589l2.b(iMakeMeasureSpec3, View.MeasureSpec.getSize(i11), "getHeightMeasureSpecForDialog: measuredValue = ", ", size = ", ", fixedValue = ");
                    sbB2.append(iArrA2[0]);
                    sbB2.append(", maxValue = ");
                    sbB2.append(iArrA2[1]);
                    sbB2.append(", useMaxLimit = ");
                    sbB2.append(z4);
                    sbB2.append(", mPanelMaxLimitHeight = ");
                    sbB2.append(bVar.e);
                    sbB2.append(", mIsFlipTinyScreen = ");
                    sbB2.append(bVar.f25504o);
                    sbB2.append(", mIsFreeWindowMode = ");
                    sbB2.append(bVar.d);
                    Log.d("DialogParentPanel2", sbB2.toString());
                }
                iMakeMeasureSpec4 = iMakeMeasureSpec3;
            } else {
                z4 = z7;
            }
            iMakeMeasureSpec3 = i11;
            if (bVar.f25505p) {
            }
            iMakeMeasureSpec4 = iMakeMeasureSpec3;
        }
        super.onMeasure(iMakeMeasureSpec2, iMakeMeasureSpec4);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.b.set(0.0f, 0.0f, i10, i11);
    }

    public void setConfigurationChangedCallback(a aVar) {
    }

    public void setCornerRadius(float f10) {
        if (f10 < 0.0f) {
            f10 = 0.0f;
        }
        this.d = f10;
        invalidateOutline();
        invalidate();
    }

    public void setIsDebugEnabled(boolean z4) {
        this.f25489a.f25505p = z4;
    }

    public void setIsInTinyScreen(boolean z4) {
        b bVar = this.f25489a;
        if (bVar != null) {
            bVar.f25504o = z4;
        }
    }

    public void setPanelFixedHeight(int i10) {
        this.f25491f = i10;
    }

    public void setPanelFixedWidth(int i10) {
        this.f25492g = i10;
    }

    public void setPanelMaxLimitHeight(int i10) {
        this.f25489a.e = i10;
    }
}

package miuix.internal.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import bi.InterfaceC1405c;
import bi.e;
import ii.C2780a;
import ii.C2781b;
import miuix.appcompat.app.AlertDialog;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class ActionSheetRootView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25683a;
    public InterfaceC1405c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f25684c;
    public ViewGroup d;
    public b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public a f25685f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Point f25686g;

    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            View viewA;
            ActionSheetRootView actionSheetRootView = ActionSheetRootView.this;
            InterfaceC1405c interfaceC1405c = actionSheetRootView.b;
            if (interfaceC1405c == null || (viewA = interfaceC1405c.a()) == null) {
                return;
            }
            Point point = new Point();
            int[] iArr = new int[2];
            viewA.getLocationInWindow(iArr);
            point.x = iArr[0];
            point.y = iArr[1];
            boolean z4 = actionSheetRootView.f25683a;
            Point point2 = actionSheetRootView.f25686g;
            if (z4) {
                Log.d("ActionSheetRootView", "onGlobalLayout: mAnchorLocation = " + point2 + ", currentLocation = " + point);
            }
            if (point.x == point2.x && point.y == point2.y) {
                return;
            }
            actionSheetRootView.a();
        }
    }

    public interface b {
    }

    public ActionSheetRootView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f25686g = new Point();
    }

    public final void a() {
        Point pointF;
        if (this.f25684c == null || this.b == null || this.d == null) {
            return;
        }
        Point point = new Point(getMeasuredWidth(), getMeasuredHeight());
        int measuredWidth = this.d.getMeasuredWidth();
        int measuredHeight = this.d.getMeasuredHeight();
        Point point2 = new Point(measuredWidth, measuredHeight);
        View viewA = this.b.a();
        if (viewA != null) {
            Rect rect = new Rect();
            Point point3 = this.f25686g;
            if (point3 != null) {
                int[] iArr = new int[2];
                viewA.getLocationInWindow(iArr);
                point3.x = iArr[0];
                point3.y = iArr[1];
            }
            rect.left = point3.x;
            rect.top = point3.y;
            int measuredWidth2 = viewA.getMeasuredWidth();
            int measuredHeight2 = viewA.getMeasuredHeight();
            int measuredWidth3 = getMeasuredWidth();
            int measuredHeight3 = getMeasuredHeight();
            rect.right = measuredWidth3 - (rect.left + measuredWidth2);
            rect.bottom = measuredHeight3 - (rect.top + measuredHeight2);
            pointF = this.b.f(rect, point, point2, this);
        } else {
            pointF = this.b.f(this.f25684c, point, point2, this);
        }
        if (this.f25683a) {
            Log.d("ActionSheetRootView", "layoutContentPanel: panelPosition = " + pointF);
        }
        ViewGroup viewGroup = this.d;
        int i10 = pointF.x;
        int i11 = pointF.y;
        viewGroup.layout(i10, i11, measuredWidth + i10, measuredHeight + i11);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchConfigurationChanged(Configuration configuration) {
        super.dispatchConfigurationChanged(configuration);
        b bVar = this.e;
        if (bVar != null) {
            miuix.internal.widget.a aVar = miuix.internal.widget.a.this;
            aVar.g();
            StringBuilder sb2 = new StringBuilder("onConfigurationChanged: mRootViewSizeDp = ");
            Point point = aVar.f25721D;
            sb2.append(point);
            Log.d("ActionSheetController", sb2.toString());
            boolean z4 = C2780a.b;
            boolean z7 = false;
            boolean z10 = z4 && point.x >= 747;
            if (z4 && point.x < 747) {
                z7 = true;
            }
            AlertDialog alertDialog = aVar.b;
            if ((alertDialog instanceof ArrowActionSheet) && z7) {
                ArrowActionSheet arrowActionSheet = (ArrowActionSheet) alertDialog;
                arrowActionSheet.f25702f = true;
                Window window = arrowActionSheet.getWindow();
                View decorView = window != null ? window.getDecorView() : null;
                if (decorView == null || decorView.isAttachedToWindow()) {
                    throw null;
                }
                new AlertActionSheet(null);
                throw null;
            }
            if ((alertDialog instanceof AlertActionSheet) && z10) {
                ((AlertActionSheet) alertDialog).getClass();
                return;
            }
            boolean z11 = C2780a.f22801g;
            Context context = aVar.f25739a;
            if (z11) {
                C2781b.c(context);
            }
            aVar.f25733Q = Ih.a.f(context);
            aVar.g();
            Window window2 = aVar.f25740c;
            if (window2.getDecorView().isAttachedToWindow()) {
                aVar.h();
                aVar.e(true);
            }
            if (Build.VERSION.SDK_INT >= 30) {
                WindowInsets rootWindowInsets = window2.getDecorView().getRootWindowInsets();
                if (rootWindowInsets != null) {
                    aVar.f(rootWindowInsets);
                }
                aVar.d.post(new e(aVar));
            }
            Log.d("ActionSheetController", "onConfigurationChanged third branch: run config changed");
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        View viewA;
        super.onAttachedToWindow();
        this.f25685f = new a();
        InterfaceC1405c interfaceC1405c = this.b;
        if (interfaceC1405c == null || (viewA = interfaceC1405c.a()) == null) {
            return;
        }
        viewA.getViewTreeObserver().addOnGlobalLayoutListener(this.f25685f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        View viewA;
        super.onDetachedFromWindow();
        InterfaceC1405c interfaceC1405c = this.b;
        if (interfaceC1405c == null || (viewA = interfaceC1405c.a()) == null) {
            return;
        }
        viewA.getViewTreeObserver().removeOnGlobalLayoutListener(this.f25685f);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i10, int i11, int i12, int i13) {
        super.onLayout(z4, i10, i11, i12, i13);
        a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        this.d = (ViewGroup) findViewById(C3113a.h.action_sheet_content_panel);
        super.onMeasure(i10, i11);
    }

    public void setConfigurationChangedCallback(b bVar) {
        this.e = bVar;
    }

    public void setContentController(InterfaceC1405c interfaceC1405c) {
        this.b = interfaceC1405c;
    }

    public void setContentPanelExtraBounds(Rect rect) {
        this.f25684c = rect;
    }

    public void setDebugEnabled(boolean z4) {
        this.f25683a = z4;
    }
}

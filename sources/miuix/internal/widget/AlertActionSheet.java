package miuix.internal.widget;

import A.RunnableC0616r0;
import Zh.h;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.TextView;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import bi.EnumC1403a;
import bi.f;
import bi.i;
import ii.C2780a;
import ii.C2781b;
import java.util.ArrayList;
import miuix.animation.Folme;
import miuix.appcompat.app.AlertDialog;
import miuix.autodensity.g;
import miuix.internal.widget.a.d;
import miuix.internal.widget.a.e;
import miuix.view.HapticCompat;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class AlertActionSheet extends AlertDialog {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f25688n = 0;
    public final a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f25689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f25690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f25691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f25692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f25693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f25695l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f25696m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlertActionSheet(Context context) {
        super(context, 0);
        boolean z4 = false;
        a aVar = new a(context, this, getWindow(), EnumC1403a.f11571a);
        this.e = aVar;
        aVar.f25755t = new i(this);
        this.f25689f = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_width_small_margin);
        this.f25690g = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_width_margin);
        this.f25691h = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_action_sheet_content_alert_max_fixed_width);
        this.f25692i = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_freeform_bottom_height_phone_t);
        this.f25693j = context.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_freeform_bottom_height_tablet_t);
        if (C2780a.f22801g && C2781b.c(context)) {
            z4 = true;
        }
        this.f25696m = z4;
    }

    @Override // miuix.appcompat.app.AlertDialog
    public final void d(View view) {
        if (Thread.currentThread() != view.getHandler().getLooper().getThread()) {
            view.post(new RunnableC0616r0(this, 15));
        } else {
            this.e.b(this.d);
        }
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        Window window = getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        a aVar = this.e;
        if (aVar.f25728K && aVar.f25727J) {
            aVar.L = true;
            return;
        }
        aVar.L = false;
        if ((decorView != null ? g.c(decorView.getContext()) : null) != null) {
            Ih.a.j(decorView.getContext());
        }
        Activity activityF = f();
        if (activityF == null || !activityF.isFinishing()) {
            e(decorView);
        } else {
            c(decorView);
        }
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.e.getClass();
        if (keyEvent.getKeyCode() == 82) {
            return true;
        }
        return i(keyEvent);
    }

    @Override // miuix.appcompat.app.AlertDialog
    public final ListView getListView() {
        return this.e.f25745j;
    }

    @Override // miuix.appcompat.app.AlertDialog, android.app.Dialog, android.view.Window.Callback
    public final void onAttachedToWindow() {
        k();
        Window window = getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        a aVar = this.e;
        if (aVar.f25729M && decorView != null) {
            HapticCompat.performHapticFeedbackAsync(decorView, miuix.view.g.f26601E, miuix.view.g.f26613n);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Window window2 = aVar.f25740c;
            window2.setSoftInputMode((window2.getAttributes().softInputMode & 15) | 48);
            window2.getDecorView().setWindowInsetsAnimationCallback(new f(aVar));
            window2.getDecorView().setOnApplyWindowInsetsListener(new bi.g(aVar));
            aVar.f25723F = true;
        } else {
            aVar.getClass();
        }
        if (decorView == null) {
            return;
        }
        ViewCompat.setAccessibilityPaneTitle(decorView, this.f24555c);
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        View decorView;
        AlertDialog.b bVar;
        if (AlertDialog.h() && (bVar = this.b) != null) {
            bVar.a();
        }
        Window window = getWindow();
        if (window != null) {
            window.setWindowAnimations(0);
        }
        l(bundle);
        a aVar = this.e;
        aVar.getClass();
        aVar.f25725H = bundle != null;
        Context context = aVar.f25739a;
        aVar.f25733Q = Ih.a.f(context);
        int i10 = aVar.f25757v;
        AlertDialog alertDialog = aVar.b;
        alertDialog.setContentView(i10);
        int i11 = C3113a.h.action_sheet_root_view;
        Window window2 = aVar.f25740c;
        ActionSheetRootView actionSheetRootView = (ActionSheetRootView) window2.findViewById(i11);
        aVar.d = actionSheetRootView;
        actionSheetRootView.setConfigurationChangedCallback(aVar.new d());
        aVar.d.setContentController(aVar.f25755t);
        View viewFindViewById = window2.findViewById(C3113a.h.action_sheet_dim_bg);
        aVar.e = viewFindViewById;
        viewFindViewById.setOnClickListener(aVar.new e());
        aVar.e.setAlpha(h.d(context) ? 0.6f : 0.3f);
        aVar.g();
        window2.setLayout(-1, -1);
        window2.setBackgroundDrawableResource(C3113a.e.miuix_color_transparent);
        window2.setDimAmount(0.0f);
        window2.setWindowAnimations(C3113a.l.Animation_Dialog_NoAnimation);
        window2.addFlags(-2147481344);
        window2.setFlags(131072, 131072);
        int i12 = Build.VERSION.SDK_INT;
        EnumC1403a enumC1403a = EnumC1403a.f11571a;
        EnumC1403a enumC1403a2 = aVar.f25756u;
        if (i12 > 30) {
            Activity activityF = enumC1403a2 == enumC1403a ? alertDialog.f() : alertDialog.f();
            if (activityF != null) {
                WindowManager.LayoutParams attributes = window2.getAttributes();
                int iD = aVar.d();
                int i13 = activityF.getWindow().getAttributes().layoutInDisplayCutoutMode;
                if (i13 != 0) {
                    i = i13;
                } else if (iD != 2) {
                    i = 1;
                }
                attributes.layoutInDisplayCutoutMode = i;
            } else {
                window2.getAttributes().layoutInDisplayCutoutMode = aVar.d() != 2 ? 3 : 2;
            }
        }
        a.a(window2.getDecorView());
        if (i12 >= 30) {
            window2.getAttributes().setFitInsetsSides(0);
            Activity activityF2 = enumC1403a2 == enumC1403a ? alertDialog.f() : alertDialog.f();
            boolean zC = a.c(activityF2, WindowInsets.Type.statusBars());
            if (activityF2 != null && (activityF2.getWindow().getAttributes().flags & 1024) != 1024 && (zC || aVar.f25733Q)) {
                window2.clearFlags(1024);
            }
            if (!a.c(activityF2, WindowInsets.Type.navigationBars()) && !aVar.f25733Q && (decorView = window2.getDecorView()) != null) {
                decorView.setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
                aVar.f25732P = true;
            }
        }
        aVar.e(false);
    }

    @Override // miuix.appcompat.app.AlertDialog, android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        m();
        a aVar = this.e;
        Folme.clean(aVar.e);
        Folme.clean(aVar.f25741f);
        ListView listView = aVar.f25745j;
        if (listView == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < listView.getChildCount(); i10++) {
                View childAt = listView.getChildAt(i10);
                if (childAt != null) {
                    arrayList2.add(childAt);
                }
            }
            arrayList = arrayList2;
        }
        int size = (arrayList == null || arrayList.isEmpty()) ? 0 : arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            Folme.clean((View) arrayList.get(i11));
        }
        ViewGroup viewGroup = aVar.f25741f;
        if (viewGroup == null) {
            return;
        }
        viewGroup.animate().cancel();
        aVar.f25741f.setTranslationY(0);
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onStart() {
        n();
        a aVar = this.e;
        View view = aVar.e;
        boolean z4 = false;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            if (marginLayoutParams.bottomMargin != 0) {
                marginLayoutParams.bottomMargin = 0;
                aVar.e.requestLayout();
            }
        }
        aVar.h();
        if (aVar.f25725H || !aVar.f25728K) {
            View view2 = aVar.e;
            if (view2 != null) {
                view2.setAlpha(h.d(aVar.f25739a) ? 0.6f : 0.3f);
                return;
            }
            return;
        }
        ViewGroup viewGroup = aVar.f25741f;
        View view3 = aVar.e;
        if (C2780a.b) {
            if (aVar.f25756u == EnumC1403a.b) {
                z4 = true;
            }
        }
        aVar.f25726I.b(viewGroup, view3, z4, false, aVar.f25738V);
    }

    @Override // miuix.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public final void onStop() {
        boolean zH = AlertDialog.h();
        AlertDialog.b bVar = this.b;
        if (zH && bVar != null) {
            bVar.c();
        }
        o();
        if (!AlertDialog.h() || bVar == null) {
            return;
        }
        bVar.b();
    }

    @Override // miuix.appcompat.app.AlertDialog, android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z4) {
        this.e.f25730N = z4;
    }

    @Override // miuix.appcompat.app.AlertDialog
    public final void setMessage(CharSequence charSequence) {
        a aVar = this.e;
        aVar.f25748m = charSequence;
        TextView textView = aVar.f25747l;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // miuix.appcompat.app.AlertDialog, android.app.Dialog
    public final void show() {
        p();
    }
}

package miuix.internal.widget;

import A.D1;
import A.E1;
import Ih.k;
import Ih.n;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.ViewCompat;
import bi.C1406d;
import bi.EnumC1403a;
import bi.InterfaceC1405c;
import ii.C2780a;
import ii.C2781b;
import java.util.HashMap;
import java.util.Objects;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.h;
import miuix.appcompat.internal.widget.DialogParentPanel2;
import miuix.core.widget.NestedScrollView;
import miuix.internal.widget.ActionSheetRootView;
import miuix.springback.view.SpringBackLayout;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public int f25718A;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f25723F;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f25725H;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f25727J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public boolean f25728K;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f25729M;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public SpringBackLayout f25731O;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public DialogInterface.OnShowListener f25734R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public DialogInterface.OnDismissListener f25735S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public DialogInterface.OnKeyListener f25736T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public AlertDialog.d f25737U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final c f25738V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25739a;
    public final AlertDialog b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Window f25740c;
    public ActionSheetRootView d;
    public View e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ViewGroup f25741f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public NestedScrollView f25742g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public LinearLayout f25743h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f25744i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ListView f25745j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ListAdapter f25746k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextView f25747l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f25748m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Button f25749n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f25750o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence[] f25751p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public DialogInterface.OnClickListener f25752q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public DialogInterface.OnClickListener f25753r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public DialogInterface.OnCancelListener f25754s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public InterfaceC1405c f25755t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final EnumC1403a f25756u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f25757v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f25758w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f25759x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final WindowManager f25760y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f25761z;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final Rect f25719B = new Rect();

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final Point f25720C = new Point();

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Point f25721D = new Point();

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final HashMap f25722E = new HashMap();

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public int f25724G = 0;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final Dh.b f25726I = new Dh.b();
    public boolean L = false;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public boolean f25730N = true;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public boolean f25732P = false;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f25733Q = false;

    /* JADX INFO: renamed from: miuix.internal.widget.a$a, reason: collision with other inner class name */
    public class DialogInterfaceOnShowListenerC0350a implements DialogInterface.OnShowListener {
        public DialogInterfaceOnShowListenerC0350a() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            boolean z4 = dialogInterface instanceof ArrowActionSheet ? ((ArrowActionSheet) dialogInterface).e : dialogInterface instanceof AlertActionSheet ? ((AlertActionSheet) dialogInterface).f25694k : false;
            DialogInterface.OnShowListener onShowListener = a.this.f25734R;
            if (onShowListener == null || z4) {
                return;
            }
            onShowListener.onShow(dialogInterface);
        }
    }

    public class b implements DialogInterface.OnDismissListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            boolean z4 = dialogInterface instanceof ArrowActionSheet;
            boolean z7 = z4 ? ((ArrowActionSheet) dialogInterface).f25702f : dialogInterface instanceof AlertActionSheet ? ((AlertActionSheet) dialogInterface).f25695l : false;
            DialogInterface.OnDismissListener onDismissListener = a.this.f25735S;
            if (onDismissListener != null && !z7) {
                onDismissListener.onDismiss(dialogInterface);
                if (z4) {
                    ((ArrowActionSheet) dialogInterface).e = false;
                } else if (dialogInterface instanceof AlertActionSheet) {
                    ((AlertActionSheet) dialogInterface).f25694k = false;
                }
            }
            if (z4) {
                ((ArrowActionSheet) dialogInterface).f25702f = false;
            } else if (dialogInterface instanceof AlertActionSheet) {
                ((AlertActionSheet) dialogInterface).f25695l = false;
            }
        }
    }

    public class c implements AlertDialog.d {
        public c() {
        }

        @Override // miuix.appcompat.app.AlertDialog.d
        public final void onShowAnimComplete() {
            AlertDialog alertDialog;
            Window window;
            a aVar = a.this;
            aVar.f25727J = false;
            AlertDialog.d dVar = aVar.f25737U;
            if (dVar != null) {
                dVar.onShowAnimComplete();
            }
            if (!aVar.L || (alertDialog = aVar.b) == null || (window = aVar.f25740c) == null) {
                return;
            }
            View decorView = window.getDecorView();
            Objects.requireNonNull(alertDialog);
            decorView.post(new E1(alertDialog, 13));
        }

        @Override // miuix.appcompat.app.AlertDialog.d
        public final void onShowAnimStart() {
            a aVar = a.this;
            aVar.f25727J = true;
            AlertDialog.d dVar = aVar.f25737U;
            if (dVar != null) {
                dVar.onShowAnimStart();
            }
        }
    }

    public final class d implements ActionSheetRootView.b {
        public d() {
        }
    }

    public final class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            a aVar = a.this;
            if (aVar.f25730N) {
                aVar.b.cancel();
            }
        }
    }

    public static class f extends ArrayAdapter<CharSequence> {
        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        @NonNull
        public final View getView(int i10, @Nullable View view, @NonNull ViewGroup viewGroup) {
            View view2 = super.getView(i10, view, viewGroup);
            if (view == null) {
                Zh.b.b(view2);
            }
            return view2;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public final boolean hasStableIds() {
            return true;
        }
    }

    public a(Context context, AlertDialog alertDialog, Window window, EnumC1403a enumC1403a) {
        DialogInterfaceOnShowListenerC0350a dialogInterfaceOnShowListenerC0350a = new DialogInterfaceOnShowListenerC0350a();
        b bVar = new b();
        this.f25738V = new c();
        this.f25756u = enumC1403a;
        this.f25739a = context;
        this.b = alertDialog;
        this.f25740c = window;
        this.f25760y = (WindowManager) context.getSystemService("window");
        this.f25728K = true;
        if (C2780a.f22801g) {
            C2781b.c(context);
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, C3113a.m.ActionSheet, enumC1403a == EnumC1403a.f11571a ? C3113a.c.actionSheetAlertStyle : C3113a.c.actionSheetArrowStyle, 0);
        this.f25757v = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionSheet_actionSheetLayout, C3113a.j.miuix_appcompat_action_sheet_layout);
        this.f25758w = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionSheet_actionSheetContentLayout, C3113a.j.miuix_appcompat_action_sheet_alert_content);
        this.f25759x = typedArrayObtainStyledAttributes.getResourceId(C3113a.m.ActionSheet_actionSheetListItem, C3113a.j.miuix_appcompat_action_sheet_list_item);
        typedArrayObtainStyledAttributes.recycle();
        alertDialog.setOnShowListener(dialogInterfaceOnShowListenerC0350a);
        alertDialog.setOnDismissListener(bVar);
    }

    public static void a(View view) {
        if ((view instanceof DialogParentPanel2) || view == null) {
            return;
        }
        int i10 = 0;
        view.setFitsSystemWindows(false);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i10 >= viewGroup.getChildCount()) {
                return;
            }
            a(viewGroup.getChildAt(i10));
            i10++;
        }
    }

    public static boolean c(Activity activity, int i10) {
        if (activity != null && activity.getWindow() != null && Build.VERSION.SDK_INT >= 30) {
            View decorView = activity.getWindow().getDecorView();
            WindowInsets rootWindowInsets = decorView != null ? decorView.getRootWindowInsets() : null;
            if (rootWindowInsets != null) {
                return rootWindowInsets.isVisible(i10);
            }
        }
        return true;
    }

    public final void b(h hVar) {
        int i10 = Build.VERSION.SDK_INT;
        boolean z4 = false;
        Window window = this.f25740c;
        if (i10 >= 30 && this.f25723F) {
            window.getDecorView().setWindowInsetsAnimationCallback(null);
            window.getDecorView().setOnApplyWindowInsetsListener(null);
            this.f25723F = false;
        }
        ViewGroup viewGroup = this.f25741f;
        if (viewGroup == null) {
            if (hVar != null) {
                hVar.end();
                return;
            }
            return;
        }
        if (!viewGroup.isAttachedToWindow()) {
            Log.d("ActionSheetController", "dialog is not attached to window when dismiss is invoked");
            try {
                this.b.j();
                return;
            } catch (IllegalArgumentException e2) {
                Log.wtf("ActionSheetController", "Not catch the dialog will throw the illegalArgumentException (In Case cause the crash , we expect it should be caught)", e2);
                return;
            }
        }
        View currentFocus = window.getCurrentFocus();
        if (currentFocus != null) {
            currentFocus.clearFocus();
        }
        ViewGroup viewGroup2 = this.f25741f;
        if (C2780a.b) {
            if (this.f25756u == EnumC1403a.b) {
                z4 = true;
            }
        }
        this.f25726I.a(viewGroup2, z4, this.e, hVar);
    }

    public final int d() {
        WindowManager windowManager = this.f25760y;
        if (windowManager == null) {
            return 0;
        }
        int rotation = windowManager.getDefaultDisplay().getRotation();
        return (rotation == 1 || rotation == 3) ? 2 : 1;
    }

    public final void e(boolean z4) {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ListView listView;
        ViewGroup viewGroup3;
        TextView textView;
        if (this.f25755t == null) {
            throw new RuntimeException("action sheet require set contentController");
        }
        int i10 = Build.VERSION.SDK_INT;
        WindowInsets rootWindowInsets = this.f25740c.getDecorView().getRootWindowInsets();
        ViewGroup viewGroup4 = this.f25741f;
        Context context = this.f25739a;
        if (viewGroup4 == null) {
            this.f25741f = (ViewGroup) LayoutInflater.from(context).inflate(this.f25758w, (ViewGroup) this.d, false);
        }
        ViewGroup viewGroup5 = this.f25741f;
        if (viewGroup5 instanceof ArrowActionSheetPanel) {
            ((ArrowActionSheetPanel) viewGroup5).setArrowMode(this.f25755t.d());
        }
        InterfaceC1405c interfaceC1405c = this.f25755t;
        Point point = this.f25720C;
        this.f25761z = interfaceC1405c.e(context, point.x, rootWindowInsets);
        this.f25755t.getClass();
        this.f25718A = -2;
        int[] iArrB = this.f25755t.b(context, rootWindowInsets);
        int i11 = iArrB[0];
        Rect rect = this.f25719B;
        rect.left = i11;
        int i12 = iArrB[1];
        rect.right = i12;
        if (this.f25761z == -1) {
            this.f25761z = point.x - (i11 + i12);
        }
        if (i10 >= 30) {
            int[] iArrC = this.f25755t.c(context, rootWindowInsets);
            rect.top = iArrC[0];
            rect.bottom = iArrC[1];
        }
        this.d.setContentPanelExtraBounds(rect);
        ViewGroup viewGroup6 = this.f25741f;
        if (viewGroup6 == null || viewGroup6.getParent() != null) {
            layoutParams = (FrameLayout.LayoutParams) this.f25741f.getLayoutParams();
            layoutParams.width = this.f25761z;
            layoutParams.height = this.f25718A;
        } else {
            layoutParams = new FrameLayout.LayoutParams(this.f25761z, this.f25718A);
        }
        layoutParams.topMargin = rect.top;
        layoutParams.bottomMargin = rect.bottom;
        layoutParams.leftMargin = rect.left;
        layoutParams.rightMargin = rect.right;
        this.f25741f.setLayoutParams(layoutParams);
        ViewGroup viewGroup7 = this.f25741f;
        if (viewGroup7 != null && viewGroup7.getParent() == null) {
            this.d.addView(this.f25741f);
        }
        EnumC1403a enumC1403a = this.f25756u;
        EnumC1403a enumC1403a2 = EnumC1403a.f11571a;
        if (!z4 && (viewGroup3 = this.f25741f) != null) {
            if (enumC1403a == enumC1403a2) {
                this.f25742g = (NestedScrollView) viewGroup3.findViewById(C3113a.h.actionSheetScrollView);
                this.f25743h = (LinearLayout) this.f25741f.findViewById(C3113a.h.alertContentWrapper);
            }
            this.f25744i = (LinearLayout) this.f25741f.findViewById(C3113a.h.action_sheet_content_container);
            this.f25747l = (TextView) this.f25741f.findViewById(C3113a.h.action_sheet_message);
            if (TextUtils.isEmpty(this.f25748m)) {
                this.f25748m = context.getString(C3113a.k.miuix_appcompat_action_sheet_default_message);
            }
            if (TextUtils.isEmpty(this.f25748m) || (textView = this.f25747l) == null) {
                TextView textView2 = this.f25747l;
                if (textView2 != null && textView2.getVisibility() == 0) {
                    this.f25747l.setVisibility(8);
                }
            } else {
                textView.setText(this.f25748m);
                if (this.f25747l.getVisibility() == 8) {
                    this.f25747l.setVisibility(0);
                }
            }
            ViewGroup viewGroup8 = this.f25741f;
            if (viewGroup8 != null) {
                this.f25731O = (SpringBackLayout) viewGroup8.findViewById(C3113a.h.actionSheetSpringBack);
                ListView listView2 = (ListView) this.f25741f.findViewById(C3113a.h.action_sheet_list_view);
                this.f25745j = listView2;
                if (this.f25752q != null) {
                    listView2.setOnItemClickListener(new C1406d(this));
                }
                ListAdapter fVar = this.f25746k;
                if (fVar == null) {
                    fVar = new f(context, this.f25759x, R.id.text1, this.f25751p);
                }
                this.f25745j.setAdapter(fVar);
            }
            if (enumC1403a == enumC1403a2) {
                this.f25749n = (Button) this.f25741f.findViewById(C3113a.h.action_sheet_cancel_button);
            }
            if (TextUtils.isEmpty(this.f25750o)) {
                this.f25750o = context.getString(C3113a.k.miuix_appcompat_cancel_description);
            }
            Button button = this.f25749n;
            if (button != null) {
                button.setText(this.f25750o);
                this.f25749n.setOnClickListener(new bi.h(this));
            }
        }
        if (this.f25731O != null && (listView = this.f25745j) != null) {
            listView.post(new D1(this, 12));
        }
        if (enumC1403a == enumC1403a2) {
            if (this.f25747l != null) {
                Point pointB = Ih.a.b(context);
                boolean z7 = !C2780a.b && pointB.y > pointB.x;
                float fMax = (point.y * 1.0f) / Math.max(pointB.y, 1);
                int i13 = k.e(context) == 2 ? 1 : 2;
                if (!z7 || fMax >= 0.33f) {
                    this.f25747l.setMaxLines(3);
                } else {
                    this.f25747l.setMaxLines(i13);
                }
            }
            if (this.f25742g == null || this.f25743h == null || this.f25745j == null || this.f25744i == null) {
                return;
            }
            Point pointB2 = Ih.a.b(context);
            float fMax2 = (point.y * 1.0f) / Math.max(pointB2.y, 1);
            if (C2780a.b || pointB2.y <= pointB2.x || fMax2 >= 0.35f) {
                ViewCompat.setNestedScrollingEnabled(this.f25745j, false);
                LinearLayout linearLayout = this.f25743h;
                LinearLayout linearLayout2 = this.f25744i;
                if (linearLayout != null && (viewGroup = (ViewGroup) linearLayout.getParent()) != linearLayout2) {
                    if (viewGroup != null) {
                        viewGroup.removeView(linearLayout);
                    }
                    linearLayout2.addView(linearLayout);
                }
                this.f25742g.setVisibility(8);
                return;
            }
            this.f25742g.setVisibility(0);
            ViewCompat.setNestedScrollingEnabled(this.f25745j, true);
            LinearLayout linearLayout3 = this.f25743h;
            NestedScrollView nestedScrollView = this.f25742g;
            if (linearLayout3 == null || (viewGroup2 = (ViewGroup) linearLayout3.getParent()) == nestedScrollView) {
                return;
            }
            if (viewGroup2 != null) {
                viewGroup2.removeView(linearLayout3);
            }
            nestedScrollView.addView(linearLayout3);
        }
    }

    @RequiresApi(api = 30)
    public final void f(@NonNull WindowInsets windowInsets) {
        boolean z4;
        InterfaceC1405c interfaceC1405c = this.f25755t;
        Context context = this.f25739a;
        int[] iArrC = interfaceC1405c.c(context, windowInsets);
        int[] iArrB = this.f25755t.b(context, windowInsets);
        int width = this.d.getWidth();
        Point point = this.f25720C;
        int width2 = width == 0 ? point.x : this.d.getWidth();
        if (this.d.getHeight() == 0) {
            int i10 = point.y;
        } else {
            this.d.getHeight();
        }
        int iE = this.f25755t.e(context, width2, windowInsets);
        this.f25755t.getClass();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f25741f.getLayoutParams();
        boolean z7 = true;
        if (layoutParams.width != iE) {
            layoutParams.width = iE;
            z4 = true;
        } else {
            z4 = false;
        }
        if (layoutParams.height != -2) {
            layoutParams.height = -2;
            z4 = true;
        }
        int i11 = layoutParams.topMargin;
        int i12 = iArrC[0];
        Rect rect = this.f25719B;
        if (i11 != i12) {
            layoutParams.topMargin = i12;
            rect.top = i12;
            z4 = true;
        }
        int i13 = layoutParams.bottomMargin;
        int i14 = iArrC[1];
        if (i13 != i14) {
            layoutParams.bottomMargin = i14;
            rect.bottom = i14;
            z4 = true;
        }
        int i15 = layoutParams.leftMargin;
        int i16 = iArrB[0];
        if (i15 != i16) {
            layoutParams.leftMargin = i16;
            rect.left = i16;
            z4 = true;
        }
        int i17 = layoutParams.rightMargin;
        int i18 = iArrB[1];
        if (i17 != i18) {
            layoutParams.rightMargin = i18;
            rect.right = i18;
        } else {
            z7 = z4;
        }
        this.d.setContentPanelExtraBounds(rect);
        if (z7) {
            this.f25741f.requestLayout();
        }
    }

    public final void g() {
        n nVarD = Ih.a.d(this.f25739a, null);
        Point point = this.f25720C;
        Point point2 = nVarD.f3835c;
        point.x = point2.x;
        point.y = point2.y;
        Point point3 = this.f25721D;
        Point point4 = nVarD.d;
        point3.x = point4.x;
        point3.y = point4.y;
    }

    public final void h() {
        int iD = d();
        if (Build.VERSION.SDK_INT <= 30 || this.f25724G == iD) {
            return;
        }
        this.f25724G = iD;
        AlertDialog alertDialog = this.b;
        Activity activityF = alertDialog.f();
        WindowManager windowManager = this.f25760y;
        Window window = this.f25740c;
        if (activityF == null) {
            i = d() != 2 ? 3 : 2;
            if (window.getAttributes().layoutInDisplayCutoutMode != i) {
                window.getAttributes().layoutInDisplayCutoutMode = i;
                View decorView = window.getDecorView();
                if (alertDialog.isShowing() && decorView.isAttachedToWindow()) {
                    windowManager.updateViewLayout(window.getDecorView(), window.getAttributes());
                    return;
                }
                return;
            }
            return;
        }
        int i10 = activityF.getWindow().getAttributes().layoutInDisplayCutoutMode;
        if (i10 != 0) {
            i = i10;
        } else if (iD != 2) {
            i = 1;
        }
        if (window.getAttributes().layoutInDisplayCutoutMode != i) {
            window.getAttributes().layoutInDisplayCutoutMode = i;
            View decorView2 = window.getDecorView();
            if (alertDialog.isShowing() && decorView2.isAttachedToWindow()) {
                windowManager.updateViewLayout(window.getDecorView(), window.getAttributes());
            }
        }
    }
}

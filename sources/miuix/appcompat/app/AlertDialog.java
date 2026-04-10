package miuix.appcompat.app;

import A.RunnableC0621s0;
import A.W;
import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.database.Cursor;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.ArrayRes;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.appcompat.app.AppCompatDialog;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.executor.TaskExecutor;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import ii.C2780a;
import ii.C2781b;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import miuix.animation.Folme;
import miuix.appcompat.app.AlertController;
import miuix.appcompat.app.AlertController.AnonymousClass8;
import miuix.appcompat.internal.widget.DialogParentPanel2;
import miuix.appcompat.internal.widget.DialogRootView;
import miuix.internal.widget.AlertActionSheet;
import miuix.view.HapticCompat;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class AlertDialog extends AppCompatDialog implements DialogInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AlertController f24554a;
    public final b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f24555c;
    public final h d;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AlertController.AlertParams f24556a;
        public final int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f24557c;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(@NonNull Context context) {
            this(context, AlertDialog.resolveDialogTheme(context, 0));
        }

        public final void A(DialogInterface.OnShowListener onShowListener) {
            this.f24556a.mOnShowListener = onShowListener;
        }

        public final void B(@StringRes int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mPositiveButtonText = alertParams.mContext.getText(i10);
            alertParams.mPositiveButtonListener = onClickListener;
        }

        public final void C(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mPositiveButtonText = charSequence;
            alertParams.mPositiveButtonListener = onClickListener;
        }

        public final void D(@ArrayRes int i10, int i11, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mItems = alertParams.mContext.getResources().getTextArray(i10);
            alertParams.mOnClickListener = onClickListener;
            alertParams.mCheckedItem = i11;
            alertParams.mIsSingleChoice = true;
        }

        public final void E(Cursor cursor, int i10, String str, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mCursor = cursor;
            alertParams.mOnClickListener = onClickListener;
            alertParams.mCheckedItem = i10;
            alertParams.mLabelColumn = str;
            alertParams.mIsSingleChoice = true;
        }

        public final void F(ListAdapter listAdapter, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mAdapter = listAdapter;
            alertParams.mOnClickListener = onClickListener;
            alertParams.mCheckedItem = i10;
            alertParams.mIsSingleChoice = true;
        }

        public final void G(CharSequence[] charSequenceArr, int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mItems = charSequenceArr;
            alertParams.mOnClickListener = onClickListener;
            alertParams.mCheckedItem = i10;
            alertParams.mIsSingleChoice = true;
        }

        public final void H(@StringRes int i10) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mTitle = alertParams.mContext.getText(i10);
        }

        public final void I(@Nullable CharSequence charSequence) {
            this.f24556a.mTitle = charSequence;
        }

        public final void J(int i10) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mView = null;
            alertParams.mViewLayoutResId = i10;
        }

        public final void K(View view) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mView = view;
            alertParams.mViewLayoutResId = 0;
        }

        public final AlertDialog L() {
            AlertDialog alertDialogA = a();
            alertDialogA.show();
            return alertDialogA;
        }

        @NonNull
        public final AlertDialog a() {
            AlertController.AlertParams alertParams = this.f24556a;
            boolean z4 = false;
            boolean z7 = (alertParams.mItems == null || alertParams.mIsSingleChoice || alertParams.mIsMultiChoice) ? false : true;
            if (alertParams.mView == null && alertParams.mViewLayoutResId == 0) {
                z4 = true;
            }
            if (!this.f24557c || !z7 || !z4) {
                AlertDialog alertDialog = new AlertDialog(alertParams.mContext, this.b);
                AlertController alertController = alertDialog.f24554a;
                alertParams.apply(alertController);
                alertDialog.setCancelable(alertParams.mCancelable);
                if (alertParams.mCancelable) {
                    alertDialog.setCanceledOnTouchOutside(true);
                }
                alertDialog.setOnCancelListener(alertParams.mOnCancelListener);
                alertDialog.setOnDismissListener(alertParams.mOnDismissListener);
                alertDialog.setOnShowListener(alertParams.mOnShowListener);
                alertController.f24478K0 = alertParams.mOnDialogShowAnimListener;
                DialogInterface.OnKeyListener onKeyListener = alertParams.mOnKeyListener;
                if (onKeyListener != null) {
                    alertDialog.setOnKeyListener(onKeyListener);
                }
                return alertDialog;
            }
            Context context = alertParams.mContext;
            CharSequence charSequence = !TextUtils.isEmpty(alertParams.mMessage) ? alertParams.mMessage : null;
            if (!TextUtils.isEmpty(alertParams.mTitle)) {
                charSequence = alertParams.mTitle;
            }
            CharSequence[] charSequenceArr = alertParams.mItems;
            DialogInterface.OnClickListener onClickListener = alertParams.mOnClickListener;
            CharSequence charSequence2 = !TextUtils.isEmpty(alertParams.mNegativeButtonText) ? alertParams.mNegativeButtonText : null;
            DialogInterface.OnClickListener onClickListener2 = alertParams.mNegativeButtonListener;
            if (onClickListener2 == null) {
                onClickListener2 = null;
            }
            d dVar = alertParams.mOnDialogShowAnimListener;
            if (dVar == null) {
                dVar = null;
            }
            DialogInterface.OnShowListener onShowListener = alertParams.mOnShowListener;
            if (onShowListener == null) {
                onShowListener = null;
            }
            DialogInterface.OnDismissListener onDismissListener = alertParams.mOnDismissListener;
            if (onDismissListener == null) {
                onDismissListener = null;
            }
            DialogInterface.OnKeyListener onKeyListener2 = alertParams.mOnKeyListener;
            if (onKeyListener2 == null) {
                onKeyListener2 = null;
            }
            ListAdapter listAdapter = alertParams.mAdapter;
            if (listAdapter == null) {
                listAdapter = null;
            }
            Ih.n nVarD = Ih.a.d(context, null);
            if (C2780a.b) {
                int i10 = nVarD.d.x;
            }
            AlertActionSheet alertActionSheet = new AlertActionSheet(context);
            alertActionSheet.setMessage(charSequence);
            miuix.internal.widget.a aVar = alertActionSheet.e;
            aVar.f25751p = charSequenceArr;
            aVar.f25752q = onClickListener;
            aVar.f25728K = true;
            aVar.f25730N = true;
            aVar.f25729M = true;
            aVar.f25750o = charSequence2;
            Button button = aVar.f25749n;
            if (button != null) {
                button.setText(charSequence2);
            }
            if (dVar != null) {
                aVar.f25737U = dVar;
            }
            if (onShowListener != null) {
                aVar.f25734R = onShowListener;
            }
            if (onDismissListener != null) {
                aVar.f25735S = onDismissListener;
            }
            if (onKeyListener2 != null) {
                alertActionSheet.setOnKeyListener(onKeyListener2);
                aVar.f25736T = onKeyListener2;
            }
            if (listAdapter != null) {
                aVar.f25746k = listAdapter;
            }
            if (onClickListener2 != null) {
                aVar.f25753r = onClickListener2;
            }
            if (alertParams.mCancelable) {
                aVar.f25730N = true;
            }
            DialogInterface.OnCancelListener onCancelListener = alertParams.mOnCancelListener;
            if (onCancelListener != null) {
                alertActionSheet.setOnCancelListener(onCancelListener);
            }
            return alertActionSheet;
        }

        public final void b(ListAdapter listAdapter, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mAdapter = listAdapter;
            alertParams.mOnClickListener = onClickListener;
        }

        public final void c() {
            this.f24556a.mButtonForceVertical = true;
        }

        public final void d(boolean z4) {
            this.f24556a.mCancelable = z4;
        }

        public final void e(String str, boolean z4) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mIsChecked = z4;
            alertParams.mCheckBoxMessage = str;
        }

        public final void f(Cursor cursor, DialogInterface.OnClickListener onClickListener, String str) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mCursor = cursor;
            alertParams.mLabelColumn = str;
            alertParams.mOnClickListener = onClickListener;
        }

        public final void g(@Nullable View view) {
            this.f24556a.mCustomTitleView = view;
        }

        public final void h() {
            this.f24556a.mHapticFeedbackEnabled = true;
        }

        public final void i(@DrawableRes int i10) {
            this.f24556a.mIconId = i10;
        }

        public final void j(@Nullable Drawable drawable) {
            this.f24556a.mIcon = drawable;
        }

        public final void k(@AttrRes int i10) {
            TypedValue typedValue = new TypedValue();
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mContext.getTheme().resolveAttribute(i10, typedValue, true);
            alertParams.mIconId = typedValue.resourceId;
        }

        public final void l(@ArrayRes int i10, DialogInterface.OnClickListener onClickListener) {
            if (Ec.a.j() > 2) {
                this.f24557c = true;
            }
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mItems = alertParams.mContext.getResources().getTextArray(i10);
            alertParams.mOnClickListener = onClickListener;
        }

        public final void m(CharSequence[] charSequenceArr, DialogInterface.OnClickListener onClickListener) {
            if (Ec.a.j() > 2) {
                this.f24557c = true;
            }
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mItems = charSequenceArr;
            alertParams.mOnClickListener = onClickListener;
        }

        public final void n(@StringRes int i10) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mMessage = alertParams.mContext.getText(i10);
        }

        public final void o(@Nullable CharSequence charSequence) {
            this.f24556a.mMessage = charSequence;
        }

        public final void p(@ArrayRes int i10, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mItems = alertParams.mContext.getResources().getTextArray(i10);
            alertParams.mOnCheckboxClickListener = onMultiChoiceClickListener;
            alertParams.mCheckedItems = zArr;
            alertParams.mIsMultiChoice = true;
        }

        public final void q(Cursor cursor, String str, String str2, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mCursor = cursor;
            alertParams.mOnCheckboxClickListener = onMultiChoiceClickListener;
            alertParams.mIsCheckedColumn = str;
            alertParams.mLabelColumn = str2;
            alertParams.mIsMultiChoice = true;
        }

        public final void r(CharSequence[] charSequenceArr, boolean[] zArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mItems = charSequenceArr;
            alertParams.mOnCheckboxClickListener = onMultiChoiceClickListener;
            alertParams.mCheckedItems = zArr;
            alertParams.mIsMultiChoice = true;
        }

        public final void s(@StringRes int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mNegativeButtonText = alertParams.mContext.getText(i10);
            alertParams.mNegativeButtonListener = onClickListener;
        }

        public final void t(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mNegativeButtonText = charSequence;
            alertParams.mNegativeButtonListener = onClickListener;
        }

        public final void u(@StringRes int i10, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mNeutralButtonText = alertParams.mContext.getText(i10);
            alertParams.mNeutralButtonListener = onClickListener;
        }

        public final void v(CharSequence charSequence, DialogInterface.OnClickListener onClickListener) {
            AlertController.AlertParams alertParams = this.f24556a;
            alertParams.mNeutralButtonText = charSequence;
            alertParams.mNeutralButtonListener = onClickListener;
        }

        public final void w(DialogInterface.OnCancelListener onCancelListener) {
            this.f24556a.mOnCancelListener = onCancelListener;
        }

        public final void x(DialogInterface.OnDismissListener onDismissListener) {
            this.f24556a.mOnDismissListener = onDismissListener;
        }

        public final void y(AdapterView.OnItemSelectedListener onItemSelectedListener) {
            this.f24556a.mOnItemSelectedListener = onItemSelectedListener;
        }

        public final void z(DialogInterface.OnKeyListener onKeyListener) {
            this.f24556a.mOnKeyListener = onKeyListener;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public a(@NonNull Context context, @StyleRes int i10) {
            this.f24557c = false;
            this.f24556a = new AlertController.AlertParams(new ContextThemeWrapper(context, AlertDialog.resolveDialogTheme(context, i10)));
            this.b = i10;
        }
    }

    public class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Object f24558a;
        public i b;

        @SuppressLint({"RestrictedApi"})
        public final void a() {
            i iVar;
            try {
                try {
                    Object objC = Ci.a.c(ArchTaskExecutor.getInstance(), ArchTaskExecutor.class, "mDelegate");
                    if (objC != null) {
                        this.f24558a = objC;
                    }
                    iVar = new i();
                } catch (IllegalAccessException e) {
                    Log.d("MiuixDialog", "onCreate() taskExecutor get failed IllegalAccessException " + e);
                    iVar = new i();
                } catch (NoSuchMethodException e2) {
                    Log.d("MiuixDialog", "onCreate() taskExecutor get failed NoSuchMethodException " + e2);
                    iVar = new i();
                } catch (InvocationTargetException e4) {
                    Log.d("MiuixDialog", "onCreate() taskExecutor get failed InvocationTargetException " + e4);
                    iVar = new i();
                }
                this.b = iVar;
                ArchTaskExecutor.getInstance().setDelegate(this.b);
            } catch (Throwable th2) {
                this.b = new i();
                ArchTaskExecutor.getInstance().setDelegate(this.b);
                throw th2;
            }
        }

        @SuppressLint({"RestrictedApi"})
        public final void b() {
            if (this.f24558a instanceof TaskExecutor) {
                ArchTaskExecutor.getInstance().setDelegate((TaskExecutor) this.f24558a);
            }
        }

        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x0008 */
        /* JADX DEBUG: Incorrect finally slice size: {[IGET, INVOKE] complete}, expected: {[IGET] complete} */
        /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: miuix.appcompat.app.AlertDialog$b */
        /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: miuix.appcompat.app.AlertDialog$b */
        /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: miuix.appcompat.app.AlertDialog$b */
        /* JADX DEBUG: Multi-variable search result rejected for r7v8, resolved type: miuix.appcompat.app.AlertDialog$b */
        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
        /* JADX WARN: Type inference failed for: r7v5 */
        /* JADX WARN: Type inference failed for: r7v6 */
        /* JADX WARN: Type inference failed for: r7v7 */
        /* JADX WARN: Type inference failed for: r7v9 */
        @SuppressLint({"RestrictedApi"})
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void c() {
            Object objC;
            try {
                try {
                    try {
                        objC = Ci.a.c(ArchTaskExecutor.getInstance(), ArchTaskExecutor.class, "mDelegate");
                        if (objC != null && objC != this.f24558a) {
                            this.f24558a = objC;
                        }
                    } catch (IllegalAccessException e) {
                        Log.d("MiuixDialog", "onStop() taskExecutor get failed IllegalAccessException " + e);
                        if (this.b == null) {
                            this = this;
                            if (!ArchTaskExecutor.getInstance().isMainThread()) {
                            }
                        }
                    }
                } catch (NoSuchMethodException e2) {
                    Log.d("MiuixDialog", "onStop() taskExecutor get failed NoSuchMethodException " + e2);
                    if (this.b == null) {
                        this = this;
                        if (!ArchTaskExecutor.getInstance().isMainThread()) {
                        }
                    }
                } catch (InvocationTargetException e4) {
                    Log.d("MiuixDialog", "onStop() taskExecutor get failed InvocationTargetException " + e4);
                    if (this.b == null) {
                        this = this;
                        if (!ArchTaskExecutor.getInstance().isMainThread()) {
                        }
                    }
                }
                if (objC == this.b) {
                    this = this;
                    if (!ArchTaskExecutor.getInstance().isMainThread()) {
                        ArchTaskExecutor archTaskExecutor = ArchTaskExecutor.getInstance();
                        i iVar = this.b;
                        archTaskExecutor.setDelegate(iVar);
                        this = iVar;
                    }
                }
            } catch (Throwable th2) {
                if (this.b != null || !ArchTaskExecutor.getInstance().isMainThread()) {
                    ArchTaskExecutor.getInstance().setDelegate(this.b);
                }
                throw th2;
            }
        }
    }

    public interface c {
    }

    public interface d {
        void onShowAnimComplete();

        void onShowAnimStart();
    }

    public interface e {
    }

    public AlertDialog(@NonNull Context context, @StyleRes int i10) {
        super(context, resolveDialogTheme(context, i10));
        this.d = new h(this);
        Context context2 = (context != null && context.getClass() == ContextThemeWrapper.class) ? context : getContext();
        if (miuix.autodensity.g.c(context2) != null) {
            Ih.a.j(context);
        }
        this.f24554a = new AlertController(context2, this, getWindow());
        this.b = new b();
        this.f24555c = context.getResources().getString(C3113a.k.miuix_appcompat_show_dialog_description);
    }

    public static void b(AlertDialog alertDialog) {
        View decorView;
        if (alertDialog.getWindow() == null || (decorView = alertDialog.getWindow().getDecorView()) == null || !decorView.isAttachedToWindow()) {
            return;
        }
        super.dismiss();
    }

    public static boolean h() {
        return TextUtils.equals("android.ui", Thread.currentThread().getName()) || TextUtils.equals("android.imms", Thread.currentThread().getName()) || TextUtils.equals("system_server", Thread.currentThread().getName());
    }

    public static int resolveDialogTheme(@NonNull Context context, @StyleRes int i10) {
        if (((i10 >>> 24) & 255) >= 1) {
            return i10;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(C3113a.c.miuiAlertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    public final void c(View view) {
        if (view == null || view.isAttachedToWindow()) {
            super.dismiss();
        }
    }

    public void d(View view) {
        if (Thread.currentThread() != view.getHandler().getLooper().getThread()) {
            view.post(new com.xiaomi.mimoji.common.module.f(this, 2));
        } else {
            this.f24554a.e(this.d);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        boolean z4;
        DialogParentPanel2 dialogParentPanel2;
        AlertController alertController = this.f24554a;
        if (!alertController.p() && (z4 = alertController.f24489Q0) && (dialogParentPanel2 = alertController.f24521j0) != null) {
            if (z4) {
                dialogParentPanel2.setTag(null);
            }
            ViewGroup viewGroup = (ViewGroup) alertController.f24521j0.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(alertController.f24521j0);
            }
        }
        View decorView = getWindow().getDecorView();
        boolean z7 = !alertController.p() && Math.abs(alertController.f24552z - SystemClock.uptimeMillis()) < alertController.f24550y;
        if (alertController.f24520j && (alertController.f24539s0 || z7)) {
            alertController.f24472H0 = true;
            return;
        }
        alertController.f24472H0 = false;
        if (miuix.autodensity.g.c(decorView.getContext()) != null) {
            Ih.a.j(decorView.getContext());
        }
        if (!alertController.p()) {
            c(decorView);
            return;
        }
        Activity activityF = f();
        if (activityF == null || !activityF.isFinishing()) {
            e(decorView);
        } else {
            c(decorView);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        this.f24554a.getClass();
        if (keyEvent.getKeyCode() == 82) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e(View view) {
        if (view == null) {
            super.dismiss();
        } else if (view.getHandler() != null) {
            d(view);
        } else {
            c(view);
        }
    }

    public final Activity f() {
        Activity ownerActivity = getOwnerActivity();
        Context context = getContext();
        while (ownerActivity == null && context != null) {
            if (context instanceof Activity) {
                ownerActivity = (Activity) context;
            } else {
                context = context instanceof ContextWrapper ? ((ContextWrapper) context).getBaseContext() : null;
            }
        }
        return ownerActivity;
    }

    public boolean g() {
        AlertController alertController = this.f24554a;
        CheckBox checkBox = (CheckBox) alertController.e.findViewById(R.id.checkbox);
        if (checkBox == null) {
            return false;
        }
        boolean zIsChecked = checkBox.isChecked();
        alertController.f24537r0 = zIsChecked;
        return zIsChecked;
    }

    /* JADX DEBUG: Class process forced to load method for inline: miuix.appcompat.app.AlertController.ButtonInfo.access$1300(miuix.appcompat.app.AlertController$ButtonInfo):int */
    public final Button getButton(int i10) {
        AlertController alertController = this.f24554a;
        if (i10 == -3) {
            return alertController.f24475J;
        }
        if (i10 == -2) {
            return alertController.f24469G;
        }
        if (i10 == -1) {
            return alertController.f24463D;
        }
        ArrayList arrayList = alertController.f24480M;
        if (arrayList != null && !arrayList.isEmpty()) {
            for (AlertController.ButtonInfo buttonInfo : alertController.f24480M) {
                if (buttonInfo.mWhich == i10) {
                    return buttonInfo.mButton;
                }
            }
        }
        return null;
    }

    public ListView getListView() {
        return this.f24554a.f24528n;
    }

    public final boolean i(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void j() {
        super.dismiss();
    }

    public final void k() {
        super.onAttachedToWindow();
    }

    public final void l(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void m() {
        super.onDetachedFromWindow();
    }

    public final void n() {
        super.onStart();
    }

    public final void o() {
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        View decorView = getWindow().getDecorView();
        final AlertController alertController = this.f24554a;
        if (decorView != null && alertController.f24531o0) {
            HapticCompat.performHapticFeedbackAsync(decorView, miuix.view.g.f26601E, miuix.view.g.f26613n);
        }
        alertController.f24535q0 = alertController.f24508c.getResources().getBoolean(C3113a.d.treat_as_land);
        alertController.I();
        if (Build.VERSION.SDK_INT >= 30 && alertController.p()) {
            Window window = alertController.e;
            window.setSoftInputMode((window.getAttributes().softInputMode & 15) | 48);
            WindowInsetsAnimation$Callback windowInsetsAnimation$Callback = new WindowInsetsAnimation$Callback(1) { // from class: miuix.appcompat.app.AlertController.7
                boolean isTablet = false;

                public void onEnd(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                    super.onEnd(windowInsetsAnimation);
                    AlertController alertController2 = AlertController.this;
                    alertController2.f24499V0 = true;
                    WindowInsets rootWindowInsets = alertController2.e.getDecorView().getRootWindowInsets();
                    if (rootWindowInsets != null) {
                        Insets insets = rootWindowInsets.getInsets(WindowInsets.Type.ime());
                        if (insets.bottom <= 0 && AlertController.this.f24521j0.getTranslationY() < 0.0f) {
                            AlertController.this.D(0);
                        }
                        AlertController.this.J(rootWindowInsets);
                        if (this.isTablet) {
                            return;
                        }
                        AlertController.this.G(insets.bottom);
                    }
                }

                public void onPrepare(@NonNull WindowInsetsAnimation windowInsetsAnimation) {
                    Eh.b bVar;
                    super.onPrepare(windowInsetsAnimation);
                    if (windowInsetsAnimation != null && (windowInsetsAnimation.getTypeMask() & WindowInsets.Type.ime()) > 0 && (bVar = AlertController.this.f24515g0.f1996a) != null) {
                        bVar.b();
                    }
                    AlertController alertController2 = AlertController.this;
                    alertController2.f24499V0 = false;
                    this.isTablet = alertController2.q();
                }

                @NonNull
                @RequiresApi(api = 30)
                public WindowInsets onProgress(@NonNull WindowInsets windowInsets, @NonNull List<WindowInsetsAnimation> list) {
                    Insets insets = windowInsets.getInsets(WindowInsets.Type.ime());
                    Insets insets2 = windowInsets.getInsets(WindowInsets.Type.navigationBars());
                    int iMax = insets.bottom - Math.max(AlertController.this.f24497U0, insets2.bottom);
                    if (windowInsets.isVisible(WindowInsets.Type.ime())) {
                        if (AlertController.this.f24505a) {
                            Log.d("AlertController", "WindowInsetsAnimation onProgress mPanelAndImeMargin : " + AlertController.this.f24497U0);
                            Log.d("AlertController", "WindowInsetsAnimation onProgress ime : " + insets.bottom);
                            W.l(new StringBuilder("WindowInsetsAnimation onProgress navigationBar : "), "AlertController", insets2.bottom);
                        }
                        AlertController.this.D(-(iMax < 0 ? 0 : iMax));
                    }
                    if (!this.isTablet) {
                        AlertController.this.G(iMax);
                    }
                    return windowInsets;
                }

                @NonNull
                public WindowInsetsAnimation.Bounds onStart(@NonNull WindowInsetsAnimation windowInsetsAnimation, @NonNull WindowInsetsAnimation.Bounds bounds) {
                    AlertController.this.f24497U0 = (int) (AlertController.this.f24521j0.getTranslationY() + r0.i());
                    if (AlertController.this.f24505a) {
                        W.l(new StringBuilder("WindowInsetsAnimation onStart mPanelAndImeMargin : "), "AlertController", AlertController.this.f24497U0);
                    }
                    AlertController alertController2 = AlertController.this;
                    if (alertController2.f24497U0 <= 0) {
                        alertController2.f24497U0 = 0;
                    }
                    return super.onStart(windowInsetsAnimation, bounds);
                }
            };
            if (!(alertController.d instanceof PairingDialog)) {
                window.getDecorView().setWindowInsetsAnimationCallback(windowInsetsAnimation$Callback);
            }
            window.getDecorView().setOnApplyWindowInsetsListener(alertController.new AnonymousClass8());
            alertController.f24501W0 = true;
        }
        if (decorView == null) {
            return;
        }
        ViewCompat.setAccessibilityPaneTitle(decorView, this.f24555c);
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        View decorView;
        b bVar;
        if (h() && (bVar = this.b) != null) {
            bVar.a();
        }
        final AlertController alertController = this.f24554a;
        boolean z4 = false;
        if (alertController.p() || !alertController.f24520j) {
            getWindow().setWindowAnimations(0);
        }
        super.onCreate(bundle);
        alertController.f24518i = bundle != null;
        Context context = alertController.f24508c;
        alertController.f24544v = Ih.k.h(context);
        alertController.j();
        int i10 = alertController.f24504Z;
        AlertDialog alertDialog = alertController.d;
        alertDialog.setContentView(i10);
        int i11 = C3113a.h.dialog_root_view;
        Window window = alertController.e;
        alertController.f24517h0 = (DialogRootView) window.findViewById(i11);
        alertController.f24519i0 = window.findViewById(C3113a.h.dialog_dim_bg);
        alertController.f24517h0.setConfigurationChangedCallback(new DialogRootView.c() { // from class: miuix.appcompat.app.AlertController.4
            @Override // miuix.appcompat.internal.widget.DialogRootView.c
            public void onConfigurationChanged(Configuration configuration, int i12, int i13, int i14, int i15) {
                final AlertController alertController2 = AlertController.this;
                alertController2.getClass();
                boolean z7 = C2780a.f22801g;
                Context context2 = alertController2.f24508c;
                alertController2.b = z7 && C2781b.c(context2);
                alertController2.f24544v = Ih.k.h(context2);
                alertController2.H(context2.getResources());
                alertController2.j();
                boolean zB = C2781b.b(context2, null);
                alertController2.f24514g = zB;
                if (zB) {
                    alertController2.f24516h = true;
                } else {
                    alertController2.f24516h = C2781b.e(context2);
                }
                int i16 = configuration.densityDpi;
                float f10 = (i16 * 1.0f) / alertController2.f24545v0;
                if (f10 != 1.0f) {
                    alertController2.f24545v0 = i16;
                }
                if (alertController2.f24505a) {
                    Log.d("AlertController", "onConfigurationChangednewDensityDpi " + alertController2.f24545v0 + " densityScale " + f10);
                }
                if (alertController2.f24468F0) {
                    Configuration configuration2 = alertController2.f24466E0;
                    boolean z10 = configuration2.uiMode != configuration.uiMode;
                    boolean z11 = configuration2.screenLayout != configuration.screenLayout;
                    boolean z12 = configuration2.orientation != configuration.orientation;
                    boolean z13 = configuration2.screenWidthDp != configuration.screenWidthDp;
                    boolean z14 = configuration2.screenHeightDp != configuration.screenHeightDp;
                    boolean z15 = configuration2.smallestScreenWidthDp != configuration.smallestScreenWidthDp;
                    boolean z16 = configuration2.fontScale != configuration.fontScale;
                    boolean z17 = configuration2.keyboard != configuration.keyboard;
                    if (!z10 && !z11 && !z12 && !z13 && !z14 && !z16 && !z15 && !z17 && !alertController2.b) {
                        return;
                    }
                }
                alertController2.f24468F0 = false;
                alertController2.f24542u = -1;
                alertController2.K();
                if (alertController2.f24505a) {
                    Log.d("AlertController", "onConfigurationChanged mRootViewSize " + alertController2.f24458A0);
                }
                Thread threadCurrentThread = Thread.currentThread();
                Thread thread = alertController2.f24483N0;
                if (thread != threadCurrentThread) {
                    Log.w("AlertController", "dialog is created in thread:" + thread + ", but onConfigurationChanged is called from different thread:" + Thread.currentThread() + ", so this onConfigurationChanged call should be ignore");
                    return;
                }
                boolean zP = alertController2.p();
                LayoutChangeListener layoutChangeListener = alertController2.f24525l0;
                Window window2 = alertController2.e;
                if (zP) {
                    window2.getDecorView().removeOnLayoutChangeListener(layoutChangeListener);
                }
                if (window2.getDecorView().isAttachedToWindow()) {
                    if (f10 != 1.0f) {
                        int dimensionPixelSize = context2.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_max_width);
                        p pVar = alertController2.f24457A;
                        pVar.f24724a = dimensionPixelSize;
                        pVar.b = context2.getResources().getDimensionPixelSize(C3113a.f.miuix_appcompat_dialog_max_width_land);
                    }
                    alertController2.f24535q0 = context2.getResources().getBoolean(C3113a.d.treat_as_land);
                    alertController2.I();
                    if (alertController2.p()) {
                        alertController2.L();
                    } else {
                        alertController2.A();
                    }
                    alertController2.f24521j0.setIsInTinyScreen(alertController2.b);
                    alertController2.f24521j0.setIsDebugEnabled(alertController2.f24505a);
                    alertController2.B(f10, false);
                    alertController2.f24521j0.a();
                }
                if (alertController2.p()) {
                    layoutChangeListener.updateLayout(window2.getDecorView());
                    window2.getDecorView().addOnLayoutChangeListener(layoutChangeListener);
                    WindowInsets rootWindowInsets = window2.getDecorView().getRootWindowInsets();
                    if (rootWindowInsets != null) {
                        alertController2.E(rootWindowInsets);
                    }
                    alertController2.f24517h0.post(new Runnable() { // from class: miuix.appcompat.app.AlertController.9
                        @Override // java.lang.Runnable
                        public void run() {
                            WindowInsets rootWindowInsets2 = AlertController.this.e.getDecorView().getRootWindowInsets();
                            if (rootWindowInsets2 != null) {
                                AlertController.this.E(rootWindowInsets2);
                            }
                        }
                    });
                }
                alertController2.f24521j0.setPanelMaxLimitHeight(alertController2.l(null));
            }
        });
        Configuration configuration = context.getResources().getConfiguration();
        alertController.K();
        if (alertController.p()) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawableResource(C3113a.e.miuix_appcompat_transparent);
            window.setDimAmount(0.0f);
            window.setWindowAnimations(C3113a.l.Animation_Dialog_NoAnimation);
            window.addFlags(-2147481344);
            int i12 = Build.VERSION.SDK_INT;
            Activity activityF = alertDialog.f();
            if (activityF != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                int iM = alertController.m();
                int i13 = activityF.getWindow().getAttributes().layoutInDisplayCutoutMode;
                if (i13 == 0) {
                    i13 = iM == 2 ? 2 : 1;
                }
                attributes.layoutInDisplayCutoutMode = i13;
            } else {
                window.getAttributes().layoutInDisplayCutoutMode = alertController.m() == 2 ? 2 : 1;
            }
            AlertController.d(window.getDecorView());
            if (i12 >= 30) {
                window.getAttributes().setFitInsetsSides(0);
                Activity activityF2 = alertDialog.f();
                boolean zG = AlertController.g(activityF2, WindowInsets.Type.statusBars());
                if (activityF2 != null && (activityF2.getWindow().getAttributes().flags & 1024) != 1024) {
                    z4 = true;
                }
                if (z4 && (zG || alertController.f24544v)) {
                    window.clearFlags(1024);
                }
                boolean zG2 = AlertController.g(activityF2, WindowInsets.Type.navigationBars());
                if (alertController.f24505a) {
                    Log.i("AlertController", "setupImmersiveWindow: statusBarIsVisible = " + zG + ", windowExcludeFullScreenFlag = " + z4 + ", navigationBarIsVisible = " + zG2);
                }
                if (!zG2 && !alertController.f24544v && (decorView = window.getDecorView()) != null) {
                    decorView.setSystemUiVisibility(InputDeviceCompat.SOURCE_TOUCHSCREEN);
                    alertController.f24476J0 = true;
                }
            }
        } else {
            alertController.A();
        }
        alertController.B(1.0f, true);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        float f10 = displayMetrics.scaledDensity;
        float f11 = displayMetrics.density;
        View view = alertController.f24498V;
        if (view != null) {
            alertController.f24500W = (TextView) view.findViewById(R.id.title);
        }
        TextView textView = alertController.f24500W;
        if (textView != null) {
            alertController.f24553z0 = textView.getTextSize();
            int textSizeUnit = Build.VERSION.SDK_INT >= 30 ? alertController.f24500W.getTextSizeUnit() : 2;
            if (textSizeUnit == 1) {
                alertController.f24553z0 /= f11;
            } else if (textSizeUnit == 2) {
                alertController.f24553z0 /= f10;
            }
        }
        alertController.f24466E0 = configuration;
        alertController.f24468F0 = true;
        alertController.f24517h0.post(new Runnable() { // from class: miuix.appcompat.app.AlertController.5
            @Override // java.lang.Runnable
            public void run() {
                if (AlertController.this.p()) {
                    AlertController alertController2 = AlertController.this;
                    DialogRootView dialogRootView = alertController2.f24517h0;
                    Point point = alertController2.f24458A0;
                    point.x = dialogRootView.getWidth();
                    point.y = dialogRootView.getHeight();
                    float f12 = alertController2.f24508c.getResources().getDisplayMetrics().density;
                    Point point2 = alertController2.f24460B0;
                    point2.x = (int) (point.x / f12);
                    point2.y = (int) (point.y / f12);
                    if (alertController2.f24505a) {
                        Log.d("AlertController", "updateRootViewSize by view mRootViewSizeDp " + point2 + " mRootViewSize " + point + " configuration.density " + f12);
                    }
                }
                ViewGroup viewGroup = (ViewGroup) AlertController.this.f24521j0.findViewById(C3113a.h.contentPanel);
                ViewGroup viewGroup2 = (ViewGroup) AlertController.this.f24521j0.findViewById(C3113a.h.buttonPanel);
                if (viewGroup2 == null || viewGroup == null || AlertController.this.C()) {
                    return;
                }
                AlertController.a(AlertController.this, viewGroup2, viewGroup);
            }
        });
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        boolean z4;
        DialogParentPanel2 dialogParentPanel2;
        super.onDetachedFromWindow();
        AlertController alertController = this.f24554a;
        Folme.clean(alertController.f24521j0, alertController.f24519i0);
        alertController.D(0);
        if (alertController.p() && (z4 = alertController.f24489Q0) && (dialogParentPanel2 = alertController.f24521j0) != null) {
            if (z4) {
                dialogParentPanel2.setTag(null);
            }
            ViewGroup viewGroup = (ViewGroup) alertController.f24521j0.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(alertController.f24521j0);
            }
        }
    }

    @Override // androidx.view.ComponentDialog, android.app.Dialog
    public void onStart() {
        View view;
        super.onStart();
        AlertController alertController = this.f24554a;
        if (alertController.p()) {
            if (alertController.f24519i0 != null) {
                alertController.G(0);
            }
            Context context = alertController.f24508c;
            alertController.f24535q0 = context.getResources().getBoolean(C3113a.d.treat_as_land);
            alertController.I();
            alertController.L();
            if (alertController.f24518i || !alertController.f24520j || (view = alertController.f24519i0) == null) {
                alertController.f24521j0.setTag(null);
                View view2 = alertController.f24519i0;
                if (view2 != null) {
                    view2.setAlpha(Zh.h.d(context) ? 0.6f : 0.3f);
                }
            } else {
                boolean z4 = alertController.f24493S0;
                Dh.b bVar = alertController.f24515g0;
                bVar.b = z4;
                bVar.b(alertController.f24521j0, view, alertController.q(), alertController.f24512f, alertController.f24479L0);
            }
            Window window = alertController.e;
            View decorView = window.getDecorView();
            AlertController.LayoutChangeListener layoutChangeListener = alertController.f24525l0;
            layoutChangeListener.updateLayout(decorView);
            window.getDecorView().addOnLayoutChangeListener(layoutChangeListener);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, androidx.view.ComponentDialog, android.app.Dialog
    public void onStop() {
        boolean zH = h();
        b bVar = this.b;
        if (zH && bVar != null) {
            bVar.c();
        }
        super.onStop();
        AlertController alertController = this.f24554a;
        if (alertController.p()) {
            alertController.e.getDecorView().removeOnLayoutChangeListener(alertController.f24525l0);
        }
        if (!h() || bVar == null) {
            return;
        }
        bVar.b();
    }

    public final void p() {
        super.show();
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z4) {
        super.setCancelable(z4);
        this.f24554a.f24527m0 = z4;
    }

    @Override // android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z4) {
        super.setCanceledOnTouchOutside(z4);
        this.f24554a.f24529n0 = z4;
    }

    public void setMessage(CharSequence charSequence) {
        AlertController alertController = this.f24554a;
        alertController.f24524l = charSequence;
        TextView textView = alertController.f24494T;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        AlertController alertController = this.f24554a;
        alertController.f24522k = charSequence;
        TextView textView = alertController.f24492S;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        AlertController alertController = this.f24554a;
        alertController.f24552z = jUptimeMillis;
        super.show();
        if (getWindow() == null || alertController.p()) {
            return;
        }
        getWindow().getDecorView().postDelayed(new RunnableC0621s0(this, 27), alertController.f24550y);
    }
}

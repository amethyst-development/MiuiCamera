package com.android.camera.fragment.dialog;

import Wb.f;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.api.al;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import t5.C3366a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u001a\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0006H\u0017J\b\u0010\u0017\u001a\u00020\u0018H\u0014J\u001c\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00102\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\n\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\u0010\u0010\"\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0014J \u0010#\u001a\u00020\u00182\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\b2\u0006\u0010$\u001a\u00020%H\u0016J\u0010\u0010,\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010+R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u001f8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/android/camera/fragment/dialog/BaseDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "Landroid/content/DialogInterface$OnKeyListener;", "<init>", "()V", "mConfiguration", "Landroid/content/res/Configuration;", "onActivityCreated", "", "savedInstanceState", "Landroid/os/Bundle;", "setDialogWindowType", "window", "Landroid/view/Window;", "onViewCreated", al.f19795ah, "Landroid/view/View;", "onDetach", "onAttach", "context", "Landroid/content/Context;", "onConfigurationChanged", "newConfig", "needBlackPreview", "", "updateView", "v", "notifyLayoutChange", "getFragmentId", "", "bgColor", "", "getBgColor", "()I", "enterAnim", "onKey", "dialog", "Landroid/content/DialogInterface;", "keyCode", "event", "Landroid/view/KeyEvent;", "onDismiss", "mDismissCallback", "Lcom/android/camera/fragment/dialog/BaseDialogFragment$DismissCallback;", "setDismissCallback", "dismissCallback", "DismissCallback", "ui-kit_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class BaseDialogFragment extends DialogFragment implements DialogInterface.OnKeyListener {
    private Configuration mConfiguration;
    private a mDismissCallback;

    public interface a {
        void onDismiss();
    }

    public void enterAnim(View view) {
        l.f(view, "view");
    }

    public int getBgColor() {
        return Color.argb(229, 0, 0, 0);
    }

    public String getFragmentId() {
        return "";
    }

    public boolean needBlackPreview() {
        return false;
    }

    public void notifyLayoutChange() {
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        boolean z4;
        super.onActivityCreated(savedInstanceState);
        Dialog dialog = getDialog();
        if (dialog == null || dialog.getWindow() == null) {
            return;
        }
        Window window = dialog.getWindow();
        l.c(window);
        window.setGravity(48);
        window.setLayout(-1, -1);
        setDialogWindowType(window);
        C3366a c3366a = C3366a.f28521a;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        l.e(fragmentActivityRequireActivity, "requireActivity(...)");
        synchronized (c3366a) {
            z4 = false;
            try {
            } catch (Exception e) {
                Log.w("DisplayUtils", "Settings Global getInt error", e);
            }
            boolean z7 = Settings.Global.getInt(fragmentActivityRequireActivity.getContentResolver(), "force_black_v2", 0) == 1;
            C3366a.b = z7;
            if (f.e("ro.miui.notch", 0) == 1) {
                if (!C3366a.b) {
                    z4 = true;
                }
            }
        }
        if (z4) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = Build.VERSION.SDK_INT > 29 ? 3 : 1;
            window.setAttributes(attributes);
        }
        window.setBackgroundDrawable(new ColorDrawable(getBgColor()));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        l.f(context, "context");
        super.onAttach(context);
        this.mConfiguration = new Configuration(context.getResources().getConfiguration());
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public void onConfigurationChanged(Configuration newConfig) {
        l.f(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Configuration configuration = this.mConfiguration;
        if (configuration != null) {
            int iDiff = newConfig.diff(configuration);
            Configuration configuration2 = this.mConfiguration;
            l.c(configuration2);
            configuration2.setTo(newConfig);
            if ((iDiff & 128) == 128 || (iDiff & 2048) == 2048) {
                updateView(getView(), null);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        this.mConfiguration = null;
        super.onDetach();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        l.f(dialog, "dialog");
        super.onDismiss(dialog);
        a aVar = this.mDismissCallback;
        if (aVar != null) {
            aVar.onDismiss();
        }
    }

    public boolean onKey(DialogInterface dialog, int keyCode, KeyEvent event) {
        l.f(dialog, "dialog");
        l.f(event, "event");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        l.f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        updateView(view, savedInstanceState);
        enterAnim(view);
    }

    public void setDialogWindowType(Window window) {
        l.c(window);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.type = 1;
        if (getBgColor() == 0) {
            attributes.dimAmount = 0.0f;
        }
        window.setAttributes(attributes);
    }

    public final void setDismissCallback(a aVar) {
        this.mDismissCallback = aVar;
    }

    public void updateView(View v2, Bundle savedInstanceState) {
    }
}

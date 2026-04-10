package com.xiaomi.camera.upgrade.fragment;

import A.N2;
import Nc.u;
import Tb.d;
import Tb.e;
import Vb.c;
import We.n;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.format.Formatter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.android.camera.log.Log;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.xiaomi.camera.upgrade.UpgradeBean;
import com.xiaomi.camera.upgrade.fragment.UpdateDialogFragment;
import com.xiaomi.onetrack.api.al;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.appcompat.app.AlertController;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001e\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0002J\u0006\u0010\u0014\u001a\u00020\u0012J\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\u0010\u0010\u001b\u001a\u00020\u00122\b\u0010\u001c\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u001d\u001a\u00020\u0012R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/xiaomi/camera/upgrade/fragment/UpdateDialogFragment;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "preferences", "Landroid/content/SharedPreferences;", "getPreferences", "()Landroid/content/SharedPreferences;", "preferences$delegate", "Lkotlin/Lazy;", "mListeners", "Ljava/util/LinkedList;", "Lcom/xiaomi/camera/upgrade/fragment/UpdateDialogFragment$OnDialogButtonClickListener;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreate", "", "removeSelf", "dismissSafely", "initTitleView", al.f19795ah, "Landroid/view/View;", "bean", "Lcom/xiaomi/camera/upgrade/UpgradeBean;", "onDestroy", "addOnDialogButtonClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "release", "OnDialogButtonClickListener", "Companion", "upgrade_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class UpdateDialogFragment extends DialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f18579a = Ag.a.w(new c(this, 0));
    public final LinkedList<a> b = new LinkedList<>();

    public interface a {
        void a(int i10);

        void b(long j10, boolean z4);
    }

    public final void Ma() {
        Dialog dialog = getDialog();
        if (dialog == null || !dialog.isShowing()) {
            return;
        }
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (savedInstanceState == null || !isAdded()) {
            return;
        }
        FragmentManager supportFragmentManager = requireActivity().getSupportFragmentManager();
        l.e(supportFragmentManager, "getSupportFragmentManager(...)");
        supportFragmentManager.beginTransaction().remove(this).commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle savedInstanceState) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(d.dialog_update_title, (ViewGroup) null);
        Parcelable parcelable = requireArguments().getParcelable("key_update_bean");
        l.c(parcelable);
        final UpgradeBean upgradeBean = (UpgradeBean) parcelable;
        boolean z4 = upgradeBean.f18578j;
        String str = upgradeBean.b;
        l.c(viewInflate);
        ImageView imageView = (ImageView) viewInflate.findViewById(Tb.c.update_icon_iv);
        TextView textView = (TextView) viewInflate.findViewById(Tb.c.update_title_tv);
        TextView textView2 = (TextView) viewInflate.findViewById(Tb.c.update_size_tv);
        PackageManager packageManager = requireContext().getPackageManager();
        try {
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(requireContext().getPackageName(), 0);
            l.e(applicationInfo, "getApplicationInfo(...)");
            Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo);
            l.e(applicationIcon, "getApplicationIcon(...)");
            imageView.setImageDrawable(applicationIcon);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("UpdateDialogFragment", N2.g("initTitleView: ", e.getMessage()), new Object[0]);
        }
        long j10 = upgradeBean.f18574f;
        String string = getString(e.update_title);
        l.e(string, "getString(...)");
        String string2 = getString(e.update_apk_size);
        l.e(string2, "getString(...)");
        Context contextRequireContext = requireContext();
        long j11 = upgradeBean.f18576h;
        if (j11 > 0) {
            j10 = j11;
        }
        String str2 = String.format(string2, Arrays.copyOf(new Object[]{Formatter.formatFileSize(contextRequireContext, j10)}, 1));
        textView.setText(string);
        textView.setContentDescription(string);
        textView2.setText(str2);
        textView2.setContentDescription(str2);
        AlertDialog.a aVar = new AlertDialog.a(requireActivity());
        aVar.g(viewInflate);
        aVar.o(str);
        if (!z4) {
            aVar.e(getString(e.update_ignore), false);
        }
        final AlertDialog alertDialogA = aVar.a();
        n nVar = this.f18579a;
        SharedPreferences sharedPreferences = (SharedPreferences) nVar.getValue();
        l.f(sharedPreferences, "<this>");
        SharedPreferences.Editor editor = sharedPreferences.edit();
        l.e(editor, "editor");
        editor.putBoolean("update_is_force", z4);
        editor.apply();
        SharedPreferences sharedPreferences2 = (SharedPreferences) nVar.getValue();
        long j12 = upgradeBean.d;
        l.f(sharedPreferences2, "<this>");
        SharedPreferences.Editor editor2 = sharedPreferences2.edit();
        l.e(editor2, "editor");
        editor2.putLong("update_newest_version_code_long", j12);
        editor2.apply();
        AlertController alertController = alertDialogA.f24554a;
        if (z4) {
            alertController.x(-1, getString(e.update_btn_positive), new u(this, 1));
        } else {
            alertController.x(-1, getString(e.update_btn_positive), new Vb.a(this, 0));
            alertController.x(-2, getString(e.update_btn_negative), new DialogInterface.OnClickListener() { // from class: Vb.b
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    UpdateDialogFragment updateDialogFragment = this.f9036a;
                    SharedPreferences sharedPreferences3 = (SharedPreferences) updateDialogFragment.f18579a.getValue();
                    AlertDialog alertDialog = alertDialogA;
                    boolean zG = alertDialog.g();
                    l.f(sharedPreferences3, "<this>");
                    SharedPreferences.Editor editor3 = sharedPreferences3.edit();
                    l.e(editor3, "editor");
                    editor3.putBoolean("update_is_ignore", zG);
                    editor3.apply();
                    updateDialogFragment.Ma();
                    Iterator<UpdateDialogFragment.a> it = updateDialogFragment.b.iterator();
                    l.e(it, "iterator(...)");
                    while (it.hasNext()) {
                        UpdateDialogFragment.a next = it.next();
                        l.e(next, "next(...)");
                        next.b(upgradeBean.d, alertDialog.g());
                    }
                }
            });
        }
        return alertDialogA;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        LinkedList<a> linkedList = this.b;
        if (linkedList.size() > 0) {
            linkedList.clear();
        }
    }
}

package com.android.camera.fragment.dialog;

import X1.h;
import X1.j;
import Xb.l;
import Xb.m;
import Xb.u;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Point;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentManager;
import com.android.camera.fragment.dialog.RotatableDialogFragment;
import com.android.camera.log.Log;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public class RotatableDialogFragment extends BaseDialogFragment {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14034a;
    public final View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f14035c;
    public Runnable d;
    public Runnable e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Runnable f14036f;

    public RotatableDialogFragment(Context context, View view, Runnable runnable, Runnable runnable2, Runnable runnable3) {
        this.f14034a = context;
        this.b = view;
        this.d = runnable;
        this.e = runnable2;
        this.f14036f = runnable3;
    }

    public final void Ma(FragmentManager fragmentManager) {
        u.c(fragmentManager, getTag());
    }

    public final void hb(int i10, int i11, int i12, int i13, int i14) {
        Bundle bundle = new Bundle();
        bundle.putInt("key_rotate_degree", i10);
        bundle.putInt("key_title_res", i11);
        bundle.putInt("key_message_res", i12);
        bundle.putInt("key_positive_text_res", i13);
        bundle.putInt("key_negative_text_res", i14);
        setArguments(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        Log.d("RotatableDialogFragment", "onCancel", new Object[0]);
        super.onCancel(dialogInterface);
        Runnable runnable = this.f14036f;
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    @NonNull
    public final Dialog onCreateDialog(@Nullable Bundle bundle) {
        View decorView;
        ViewTreeObserver viewTreeObserver;
        Log.d("RotatableDialogFragment", "onCreateDialog", new Object[0]);
        Bundle arguments = getArguments();
        if (arguments == null) {
            throw new IllegalArgumentException("args is null");
        }
        final int i10 = arguments.getInt("key_rotate_degree", 0);
        h hVar = new h(this, 0);
        m mVar = new m();
        mVar.f10128a = hVar;
        mVar.b = null;
        int i11 = arguments.getInt("key_title_res", -1);
        int i12 = arguments.getInt("key_message_res", -1);
        int i13 = arguments.getInt("key_positive_text_res", -1);
        int i14 = arguments.getInt("key_negative_text_res", -1);
        AlertDialog.a aVar = new AlertDialog.a(this.f14034a);
        if (i11 != -1) {
            aVar.H(i11);
        }
        if (i12 != -1) {
            aVar.n(i12);
        }
        View view = this.b;
        if (view != null) {
            aVar.K(view);
        }
        if (i13 != -1) {
            aVar.B(i13, mVar);
        }
        if (i14 != -1) {
            aVar.s(i14, mVar);
        }
        aVar.d(true);
        aVar.w(mVar);
        aVar.z(new j());
        final AlertDialog alertDialogA = aVar.a();
        Window window = alertDialogA.getWindow();
        if (window != null && (decorView = window.getDecorView()) != null && (viewTreeObserver = decorView.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnWindowAttachListener(new l(mVar));
        }
        alertDialogA.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X1.i
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                float f10;
                float f11;
                RotatableDialogFragment rotatableDialogFragment = this.f10024a;
                rotatableDialogFragment.getClass();
                Window window2 = alertDialogA.getWindow();
                if (window2 == null) {
                    Log.e("RotatableDialogFragment", "window is null.", new Object[0]);
                    return;
                }
                rotatableDialogFragment.f14035c = window2.findViewById(R.id.content);
                Log.i("RotatableDialogFragment", "content view width = " + rotatableDialogFragment.f14035c.getWidth() + " height = " + rotatableDialogFragment.f14035c.getHeight(), new Object[0]);
                StringBuilder sb2 = new StringBuilder("setRotation rotation = ");
                int i15 = i10;
                sb2.append(i15);
                Log.d("RotatableDialogFragment", sb2.toString(), new Object[0]);
                if (i15 == -1) {
                    return;
                }
                View view2 = rotatableDialogFragment.f14035c;
                if (view2 == null) {
                    Log.e("RotatableDialogFragment", "content view is null.", new Object[0]);
                    return;
                }
                Point point = new Point();
                Context context = view2.getContext();
                if (Build.VERSION.SDK_INT >= 30) {
                    WindowMetrics currentWindowMetrics = ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics();
                    point.x = currentWindowMetrics.getBounds().width();
                    point.y = currentWindowMetrics.getBounds().height();
                } else {
                    View rootView = view2.getRootView();
                    point.x = rootView.getMeasuredWidth();
                    point.y = rootView.getMeasuredHeight();
                }
                Log.i("RotatableDialogFragment", "window size = " + point, new Object[0]);
                if (rotatableDialogFragment.getDialog() == null) {
                    Log.e("RotatableDialogFragment", "dialog is null.", new Object[0]);
                    return;
                }
                Window window3 = rotatableDialogFragment.getDialog().getWindow();
                if (window3 == null) {
                    Log.e("RotatableDialogFragment", "window is null.", new Object[0]);
                    return;
                }
                window3.setLayout(-1, -1);
                ViewGroup.LayoutParams layoutParams = rotatableDialogFragment.f14035c.getLayoutParams();
                if (i15 == 90) {
                    int i16 = point.y;
                    layoutParams.width = i16;
                    int i17 = point.x;
                    layoutParams.height = i17;
                    float f12 = i17;
                    float f13 = i16;
                    f10 = (f12 - f13) / 2.0f;
                    f11 = (f13 - f12) / 2.0f;
                    rotatableDialogFragment.f14035c.setTranslationX(f10);
                    rotatableDialogFragment.f14035c.setTranslationY(f11);
                } else {
                    f10 = 0.0f;
                    f11 = 0.0f;
                }
                Log.i("RotatableDialogFragment", "offsetX = " + f10 + " offsetY = " + f11, new Object[0]);
                rotatableDialogFragment.f14035c.setLayoutParams(layoutParams);
                rotatableDialogFragment.f14035c.setRotation((float) i15);
            }
        });
        return alertDialogA;
    }

    @Override // com.android.camera.fragment.dialog.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        Log.d("RotatableDialogFragment", "onDetach", new Object[0]);
        super.onDetach();
        this.d = null;
        this.e = null;
        this.f14036f = null;
    }
}

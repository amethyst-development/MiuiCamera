package com.android.camera.ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.camera.R;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 {

    @SuppressLint({"StaticFieldLeak"})
    public static f0 e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f16912a;
    public RotateLayout b;
    public final a d = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f16913c = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            f0 f0Var = f0.this;
            Yb.e.c(new Yb.a(0L, (Ui.j) null, new View[]{f0Var.b}, 7), false);
            f0Var.f16912a.removeView(f0Var.b);
            f0Var.b = null;
            f0.e = null;
        }
    }

    public f0(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        this.f16912a = viewGroup;
        this.b = (RotateLayout) activity.getLayoutInflater().inflate(R.layout.em2, viewGroup).findViewById(R.id.rotate_toast);
    }

    public static f0 a(Activity activity) {
        if (e == null) {
            e = new f0(activity);
        }
        return e;
    }

    public final void b(int i10, int i11, String str, long j10) {
        a aVar = this.d;
        Handler handler = this.f16913c;
        if (str == null) {
            handler.removeCallbacks(aVar);
            handler.post(aVar);
            return;
        }
        ((TextView) this.b.findViewById(R.id.message)).setText(str);
        RotateLayout rotateLayout = this.b;
        int i12 = i10 % CosmeticMirrorModule.SEEKBAR_ANIMATION_DELAY;
        if (rotateLayout.f16512a != i12) {
            rotateLayout.f16512a = i12;
            rotateLayout.requestLayout();
        }
        this.b.setVisibility(0);
        if (i11 == 48) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams.gravity = 49;
            layoutParams.topMargin = C3294f.f28100f / 6;
            layoutParams.leftMargin = 0;
        } else if (i11 == 80) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams2.gravity = 81;
            layoutParams2.bottomMargin = C3294f.f28100f / 6;
            layoutParams2.leftMargin = 0;
        } else if (i11 == 8388611) {
            FrameLayout.LayoutParams layoutParams3 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams3.gravity = 16;
            layoutParams3.leftMargin = C3294f.f28101g / 6;
            layoutParams3.bottomMargin = 0;
        } else if (i11 == 8388613) {
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams4.gravity = 8388629;
            layoutParams4.rightMargin = C3294f.f28101g / 6;
            layoutParams4.bottomMargin = 0;
        } else {
            FrameLayout.LayoutParams layoutParams5 = (FrameLayout.LayoutParams) this.b.getLayoutParams();
            layoutParams5.gravity = 17;
            layoutParams5.bottomMargin = 0;
            layoutParams5.leftMargin = 0;
        }
        handler.removeCallbacks(aVar);
        handler.postDelayed(aVar, j10);
    }
}

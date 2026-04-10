package com.android.camera.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.dialog.StatefulEditText;

/* JADX INFO: loaded from: classes.dex */
public final class MarkTextEditDialogBinding implements ViewBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f12841a;

    @NonNull
    public final StatefulEditText b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f12842c;

    @NonNull
    public final ImageView d;

    @NonNull
    public final FrameLayout e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final FrameLayout f12843f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f12844g;

    public MarkTextEditDialogBinding(@NonNull LinearLayout linearLayout, @NonNull StatefulEditText statefulEditText, @NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout2) {
        this.f12841a = linearLayout;
        this.b = statefulEditText;
        this.f12842c = constraintLayout;
        this.d = imageView;
        this.e = frameLayout;
        this.f12843f = frameLayout2;
        this.f12844g = linearLayout2;
    }

    @Override // androidx.viewbinding.ViewBinding
    @NonNull
    public final View getRoot() {
        return this.f12841a;
    }
}

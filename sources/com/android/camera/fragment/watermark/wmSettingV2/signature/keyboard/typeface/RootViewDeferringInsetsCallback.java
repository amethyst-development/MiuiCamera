package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface;

import A.C0644w3;
import Q2.f;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import com.android.camera.log.Log;
import com.xiaomi.onetrack.api.al;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u001e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00102\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00190\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/typeface/RootViewDeferringInsetsCallback;", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "Landroidx/core/view/OnApplyWindowInsetsListener;", "persistentInsetTypes", "", "deferredInsetTypes", "imeChangeListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/typeface/ImeChangeListener;", "<init>", "(IILcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/typeface/ImeChangeListener;)V", "getPersistentInsetTypes", "()I", "getDeferredInsetTypes", al.f19795ah, "Landroid/view/View;", "lastWindowInsets", "Landroidx/core/view/WindowInsetsCompat;", "deferredInsets", "", "onApplyWindowInsets", "v", "windowInsets", "onPrepare", "", "animation", "Landroidx/core/view/WindowInsetsAnimationCompat;", "onProgress", "insets", "runningAnims", "", "onEnd", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RootViewDeferringInsetsCallback extends WindowInsetsAnimationCompat.Callback implements OnApplyWindowInsetsListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15353a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f15354c;
    public View d;
    public WindowInsetsCompat e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f15355f;

    public RootViewDeferringInsetsCallback(int i10, int i11, f fVar) {
        super(1);
        this.f15353a = i10;
        this.b = i11;
        this.f15354c = fVar;
        if ((i10 & i11) != 0) {
            throw new IllegalArgumentException("persistentInsetTypes and deferredInsetTypes can not contain any of  same WindowInsetsCompat.Type values");
        }
    }

    @Override // androidx.core.view.OnApplyWindowInsetsListener
    public final WindowInsetsCompat onApplyWindowInsets(View v2, WindowInsetsCompat windowInsets) {
        l.f(v2, "v");
        l.f(windowInsets, "windowInsets");
        this.d = v2;
        this.e = windowInsets;
        boolean z4 = this.f15355f;
        int i10 = this.f15353a;
        if (!z4) {
            i10 |= this.b;
        }
        Insets insets = windowInsets.getInsets(i10);
        l.e(insets, "getInsets(...)");
        f fVar = this.f15354c;
        if (fVar != null) {
            fVar.getClass();
            fVar.a(insets.bottom);
            Log.d("TextEditDialog", C0644w3.i("onImeInsetsChanged,imeInsets.bottom: ", insets.bottom), new Object[0]);
        }
        WindowInsetsCompat CONSUMED = WindowInsetsCompat.CONSUMED;
        l.e(CONSUMED, "CONSUMED");
        return CONSUMED;
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final void onEnd(WindowInsetsAnimationCompat animation) {
        View view;
        l.f(animation, "animation");
        if (!this.f15355f || (animation.getTypeMask() & this.b) == 0) {
            return;
        }
        this.f15355f = false;
        WindowInsetsCompat windowInsetsCompat = this.e;
        if (windowInsetsCompat == null || (view = this.d) == null) {
            return;
        }
        l.c(windowInsetsCompat);
        ViewCompat.dispatchApplyWindowInsets(view, windowInsetsCompat);
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final void onPrepare(WindowInsetsAnimationCompat animation) {
        l.f(animation, "animation");
        if ((animation.getTypeMask() & this.b) != 0) {
            this.f15355f = true;
        }
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnims) {
        l.f(insets, "insets");
        l.f(runningAnims, "runningAnims");
        return insets;
    }
}

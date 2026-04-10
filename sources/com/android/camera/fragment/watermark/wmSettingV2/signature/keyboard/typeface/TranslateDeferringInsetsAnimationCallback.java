package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.typeface;

import Q2.f;
import androidx.core.graphics.Insets;
import androidx.core.view.WindowInsetsAnimationCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/typeface/TranslateDeferringInsetsAnimationCallback;", "Landroidx/core/view/WindowInsetsAnimationCompat$Callback;", "persistentInsetTypes", "", "deferredInsetTypes", "dispatchMode", "keyboardHeightChangeListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/typeface/ImeChangeListener;", "<init>", "(IIILcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/typeface/ImeChangeListener;)V", "getPersistentInsetTypes", "()I", "getDeferredInsetTypes", "onProgress", "Landroidx/core/view/WindowInsetsCompat;", "insets", "runningAnimations", "", "Landroidx/core/view/WindowInsetsAnimationCompat;", "onEnd", "", "animation", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TranslateDeferringInsetsAnimationCallback extends WindowInsetsAnimationCompat.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f15357a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f15358c;

    public TranslateDeferringInsetsAnimationCallback(int i10, int i11, f fVar) {
        super(1);
        this.f15357a = i10;
        this.b = i11;
        this.f15358c = fVar;
        if ((i10 & i11) != 0) {
            throw new IllegalArgumentException("persistentInsetTypes and deferredInsetTypes can not contain any of  same WindowInsetsCompat.Type values");
        }
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final void onEnd(WindowInsetsAnimationCompat animation) {
        l.f(animation, "animation");
    }

    @Override // androidx.core.view.WindowInsetsAnimationCompat.Callback
    public final WindowInsetsCompat onProgress(WindowInsetsCompat insets, List<WindowInsetsAnimationCompat> runningAnimations) {
        l.f(insets, "insets");
        l.f(runningAnimations, "runningAnimations");
        Insets insets2 = insets.getInsets(this.b);
        l.e(insets2, "getInsets(...)");
        Insets insets3 = insets.getInsets(this.f15357a);
        l.e(insets3, "getInsets(...)");
        Insets insetsMax = Insets.max(Insets.subtract(insets2, insets3), Insets.NONE);
        l.e(insetsMax, "let(...)");
        f fVar = this.f15358c;
        if (fVar != null) {
            fVar.a(insetsMax.bottom - insetsMax.top);
        }
        return insets;
    }
}

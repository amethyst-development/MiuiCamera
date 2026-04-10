package com.android.camera2.compat.theme.common;

import O1.r;
import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import b0.C1289b0;
import b0.U0;
import com.android.camera.R;
import com.android.camera.fragment.manually.adapter.i;
import com.android.camera.fragment.manually.adapter.k;
import com.android.camera.ui.ColorImageView;
import com.android.camera.ui.J;
import com.android.camera.ui.ZoomViewMM;
import com.android.camera.ui.s0;
import com.android.camera2.compat.theme.custom.mm.beauty.ExtraSliderBeautyLevelAdapterMM;
import i2.InterfaceC2752h;
import i2.InterfaceC2753i;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import s5.C3316a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J(\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J(\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J(\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J(\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J(\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J(\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J \u0010\u0018\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J2\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000e\u001a\u00020\u0017H\u0016J \u0010\u001e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000e\u001a\u00020\u0017H\u0016¨\u0006\u001f"}, d2 = {"Lcom/android/camera2/compat/theme/common/MiThemeOperationSeekbar;", "Lcom/android/camera2/compat/theme/common/MiThemeOperationSeekbarInterface;", "<init>", "()V", "getSeekbarDecoration", "Lcom/android/camera/ui/TickSeekbarDecoration;", "context", "Landroid/content/Context;", "getWBSeekbarAdapter", "Lcom/android/camera/ui/ISeekAdapter;", "data", "Lcom/android/camera/data/data/ComponentData;", "mCurrentMode", "", "manuallyListener", "Lcom/android/camera/fragment/manually/ManuallyListener;", "getExtraHorizontalSeekbarAdapter", "getFocusSeekbarAdapter", "getApertureSeekbarAdapter1", "getApertureSeekbarAdapter", "getDepthSeekbarAdapter", "componentConfigStreet", "Lcom/android/camera/data/data/config/ComponentConfigStreet;", "Lcom/android/camera/fragment/manually/ZoomValueListener;", "getBeautyLevelSeekbarAdapter", "currentValue", "", "getFnumberSeekbarAdapter", "moduleId", "fNumber", "getExtraSliderAudioAdapter", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"InflateParams"})
public final class MiThemeOperationSeekbar implements MiThemeOperationSeekbarInterface {
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public J getApertureSeekbarAdapter(Context context, com.android.camera.data.data.c data, int i10, InterfaceC2752h manuallyListener) {
        l.f(context, "context");
        l.f(data, "data");
        l.f(manuallyListener, "manuallyListener");
        return new com.android.camera.fragment.manually.adapter.e(context, data, i10, manuallyListener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public J getApertureSeekbarAdapter1(Context context, com.android.camera.data.data.c data, int i10, InterfaceC2752h manuallyListener) {
        l.f(context, "context");
        l.f(data, "data");
        l.f(manuallyListener, "manuallyListener");
        return new com.android.camera.fragment.manually.adapter.d(context, data, i10, manuallyListener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public J getBeautyLevelSeekbarAdapter(Context context, String currentValue, InterfaceC2753i manuallyListener) {
        l.f(context, "context");
        l.f(currentValue, "currentValue");
        l.f(manuallyListener, "manuallyListener");
        return new ExtraSliderBeautyLevelAdapterMM(context, currentValue, manuallyListener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public J getDepthSeekbarAdapter(Context context, C1289b0 componentConfigStreet, int i10, InterfaceC2753i manuallyListener) {
        l.f(context, "context");
        l.f(componentConfigStreet, "componentConfigStreet");
        l.f(manuallyListener, "manuallyListener");
        return new r(context, componentConfigStreet, i10, manuallyListener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public J getExtraHorizontalSeekbarAdapter(Context context, com.android.camera.data.data.c data, int i10, InterfaceC2752h manuallyListener) {
        l.f(context, "context");
        l.f(data, "data");
        l.f(manuallyListener, "manuallyListener");
        return new k(context, data, i10, manuallyListener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public J getExtraSliderAudioAdapter(Context context, String currentValue, InterfaceC2753i manuallyListener) {
        l.f(context, "context");
        l.f(currentValue, "currentValue");
        l.f(manuallyListener, "manuallyListener");
        Y1.b bVar = new Y1.b(context, currentValue, manuallyListener);
        bVar.initStyle(context);
        return bVar;
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public J getFnumberSeekbarAdapter(Context context, int i10, com.android.camera.data.data.c data, String str, InterfaceC2753i manuallyListener) {
        l.f(context, "context");
        l.f(data, "data");
        l.f(manuallyListener, "manuallyListener");
        return new d2.c(context, data, str, manuallyListener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public J getFocusSeekbarAdapter(Context context, com.android.camera.data.data.c data, int i10, InterfaceC2752h manuallyListener) {
        l.f(context, "context");
        l.f(data, "data");
        l.f(manuallyListener, "manuallyListener");
        return new i(context, data, i10, manuallyListener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public int getSeekbarAutoButtonGravity() {
        return super.getSeekbarAutoButtonGravity();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public int getSeekbarAutoSelectButtonId() {
        return super.getSeekbarAutoSelectButtonId();
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public int getSeekbarButtonId(int i10) {
        return super.getSeekbarButtonId(i10);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public J getWBSeekbarAdapter(Context context, com.android.camera.data.data.c data, int i10, InterfaceC2752h manuallyListener) {
        l.f(context, "context");
        l.f(data, "data");
        l.f(manuallyListener, "manuallyListener");
        return new com.android.camera.fragment.manually.adapter.f(context, (U0) data, i10, manuallyListener);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public void setSeekbarButtonBackground(ColorImageView colorImageView, C3316a c3316a) {
        super.setSeekbarButtonBackground(colorImageView, c3316a);
    }

    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public void setSlideViewPadding(View view, int i10, int i11, int i12, int i13) {
        super.setSlideViewPadding(view, i10, i11, i12, i13);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getSeekbarDecoration(Landroid/content/Context;)Lcom/android/camera/ui/K; */
    @Override // com.android.camera2.compat.theme.common.MiThemeOperationSeekbarInterface
    public s0 getSeekbarDecoration(Context context) {
        l.f(context, "context");
        s0 s0Var = new s0();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.combine_slide_view, (ViewGroup) null);
        l.d(viewInflate, "null cannot be cast to non-null type com.android.camera.ui.ZoomViewMM");
        s0Var.f16987a = (ZoomViewMM) viewInflate;
        return s0Var;
    }
}

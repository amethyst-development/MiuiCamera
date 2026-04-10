package com.android.camera.ui.privacylogo;

import Sb.d;
import Xb.I;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes2.dex */
public class PrivacyLogoView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f16980a;
    public boolean b;

    public PrivacyLogoView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @DrawableRes
    private int getPrivacyLogoResId() {
        return !this.f16980a ? (this.b || I.c(getContext())) ? d.ic_privacy_logo_night : d.ic_privacy_logo : (this.b || I.c(getContext())) ? d.ic_privacy_logo_global_night : d.ic_privacy_logo_global;
    }

    public void setAlwaysUseNightLogo(boolean z4) {
        this.b = z4;
        setImageResource(getPrivacyLogoResId());
    }

    public void setUseGlobalIcon(boolean z4) {
        this.f16980a = z4;
    }
}

package com.android.camera.fragment.watermark.wmSettingV2.preference;

import I2.InterfaceC0884a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.google.android.material.slider.Slider;
import com.xiaomi.cam.watermark.b;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import n9.C3012E;
import n9.I;
import xc.C3634a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\u000e\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u000eR\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/preference/WmScaledSliderPreference;", "Landroidx/preference/Preference;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mWmTextTransparencySlider", "Lcom/google/android/material/slider/Slider;", "mOnWmSettingPreviewListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;", "isInit", "", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "setSliderOnChangeListener", "initReferenceCheckState", "setOnWmSettingPreviewListener", "onWmSettingPreviewListener", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmScaledSliderPreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Slider f15251a;
    public InterfaceC0884a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15252c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WmScaledSliderPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        l.f(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        I i10;
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        if (this.f15252c) {
            return;
        }
        this.f15252c = true;
        View viewFindViewById = holder.findViewById(R.id.wm_text_size_slider);
        l.d(viewFindViewById, "null cannot be cast to non-null type com.google.android.material.slider.Slider");
        Slider slider = (Slider) viewFindViewById;
        this.f15251a = slider;
        slider.setCustomThumbDrawable(R.drawable.bg_wm_slider_thumb_view);
        if (getParent() == null) {
            holder.findViewById(R.id.xv).setVisibility(4);
        } else {
            PreferenceGroup parent = getParent();
            l.c(parent);
            int preferenceCount = parent.getPreferenceCount();
            int i11 = 0;
            while (true) {
                if (i11 >= preferenceCount) {
                    i11 = -1;
                    break;
                }
                PreferenceGroup parent2 = getParent();
                l.c(parent2);
                Preference preference = parent2.getPreference(i11);
                l.e(preference, "getPreference(...)");
                if (preference.equals(this)) {
                    break;
                } else {
                    i11++;
                }
            }
            PreferenceGroup parent3 = getParent();
            l.c(parent3);
            if (i11 == parent3.getPreferenceCount() - 1) {
            }
        }
        b bVarA = C3012E.f26691a.a();
        Float fValueOf = (bVarA == null || (i10 = bVarA.f18248f) == null) ? null : Float.valueOf(i10.g());
        if (fValueOf != null) {
            Slider slider2 = this.f15251a;
            if (slider2 == null) {
                l.n("mWmTextTransparencySlider");
                throw null;
            }
            slider2.setValue(fValueOf.floatValue());
        }
        Slider slider3 = this.f15251a;
        if (slider3 != null) {
            slider3.addOnChangeListener(new Slider.OnChangeListener() { // from class: L2.h
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Method merged with bridge method: onValueChange(Ljava/lang/Object;FZ)V */
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.android.material.slider.Slider.OnChangeListener, com.google.android.material.slider.BaseOnChangeListener
                public final void onValueChange(Slider slider4, float f10, boolean z4) {
                    com.xiaomi.cam.watermark.b bVarA2;
                    C3634a c3634a;
                    kotlin.jvm.internal.l.f(slider4, "slider");
                    C3012E c3012e = C3012E.f26691a;
                    com.xiaomi.cam.watermark.b bVarA3 = c3012e.a();
                    if (bVarA3 != null) {
                        bVarA3.c0(f10);
                    }
                    InterfaceC0884a interfaceC0884a = this.f4635a.b;
                    if (interfaceC0884a != null) {
                        interfaceC0884a.T4(true);
                    }
                    String str = f10 == 0.9f ? "content_size_small" : f10 == 1.0f ? "content_size_medium" : f10 == 1.1f ? "content_size_large" : "none";
                    if (str.equals("none") || (bVarA2 = c3012e.a()) == null || (c3634a = bVarA2.l().f28812c) == null) {
                        return;
                    }
                    G4.a.h(str, c3634a.a());
                }
            });
        } else {
            l.n("mWmTextTransparencySlider");
            throw null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public WmScaledSliderPreference(Context context, AttributeSet attributeSet, int i10) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0, R.attr.amj);
        setLayoutResource(R.layout.enr);
    }
}

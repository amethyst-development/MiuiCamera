package com.android.camera.fragment.watermark.wmSettingV2.preference;

import I2.InterfaceC0884a;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.Preference;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.google.android.material.slider.Slider;
import com.xiaomi.cam.watermark.b;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import n9.C3012E;
import n9.I;
import xc.C3634a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\u000e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0011R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/preference/WmTransparencySliderPreference;", "Landroidx/preference/Preference;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mWmTextTransparencySlider", "Lcom/google/android/material/slider/Slider;", "mSliderStartTx", "Landroid/widget/TextView;", "mSliderEndTx", "mOnWmSettingPreviewListener", "Lcom/android/camera/fragment/watermark/wmSettingV2/OnWmSettingPreviewListener;", "isInit", "", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "setSliderOnChangeListener", "initReferenceCheckState", "setOnWmSettingPreviewListener", "onWmSettingPreviewListener", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmTransparencySliderPreference extends Preference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Slider f15262a;
    public InterfaceC0884a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f15263c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WmTransparencySliderPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        l.f(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00c4  */
    @Override // androidx.preference.Preference
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        I i10;
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        if (this.f15263c) {
            return;
        }
        this.f15263c = true;
        View viewFindViewById = holder.findViewById(R.id.slider_start_tx);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        String string = getContext().getString(R.string.gi7);
        l.e(string, "getString(...)");
        int i11 = 0;
        ((TextView) viewFindViewById).setText(String.format(string, Arrays.copyOf(new Object[]{0}, 1)));
        View viewFindViewById2 = holder.findViewById(R.id.slider_end_tx);
        l.d(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        String string2 = getContext().getString(R.string.gi6);
        l.e(string2, "getString(...)");
        ((TextView) viewFindViewById2).setText(String.format(string2, Arrays.copyOf(new Object[]{100}, 1)));
        View viewFindViewById3 = holder.findViewById(R.id.wm_text_transparency_slider);
        l.d(viewFindViewById3, "null cannot be cast to non-null type com.google.android.material.slider.Slider");
        Slider slider = (Slider) viewFindViewById3;
        this.f15262a = slider;
        slider.setCustomThumbDrawable(R.drawable.bg_wm_slider_thumb_view);
        if (getParent() == null) {
            holder.findViewById(R.id.xv).setVisibility(4);
        } else {
            PreferenceGroup parent = getParent();
            l.c(parent);
            int preferenceCount = parent.getPreferenceCount();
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
        Float fValueOf = (bVarA == null || (i10 = bVarA.f18248f) == null) ? null : Float.valueOf(i10.r());
        if (fValueOf != null) {
            Slider slider2 = this.f15262a;
            if (slider2 == null) {
                l.n("mWmTextTransparencySlider");
                throw null;
            }
            slider2.setValue(fValueOf.floatValue() * 100);
        }
        Slider slider3 = this.f15262a;
        if (slider3 != null) {
            slider3.addOnChangeListener(new Slider.OnChangeListener() { // from class: L2.q
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX DEBUG: Method merged with bridge method: onValueChange(Ljava/lang/Object;FZ)V */
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.google.android.material.slider.Slider.OnChangeListener, com.google.android.material.slider.BaseOnChangeListener
                public final void onValueChange(Slider slider4, float f10, boolean z4) {
                    C3634a c3634a;
                    kotlin.jvm.internal.l.f(slider4, "slider");
                    C3012E c3012e = C3012E.f26691a;
                    com.xiaomi.cam.watermark.b bVarA2 = c3012e.a();
                    if (bVarA2 != null) {
                        bVarA2.b0(f10 / 100);
                    }
                    InterfaceC0884a interfaceC0884a = this.f4643a.b;
                    if (interfaceC0884a != null) {
                        interfaceC0884a.T4(true);
                    }
                    com.xiaomi.cam.watermark.b bVarA3 = c3012e.a();
                    if (bVarA3 == null || (c3634a = bVarA3.l().f28812c) == null) {
                        return;
                    }
                    G4.a.h("transparency_" + f10, c3634a.a());
                }
            });
        } else {
            l.n("mWmTextTransparencySlider");
            throw null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public WmTransparencySliderPreference(Context context, AttributeSet attributeSet, int i10) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0, R.attr.amj);
        setLayoutResource(R.layout.ens);
    }
}

package com.android.camera.preferences.tintcolor;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.xiaomi.camera.basic.Global;
import g6.C2634a;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import s0.C3294f;
import vi.q;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\bH\u0002J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\bJ\b\u0010\u001b\u001a\u00020\bH\u0007R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/android/camera/preferences/tintcolor/TintColorPreviewPreference;", "Landroidx/preference/Preference;", "Lmiuix/preference/PreferenceStyle;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "previewIV", "Landroid/widget/ImageView;", "selectedModeTV", "Lcom/android/camera/ui/StrokeAdaptiveTextView;", "tintColor", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "isTouchAnimationEnable", "", "enabledCardStyle", "isFoldScreen", "updatePreview", "updateTintColor", "getPreviewDrawable", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TintColorPreviewPreference extends Preference implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ImageView f15859a;
    public StrokeAdaptiveTextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f15860c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TintColorPreviewPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        l.f(context, "context");
    }

    @Override // vi.InterfaceC3562b
    public final boolean a() {
        return false;
    }

    @Override // vi.q
    public final boolean f() {
        return false;
    }

    public final void h(int i10) {
        int i11;
        if (this.f15859a != null) {
            Context context = getContext();
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            c3593b.getClass();
            if (!C3594c.d() || C3294f.s()) {
                c3593b.getClass();
                i11 = C3594c.f29859c ? R.drawable.preference_tint_color_preview_normal_pad : c3593b.v1() ? R.drawable.preference_tint_color_preview_leica : R.drawable.preference_tint_color_preview_normal;
            } else {
                i11 = R.drawable.preference_tint_color_preview_leica_fold;
            }
            Drawable drawable = ContextCompat.getDrawable(context, i11);
            l.d(drawable, "null cannot be cast to non-null type android.graphics.drawable.LayerDrawable");
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(R.id.tint_color_preview_highlight);
            Drawable drawableFindDrawableByLayerId2 = layerDrawable.findDrawableByLayerId(R.id.tint_color_preview_ev);
            if (drawableFindDrawableByLayerId2 != null && !c3593b.e.b6()) {
                drawableFindDrawableByLayerId2.setTint(Global.getApplication().getColor(R.color.transparent));
            }
            if (drawableFindDrawableByLayerId != null) {
                drawableFindDrawableByLayerId.setTint(i10);
            }
            ImageView imageView = this.f15859a;
            if (imageView == null) {
                l.n("previewIV");
                throw null;
            }
            imageView.setImageDrawable(layerDrawable);
        }
        StrokeAdaptiveTextView strokeAdaptiveTextView = this.b;
        if (strokeAdaptiveTextView != null) {
            strokeAdaptiveTextView.setTextColor(i10);
        }
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        View viewFindViewById = holder.findViewById(R.id.tint_color_preview);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.f15859a = (ImageView) viewFindViewById;
        View viewFindViewById2 = holder.findViewById(R.id.tint_color_mode_selected);
        l.d(viewFindViewById2, "null cannot be cast to non-null type com.android.camera.ui.StrokeAdaptiveTextView");
        StrokeAdaptiveTextView strokeAdaptiveTextView = (StrokeAdaptiveTextView) viewFindViewById2;
        this.b = strokeAdaptiveTextView;
        C2634a.g(strokeAdaptiveTextView);
        View viewFindViewById3 = holder.findViewById(R.id.tint_color_mode_video);
        l.d(viewFindViewById3, "null cannot be cast to non-null type com.android.camera.ui.StrokeAdaptiveTextView");
        C2634a.g((StrokeAdaptiveTextView) viewFindViewById3);
        View viewFindViewById4 = holder.findViewById(R.id.tint_color_mode_portrait);
        l.d(viewFindViewById4, "null cannot be cast to non-null type com.android.camera.ui.StrokeAdaptiveTextView");
        C2634a.g((StrokeAdaptiveTextView) viewFindViewById4);
        h(this.f15860c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public TintColorPreviewPreference(Context context, AttributeSet attributeSet, int i10) {
        int i11;
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0, R.attr.amj);
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if (!C3594c.d() || C3294f.s()) {
            c3593b.getClass();
            i11 = C3594c.f29859c ? R.layout.efr : R.layout.efp;
        } else {
            i11 = R.layout.efq;
        }
        setLayoutResource(i11);
    }
}

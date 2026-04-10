package com.xiaomi.camera.upgrade.preference;

import Tb.c;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.preference.TextPreference;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00112\b\b\u0001\u0010\u0015\u001a\u00020\u0007J\u0010\u0010\u0016\u001a\u00020\u00112\b\b\u0001\u0010\u0015\u001a\u00020\u0007J\u000e\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u000fJ\u000e\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\u0007R\u000e\u0010\n\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/xiaomi/camera/upgrade/preference/DrawablePreference;", "Lmiuix/preference/TextPreference;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mTextColor", "mDrawable", "Landroid/graphics/drawable/Drawable;", "mDrawablePadding", "mShowDrawable", "", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "setTextColor", "resId", "setDrawable", "setDrawableDisplay", "b", "setDrawablePadding", "padding", "upgrade_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DrawablePreference extends TextPreference {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f18580h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawablePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        l.f(context, "context");
    }

    @Override // miuix.preference.TextPreference, miuix.preference.BasePreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        View itemView = holder.itemView;
        l.e(itemView, "itemView");
        TextView textView = (TextView) itemView.findViewById(c.text_right);
        if (textView != null) {
            TextPreference.a aVar = this.f26381g;
            CharSequence charSequenceA = aVar != null ? aVar.a() : this.f26380f;
            l.e(charSequenceA, "getText(...)");
            if (TextUtils.isEmpty(charSequenceA)) {
                textView.setVisibility(8);
                return;
            }
            textView.setText(charSequenceA);
            textView.setContentDescription(charSequenceA);
            textView.setTypeface(Typeface.create("mipro-medium", 0));
            textView.setVisibility(0);
            if (this.f18580h != 0) {
                textView.setTextColor(getContext().getColor(this.f18580h));
            }
            textView.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public DrawablePreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0);
    }
}

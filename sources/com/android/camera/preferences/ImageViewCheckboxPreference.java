package com.android.camera.preferences;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/android/camera/preferences/ImageViewCheckboxPreference;", "Lcom/android/camera/preferences/VerticalCheckBoxPreference;", "context", "Landroid/content/Context;", "imageResId", "", "<init>", "(Landroid/content/Context;I)V", "imageView", "Landroid/widget/ImageView;", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ImageViewCheckboxPreference extends VerticalCheckBoxPreference {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f15846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f15847h;

    public static final class a extends View.AccessibilityDelegate {
        @Override // android.view.View.AccessibilityDelegate
        public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
            l.f(host, "host");
            l.f(info, "info");
            super.onInitializeAccessibilityNodeInfo(host, info);
            info.setVisibleToUser(false);
            info.setImportantForAccessibility(false);
            info.setParent(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImageViewCheckboxPreference(FragmentActivity context, int i10) {
        super(context, null);
        l.f(context, "context");
        this.f15846g = i10;
        setWidgetLayoutResource(R.layout.elk);
    }

    @Override // com.android.camera.preferences.VerticalCheckBoxPreference, miuix.preference.CheckBoxPreference, miuix.preference.BaseCheckBoxPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        View viewFindViewById = holder.findViewById(android.R.id.widget_frame);
        if (viewFindViewById != null) {
            viewFindViewById.setImportantForAccessibility(4);
            viewFindViewById.setContentDescription(null);
            viewFindViewById.setFocusable(false);
            viewFindViewById.setClickable(false);
            viewFindViewById.setAccessibilityDelegate(new a());
        }
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.imageView);
        this.f15847h = imageView;
        int i10 = this.f15846g;
        if (imageView != null ? l.a(imageView.getTag(), Integer.valueOf(i10)) : false) {
            return;
        }
        ImageView imageView2 = this.f15847h;
        if (imageView2 != null) {
            imageView2.setImageResource(i10);
        }
        ImageView imageView3 = this.f15847h;
        if (imageView3 != null) {
            imageView3.setTag(Integer.valueOf(i10));
        }
    }
}

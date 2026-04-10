package com.android.camera.fragment.watermark.wmSettingV2.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import com.android.camera.R;
import com.xiaomi.cam.watermark.b;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import miuix.preference.BasePreference;
import n9.C3012E;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/preference/WmProviderPreference;", "Lmiuix/preference/BasePreference;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "mWmProviderText", "Landroid/widget/TextView;", "onBindViewHolder", "", "holder", "Landroidx/preference/PreferenceViewHolder;", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WmProviderPreference extends BasePreference {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f15246f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WmProviderPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        l.f(context, "context");
    }

    @Override // miuix.preference.BasePreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder holder) {
        l.f(holder, "holder");
        super.onBindViewHolder(holder);
        View viewFindViewById = holder.findViewById(R.id.watermark_provider_tx);
        l.d(viewFindViewById, "null cannot be cast to non-null type android.widget.TextView");
        this.f15246f = (TextView) viewFindViewById;
        b bVarA = C3012E.f26691a.a();
        String strA = null;
        if (bVarA != null) {
            String str = bVarA.l().f28812c.e;
            if (str == null) {
                l.n("provider");
                throw null;
            }
            strA = str.length() == 0 ? "" : bVarA.x().a(str);
        }
        if (strA == null || strA.length() == 0) {
            TextView textView = this.f15246f;
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView2 = this.f15246f;
        if (textView2 != null) {
            textView2.setText(strA);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Illegal instructions before constructor call */
    public WmProviderPreference(Context context, AttributeSet attributeSet, int i10) {
        attributeSet = (i10 & 2) != 0 ? null : attributeSet;
        l.f(context, "context");
        super(context, attributeSet, 0, R.attr.amj);
        setLayoutResource(R.layout.eo3);
    }
}

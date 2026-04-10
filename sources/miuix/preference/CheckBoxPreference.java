package miuix.preference;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.PreferenceViewHolder;
import miuix.view.HapticCompat;
import miuix.view.g;

/* JADX INFO: loaded from: classes6.dex */
public class CheckBoxPreference extends BaseCheckBoxPreference {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public View f26223f;

    public CheckBoxPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // miuix.preference.BaseCheckBoxPreference, androidx.preference.CheckBoxPreference, androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        this.f26223f = preferenceViewHolder.itemView;
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.checkbox);
        if (!this.d || viewFindViewById == null) {
            return;
        }
        viewFindViewById.setImportantForAccessibility(2);
    }

    @Override // androidx.preference.TwoStatePreference, androidx.preference.Preference
    public final void onClick() {
        super.onClick();
        View view = this.f26223f;
        if (view != null) {
            HapticCompat.d(g.f26597A, view, g.f26605f);
        }
    }
}

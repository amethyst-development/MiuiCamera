package miuix.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.preference.PreferenceViewHolder;
import vi.C3560A;
import vi.s;
import vi.z;

/* JADX INFO: loaded from: classes6.dex */
public class DividerPreference extends BasePreference {
    public DividerPreference(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, s.dividerPreferenceStyle, z.Miuix_Preference_DividerPreference);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3560A.BasePreference);
        this.f26221a = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_clickable, false);
        this.f26222c = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_cardEnable, false);
        this.b = typedArrayObtainStyledAttributes.getBoolean(C3560A.BasePreference_touchAnimationEnable, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // miuix.preference.BasePreference, androidx.preference.Preference
    public final void onBindViewHolder(@NonNull PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        View view = preferenceViewHolder.itemView;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{s.preferenceCardStyleEnable});
        boolean z4 = false;
        int i10 = typedArrayObtainStyledAttributes.getInt(0, 1);
        if (i10 == 2 || (Ec.a.j() > 1 && i10 == 1)) {
            z4 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (z4) {
            return;
        }
        view.setVisibility(8);
    }
}

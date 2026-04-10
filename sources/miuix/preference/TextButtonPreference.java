package miuix.preference;

import Zh.d;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.PreferenceViewHolder;
import vi.C3560A;
import vi.s;
import vi.t;
import vi.z;

/* JADX INFO: loaded from: classes6.dex */
public class TextButtonPreference extends BasePreference {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f26379f;

    /* JADX WARN: Illegal instructions before constructor call */
    public TextButtonPreference(Context context, AttributeSet attributeSet) {
        int i10 = s.textButtonPreferenceStyle;
        int i11 = z.Miuix_Preference_TextButtonPreference;
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.TextButtonPreference, i10, i11);
        this.f26379f = typedArrayObtainStyledAttributes.getInt(C3560A.TextButtonPreference_android_textColor, d.d(getContext(), R.attr.isLightTheme, true) ? context.getResources().getColor(t.miuix_color_blue_light_primary_default) : context.getResources().getColor(t.miuix_color_blue_dark_primary_default));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // miuix.preference.BasePreference, androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        TextView textView = (TextView) preferenceViewHolder.itemView.findViewById(R.id.title);
        if (textView != null) {
            textView.setTextColor(this.f26379f);
        }
    }
}

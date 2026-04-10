package miuix.preference;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.core.content.res.TypedArrayUtils;
import vi.C3560A;
import vi.s;

/* JADX INFO: loaded from: classes6.dex */
public class PreferenceCategory extends androidx.preference.PreferenceCategory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f26293a;

    /* JADX WARN: Illegal instructions before constructor call */
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        int attr = TypedArrayUtils.getAttr(context, s.preferenceCategoryStyle, R.attr.preferenceCategoryStyle);
        super(context, attributeSet, attr, 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3560A.PreferenceCategory, attr, 0);
        this.f26293a = typedArrayObtainStyledAttributes.getBoolean(C3560A.PreferenceCategory_needDividerLine, true);
        typedArrayObtainStyledAttributes.recycle();
    }
}

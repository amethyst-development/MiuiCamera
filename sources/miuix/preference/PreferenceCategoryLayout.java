package miuix.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import vi.s;

/* JADX INFO: loaded from: classes6.dex */
public class PreferenceCategoryLayout extends FrameLayout {
    public PreferenceCategoryLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(new int[]{s.preferenceCardStyleEnable, s.preferenceTraditionalCategoryBackground});
        int i10 = typedArrayObtainStyledAttributes.getInt(0, 1);
        if (i10 != 2 && (Ec.a.j() <= 1 || i10 != 1)) {
            setBackground(typedArrayObtainStyledAttributes.getDrawable(1));
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}

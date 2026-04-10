package miuix.appcompat.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class TextAlignLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f24632a;

    public TextAlignLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int childCount = getChildCount();
        boolean z4 = true;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (z4 && (childAt instanceof TextView)) {
                TextView textView = (TextView) childAt;
                boolean z7 = textView.getLineCount() <= 1 && !this.f24632a;
                if (z7) {
                    textView.setGravity(1);
                } else {
                    textView.setGravity(Zh.h.c(childAt) ? 5 : 3);
                }
                z4 = z7;
            }
        }
    }

    public void setDialogPanelHasCheckbox(boolean z4) {
        this.f24632a = z4;
    }
}

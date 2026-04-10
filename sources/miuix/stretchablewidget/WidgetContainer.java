package miuix.stretchablewidget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public class WidgetContainer extends LinearLayout {
    public WidgetContainer(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    public int getWidgetHeight() {
        return getHeight();
    }

    public void setWidgetHeight(int i10) {
        if (i10 < 0) {
            return;
        }
        getLayoutParams().height = i10;
        requestLayout();
    }
}

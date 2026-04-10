package com.android.camera.ui;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import com.android.camera.R;

/* JADX INFO: loaded from: classes2.dex */
public class ColorActivateTextView extends AppCompatTextView {
    public ColorActivateTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onWindowFocusChanged(boolean z4) {
        super.onWindowFocusChanged(z4);
        if (z4 && isActivated()) {
            setTextColor(com.android.camera.data.data.o.x());
        }
    }

    @Override // android.view.View
    public void setActivated(boolean z4) {
        setTextColor(z4 ? com.android.camera.data.data.o.x() : Y.d.f10231c.a(R.color.mode_name_color, true));
        super.setActivated(z4);
    }
}

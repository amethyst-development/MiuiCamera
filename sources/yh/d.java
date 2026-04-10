package yh;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.widget.TextView;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class d extends TextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f30520a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f30521c;

    public d(Context context, int i10) {
        super(context, null, i10);
        this.b = false;
        a();
    }

    public final void a() {
        ColorStateList textColors = getTextColors();
        this.f30520a = textColors;
        int colorForState = textColors.getColorForState(TextView.ENABLED_STATE_SET, getResources().getColor(C3113a.e.miuix_appcompat_action_bar_title_text_color_light));
        this.f30521c = colorForState;
        if (this.f30521c != this.f30520a.getColorForState(TextView.ENABLED_SELECTED_STATE_SET, colorForState)) {
            this.b = true;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z4) {
        super.setSelected(false);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        a();
    }
}

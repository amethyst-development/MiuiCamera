package micamx.compat.ui.widget.switchbutton;

import We.j;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import c3.C1418b;
import micamx.compat.ui.widget.switchbutton.SwitchButton;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends SwitchButton.a {
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: B */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: A */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // micamx.compat.ui.widget.switchbutton.SwitchButton.a
    public final void a(View view, boolean z4, boolean z7) {
        SwitchButton switchButton = this.b;
        if (switchButton == null) {
            return;
        }
        j jVar = z4 ? new j(Integer.valueOf(switchButton.getTextColor()), Integer.valueOf(switchButton.getSelectResourceColor())) : new j(Integer.valueOf(switchButton.getSelectResourceColor()), Integer.valueOf(switchButton.getTextColor()));
        int iIntValue = ((Number) jVar.f9910a).intValue();
        int iIntValue2 = ((Number) jVar.b).intValue();
        if (z7 && (view instanceof TextView)) {
            ValueAnimator valueAnimatorOfArgb = ValueAnimator.ofArgb(iIntValue, iIntValue2);
            valueAnimatorOfArgb.addUpdateListener(new C1418b(view, 3));
            valueAnimatorOfArgb.setDuration(200L);
            valueAnimatorOfArgb.start();
            return;
        }
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(iIntValue2);
        } else if (view instanceof ImageView) {
            ((ImageView) view).setSelected(z4);
        }
    }
}

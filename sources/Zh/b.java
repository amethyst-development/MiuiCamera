package Zh;

import android.view.View;
import androidx.annotation.RequiresApi;
import miuix.animation.Folme;
import miuix.animation.IHoverStyle;
import miuix.animation.ITouchStyle;
import miuix.animation.base.AnimConfig;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class b {
    @RequiresApi(api = 23)
    public static void a(View view) {
        if (view == null) {
            return;
        }
        view.setForeground(d.g(view.getContext(), C3113a.c.itemPressEffectForeground));
        if (view.isClickable()) {
            return;
        }
        view.setOnHoverListener(new a());
    }

    @Deprecated
    public static void b(View view) {
        IHoverStyle.HoverEffect hoverEffect = IHoverStyle.HoverEffect.NORMAL;
        Folme.useAt(view).touch().setScale(1.0f, new ITouchStyle.TouchType[0]).handleTouchOf(view, new AnimConfig[0]);
        Folme.useAt(view).hover().setEffect(hoverEffect).handleHoverOf(view, new AnimConfig[0]);
    }
}

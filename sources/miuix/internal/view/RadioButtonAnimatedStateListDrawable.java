package miuix.internal.view;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;
import miuix.internal.view.a;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
@RequiresApi(api = 21)
public class RadioButtonAnimatedStateListDrawable extends CheckBoxAnimatedStateListDrawable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f25674h;

    public static class a extends a.C0349a {
        @Override // miuix.internal.view.a.C0349a
        public final Drawable a(Resources resources, Resources.Theme theme, a.C0349a c0349a) {
            return new RadioButtonAnimatedStateListDrawable(resources, theme, c0349a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public RadioButtonAnimatedStateListDrawable() {
        this.f25674h = 19;
    }

    @Override // miuix.internal.view.CheckBoxAnimatedStateListDrawable, miuix.internal.view.a
    public final a.C0349a a() {
        return new a();
    }

    @Override // miuix.internal.view.CheckBoxAnimatedStateListDrawable
    public final int b() {
        return C3113a.l.CheckWidgetDrawable_RadioButton;
    }

    @Override // miuix.internal.view.CheckBoxAnimatedStateListDrawable
    public final void e(int i10, int i11, int i12, int i13) {
        int i14 = this.f25674h;
        super.e(i10 + i14, i11 + i14, i12 - i14, i13 - i14);
    }

    @Override // miuix.internal.view.CheckBoxAnimatedStateListDrawable
    public final void f(Rect rect) {
        int i10 = this.f25674h;
        rect.inset(i10, i10);
        super.f(rect);
    }

    public RadioButtonAnimatedStateListDrawable(Resources resources, Resources.Theme theme, a.C0349a c0349a) {
        super(resources, theme, c0349a);
        this.f25674h = 19;
        if (resources != null) {
            this.f25674h = resources.getDimensionPixelSize(C3113a.f.miuix_appcompat_radio_button_drawable_padding);
        }
    }
}

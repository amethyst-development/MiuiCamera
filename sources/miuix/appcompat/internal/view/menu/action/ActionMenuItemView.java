package miuix.appcompat.internal.view.menu.action;

import Ih.k;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import miuix.appcompat.internal.view.menu.d;
import miuix.appcompat.internal.view.menu.f;
import miuix.appcompat.internal.view.menu.i;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class ActionMenuItemView extends LinearLayout implements i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f25297a;
    public d.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25298c;
    public final Ah.b d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        boolean z4 = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C3113a.m.ActionMenuItemView, C3113a.c.actionButtonStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(C3113a.m.ActionMenuItemView_largeFontAdaptationEnabled, true) && k.e(context) == 2) {
            z4 = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        Ah.b bVar = new Ah.b(this);
        this.d = bVar;
        bVar.b(z4);
    }

    @Override // miuix.appcompat.internal.view.menu.i.a
    public final void a(f fVar) {
        this.f25297a = fVar;
        setSelected(false);
        setTitle(fVar.e);
        setIcon(fVar.getIcon());
        setCheckable(fVar.isCheckable());
        setChecked(fVar.isChecked());
        setEnabled(fVar.isEnabled());
        setClickable(true);
        CharSequence charSequence = fVar.f25442g;
        Ah.b bVar = this.d;
        LinearLayout linearLayout = bVar.d;
        if (charSequence == null || TextUtils.isEmpty(charSequence)) {
            linearLayout.setContentDescription(bVar.f998c.getText());
        } else {
            linearLayout.setContentDescription(charSequence);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.i.a
    public f getItemData() {
        return this.f25297a;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.d.a(configuration);
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        d.c cVar = this.b;
        if (cVar == null || !cVar.a(this.f25297a, 0)) {
            return false;
        }
        playSoundEffect(0);
        return true;
    }

    public void setCheckable(boolean z4) {
        this.f25298c = z4;
    }

    public void setChecked(boolean z4) {
        if (this.f25298c) {
            setSelected(z4);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        Ah.b bVar = this.d;
        bVar.b.setEnabled(z4);
        bVar.f998c.setEnabled(z4);
    }

    public void setIcon(Drawable drawable) {
        ImageView imageView = this.d.b;
        if (imageView.getDrawable() != drawable) {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.i.a
    public void setItemInvoker(d.c cVar) {
        this.b = cVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.d.f998c.setText(charSequence);
    }
}

package miuix.appcompat.internal.view.menu.action;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import miuix.animation.Folme;
import miuix.animation.IHoverStyle;
import miuix.animation.ITouchStyle;
import miuix.animation.ViewHoverListener;
import miuix.animation.base.AnimConfig;
import miuix.appcompat.internal.view.menu.d;
import miuix.appcompat.internal.view.menu.f;
import miuix.appcompat.internal.view.menu.i;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class EndActionMenuItemView extends LinearLayout implements i.a, ViewHoverListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f25299a;
    public d.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ImageView f25300c;
    public boolean d;
    public boolean e;

    public EndActionMenuItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setOrientation(1);
        setGravity(17);
        View.inflate(context, C3113a.j.miuix_appcompat_action_end_menu_item_child_layout, this);
        ImageView imageView = (ImageView) findViewById(C3113a.h.action_menu_item_child_icon);
        this.f25300c = imageView;
        imageView.setForceDarkAllowed(false);
        Folme.use((View) imageView).touch().setScale(1.0f, new ITouchStyle.TouchType[0]).setAlpha(0.6f, ITouchStyle.TouchType.DOWN).setAlpha(1.0f, ITouchStyle.TouchType.UP).handleTouchOf(this, new AnimConfig[0]);
        Folme.use((View) imageView).hover().setFeedbackRadius(60.0f);
        Folme.use((View) imageView).hover().setEffect(IHoverStyle.HoverEffect.FLOATED_WRAPPED).handleHoverOf(this, new AnimConfig[0]);
    }

    @Override // miuix.appcompat.internal.view.menu.i.a
    public final void a(f fVar) {
        this.f25299a = fVar;
        setSelected(false);
        setTitle(fVar.e);
        setIcon(fVar.getIcon());
        setCheckable(fVar.isCheckable());
        setChecked(fVar.isChecked());
        setEnabled(fVar.isEnabled());
        setClickable(true);
        if (TextUtils.isEmpty(fVar.f25442g)) {
            setContentDescription(fVar.e);
        } else {
            setContentDescription(fVar.f25442g);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.i.a
    public f getItemData() {
        return this.f25299a;
    }

    @Override // miuix.animation.ViewHoverListener
    public final boolean isHover() {
        return this.e;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // miuix.animation.ViewHoverListener
    public final void onEnterHover() {
        this.e = true;
    }

    @Override // miuix.animation.ViewHoverListener
    public final void onExitHover() {
        this.e = false;
    }

    @Override // miuix.animation.ViewHoverListener
    public final void onMoveHover() {
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        f fVar = this.f25299a;
        int i10 = fVar.f25439a == C3113a.h.more ? 1 : 0;
        d.c cVar = this.b;
        if (cVar == null || !cVar.a(fVar, i10)) {
            return false;
        }
        playSoundEffect(0);
        return true;
    }

    public void setCheckable(boolean z4) {
        this.d = z4;
    }

    public void setChecked(boolean z4) {
        if (this.d) {
            setSelected(z4);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        this.f25300c.setEnabled(z4);
    }

    public void setIcon(Drawable drawable) {
        ImageView imageView = this.f25300c;
        if (imageView.getDrawable() != drawable) {
            imageView.setImageDrawable(drawable);
        }
    }

    @Override // miuix.appcompat.internal.view.menu.i.a
    public void setItemInvoker(d.c cVar) {
        this.b = cVar;
    }

    public void setTitle(CharSequence charSequence) {
    }
}

package yh;

import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import miuix.appcompat.internal.app.widget.ActionBarContextView;
import miuix.appcompat.internal.app.widget.k;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends C3727b implements miuix.view.e {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f30522g;

    @Override // miuix.view.e
    public final void c(int i10, int i11) {
        ActionBarContextView actionBarContextView = (ActionBarContextView) this.b.get();
        actionBarContextView.s();
        Button button = i10 == 16908313 ? actionBarContextView.f24818h0 : i10 == 16908314 ? actionBarContextView.f24819i0 : null;
        actionBarContextView.r(button, null, i11);
        Ah.a aVar = i10 == 16908313 ? actionBarContextView.f24826p0 : i10 == 16908314 ? actionBarContextView.f24827q0 : null;
        if (aVar != null) {
            aVar.b = null;
        }
        if (!TextUtils.isEmpty(null) || i11 == 0 || button == null) {
            return;
        }
        if (C3113a.g.miuix_appcompat_action_mode_title_button_cancel == i11 || C3113a.g.miuix_action_icon_cancel_light == i11 || C3113a.g.miuix_action_icon_cancel_dark == i11) {
            button.setContentDescription(actionBarContextView.getResources().getString(C3113a.k.miuix_appcompat_cancel_description));
            return;
        }
        if (C3113a.g.miuix_appcompat_action_mode_title_button_confirm == i11 || C3113a.g.miuix_action_icon_immersion_confirm_light == i11 || C3113a.g.miuix_action_icon_immersion_confirm_dark == i11) {
            button.setContentDescription(actionBarContextView.getResources().getString(C3113a.k.miuix_appcompat_confirm_description));
            return;
        }
        if (C3113a.g.miuix_appcompat_action_mode_title_button_select_all == i11 || C3113a.g.miuix_action_icon_select_all_light == i11 || C3113a.g.miuix_action_icon_select_all_dark == i11) {
            button.setContentDescription(actionBarContextView.getResources().getString(C3113a.k.miuix_appcompat_select_all_description));
            return;
        }
        if (C3113a.g.miuix_appcompat_action_mode_title_button_deselect_all == i11 || C3113a.g.miuix_action_icon_deselect_all_light == i11 || C3113a.g.miuix_action_icon_deselect_all_dark == i11) {
            button.setContentDescription(actionBarContextView.getResources().getString(C3113a.k.miuix_appcompat_deselect_all_description));
        } else if (C3113a.g.miuix_appcompat_action_mode_title_button_delete == i11 || C3113a.g.miuix_action_icon_immersion_delete_light == i11 || C3113a.g.miuix_action_icon_immersion_delete_dark == i11) {
            button.setContentDescription(actionBarContextView.getResources().getString(C3113a.k.miuix_appcompat_delete_description));
        }
    }

    @Override // yh.C3727b
    public final boolean e() {
        boolean zE = super.e();
        if (this.f30522g && zE) {
            String string = TextUtils.isEmpty(null) ? this.f30516a.getResources().getString(C3113a.k.miuix_appcompat_accessibility_start_edit_action_mode) : null;
            k kVar = this.b.get();
            if (kVar instanceof ActionBarContextView) {
                ((ActionBarContextView) kVar).announceForAccessibility(string);
            }
        }
        return zE;
    }

    @Override // yh.C3727b, android.view.ActionMode
    public final void finish() {
        super.finish();
        if (this.f30522g) {
            String string = TextUtils.isEmpty(null) ? this.f30516a.getResources().getString(C3113a.k.miuix_appcompat_accessibility_finish_edit_action_mode) : null;
            k kVar = this.b.get();
            if (kVar instanceof ActionBarContextView) {
                ((ActionBarContextView) kVar).announceForAccessibility(string);
            }
        }
    }

    @Override // yh.C3727b, android.view.ActionMode
    public final CharSequence getTitle() {
        return ((ActionBarContextView) this.b.get()).getTitle();
    }

    @Override // android.view.ActionMode
    public final void setCustomView(View view) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // yh.C3727b, android.view.ActionMode
    public final void setSubtitle(CharSequence charSequence) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // yh.C3727b, android.view.ActionMode
    public final void setTitle(CharSequence charSequence) {
        ((ActionBarContextView) this.b.get()).setTitle(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // yh.C3727b, android.view.ActionMode
    public final void setSubtitle(int i10) {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // yh.C3727b, android.view.ActionMode
    public final void setTitle(int i10) {
        setTitle(this.f30516a.getResources().getString(i10));
    }
}

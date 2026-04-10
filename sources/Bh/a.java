package Bh;

import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public final class a extends miuix.appcompat.internal.view.menu.d implements ContextMenu {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public c f1279y;

    @Override // miuix.appcompat.internal.view.menu.d, android.view.Menu
    public final void close() {
        d(true);
        c cVar = this.f1279y;
        if (cVar != null) {
            f fVar = cVar.f1282c;
            if (fVar != null) {
                fVar.d.dismiss();
                cVar.f1282c = null;
            }
            this.f1279y = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ContextMenu
    public final ContextMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ContextMenu
    public final ContextMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.ContextMenu
    public final ContextMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ContextMenu
    public final ContextMenu setHeaderIcon(int i10) {
        u(0, null, i10, null, null);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ContextMenu
    public final ContextMenu setHeaderTitle(int i10) {
        u(i10, null, 0, null, null);
        return this;
    }
}

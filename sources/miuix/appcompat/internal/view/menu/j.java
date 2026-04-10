package miuix.appcompat.internal.view.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import miuix.appcompat.internal.view.menu.d;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends d implements SubMenu {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public d f25472y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final f f25473z;

    public j(Context context, d dVar, f fVar) {
        super(context);
        this.f25472y = dVar;
        this.f25473z = fVar;
    }

    @Override // miuix.appcompat.internal.view.menu.d, android.view.SubMenu
    public final void clearHeader() {
    }

    @Override // miuix.appcompat.internal.view.menu.d
    public final boolean e(f fVar) {
        return this.f25472y.e(fVar);
    }

    @Override // miuix.appcompat.internal.view.menu.d
    public final boolean f(d dVar, MenuItem menuItem) {
        return super.f(dVar, menuItem) || this.f25472y.f(dVar, menuItem);
    }

    @Override // miuix.appcompat.internal.view.menu.d
    public final boolean g(f fVar) {
        return this.f25472y.g(fVar);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f25473z;
    }

    @Override // miuix.appcompat.internal.view.menu.d
    public final d l() {
        return this.f25472y;
    }

    @Override // miuix.appcompat.internal.view.menu.d
    public final boolean n() {
        return this.f25472y.n();
    }

    @Override // miuix.appcompat.internal.view.menu.d
    public final boolean o() {
        return this.f25472y.o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i10) {
        u(0, null, 0, this.f25417a.getResources().getDrawable(i10), null);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i10) {
        u(0, this.f25417a.getResources().getString(i10), 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f25473z.setIcon(drawable);
        return this;
    }

    @Override // miuix.appcompat.internal.view.menu.d, android.view.Menu
    public final void setQwertyMode(boolean z4) {
        this.f25472y.setQwertyMode(z4);
    }

    @Override // miuix.appcompat.internal.view.menu.d
    public final void t(d.b bVar) {
        this.f25472y.t(bVar);
    }

    public final Menu x() {
        return this.f25472y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i10) {
        this.f25473z.setIcon(i10);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }
}

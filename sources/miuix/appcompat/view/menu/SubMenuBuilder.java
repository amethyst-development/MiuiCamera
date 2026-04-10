package miuix.appcompat.view.menu;

import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class SubMenuBuilder extends MenuBuilder implements SubMenu {
    @Override // miuix.appcompat.view.menu.MenuBuilder
    public final boolean c(MenuItemImpl menuItemImpl) {
        throw null;
    }

    @Override // miuix.appcompat.view.menu.MenuBuilder
    public final boolean d(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
        throw null;
    }

    @Override // miuix.appcompat.view.menu.MenuBuilder
    public final boolean e(MenuItemImpl menuItemImpl) {
        throw null;
    }

    @Override // miuix.appcompat.view.menu.MenuBuilder
    public final boolean g() {
        throw null;
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return null;
    }

    @Override // miuix.appcompat.view.menu.MenuBuilder, androidx.core.internal.view.SupportMenu, android.view.Menu
    public final void setGroupDividerEnabled(boolean z4) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        j(0, null, 0);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        j(0, null, 0);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        j(0, view, 0);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        throw null;
    }

    @Override // miuix.appcompat.view.menu.MenuBuilder, android.view.Menu
    public final void setQwertyMode(boolean z4) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i10) {
        j(0, null, i10);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i10) {
        j(i10, null, 0);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i10) {
        throw null;
    }
}

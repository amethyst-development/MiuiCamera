package miuix.appcompat.view.menu;

import Ch.l;
import android.content.ComponentName;
import android.content.Intent;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class MenuBuilder implements SupportMenu {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int[] f25522j = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25523a;
    public View b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25524c = false;
    public boolean d = false;
    public boolean e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f25525f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<MenuItemImpl> f25526g = new ArrayList<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<l>> f25527h = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MenuItemImpl f25528i;

    public MenuBuilder() {
        throw null;
    }

    public final MenuItem a(int i10, int i11, int i12, CharSequence charSequence) {
        int i13 = ((-65536) & i12) >> 16;
        if (i13 < 0 || i13 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        new MenuItemImpl(this, i10, i11, i12, (f25522j[i13] << 16) | (65535 & i12), charSequence);
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        addSubMenu(0, 0, 0, charSequence);
        throw null;
    }

    public final void b(boolean z4) {
        if (this.f25525f) {
            return;
        }
        this.f25525f = true;
        CopyOnWriteArrayList<WeakReference<l>> copyOnWriteArrayList = this.f25527h;
        for (WeakReference<l> weakReference : copyOnWriteArrayList) {
            l lVar = weakReference.get();
            if (lVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                lVar.f();
            }
        }
        this.f25525f = false;
    }

    public boolean c(MenuItemImpl menuItemImpl) {
        CopyOnWriteArrayList<WeakReference<l>> copyOnWriteArrayList = this.f25527h;
        boolean zC = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f25528i == menuItemImpl) {
            l();
            for (WeakReference<l> weakReference : copyOnWriteArrayList) {
                l lVar = weakReference.get();
                if (lVar != null) {
                    zC = lVar.c();
                    if (zC) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            k();
            if (zC) {
                this.f25528i = null;
            }
        }
        return zC;
    }

    @Override // android.view.Menu
    public final void clear() {
        MenuItemImpl menuItemImpl = this.f25528i;
        if (menuItemImpl != null) {
            c(menuItemImpl);
        }
        throw null;
    }

    public final void clearHeader() {
        h(false);
    }

    @Override // android.view.Menu
    public final void close() {
        b(true);
    }

    public boolean d(@NonNull MenuBuilder menuBuilder, @NonNull MenuItem menuItem) {
        return false;
    }

    public boolean e(MenuItemImpl menuItemImpl) {
        CopyOnWriteArrayList<WeakReference<l>> copyOnWriteArrayList = this.f25527h;
        boolean zE = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        l();
        for (WeakReference<l> weakReference : copyOnWriteArrayList) {
            l lVar = weakReference.get();
            if (lVar != null) {
                zE = lVar.e();
                if (zE) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        k();
        if (zE) {
            this.f25528i = menuItemImpl;
        }
        return zE;
    }

    public final MenuItemImpl f(int i10, KeyEvent keyEvent) {
        ArrayList<MenuItemImpl> arrayList = this.f25526g;
        arrayList.clear();
        g();
        keyEvent.getModifiers();
        if (keyEvent.getKeyData(new KeyCharacterMap.KeyData()) || i10 == 67) {
            throw null;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean zG = g();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItemImpl menuItemImpl = arrayList.get(i11);
            char c6 = zG ? menuItemImpl.f25537j : menuItemImpl.f25535h;
            char[] cArr = keyData.meta;
            if ((c6 == cArr[0] && (metaState & 2) == 0) || ((c6 == cArr[2] && (metaState & 2) != 0) || (zG && c6 == '\b' && i10 == 67))) {
                return menuItemImpl;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i10) {
        throw null;
    }

    public boolean g() {
        return this.f25523a;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i10) {
        throw null;
    }

    public final void h(boolean z4) {
        if (this.f25524c) {
            this.d = true;
            if (z4) {
                this.e = true;
                return;
            }
            return;
        }
        CopyOnWriteArrayList<WeakReference<l>> copyOnWriteArrayList = this.f25527h;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        l();
        for (WeakReference<l> weakReference : copyOnWriteArrayList) {
            l lVar = weakReference.get();
            if (lVar == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                lVar.b();
            }
        }
        k();
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(MenuItem menuItem, int i10) {
        boolean z4;
        boolean zExpandActionView;
        MenuItemImpl menuItemImpl = (MenuItemImpl) menuItem;
        boolean zD = false;
        if (menuItemImpl == null || !menuItemImpl.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = menuItemImpl.f25542o;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(menuItemImpl)) {
            MenuBuilder menuBuilder = menuItemImpl.f25541n;
            if (!menuBuilder.d(menuBuilder, menuItemImpl)) {
                if (menuItemImpl.f25534g != null) {
                    throw null;
                }
                ActionProvider actionProvider = menuItemImpl.f25529A;
                z4 = actionProvider != null && actionProvider.onPerformDefaultAction();
            }
        }
        ActionProvider actionProvider2 = menuItemImpl.f25529A;
        boolean z7 = actionProvider2 != null && actionProvider2.hasSubMenu();
        if (menuItemImpl.b()) {
            zExpandActionView = menuItemImpl.expandActionView() | z4;
            if (zExpandActionView) {
                b(true);
            }
        } else {
            if (!menuItemImpl.hasSubMenu() && !z7) {
                if ((i10 & 1) == 0) {
                    b(true);
                }
                return z4;
            }
            if ((i10 & 4) == 0) {
                b(false);
            }
            if (!menuItemImpl.hasSubMenu()) {
                new SubMenuBuilder();
                throw null;
            }
            if (z7) {
                actionProvider2.onPrepareSubMenu(null);
            }
            CopyOnWriteArrayList<WeakReference<l>> copyOnWriteArrayList = this.f25527h;
            if (!copyOnWriteArrayList.isEmpty()) {
                for (WeakReference<l> weakReference : copyOnWriteArrayList) {
                    l lVar = weakReference.get();
                    if (lVar == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zD) {
                        zD = lVar.d();
                    }
                }
            }
            zExpandActionView = z4 | zD;
            if (!zExpandActionView) {
                b(true);
            }
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return f(i10, keyEvent) != null;
    }

    public final void j(int i10, View view, int i11) {
        if (view != null) {
            this.b = view;
        } else {
            if (i10 > 0) {
                throw null;
            }
            if (i11 > 0) {
                ContextCompat.getDrawable(null, i11);
            }
        }
        h(false);
    }

    public final void k() {
        this.f25524c = false;
        if (this.d) {
            this.d = false;
            h(this.e);
        }
    }

    public final void l() {
        if (this.f25524c) {
            return;
        }
        this.f25524c = true;
        this.d = false;
        this.e = false;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i10, int i11) {
        return i(findItem(i10), i11);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        MenuItemImpl menuItemImplF = f(i10, keyEvent);
        boolean zI = menuItemImplF != null ? i(menuItemImplF, i11) : false;
        if ((i11 & 2) != 0) {
            b(true);
        }
        return zI;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i10) {
        throw null;
    }

    @Override // android.view.Menu
    public final void removeItem(int i10) {
        throw null;
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i10, boolean z4, boolean z7) {
        throw null;
    }

    @Override // androidx.core.internal.view.SupportMenu, android.view.Menu
    public void setGroupDividerEnabled(boolean z4) {
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i10, boolean z4) {
        throw null;
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i10, boolean z4) {
        throw null;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z4) {
        this.f25523a = z4;
        h(false);
    }

    @Override // android.view.Menu
    public final int size() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.Menu
    public final MenuItem add(int i10) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10) {
        throw null;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return a(i10, i11, i12, charSequence);
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        a(i10, i11, i12, charSequence);
        new SubMenuBuilder();
        throw null;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i10, int i11, int i12, int i13) {
        throw null;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        throw null;
    }
}

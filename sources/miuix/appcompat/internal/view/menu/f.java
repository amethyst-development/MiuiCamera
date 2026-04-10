package miuix.appcompat.internal.view.menu;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.content.res.ResourcesCompat;
import java.util.Iterator;
import miuix.appcompat.internal.app.widget.SecondaryTabContainerView;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements MenuItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25439a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25440c;
    public final int d;
    public CharSequence e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f25441f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CharSequence f25442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Intent f25443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public char f25444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f25445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Dh.a f25446k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Drawable f25448m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public d f25450o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public j f25451p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f25452q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f25454s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public View f25455t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public View f25456u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public View f25457v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f25458w;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f25447l = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f25449n = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f25453r = 16;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f25459x = false;

    public f(d dVar, int i10, int i11, int i12, int i13, CharSequence charSequence, int i14) {
        this.f25450o = dVar;
        this.f25439a = i11;
        this.b = i10;
        this.f25440c = i12;
        this.d = i13;
        this.e = charSequence;
        this.f25454s = i14;
    }

    public final void a() {
        if (this.f25457v == null) {
            this.f25457v = this.f25456u;
        }
        Dh.a aVar = this.f25446k;
        if (aVar != null) {
            SecondaryTabContainerView.SecondaryTabView secondaryTabView = aVar.d;
            if (secondaryTabView != null) {
                secondaryTabView.getOverlay().clear();
            }
            this.f25446k = null;
            return;
        }
        View view = this.f25457v;
        if (view != null) {
            view.getOverlay().clear();
        }
    }

    @Override // android.view.MenuItem
    public final boolean collapseActionView() {
        MenuItem.OnActionExpandListener onActionExpandListener;
        return (this.f25454s & 8) != 0 && (this.f25455t == null || (((onActionExpandListener = this.f25458w) == null || onActionExpandListener.onMenuItemActionCollapse(this)) && this.f25450o.e(this)));
    }

    @Override // android.view.MenuItem
    public final boolean expandActionView() {
        MenuItem.OnActionExpandListener onActionExpandListener;
        return ((this.f25454s & 8) == 0 || this.f25455t == null || ((onActionExpandListener = this.f25458w) != null && !onActionExpandListener.onMenuItemActionExpand(this)) || !this.f25450o.g(this)) ? false : true;
    }

    @Override // android.view.MenuItem
    public final ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("Implementation should use getSupportActionProvider!");
    }

    @Override // android.view.MenuItem
    public final View getActionView() {
        View view = this.f25455t;
        if (view != null) {
            return view;
        }
        return null;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f25445j;
    }

    @Override // android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f25442g;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f25448m;
        if (drawable != null) {
            return drawable;
        }
        int i10 = this.f25449n;
        if (i10 == 0) {
            return null;
        }
        d dVar = this.f25450o;
        Drawable drawable2 = ResourcesCompat.getDrawable(dVar.b, i10, dVar.f25417a.getTheme());
        this.f25449n = 0;
        this.f25448m = drawable2;
        return drawable2;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f25443h;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.f25439a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f25444i;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f25440c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return this.f25451p;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f25441f;
        return charSequence != null ? charSequence : this.e;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return this.f25451p != null;
    }

    @Override // android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return this.f25459x;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f25453r & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f25453r & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f25453r & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        return (this.f25453r & 8) == 0;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(ActionProvider actionProvider) {
        throw new UnsupportedOperationException("Implementation should use setSupportActionProvider!");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setActionView(View view) {
        int i10;
        this.f25455t = view;
        this.f25456u = view;
        if (view != null && view.getId() == -1 && (i10 = this.f25439a) > 0) {
            view.setId(i10);
        }
        d dVar = this.f25450o;
        dVar.f25424k = true;
        dVar.p(true);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        if (this.f25445j == c6) {
            return this;
        }
        this.f25445j = Character.toLowerCase(c6);
        this.f25450o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z4) {
        int i10 = this.f25453r;
        int i11 = (z4 ? 1 : 0) | (i10 & (-2));
        this.f25453r = i11;
        if (i10 != i11) {
            this.f25450o.p(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z4) {
        int i10 = this.f25453r;
        if ((i10 & 4) != 0) {
            d dVar = this.f25450o;
            dVar.getClass();
            Iterator<f> it = dVar.f25419f.iterator();
            while (it.hasNext()) {
                f next = it.next();
                if (next.b == this.b && (next.f25453r & 4) != 0 && next.isCheckable()) {
                    boolean z7 = next == this;
                    int i11 = next.f25453r;
                    int i12 = (z7 ? 2 : 0) | (i11 & (-3));
                    next.f25453r = i12;
                    if (i11 != i12) {
                        next.f25450o.p(false);
                    }
                }
            }
        } else {
            int i13 = (i10 & (-3)) | (z4 ? 2 : 0);
            this.f25453r = i13;
            if (i10 != i13) {
                this.f25450o.p(false);
            }
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setContentDescription(CharSequence charSequence) {
        this.f25442g = charSequence;
        this.f25450o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z4) {
        if (z4) {
            this.f25453r |= 16;
        } else {
            this.f25453r &= -17;
        }
        this.f25450o.p(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f25449n = 0;
        this.f25448m = drawable;
        this.f25450o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f25443h = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        if (this.f25444i == c6) {
            return this;
        }
        this.f25444i = c6;
        this.f25450o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f25458w = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f25452q = onMenuItemClickListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c10) {
        this.f25444i = c6;
        this.f25445j = Character.toLowerCase(c10);
        this.f25450o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f25454s = i10;
        d dVar = this.f25450o;
        dVar.f25424k = true;
        dVar.p(true);
    }

    @Override // android.view.MenuItem
    public final MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.e = charSequence;
        this.f25450o.p(false);
        j jVar = this.f25451p;
        if (jVar != null) {
            jVar.u(0, charSequence, 0, null, null);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f25441f = charSequence;
        this.f25450o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z4) {
        int i10 = this.f25453r;
        int i11 = (z4 ? 0 : 8) | (i10 & (-9));
        this.f25453r = i11;
        if (i10 != i11) {
            d dVar = this.f25450o;
            dVar.f25421h = true;
            dVar.p(true);
        }
        return this;
    }

    public final String toString() {
        return this.e.toString();
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f25448m = null;
        this.f25449n = i10;
        this.f25450o.p(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        setTitle(this.f25450o.f25417a.getString(i10));
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionView(int i10) {
        Context context = this.f25450o.f25417a;
        setActionView(LayoutInflater.from(context).inflate(i10, (ViewGroup) new LinearLayout(context), false));
        return this;
    }
}

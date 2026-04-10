package miuix.appcompat.view.menu;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewDebug;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.internal.view.SupportMenuItem;
import androidx.core.view.ActionProvider;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public final class MenuItemImpl implements SupportMenuItem {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public ActionProvider f25529A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public MenuItem.OnActionExpandListener f25530B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f25531a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f25532c;
    public final int d;
    public CharSequence e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CharSequence f25533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Intent f25534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public char f25535h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public char f25537j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f25539l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final MenuBuilder f25541n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public MenuItem.OnMenuItemClickListener f25542o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f25543p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f25544q;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public View f25552y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public View f25553z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f25536i = 4096;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f25538k = 4096;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f25540m = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ColorStateList f25545r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuff.Mode f25546s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f25547t = false;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f25548u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f25549v = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f25550w = 16;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f25551x = 0;

    public class a implements ActionProvider.VisibilityListener {
        public a() {
        }

        @Override // androidx.core.view.ActionProvider.VisibilityListener
        public final void onActionProviderVisibilityChanged(boolean z4) {
            MenuItemImpl.this.f25541n.h(true);
        }
    }

    public MenuItemImpl(MenuBuilder menuBuilder, int i10, int i11, int i12, int i13, CharSequence charSequence) {
        this.f25541n = menuBuilder;
        this.f25531a = i11;
        this.b = i10;
        this.f25532c = i12;
        this.d = i13;
        this.e = charSequence;
    }

    public final Drawable a(Drawable drawable) {
        if (drawable != null && this.f25549v && (this.f25547t || this.f25548u)) {
            drawable = DrawableCompat.wrap(drawable).mutate();
            if (this.f25547t) {
                DrawableCompat.setTintList(drawable, this.f25545r);
            }
            if (this.f25548u) {
                DrawableCompat.setTintMode(drawable, this.f25546s);
            }
            this.f25549v = false;
        }
        return drawable;
    }

    public final boolean b() {
        ActionProvider actionProvider;
        if ((this.f25551x & 8) == 0) {
            return false;
        }
        if (this.f25552y == null && (actionProvider = this.f25529A) != null) {
            this.f25552y = actionProvider.onCreateActionView(this);
        }
        return this.f25552y != null;
    }

    @NonNull
    public final SupportMenuItem c(View view) {
        int i10;
        this.f25552y = view;
        this.f25553z = view;
        this.f25529A = null;
        if (view != null && view.getId() == -1 && (i10 = this.f25531a) > 0) {
            view.setId(i10);
        }
        this.f25541n.h(true);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final boolean collapseActionView() {
        if ((this.f25551x & 8) == 0) {
            return false;
        }
        if (this.f25552y == null) {
            return true;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f25530B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionCollapse(this)) {
            return this.f25541n.c(this);
        }
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final boolean expandActionView() {
        if (!b()) {
            return false;
        }
        MenuItem.OnActionExpandListener onActionExpandListener = this.f25530B;
        if (onActionExpandListener == null || onActionExpandListener.onMenuItemActionExpand(this)) {
            return this.f25541n.e(this);
        }
        return false;
    }

    @Override // android.view.MenuItem
    public final android.view.ActionProvider getActionProvider() {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.getActionProvider()");
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final View getActionView() {
        View view = this.f25552y;
        if (view != null) {
            return view;
        }
        ActionProvider actionProvider = this.f25529A;
        if (actionProvider == null) {
            return null;
        }
        View viewOnCreateActionView = actionProvider.onCreateActionView(this);
        this.f25552y = viewOnCreateActionView;
        return viewOnCreateActionView;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final int getAlphabeticModifiers() {
        return this.f25538k;
    }

    @Override // android.view.MenuItem
    public final char getAlphabeticShortcut() {
        return this.f25537j;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final CharSequence getContentDescription() {
        return this.f25543p;
    }

    @Override // android.view.MenuItem
    public final int getGroupId() {
        return this.b;
    }

    @Override // android.view.MenuItem
    public final Drawable getIcon() {
        Drawable drawable = this.f25539l;
        if (drawable != null) {
            return a(drawable);
        }
        int i10 = this.f25540m;
        if (i10 == 0) {
            return null;
        }
        this.f25541n.getClass();
        Drawable drawable2 = AppCompatResources.getDrawable(null, i10);
        this.f25540m = 0;
        this.f25539l = drawable2;
        return a(drawable2);
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final ColorStateList getIconTintList() {
        return this.f25545r;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final PorterDuff.Mode getIconTintMode() {
        return this.f25546s;
    }

    @Override // android.view.MenuItem
    public final Intent getIntent() {
        return this.f25534g;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final int getItemId() {
        return this.f25531a;
    }

    @Override // android.view.MenuItem
    public final ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final int getNumericModifiers() {
        return this.f25536i;
    }

    @Override // android.view.MenuItem
    public final char getNumericShortcut() {
        return this.f25535h;
    }

    @Override // android.view.MenuItem
    public final int getOrder() {
        return this.f25532c;
    }

    @Override // android.view.MenuItem
    public final SubMenu getSubMenu() {
        return null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final ActionProvider getSupportActionProvider() {
        return this.f25529A;
    }

    @Override // android.view.MenuItem
    @ViewDebug.CapturedViewProperty
    public final CharSequence getTitle() {
        return this.e;
    }

    @Override // android.view.MenuItem
    public final CharSequence getTitleCondensed() {
        CharSequence charSequence = this.f25533f;
        return charSequence != null ? charSequence : this.e;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final CharSequence getTooltipText() {
        return this.f25544q;
    }

    @Override // android.view.MenuItem
    public final boolean hasSubMenu() {
        return false;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public final boolean isCheckable() {
        return (this.f25550w & 1) == 1;
    }

    @Override // android.view.MenuItem
    public final boolean isChecked() {
        return (this.f25550w & 2) == 2;
    }

    @Override // android.view.MenuItem
    public final boolean isEnabled() {
        return (this.f25550w & 16) != 0;
    }

    @Override // android.view.MenuItem
    public final boolean isVisible() {
        ActionProvider actionProvider = this.f25529A;
        return (actionProvider == null || !actionProvider.overridesItemVisibility()) ? (this.f25550w & 8) == 0 : (this.f25550w & 8) == 0 && this.f25529A.isVisible();
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final boolean requiresActionButton() {
        return (this.f25551x & 2) == 2;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    public final boolean requiresOverflow() {
        return (requiresActionButton() || (this.f25551x & 1) == 1) ? false : true;
    }

    @Override // android.view.MenuItem
    public final MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        throw new UnsupportedOperationException("This is not supported, use MenuItemCompat.setActionProvider()");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final /* bridge */ /* synthetic */ MenuItem setActionView(View view) {
        c(view);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setAlphabeticShortcut(char c6) {
        if (this.f25537j == c6) {
            return this;
        }
        this.f25537j = Character.toLowerCase(c6);
        this.f25541n.h(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setCheckable(boolean z4) {
        int i10 = this.f25550w;
        int i11 = (z4 ? 1 : 0) | (i10 & (-2));
        this.f25550w = i11;
        if (i10 != i11) {
            this.f25541n.h(false);
        }
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setChecked(boolean z4) {
        int i10 = this.f25550w;
        if ((i10 & 4) != 0) {
            this.f25541n.getClass();
            throw null;
        }
        int i11 = (i10 & (-3)) | (z4 ? 2 : 0);
        this.f25550w = i11;
        if (i10 != i11) {
            this.f25541n.h(false);
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final /* bridge */ /* synthetic */ MenuItem setContentDescription(CharSequence charSequence) {
        setContentDescription(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setEnabled(boolean z4) {
        if (z4) {
            this.f25550w |= 16;
        } else {
            this.f25550w &= -17;
        }
        this.f25541n.h(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setIcon(Drawable drawable) {
        this.f25540m = 0;
        this.f25539l = drawable;
        this.f25549v = true;
        this.f25541n.h(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintList(@Nullable ColorStateList colorStateList) {
        this.f25545r = colorStateList;
        this.f25547t = true;
        this.f25549v = true;
        this.f25541n.h(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final MenuItem setIconTintMode(PorterDuff.Mode mode) {
        this.f25546s = mode;
        this.f25548u = true;
        this.f25549v = true;
        this.f25541n.h(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIntent(Intent intent) {
        this.f25534g = intent;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setNumericShortcut(char c6) {
        if (this.f25535h == c6) {
            return this;
        }
        this.f25535h = c6;
        this.f25541n.h(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f25530B = onActionExpandListener;
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.f25542o = onMenuItemClickListener;
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setShortcut(char c6, char c10) {
        this.f25535h = c6;
        this.f25537j = Character.toLowerCase(c10);
        this.f25541n.h(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    public final void setShowAsAction(int i10) {
        int i11 = i10 & 3;
        if (i11 != 0 && i11 != 1 && i11 != 2) {
            throw new IllegalArgumentException("SHOW_AS_ACTION_ALWAYS, SHOW_AS_ACTION_IF_ROOM, and SHOW_AS_ACTION_NEVER are mutually exclusive.");
        }
        this.f25551x = i10;
        this.f25541n.h(true);
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final MenuItem setShowAsActionFlags(int i10) {
        setShowAsAction(i10);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem
    @NonNull
    public final SupportMenuItem setSupportActionProvider(ActionProvider actionProvider) {
        ActionProvider actionProvider2 = this.f25529A;
        if (actionProvider2 != null) {
            actionProvider2.reset();
        }
        this.f25552y = null;
        this.f25529A = actionProvider;
        this.f25541n.h(true);
        ActionProvider actionProvider3 = this.f25529A;
        if (actionProvider3 != null) {
            actionProvider3.setVisibilityListener(new a());
        }
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.MenuItem
    public final MenuItem setTitle(CharSequence charSequence) {
        this.e = charSequence;
        this.f25541n.h(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f25533f = charSequence;
        this.f25541n.h(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final /* bridge */ /* synthetic */ MenuItem setTooltipText(CharSequence charSequence) {
        setTooltipText(charSequence);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setVisible(boolean z4) {
        int i10 = this.f25550w;
        int i11 = (z4 ? 0 : 8) | (i10 & (-9));
        this.f25550w = i11;
        if (i10 != i11) {
            this.f25541n.h(true);
        }
        return this;
    }

    public final String toString() {
        CharSequence charSequence = this.e;
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final MenuItem setActionView(int i10) {
        this.f25541n.getClass();
        c(LayoutInflater.from(null).inflate(i10, (ViewGroup) new LinearLayout(null), false));
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final SupportMenuItem setContentDescription(CharSequence charSequence) {
        this.f25543p = charSequence;
        this.f25541n.h(false);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final SupportMenuItem setTooltipText(CharSequence charSequence) {
        this.f25544q = charSequence;
        this.f25541n.h(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setTitle(int i10) {
        this.f25541n.getClass();
        throw null;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final MenuItem setAlphabeticShortcut(char c6, int i10) {
        if (this.f25537j == c6 && this.f25538k == i10) {
            return this;
        }
        this.f25537j = Character.toLowerCase(c6);
        this.f25538k = KeyEvent.normalizeMetaState(i10);
        this.f25541n.h(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final MenuItem setNumericShortcut(char c6, int i10) {
        if (this.f25535h == c6 && this.f25536i == i10) {
            return this;
        }
        this.f25535h = c6;
        this.f25536i = KeyEvent.normalizeMetaState(i10);
        this.f25541n.h(false);
        return this;
    }

    @Override // androidx.core.internal.view.SupportMenuItem, android.view.MenuItem
    @NonNull
    public final MenuItem setShortcut(char c6, char c10, int i10, int i11) {
        this.f25535h = c6;
        this.f25536i = KeyEvent.normalizeMetaState(i10);
        this.f25537j = Character.toLowerCase(c10);
        this.f25538k = KeyEvent.normalizeMetaState(i11);
        this.f25541n.h(false);
        return this;
    }

    @Override // android.view.MenuItem
    public final MenuItem setIcon(int i10) {
        this.f25539l = null;
        this.f25540m = i10;
        this.f25549v = true;
        this.f25541n.h(false);
        return this;
    }
}

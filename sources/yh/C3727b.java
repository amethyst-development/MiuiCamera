package yh;

import android.content.Context;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import java.lang.ref.WeakReference;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import miuix.appcompat.internal.app.widget.k;
import miuix.appcompat.internal.view.menu.d;

/* JADX INFO: renamed from: yh.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C3727b extends ActionMode implements d.b, miuix.view.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f30516a;
    public WeakReference<k> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMode.Callback f30517c;
    public final miuix.appcompat.internal.view.menu.d d;
    public ActionBarImpl.b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f30518f = false;

    public C3727b(Context context, ActionMode.Callback callback) {
        this.f30516a = context;
        this.f30517c = callback;
        miuix.appcompat.internal.view.menu.d dVar = new miuix.appcompat.internal.view.menu.d(context);
        dVar.f25425l = 1;
        this.d = dVar;
        dVar.e = this;
    }

    @Override // miuix.view.a
    public final void a(boolean z4) {
        ActionMode.Callback callback;
        if (z4 || (callback = this.f30517c) == null) {
            return;
        }
        callback.onDestroyActionMode(this);
        this.f30517c = null;
    }

    @Override // miuix.view.a
    public final void d(float f10, boolean z4) {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.view.ActionMode$Callback */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.Menu, miuix.appcompat.internal.view.menu.d] */
    public boolean e() {
        ?? r02 = this.d;
        r02.w();
        try {
            return this.f30517c.onCreateActionMode(this, r02);
        } finally {
            r02.v();
        }
    }

    @Override // android.view.ActionMode
    public void finish() {
        if (this.f30518f) {
            return;
        }
        this.f30518f = true;
        this.b.get().h();
        ActionBarImpl.b bVar = this.e;
        if (bVar != null) {
            ActionBarImpl actionBarImpl = ActionBarImpl.this;
            actionBarImpl.animateToMode(false);
            actionBarImpl.f24870a = null;
        }
        ActionMode.Callback callback = this.f30517c;
        if (callback != null) {
            callback.onDestroyActionMode(this);
            this.f30517c = null;
        }
    }

    @Override // miuix.view.a
    public final void g(boolean z4) {
    }

    @Override // android.view.ActionMode
    public View getCustomView() {
        throw new UnsupportedOperationException("getCustomView not supported");
    }

    @Override // android.view.ActionMode
    public final Menu getMenu() {
        return this.d;
    }

    @Override // android.view.ActionMode
    public final MenuInflater getMenuInflater() {
        return new MenuInflater(this.f30516a);
    }

    @Override // android.view.ActionMode
    public final CharSequence getSubtitle() {
        throw new UnsupportedOperationException("getSubtitle not supported");
    }

    @Override // android.view.ActionMode
    public CharSequence getTitle() {
        throw new UnsupportedOperationException("getTitle not supported");
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: android.view.ActionMode$Callback */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [android.view.Menu, miuix.appcompat.internal.view.menu.d] */
    @Override // android.view.ActionMode
    public final void invalidate() {
        ?? r02 = this.d;
        r02.w();
        try {
            this.f30517c.onPrepareActionMode(this, r02);
        } finally {
            r02.v();
        }
    }

    @Override // miuix.appcompat.internal.view.menu.d.b
    public final boolean onMenuItemSelected(MenuItem menuItem) {
        ActionMode.Callback callback = this.f30517c;
        return callback != null && callback.onActionItemClicked(this, menuItem);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ActionMode
    public void setSubtitle(CharSequence charSequence) {
        throw new UnsupportedOperationException("setSubTitle not supported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ActionMode
    public void setTitle(CharSequence charSequence) {
        throw new UnsupportedOperationException("setTitle not supported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ActionMode
    public void setSubtitle(int i10) {
        throw new UnsupportedOperationException("setSubTitle not supported");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ActionMode
    public void setTitle(int i10) {
        throw new UnsupportedOperationException("setTitle not supported");
    }
}

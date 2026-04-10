package miuix.appcompat.internal.view.menu;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import com.android.internal.view.menu.MenuBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import oh.C3113a;

/* JADX INFO: loaded from: classes6.dex */
public class d extends MenuBuilder {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int[] f25416x = {1, 4, 5, 3, 2, 0};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f25417a;
    public final Resources b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f25418c;
    public final boolean d;
    public b e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList<f> f25419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList<f> f25420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f25421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList<f> f25422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList<f> f25423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f25424k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public CharSequence f25426m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Drawable f25427n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f25428o;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public f f25435v;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f25425l = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f25429p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f25430q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f25431r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f25432s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList<f> f25433t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final CopyOnWriteArrayList<WeakReference<h>> f25434u = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final a f25436w = new a();

    public class a implements Comparator<f> {
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // java.util.Comparator
        public final int compare(f fVar, f fVar2) {
            f fVar3 = fVar;
            f fVar4 = fVar2;
            int i10 = fVar3.f25454s;
            boolean z4 = (i10 & 2) == 2;
            int i11 = fVar4.f25454s;
            if (z4 == ((i11 & 2) == 2)) {
                if (((i10 & 1) == 1) == ((i11 & 1) == 1)) {
                    return fVar3.f25440c - fVar4.f25440c;
                }
                if ((i10 & 1) != 1) {
                    return 1;
                }
            } else if ((i10 & 2) != 2) {
                return 1;
            }
            return -1;
        }
    }

    public interface b {
        boolean onMenuItemSelected(MenuItem menuItem);
    }

    public interface c {
        boolean a(f fVar, int i10);
    }

    public d(Context context) {
        boolean z4 = false;
        this.f25417a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.f25419f = new ArrayList<>();
        this.f25420g = new ArrayList<>();
        this.f25421h = true;
        this.f25422i = new ArrayList<>();
        this.f25423j = new ArrayList<>();
        this.f25424k = true;
        if (resources.getConfiguration().keyboard != 1 && resources.getBoolean(C3113a.d.abc_config_showMenuShortcutsWhenKeyboardPresent)) {
            z4 = true;
        }
        this.d = z4;
    }

    public static int k(int i10) {
        int i11 = ((-65536) & i10) >> 16;
        if (i11 < 0 || i11 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        return (i10 & 65535) | (f25416x[i11] << 16);
    }

    public final void a(f fVar) {
        int i10;
        int iK = k(fVar.f25440c);
        ArrayList<f> arrayList = this.f25419f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            } else {
                if (arrayList.get(size).d <= iK) {
                    i10 = size + 1;
                    break;
                }
                size--;
            }
        }
        arrayList.add(i10, fVar);
        p(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final MenuItem add(CharSequence charSequence) {
        return b(0, 0, 0, charSequence);
    }

    public final int addIntentOptions(int i10, int i11, int i12, ComponentName componentName, Intent[] intentArr, Intent intent, int i13, MenuItem[] menuItemArr) {
        int i14;
        PackageManager packageManager = this.f25417a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i13 & 1) == 0) {
            removeGroup(i10);
        }
        for (int i15 = 0; i15 < size; i15++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i15);
            int i16 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i16 < 0 ? intent : intentArr[i16]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            f fVarB = b(i10, i11, i12, resolveInfo.loadLabel(packageManager));
            fVarB.setIcon(resolveInfo.loadIcon(packageManager));
            fVarB.f25443h = intent2;
            if (menuItemArr != null && (i14 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i14] = fVarB;
            }
        }
        return size;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public final f b(int i10, int i11, int i12, CharSequence charSequence) {
        int i13;
        int iK = k(i12);
        f fVar = new f(this, i10, i11, i12, iK, charSequence, this.f25425l);
        ArrayList<f> arrayList = this.f25419f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i13 = 0;
                break;
            }
            if (arrayList.get(size).d <= iK) {
                i13 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i13, fVar);
        p(true);
        return fVar;
    }

    public final void c(h hVar) {
        this.f25434u.add(new WeakReference<>(hVar));
        hVar.d(this.f25417a, this);
        this.f25424k = true;
    }

    public final void clear() {
        f fVar = this.f25435v;
        if (fVar != null) {
            e(fVar);
        }
        this.f25419f.clear();
        p(true);
    }

    public void clearHeader() {
        this.f25427n = null;
        this.f25426m = null;
        this.f25428o = null;
        p(false);
    }

    public void close() {
        d(true);
    }

    public final void d(boolean z4) {
        if (this.f25432s) {
            return;
        }
        this.f25432s = true;
        for (WeakReference<h> weakReference : this.f25434u) {
            h hVar = weakReference.get();
            if (hVar == null) {
                this.f25434u.remove(weakReference);
            } else {
                hVar.a(this, z4);
            }
        }
        this.f25432s = false;
    }

    public boolean e(f fVar) {
        boolean zH = false;
        if (!this.f25434u.isEmpty() && this.f25435v == fVar) {
            w();
            for (WeakReference<h> weakReference : this.f25434u) {
                h hVar = weakReference.get();
                if (hVar != null) {
                    zH = hVar.h(fVar);
                    if (zH) {
                        break;
                    }
                } else {
                    this.f25434u.remove(weakReference);
                }
            }
            v();
            if (zH) {
                this.f25435v = null;
            }
        }
        return zH;
    }

    public boolean f(d dVar, MenuItem menuItem) {
        b bVar = this.e;
        return bVar != null && bVar.onMenuItemSelected(menuItem);
    }

    public final MenuItem findItem(int i10) {
        MenuItem menuItemFindItem;
        int size = this.f25419f.size();
        for (int i11 = 0; i11 < size; i11++) {
            f fVar = this.f25419f.get(i11);
            if (fVar.f25439a == i10) {
                return fVar;
            }
            if (fVar.hasSubMenu() && (menuItemFindItem = fVar.f25451p.findItem(i10)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public boolean g(f fVar) {
        boolean zC = false;
        if (this.f25434u.isEmpty()) {
            return false;
        }
        w();
        for (WeakReference<h> weakReference : this.f25434u) {
            h hVar = weakReference.get();
            if (hVar != null) {
                zC = hVar.c(fVar);
                if (zC) {
                    break;
                }
            } else {
                this.f25434u.remove(weakReference);
            }
        }
        v();
        if (zC) {
            this.f25435v = fVar;
        }
        return zC;
    }

    public final MenuItem getItem(int i10) {
        return this.f25419f.get(i10);
    }

    public final f h(int i10, KeyEvent keyEvent) {
        ArrayList<f> arrayList = this.f25433t;
        arrayList.clear();
        i(arrayList, i10, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        if (arrayList.size() == 1) {
            return arrayList.get(0);
        }
        boolean zN = n();
        for (f fVar : arrayList) {
            char c6 = zN ? fVar.f25445j : fVar.f25444i;
            char[] cArr = keyData.meta;
            if ((c6 == cArr[0] && (metaState & 2) == 0) || ((c6 == cArr[2] && (metaState & 2) != 0) || (zN && c6 == '\b' && i10 == 67))) {
                return fVar;
            }
        }
        return null;
    }

    public final boolean hasVisibleItems() {
        int size = this.f25419f.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f25419f.get(i10).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i(ArrayList arrayList, int i10, KeyEvent keyEvent) {
        boolean zN = n();
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i10 == 67) {
            for (f fVar : this.f25419f) {
                if (fVar.hasSubMenu()) {
                    fVar.f25451p.i(arrayList, i10, keyEvent);
                }
                char c6 = zN ? fVar.f25445j : fVar.f25444i;
                if ((metaState & 5) == 0 && c6 != 0) {
                    char[] cArr = keyData.meta;
                    if (c6 == cArr[0] || c6 == cArr[2] || (zN && c6 == '\b' && i10 == 67)) {
                        if (fVar.isEnabled()) {
                            arrayList.add(fVar);
                        }
                    }
                }
            }
        }
    }

    public final boolean isShortcutKey(int i10, KeyEvent keyEvent) {
        return h(i10, keyEvent) != null;
    }

    public final void j() {
        if (this.f25424k) {
            boolean zFlagActionItems = false;
            for (WeakReference<h> weakReference : this.f25434u) {
                h hVar = weakReference.get();
                if (hVar == null) {
                    this.f25434u.remove(weakReference);
                } else {
                    zFlagActionItems |= hVar.flagActionItems();
                }
            }
            this.f25422i.clear();
            this.f25423j.clear();
            if (zFlagActionItems) {
                for (f fVar : m()) {
                    if ((fVar.f25453r & 32) == 32) {
                        this.f25422i.add(fVar);
                    } else {
                        this.f25423j.add(fVar);
                    }
                }
            } else {
                this.f25423j.addAll(m());
            }
            this.f25424k = false;
        }
    }

    public d l() {
        return this;
    }

    public final ArrayList<f> m() {
        if (!this.f25421h) {
            return this.f25420g;
        }
        this.f25420g.clear();
        for (f fVar : this.f25419f) {
            if (fVar.isVisible()) {
                this.f25420g.add(fVar);
            }
        }
        Collections.sort(this.f25420g, this.f25436w);
        this.f25421h = false;
        this.f25424k = true;
        return this.f25420g;
    }

    public boolean n() {
        return this.f25418c;
    }

    public boolean o() {
        return this.d;
    }

    public final void p(boolean z4) {
        if (this.f25429p) {
            this.f25430q = true;
            return;
        }
        if (z4) {
            this.f25421h = true;
            this.f25424k = true;
        }
        if (this.f25434u.isEmpty()) {
            return;
        }
        w();
        for (WeakReference<h> weakReference : this.f25434u) {
            h hVar = weakReference.get();
            if (hVar == null) {
                this.f25434u.remove(weakReference);
            } else {
                hVar.b();
            }
        }
        v();
    }

    public final boolean performIdentifierAction(int i10, int i11) {
        return q(findItem(i10), i11);
    }

    public final boolean performShortcut(int i10, KeyEvent keyEvent, int i11) {
        f fVarH = h(i10, keyEvent);
        boolean zQ = fVarH != null ? q(fVarH, i11) : false;
        if ((i11 & 2) != 0) {
            d(true);
        }
        return zQ;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean q(MenuItem menuItem, int i10) {
        boolean z4;
        boolean zExpandActionView;
        f fVar = (f) menuItem;
        boolean zI = false;
        if (fVar == null || !fVar.isEnabled()) {
            return false;
        }
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = fVar.f25452q;
        if (onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(fVar)) {
            d dVar = fVar.f25450o;
            if (dVar.f(dVar.l(), fVar)) {
                z4 = true;
            } else {
                Intent intent = fVar.f25443h;
                if (intent != null) {
                    try {
                        fVar.f25450o.f25417a.startActivity(intent);
                        z4 = true;
                    } catch (ActivityNotFoundException e) {
                        Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                        z4 = false;
                    }
                }
                z4 = false;
            }
        }
        if ((fVar.f25454s & 8) == 0 || fVar.f25455t == null) {
            if (!fVar.hasSubMenu()) {
                if ((i10 & 1) == 0) {
                    d(true);
                }
                return z4;
            }
            if ((i10 & 4) == 0) {
                d(false);
            }
            if (!fVar.hasSubMenu()) {
                j jVar = new j(this.f25417a, this, fVar);
                fVar.f25451p = jVar;
                jVar.u(0, fVar.e, 0, null, null);
            }
            j jVar2 = fVar.f25451p;
            if (!this.f25434u.isEmpty()) {
                for (WeakReference<h> weakReference : this.f25434u) {
                    h hVar = weakReference.get();
                    if (hVar == null) {
                        this.f25434u.remove(weakReference);
                    } else if (!zI) {
                        zI = hVar.i(jVar2);
                    }
                }
            }
            zExpandActionView = z4 | zI;
            if (!zExpandActionView) {
                d(true);
            }
        } else {
            zExpandActionView = fVar.expandActionView() | z4;
            if (zExpandActionView) {
                d(true);
            }
        }
        return zExpandActionView;
    }

    public final void r(int i10, boolean z4) {
        if (i10 < 0 || i10 >= this.f25419f.size()) {
            return;
        }
        this.f25419f.remove(i10);
        if (z4) {
            p(true);
        }
    }

    public final void removeGroup(int i10) {
        int size = this.f25419f.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (this.f25419f.get(i11).b == i10) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            int size2 = this.f25419f.size() - i11;
            int i12 = 0;
            while (true) {
                int i13 = i12 + 1;
                if (i12 >= size2 || this.f25419f.get(i11).b != i10) {
                    break;
                }
                r(i11, false);
                i12 = i13;
            }
            p(true);
        }
    }

    public final void removeItem(int i10) {
        int size = this.f25419f.size();
        int i11 = 0;
        while (true) {
            if (i11 >= size) {
                i11 = -1;
                break;
            } else if (this.f25419f.get(i11).f25439a == i10) {
                break;
            } else {
                i11++;
            }
        }
        r(i11, true);
    }

    public final void s(h hVar) {
        for (WeakReference<h> weakReference : this.f25434u) {
            h hVar2 = weakReference.get();
            if (hVar2 == null || hVar2 == hVar) {
                this.f25434u.remove(weakReference);
            }
        }
    }

    public final void setGroupCheckable(int i10, boolean z4, boolean z7) {
        for (f fVar : this.f25419f) {
            if (fVar.b == i10) {
                fVar.f25453r = (fVar.f25453r & (-5)) | (z7 ? 4 : 0);
                fVar.setCheckable(z4);
            }
        }
    }

    public final void setGroupEnabled(int i10, boolean z4) {
        for (f fVar : this.f25419f) {
            if (fVar.b == i10) {
                fVar.setEnabled(z4);
            }
        }
    }

    public final void setGroupVisible(int i10, boolean z4) {
        boolean z7 = false;
        for (f fVar : this.f25419f) {
            if (fVar.b == i10) {
                int i11 = fVar.f25453r;
                int i12 = (i11 & (-9)) | (z4 ? 0 : 8);
                fVar.f25453r = i12;
                if (i11 != i12) {
                    z7 = true;
                }
            }
        }
        if (z7) {
            p(true);
        }
    }

    public void setQwertyMode(boolean z4) {
        this.f25418c = z4;
        p(false);
    }

    public final int size() {
        return this.f25419f.size();
    }

    public void t(b bVar) {
        this.e = bVar;
    }

    public final void u(int i10, CharSequence charSequence, int i11, Drawable drawable, View view) {
        Resources resources = this.b;
        if (view != null) {
            this.f25428o = view;
            this.f25426m = null;
            this.f25427n = null;
        } else {
            if (i10 > 0) {
                this.f25426m = resources.getText(i10);
            } else if (charSequence != null) {
                this.f25426m = charSequence;
            }
            if (i11 > 0) {
                this.f25427n = resources.getDrawable(i11);
            } else if (drawable != null) {
                this.f25427n = drawable;
            }
            this.f25428o = null;
        }
        p(false);
    }

    public final void v() {
        this.f25429p = false;
        if (this.f25430q) {
            this.f25430q = false;
            p(true);
        }
    }

    public final void w() {
        if (this.f25429p) {
            return;
        }
        this.f25429p = true;
        this.f25430q = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final MenuItem add(int i10) {
        return b(0, 0, 0, this.b.getString(i10));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public final SubMenu addSubMenu(int i10) {
        return addSubMenu(0, 0, 0, this.b.getString(i10));
    }

    public final MenuItem add(int i10, int i11, int i12, CharSequence charSequence) {
        return b(i10, i11, i12, charSequence);
    }

    public final SubMenu addSubMenu(int i10, int i11, int i12, CharSequence charSequence) {
        f fVarB = b(i10, i11, i12, charSequence);
        j jVar = new j(this.f25417a, this, fVarB);
        fVarB.f25451p = jVar;
        jVar.u(0, fVarB.e, 0, null, null);
        return jVar;
    }

    public final MenuItem add(int i10, int i11, int i12, int i13) {
        return b(i10, i11, i12, this.b.getString(i13));
    }

    public final SubMenu addSubMenu(int i10, int i11, int i12, int i13) {
        return addSubMenu(i10, i11, i12, this.b.getString(i13));
    }
}

package com.xiaomi.microfilm.vlog.vv;

import A.X;
import V1.A;
import Xb.C1116f;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.C1540c;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import h0.C2672g;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.x;
import miuix.recyclerview.widget.RecyclerView;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class VVWorkspaceActivity extends AppCompatActivity implements View.OnClickListener {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f18966p = 0;
    public ActionMode e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public MenuItem f18967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f18968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public RecyclerView f18969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public r f18970i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public VVWorkspaceAdapter f18971j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinearLayoutManagerWrapper f18972k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f18973l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public AlertDialog f18974m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C1540c f18975n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f18976o;

    public class a implements ActionMode.Callback {
        public a() {
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
            int itemId = menuItem.getItemId();
            boolean z4 = false;
            VVWorkspaceActivity vVWorkspaceActivity = VVWorkspaceActivity.this;
            if (itemId == 16908313) {
                int i10 = VVWorkspaceActivity.f18966p;
                vVWorkspaceActivity.Ji(false);
            } else if (menuItem.getItemId() == 16908314) {
                int i11 = VVWorkspaceActivity.f18966p;
                StringBuilder sb2 = new StringBuilder("onClick: vv_workspace_edit, inEditMode=");
                VVWorkspaceAdapter vVWorkspaceAdapter = vVWorkspaceActivity.f18971j;
                sb2.append(vVWorkspaceAdapter == null ? false : vVWorkspaceAdapter.b);
                LogU.i("VVWorkspaceActivity", sb2.toString());
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_vlog";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("value_vv_click_workspace_select_all", "attr_operate_state");
                iVar.d();
                Iterator<v> it = vVWorkspaceActivity.f18971j.f18980a.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z4 = true;
                        break;
                    }
                    if (!it.next().f19029j) {
                        break;
                    }
                }
                VVWorkspaceAdapter vVWorkspaceAdapter2 = vVWorkspaceActivity.f18971j;
                boolean z7 = !z4;
                Iterator<v> it2 = vVWorkspaceAdapter2.f18980a.iterator();
                while (it2.hasNext()) {
                    it2.next().f19029j = z7;
                }
                vVWorkspaceAdapter2.notifyDataSetChanged();
                vVWorkspaceActivity.Li();
            } else {
                int i12 = VVWorkspaceActivity.f18966p;
                vVWorkspaceActivity.getClass();
                LogU.i("VVWorkspaceActivity", "onClick: vv_delete_layout");
                Ib.i iVar2 = new Ib.i();
                iVar2.f3746a = "key_vlog";
                Ib.g gVar2 = new Ib.g();
                gVar2.f3742a = new LinkedHashMap();
                gVar2.b = new LinkedHashMap();
                gVar2.e = new LinkedHashMap();
                iVar2.b = gVar2;
                iVar2.c("value_vv_click_workspace_delete", "attr_operate_state");
                iVar2.d();
                AlertDialog alertDialogB = Xb.p.b(vVWorkspaceActivity, null, vVWorkspaceActivity.getResources().getQuantityString(R.plurals.ep3, vVWorkspaceActivity.f18971j.e(), Integer.valueOf(vVWorkspaceActivity.f18971j.e())), vVWorkspaceActivity.getText(R.string.fqs), new s(vVWorkspaceActivity, 0), null, null, vVWorkspaceActivity.getString(R.string.fu2), new Hc.a(2));
                vVWorkspaceActivity.f18974m = alertDialogB;
                alertDialogB.setOnDismissListener(new t(vVWorkspaceActivity));
            }
            return true;
        }

        /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: android.view.ActionMode */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ActionMode.Callback
        public final boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
            VVWorkspaceActivity vVWorkspaceActivity = VVWorkspaceActivity.this;
            vVWorkspaceActivity.e = actionMode;
            actionMode.setTitle(R.string.fr9);
            MenuItem icon = menu.add(0, 103, 0, R.string.fqs).setIcon(R.drawable.miuix_action_icon_delete_dark);
            vVWorkspaceActivity.f18967f = icon;
            icon.setShowAsAction(1);
            vVWorkspaceActivity.f18967f.setEnabled(false);
            miuix.view.e eVar = (miuix.view.e) actionMode;
            eVar.c(android.R.id.button1, R.drawable.miuix_action_icon_cancel_dark);
            eVar.c(android.R.id.button2, R.drawable.miuix_action_icon_select_all_dark);
            return true;
        }

        @Override // android.view.ActionMode.Callback
        public final void onDestroyActionMode(ActionMode actionMode) {
            VVWorkspaceActivity.this.e = null;
        }

        @Override // android.view.ActionMode.Callback
        public final boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
            return true;
        }
    }

    public static class b extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f18978a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f18979c;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull androidx.recyclerview.widget.RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            boolean z4 = childAdapterPosition == 0;
            boolean z7 = childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1;
            int i10 = this.b;
            if (z4) {
                rect.set(0, this.f18978a, 0, i10);
            } else if (z7) {
                rect.set(0, 0, 0, this.f18979c);
            } else {
                rect.set(0, 0, 0, i10);
            }
        }
    }

    public final void Ji(boolean z4) {
        A.i("setEditMode ", "VVWorkspaceActivity", z4);
        VVWorkspaceAdapter vVWorkspaceAdapter = this.f18971j;
        if (vVWorkspaceAdapter == null) {
            Log.e("VVWorkspaceActivity", "mAdapter is null", new Object[0]);
            return;
        }
        vVWorkspaceAdapter.b = z4;
        if (!z4) {
            Iterator<v> it = vVWorkspaceAdapter.f18980a.iterator();
            while (it.hasNext()) {
                it.next().f19029j = false;
            }
            vVWorkspaceAdapter.notifyDataSetChanged();
        }
        this.f18971j.f();
        this.f18971j.notifyDataSetChanged();
        if (z4) {
            Log.d("VVWorkspaceActivity", "intoActionMode", new Object[0]);
            startActionMode(new a());
            return;
        }
        ActionMode actionMode = this.e;
        if (actionMode != null) {
            actionMode.finish();
            this.e = null;
            this.f18967f = null;
        }
    }

    public final boolean Ki() {
        if (!this.f18970i.isEmpty()) {
            return false;
        }
        this.f18968g.setVisibility(0);
        this.f18969h.setImportantForAccessibility(2);
        this.b.getActionBar().l(null);
        return true;
    }

    public final void Li() {
        int i10;
        int iE = this.f18971j.e();
        X.k(iE, "updateSelectedCount ", "VVWorkspaceActivity");
        boolean z4 = iE > 0;
        MenuItem menuItem = this.f18967f;
        if (menuItem != null && menuItem.isEnabled() != z4) {
            this.f18967f.setEnabled(z4);
        }
        Object obj = this.e;
        if (obj == null) {
            return;
        }
        miuix.view.e eVar = (miuix.view.e) obj;
        Iterator<v> it = this.f18971j.f18980a.iterator();
        while (true) {
            if (!it.hasNext()) {
                i10 = R.drawable.miuix_action_icon_deselect_all_dark;
                break;
            } else if (!it.next().f19029j) {
                i10 = R.drawable.miuix_action_icon_select_all_dark;
                break;
            }
        }
        eVar.c(android.R.id.button2, i10);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.vv_workspace_back /* 2131429860 */:
                LogU.i("VVWorkspaceActivity", "onClick: vv_workspace_back");
                VVWorkspaceAdapter vVWorkspaceAdapter = this.f18971j;
                if (!(vVWorkspaceAdapter == null ? false : vVWorkspaceAdapter.b)) {
                    LogU.i("VVWorkspaceActivity", "exit");
                    finish();
                } else {
                    Ji(false);
                }
                break;
            case R.id.vv_workspace_delete /* 2131429862 */:
            case R.id.vv_workspace_video /* 2131429871 */:
                LogU.i("VVWorkspaceActivity", "onClick: vv_workspace_delete");
                Li();
                break;
            case R.id.vv_workspace_shot /* 2131429869 */:
                LogU.i("VVWorkspaceActivity", "onClick: vv_workspace_shot");
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_vlog";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("value_vv_click_workspace_continue", "attr_operate_state");
                iVar.d();
                v vVar = (v) view.getTag();
                VVItem vVItemC = this.f18973l.c(vVar.b);
                if (vVItemC == null) {
                    Log.d("VVWorkspaceActivity", "createFromRawInfo", new Object[0]);
                    vVItemC = VVItem.e(vVar.f19025f + File.separator + "raw_info");
                    if (vVItemC == null) {
                        Log.d("VVWorkspaceActivity", "create failed", new Object[0]);
                    }
                }
                Z.a.g().y(vVItemC);
                com.android.camera.data.observeable.d dVar = (com.android.camera.data.observeable.d) Z.a.d().a(com.android.camera.data.observeable.d.class);
                dVar.rollbackData();
                dVar.b = vVar;
                Z.a.f().Y(179);
                finish();
                break;
        }
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            C3290b.I(this);
        }
        setContentView(R.layout.eee);
        if (C1116f.n(getIntent())) {
            setShowWhenLocked(true);
        }
        miuix.appcompat.app.m mVar = this.b;
        ActionBar actionBar = mVar.getActionBar();
        if (actionBar != null) {
            actionBar.setTitle(R.string.fr8);
        }
        this.f18969h = (miuix.recyclerview.widget.RecyclerView) findViewById(R.id.vv_work_space_list);
        this.f18968g = findViewById(R.id.vv_workspace_empty_view);
        r rVar = new r();
        this.f18970i = rVar;
        rVar.restoreWorkspace(179);
        if (!Ki()) {
            ImageView imageView = new ImageView(this);
            imageView.setImageResource(R.drawable.miuix_action_icon_delete_dark);
            imageView.setContentDescription(getString(R.string.frb));
            imageView.setOnClickListener(new R1.a(this, 4));
            mVar.getActionBar().l(imageView);
            getResources().getDimensionPixelSize(R.dimen.dxf);
            C3294f.v();
            C2672g c2672g = (C2672g) Z.a.d().a(C2672g.class);
            c2672g.getClass();
            String country = Locale.getDefault().getCountry();
            p pVar = c2672g.f22303a;
            p pVar2 = (pVar == null || !pVar.d.equals(country)) ? null : c2672g.f22303a;
            this.f18973l = pVar2;
            if (pVar2 != null) {
                this.f18976o = new ArrayList(this.f18970i.getList().size());
                for (v vVar : this.f18970i.getList()) {
                    this.f18976o.add(new w(this.f18973l.c(vVar.b), vVar));
                }
                List<v> list = this.f18970i.getList();
                ArrayList arrayList = this.f18976o;
                VVWorkspaceAdapter vVWorkspaceAdapter = new VVWorkspaceAdapter();
                vVWorkspaceAdapter.e = this;
                vVWorkspaceAdapter.f18980a = list;
                vVWorkspaceAdapter.f18981c = this;
                RequestOptions requestOptions = new RequestOptions();
                vVWorkspaceAdapter.d = requestOptions;
                requestOptions.diskCacheStrategy(DiskCacheStrategy.NONE);
                vVWorkspaceAdapter.f18983g = this;
                vVWorkspaceAdapter.f18982f = arrayList;
                this.f18971j = vVWorkspaceAdapter;
                LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(this, "vv_workspace");
                this.f18972k = linearLayoutManagerWrapper;
                linearLayoutManagerWrapper.setOrientation(1);
                this.f18969h.setLayoutManager(this.f18972k);
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dxl);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dxn);
                int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.dxn);
                b bVar = new b();
                bVar.f18978a = dimensionPixelSize;
                bVar.b = dimensionPixelSize2;
                bVar.f18979c = dimensionPixelSize3;
                this.f18969h.addItemDecoration(bVar);
                this.f18969h.setAdapter(this.f18971j);
            }
        }
        x.a(this);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    @JacocoForceIgnore
    public final boolean onKeyUp(int i10, KeyEvent keyEvent) {
        if (i10 != 4) {
            if (i10 == 25 || i10 == 24) {
                return super.onKeyDown(i10, keyEvent);
            }
            return false;
        }
        VVWorkspaceAdapter vVWorkspaceAdapter = this.f18971j;
        if (vVWorkspaceAdapter == null ? false : vVWorkspaceAdapter.b) {
            Ji(false);
            return true;
        }
        LogU.i("VVWorkspaceActivity", "exit");
        finish();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        if (this.f18975n == null) {
            this.f18975n = new C1540c();
        }
        C1540c c1540c = this.f18975n;
        c1540c.getClass();
        C1540c.a();
        int i10 = c1540c.f15643a;
        if (i10 != -1) {
            setVolumeControlStream(i10);
        }
        setVolumeControlStream(1);
        AlertDialog alertDialog = this.f18974m;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        VVWorkspaceAdapter vVWorkspaceAdapter = this.f18971j;
        if (vVWorkspaceAdapter != null) {
            vVWorkspaceAdapter.f();
        }
        Z.a.f().V();
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (isFinishing()) {
            return;
        }
        finish();
    }
}

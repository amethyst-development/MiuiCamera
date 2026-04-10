package com.xiaomi.microfilm.vlogpro.vp;

import A.N2;
import A.O;
import A.W;
import A.X;
import Ib.g;
import Ib.i;
import Nc.p;
import Nc.s;
import Xb.C1116f;
import Xb.t;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.observeable.e;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.RequestOptions;
import com.xiaomi.microfilm.vlogpro.vp.a;
import h0.C2671f;
import java.io.File;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.x;
import miuix.recyclerview.widget.RecyclerView;
import org.json.JSONException;
import org.json.JSONObject;
import s0.C3290b;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class VPWorkspaceActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ int f19146k = 0;
    public RecyclerView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public VPWorkspaceAdapter f19147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f19148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s f19149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p f19150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public AlertDialog f19151j;

    public static class a extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19152a;
        public int b;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull androidx.recyclerview.widget.RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            boolean z4 = childAdapterPosition == 0 || childAdapterPosition == 1;
            boolean z7 = childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1;
            int i10 = this.f19152a;
            if (z4) {
                rect.set(0, 0, 0, i10);
            } else if (z7) {
                rect.set(0, 0, 0, this.b);
            } else {
                rect.set(0, 0, 0, i10);
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public static void Li(String str) {
        i iVar = new i();
        iVar.f3746a = "key_vlog2_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Ob.a(str, null, null, null, null, null));
        iVar.d();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Ji(com.xiaomi.microfilm.vlogpro.vp.a aVar) {
        String strL;
        Li("workspace_continue");
        VPItem vPItemC = this.f19150i.c(aVar.b);
        if (vPItemC == null) {
            Log.d("VPWorkspaceActivity", "createFromRawInfo", new Object[0]);
            StringBuilder sb2 = new StringBuilder();
            sb2.append(aVar.f19177c);
            try {
                strL = t.l(new File(W.h(sb2, File.separator, "raw_info")));
            } catch (IOException e) {
                Log.e("VPItem", X.h(e, new StringBuilder("createFromRawInfo: ")), new Object[0]);
                strL = null;
            }
            if (TextUtils.isEmpty(strL)) {
                vPItemC = null;
                if (vPItemC == null) {
                    Log.d("VPWorkspaceActivity", "create failed", new Object[0]);
                    return;
                }
            } else {
                VPItem vPItem = new VPItem();
                try {
                    vPItem.parseSummaryData(new JSONObject(strL), 0);
                    String str = X.g.f9971g + vPItem.f15870id + File.separator;
                    if (vPItem.simpleVerification(str)) {
                        Log.d("VPItem", N2.g("createFromRawInfo resourceOutputFolder: ", str), new Object[0]);
                        vPItem.onDecompressFinished(str, false);
                        vPItemC = vPItem;
                    }
                } catch (JSONException e2) {
                    Log.w("VPItem", e2);
                }
                if (vPItemC == null) {
                }
            }
        }
        TreeMap<Integer, a.b> treeMap = aVar.f19179g;
        boolean z4 = treeMap.size() > 0;
        Log.d("VPWorkspaceItem", O.b("createTempRecordedCache cache: ", z4), new Object[0]);
        if (z4) {
            TreeMap<Integer, a.b> treeMap2 = new TreeMap<>();
            aVar.f19180h = treeMap2;
            treeMap2.putAll(treeMap);
        }
        Z.a.g().y(vPItemC);
        e eVar = (e) Z.a.d().a(e.class);
        eVar.rollbackData();
        eVar.b = aVar;
        if (C3290b.U()) {
            setRequestedOrientation(C3294f.l(aVar.h(), Q1.a.f7969a));
        }
        Z.a.f().Y(219);
        finish();
    }

    public final boolean Ki() {
        if (!this.f19149h.isEmpty()) {
            return false;
        }
        this.f19148g.setVisibility(0);
        this.e.setImportantForAccessibility(2);
        this.b.getActionBar().l(null);
        return true;
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!"vp".equals(getIntent().getStringExtra("data"))) {
            Log.d("VPWorkspaceActivity", "finish from self-start ", new Object[0]);
            finish();
            return;
        }
        getIntent().removeExtra("data");
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.G()) {
            C3290b.I(this);
        }
        setContentView(R.layout.ee2);
        if (C1116f.n(getIntent())) {
            setShowWhenLocked(true);
        }
        ActionBar actionBar = this.b.getActionBar();
        if (actionBar != null) {
            actionBar.setTitle(R.string.fr8);
        }
        this.e = (miuix.recyclerview.widget.RecyclerView) findViewById(R.id.vp_work_space_list);
        this.f19148g = findViewById(R.id.vp_workspace_empty_view);
        s sVar = new s();
        this.f19149h = sVar;
        sVar.restoreWorkspace(219);
        if (!Ki()) {
            C2671f c2671f = (C2671f) Z.a.d().a(C2671f.class);
            c2671f.getClass();
            String country = Locale.getDefault().getCountry();
            p pVar = c2671f.f22302a;
            p pVar2 = (pVar == null || !pVar.d.equals(country)) ? null : c2671f.f22302a;
            this.f19150i = pVar2;
            if (pVar2 != null) {
                List<com.xiaomi.microfilm.vlogpro.vp.a> list = this.f19149h.getList();
                VPWorkspaceAdapter vPWorkspaceAdapter = new VPWorkspaceAdapter();
                vPWorkspaceAdapter.f19153a = this;
                vPWorkspaceAdapter.b = list;
                new RequestOptions().diskCacheStrategy(DiskCacheStrategy.NONE);
                vPWorkspaceAdapter.f19157h = this;
                this.f19147f = vPWorkspaceAdapter;
                GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
                gridLayoutManager.setOrientation(1);
                this.e.setLayoutManager(gridLayoutManager);
                getResources().getDimensionPixelSize(R.dimen.dxl);
                int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.dus);
                int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.dxn);
                a aVar = new a();
                aVar.f19152a = dimensionPixelSize;
                aVar.b = dimensionPixelSize2;
                this.e.addItemDecoration(aVar);
                this.e.setAdapter(this.f19147f);
            }
        }
        x.a(this);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AlertDialog alertDialog = this.f19151j;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f19151j.dismiss();
    }
}

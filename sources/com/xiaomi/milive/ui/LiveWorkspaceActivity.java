package com.xiaomi.milive.ui;

import E2.g;
import Xb.C1116f;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.milive.b;
import com.xiaomi.milive.data.LiveMasterProcessing;
import com.xiaomi.milive.data.LiveWorkspace;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import miuix.appcompat.app.ActionBar;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.AppCompatActivity;
import miuix.appcompat.app.x;
import miuix.recyclerview.widget.RecyclerView;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public class LiveWorkspaceActivity extends AppCompatActivity implements b.c {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f19336j = 0;
    public RecyclerView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LiveWorkspaceAdapter f19337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f19338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AlertDialog f19339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LiveWorkspace f19340i;

    public static class a extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19341a;
        public int b;

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull androidx.recyclerview.widget.RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            super.getItemOffsets(rect, view, recyclerView, state);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            boolean z4 = childAdapterPosition == 0 || childAdapterPosition == 1;
            boolean z7 = childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1;
            int i10 = this.f19341a;
            if (z4) {
                rect.set(0, 0, 0, i10);
            } else if (z7) {
                rect.set(0, 0, 0, this.b);
            } else {
                rect.set(0, 0, 0, i10);
            }
        }
    }

    public final void Ji(LiveWorkspaceItem liveWorkspaceItem) {
        T4.a.c("mi_live_click_continue", "draft_page");
        LiveMasterProcessing liveMasterProcessing = (LiveMasterProcessing) Z.a.d().a(LiveMasterProcessing.class);
        liveMasterProcessing.reset();
        liveMasterProcessing.setCurrentWorkspaceItem(liveWorkspaceItem);
        Z.a.f().Y(190);
        finish();
    }

    public final boolean Ki() {
        if (!this.f19340i.isEmpty()) {
            return false;
        }
        this.f19338g.setVisibility(0);
        this.e.setImportantForAccessibility(2);
        this.b.getActionBar().l(null);
        return true;
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(@Nullable Bundle bundle) {
        int i10 = 1;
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
        setContentView(R.layout.ebh);
        if (C1116f.n(getIntent())) {
            setShowWhenLocked(true);
        }
        ActionBar actionBar = this.b.getActionBar();
        if (actionBar != null) {
            actionBar.setTitle(R.string.fr8);
            actionBar.n(this);
        }
        this.e = (miuix.recyclerview.widget.RecyclerView) findViewById(R.id.live_work_space_list);
        this.f19338g = findViewById(R.id.live_workspace_empty_view);
        Single.just(Boolean.TRUE).observeOn(Schedulers.io()).map(new G3.b(this, i10)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new g(this, 2));
        x.a(this);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AlertDialog alertDialog = this.f19339h;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f19339h.dismiss();
    }
}

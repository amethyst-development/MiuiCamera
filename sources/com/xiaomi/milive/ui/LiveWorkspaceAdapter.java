package com.xiaomi.milive.ui;

import A.K2;
import A.O;
import A.W0;
import A.X0;
import A.b4;
import Ch.j;
import Dh.n;
import I2.r;
import Ib.g;
import M.i;
import Ob.a;
import Xb.C1116f;
import Xb.I;
import Xb.p;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.format.DateFormat;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.view.SupportMenuInflater;
import androidx.cardview.widget.CardView;
import androidx.core.math.MathUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.bumptech.glide.Glide;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.milive.b;
import com.xiaomi.milive.data.LiveWorkspaceItem;
import com.xiaomi.milive.ui.LiveWorkspaceActivity;
import com.xiaomi.milive.ui.LiveWorkspaceAdapter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes6.dex */
public class LiveWorkspaceAdapter extends RecyclerView.Adapter<WorkspaceItemHolder> implements View.OnFocusChangeListener, TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Activity f19342a;
    public List<LiveWorkspaceItem> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AlertDialog f19343c;
    public Disposable d;
    public EditText e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public TextView f19344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Charset f19345g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public b.c f19346h;

    public class WorkspaceItemHolder extends CommonRecyclerViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ int f19347h = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final TextView f19348a;
        public final View b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final CardView f19349c;
        public final ImageView d;
        public final LinearLayout e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final TextView f19350f;

        public WorkspaceItemHolder(View view) {
            super(view);
            this.b = view;
            CardView cardView = (CardView) view.findViewById(R.id.live_workspace_item);
            this.f19349c = cardView;
            this.f19348a = (TextView) view.findViewById(R.id.live_workspace_total_length);
            this.d = (ImageView) view.findViewById(R.id.live_workspace_item_cover);
            this.e = (LinearLayout) view.findViewById(R.id.live_workspace_item_layout);
            this.f19350f = (TextView) view.findViewById(R.id.live_workspace_item_time_text);
            ImageView imageView = (ImageView) view.findViewById(R.id.live_workspace_item_more_select);
            cardView.setOnClickListener(this);
            imageView.setOnClickListener(this);
            i.m(cardView, imageView);
        }

        @Override // android.view.View.OnClickListener
        @SuppressLint({"NonConstantResourceId"})
        public final void onClick(View view) {
            final int iIntValue = ((Integer) this.e.getTag()).intValue();
            int id2 = view.getId();
            LiveWorkspaceAdapter liveWorkspaceAdapter = LiveWorkspaceAdapter.this;
            if (id2 == R.id.live_workspace_item) {
                ((LiveWorkspaceActivity) liveWorkspaceAdapter.f19346h).Ji(liveWorkspaceAdapter.b.get(iIntValue));
            } else {
                if (id2 != R.id.live_workspace_item_more_select) {
                    return;
                }
                LiveWorkspaceAdapter.e("workspace_menu");
                n nVar = new n(liveWorkspaceAdapter.f19342a, this.f19349c, R.style.h66);
                new SupportMenuInflater(nVar.f2083a).inflate(R.menu.eog, nVar.b);
                nVar.e = new n.b() { // from class: Sc.m
                    @Override // Dh.n.b
                    public final void onMenuItemClick(MenuItem menuItem) {
                        int i10 = 3;
                        int i11 = 0;
                        int i12 = 1;
                        int i13 = LiveWorkspaceAdapter.WorkspaceItemHolder.f19347h;
                        LiveWorkspaceAdapter.WorkspaceItemHolder workspaceItemHolder = this.f8414a;
                        workspaceItemHolder.getClass();
                        int itemId = menuItem.getItemId();
                        final LiveWorkspaceAdapter liveWorkspaceAdapter2 = LiveWorkspaceAdapter.this;
                        liveWorkspaceAdapter2.getClass();
                        StringBuilder sb2 = new StringBuilder("menuItemClick index: ");
                        final int i14 = iIntValue;
                        Log.d("LiveWorkspaceAdapter", O.c(sb2, i14, itemId, ", itemId: "), new Object[0]);
                        b.c cVar = liveWorkspaceAdapter2.f19346h;
                        switch (itemId) {
                            case R.id.live_draft_delete /* 2131428474 */:
                                Ib.i iVar = new Ib.i();
                                iVar.f3746a = "key_milive_draft";
                                Ib.g gVar = new Ib.g();
                                gVar.f3742a = new LinkedHashMap();
                                gVar.b = new LinkedHashMap();
                                gVar.e = new LinkedHashMap();
                                iVar.b = gVar;
                                iVar.c("draft_delete", "attr_feature_name");
                                iVar.d();
                                LiveWorkspaceActivity liveWorkspaceActivity = (LiveWorkspaceActivity) cVar;
                                AlertDialog alertDialogB = p.b(liveWorkspaceActivity, null, liveWorkspaceActivity.getResources().getQuantityString(R.plurals.ep3, 1, 1), liveWorkspaceActivity.getText(R.string.fqs), new M2.a(liveWorkspaceActivity, i14, 2), null, null, liveWorkspaceActivity.getString(R.string.fu2), new H1.i(i12));
                                liveWorkspaceActivity.f19339h = alertDialogB;
                                alertDialogB.setOnDismissListener(new i(liveWorkspaceActivity, i11));
                                if (i14 == 0) {
                                    Z.a.f().Z(false);
                                }
                                break;
                            case R.id.live_draft_record /* 2131428475 */:
                                ((LiveWorkspaceActivity) cVar).Ji(liveWorkspaceAdapter2.b.get(i14));
                                break;
                            case R.id.live_draft_rename /* 2131428476 */:
                                Ib.i iVar2 = new Ib.i();
                                iVar2.f3746a = "key_milive_draft";
                                Ib.g gVar2 = new Ib.g();
                                gVar2.f3742a = new LinkedHashMap();
                                gVar2.b = new LinkedHashMap();
                                gVar2.e = new LinkedHashMap();
                                iVar2.b = gVar2;
                                iVar2.c("draft_rename", "attr_feature_name");
                                iVar2.d();
                                Activity activity = liveWorkspaceAdapter2.f19342a;
                                AlertDialog.a aVar = new AlertDialog.a(activity);
                                View viewInflate = LayoutInflater.from(activity).inflate(R.layout.e8p, (ViewGroup) null);
                                liveWorkspaceAdapter2.f19344f = (TextView) viewInflate.findViewById(R.id.vp_user_define_words_tips);
                                liveWorkspaceAdapter2.e = (EditText) viewInflate.findViewById(R.id.vp_user_define_words);
                                liveWorkspaceAdapter2.e.setFilters(new InputFilter[]{new K2(activity.getResources().getInteger(R.integer.e4n))});
                                liveWorkspaceAdapter2.e.addTextChangedListener(liveWorkspaceAdapter2);
                                liveWorkspaceAdapter2.e.setOnFocusChangeListener(liveWorkspaceAdapter2);
                                liveWorkspaceAdapter2.e.setFocusable(true);
                                liveWorkspaceAdapter2.e.setFocusableInTouchMode(true);
                                PublishSubject publishSubjectCreate = PublishSubject.create();
                                aVar.I(activity.getResources().getString(R.string.gwn));
                                aVar.K(viewInflate);
                                aVar.C(activity.getString(R.string.ffs), new r(publishSubjectCreate, 1));
                                aVar.s(R.string.ffo, new j());
                                liveWorkspaceAdapter2.d = Observable.merge(bc.d.a(liveWorkspaceAdapter2.e), publishSubjectCreate).throttleFirst(500L, TimeUnit.MILLISECONDS).map(new W0(liveWorkspaceAdapter2, i10)).observeOn(Schedulers.io()).map(new X0(liveWorkspaceAdapter2, i10)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Consumer() { // from class: Sc.k
                                    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
                                    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
                                    @Override // io.reactivex.functions.Consumer
                                    /*
                                        Code decompiled incorrectly, please refer to instructions dump.
                                    */
                                    public final void accept(Object obj) {
                                        String upperCase;
                                        Pair pair = (Pair) obj;
                                        LiveWorkspaceAdapter liveWorkspaceAdapter3 = liveWorkspaceAdapter2;
                                        if (liveWorkspaceAdapter3.f19343c != null) {
                                            if (((Boolean) pair.second).booleanValue()) {
                                                b4.c(liveWorkspaceAdapter3.f19342a, R.string.fed, false);
                                            } else {
                                                String str = (String) pair.first;
                                                if (liveWorkspaceAdapter3.e == null) {
                                                    upperCase = null;
                                                    if (upperCase != null) {
                                                        List<LiveWorkspaceItem> list = liveWorkspaceAdapter3.b;
                                                        int i15 = i14;
                                                        LiveWorkspaceItem liveWorkspaceItem = list.get(i15);
                                                        liveWorkspaceItem.getVideoSegment().setName(upperCase);
                                                        liveWorkspaceItem.saveWorkspace();
                                                        liveWorkspaceAdapter3.notifyItemChanged(i15);
                                                    }
                                                } else {
                                                    String strTrim = str.trim();
                                                    if (!TextUtils.isEmpty(strTrim)) {
                                                        upperCase = strTrim.toUpperCase(Locale.ENGLISH);
                                                    }
                                                    if (upperCase != null) {
                                                    }
                                                }
                                            }
                                            liveWorkspaceAdapter3.f19343c.dismiss();
                                            liveWorkspaceAdapter3.f19343c = null;
                                        }
                                        LiveWorkspaceAdapter.e("workspace_rename_confirm");
                                    }
                                });
                                AlertDialog alertDialogA = aVar.a();
                                liveWorkspaceAdapter2.f19343c = alertDialogA;
                                alertDialogA.setOnShowListener(new DialogInterface.OnShowListener() { // from class: Sc.l
                                    @Override // android.content.DialogInterface.OnShowListener
                                    public final void onShow(DialogInterface dialogInterface) {
                                        LiveWorkspaceAdapter liveWorkspaceAdapter3 = liveWorkspaceAdapter2;
                                        Activity activity2 = liveWorkspaceAdapter3.f19342a;
                                        if (activity2 != null && C1116f.n(activity2.getIntent())) {
                                            activity2.setShowWhenLocked(true);
                                        }
                                        liveWorkspaceAdapter3.e.setText(liveWorkspaceAdapter3.b.get(i14).getVideoSegment().getName());
                                        liveWorkspaceAdapter3.e.selectAll();
                                        if (liveWorkspaceAdapter3.f19345g == null) {
                                            liveWorkspaceAdapter3.f19345g = Charset.forName(K2.a());
                                        }
                                        liveWorkspaceAdapter3.f19344f.setText(Global.getContext().getString(R.string.gwt, Integer.valueOf(Ch.j.j(liveWorkspaceAdapter3.e.getText().toString()).getBytes(liveWorkspaceAdapter3.f19345g).length), Integer.valueOf(activity2.getResources().getInteger(R.integer.e4n))));
                                        I.f(liveWorkspaceAdapter3.e);
                                    }
                                });
                                liveWorkspaceAdapter2.f19343c.show();
                                liveWorkspaceAdapter2.e.requestFocus();
                                break;
                        }
                    }
                };
                nVar.b(0, liveWorkspaceAdapter.f19342a.getResources().getDimensionPixelSize(R.dimen.c41));
            }
        }
    }

    public LiveWorkspaceAdapter() {
        throw null;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public static void e(String str) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_vlog2_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new a(str, null, null, null, null, null));
        iVar.d();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10) {
        WorkspaceItemHolder workspaceItemHolder = (WorkspaceItemHolder) viewHolder;
        workspaceItemHolder.b.setTag(Integer.valueOf(i10));
        workspaceItemHolder.e.setTag(Integer.valueOf(i10));
        LiveWorkspaceItem liveWorkspaceItem = this.b.get(i10);
        String lastThumbPath = liveWorkspaceItem.getLastThumbPath();
        if (!TextUtils.isEmpty(lastThumbPath)) {
            File file = new File(lastThumbPath);
            if (file.exists() && file.length() >= 50) {
                ImageView imageView = workspaceItemHolder.d;
                Object tag = imageView.getTag();
                if (tag instanceof Disposable) {
                    ((Disposable) tag).dispose();
                    imageView.setTag(null);
                }
                Glide.with(this.f19342a).load(lastThumbPath).into(imageView);
            }
        }
        workspaceItemHolder.f19348a.setText(Ti.b.d(MathUtils.clamp(liveWorkspaceItem.getTotalDuration(), 1000L, 60000L)));
        long lastModifiedTime = liveWorkspaceItem.getLastModifiedTime();
        String name = liveWorkspaceItem.getVideoSegment().getName();
        if (TextUtils.isEmpty(name)) {
            name = DateFormat.format("yyyy/MM/dd kk:mm", lastModifiedTime).toString();
        }
        workspaceItemHolder.f19350f.setText(name);
        workspaceItemHolder.f19349c.setContentDescription(name);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new WorkspaceItemHolder(LayoutInflater.from(this.f19342a).inflate(R.layout.ebi, viewGroup, false));
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z4) {
        AlertDialog alertDialog;
        if (z4 && (alertDialog = this.f19343c) != null && alertDialog.isShowing()) {
            this.f19343c.getWindow().setSoftInputMode(5);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.f19345g == null) {
            this.f19345g = Charset.forName(K2.a());
        }
        this.f19344f.setText(Global.getContext().getString(R.string.gwt, Integer.valueOf(j.j(charSequence.toString()).getBytes(this.f19345g).length), Integer.valueOf(this.f19342a.getResources().getInteger(R.integer.e4n))));
    }
}

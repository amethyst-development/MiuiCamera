package com.xiaomi.microfilm.vlogpro.vp;

import A.K2;
import Dh.n;
import I2.p;
import Ib.g;
import M.i;
import Xb.I;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.format.DateFormat;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import bi.j;
import com.android.camera.R;
import com.android.camera.fragment.CommonRecyclerViewHolder;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.internal.view.menu.MenuBuilder;
import com.bumptech.glide.Glide;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.microfilm.vlogpro.vp.a;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes6.dex */
public class VPWorkspaceAdapter extends RecyclerView.Adapter<WorkspaceItemHolder> implements View.OnFocusChangeListener, TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public VPWorkspaceActivity f19153a;
    public List<a> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AlertDialog f19154c;
    public Disposable d;
    public Charset e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f19155f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TextView f19156g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public VPWorkspaceActivity f19157h;

    public class WorkspaceItemHolder extends CommonRecyclerViewHolder implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final View f19158a;
        public final CardView b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ImageView f19159c;
        public final LinearLayout d;
        public final TextView e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final TextView f19160f;

        public WorkspaceItemHolder(View view) {
            super(view);
            this.f19158a = view;
            CardView cardView = (CardView) view.findViewById(R.id.vp_workspace_item);
            this.b = cardView;
            this.f19159c = (ImageView) view.findViewById(R.id.vp_workspace_item_cover);
            this.e = (TextView) view.findViewById(R.id.vp_workspace_item_title);
            this.d = (LinearLayout) view.findViewById(R.id.vp_workspace_item_layout);
            this.f19160f = (TextView) view.findViewById(R.id.vp_workspace_item_time_text);
            ImageView imageView = (ImageView) view.findViewById(R.id.vp_workspace_item_more_select);
            cardView.setOnClickListener(this);
            imageView.setOnClickListener(this);
            i.m(cardView, imageView);
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            LinearLayout linearLayout = this.d;
            int iIntValue = ((Integer) linearLayout.getTag()).intValue();
            int id2 = view.getId();
            VPWorkspaceAdapter vPWorkspaceAdapter = VPWorkspaceAdapter.this;
            if (id2 == R.id.vp_workspace_item) {
                vPWorkspaceAdapter.f19157h.Ji(vPWorkspaceAdapter.b.get(iIntValue));
                return;
            }
            if (id2 != R.id.vp_workspace_item_more_select) {
                return;
            }
            vPWorkspaceAdapter.getClass();
            VPWorkspaceAdapter.f("workspace_menu");
            n nVar = new n(vPWorkspaceAdapter.f19153a, linearLayout, 0);
            nVar.a().add(iIntValue, 1, 1, Global.getContext().getString(R.string.gwl));
            nVar.a().add(iIntValue, 2, 2, Global.getContext().getString(R.string.gwn));
            nVar.a().add(iIntValue, 3, 3, Global.getContext().getString(R.string.gwm));
            nVar.e = new p(vPWorkspaceAdapter, 2);
            n.a aVar = nVar.d;
            MenuBuilder menuBuilder = nVar.b;
            j jVar = aVar.f11595i0;
            ArrayList<MenuItem> arrayList = jVar.b;
            arrayList.clear();
            if (menuBuilder != null) {
                int size = menuBuilder.size();
                for (int i10 = 0; i10 < size; i10++) {
                    MenuItem item = menuBuilder.getItem(i10);
                    if (item.isVisible()) {
                        arrayList.add(item);
                    }
                }
            }
            jVar.notifyDataSetChanged();
            aVar.showAsDropDown(nVar.f2084c);
        }
    }

    public VPWorkspaceAdapter() {
        throw null;
    }

    @JacocoIgnore(ignore = false, key = "isSupportFeatureVlogProMode", type = 0)
    public static void f(String str) {
        Ib.i iVar = new Ib.i();
        iVar.f3746a = "key_vlog2_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new Ob.a(str, null, null, null, null, null));
        iVar.d();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    /* JADX DEBUG: Method merged with bridge method: onBindViewHolder(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;I)V */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@NonNull WorkspaceItemHolder workspaceItemHolder, int i10) {
        workspaceItemHolder.f19158a.setTag(Integer.valueOf(i10));
        workspaceItemHolder.d.setTag(Integer.valueOf(i10));
        a aVar = this.b.get(i10);
        Map.Entry<Integer, a.b> entryFirstEntry = aVar.d().firstEntry();
        String str = entryFirstEntry == null ? "" : entryFirstEntry.getValue().b;
        boolean zIsEmpty = TextUtils.isEmpty(str);
        VPWorkspaceActivity vPWorkspaceActivity = this.f19153a;
        if (!zIsEmpty) {
            File file = new File(str);
            if (file.exists() && file.length() >= 50) {
                ImageView imageView = workspaceItemHolder.f19159c;
                Object tag = imageView.getTag();
                if (tag instanceof Disposable) {
                    ((Disposable) tag).dispose();
                    imageView.setTag(null);
                }
                Glide.with((Activity) vPWorkspaceActivity).load(str).into(imageView);
            }
        }
        workspaceItemHolder.b.setContentDescription(aVar.f());
        String strF = aVar.f();
        TextView textView = workspaceItemHolder.e;
        textView.setText(strF);
        if (I.b(vPWorkspaceActivity)) {
            textView.setGravity(5);
        }
        workspaceItemHolder.f19160f.setText(DateFormat.format("yyyy/MM/dd kk:mm", aVar.e).toString());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public final RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i10) {
        return new WorkspaceItemHolder(LayoutInflater.from(this.f19153a).inflate(R.layout.ee3, viewGroup, false));
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z4) {
        AlertDialog alertDialog;
        if (z4 && (alertDialog = this.f19154c) != null && alertDialog.isShowing()) {
            this.f19154c.getWindow().setSoftInputMode(5);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        if (this.e == null) {
            this.e = Charset.forName(K2.a());
        }
        this.f19156g.setText(Global.getContext().getString(R.string.gwt, Integer.valueOf(Ch.j.j(charSequence.toString()).getBytes(this.e).length), Integer.valueOf(this.f19153a.getResources().getInteger(R.integer.e4n))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"RtlHardcoded"})
    public final void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i10, @NonNull List list) {
        WorkspaceItemHolder workspaceItemHolder = (WorkspaceItemHolder) viewHolder;
        if (list.isEmpty()) {
            onBindViewHolder(workspaceItemHolder, i10);
            return;
        }
        if (list.get(0) instanceof Boolean) {
            a aVar = this.b.get(i10);
            workspaceItemHolder.e.setText(aVar.f());
            if (I.b(this.f19153a)) {
                workspaceItemHolder.e.setGravity(5);
            }
            workspaceItemHolder.f19160f.setText(DateFormat.format("yyyy/MM/dd kk:mm", aVar.e).toString());
        }
    }
}

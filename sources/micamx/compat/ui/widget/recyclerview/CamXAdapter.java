package micamx.compat.ui.widget.recyclerview;

import A.N2;
import We.j;
import We.s;
import android.content.Context;
import android.util.NoSuchPropertyException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.IntRange;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerViewUtils;
import bh.ViewOnClickListenerC1401a;
import eh.InterfaceC2277a;
import eh.InterfaceC2278b;
import eh.InterfaceC2280d;
import eh.InterfaceC2281e;
import eh.InterfaceC2282f;
import gh.InterfaceC2654a;
import gh.ViewOnClickListenerC2655b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import lf.l;
import lf.p;
import micamx.compat.ui.widget.recyclerview.CamXAdapter;
import micamx.compat.ui.widget.recyclerview.listener.DefaultItemTouchCallback;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lmicamx/compat/ui/widget/recyclerview/CamXAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lmicamx/compat/ui/widget/recyclerview/CamXAdapter$BaseViewHolder;", "<init>", "()V", "BaseViewHolder", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public class CamXAdapter extends RecyclerView.Adapter<BaseViewHolder> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f24227m = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RecyclerView f24228a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f24229c;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f24236l;
    public final ArrayList b = new ArrayList();
    public final LinkedHashMap d = new LinkedHashMap();
    public final LinkedHashMap e = new LinkedHashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<Integer, j<p<BaseViewHolder, Integer, s>, Boolean>> f24230f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap<Integer, p<BaseViewHolder, Integer, s>> f24231g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ItemTouchHelper f24232h = new ItemTouchHelper(new DefaultItemTouchCallback());

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f24233i = 500;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f24234j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ArrayList f24235k = new ArrayList();

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lmicamx/compat/ui/widget/recyclerview/CamXAdapter$BaseViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public final class BaseViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int f24237c = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f24238a;

        public static final class a extends Lambda implements l<View, s> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Map.Entry<Integer, j<p<BaseViewHolder, Integer, s>, Boolean>> f24239a;
            public final /* synthetic */ CamXAdapter b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ BaseViewHolder f24240c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Map.Entry<Integer, j<p<BaseViewHolder, Integer, s>, Boolean>> entry, CamXAdapter camXAdapter, BaseViewHolder baseViewHolder) {
                super(1);
                this.f24239a = entry;
                this.b = camXAdapter;
                this.f24240c = baseViewHolder;
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
            @Override // lf.l
            public final s invoke(View view) {
                View setOnDebounceClickListener = view;
                kotlin.jvm.internal.l.f(setOnDebounceClickListener, "$this$setOnDebounceClickListener");
                p<BaseViewHolder, Integer, s> pVar = this.f24239a.getValue().f9910a;
                if (pVar == null) {
                    int i10 = CamXAdapter.f24227m;
                    this.b.getClass();
                    pVar = null;
                }
                if (pVar != null) {
                    pVar.mo1invoke(this.f24240c, Integer.valueOf(setOnDebounceClickListener.getId()));
                }
                return s.f9920a;
            }
        }

        public BaseViewHolder(View view) {
            super(view);
            kotlin.jvm.internal.l.c(CamXAdapter.this.f24229c);
            for (Map.Entry<Integer, j<p<BaseViewHolder, Integer, s>, Boolean>> entry : CamXAdapter.this.f24230f.entrySet()) {
                View viewFindViewById = this.itemView.findViewById(entry.getKey().intValue());
                if (viewFindViewById != null) {
                    if (entry.getValue().b.booleanValue()) {
                        viewFindViewById.setOnClickListener(new ViewOnClickListenerC1401a(0, entry, CamXAdapter.this, this));
                    } else {
                        CamXAdapter camXAdapter = CamXAdapter.this;
                        viewFindViewById.setOnClickListener(new ViewOnClickListenerC2655b(camXAdapter.f24233i, new a(entry, camXAdapter, this)));
                    }
                }
            }
            for (final Map.Entry<Integer, p<BaseViewHolder, Integer, s>> entry2 : CamXAdapter.this.f24231g.entrySet()) {
                View viewFindViewById2 = this.itemView.findViewById(entry2.getKey().intValue());
                if (viewFindViewById2 != null) {
                    final CamXAdapter camXAdapter2 = CamXAdapter.this;
                    viewFindViewById2.setOnLongClickListener(new View.OnLongClickListener() { // from class: bh.b
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            int i10 = CamXAdapter.BaseViewHolder.f24237c;
                            Map.Entry longClickListener = entry2;
                            kotlin.jvm.internal.l.f(longClickListener, "$longClickListener");
                            CamXAdapter this$0 = camXAdapter2;
                            kotlin.jvm.internal.l.f(this$0, "this$0");
                            CamXAdapter.BaseViewHolder this$1 = this;
                            kotlin.jvm.internal.l.f(this$1, "this$1");
                            p pVar = (p) longClickListener.getValue();
                            if (pVar == null) {
                                int i11 = CamXAdapter.f24227m;
                                pVar = null;
                            }
                            if (pVar == null) {
                                return true;
                            }
                            pVar.mo1invoke(this$1, Integer.valueOf(view2.getId()));
                            return true;
                        }
                    });
                }
            }
        }
    }

    public static final class a extends Lambda implements InterfaceC2906a<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f24241a = new a(0);

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final Boolean invoke() {
            boolean z4;
            try {
                Class.forName("androidx.databinding.DataBindingUtil");
                z4 = true;
            } catch (Throwable unused) {
                z4 = false;
            }
            return Boolean.valueOf(z4);
        }
    }

    static {
        Ag.a.w(a.f24241a);
    }

    public CamXAdapter() {
        new ArrayList();
        this.f24236l = true;
    }

    public final <M> M e(@IntRange(from = 0) int i10) {
        if (this.f24234j.size() > 0 && i10 < this.f24234j.size()) {
            return (M) this.f24234j.get(i10);
        }
        if (f(i10)) {
            return (M) this.f24235k.get(i10 - this.f24234j.size());
        }
        kotlin.jvm.internal.l.c(null);
        this.f24234j.size();
        throw null;
    }

    public final boolean f(@IntRange(from = 0) int i10) {
        return this.f24235k.size() > 0 && i10 >= this.f24234j.size() && i10 < getItemCount();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean g(int i10) {
        InterfaceC2280d interfaceC2280d = null;
        if ((this.f24234j.size() > 0 && i10 < this.f24234j.size()) == true) {
            Object obj = this.f24234j.get(i10);
            interfaceC2280d = (InterfaceC2280d) (obj instanceof InterfaceC2280d ? obj : null);
        } else if (f(i10)) {
            Object obj2 = this.f24235k.get(i10 - this.f24234j.size());
            interfaceC2280d = (InterfaceC2280d) (obj2 instanceof InterfaceC2280d ? obj2 : null);
        }
        return interfaceC2280d != null && interfaceC2280d.a() && this.f24236l;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.f24235k.size() + this.f24234j.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i10) {
        InterfaceC2282f interfaceC2282f = null;
        if (this.f24234j.size() > 0 && i10 < this.f24234j.size()) {
            Object obj = this.f24234j.get(i10);
            interfaceC2282f = (InterfaceC2282f) (obj instanceof InterfaceC2282f ? obj : null);
        } else if (f(i10)) {
            Object obj2 = this.f24235k.get(i10 - this.f24234j.size());
            interfaceC2282f = (InterfaceC2282f) (obj2 instanceof InterfaceC2282f ? obj2 : null);
        }
        if (interfaceC2282f != null) {
            return interfaceC2282f.getItemId();
        }
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i10) {
        Object objE = e(i10);
        Class<?> cls = objE.getClass();
        p pVar = (p) this.d.get(cls);
        if (pVar != null) {
            return ((Number) pVar.mo1invoke(objE, Integer.valueOf(i10))).intValue();
        }
        for (Map.Entry entry : this.e.entrySet()) {
            Class cls2 = (Class) entry.getKey();
            p pVar2 = (p) entry.getValue();
            if (cls2.isAssignableFrom(cls)) {
                return ((Number) pVar2.mo1invoke(objE, Integer.valueOf(i10))).intValue();
            }
        }
        throw new NoSuchPropertyException(N2.f(cls, new StringBuilder("Please add item model type : addType<"), ">(R.layout.item)"));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        kotlin.jvm.internal.l.f(recyclerView, "recyclerView");
        this.f24228a = recyclerView;
        if (this.f24229c == null) {
            this.f24229c = recyclerView.getContext();
        }
        ItemTouchHelper itemTouchHelper = this.f24232h;
        if (itemTouchHelper != null) {
            itemTouchHelper.attachToRecyclerView(recyclerView);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10) {
        BaseViewHolder holder = (BaseViewHolder) viewHolder;
        kotlin.jvm.internal.l.f(holder, "holder");
        Object model = e(i10);
        kotlin.jvm.internal.l.f(model, "model");
        holder.f24238a = model;
        CamXAdapter camXAdapter = CamXAdapter.this;
        for (InterfaceC2654a interfaceC2654a : camXAdapter.b) {
            kotlin.jvm.internal.l.c(camXAdapter.f24228a);
            holder.getAdapterPosition();
            interfaceC2654a.a();
        }
        if (model instanceof InterfaceC2281e) {
            holder.getLayoutPosition();
            camXAdapter.f24234j.size();
            ((InterfaceC2281e) model).a();
        }
        if (model instanceof InterfaceC2278b) {
            ((InterfaceC2278b) model).a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i10) {
        kotlin.jvm.internal.l.f(parent, "parent");
        View itemView = LayoutInflater.from(parent.getContext()).inflate(i10, parent, false);
        kotlin.jvm.internal.l.e(itemView, "itemView");
        BaseViewHolder baseViewHolder = new BaseViewHolder(itemView);
        RecyclerViewUtils.setItemViewType(baseViewHolder, i10);
        return baseViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        BaseViewHolder holder = (BaseViewHolder) viewHolder;
        kotlin.jvm.internal.l.f(holder, "holder");
        holder.getLayoutPosition();
        Object obj = holder.f24238a;
        if (obj == null) {
            kotlin.jvm.internal.l.n("_data");
            throw null;
        }
        if (!(obj instanceof InterfaceC2277a)) {
            obj = null;
        }
        InterfaceC2277a interfaceC2277a = (InterfaceC2277a) obj;
        if (interfaceC2277a != null) {
            interfaceC2277a.a();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        BaseViewHolder holder = (BaseViewHolder) viewHolder;
        kotlin.jvm.internal.l.f(holder, "holder");
        Object obj = holder.f24238a;
        if (obj == null) {
            kotlin.jvm.internal.l.n("_data");
            throw null;
        }
        if (!(obj instanceof InterfaceC2277a)) {
            obj = null;
        }
        InterfaceC2277a interfaceC2277a = (InterfaceC2277a) obj;
        if (interfaceC2277a != null) {
            interfaceC2277a.b();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i10, List payloads) {
        BaseViewHolder holder = (BaseViewHolder) viewHolder;
        kotlin.jvm.internal.l.f(holder, "holder");
        kotlin.jvm.internal.l.f(payloads, "payloads");
        super.onBindViewHolder(holder, i10, payloads);
    }
}

package d2;

import A.C0577j0;
import A.C0628t2;
import V3.L;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import f0.C2310l;
import java.util.List;
import java.util.function.Consumer;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements h, EffectItemAdapter.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinearLayout f20618a;
    public final C2310l b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CvLensAdapter f20619c;
    public final FrameLayout d;
    public RecyclerView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public LinearLayoutManagerWrapper f20620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f20621g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f20622h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f20623i = true;

    public b(Context context, LinearLayout linearLayout) {
        this.f20618a = linearLayout;
        FrameLayout frameLayout = (FrameLayout) linearLayout.findViewById(R.id.e78);
        this.d = frameLayout;
        if (frameLayout == null) {
            ((ViewStub) linearLayout.findViewById(R.id.beauty_lens_list_stub)).inflate();
            this.d = (FrameLayout) linearLayout.findViewById(R.id.e78);
            this.e = (RecyclerView) linearLayout.findViewById(R.id.beauty_lens_list);
            LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(context, 0, false, "beauty_lens_list");
            this.f20620f = linearLayoutManagerWrapper;
            this.e.setLayoutManager(linearLayoutManagerWrapper);
            DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
            defaultItemAnimator.setChangeDuration(150L);
            defaultItemAnimator.setMoveDuration(150L);
            defaultItemAnimator.setAddDuration(150L);
            this.e.setItemAnimator(defaultItemAnimator);
            this.e.addItemDecoration(new CvLensAdapter.CvLensItemPadding(context));
        } else {
            RecyclerView recyclerView = (RecyclerView) linearLayout.findViewById(R.id.beauty_lens_list);
            this.e = recyclerView;
            this.f20620f = (LinearLayoutManagerWrapper) recyclerView.getLayoutManager();
        }
        C2310l c2310l = (C2310l) Z.a.i().v(C2310l.class);
        this.b = c2310l;
        this.f20619c = new CvLensAdapter(context, c2310l);
    }

    public final void a(int i10) {
        if (i10 != -1) {
            this.f20622h = this.f20621g;
            this.f20621g = i10;
            CvLensAdapter cvLensAdapter = this.f20619c;
            cvLensAdapter.scrollIfNeed(i10);
            final int i11 = this.f20622h;
            final int i12 = this.f20621g;
            EffectItemAdapter.b bVar = new EffectItemAdapter.b(false, i11);
            EffectItemAdapter.b bVar2 = new EffectItemAdapter.b(true, i12);
            C2310l c2310l = this.b;
            if (i11 > -1) {
                if (C0628t2.f402f.d && c2310l != null) {
                    int i13 = c2310l.getItems().get(i11).f12799k;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.e.findViewHolderForAdapterPosition(i11);
                    if (viewHolderFindViewHolderForAdapterPosition != null) {
                        View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                        Context context = this.e.getContext();
                        if (i13 <= 0) {
                            i13 = R.string.fow;
                        }
                        view.setContentDescription(context.getString(i13));
                    }
                }
                cvLensAdapter.notifyItemChanged(i11, bVar);
            }
            if (i12 > -1) {
                if (C0628t2.f402f.d && c2310l != null) {
                    int i14 = c2310l.getItems().get(i12).f12799k;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.e.findViewHolderForAdapterPosition(i12);
                    if (viewHolderFindViewHolderForAdapterPosition2 != null) {
                        cvLensAdapter.setAccessible(viewHolderFindViewHolderForAdapterPosition2.itemView, i14, true);
                    }
                }
                cvLensAdapter.notifyItemChanged(i12, bVar2);
            }
            L.impl().ifPresent(new Consumer() { // from class: d2.a
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((L) obj).Df(i12, i11);
                }
            });
        }
    }

    @Override // d2.h
    public final void b() {
        O.b.d(this.d);
        O.b.d(this.e);
    }

    @Override // d2.h
    public final boolean d() {
        if (this.e.getVisibility() != 0) {
            return false;
        }
        this.f20623i = false;
        return true;
    }

    @Override // d2.h
    public final void g(Context context) {
    }

    @Override // d2.h
    public final boolean h() {
        return m(this.e);
    }

    @Override // d2.h
    public final void j(Context context) {
        this.e = (RecyclerView) this.f20618a.findViewById(R.id.beauty_lens_list);
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.d.getLayoutParams();
        if (C3290b.e()) {
            layoutParams.width = -2;
            layoutParams.height = -1;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        LinearLayoutManagerWrapper linearLayoutManagerWrapper = new LinearLayoutManagerWrapper(context, !C3290b.U() ? 1 : 0, false, "beauty_lens_list");
        this.f20620f = linearLayoutManagerWrapper;
        this.e.setLayoutManager(linearLayoutManagerWrapper);
    }

    @Override // d2.h
    public final void k(Context context) {
        this.f20623i = true;
        O.a.d(this.d);
        O.a.d(this.e);
        C2310l c2310l = this.b;
        int iFindIndexOfValue = c2310l.findIndexOfValue(c2310l.getComponentValue(171));
        this.f20621g = iFindIndexOfValue;
        CvLensAdapter cvLensAdapter = this.f20619c;
        cvLensAdapter.setSelectedIndex(iFindIndexOfValue);
        cvLensAdapter.setOnItemSelectListener(new C0577j0(this, 5));
        this.e.setAdapter(cvLensAdapter);
        L.impl().ifPresent(new com.xiaomi.microfilm.vlog.mode.a(this, 3));
    }

    @Override // d2.h
    public final void l() {
    }

    @Override // d2.h
    public final void provideRotateItem(List<View> list, int i10) {
        RecyclerView recyclerView;
        CvLensAdapter cvLensAdapter = this.f20619c;
        if (cvLensAdapter == null || (recyclerView = this.e) == null || !m(recyclerView)) {
            return;
        }
        for (int i11 = 0; i11 < this.e.getChildCount(); i11++) {
            list.add(this.e.getChildAt(i11));
        }
        int iFindFirstVisibleItemPosition = this.f20620f.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.f20620f.findLastVisibleItemPosition();
        for (int i12 = 0; i12 < iFindFirstVisibleItemPosition; i12++) {
            cvLensAdapter.notifyItemChanged(i12);
        }
        while (true) {
            iFindLastVisibleItemPosition++;
            if (iFindLastVisibleItemPosition >= cvLensAdapter.getItemCount()) {
                return;
            } else {
                cvLensAdapter.notifyItemChanged(iFindLastVisibleItemPosition);
            }
        }
    }
}

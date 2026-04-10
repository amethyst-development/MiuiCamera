package d2;

import A.C0628t2;
import A3.C0739x;
import V3.L;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import e0.q;
import f0.O;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public O f20625a;
    public CvLensAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FrameLayout f20626c;
    public RecyclerView d;
    public int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20627f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20628g;

    public final void a(int i10) {
        if (i10 != -1) {
            this.f20627f = this.e;
            this.e = i10;
            CvLensAdapter cvLensAdapter = this.b;
            cvLensAdapter.scrollIfNeed(i10);
            int i11 = this.f20627f;
            int i12 = this.e;
            if (cvLensAdapter == null) {
                return;
            }
            EffectItemAdapter.b bVar = new EffectItemAdapter.b(false, i11);
            EffectItemAdapter.b bVar2 = new EffectItemAdapter.b(true, i12);
            O o10 = this.f20625a;
            if (i11 > -1) {
                if (C0628t2.f402f.d && o10 != null) {
                    int i13 = o10.getItems().get(i11).f12799k;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.d.findViewHolderForAdapterPosition(i11);
                    if (viewHolderFindViewHolderForAdapterPosition != null) {
                        View view = viewHolderFindViewHolderForAdapterPosition.itemView;
                        Context context = this.d.getContext();
                        if (i13 <= 0) {
                            i13 = R.string.fow;
                        }
                        view.setContentDescription(context.getString(i13));
                    }
                }
                cvLensAdapter.notifyItemChanged(i11, bVar);
            }
            if (i12 > -1) {
                if (C0628t2.f402f.d && o10 != null) {
                    int i14 = o10.getItems().get(i12).f12799k;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition2 = this.d.findViewHolderForAdapterPosition(i12);
                    if (viewHolderFindViewHolderForAdapterPosition2 != null) {
                        cvLensAdapter.setAccessible(viewHolderFindViewHolderForAdapterPosition2.itemView, i14, true);
                    }
                }
                cvLensAdapter.notifyItemChanged(i12, bVar2);
            }
        }
    }

    @Override // d2.h
    public final void b() {
        O.b.d(this.f20626c);
        O.b.d(this.d);
    }

    @Override // d2.h
    public final boolean d() {
        if (this.d.getVisibility() != 0) {
            return false;
        }
        this.f20628g = false;
        return true;
    }

    @Override // d2.h
    public final void g(Context context) {
    }

    @Override // d2.h
    public final boolean h() {
        return m(this.f20626c);
    }

    @Override // d2.h
    public final void j(Context context) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f20626c.getLayoutParams();
        if (C3290b.e()) {
            layoutParams.width = -2;
            layoutParams.height = -1;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        this.d.setLayoutManager(new LinearLayoutManagerWrapper(context, C3290b.U() ? 1 : 0, false, "beauty_lens_list"));
        RecyclerView recyclerView = this.d;
        CvLensAdapter cvLensAdapter = this.b;
        recyclerView.setAdapter(cvLensAdapter);
        if (cvLensAdapter != null) {
            cvLensAdapter.notifyItemChanged(this.e);
        }
    }

    @Override // d2.h
    public final void k(Context context) {
        this.f20628g = true;
        O.a.d(this.f20626c);
        O.a.d(this.d);
        q qVarF = Z.a.f();
        int iB = qVarF.B(qVarF.f21573r);
        O o10 = this.f20625a;
        int iFindIndexOfValue = o10.findIndexOfValue(o10.getComponentValue(iB));
        this.e = iFindIndexOfValue;
        CvLensAdapter cvLensAdapter = this.b;
        cvLensAdapter.setSelectedIndex(iFindIndexOfValue);
        cvLensAdapter.setOnItemSelectListener(new Fc.b(this, 8));
        this.d.setAdapter(cvLensAdapter);
        L.impl().ifPresent(new C0739x(this, 24));
    }

    @Override // d2.h
    public final void l() {
    }

    @Override // d2.h
    public final void provideRotateItem(List<View> list, int i10) {
    }
}

package d2;

import A.C0628t2;
import L0.C0911c;
import V3.B;
import V3.InterfaceC1084n;
import V3.L;
import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.android.camera.R;
import com.android.camera.data.data.v;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.EffectItemAdapter;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import e0.q;
import java.util.List;
import s0.C3290b;

/* JADX INFO: loaded from: classes2.dex */
public final class g implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.android.camera.data.data.c f20632a;
    public final CvLensAdapter b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final FrameLayout f20633c;
    public final RecyclerView d;
    public int e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f20634f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f20635g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f20636h = false;

    public g(Context context, LinearLayout linearLayout, com.android.camera.data.data.c cVar) {
        CvLensAdapter cVLensAdapter = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getCVLensAdapter(context, cVar);
        this.b = cVLensAdapter;
        FrameLayout frameLayout = (FrameLayout) linearLayout.findViewById(R.id.e83);
        this.f20633c = frameLayout;
        if (frameLayout == null) {
            ((ViewStub) linearLayout.findViewById(R.id.cv_lens_list_stub)).inflate();
            this.f20633c = (FrameLayout) linearLayout.findViewById(R.id.e83);
            this.d = (RecyclerView) linearLayout.findViewById(R.id.cv_lens_list);
            this.d.setLayoutManager(new LinearLayoutManagerWrapper(context, 0, false, "beauty_lens_list"));
            DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
            defaultItemAnimator.setChangeDuration(150L);
            defaultItemAnimator.setMoveDuration(150L);
            defaultItemAnimator.setAddDuration(150L);
            this.d.setItemAnimator(defaultItemAnimator);
            this.d.addItemDecoration(cVLensAdapter.getItemPadding(context));
        } else {
            RecyclerView recyclerView = (RecyclerView) linearLayout.findViewById(R.id.cv_lens_list);
            this.d = recyclerView;
        }
        this.f20632a = cVar;
    }

    public final void a(int i10) {
        if (i10 != -1) {
            this.f20634f = this.e;
            this.e = i10;
            CvLensAdapter cvLensAdapter = this.b;
            cvLensAdapter.setSelectedIndex(i10);
            cvLensAdapter.scrollIfNeed(i10);
            int i11 = this.f20634f;
            int i12 = this.e;
            if (cvLensAdapter == null) {
                return;
            }
            EffectItemAdapter.b bVar = new EffectItemAdapter.b(false, i11);
            EffectItemAdapter.b bVar2 = new EffectItemAdapter.b(true, i12);
            com.android.camera.data.data.c cVar = this.f20632a;
            if (i11 > -1) {
                if (C0628t2.f402f.d && cVar != null) {
                    int i13 = cVar.getItems().get(i11).f12799k;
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
                if (C0628t2.f402f.d && cVar != null) {
                    int i14 = cVar.getItems().get(i12).f12799k;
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
        O.b.d(this.f20633c);
        O.b.d(this.d);
    }

    @Override // d2.h
    public final boolean d() {
        if (this.d.getVisibility() != 0) {
            return false;
        }
        this.f20635g = false;
        return true;
    }

    @Override // d2.h
    public final void g(Context context) {
    }

    @Override // d2.h
    public final boolean h() {
        return m(this.f20633c);
    }

    @Override // d2.h
    public final void j(Context context) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f20633c.getLayoutParams();
        if (C3290b.e()) {
            layoutParams.width = -2;
            layoutParams.height = -1;
        } else {
            layoutParams.width = -1;
            layoutParams.height = -2;
        }
        if (this.d.getVisibility() == 0) {
            this.d.setLayoutManager(new LinearLayoutManagerWrapper(context, C3290b.U() ? 1 : 0, false, "beauty_lens_list"));
            RecyclerView recyclerView = this.d;
            CvLensAdapter cvLensAdapter = this.b;
            recyclerView.setAdapter(cvLensAdapter);
            if (cvLensAdapter != null) {
                cvLensAdapter.notifyItemChanged(this.e);
            }
        }
    }

    @Override // d2.h
    public final void k(Context context) {
        this.f20635g = true;
        O.a.d(this.f20633c);
        O.a.d(this.d);
        com.android.camera.data.data.c cVar = this.f20632a;
        int iFindIndexOfValue = cVar.findIndexOfValue(cVar.getComponentValue(171));
        this.e = iFindIndexOfValue;
        CvLensAdapter cvLensAdapter = this.b;
        cvLensAdapter.setSelectedIndex(iFindIndexOfValue);
        cvLensAdapter.setOnItemSelectListener(new BaseImageTextAdapter.a() { // from class: d2.e
            @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
            public final void d1(int i10, boolean z4, View view) {
                g gVar = this.f20629a;
                CvLensAdapter cvLensAdapter2 = gVar.b;
                if (cvLensAdapter2 != null) {
                    cvLensAdapter2.setClickEnable(gVar.f20635g);
                }
                if (!gVar.f20635g) {
                    Log.d("CvLensStateContainer", "ignore click due to disabled", new Object[0]);
                    return;
                }
                StringBuilder sbG = Mf.f.g(i10, "onItemSelected: index = ", ", DataRepository.dataItemGlobal().getCurrentMode() = ");
                q qVarF = Z.a.f();
                sbG.append(qVarF.B(qVarF.f21573r));
                LogU.i("CvLensStateContainer", sbG.toString());
                if (gVar.e == i10) {
                    if (C0628t2.f402f.d) {
                        view.sendAccessibilityEvent(32768);
                    }
                } else {
                    com.android.camera.data.data.d dVar = gVar.f20632a.getItems().get(i10);
                    B.impl().ifPresent(new C0911c(gVar, dVar, view, i10));
                    if (gVar.f20636h) {
                        L.impl().ifPresent(new com.android.camera.features.mode.capture.j(27));
                    }
                    InterfaceC1084n.impl().ifPresent(new C1615j(dVar));
                }
            }
        });
        if (v.E()) {
            G4.a.f("intelligent_bokeh", "on", "click", "none");
        }
        G4.a.f("bokeh_adjust_entry", null, "click", "none");
        this.d.setAdapter(cvLensAdapter);
        L.impl().ifPresent(new com.xiaomi.microfilm.dualcam.mode.g(this, 4));
    }

    @Override // d2.h
    public final void l() {
    }

    @Override // d2.h
    public final void provideRotateItem(List<View> list, int i10) {
    }
}

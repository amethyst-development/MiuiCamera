package k2;

import A.C0628t2;
import A.C0644w3;
import A.N2;
import A.O;
import A.S;
import A.b4;
import Ib.i;
import Xb.I;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import cc.C1439d;
import com.android.camera.ModeEditorActivity;
import com.android.camera.R;
import com.android.camera.fragment.mode.more.DragRecycleView;
import com.android.camera.fragment.mode.more.EditDragLayout;
import com.android.camera.log.Log;
import com.android.camera.log.LogC;
import j2.InterfaceC2787a;
import java.util.LinkedHashMap;
import k2.C2830c;

/* JADX INFO: renamed from: k2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2833f {
    public final EditDragLayout b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2830c f23152c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f23153f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f23155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f23156i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f23157j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f23158k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C2835h f23151a = new C2835h();
    public boolean d = false;
    public String e = "edit_mode_invalid_tag";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f23154g = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final a f23159l = new a();

    /* JADX INFO: renamed from: k2.f$a */
    public class a implements Runnable {
        public a() {
        }

        /* JADX WARN: Removed duplicated region for block: B:48:0x00a2  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void run() {
            int i10;
            int i11;
            C2833f c2833f = C2833f.this;
            RecyclerView recyclerView = c2833f.f23153f;
            if (recyclerView == null) {
                return;
            }
            float[] fArrC = C2833f.c(recyclerView, c2833f.f23155h, c2833f.f23156i);
            RecyclerView recyclerView2 = c2833f.f23153f;
            boolean z4 = false;
            int i12 = (int) fArrC[0];
            int i13 = (int) fArrC[1];
            if (c2833f.d) {
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                if (layoutManager.canScrollHorizontally()) {
                    float f10 = i12;
                    byte b = f10 < 150.0f ? (byte) -1 : f10 > ((float) recyclerView2.getWidth()) - 150.0f ? (byte) 1 : (byte) 0;
                    if (b < 0) {
                        i10 = -5;
                    } else if (b > 0) {
                        recyclerView2.getWidth();
                        i10 = 5;
                    } else {
                        i10 = 0;
                    }
                    Log.d("OnItemDragListener", C0644w3.i("calcHorizontalScrollDistance: scrollDistance", i10), new Object[0]);
                } else {
                    i10 = 0;
                }
                if (layoutManager.canScrollVertically()) {
                    int height = recyclerView2.getHeight();
                    float f11 = i13;
                    byte b4 = (f11 >= 200.0f || i13 <= 0) ? (f11 <= ((float) height) - 200.0f || i13 >= height) ? (byte) 0 : (byte) 1 : (byte) -1;
                    if (b4 < 0) {
                        float f12 = (200.0f - f11) / 200.0f;
                        i11 = -((int) ((f12 <= 1.0f ? f12 : 1.0f) * 10));
                    } else if (b4 > 0) {
                        float height2 = ((i13 - recyclerView2.getHeight()) + 200.0f) / 200.0f;
                        i11 = (int) ((height2 <= 1.0f ? height2 : 1.0f) * 10);
                    } else {
                        i11 = 0;
                    }
                    if (i10 != 0 || i11 != 0) {
                        recyclerView2.scrollBy(i10, i11);
                    }
                    LogC.v("ItemDragHelper", "scroll in Y: " + recyclerView2.getScrollY(), new Object[0]);
                    if (i10 != 0 || i11 != 0) {
                        z4 = true;
                    }
                }
            }
            RecyclerView.LayoutManager layoutManager2 = c2833f.b.getCommonModeRecycleView().getLayoutManager();
            if (layoutManager2 != null && c2833f.d && z4) {
                float f13 = c2833f.f23155h;
                float f14 = c2833f.f23156i;
                layoutManager2.canScrollHorizontally();
                layoutManager2.canScrollHorizontally();
                c2833f.d(f13, f14);
                c2833f.f23153f.removeCallbacks(c2833f.f23159l);
                ViewCompat.postOnAnimation(c2833f.f23153f, this);
            }
        }
    }

    public C2833f(@NonNull EditDragLayout editDragLayout) {
        this.b = editDragLayout;
        Context context = editDragLayout.getContext();
        C2830c c2830c = new C2830c();
        c2830c.f23129f = 0;
        c2830c.f23130g = 0;
        c2830c.e = I.b(context);
        this.f23152c = c2830c;
    }

    public static int[] a(@NonNull RecyclerView recyclerView, int i10) {
        int[] iArr = new int[2];
        if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
            iArr[0] = (i10 / gridLayoutManager.getSpanCount()) + 1;
            iArr[1] = (i10 % gridLayoutManager.getSpanCount()) + 1;
        }
        return iArr;
    }

    public static RecyclerView b(View view) {
        if (view == null) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                RecyclerView recyclerViewB = b(viewGroup.getChildAt(i10));
                if (recyclerViewB != null) {
                    return recyclerViewB;
                }
            }
        }
        return null;
    }

    public static float[] c(ViewGroup viewGroup, float f10, float f11) {
        viewGroup.getLocationOnScreen(new int[2]);
        return new float[]{f10 - r1[0], f11 - r1[1]};
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v6, resolved type: androidx.recyclerview.widget.RecyclerView$Adapter */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean d(float f10, float f11) {
        View childAt;
        String str;
        int viewAdapterPosition;
        InterfaceC2787a interfaceC2787a;
        RecyclerView.Adapter adapter;
        EditDragLayout editDragLayout = this.b;
        float[] fArrC = c(editDragLayout, f10, f11);
        float f12 = fArrC[0];
        float f13 = fArrC[1];
        int childCount = editDragLayout.getChildCount();
        int i10 = 0;
        while (true) {
            if (i10 >= childCount) {
                LogC.v("ItemDragHelper", "findRecyclerView: null，不在RV范围内", new Object[0]);
                childAt = null;
                break;
            }
            childAt = editDragLayout.getChildAt(i10);
            float translationX = childAt.getTranslationX();
            float translationY = childAt.getTranslationY();
            if (childAt.getVisibility() == 0 && !(childAt instanceof C2830c.a) && f12 >= childAt.getLeft() + translationX && f12 <= childAt.getRight() + translationX && f13 >= childAt.getTop() + translationY && f13 <= childAt.getBottom() + translationY) {
                break;
            }
            i10++;
        }
        if (childAt == null) {
            return false;
        }
        DragRecycleView dragRecycleView = (DragRecycleView) b(childAt);
        if (dragRecycleView == null) {
            str = "edit_mode_invalid_tag";
        } else {
            try {
                str = (String) dragRecycleView.getTag();
            } catch (Exception e) {
                Log.e("ItemDragHelper", S.h(e, new StringBuilder("getTagByChildView: ")), new Object[0]);
                str = "edit_mode_invalid_tag";
            }
        }
        if (str.equals("edit_mode_invalid_tag") || dragRecycleView == null) {
            return false;
        }
        LogC.v("ItemDragHelper", "moveIfNecessary，touched recycleView pos is ".concat(str), new Object[0]);
        float[] fArrC2 = c(dragRecycleView, f10, f11);
        float f14 = fArrC2[0];
        float f15 = fArrC2[1];
        View viewA = dragRecycleView.a(f14, f15);
        String str2 = this.e;
        int i11 = -1;
        if (viewA == null) {
            viewAdapterPosition = -1;
        } else {
            try {
                viewAdapterPosition = ((RecyclerView.LayoutParams) viewA.getLayoutParams()).getViewAdapterPosition();
            } catch (Exception e2) {
                Log.e("ItemDragHelper", S.h(e2, new StringBuilder("getPositionByChildView: ")), new Object[0]);
                viewAdapterPosition = -1;
            }
        }
        if (viewAdapterPosition != -1 && viewAdapterPosition == this.f23154g && str2.equals(str)) {
            viewAdapterPosition = -1;
        }
        LogC.v("ItemDragHelper", C0644w3.i("moveIfNecessary，getTargetItemPos in RV: ", viewAdapterPosition), new Object[0]);
        if (viewA != null && viewAdapterPosition == -1) {
            return false;
        }
        if (!this.e.equals("edit_mode_invalid_tag") || str.equals("edit_mode_invalid_tag")) {
            String str3 = this.e;
            if (!str3.equals(str) && !str3.equals("edit_mode_invalid_tag") && !str.equals("edit_mode_invalid_tag")) {
                if (dragRecycleView.getAdapter() != null && viewAdapterPosition == -1 && dragRecycleView.getAdapter().getItemCount() == 0) {
                    viewAdapterPosition = 0;
                }
                if (dragRecycleView.getAdapter() != null) {
                    if (viewAdapterPosition == -1 && str.equals("edit_more_mode_tag")) {
                        viewAdapterPosition = dragRecycleView.getAdapter().getItemCount();
                    }
                    if (str.equals("edit_common_mode_tag") && viewAdapterPosition == 0) {
                        viewAdapterPosition++;
                    }
                    i11 = viewAdapterPosition;
                }
                StringBuilder sb2 = new StringBuilder("changeRecycleView: from rv_");
                sb2.append(this.e);
                sb2.append("_item_");
                N2.j(sb2, this.f23154g, " to rv_", str, "_item_");
                sb2.append(i11);
                Log.d("ItemDragHelper", sb2.toString(), new Object[0]);
                C2835h c2835h = this.f23151a;
                RecyclerView recyclerView = this.f23153f;
                int i12 = this.f23154g;
                if (((String) dragRecycleView.getTag()).equals("edit_common_mode_tag") && dragRecycleView.getAdapter().getItemCount() - 2 >= 10) {
                    Log.d("OnItemDragListener", "isItemCanChangeRecycler: false . favorite mode full!", new Object[0]);
                    b4.c(dragRecycleView.getContext(), R.string.fyd, false);
                    i iVar = new i();
                    iVar.f3746a = "key_camera_mode_edit";
                    Ib.g gVar = new Ib.g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c(1, "attr_common_mode_full");
                    iVar.d();
                } else if ((!((String) dragRecycleView.getTag()).equals("edit_common_mode_tag") || ((adapter = dragRecycleView.getAdapter()) != 0 && (i11 == adapter.getItemCount() - 1 || ((InterfaceC2787a) adapter).getItem(i11) != null))) && (interfaceC2787a = (InterfaceC2787a) dragRecycleView.getAdapter()) != null) {
                    interfaceC2787a.d(c2835h.f23162a.f12804p);
                    interfaceC2787a.a(i11, c2835h.f23162a);
                    InterfaceC2787a interfaceC2787a2 = (InterfaceC2787a) recyclerView.getAdapter();
                    if (interfaceC2787a2 != null) {
                        interfaceC2787a2.c(i12);
                        C1439d.f().c();
                        this.e = str;
                        this.f23153f = dragRecycleView;
                        this.f23154g = i11;
                        return true;
                    }
                }
                return true;
            }
        }
        if (viewAdapterPosition == -1) {
            return true;
        }
        int i13 = this.f23154g;
        if (viewA != null && i13 != -1 && viewAdapterPosition != -1 && i13 != viewAdapterPosition) {
            int top = viewA.getTop();
            int left = viewA.getLeft();
            RecyclerView.LayoutManager layoutManager = dragRecycleView.getLayoutManager();
            float f16 = top;
            int height = (int) ((viewA.getHeight() * 0.25f) + f16);
            int height2 = (int) ((viewA.getHeight() * 0.75f) + f16);
            float f17 = left;
            int width = (int) ((viewA.getWidth() * 0.25f) + f17);
            int width2 = (int) ((viewA.getWidth() * 0.75f) + f17);
            if (!layoutManager.canScrollVertically() ? !(!layoutManager.canScrollHorizontally() || (i13 <= viewAdapterPosition ? f14 <= width2 : f14 >= width)) : !(f15 <= height && f15 >= height2)) {
                if (this.e.equals("edit_common_mode_tag")) {
                    if (viewAdapterPosition == 0) {
                        viewAdapterPosition++;
                    }
                    if (viewAdapterPosition == dragRecycleView.getAdapter().getItemCount() - 1) {
                        viewAdapterPosition--;
                    }
                }
                int i14 = this.f23154g;
                boolean zB = i14 == viewAdapterPosition ? false : ((InterfaceC2787a) dragRecycleView.getAdapter()).b(i14, viewAdapterPosition);
                LogC.v("ItemDragHelper", O.b("onItemChanged: ", zB), new Object[0]);
                if (!zB) {
                    return true;
                }
                StringBuilder sb3 = new StringBuilder("ItemChange: lastItemPos : ");
                androidx.concurrent.futures.a.h(sb3, this.f23154g, "  targetItemPos:  ", viewAdapterPosition, " in Rv_");
                sb3.append(viewAdapterPosition);
                Log.d("ItemDragHelper", sb3.toString(), new Object[0]);
                C1439d.f().c();
                this.f23154g = viewAdapterPosition;
                LogC.v("ItemDragHelper", "moveIfNecessary: lastItemPos" + this.f23154g, new Object[0]);
                C0628t2 c0628t2 = C0628t2.f402f;
                if (c0628t2.d) {
                    c0628t2.f404c.interrupt();
                    int[] iArrA = a(dragRecycleView, viewAdapterPosition);
                    viewA.announceForAccessibility(String.format(viewA.getResources().getString(R.string.fy9), Integer.valueOf(iArrA[0]), Integer.valueOf(iArrA[1])));
                }
            }
        }
        return true;
    }

    public final boolean e() {
        return this.b.getContext() instanceof ModeEditorActivity ? Z.a.f().i("pref_more_mode_tab_style", 0) == 1 : Z.a.f().i("pref_more_mode_tab_style", 0) == 1 && !com.android.camera.data.data.h.B0();
    }
}

package c1;

import A.C0594m2;
import V1.C1053d;
import V1.C1055f;
import V1.InterfaceC1052c;
import V3.l1;
import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import b0.C1335z;
import com.android.camera.data.data.v;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera2.compat.theme.custom.mm.top.TopBarUtils;
import com.android.camera2.compat.theme.custom.mm.top.TopConfigItemUtil;
import java.util.ArrayList;
import java.util.List;
import p2.C3132a;
import q2.C3175c;
import r2.g;
import s0.C3290b;
import s0.C3294f;
import s0.C3299k;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: renamed from: c1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1414c implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f11609a;
    public final SparseArray<List<Integer>> b = new SparseArray<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    public n f11610c;

    @Nullable
    public r2.f d;

    @Nullable
    public r2.i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    public p2.i f11611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    public InterfaceC1052c f11612g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f11613h;

    /* JADX INFO: renamed from: c1.c$a */
    public class a implements j {
    }

    public AbstractC1414c(Context context) {
        this.f11609a = context;
    }

    @Override // c1.l
    public ArrayList a() {
        ArrayList arrayList = new ArrayList();
        this.d.getClass();
        g.a menuIndicatorItemBuilder = TopConfigItemUtil.INSTANCE.getMenuIndicatorItemBuilder();
        C0594m2.o(menuIndicatorItemBuilder, menuIndicatorItemBuilder, arrayList);
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    @Override // c1.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1055f c() {
        int i10 = 193;
        if (Z.a.f().T()) {
            l1 l1VarA = l1.a();
            if (l1VarA != null && l1VarA.li()) {
                i10 = 192;
            }
        } else {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.G() && C3299k.b()) {
                if (Z.a.f().O()) {
                    i10 = 203;
                }
            } else if (v.T()) {
            }
        }
        return new C1055f(this.f11612g.u(), this.f11612g.f(), this.f11612g.o(f()), this.f11612g.g(i10));
    }

    @Override // c1.l
    @CallSuper
    public SparseArray<List<Integer>> d() {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        c3593b.getClass();
        if ((C3593b.G() && !C3294f.u()) || C3299k.c()) {
            m(12, 199);
        }
        if (c3593b.O0() && !C3594c.c()) {
            m(9, 198);
        }
        m(10, 4092);
        m(6, 65529);
        if (c3593b.e.p3()) {
            m(10, 248);
        } else if (this.f11610c.f11625i) {
            m(8, 4086);
        }
        m(10, 268435442);
        return this.b;
    }

    @Override // c1.l
    @JacocoForceIgnore
    public ArrayList e() {
        return new ArrayList();
    }

    @Override // c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public j f() {
        if (this.f11613h == null) {
            this.f11613h = new a();
        }
        return this.f11613h;
    }

    @Override // c1.l
    public ArrayList<Integer> h() {
        return new ArrayList<>();
    }

    @Override // c1.l
    public List<C3132a> i() {
        return null;
    }

    @Override // c1.l
    public C3175c j() {
        return null;
    }

    @Override // c1.l
    @JacocoIgnore(ignore = false, key = "isSupportSplitInner", type = 0)
    public ArrayList k() {
        ArrayList arrayList = new ArrayList();
        if (!Z.a.f().O()) {
            return arrayList;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3594c.c() && f().d()) {
            if (C3290b.L()) {
                this.d.getClass();
                g.a flipSwitchItemBuilder = TopBarUtils.getFlipSwitchItemBuilder();
                flipSwitchItemBuilder.getClass();
                androidx.constraintlayout.core.a.h(flipSwitchItemBuilder, arrayList);
            }
            if (!this.f11610c.e && f().c() && ((C1335z) Z.a.a().v(C1335z.class)).g()) {
                arrayList.add(this.d.a());
            }
            return arrayList;
        }
        if (C3290b.P()) {
            this.d.getClass();
            g.a switchGalleryPreviewItemBuilder = TopBarUtils.getSwitchGalleryPreviewItemBuilder();
            switchGalleryPreviewItemBuilder.getClass();
            androidx.constraintlayout.core.a.h(switchGalleryPreviewItemBuilder, arrayList);
        } else if (!C3290b.U()) {
            j jVarF = f();
            if ((C3290b.M() || C3290b.O()) && jVarF.e()) {
                arrayList.add(this.d.b());
            }
            if (!this.f11610c.e && jVarF.c() && ((C1335z) Z.a.a().v(C1335z.class)).g()) {
                arrayList.add(this.d.a());
            }
        }
        return arrayList;
    }

    @Override // c1.l
    public final void l(n nVar) {
        this.f11610c = nVar;
        this.d = nVar.f11620a;
        this.e = nVar.b;
        this.f11611f = nVar.f11621c;
        this.f11612g = n(nVar.d);
    }

    public final void m(int i10, int... iArr) {
        SparseArray<List<Integer>> sparseArray = this.b;
        List<Integer> arrayList = sparseArray.get(i10);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            sparseArray.put(i10, arrayList);
        }
        for (int i11 : iArr) {
            arrayList.add(Integer.valueOf(i11));
        }
    }

    public InterfaceC1052c n(C1053d c1053d) {
        return c1053d;
    }
}

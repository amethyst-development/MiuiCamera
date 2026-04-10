package com.xiaomi.mimoji.common.fragment.bottomlist;

import A.C0644w3;
import A.D1;
import A.DialogInterfaceOnDismissListenerC0601o;
import A.E2;
import A.N;
import A.O;
import A.O1;
import A.RunnableC0556f;
import A.RunnableC0567h0;
import A.RunnableC0616r0;
import A.S;
import A.X;
import A.Z;
import A.b4;
import A3.B2;
import A3.C0680f;
import A3.C0727t;
import A3.C2;
import Ib.g;
import Ib.i;
import K2.j;
import N0.f;
import S3.g;
import T.a;
import Tc.l;
import Tc.s;
import Tc.s.a;
import Tc.t;
import Tc.v;
import V3.B;
import V3.InterfaceC1065d0;
import V3.c1;
import V3.r;
import Xb.I;
import Xb.p;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bd.C1369a;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.features.mode.capture.A;
import com.android.camera.fragment.BasePanelFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.mimoji.MimojiAvatarAdapterMM;
import com.android.camera2.compat.theme.custom.mm.mimoji.MimojiBgAdapterMM;
import com.android.camera2.compat.theme.custom.mm.mimoji.MimojiFilterAdapterMM;
import com.android.camera2.compat.theme.custom.mm.mimoji.MimojiTimbreAdapterMM;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.bean.MimojiBgItem;
import com.xiaomi.mimoji.common.bean.MimojiFilterItem;
import com.xiaomi.mimoji.common.bean.MimojiItem;
import com.xiaomi.mimoji.common.bean.MimojiTimbreItem;
import com.xiaomi.mimoji.common.widget.baseview.BaseLinearLayoutManager;
import f0.C2309k;
import hd.C2699a;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jd.C2817b;
import jd.C2818c;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.ProgressDialog;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentMimojiBottomList extends BasePanelFragment implements Yc.a, View.OnClickListener {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public ProgressDialog f19370V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public AlertDialog f19371W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public AlertDialog f19372Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f19373Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f19374a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public String f19375a0;
    public RelativeLayout b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public e f19376b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public RelativeLayout f19377c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Uc.d f19378c0;
    public LinearLayout d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public v f19379d0;
    public BaseLinearLayoutManager e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f19380e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public RecyclerView f19381f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f19383g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2699a f19384h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MimojiAvatarAdapterMM f19385i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MimojiFilterAdapterMM f19386j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public MimojiBgAdapterMM f19387k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MimojiTimbreAdapterMM f19388l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public AvatarItem f19390n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public s f19391o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f19392p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f19393q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f19394r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f19395s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f19396t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f19397u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AlertDialog f19398w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public l f19399x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public VMResource f19400y;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<AvatarItem> f19389m = new ArrayList();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f19382f0 = -1;

    public class a extends RecyclerView.OnScrollListener {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            FragmentMimojiBottomList.this.f19391o.a(-2, -2);
        }
    }

    public static class b {
    }

    public class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f19402a;

        public c() {
        }
    }

    public class d {
        public d() {
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMimoji2", type = 0)
    public class e extends Handler {
        public e(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        @SuppressLint({"NotifyDataSetChanged"})
        public final void handleMessage(@NonNull Message message) {
            Yc.b bVarA;
            super.handleMessage(message);
            if (message.what != 65520 || (bVarA = Yc.b.a()) == null) {
                return;
            }
            Object obj = message.obj;
            if (obj == null) {
                bVarA.B5(null);
                throw null;
            }
            FragmentMimojiBottomList fragmentMimojiBottomList = FragmentMimojiBottomList.this;
            boolean z4 = fragmentMimojiBottomList.f19395s;
            bVarA.h4((AvatarItem) obj);
            if (fragmentMimojiBottomList.f19395s) {
                fragmentMimojiBottomList.f19381f.post(new D1(this, 6));
            }
        }
    }

    @JacocoIgnore(ignore = false, key = "isSupportMimoji", type = 0)
    public static void Bi(int i10) {
        if (i10 != 0) {
            boolean z4 = ((v) Z.a.d().a(v.class)).e == 100;
            i iVar = new i();
            iVar.f3746a = "key_common";
            g gVar = new g();
            gVar.f3742a = new LinkedHashMap();
            gVar.b = new LinkedHashMap();
            gVar.e = new LinkedHashMap();
            iVar.b = gVar;
            iVar.c(z4 ? "mimoji_person" : "mimoji_cartoon", "attr_mimoji_type");
            iVar.c(Integer.valueOf(z4 ? i10 - 2 : i10 - 1), "attr_mimoji_emoji_history_count");
            iVar.c("key_mimoji_tab", "attr_feature_name");
            iVar.d();
        }
    }

    public static /* synthetic */ void Cf(FragmentMimojiBottomList fragmentMimojiBottomList, MimojiFilterAdapterMM mimojiFilterAdapterMM, int i10) {
        LogU.i(fragmentMimojiBottomList.TAG, "onMimojiChangeFilter position=" + i10);
        Yc.b.impl().ifPresent(new f(fragmentMimojiBottomList, i10, 1));
        mimojiFilterAdapterMM.setSelectState(i10);
        mimojiFilterAdapterMM.scrollIfNeed(i10);
    }

    public static void Eg(FragmentMimojiBottomList fragmentMimojiBottomList) {
        fragmentMimojiBottomList.getClass();
        Yc.b bVarA = Yc.b.a();
        bVarA.A5(fragmentMimojiBottomList.f19390n, fragmentMimojiBottomList.f19394r);
        int i10 = fragmentMimojiBottomList.f19394r;
        fragmentMimojiBottomList.f19391o.a(-2, -2);
        fragmentMimojiBottomList.f19394r = 0;
        fragmentMimojiBottomList.f19385i.setLastSelectPosition(0);
        bVarA.h4(fragmentMimojiBottomList.f19385i.getItemAt(0));
        c1.impl().ifPresent(new Uc.b(0));
        fragmentMimojiBottomList.f19379d0.i(fragmentMimojiBottomList.f19385i.getItemAt(0), 1);
        fragmentMimojiBottomList.f19379d0.i(null, 2);
        fragmentMimojiBottomList.vi();
        fragmentMimojiBottomList.f19385i.notifyItemRemoved(i10);
        LogU.i(fragmentMimojiBottomList.TAG, "delete onClick positive");
        fragmentMimojiBottomList.Ai("mimoji_click_delete");
        Bi(fragmentMimojiBottomList.f19389m.size());
    }

    public static void Fh(FragmentMimojiBottomList fragmentMimojiBottomList, int i10) {
        String str = fragmentMimojiBottomList.TAG;
        StringBuilder sbG = Mf.f.g(i10, "onMimojiChangeBg position=", ", text=");
        sbG.append(Global.getApplication().getString(((MimojiBgItem) fragmentMimojiBottomList.f19387k.mList.get(i10)).b));
        LogU.i(str, sbG.toString());
        Yc.b bVarA = Yc.b.a();
        if (bVarA != null) {
            bVarA.B5((MimojiBgItem) fragmentMimojiBottomList.f19387k.mList.get(i10));
        }
        fragmentMimojiBottomList.f19387k.setSelectState(i10);
        fragmentMimojiBottomList.f19387k.scrollIfNeed(i10);
    }

    public static void Yf(FragmentMimojiBottomList fragmentMimojiBottomList) {
        MimojiTimbreAdapterMM mimojiTimbreAdapterMM;
        int i10 = fragmentMimojiBottomList.f19379d0.f8605f;
        if (i10 != 1 || fragmentMimojiBottomList.f19385i == null) {
            if (i10 == 3 && (mimojiTimbreAdapterMM = fragmentMimojiBottomList.f19388l) != null) {
                mimojiTimbreAdapterMM.hideProgress();
            }
            if (fragmentMimojiBottomList.f19381f.getAdapter() != null) {
                fragmentMimojiBottomList.f19381f.getAdapter().notifyDataSetChanged();
                return;
            }
            return;
        }
        fragmentMimojiBottomList.vi();
        fragmentMimojiBottomList.f19391o.a(-2, -2);
        Log.d(fragmentMimojiBottomList.TAG, "refreshMimojiList AVATAR", new Object[0]);
        fragmentMimojiBottomList.f19394r = 0;
        AvatarItem avatarItem = (AvatarItem) fragmentMimojiBottomList.f19379d0.a(1);
        String str = avatarItem == null ? "close_state" : avatarItem.f19358j;
        List<AvatarItem> items = fragmentMimojiBottomList.f19385i.getItems();
        fragmentMimojiBottomList.f19389m = items;
        if (items != null && !items.isEmpty()) {
            int i11 = 1;
            while (true) {
                if (i11 >= fragmentMimojiBottomList.f19389m.size()) {
                    break;
                }
                if (TextUtils.equals(fragmentMimojiBottomList.f19389m.get(i11).f19358j, str)) {
                    fragmentMimojiBottomList.f19394r = i11;
                    break;
                }
                i11++;
            }
        }
        int i12 = fragmentMimojiBottomList.f19379d0.e;
        fragmentMimojiBottomList.f19385i.setLastSelectPosition(-1);
        fragmentMimojiBottomList.f19385i.setSelectState(fragmentMimojiBottomList.f19394r);
    }

    public static void ah(FragmentMimojiBottomList fragmentMimojiBottomList) {
        ProgressDialog progressDialog;
        LogU.i(fragmentMimojiBottomList.TAG, "cancle download onClick negative");
        if (!fragmentMimojiBottomList.f19379d0.f8611l || (progressDialog = fragmentMimojiBottomList.f19370V) == null) {
            return;
        }
        progressDialog.show();
    }

    public static /* synthetic */ void mi(FragmentMimojiBottomList fragmentMimojiBottomList) {
        LogU.i(fragmentMimojiBottomList.TAG, "cancle download onClick positive");
        fragmentMimojiBottomList.f19370V = null;
        fragmentMimojiBottomList.f19399x.a();
    }

    public static void ri(FragmentMimojiBottomList fragmentMimojiBottomList, AvatarItem avatarItem, int i10, View view) {
        fragmentMimojiBottomList.getClass();
        Yc.b bVarA = Yc.b.a();
        if (avatarItem == null || avatarItem.getCurrentState() == 2 || bVarA == null || !fragmentMimojiBottomList.f19373Z) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - fragmentMimojiBottomList.f19397u < 150) {
            return;
        }
        fragmentMimojiBottomList.f19397u = jCurrentTimeMillis;
        int i11 = fragmentMimojiBottomList.f19394r;
        fragmentMimojiBottomList.f19395s = i11 == i10 && fragmentMimojiBottomList.f19379d0.e == 101;
        List<AvatarItem> list = fragmentMimojiBottomList.f19389m;
        if (list != null && fragmentMimojiBottomList.f19379d0.e == 101 && i11 >= 0 && i11 < list.size()) {
            fragmentMimojiBottomList.f19389m.get(fragmentMimojiBottomList.f19394r);
        }
        fragmentMimojiBottomList.f19394r = i10;
        if ("add_state".equals(avatarItem.f19358j)) {
            fragmentMimojiBottomList.wi(avatarItem);
            return;
        }
        fragmentMimojiBottomList.f19391o.a(-2, -2);
        String str = avatarItem.f19358j;
        MimojiItem mimojiItemA = fragmentMimojiBottomList.f19379d0.a(1);
        String str2 = mimojiItemA == null ? "close_state" : ((AvatarItem) mimojiItemA).f19358j;
        Log.i(fragmentMimojiBottomList.TAG, N.g("click currentState: ", str, " lastState: ", str2), new Object[0]);
        if (avatarItem.getCurrentState() != 7) {
            if (avatarItem.getCurrentState() == 0) {
                if (!Eh.a.d()) {
                    Log.d(fragmentMimojiBottomList.TAG, "check network", new Object[0]);
                    b4.c(fragmentMimojiBottomList.f19374a, R.string.fhb, false);
                    return;
                }
                fragmentMimojiBottomList.Ci(avatarItem, i10);
                if (mimojiItemA == null) {
                    avatarItem.f19362n = true;
                }
                fragmentMimojiBottomList.f19379d0.i(avatarItem, 1);
                l lVar = fragmentMimojiBottomList.f19399x;
                if (lVar.e == null) {
                    lVar.e = (VMResource) Z.a.d().a(VMResource.class);
                }
                if (lVar.b.get() == null) {
                    return;
                }
                int i12 = 0;
                l.f8549o.add(Observable.create(new Lc.b(2, lVar, avatarItem)).sample(120L, TimeUnit.MILLISECONDS).map(new Tc.e(lVar, i12)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Tc.f(lVar, i12), new Tc.g()));
                return;
            }
            return;
        }
        Log.i(fragmentMimojiBottomList.TAG, j.g(i10, "onItemSelected position=", " name="), new Object[0]);
        if (!fragmentMimojiBottomList.f19385i.scrollIfNeed(i10) && str.equals(str2) && !str2.equals("add_state") && !str2.equals("close_state") && avatarItem.e()) {
            fragmentMimojiBottomList.f19390n = avatarItem;
            int width = view.getWidth();
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int i13 = iArr[0];
            int height = fragmentMimojiBottomList.b.getHeight();
            int dimensionPixelSize = fragmentMimojiBottomList.f19374a.getResources().getDimensionPixelSize(R.dimen.cd1);
            float f10 = dimensionPixelSize;
            int i14 = width / 2;
            float dimensionPixelSize2 = f10 / ((1.0f * f10) / fragmentMimojiBottomList.f19374a.getResources().getDimensionPixelSize(R.dimen.cff));
            int i15 = (int) ((i13 + i14) - dimensionPixelSize2);
            if (fragmentMimojiBottomList.f19396t) {
                i15 = (int) ((i14 - dimensionPixelSize2) + ((fragmentMimojiBottomList.f19392p - i13) - width));
            }
            int i16 = height - (dimensionPixelSize / 2);
            Log.i(fragmentMimojiBottomList.TAG, C0644w3.i("coordinateY:", i16), new Object[0]);
            s sVar = fragmentMimojiBottomList.f19391o;
            if (sVar != null) {
                int degree = fragmentMimojiBottomList.getDegree();
                s.a aVar = sVar.f8577i;
                float f11 = degree;
                aVar.f8582g.setRotation(f11);
                aVar.f8583h.setRotation(f11);
                aVar.f8584i.setRotation(f11);
                fragmentMimojiBottomList.f19391o.a(i15, i16);
            }
        }
        if (bVarA.h4(avatarItem)) {
            fragmentMimojiBottomList.Ci(avatarItem, i10);
        }
    }

    public static void yh(FragmentMimojiBottomList fragmentMimojiBottomList, int i10) {
        fragmentMimojiBottomList.getClass();
        Yc.g gVarA = Yc.g.a();
        if (gVarA == null || !gVarA.Se()) {
            MimojiTimbreItem mimojiTimbreItem = (MimojiTimbreItem) fragmentMimojiBottomList.f19388l.mList.get(i10);
            String str = fragmentMimojiBottomList.TAG;
            StringBuilder sbG = Mf.f.g(i10, "onMimojiChangeTimbre position=", ", text=");
            sbG.append(Global.getApplication().getString(mimojiTimbreItem.f19369c));
            LogU.i(str, sbG.toString());
            if (fragmentMimojiBottomList.f19388l.setSelectState(i10)) {
                if (Yc.b.a() != null) {
                    if (i10 == 0 || mimojiTimbreItem.f19368a <= 0) {
                        fragmentMimojiBottomList.f19379d0.i(null, 3);
                    } else {
                        fragmentMimojiBottomList.f19379d0.i(mimojiTimbreItem, 3);
                    }
                    int i11 = fragmentMimojiBottomList.f19379d0.f8606g;
                    int i12 = mimojiTimbreItem.f19369c;
                    if (i11 != 4) {
                        c1 c1VarA = c1.a();
                        if (c1VarA != null) {
                            c1VarA.alertTopTip(true, i12, 1000);
                        }
                    } else {
                        Yc.d dVarA = Yc.d.a();
                        if (dVarA != null) {
                            dVarA.Fe(0, i12, 1000L);
                        }
                        Yc.g gVarA2 = Yc.g.a();
                        if (gVarA2 != null) {
                            gVarA2.O6();
                        }
                    }
                    i iVar = new i();
                    iVar.f3746a = "key_mimoji_click";
                    g gVar = new g();
                    gVar.f3742a = new LinkedHashMap();
                    gVar.b = new LinkedHashMap();
                    gVar.e = new LinkedHashMap();
                    iVar.b = gVar;
                    iVar.c("mimoji_change_timbre", "attr_operate_state");
                    iVar.d();
                    Log.d(fragmentMimojiBottomList.TAG, "mimoji void onMimojiChangeTimbre[timbreItem]" + mimojiTimbreItem, new Object[0]);
                }
                MimojiTimbreAdapterMM mimojiTimbreAdapterMM = fragmentMimojiBottomList.f19388l;
                if (fragmentMimojiBottomList.f19381f == null || fragmentMimojiBottomList.e == null || mimojiTimbreAdapterMM == null || mimojiTimbreAdapterMM.getItemCount() == 0) {
                    return;
                }
                try {
                    int iFindFirstVisibleItemPosition = fragmentMimojiBottomList.e.findFirstVisibleItemPosition();
                    int iFindFirstCompletelyVisibleItemPosition = fragmentMimojiBottomList.e.findFirstCompletelyVisibleItemPosition();
                    int itemCount = mimojiTimbreAdapterMM.getItemCount();
                    int iMax = (i10 == iFindFirstVisibleItemPosition || i10 == iFindFirstCompletelyVisibleItemPosition || i10 == iFindFirstCompletelyVisibleItemPosition + (-2)) ? Math.max(0, i10 - 1) : (i10 == fragmentMimojiBottomList.e.findLastVisibleItemPosition() || i10 == fragmentMimojiBottomList.e.findLastCompletelyVisibleItemPosition()) ? Math.min(i10 + 1, itemCount - 1) : i10;
                    if (iMax == i10 && iMax != 0 && iMax != itemCount - 1) {
                        return;
                    }
                    fragmentMimojiBottomList.f19381f.scrollToPosition(iMax);
                } catch (Exception unused) {
                    Log.d(fragmentMimojiBottomList.TAG, "mimoji boolean autoMove[position, adapter]", new Object[0]);
                }
            }
        }
    }

    public static void zh(FragmentMimojiBottomList fragmentMimojiBottomList) {
        Log.d(fragmentMimojiBottomList.TAG, "dissmiss :mCancelDialog ", new Object[0]);
        fragmentMimojiBottomList.f19372Y = null;
        if (fragmentMimojiBottomList.f19379d0.f8611l) {
            fragmentMimojiBottomList.yi(4);
        }
    }

    public final void Ai(String str) {
        AvatarItem avatarItem = (AvatarItem) this.f19379d0.a(1);
        String str2 = avatarItem != null ? avatarItem.f19358j : null;
        i iVar = new i();
        iVar.f3746a = "key_mimoji_click";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.a(new C1369a(str, "edit", "custom", str2));
        iVar.d();
    }

    public final void Ci(AvatarItem avatarItem, int i10) {
        avatarItem.f19354f = i10;
        if (this.f19385i.getLastSelectPosition() == i10 && this.f19380e0 == this.f19379d0.e) {
            return;
        }
        this.f19380e0 = this.f19379d0.e;
        this.f19385i.setSelectState(i10);
        this.f19385i.setLastSelectPosition(i10);
    }

    @Override // Yc.a
    public final int G5() {
        v vVar = this.f19379d0;
        if (vVar.d) {
            return -1;
        }
        if (this.f19373Z && vVar.f8603a) {
            O.b.e(this.f19381f);
        }
        if (this.f19381f != null && getActivity() != null && !this.f19379d0.d) {
            getActivity().runOnUiThread(new RunnableC0616r0(this, 9));
        }
        xi();
        Completable.create(new O.a(this.f19381f)).subscribe();
        return 0;
    }

    @Override // Yc.a
    public final int Md() {
        if (this.f19381f == null || getActivity() == null) {
            return -1;
        }
        getActivity().runOnUiThread(new RunnableC0556f(this, 9));
        return 0;
    }

    @Override // Yc.a
    public final void Z0() {
        v vVar = (v) Z.a.d().a(v.class);
        C2699a c2699a = this.f19384h;
        if (c2699a != null) {
            c2699a.m(vVar.e, this.f19389m);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final T.a constructConfigItem() {
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = false;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.d = 10;
        return c0102a.a();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        if (getContainerType() != 7) {
            return super.getBottomMenuInfo();
        }
        return 234;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 65520;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1074i
    public final int getHeight() {
        return Global.getApplication().getResources().getDimensionPixelSize(R.dimen.dhr) + X.f(R.dimen.dds);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ec_;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "MIMOJI_FragmentMimojiBottomList";
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        ArrayList arrayListA;
        int i10;
        MimojiFilterItem mimojiFilterItem;
        int i11 = 5;
        super.initView(view);
        this.f19392p = getResources().getDisplayMetrics().widthPixels;
        Context context = getContext();
        this.f19374a = context;
        this.f19396t = I.b(context);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.mimoji_list);
        this.f19381f = recyclerView;
        int i12 = 0;
        recyclerView.setFocusable(false);
        this.b = (RelativeLayout) view.findViewById(R.id.ll_bubble_pop_occupation);
        this.f19383g = view.findViewById(R.id.rv_parent);
        this.f19377c = (RelativeLayout) view.findViewById(R.id.rl_bubble_pop_parent);
        this.d = (LinearLayout) view.findViewById(R.id.ll_updating);
        Context context2 = getContext();
        ViewGroup.LayoutParams layoutParams = this.f19381f.getLayoutParams();
        layoutParams.height = context2.getResources().getDimensionPixelSize(R.dimen.dds);
        this.f19381f.setLayoutParams(layoutParams);
        this.f19393q = this.f19374a.getResources().getDimensionPixelSize(R.dimen.ddd);
        Context context3 = getContext();
        RelativeLayout relativeLayout = this.f19377c;
        int i13 = this.f19392p;
        s sVar = new s();
        sVar.f8574f = false;
        sVar.f8575g = false;
        sVar.f8576h = context3;
        sVar.f8578j = I.b(context3);
        sVar.e = i13;
        sVar.f8577i = sVar.new a(context3, this, relativeLayout);
        this.f19391o = sVar;
        this.f19381f.addItemDecoration(new BaseImageTextAdapter.ImageTextItemPadding(getContext()));
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setChangeDuration(150L);
        defaultItemAnimator.setMoveDuration(150L);
        defaultItemAnimator.setAddDuration(150L);
        this.f19381f.setItemAnimator(defaultItemAnimator);
        this.f19381f.addOnScrollListener(new a());
        this.f19394r = -1;
        this.f19379d0 = (v) Z.a.d().a(v.class);
        if (this.f19384h == null) {
            CompositeDisposable compositeDisposable = l.f8549o;
            l lVar = l.b.f8562a;
            this.f19399x = lVar;
            Context contextRequireContext = requireContext();
            lVar.getClass();
            lVar.f8551c = contextRequireContext.getApplicationContext();
            lVar.b = new WeakReference<>(contextRequireContext);
            l lVar2 = this.f19399x;
            lVar2.f8552f = new d();
            lVar2.f8553g = new c();
            lVar2.f8554h = new b();
            if (C3593b.C0436b.f29857a.E0()) {
                this.f19384h = new C2699a(this.f19399x);
            }
            this.f19384h.registerProtocol();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f19377c.getLayoutParams();
        r5.c.b(view);
        this.f19377c.setLayoutParams(marginLayoutParams);
        int i14 = this.f19379d0.f8605f;
        if (i14 == 0) {
            Log.d(this.TAG, "init MimojiPanelState close", new Object[0]);
            return;
        }
        if (i14 == 1) {
            this.f19394r = 0;
            Uc.d dVar = this.f19378c0;
            if (dVar == null || !dVar.isAlive()) {
                Uc.d dVar2 = new Uc.d("mimojilist");
                this.f19378c0 = dVar2;
                dVar2.start();
            }
            if (this.f19376b0 == null) {
                this.f19376b0 = new e(this.f19378c0.getLooper());
            }
            MimojiAvatarAdapterMM mimojiAvatarAdapterMM = new MimojiAvatarAdapterMM(getContext(), null);
            this.f19385i = mimojiAvatarAdapterMM;
            mimojiAvatarAdapterMM.setOnItemSelectListener(new Uc.e(this));
            boolean z4 = C3593b.f29847h;
            s5(C3593b.C0436b.f29857a.E0() ? this.f19379d0.d : false);
            vi();
            BaseLinearLayoutManager baseLinearLayoutManager = new BaseLinearLayoutManager(getContext());
            this.e = baseLinearLayoutManager;
            baseLinearLayoutManager.setOrientation(0);
            this.f19381f.setLayoutManager(this.e);
            this.f19381f.setAdapter(this.f19385i);
            AvatarItem avatarItem = (AvatarItem) this.f19379d0.a(1);
            String str = avatarItem == null ? "close_state" : avatarItem.f19358j;
            int i15 = 1;
            while (true) {
                if (i15 >= this.f19389m.size()) {
                    break;
                }
                if (TextUtils.equals(this.f19389m.get(i15).f19358j, str)) {
                    this.f19394r = i15;
                    break;
                }
                i15++;
            }
            int i16 = this.f19379d0.e;
            this.f19385i.setLastSelectPosition(this.f19394r);
            this.f19385i.setRotation(getDegree());
            this.f19385i.notifyDataSetChanged();
            this.f19385i.setRotation(0);
            return;
        }
        int i17 = -3;
        if (i14 == 2) {
            ArrayList arrayList = new ArrayList();
            MimojiBgItem mimojiBgItem = (MimojiBgItem) this.f19379d0.a(2);
            C2699a c2699a = this.f19384h;
            c2699a.getClass();
            arrayList.clear();
            String componentValue = ((C2309k) Z.a.i().v(C2309k.class)).getComponentValue(184);
            ArrayList arrayList2 = new ArrayList(Arrays.asList(c2699a.b));
            ArrayList arrayList3 = new ArrayList(Arrays.asList(c2699a.f22424f));
            if (TtmlNode.TAG_BODY.equals(componentValue)) {
                od.a.b.getClass();
                arrayListA = od.a.a("demo/body_drive_background.json");
                arrayList2.addAll(0, Arrays.asList(c2699a.f22422a));
                arrayList3.addAll(0, Arrays.asList(c2699a.e));
            } else {
                od.a.b.getClass();
                arrayListA = od.a.a("demo/head_drive_background.json");
            }
            boolean z7 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C3593b.i1()) {
                od.a.b.getClass();
                ArrayList arrayListA2 = od.a.a("demo/customize_ww_background.json");
                arrayListA.remove(0);
                arrayListA.addAll(0, arrayListA2);
                arrayList2.addAll(0, Arrays.asList(c2699a.f22423c));
                arrayList3.addAll(0, Arrays.asList(c2699a.f22425g));
            }
            boolean z10 = mimojiBgItem == null;
            MimojiBgItem mimojiBgItem2 = new MimojiBgItem();
            mimojiBgItem2.f19364c = z10;
            mimojiBgItem2.b = R.string.fow;
            arrayList.add(mimojiBgItem2);
            int i18 = 1;
            while (i18 < arrayListA.size()) {
                String str2 = ((C2817b) arrayListA.get(i18)).f23071a;
                int i19 = i18 - 1;
                int iIntValue = ((Integer) arrayList2.get(i19)).intValue();
                int iIntValue2 = ((Integer) arrayList3.get(i19)).intValue();
                MimojiBgItem mimojiBgItem3 = new MimojiBgItem();
                mimojiBgItem3.e = str2;
                mimojiBgItem3.f19363a = iIntValue;
                mimojiBgItem3.b = iIntValue2;
                mimojiBgItem3.d = i18;
                C3593b.C0436b.f29857a.getClass();
                boolean z11 = !C3593b.i1() ? i18 > 6 : i18 <= 7 || i18 > 13;
                if (TtmlNode.TAG_BODY.equals(componentValue) && z11) {
                    mimojiBgItem3.f19365f = TtmlNode.TAG_BODY;
                }
                if (mimojiBgItem != null && mimojiBgItem3.e.equals(mimojiBgItem.e)) {
                    mimojiBgItem3.f19364c = true;
                    i17 = i18;
                }
                arrayList.add(mimojiBgItem3);
                i18++;
            }
            this.f19394r = i17;
            if (i17 < 0) {
                this.f19394r = 0;
            }
            MimojiBgAdapterMM mimojiBgAdapterMM = new MimojiBgAdapterMM(getContext(), arrayList);
            this.f19387k = mimojiBgAdapterMM;
            mimojiBgAdapterMM.setRotation(0);
            this.f19387k.setOnItemSelectListener(new Fc.b(this, 3));
            BaseLinearLayoutManager baseLinearLayoutManager2 = new BaseLinearLayoutManager(getContext());
            this.e = baseLinearLayoutManager2;
            baseLinearLayoutManager2.setOrientation(0);
            this.f19381f.setLayoutManager(this.e);
            this.f19381f.setAdapter(this.f19387k);
            this.f19387k.setSelectState(this.f19394r);
            return;
        }
        if (i14 == 3) {
            ArrayList arrayList4 = new ArrayList();
            MimojiTimbreItem mimojiTimbreItem = (MimojiTimbreItem) this.f19379d0.a(3);
            C2699a c2699a2 = this.f19384h;
            c2699a2.getClass();
            arrayList4.clear();
            int[] iArr = c2699a2.f22426h;
            if (iArr.length != 5) {
                Log.e("MIMOJI_MimojiFu2BottomListDataImpl", "mimoji timbre resource size error", new Object[0]);
                i10 = -2;
            } else {
                boolean z12 = mimojiTimbreItem == null;
                MimojiTimbreItem mimojiTimbreItem2 = new MimojiTimbreItem();
                mimojiTimbreItem2.d = z12;
                mimojiTimbreItem2.f19369c = R.string.gpf;
                arrayList4.add(mimojiTimbreItem2);
                for (int i20 = 0; i20 < iArr.length; i20++) {
                    int i21 = MimojiTimbreItem.e[i20];
                    int i22 = iArr[i20];
                    int i23 = c2699a2.f22427i[i20];
                    MimojiTimbreItem mimojiTimbreItem3 = new MimojiTimbreItem();
                    mimojiTimbreItem3.f19368a = i21;
                    mimojiTimbreItem3.b = i22;
                    mimojiTimbreItem3.f19369c = i23;
                    if (mimojiTimbreItem != null && mimojiTimbreItem.f19368a == i21) {
                        mimojiTimbreItem3.d = true;
                        i17 = i20 + 1;
                    }
                    arrayList4.add(mimojiTimbreItem3);
                }
                i10 = i17;
            }
            this.f19394r = i10;
            if (i10 < 0) {
                this.f19394r = 0;
            }
            MimojiTimbreAdapterMM mimojiTimbreAdapterMM = new MimojiTimbreAdapterMM(this.f19374a, arrayList4, this.f19394r);
            this.f19388l = mimojiTimbreAdapterMM;
            mimojiTimbreAdapterMM.setRotation(0);
            this.f19388l.setOnItemSelectListener(new H1.d(this, i11));
            BaseLinearLayoutManager baseLinearLayoutManager3 = new BaseLinearLayoutManager(getContext());
            this.e = baseLinearLayoutManager3;
            baseLinearLayoutManager3.setOrientation(0);
            this.f19381f.setLayoutManager(this.e);
            this.f19381f.setAdapter(this.f19388l);
            this.f19388l.setSelectState(this.f19394r);
            this.f19388l.hideProgress();
            return;
        }
        if (i14 != 4) {
            return;
        }
        boolean z13 = C3593b.f29847h;
        s5(C3593b.C0436b.f29857a.E0() ? this.f19379d0.d : false);
        ArrayList arrayList5 = new ArrayList();
        MimojiFilterItem mimojiFilterItem2 = (MimojiFilterItem) this.f19379d0.a(4);
        C2699a c2699a3 = this.f19384h;
        c2699a3.getClass();
        arrayList5.clear();
        int i24 = 0;
        for (int i25 = 0; i25 < 10; i25++) {
            int[] iArr2 = C2818c.b;
            if (i25 == 0) {
                mimojiFilterItem = new MimojiFilterItem();
                mimojiFilterItem.f19366a = iArr2[i25];
                mimojiFilterItem.d = mimojiFilterItem2 == null;
            } else {
                int i26 = iArr2[i25];
                int i27 = C2818c.f23072a[i25];
                int i28 = c2699a3.d[i25 - 1];
                mimojiFilterItem = new MimojiFilterItem();
                mimojiFilterItem.f19366a = i26;
                mimojiFilterItem.f19367c = i27;
                mimojiFilterItem.b = i28;
            }
            arrayList5.add(mimojiFilterItem);
            if (mimojiFilterItem2 != null && mimojiFilterItem2.f19366a == mimojiFilterItem.f19366a && i25 != 0) {
                mimojiFilterItem.d = true;
                i24 = i25;
            }
        }
        this.f19394r = i24;
        if (i24 < 0) {
            this.f19394r = 0;
        }
        MimojiFilterAdapterMM mimojiFilterAdapterMM = new MimojiFilterAdapterMM(getContext(), arrayList5);
        this.f19386j = mimojiFilterAdapterMM;
        mimojiFilterAdapterMM.setRotation(0);
        MimojiFilterAdapterMM mimojiFilterAdapterMM2 = this.f19386j;
        mimojiFilterAdapterMM2.setOnItemSelectListener(new Uc.a(i12, this, mimojiFilterAdapterMM2));
        BaseLinearLayoutManager baseLinearLayoutManager4 = new BaseLinearLayoutManager(getContext());
        this.e = baseLinearLayoutManager4;
        baseLinearLayoutManager4.setOrientation(0);
        this.f19381f.setLayoutManager(this.e);
        this.f19381f.setAdapter(this.f19386j);
        this.f19386j.setSelectState(this.f19394r);
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final boolean needsAnimation() {
        if (getContainerType() != 7) {
            return false;
        }
        return super.needsAnimation();
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    @SuppressLint({"NotifyDataSetChanged"})
    public final void notifyThemeChanged(int i10, int i11) {
        RecyclerView recyclerView;
        super.notifyThemeChanged(i10, i11);
        if (this.f19385i != null && (recyclerView = this.f19381f) != null && recyclerView.getAdapter() != null) {
            this.f19381f.getAdapter().notifyDataSetChanged();
        }
        MimojiBgAdapterMM mimojiBgAdapterMM = this.f19387k;
        if (mimojiBgAdapterMM != null) {
            mimojiBgAdapterMM.notifyDataSetChanged();
        }
        MimojiTimbreAdapterMM mimojiTimbreAdapterMM = this.f19388l;
        if (mimojiTimbreAdapterMM != null) {
            mimojiTimbreAdapterMM.notifyDataSetChanged();
        }
        MimojiFilterAdapterMM mimojiFilterAdapterMM = this.f19386j;
        if (mimojiFilterAdapterMM != null) {
            mimojiFilterAdapterMM.notifyDataSetChanged();
        }
        s sVar = this.f19391o;
        if (sVar != null) {
            s.a aVar = sVar.f8577i;
            ImageView imageView = aVar.f8582g;
            A.g(imageView, false);
            A.e(imageView);
            ImageView imageView2 = aVar.f8583h;
            A.g(imageView2, false);
            A.e(imageView2);
            ImageView imageView3 = aVar.f8584i;
            A.g(imageView3, false);
            A.e(imageView3);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        Log.d(this.TAG, C0644w3.i("onBackEvent = ", i10), new Object[0]);
        v vVar = (v) Z.a.d().a(v.class);
        if ((vVar.d() || vVar.e()) && i10 != 4) {
            return false;
        }
        if (i10 == 5 && vVar.c()) {
            Log.d(this.TAG, "onBackEvent in prepare mimojiCreate ", new Object[0]);
            return false;
        }
        if (this.f19370V != null) {
            return false;
        }
        vVar.f8605f = 0;
        return super.onBackEvent(i10);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Yc.b bVarA = Yc.b.a();
        if (bVarA == null || !this.f19373Z) {
            Log.e(this.TAG, "MIMOJI CLICK disable, waiting init finish", new Object[0]);
            return;
        }
        Yc.f fVarA = Yc.f.a();
        int iIntValue = ((Integer) view.getTag()).intValue();
        if (iIntValue == 201) {
            X.k(iIntValue, "onClick EDIT_PROCESS ", this.TAG);
            this.f19379d0.f8615p = 201;
            ui(bVarA);
            return;
        }
        if (iIntValue == 202) {
            X.k(iIntValue, "onClick DELETE_PROCESS ", this.TAG);
            this.f19379d0.f8615p = 202;
            yi(1);
        } else {
            if (iIntValue != 204) {
                return;
            }
            X.k(iIntValue, "onClick EMOTICON_PROCESS ", this.TAG);
            this.f19379d0.f8615p = 204;
            bVarA.releaseRender();
            if (fVarA != null) {
                fVarA.Y0(5);
            }
            B bA = B.a();
            if (bA != null) {
                bA.x5(0);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        l lVar;
        super.onDestroy();
        if (this.f19379d0.f8611l || (lVar = this.f19399x) == null) {
            return;
        }
        lVar.f8553g = null;
        lVar.f8552f = null;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.f19382f0 = -1;
        AlertDialog alertDialog = this.f19398w;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.f19398w.dismiss();
        }
        if (this.f19370V != null) {
            return;
        }
        unloadFragment();
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        this.f19382f0 = 1;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f19384h.unRegisterProtocol();
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.BaseFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        xi();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        Log.d(this.TAG, "provideAnimateElement, animateInElements" + list + "resetType = " + i11, new Object[0]);
        if ((i11 & 256) == 256) {
            return;
        }
        if (i11 != 4) {
            onBackEvent(5);
            return;
        }
        onBackEvent(4);
        this.f19375a0 = "download_only";
        AlertDialog alertDialog = this.f19372Y;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        this.f19372Y.dismiss();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        s sVar = this.f19391o;
        if (sVar != null) {
            list.add(sVar.f8577i.f8582g);
            list.add(this.f19391o.f8577i.f8583h);
            list.add(this.f19391o.f8577i.f8584i);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        g.a.f8386a.a(Yc.a.class, this);
    }

    @Override // Yc.a
    public final void s5(boolean z4) {
        if (getActivity() == null) {
            Log.e(this.TAG, "not attached to Activity , skip     firstProgressShow........", new Object[0]);
            return;
        }
        if (this.d == null) {
            initView(getView());
            return;
        }
        Log.e(this.TAG, O.b("firstProgressShow : ", z4), new Object[0]);
        if (z4) {
            this.d.setVisibility(0);
            this.f19381f.setVisibility(8);
        } else if (this.f19373Z) {
            this.d.setVisibility(8);
            this.f19381f.setVisibility(0);
        }
    }

    public final void ui(Yc.b bVar) {
        V3.X xA = V3.X.a();
        if (xA != null) {
            xA.Ea(true);
            ((ActivityBase) getContext()).getWindow().getDecorView().setSystemUiVisibility(256);
        }
        bVar.releaseRender();
        InterfaceC1065d0.impl().ifPresent(new C0727t(20));
        B bA = B.a();
        if (bA != null) {
            bA.x5(0);
        }
        Ai("mimoji_click_edit");
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        s sVar = this.f19391o;
        if (sVar != null) {
            sVar.a(-2, -2);
        }
        g.a.f8386a.b(Yc.a.class, this);
        Uc.d dVar = this.f19378c0;
        if (dVar != null) {
            dVar.quit();
            this.f19378c0 = null;
        }
        e eVar = this.f19376b0;
        if (eVar != null) {
            eVar.removeMessages(65520);
            this.f19376b0 = null;
        }
    }

    public final void vi() {
        if (this.f19385i == null || this.f19379d0.d) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        this.f19389m = arrayList;
        if (this.f19384h.m(this.f19379d0.e, arrayList) >= 0) {
            this.f19373Z = true;
            this.f19385i.setSelectedIndex(-1);
            this.f19385i.setItems(this.f19389m);
            Bi(this.f19385i.getItemCount());
        }
    }

    public final void wi(AvatarItem avatarItem) {
        LogU.i(this.TAG, "onAddItemSelected");
        d0.j jVarG = Z.a.g();
        if (!t.e()) {
            jVarG.B(false);
        }
        if (!jVarG.g("material_download_state", false)) {
            this.f19375a0 = "create_item_download";
            yi(3);
            return;
        }
        InterfaceC1065d0.impl().ifPresent(new C0680f(19));
        B bA = B.a();
        if (bA != null) {
            bA.x5(0);
        }
        Yc.b bVarA = Yc.b.a();
        r rVar = (r) g.a.f8386a.c(r.class);
        this.f19379d0.f8609j = rVar != null ? rVar.Nd() : false;
        Yc.f fVarA = Yc.f.a();
        if (fVarA != null) {
            fVarA.Y0(3);
        }
        if (!C3593b.C0436b.f29857a.E0() && bVarA != null) {
            bVarA.h4(avatarItem);
        }
        i iVar = new i();
        iVar.f3746a = "key_mimoji_click";
        Ib.g gVar = new Ib.g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        S.l(iVar, "attr_feature_name", "mimoji_click_add", "attr_operate_state", "add");
    }

    public final void xi() {
        if (this.f19379d0.f8605f != 0) {
            int i10 = (this.f19392p / 2) - (this.f19393q / 2);
            BaseLinearLayoutManager baseLinearLayoutManager = this.e;
            if (baseLinearLayoutManager != null) {
                baseLinearLayoutManager.scrollToPositionWithOffset(this.f19394r, i10);
            }
        }
    }

    public final void yi(int i10) {
        if (this.f19374a == null || getActivity() == null) {
            Log.e(this.TAG, "not attached to Activity , skip showAlertDialog", new Object[0]);
            return;
        }
        if (i10 == 1) {
            if (this.f19398w != null) {
                return;
            }
            AlertDialog alertDialogB = p.b(getActivity(), null, getString(R.string.fuu), null, null, getText(R.string.fut), new C2(this, 5), getString(R.string.fu2), new E2(this, 9));
            this.f19398w = alertDialogB;
            alertDialogB.setOnDismissListener(new Nc.t(this, 1));
            return;
        }
        if (i10 == 3) {
            if (this.f19371W != null || this.f19379d0.f8611l) {
                return;
            }
            if (!com.xiaomi.camera.cta.requester.c.c()) {
                Log.d(this.TAG, "check cta", new Object[0]);
                FragmentActivity activity = getActivity();
                kotlin.jvm.internal.l.f(activity, "activity");
                com.xiaomi.camera.cta.requester.d.c(activity, null);
                return;
            }
            if (!Eh.a.f()) {
                Log.e(this.TAG, "check network disconnect", new Object[0]);
                zi();
                return;
            }
            if (Eh.a.e()) {
                Log.d(this.TAG, "connected wifi", new Object[0]);
                this.f19379d0.f8611l = true;
                yi(4);
                this.f19399x.b(this.f19379d0.f8604c);
                return;
            }
            String string = this.f19374a.getResources().getString(R.string.fhc);
            String string2 = this.f19374a.getResources().getString(C3594c.f29867m ? R.string.fh_ : R.string.fh9, this.f19379d0.f8604c.f8602f);
            Context context = this.f19374a;
            AlertDialog alertDialogB2 = p.b(context, string, string2, context.getString(R.string.fh3), new Z(this, 10), null, null, this.f19374a.getString(R.string.gm_), null);
            this.f19371W = alertDialogB2;
            alertDialogB2.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: Uc.c
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    this.f8789a.f19371W = null;
                }
            });
            return;
        }
        if (i10 != 4) {
            if (i10 == 5 && this.f19372Y == null) {
                String string3 = this.f19374a.getResources().getString(R.string.fh2, "");
                Context context2 = this.f19374a;
                AlertDialog alertDialogB3 = p.b(context2, null, string3, context2.getString(R.string.fuk), new RunnableC0567h0(this, 12), null, null, this.f19374a.getString(R.string.gm_), new O1(this, 12));
                this.f19372Y = alertDialogB3;
                alertDialogB3.setOnDismissListener(new DialogInterfaceOnDismissListenerC0601o(this, 1));
                return;
            }
            return;
        }
        ProgressDialog progressDialog = this.f19370V;
        if (progressDialog != null) {
            progressDialog.show();
            return;
        }
        WeakReference weakReference = new WeakReference(getActivity());
        if (weakReference.get() == null) {
            Log.w(this.TAG, "download fail because activity is null", new Object[0]);
            return;
        }
        Context context3 = (Context) weakReference.get();
        String string4 = getString(R.string.fha);
        kotlin.jvm.internal.l.f(context3, "<this>");
        ProgressDialog progressDialogA = p.a(context3, 1, true, string4);
        this.f19370V = progressDialogA;
        v vVar = this.f19379d0;
        vVar.f8613n = progressDialogA;
        vVar.f8614o = this.f19399x;
        progressDialogA.setOnDismissListener(new Sc.i(this, 1));
    }

    @JacocoForceIgnore
    public final void zi() {
        if (this.f19374a == null || getActivity() == null) {
            Log.e(this.TAG, "not attached to Activity , skip checkNetworkConnect", new Object[0]);
        } else {
            getActivity().runOnUiThread(new B2(this, 6));
        }
    }
}

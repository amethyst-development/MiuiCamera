package com.android.camera.fragment.fnumber;

import A.C0563g1;
import A.C0628t2;
import A.G;
import A.X;
import A3.C0;
import S3.f;
import T.a;
import V3.A0;
import V3.C;
import V3.InterfaceC1065d0;
import V3.L;
import Z.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import b0.U;
import com.android.camera.ActivityBase;
import com.android.camera.R;
import com.android.camera.data.data.c;
import com.android.camera.data.data.m;
import com.android.camera.data.data.v;
import com.android.camera.fragment.BaseViewPagerFragment;
import com.android.camera.fragment.DefaultItemAnimator;
import com.android.camera.fragment.beauty.LinearLayoutManagerWrapper;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.SeekBarCompat;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.android.camera2.compat.theme.custom.cv.cvlens.CvLensAdapter;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.xiaomi.camera.basic.Global;
import d2.b;
import d2.d;
import d2.g;
import d2.h;
import d2.i;
import d2.k;
import f0.C2293F;
import f0.C2310l;
import f0.C2321x;
import f0.O;
import f0.b0;
import io.reactivex.Completable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import s0.C3290b;
import s0.C3294f;

/* JADX INFO: loaded from: classes2.dex */
public class FragmentFNumberAdjust extends BaseViewPagerFragment implements L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public LinearLayout f14266a;
    public h b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f14267c;
    public g d;
    public d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f14268f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f14269g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f14270h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f14271i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f14272j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C2293F f14273k;

    @Override // V3.L
    public final boolean C3() {
        int i10 = this.f14271i;
        return ((i10 & 8) == 0 && (i10 & 16) == 0 && (i10 & 32) == 0 && (i10 & 64) == 0) ? false : true;
    }

    public final boolean Cf(boolean z4) {
        boolean zD;
        boolean zD2;
        boolean zD3;
        boolean zD4;
        boolean zD5;
        if (this.f14267c != null) {
            LogU.i(this.TAG, "hide beauty lens panel");
            zD = this.f14267c.d();
        } else {
            zD = false;
        }
        if (this.d != null) {
            LogU.i(this.TAG, "hide cv lens panel");
            zD2 = this.d.d();
        } else {
            zD2 = false;
        }
        if (this.b != null) {
            LogU.i(this.TAG, "hide bokeh panel");
            zD3 = this.b.d();
        } else {
            zD3 = false;
        }
        if (this.e != null) {
            LogU.i(this.TAG, "hide flare panel");
            zD4 = this.e.d();
        } else {
            zD4 = false;
        }
        if (this.f14268f != null) {
            LogU.i(this.TAG, "hide beauty lens2 panel");
            zD5 = this.f14268f.d();
        } else {
            zD5 = false;
        }
        if (!zD && !zD2 && !zD3 && !zD4 && !zD5) {
            return false;
        }
        showHideTopBar(true);
        showHideBottomBar(true);
        A0 a0A = A0.a();
        if (a0A != null) {
            a0A.Oh(0, z4);
        }
        if (com.android.camera.data.data.h.Q0(this.mCurrentMode) && !v.D()) {
            a4.d.impl().ifPresent(new G(27));
        }
        this.f14273k.f21762c = true;
        return true;
    }

    @Override // V3.L
    public final boolean Ch(boolean z4) {
        boolean zCf = Cf(z4);
        if (zCf) {
            unloadFragment();
        }
        return zCf;
    }

    @Override // V3.L
    @JacocoIgnore(ignore = false, key = "isSupportedBeautyLens", type = 2)
    public final void Df(int i10, int i11) {
        b0 b0Var = (b0) a.i().v(b0.class);
        int i12 = this.f14271i;
        int i13 = R.string.f23;
        if (i12 == 64) {
            if (i10 == 0 && b0Var.q()) {
                this.b.b();
            } else {
                this.b.k(getContext());
            }
            if (v.U()) {
                i13 = R.string.ff1;
            }
            this.f14269g = getString(i13);
        } else if (!v.d0() || this.f14272j < 3) {
            int i14 = this.mCurrentMode;
            if (i14 == 180) {
                if (i10 == 0) {
                    this.b.b();
                } else if (i11 == 0 && i11 != i10) {
                    this.b.k(getContext());
                }
                this.f14269g = getString(R.string.f2c);
            } else if (i10 == 0 || i14 == 227) {
                this.b.k(getContext());
                this.f14269g = getString(R.string.f2c);
            } else if (i11 == 0) {
                this.b.b();
                this.f14269g = getString(R.string.f23);
            }
        } else {
            if (b0Var.q() && i10 == 0) {
                this.b.b();
            } else {
                this.b.k(getContext());
            }
            this.f14269g = getString(R.string.ff1);
        }
        if (C0628t2.f402f.d) {
            this.f14266a.announceForAccessibility(this.f14269g);
        }
    }

    @Override // V3.L
    public final void J1(MotionEvent motionEvent) {
        h hVar = this.b;
        if (hVar != null) {
            hVar.e(motionEvent);
        }
    }

    @Override // V3.L
    public final void Nb() {
        g gVar = this.d;
        if (gVar != null) {
            int i10 = this.mCurrentMode;
            c cVar = gVar.f20632a;
            gVar.a(cVar.findIndexOfValue(cVar.getComponentValue(i10)));
        }
    }

    @Override // V3.L
    public final void T9() {
        h hVar = this.b;
        if (hVar != null) {
            k kVar = (k) hVar;
            String strI0 = v.i0();
            if (kVar.f20640c != null) {
                kVar.b.f16018a.d((int) r1.mapValueToPosition(strI0), true);
            }
        }
    }

    public final void Yf() {
        g gVar = this.d;
        if (gVar != null) {
            gVar.j(getContext());
        }
        d dVar = this.e;
        if (dVar != null) {
            dVar.j(getContext());
        }
        g gVar2 = this.f14268f;
        if (gVar2 != null) {
            gVar2.j(getContext());
        }
        h hVar = this.b;
        if (hVar != null) {
            hVar.j(getContext());
        }
    }

    @Override // V3.L
    public final void Z4() {
        h hVar = this.b;
        if (hVar != null) {
            k kVar = (k) hVar;
            if (v.E()) {
                kVar.b.k(-2.0f, true);
                kVar.b.h(3, false);
            } else {
                kVar.b.k((int) kVar.f20640c.mapValueToPosition(String.valueOf(Math.abs(Float.parseFloat(v.i0())))), true);
                kVar.b.h(3, kVar.e.i(171));
            }
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(4, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(2, new int[0]);
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.BasePanelFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final T.a constructConfigItem() {
        if (C3290b.Y()) {
            return super.constructConfigItem();
        }
        a.C0102a c0102a = new a.C0102a();
        c0102a.f8491a = true;
        c0102a.b = true;
        c0102a.f8492c = true;
        c0102a.e = 5;
        c0102a.f8493f = 8;
        c0102a.d = 10;
        return c0102a.a();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final int getBottomMenuInfo() {
        if (C3290b.Y()) {
            return PsExtractor.VIDEO_STREAM_MASK;
        }
        return 65530;
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return 4091;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1074i
    public final int getHeight() {
        return isOnlySlideBar() ? X.f(R.dimen.dhr) : super.getHeight();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final float getItemWidth() {
        return X.f(R.dimen.bkx);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.eas;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "FragmentFNumberAdjust";
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final View getSeekbarView() {
        return this.b.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0211  */
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initView(@NonNull View view) {
        SeekBarCompat seekBarCompat;
        b bVar;
        g gVar;
        d dVar;
        super.initView(view);
        this.f14266a = (LinearLayout) view.findViewById(R.id.fnumber_layout_parent);
        this.f14273k = (C2293F) Z.a.i().v(C2293F.class);
        provideAnimateElement(this.mCurrentMode, null, 2);
        this.f14271i = this.f14273k.g();
        this.f14272j = m.a();
        int i10 = this.f14270h;
        int i11 = this.f14271i;
        if (i10 != i11) {
            this.f14270h = i11;
            this.f14267c = null;
            this.d = null;
            this.e = null;
            if (i11 == 2) {
                getContext();
                LinearLayout linearLayout = this.f14266a;
                int degree = getDegree();
                i iVar = new i();
                iVar.b = degree;
                seekBarCompat = (SeekBarCompat) linearLayout.findViewById(R.id.beauty_lens_seekbar);
                iVar.f20637a = seekBarCompat;
                if (seekBarCompat == null) {
                    ViewStub viewStub = (ViewStub) linearLayout.findViewById(R.id.adjust_parent);
                    viewStub.setLayoutResource(R.layout.e9j);
                    viewStub.inflate();
                    iVar.f20637a = (SeekBarCompat) linearLayout.findViewById(R.id.beauty_lens_seekbar);
                }
                this.b = iVar;
                this.b.b();
                bVar = this.f14267c;
                if (bVar != null) {
                    bVar.b();
                }
                gVar = this.d;
                if (gVar != null) {
                    gVar.b();
                }
                dVar = this.e;
                if (dVar != null) {
                    dVar.b();
                }
                if (this.f14273k.f21762c) {
                    LinearLayout linearLayout2 = this.f14266a;
                    if (linearLayout2 != null && linearLayout2.getVisibility() == 0 && linearLayout2.getAlpha() != 0.0f) {
                        this.f14266a.setVisibility(8);
                    }
                } else {
                    this.f14266a.setVisibility(0);
                }
            } else if (i11 == 4) {
                this.b = new k(getContext(), this.f14266a, getDegree());
                this.b.b();
                bVar = this.f14267c;
                if (bVar != null) {
                }
                gVar = this.d;
                if (gVar != null) {
                }
                dVar = this.e;
                if (dVar != null) {
                }
                if (this.f14273k.f21762c) {
                }
            } else {
                if (i11 != 10) {
                    if (i11 == 12) {
                        Context context = getContext();
                        LinearLayout linearLayout3 = this.f14266a;
                        getDegree();
                        this.f14267c = new b(context, linearLayout3);
                    } else if (i11 != 18) {
                        if (i11 != 20) {
                            if (i11 == 32) {
                                Context context2 = getContext();
                                LinearLayout linearLayout4 = this.f14266a;
                                d dVar2 = new d();
                                dVar2.e = 0;
                                dVar2.f20627f = 0;
                                dVar2.f20628g = true;
                                FrameLayout frameLayout = (FrameLayout) linearLayout4.findViewById(R.id.e83);
                                dVar2.f20626c = frameLayout;
                                if (frameLayout == null) {
                                    ((ViewStub) linearLayout4.findViewById(R.id.cv_lens_list_stub)).inflate();
                                    dVar2.f20626c = (FrameLayout) linearLayout4.findViewById(R.id.e83);
                                    dVar2.d = (RecyclerView) linearLayout4.findViewById(R.id.cv_lens_list);
                                    dVar2.d.setLayoutManager(new LinearLayoutManagerWrapper(context2, 0, false, "beauty_lens_list"));
                                    DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
                                    defaultItemAnimator.setChangeDuration(150L);
                                    defaultItemAnimator.setMoveDuration(150L);
                                    defaultItemAnimator.setAddDuration(150L);
                                    dVar2.d.setItemAnimator(defaultItemAnimator);
                                    dVar2.d.addItemDecoration(new CvLensAdapter.CvLensItemPadding(context2));
                                } else {
                                    RecyclerView recyclerView = (RecyclerView) linearLayout4.findViewById(R.id.cv_lens_list);
                                    dVar2.d = recyclerView;
                                }
                                O o10 = (O) Z.a.i().v(O.class);
                                dVar2.f20625a = o10;
                                dVar2.b = MiThemeCompat.getImpl().getOperationPopUpNewStyle().getCinematicFlareAdapter(context2, o10);
                                this.e = dVar2;
                                this.b = new k(getContext(), this.f14266a, getDegree());
                            } else {
                                if (i11 != 64) {
                                    throw new UnsupportedOperationException("Unsupported show type : " + this.f14271i);
                                }
                                this.f14268f = new g(getContext(), this.f14266a, (c) Z.a.i().v(C2310l.class));
                                this.b = new k(getContext(), this.f14266a, getDegree());
                                this.f14268f.f20636h = true;
                            }
                            this.b.b();
                            bVar = this.f14267c;
                            if (bVar != null) {
                            }
                            gVar = this.d;
                            if (gVar != null) {
                            }
                            dVar = this.e;
                            if (dVar != null) {
                            }
                            if (this.f14273k.f21762c) {
                            }
                        }
                    }
                    this.d = new g(getContext(), this.f14266a, (c) Z.a.i().v(C2321x.class));
                    this.b = new k(getContext(), this.f14266a, getDegree());
                    this.b.b();
                    bVar = this.f14267c;
                    if (bVar != null) {
                    }
                    gVar = this.d;
                    if (gVar != null) {
                    }
                    dVar = this.e;
                    if (dVar != null) {
                    }
                    if (this.f14273k.f21762c) {
                    }
                } else {
                    Context context3 = getContext();
                    LinearLayout linearLayout5 = this.f14266a;
                    getDegree();
                    this.f14267c = new b(context3, linearLayout5);
                }
                this.d = new g(getContext(), this.f14266a, (c) Z.a.i().v(C2321x.class));
                getContext();
                LinearLayout linearLayout6 = this.f14266a;
                int degree2 = getDegree();
                i iVar2 = new i();
                iVar2.b = degree2;
                seekBarCompat = (SeekBarCompat) linearLayout6.findViewById(R.id.beauty_lens_seekbar);
                iVar2.f20637a = seekBarCompat;
                if (seekBarCompat == null) {
                }
                this.b = iVar2;
                this.b.b();
                bVar = this.f14267c;
                if (bVar != null) {
                }
                gVar = this.d;
                if (gVar != null) {
                }
                dVar = this.e;
                if (dVar != null) {
                }
                if (this.f14273k.f21762c) {
                }
            }
        }
        if (((Boolean) InterfaceC1065d0.impl().map(new C0(23)).orElse(Boolean.FALSE)).booleanValue() && !C3290b.Y()) {
            Log.v(this.TAG, "beauty panel shown. do not show the slide view.");
            return;
        }
        h hVar = this.b;
        if (hVar == null && this.f14267c == null) {
            Log.v(this.TAG, "bokeh panels haven't been loaded");
            return;
        }
        if (hVar == null && this.d == null) {
            Log.v(this.TAG, "bokeh panels haven't been loaded");
            return;
        }
        if (hVar == null && this.e == null) {
            Log.v(this.TAG, "flare panels haven't been loaded");
            return;
        }
        LogU.i(this.TAG, "showBokehPanel mSupportShowType is " + this.f14271i);
        O.a.d(this.f14266a);
        b bVar2 = this.f14267c;
        if (bVar2 != null) {
            bVar2.k(getContext());
        } else {
            g gVar2 = this.d;
            if (gVar2 != null) {
                gVar2.k(getContext());
            } else {
                d dVar3 = this.e;
                if (dVar3 != null) {
                    dVar3.k(getContext());
                } else {
                    g gVar3 = this.f14268f;
                    if (gVar3 != null) {
                        gVar3.k(getContext());
                    } else {
                        this.b.k(getContext());
                        this.f14269g = getResources().getString(R.string.f2c);
                    }
                }
            }
        }
        showSlideMaskView(true);
        this.f14273k.f21762c = false;
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final boolean isOnlySlideBar() {
        C2293F c2293f = (C2293F) Z.a.i().v(C2293F.class);
        this.f14273k = c2293f;
        this.f14271i = c2293f.g();
        return !C3();
    }

    @Override // com.android.camera.fragment.BasePanelFragment
    public final List<String> mapItemsToStringList() {
        ArrayList arrayList = new ArrayList();
        List<com.android.camera.data.data.d> arrayList2 = new ArrayList<>();
        if (this.d != null) {
            arrayList2 = ((C2321x) Z.a.i().v(C2321x.class)).getItems();
        } else if (this.f14267c != null) {
            arrayList2 = ((C2310l) Z.a.i().v(C2310l.class)).getItems();
        }
        Iterator<com.android.camera.data.data.d> it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.add(Global.getApplication().getResources().getString(it.next().f12799k));
        }
        return arrayList;
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final void notifyDataChanged(int i10, int i11) {
        if (Z.a.i().f21952s) {
            i11 = 209;
        }
        super.notifyDataChanged(i10, i11);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    @JacocoIgnore(ignore = false, key = "isSupportFlashScreenHalo", type = 0)
    public final void notifyThemeChanged(int i10, int i11) {
        h hVar = this.b;
        if (hVar != null) {
            if (this.f14271i != 0) {
                hVar.g(getContext());
            }
            this.b.j(getContext());
        }
        g gVar = this.f14268f;
        if (gVar != null) {
            gVar.j(getContext());
        }
        g gVar2 = this.d;
        if (gVar2 != null) {
            gVar2.j(getContext());
        }
    }

    @Override // V3.L
    public final boolean o8() {
        h hVar = this.b;
        if (hVar != null) {
            return hVar.h();
        }
        return false;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.Y
    public final boolean onBackEvent(int i10) {
        LinearLayout linearLayout = this.f14266a;
        if (!((linearLayout == null || linearLayout.getVisibility() != 0 || linearLayout.getAlpha() == 0.0f) ? false : true)) {
            return false;
        }
        boolean z4 = i10 == 4;
        if ((i10 != 3 || this.mCurrentMode == 180) && Cf(!z4)) {
            return super.onBackEvent(i10);
        }
        return false;
    }

    @Override // com.android.camera.fragment.BasePanelFragment, V3.InterfaceC1061b0
    public final void onContainerVisibilityChange(int i10, int i11, boolean z4) {
        super.onContainerVisibilityChange(i10, i11, z4);
        C2293F c2293f = this.f14273k;
        if (c2293f != null) {
            c2293f.f21762c = !z4;
        }
    }

    @Override // V3.L
    @JacocoIgnore(ignore = false, key = "isSupportMiHandle", type = 0)
    public final void onCustomWheelScroll(boolean z4) {
        int i10 = this.f14271i;
        if (i10 == 4 || i10 == 20 || i10 == 32) {
            this.b.onCustomWheelScroll(z4);
        } else {
            throw new UnsupportedOperationException("Unsupported show type : " + this.f14271i);
        }
    }

    @Override // com.android.camera.fragment.BaseViewPagerFragment, com.android.camera.fragment.AbstractFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        h hVar = this.b;
        if (hVar != null) {
            hVar.l();
        }
        showSlideMaskView(false);
        super.onDestroyView();
    }

    @Override // com.android.camera.fragment.BaseFragment
    /* JADX INFO: renamed from: onExclusionCallback */
    public final void lambda$exclusiveRequest$1(boolean z4) {
        if (z4) {
            C.impl().ifPresent(new C0563g1(23));
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        ActivityBase activityBase;
        if ((i11 & 256) == 256 || (activityBase = (ActivityBase) getActivity()) == null || activityBase.Si().f18266i == null) {
            return;
        }
        super.provideAnimateElement(i10, list, i11);
        this.f14266a.setClipChildren("4x3".equals(((U) Z.a.a().v(U.class)).getComponentValue(i10)) || C3290b.b());
        if (i11 != 64) {
            onBackEvent(i11 == 2 ? 5 : 4);
            return;
        }
        h hVar = this.b;
        if (hVar != null) {
            hVar.g(getContext());
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    @JacocoForceIgnore
    public final void provideRotateItem(List<View> list, int i10) {
        super.provideRotateItem(list, i10);
        b bVar = this.f14267c;
        if (bVar != null) {
            bVar.provideRotateItem(list, i10);
        }
        h hVar = this.b;
        if (hVar != null) {
            hVar.provideRotateItem(list, i10);
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void register(f fVar) {
        super.register(fVar);
        ((S3.g) fVar).a(L.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment, com.android.camera.fragment.InterfaceC1480a
    public final void setClickEnable(boolean z4) {
        super.setClickEnable(z4);
        b bVar = this.f14267c;
        if (bVar != null) {
            bVar.f20623i = z4;
        }
        g gVar = this.d;
        if (gVar != null) {
            gVar.f20635g = z4;
        }
        d dVar = this.e;
        if (dVar != null) {
            dVar.f20628g = z4;
        }
    }

    @Override // com.android.camera.fragment.BasePanelFragment, com.android.camera.fragment.AbstractFragment
    public final void unRegister(f fVar) {
        super.unRegister(fVar);
        ((S3.g) fVar).b(L.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void updateLayout4GalleryMode(View view, @Nullable Bundle bundle) {
        r5.c.c(C3290b.z() - C3290b.w(), view);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14266a.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = getHeight();
        layoutParams.leftMargin = 0;
        if (this.f14266a == null) {
            this.f14266a = (LinearLayout) view.findViewById(R.id.fnumber_layout_parent);
        }
        this.f14266a.setOrientation(1);
        this.f14266a.setLayoutDirection(0);
        h hVar = this.b;
        if (hVar != null) {
            hVar.j(getContext());
        }
        Yf();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    public final void updateLayout4LaptopMode(View view, @Nullable Bundle bundle) {
        r5.c.c(C3290b.z(), view);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14266a.getLayoutParams();
        layoutParams.width = C3290b.l();
        layoutParams.height = getHeight();
        layoutParams.gravity = 81;
        layoutParams.leftMargin = 20;
        if (this.f14266a == null) {
            this.f14266a = (LinearLayout) view.findViewById(R.id.fnumber_layout_parent);
        }
        this.f14266a.setOrientation(1);
        this.f14266a.setLayoutDirection(0);
        h hVar = this.b;
        if (hVar != null) {
            hVar.j(getContext());
        }
        Yf();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Flip(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Flip(view, bundle, z4);
        r5.c.c(C3290b.z() - (z4 ? 0 : C3290b.w()), view);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Normal(View view, @Nullable Bundle bundle) {
        r5.c.c(C3290b.z() - C3290b.w(), view);
        ((FrameLayout.LayoutParams) this.f14266a.getLayoutParams()).height = getHeight();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    @JacocoIgnore(ignore = false, key = "isPadOrFoldingPhone", type = 0)
    @SuppressLint({"ClickableViewAccessibility"})
    public final void updateView4Pad(View view, @Nullable Bundle bundle) {
        if (this.f14266a == null) {
            this.f14266a = (LinearLayout) view.findViewById(R.id.fnumber_layout_parent);
        }
        this.f14266a.setOrientation(0);
        this.f14266a.setLayoutDirection(1);
        this.f14266a.setGravity(16);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f14266a.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -1;
        layoutParams.gravity = 19;
        layoutParams.bottomMargin = 0;
        if (C3290b.e()) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f14266a.getLayoutParams();
            if (C3294f.f28108n) {
                marginLayoutParams.leftMargin = -this.f14266a.getContext().getResources().getDimensionPixelSize(R.dimen.di_);
            } else {
                marginLayoutParams.leftMargin = this.f14266a.getContext().getResources().getDimensionPixelSize(R.dimen.di9);
                layoutParams.bottomMargin = this.f14266a.getContext().getResources().getDimensionPixelSize(R.dimen.di5);
            }
        }
        Yf();
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4SecondScreen(View view, @Nullable Bundle bundle) {
        super.updateView4SecondScreen(view, bundle);
        if (this.f14266a == null) {
            this.f14266a = (LinearLayout) view.findViewById(R.id.fnumber_layout_parent);
        }
        this.f14266a.setOrientation(0);
        this.f14266a.setLayoutDirection(1);
        this.f14266a.setGravity(16);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -1);
        layoutParams.width = -2;
        layoutParams.height = -1;
        layoutParams.gravity = 8388629;
        this.f14266a.setLayoutParams(layoutParams);
        h hVar = this.b;
        if (hVar != null) {
            hVar.j(getContext());
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void updateView4Simple(View view, @Nullable Bundle bundle, boolean z4) {
        super.updateView4Simple(view, bundle, z4);
        r5.c.c(C3290b.j(), view);
    }

    @Override // V3.L
    @Nullable
    public final c vd() {
        d dVar;
        g gVar;
        int i10 = this.f14271i;
        if ((i10 & 16) != 0 && (gVar = this.d) != null) {
            return gVar.f20632a;
        }
        if ((i10 & 32) == 0 || (dVar = this.e) == null) {
            return null;
        }
        return dVar.f20625a;
    }
}

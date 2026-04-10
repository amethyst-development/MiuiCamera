package com.xiaomi.mimoji.mimojifu2.ui.fragment;

import A.C0594m2;
import A.N2;
import A.RunnableC0553e1;
import A.RunnableC0568h1;
import A.RunnableC0571i;
import A.W;
import Fc.h;
import Ib.g;
import M.i;
import Tc.t;
import Tc.v;
import V3.Y;
import Xb.I;
import Yc.f;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.location.Location;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ce.m;
import ce.p;
import ce.q;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.manually.c;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.faceunity.toolbox.utils.FULogger;
import com.google.android.material.search.k;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.EmoticonAdapter;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import de.InterfaceC2242c;
import fe.C2600k;
import io.reactivex.Completable;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import l4.C;
import l4.C2878e;
import l4.j;
import md.C2975a;
import miuix.androidbasewidget.widget.ProgressBar;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.app.ProgressDialog;
import org.apache.poi.openxml4j.opc.ContentTypes;
import q4.d;
import rd.C3241a;
import s0.C3294f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentFu2Emoticon extends BaseFragment implements View.OnClickListener, InterfaceC2242c, Y {

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final CompositeDisposable f19555W = new CompositeDisposable();

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f19556V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f19557a;
    public TextView b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ImageView f19558c;
    public ImageView d;
    public ImageView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EmoticonAdapter f19559f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RecyclerView f19560g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q f19561h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public TextView f19562i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public TextView f19563j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public v f19564k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public ProgressDialog f19565l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f19566m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Handler f19567n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AlertDialog f19568o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19569p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f19570q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ArrayList f19571r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f19572s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final ArrayList<Uri> f19573t = new ArrayList<>();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final HashMap f19574u = new HashMap();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public ArrayList f19575w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f19576x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f19577y;

    public class a extends RecyclerView.ItemDecoration {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f19578a;

        public a() {
            this.f19578a = FragmentFu2Emoticon.this.getResources().getDimensionPixelSize(R.dimen.br6) / 2;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.State state) {
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            boolean z4 = FragmentFu2Emoticon.this.f19576x;
            int i10 = this.f19578a;
            if (z4) {
                if (childAdapterPosition % 2 != 0) {
                    rect.set(0, 0, i10, 0);
                    return;
                } else {
                    rect.set(i10, 0, 0, 0);
                    return;
                }
            }
            if (childAdapterPosition % 2 != 0) {
                rect.set(i10, 0, 0, 0);
            } else {
                rect.set(0, 0, i10, 0);
            }
        }
    }

    public class b extends RecyclerView.OnScrollListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ GridLayoutManager f19579a;

        public b(GridLayoutManager gridLayoutManager) {
            this.f19579a = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public final void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i10) {
            super.onScrollStateChanged(recyclerView, i10);
            if (i10 == 0 || i10 == 1) {
                GridLayoutManager gridLayoutManager = this.f19579a;
                int iFindLastCompletelyVisibleItemPosition = gridLayoutManager.findLastCompletelyVisibleItemPosition();
                FragmentFu2Emoticon fragmentFu2Emoticon = FragmentFu2Emoticon.this;
                if (iFindLastCompletelyVisibleItemPosition == 11) {
                    fragmentFu2Emoticon.b.setActivated(true);
                    fragmentFu2Emoticon.f19557a.setActivated(false);
                } else if (gridLayoutManager.findFirstCompletelyVisibleItemPosition() == 0) {
                    fragmentFu2Emoticon.f19557a.setActivated(true);
                    fragmentFu2Emoticon.b.setActivated(false);
                }
            }
        }
    }

    public static void Ac(FragmentFu2Emoticon fragmentFu2Emoticon, int i10, String str) {
        fragmentFu2Emoticon.f19571r.set(i10, str);
        EmoticonAdapter emoticonAdapter = fragmentFu2Emoticon.f19559f;
        ArrayList arrayList = fragmentFu2Emoticon.f19571r;
        ArrayList arrayList2 = emoticonAdapter.b;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        if (!arrayList2.isEmpty() && i10 == 0) {
            boolean[] zArr = new boolean[arrayList2.size()];
            emoticonAdapter.f19519c = zArr;
            Arrays.fill(zArr, true);
        }
        emoticonAdapter.notifyItemChanged(i10);
        if (i10 == 11) {
            Log.d(fragmentFu2Emoticon.TAG, "onEmoticonIconComplete: ", new Object[0]);
            fragmentFu2Emoticon.f19566m = true;
            fragmentFu2Emoticon.Zc();
        }
    }

    public static void wc(FragmentFu2Emoticon fragmentFu2Emoticon, SingleEmitter singleEmitter) throws Throwable {
        Uri uri;
        Uri uriA;
        Uri uri2;
        for (String str : fragmentFu2Emoticon.f19572s) {
            if (fragmentFu2Emoticon.getActivity() == null) {
                uri2 = null;
            } else {
                File file = new File(W.h(new StringBuilder(), t.f8598n, str));
                try {
                    j jVar = ((Camera) ((ActivityBase) fragmentFu2Emoticon.getActivity())).f12112g1;
                    String str2 = C.f23452f + File.separator + str;
                    uriA = d.a(file.getAbsolutePath(), str2, str, fragmentFu2Emoticon.getContext(), 1);
                    try {
                        try {
                            Location locationC = q3.b.j().f27599a.c();
                            if (locationC == null) {
                                locationC = q3.b.j().f27599a.e();
                            }
                            int iB = r9.d.b();
                            String strG = Xb.t.g(new File(str2));
                            long jCurrentTimeMillis = System.currentTimeMillis() - 1;
                            C2878e.a aVar = new C2878e.a();
                            aVar.f23553r = str2;
                            aVar.f23554s = jCurrentTimeMillis;
                            aVar.f23555t = strG;
                            aVar.f23512g = 300;
                            aVar.f23513h = 300;
                            aVar.f23514i = 90;
                            aVar.f23509a = uriA;
                            aVar.f23517l = locationC;
                            aVar.f23556u = iB;
                            jVar.b(aVar.a(), str2);
                            Log.d(fragmentFu2Emoticon.TAG, "coverEmoticonSuccess : " + file.getAbsolutePath() + " \n " + file.getPath() + "   " + file.getCanonicalPath(), new Object[0]);
                            Log.d(fragmentFu2Emoticon.TAG, N2.d(uriA, "Current video URI: "), new Object[0]);
                            uri2 = uriA;
                        } catch (Throwable th2) {
                            th = th2;
                            uri = uriA;
                            Log.d(fragmentFu2Emoticon.TAG, N2.d(uri, "Current video URI: "), new Object[0]);
                            throw th;
                        }
                    } catch (IOException e) {
                        e = e;
                        Log.e(fragmentFu2Emoticon.TAG, "failed to add video to media store", e);
                        Log.d(fragmentFu2Emoticon.TAG, N2.d(uriA, "Current video URI: "), new Object[0]);
                        uri2 = null;
                    }
                } catch (IOException e2) {
                    e = e2;
                    uriA = null;
                } catch (Throwable th3) {
                    th = th3;
                    uri = null;
                }
            }
            fragmentFu2Emoticon.f19573t.add(uri2);
            fragmentFu2Emoticon.f19574u.put(str, uri2);
        }
        singleEmitter.onSuccess("");
    }

    public final void Gd() {
        if (getActivity() == null) {
            return;
        }
        getActivity().runOnUiThread(new k(this, 10));
    }

    public final void Td() throws InterruptedException {
        q qVar;
        if (this.f19577y || (qVar = this.f19561h) == null) {
            return;
        }
        this.f19577y = true;
        qVar.f11833k = true;
        if (qVar.f11834l) {
            C2975a c2975a = qVar.b;
            c2975a.getClass();
            CountDownLatch countDownLatch = new CountDownLatch(1);
            ((ExecutorService) c2975a.f24139a.getValue()).execute(new RunnableC0568h1(9, c2975a, countDownLatch));
            countDownLatch.await();
            qVar.f11834l = false;
        }
        this.f19567n.postDelayed(new RunnableC0553e1(8), 500L);
        if (this.f19564k.f8615p == 204) {
            if (this.f19569p) {
                return;
            }
            Yc.b.impl().ifPresent(new C1615j(9));
        } else {
            Optional<f> optionalImpl = f.impl();
            int iB = this.f19564k.b(1);
            if (optionalImpl.isPresent()) {
                optionalImpl.get().Y0(iB);
            } else {
                this.f19564k.j(iB);
            }
        }
    }

    public final void Zc() {
        Resources resources;
        int i10;
        boolean z4 = false;
        boolean z7 = this.f19559f.e().size() == this.f19559f.getItemCount();
        this.f19556V = z7;
        this.f19558c.setColorFilter(getResources().getColor(z7 ? R.color.primary_blue_dark : R.color.white, null));
        ImageView imageView = this.f19558c;
        if (z7) {
            resources = getResources();
            i10 = R.string.eu0;
        } else {
            resources = getResources();
            i10 = R.string.er9;
        }
        imageView.setContentDescription(resources.getString(i10));
        if (this.f19559f.e().size() != 0 && this.f19566m) {
            z4 = true;
        }
        Resources resources2 = getResources();
        int color = z4 ? resources2.getColor(R.color.white, null) : resources2.getColor(R.color.white_alpha_30, null);
        this.d.setClickable(z4);
        this.e.setClickable(z4);
        this.f19562i.setClickable(z4);
        this.f19563j.setClickable(z4);
        this.f19562i.setTextColor(color);
        this.f19563j.setTextColor(color);
        if (z4) {
            this.d.setAlpha(1.0f);
            this.e.setAlpha(1.0f);
        } else {
            this.d.setAlpha(0.3f);
            this.e.setAlpha(0.3f);
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(1, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(11, new int[0]);
        bVar.a(5, new int[0]);
        bVar.a(22, SplitElfFile.SectionHeader.SHN_ABS);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return SplitElfFile.SectionHeader.SHN_COMMON;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ec8;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "MIMOJI_FragmentFu2Emoticon";
    }

    public final void ie() {
        ArrayList<Uri> arrayList = this.f19573t;
        if (arrayList.size() == 0 && getActivity() != null) {
            getActivity().runOnUiThread(new RunnableC0571i(this, 28));
            return;
        }
        if (arrayList.size() == 1) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.STREAM", arrayList.get(0));
            intent.setType(ContentTypes.IMAGE_GIF);
            startActivity(Intent.createChooser(intent, getString(R.string.glq)));
            return;
        }
        Intent intent2 = new Intent("android.intent.action.SEND_MULTIPLE");
        intent2.putParcelableArrayListExtra("android.intent.extra.STREAM", arrayList);
        intent2.setType(ContentTypes.IMAGE_GIF);
        startActivity(Intent.createChooser(intent2, getString(R.string.glq)));
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) throws InterruptedException {
        super.initView(view);
        this.f19557a = (TextView) view.findViewById(R.id.tv_head_animation);
        this.b = (TextView) view.findViewById(R.id.tv_body_animation);
        this.f19558c = (ImageView) view.findViewById(R.id.btn_select_all);
        ImageView imageView = (ImageView) view.findViewById(R.id.gif_cancel);
        TextView textView = (TextView) view.findViewById(R.id.gif_cancel_tv);
        this.d = (ImageView) view.findViewById(R.id.gif_save);
        this.f19562i = (TextView) view.findViewById(R.id.gif_save_tv);
        this.e = (ImageView) view.findViewById(R.id.gif_share);
        this.f19563j = (TextView) view.findViewById(R.id.gif_share_tv);
        this.f19560g = (RecyclerView) view.findViewById(R.id.rv_emoticon);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.ll_bottom_action);
        this.f19576x = I.b(getContext());
        this.f19557a.setOnClickListener(this);
        this.b.setOnClickListener(this);
        this.f19558c.setOnClickListener(this);
        imageView.setOnClickListener(this);
        textView.setOnClickListener(this);
        this.d.setOnClickListener(this);
        this.f19562i.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f19563j.setOnClickListener(this);
        this.f19566m = false;
        this.f19557a.setActivated(true);
        this.b.setSelected(false);
        this.f19556V = true;
        this.f19569p = false;
        this.f19577y = false;
        this.f19567n = new Handler(Looper.getMainLooper());
        i.g(R.color.mimoji_btn_pressed_bg, imageView, this.d, this.e);
        this.d.setClickable(false);
        this.e.setClickable(false);
        this.f19562i.setClickable(false);
        this.f19563j.setClickable(false);
        Context contextRequireContext = requireContext();
        L2.k kVar = new L2.k(this, 11);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < 12; i10++) {
            arrayList.add("");
        }
        this.f19559f = new EmoticonAdapter(contextRequireContext, kVar, arrayList);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(requireContext(), 2, 1, false);
        this.f19560g.setLayoutManager(gridLayoutManager);
        this.f19560g.setAdapter(this.f19559f);
        this.f19560g.addItemDecoration(new a());
        this.f19560g.addOnScrollListener(new b(gridLayoutManager));
        this.f19564k = (v) Z.a.d().a(v.class);
        Log.d(this.TAG, "startUpActual: ", new Object[0]);
        this.f19570q = false;
        this.f19561h = new q(this);
        ArrayList arrayList2 = new ArrayList();
        for (int i11 = 0; i11 < 12; i11++) {
            arrayList2.add("");
        }
        this.f19571r = arrayList2;
        q qVar = this.f19561h;
        C2975a c2975a = qVar.b;
        c2975a.getClass();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        ((ExecutorService) c2975a.f24139a.getValue()).execute(new h(8, c2975a, countDownLatch));
        countDownLatch.await();
        qVar.f11834l = true;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        layoutParams.bottomMargin = getResources().getDimensionPixelOffset(R.dimen.cfh) + C3294f.i();
        relativeLayout.setLayoutParams(layoutParams);
        relativeLayout.setVisibility(0);
        Xb.t.b(t.f8598n);
        C3241a.d.clear();
    }

    public final void ke() {
        if (isAdded()) {
            Gd();
            AlertDialog.a aVar = new AlertDialog.a(getContext());
            aVar.n(R.string.fv1);
            aVar.d(true);
            aVar.B(R.string.fuk, new DialogInterface.OnClickListener() { // from class: fe.i
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) throws InterruptedException {
                    CompositeDisposable compositeDisposable = FragmentFu2Emoticon.f19555W;
                    this.f22158a.Td();
                }
            });
            aVar.s(R.string.fu2, new c(this, 1));
            this.f19568o = aVar.L();
        }
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (!isAdded() || i10 != 1) {
            return false;
        }
        ke();
        return true;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) throws InterruptedException {
        if (this.f19577y) {
        }
        int id2 = view.getId();
        if (id2 == R.id.btn_select_all) {
            boolean z4 = !this.f19556V;
            this.f19556V = z4;
            EmoticonAdapter emoticonAdapter = this.f19559f;
            ArrayList arrayList = emoticonAdapter.b;
            if (arrayList != null && arrayList.size() > 0) {
                boolean[] zArr = new boolean[arrayList.size()];
                emoticonAdapter.f19519c = zArr;
                Arrays.fill(zArr, z4);
            }
            emoticonAdapter.notifyDataSetChanged();
            Zc();
            return;
        }
        if (id2 == R.id.tv_body_animation) {
            this.b.setActivated(true);
            this.f19557a.setActivated(false);
            C2600k c2600k = new C2600k(this.f19560g.getContext());
            c2600k.setTargetPosition(6);
            RecyclerView.LayoutManager layoutManager = this.f19560g.getLayoutManager();
            Objects.requireNonNull(layoutManager);
            layoutManager.startSmoothScroll(c2600k);
            return;
        }
        if (id2 == R.id.tv_head_animation) {
            this.f19557a.setActivated(true);
            this.b.setActivated(false);
            C2600k c2600k2 = new C2600k(this.f19560g.getContext());
            c2600k2.setTargetPosition(0);
            RecyclerView.LayoutManager layoutManager2 = this.f19560g.getLayoutManager();
            Objects.requireNonNull(layoutManager2);
            layoutManager2.startSmoothScroll(c2600k2);
            return;
        }
        switch (id2) {
            case R.id.gif_cancel /* 2131428243 */:
            case R.id.gif_cancel_tv /* 2131428244 */:
                ke();
                break;
            case R.id.gif_save /* 2131428245 */:
            case R.id.gif_save_tv /* 2131428246 */:
                LogU.i(this.TAG, "onClick: emoticon_save");
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_mimoji_click";
                g gVar = new g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c("mimoji_emoticon_save", "attr_operate_state");
                iVar.d();
                this.f19572s.clear();
                ud();
                break;
            case R.id.gif_share /* 2131428247 */:
            case R.id.gif_share_tv /* 2131428248 */:
                LogU.i(this.TAG, "onClick: emoticon_share");
                Ib.i iVar2 = new Ib.i();
                iVar2.f3746a = "key_mimoji_click";
                g gVar2 = new g();
                gVar2.f3742a = new LinkedHashMap();
                gVar2.b = new LinkedHashMap();
                gVar2.e = new LinkedHashMap();
                iVar2.b = gVar2;
                iVar2.c("mimoji_emoticon_share", "attr_operate_state");
                iVar2.d();
                this.f19570q = true;
                this.f19573t.clear();
                ud();
                break;
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) throws InterruptedException {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 4) {
            this.f19569p = true;
            Td();
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
    }

    public final void ud() throws InterruptedException {
        ArrayList<Integer> arrayList = new ArrayList(this.f19559f.e());
        this.f19575w = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Integer num : arrayList) {
            String strA = C3241a.a(num.intValue());
            if (!new File(W.h(new StringBuilder(), t.f8598n, strA)).exists()) {
                arrayList2.add(num);
            } else if (this.f19570q) {
                HashMap map = this.f19574u;
                if (map.containsKey(strA)) {
                    this.f19573t.add((Uri) map.get(strA));
                }
            }
        }
        arrayList.clear();
        arrayList.addAll(arrayList2);
        if (this.f19575w.size() == 0) {
            if (!this.f19570q) {
                Td();
                return;
            } else {
                this.f19570q = false;
                ie();
                return;
            }
        }
        Log.d(this.TAG, C0594m2.i(this.f19575w, new StringBuilder("saveEmoticonActual: ")), new Object[0]);
        if (isAdded()) {
            if (this.f19565l == null) {
                ProgressDialog progressDialog = new ProgressDialog(getContext());
                this.f19565l = progressDialog;
                progressDialog.f24614h = 1;
                progressDialog.setCancelable(false);
                this.f19565l.r(100);
                this.f19565l.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: fe.j
                    @Override // android.content.DialogInterface.OnKeyListener
                    public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                        FragmentFu2Emoticon fragmentFu2Emoticon = this.f22159a;
                        if (i10 == 4) {
                            ProgressDialog progressDialog2 = fragmentFu2Emoticon.f19565l;
                            if (progressDialog2 != null) {
                                ProgressBar progressBar = progressDialog2.e;
                                int progress = progressBar != null ? progressBar.getProgress() : progressDialog2.f24617k;
                                ProgressDialog progressDialog3 = fragmentFu2Emoticon.f19565l;
                                ProgressBar progressBar2 = progressDialog3.e;
                                if (progress != (progressBar2 != null ? progressBar2.getMax() : progressDialog3.f24616j)) {
                                    fragmentFu2Emoticon.f19561h.f11833k = true;
                                }
                            }
                        } else {
                            CompositeDisposable compositeDisposable = FragmentFu2Emoticon.f19555W;
                            fragmentFu2Emoticon.getClass();
                        }
                        return true;
                    }
                });
            }
            this.f19565l.setMessage(getString(R.string.fuo));
            if (!this.f19565l.isShowing()) {
                this.f19565l.show();
            }
        }
        q qVar = this.f19561h;
        ArrayList arrayList3 = this.f19575w;
        qVar.f11833k = false;
        qVar.f11828f.clear();
        qVar.f11828f.addAll(arrayList3);
        qVar.f11831i = 0;
        qVar.d.processorConfig.setEnableDynamicBone(true, false);
        m mVar = new m(qVar, ((Integer) qVar.f11828f.get(qVar.f11831i)).intValue(), 0, new p(qVar));
        C2975a c2975a = qVar.b;
        if (c2975a.f24140c) {
            FULogger.d("OffLineRenderHandler", "queueEvent");
            ((ExecutorService) c2975a.f24139a.getValue()).execute(mVar);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
    }
}

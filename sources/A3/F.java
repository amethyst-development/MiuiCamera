package A3;

import A.C0534a2;
import A.C0558f1;
import A.C0563g1;
import A.C0594m2;
import A.C0617r1;
import A.C0622s1;
import A.C0630u;
import A.X3;
import Ge.a;
import Me.C0951s;
import S3.g;
import Te.a;
import V3.InterfaceC1065d0;
import V3.InterfaceC1086o;
import V3.InterfaceC1087o0;
import V3.InterfaceC1096t0;
import V3.InterfaceC1098u0;
import Xb.C1116f;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.media.MediaPlayer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import b0.C1284B;
import b0.C1289b0;
import b0.C1309l0;
import b0.C1311m0;
import com.android.camera.R;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.features.mode.cosmeticmirror.CosmeticMirrorModule;
import com.android.camera.features.mode.pro.rec.ProRecModule;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.fragment.FragmentBottomIntentDone;
import com.android.camera.fragment.beauty.BaseBeautyMakeupFragment;
import com.android.camera.fragment.clone.DoubleSlideSeekBar;
import com.android.camera.fragment.dollyZoom.FragmentDollyZoomProcess;
import com.android.camera.fragment.manually.FragmentManually;
import com.android.camera.fragment.settings.BasePreferenceFragment;
import com.android.camera.fragment.watermark.wmSettingV1.view.WatermarkItemCheckBox;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmGalleryPreference;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingActivity;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogP;
import com.android.camera.log.LogU;
import com.android.camera.module.FunModule;
import com.android.camera.module.TimeFreezeModule;
import com.android.camera.module.VideoBase;
import com.android.camera2.compat.theme.custom.mm.cinemaster.FragmentCineManually;
import com.google.android.material.search.SearchView;
import com.xiaomi.camera.mivi.qcom.ImageReceiverExecutor;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.idm.api.IDMBase;
import com.xiaomi.idm.api.IDMBase$mConnection$1;
import com.xiaomi.microfilm.milive.FragmentLiveReview;
import com.xiaomi.microfilm.milive.b;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.milab.videosdk.XmsContext;
import com.xiaomi.milab.videosdk.XmsTimeline;
import com.xiaomi.milive.music.FragmentLiveBaseMusic;
import com.xiaomi.renderengine.log.LogRE;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import j6.C2802g;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import miuix.miuixbasewidget.widget.FilterSortView2;
import n9.C3009B;
import n9.C3012E;
import s0.C3294f;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f463a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ F(Qc.x xVar, MediaPlayer mediaPlayer) {
        this.f463a = 11;
        this.b = xVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.android.camera.module.FunModule.Gd(com.android.camera.module.FunModule):void */
    /* JADX WARN: Removed duplicated region for block: B:179:0x05f1  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z4;
        String str;
        int i10 = 5;
        int i11 = 7;
        int i12 = 8;
        int i13 = 9;
        int i14 = 4;
        int i15 = 6;
        ViewGroup viewGroup = null;
        int i16 = 1;
        boolean z7 = false;
        switch (this.f463a) {
            case 0:
                ((Q0) this.b).getClass();
                if (com.android.camera.module.L.m(com.android.camera.module.L.f15593a)) {
                    V3.W0.impl().ifPresent(new A.r(i11));
                    V3.n1.impl().ifPresent(new C0617r1(i15));
                    V3.x1.impl().ifPresent(new C0727t(i10));
                    b0.W0 w0A = Z.a.a();
                    ((C1289b0) w0A.v(C1289b0.class)).reset(225);
                    ((C1284B) w0A.v(C1284B.class)).reset(225);
                    com.android.camera.data.data.h.p1(0);
                    V3.B.impl().ifPresent(new C0727t(i11));
                    ((b0.Q) w0A.v(b0.Q.class)).reset(225);
                    ((b0.S) w0A.v(b0.S.class)).reset(225);
                    InterfaceC1098u0.impl().ifPresent(new C0534a2(24));
                    Optional<X3.e> optionalImpl = X3.e.impl();
                    if (optionalImpl.isPresent() && ((Boolean) InterfaceC1065d0.impl().map(new C0630u(i10)).orElse(Boolean.FALSE)).booleanValue()) {
                        optionalImpl.get().A6();
                    }
                    C1309l0 c1309l0 = (C1309l0) w0A.v(C1309l0.class);
                    if (!c1309l0.getComponentValue(225).equals(c1309l0.getDefaultValue(225))) {
                        c1309l0.reset(225);
                        a4.c.impl().ifPresent(new C0713o(c1309l0, 2));
                    }
                    b0.B0 b02 = (b0.B0) w0A.v(b0.B0.class);
                    b02.reset(225);
                    Optional optionalD = g.a.f8386a.d(V3.I.class);
                    if (optionalD.isPresent()) {
                        ((V3.I) optionalD.get()).resetEvValue(false);
                    }
                    Optional<V3.N0> optionalImpl2 = V3.N0.impl();
                    if (optionalImpl2.isPresent()) {
                        optionalImpl2.get().resetData(b02);
                    }
                    InterfaceC1086o.impl().ifPresent(new Vc.a(10));
                    boolean z10 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.W();
                } else if (com.android.camera.module.L.g()) {
                    boolean z11 = C3593b.f29847h;
                    if (!C3593b.C0436b.f29857a.r0()) {
                        InterfaceC1096t0.impl().ifPresent(new C0680f(i15));
                        InterfaceC1087o0.impl().ifPresent(new C0558f1(i13));
                    } else if (((Boolean) InterfaceC1065d0.impl().map(new C0630u(i14)).orElse(Boolean.FALSE)).booleanValue()) {
                        X3.c.impl().ifPresent(new C0622s1(i15));
                    } else {
                        ArrayList arrayList = new ArrayList();
                        b0.W0 w0A2 = Z.a.a();
                        arrayList.add((com.android.camera.data.data.c) w0A2.v(b0.U0.class));
                        arrayList.add((com.android.camera.data.data.c) w0A2.v(b0.E0.class));
                        arrayList.add((com.android.camera.data.data.c) w0A2.v(b0.A0.class));
                        arrayList.add((com.android.camera.data.data.c) w0A2.v(b0.F0.class));
                        arrayList.add((com.android.camera.data.data.c) w0A2.v(b0.B0.class));
                        arrayList.add((com.android.camera.data.data.c) w0A2.v(C1311m0.class));
                        ArrayList arrayList2 = new ArrayList();
                        for (int i17 = 0; i17 < arrayList.size(); i17++) {
                            com.android.camera.data.data.c cVar = (com.android.camera.data.data.c) arrayList.get(i17);
                            if (cVar.isModified(169)) {
                                arrayList2.add(cVar);
                            }
                            cVar.reset(169);
                        }
                        InterfaceC1098u0 interfaceC1098u0A = InterfaceC1098u0.a();
                        if (interfaceC1098u0A != null) {
                            interfaceC1098u0A.d9(arrayList2);
                        }
                    }
                }
                V3.e1 e1VarA = V3.e1.a();
                if (com.android.camera.data.data.h.q0()) {
                    if (e1VarA != null) {
                        e1VarA.updateConfigItem(193);
                    }
                    V3.j1.impl().ifPresent(new C0563g1(i12));
                }
                if (e1VarA != null) {
                    e1VarA.updateConfigItem(148);
                }
                V3.c1.impl().ifPresent(new A.B(12));
                LogU.i("ConfigChangeImpl", "onClick trackManuallyResetDialogOk");
                G4.a.c(167, "reset_params_click", Boolean.TRUE);
                return;
            case 1:
                ((CaptureModule) this.b).getLiveShotManager().v(false);
                return;
            case 2:
                X3.c.impl().ifPresent(new C0690h1((b0.U0) this.b, z7 ? 1 : 0));
                return;
            case 3:
                if (Z.a.i().g("pref_ambient_light_desc_tip_enable", false)) {
                    ((V3.c1) this.b).alertAmbientLightTip(true);
                    com.android.camera.data.data.v.l0(false);
                    return;
                }
                return;
            case 4:
                FragmentLiveReview fragmentLiveReview = (FragmentLiveReview) this.b;
                b.a aVar = fragmentLiveReview.b;
                if (aVar != null) {
                    aVar.release();
                    fragmentLiveReview.b.i(null);
                    fragmentLiveReview.b = null;
                }
                ArrayList arrayList3 = fragmentLiveReview.e;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                fragmentLiveReview.yh(0);
                fragmentLiveReview.f18780h.setBackgroundColor(0);
                fragmentLiveReview.f18778g.setVisibility(8);
                fragmentLiveReview.f18778g.removeCallbacks(fragmentLiveReview.f18769a);
                return;
            case 5:
                final WmGalleryPreference wmGalleryPreference = (WmGalleryPreference) this.b;
                wmGalleryPreference.getClass();
                C3012E c3012e = C3012E.f26691a;
                if (!C3012E.f()) {
                    wmGalleryPreference.i();
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                List<C3009B> listH = c3012e.h();
                if (listH != null) {
                    ArrayList arrayList4 = (ArrayList) listH;
                    if (!arrayList4.isEmpty()) {
                        int i18 = 0;
                        while (i18 < arrayList4.size()) {
                            C3009B c3009b = (C3009B) arrayList4.get(i18);
                            Context context = wmGalleryPreference.f15108c;
                            View viewInflate = LayoutInflater.from(context).inflate(R.layout.env, viewGroup);
                            if (i18 == 0) {
                                viewInflate.setPadding(viewInflate.getPaddingLeft(), C3294f.b(18.0f), viewInflate.getPaddingRight(), viewInflate.getPaddingBottom());
                            }
                            TextView textView = (TextView) viewInflate.findViewById(R.id.watermark_group_name);
                            ((HorizontalScrollView) viewInflate.findViewById(R.id.type_scroll_view)).setContentDescription(c3009b.b());
                            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.watermark_items_container);
                            textView.setText(c3009b.b());
                            int i19 = i16;
                            int i20 = i19;
                            for (final com.xiaomi.cam.watermark.b bVar : c3009b.b) {
                                String strB = c3009b.b();
                                final View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.eo9, linearLayout, z7);
                                final WatermarkItemCheckBox watermarkItemCheckBox = (WatermarkItemCheckBox) viewInflate2.findViewById(R.id.watermark_style_item_cb);
                                final ImageView imageView = (ImageView) viewInflate2.findViewById(R.id.watermark_select_edit_iv);
                                ArrayList arrayList5 = arrayList4;
                                final ImageView imageView2 = (ImageView) viewInflate2.findViewById(R.id.watermark_style_item_image);
                                LinearLayout linearLayout2 = linearLayout;
                                viewInflate2.setTag(bVar.G());
                                TextView textView2 = textView;
                                View view = viewInflate;
                                viewInflate2.setContentDescription(wmGalleryPreference.getContext().getString(R.string.gww, strB, Integer.valueOf(i19)));
                                imageView2.setImageBitmap((Bitmap) wmGalleryPreference.f15117n.get(bVar.z()));
                                wmGalleryPreference.f15118o.put(bVar.z(), viewInflate2);
                                final boolean zD = L9.r.d(bVar);
                                C3012E c3012e2 = C3012E.f26691a;
                                if (!C3012E.f() || zD) {
                                    z4 = false;
                                } else {
                                    if (wmGalleryPreference.f15106Z) {
                                        viewInflate2.setAlpha(0.4f);
                                    } else {
                                        viewInflate2.setAlpha(0.3f);
                                    }
                                    z4 = true;
                                }
                                if (C3012E.d().equals(bVar.z())) {
                                    wmGalleryPreference.f15110g = viewInflate2;
                                    watermarkItemCheckBox.setChecked(true);
                                    wmGalleryPreference.f15113j = i18;
                                    wmGalleryPreference.f15112i = strB;
                                    wmGalleryPreference.f15114k = i19;
                                    str = strB;
                                    viewInflate2.setContentDescription(wmGalleryPreference.getContext().getString(R.string.gwv, strB, Integer.valueOf(i19)));
                                    imageView.setVisibility(0);
                                    wmGalleryPreference.f15111h = watermarkItemCheckBox;
                                    wmGalleryPreference.f15116m = imageView;
                                } else {
                                    str = strB;
                                }
                                final String str2 = str;
                                final int i21 = i19;
                                long j10 = jCurrentTimeMillis;
                                int i22 = i18;
                                Context context2 = context;
                                viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: I2.g
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        WmGalleryFragment wmGalleryFragment;
                                        WmGalleryPreference wmGalleryPreference2 = wmGalleryPreference;
                                        wmGalleryPreference2.getClass();
                                        C3012E c3012e3 = C3012E.f26691a;
                                        if (C3012E.f() && zD) {
                                            WatermarkItemCheckBox watermarkItemCheckBox2 = watermarkItemCheckBox;
                                            boolean z12 = watermarkItemCheckBox2.f26643a;
                                            com.xiaomi.cam.watermark.b bVar2 = bVar;
                                            if (z12 && (wmGalleryFragment = wmGalleryPreference2.d) != null) {
                                                wmGalleryFragment.f14555Y = true;
                                                Intent intent = new Intent(wmGalleryFragment.getActivity(), (Class<?>) WmSettingActivity.class);
                                                intent.putExtra("from_where", BasePreferenceFragment.f14552Z);
                                                intent.putExtra("target_tag", WmSettingFragment.class.getName());
                                                FragmentActivity activity = wmGalleryFragment.getActivity();
                                                if (C1116f.n(activity != null ? activity.getIntent() : null)) {
                                                    C1116f.w(intent, true);
                                                }
                                                if (C2802g.e()) {
                                                    Log.d("WmGalleryFragment", "isOnSecureLockScreen", new Object[0]);
                                                    FragmentActivity fragmentActivityRequireActivity = wmGalleryFragment.requireActivity();
                                                    kotlin.jvm.internal.l.e(fragmentActivityRequireActivity, "requireActivity(...)");
                                                    Single<Boolean> singleB = C2802g.b(fragmentActivityRequireActivity);
                                                    G3.d dVar = new G3.d(new C0885b(0, wmGalleryFragment, intent), 1);
                                                    final C0886c c0886c = new C0886c(0);
                                                    kotlin.jvm.internal.l.c(singleB.subscribe(dVar, new Consumer() { // from class: I2.d
                                                        @Override // io.reactivex.functions.Consumer
                                                        public final void accept(Object obj) {
                                                            int i23 = WmGalleryFragment.f15097i0;
                                                            c0886c.invoke(obj);
                                                        }
                                                    }));
                                                } else {
                                                    Log.d("WmGalleryFragment", "WmGalleryFragment->startActivity->go to WmSettingFragment", new Object[0]);
                                                    wmGalleryFragment.startActivity(intent);
                                                }
                                                G4.a.b(bVar2.l().f28812c.a(), "attr_goto_watermark_edit");
                                                return;
                                            }
                                            WatermarkItemCheckBox watermarkItemCheckBox3 = wmGalleryPreference2.f15111h;
                                            if (watermarkItemCheckBox3 != null) {
                                                watermarkItemCheckBox3.setChecked(false);
                                                ((View) wmGalleryPreference2.f15111h.getParent()).setContentDescription(wmGalleryPreference2.getContext().getString(R.string.gww, wmGalleryPreference2.f15112i, Integer.valueOf(wmGalleryPreference2.f15114k)));
                                            }
                                            ImageView imageView3 = wmGalleryPreference2.f15116m;
                                            if (imageView3 != null) {
                                                imageView3.setVisibility(4);
                                            }
                                            C3012E.q(bVar2.z());
                                            G4.a.b(bVar2.l().f28812c.a(), "attr_select_watermark");
                                            Log.d("WmGalleryPreference", "watermark item onClick -> item name:" + bVar2.G() + ", id:" + bVar2.z(), new Object[0]);
                                            c3012e3.a().H();
                                            wmGalleryPreference2.f15115l = imageView2;
                                            watermarkItemCheckBox2.setChecked(true);
                                            Context context3 = wmGalleryPreference2.getContext();
                                            int i23 = i21;
                                            Integer numValueOf = Integer.valueOf(i23);
                                            String str3 = str2;
                                            viewInflate2.setContentDescription(context3.getString(R.string.gwv, str3, numValueOf));
                                            wmGalleryPreference2.f15111h = watermarkItemCheckBox2;
                                            wmGalleryPreference2.f15112i = str3;
                                            wmGalleryPreference2.f15114k = i23;
                                            ImageView imageView4 = imageView;
                                            imageView4.setVisibility(0);
                                            wmGalleryPreference2.f15116m = imageView4;
                                        }
                                    }
                                });
                                linearLayout2.addView(viewInflate2);
                                Log.d("WmGalleryPreference", "addWatermarkItem success -> item name:" + bVar.G() + ", id:" + bVar.z(), new Object[0]);
                                if (!z4) {
                                    i20 = 0;
                                }
                                i19 = i21 + 1;
                                textView = textView2;
                                linearLayout = linearLayout2;
                                viewInflate = view;
                                jCurrentTimeMillis = j10;
                                i18 = i22;
                                context = context2;
                                z7 = false;
                                arrayList4 = arrayList5;
                            }
                            ArrayList arrayList6 = arrayList4;
                            long j11 = jCurrentTimeMillis;
                            int i23 = i18;
                            TextView textView3 = textView;
                            View view2 = viewInflate;
                            if (wmGalleryPreference.f15106Z) {
                                if (i20 != 0) {
                                    textView3.setAlpha(0.4f);
                                }
                            } else if (i20 != 0) {
                                textView3.setAlpha(0.3f);
                            }
                            LinearLayout linearLayout3 = wmGalleryPreference.f15107a;
                            if (linearLayout3 != null) {
                                linearLayout3.addView(view2);
                            }
                            Log.d("WmGalleryPreference", "addWatermarkGroup success -> group name:".concat(c3009b.b()), new Object[0]);
                            i18 = i23 + 1;
                            i16 = 1;
                            z7 = false;
                            arrayList4 = arrayList6;
                            jCurrentTimeMillis = j11;
                            viewGroup = null;
                        }
                        Log.d("WmGalleryPreference", C0594m2.d(jCurrentTimeMillis, new StringBuilder("showCloudWatermark: cost time -> ")), new Object[z7 ? 1 : 0]);
                    }
                }
                LinearLayout linearLayout4 = wmGalleryPreference.f15107a;
                if (linearLayout4 != null) {
                    linearLayout4.getViewTreeObserver().addOnGlobalLayoutListener(new I2.j(wmGalleryPreference));
                }
                wmGalleryPreference.f15125w.quitSafely();
                return;
            case 6:
                L3.l lVar = (L3.l) this.b;
                lVar.getClass();
                LogP.i("PerformanceManager", "traceStart");
                lVar.f4743k.c();
                return;
            case 7:
                C0951s c0951s = (C0951s) this.b;
                c0951s.f5549p.lock();
                try {
                    c0951s.f5550q = false;
                    c0951s.f5540g = null;
                    c0951s.f5549p.unlock();
                    a.C0042a c0042a = Ge.a.f3097a;
                    c0951s.e = c0042a;
                    c0951s.f5539f = c0042a;
                    LogRE.d("PreviewRenderer", "removePreviewSurface");
                    return;
                } catch (Throwable th2) {
                    c0951s.f5549p.unlock();
                    throw th2;
                }
            case 8:
                ((FragmentVlogProProcess) this.b).f19098k0.setVisibility(0);
                return;
            case 9:
                Oc.c cVar2 = (Oc.c) this.b;
                if (cVar2.m()) {
                    Log.d(cVar2.f6199a, "startPlayer: ", new Object[0]);
                    XmsTimeline xmsTimeline = a.C0103a.f8632a.e;
                    if (xmsTimeline.getStatus() == 0) {
                        XmsContext.getInstance().playTimeline(xmsTimeline);
                    } else {
                        XmsContext.getInstance().resume(xmsTimeline);
                    }
                    cVar2.b.updateState(9);
                    return;
                }
                return;
            case 10:
                Bg.l.u(CameraSchedulers.sMainThreadScheduler, new X3(Ti.b.d(FragmentLiveBaseMusic.this.f19197k.b != null ? r0.getCurrentPosition() : 0), i14));
                return;
            case 11:
                FragmentLiveBaseMusic.a aVar2 = ((Qc.x) this.b).f8090f;
                if (aVar2 != null) {
                    Log.d(FragmentLiveBaseMusic.this.Zc(), "onPrepared: ", new Object[0]);
                    return;
                }
                return;
            case 12:
                ((Ti.a) this.b).a(201);
                return;
            case 13:
                ((DoubleSlideSeekBar) this.b).invalidate();
                return;
            case 14:
                LogU.i(((FragmentDollyZoomProcess) this.b).TAG, "showShareSheet onClick negative");
                return;
            case 15:
                ((ProRecModule) this.b).lambda$setOrientationParameter$13();
                return;
            case 16:
                ((StreetModule) this.b).lambda$onCaptureStart$6();
                return;
            case 17:
                ((FragmentBottomIntentDone) this.b).f13324h.performLongClick();
                return;
            case 18:
                BaseBeautyMakeupFragment baseBeautyMakeupFragment = (BaseBeautyMakeupFragment) this.b;
                if (baseBeautyMakeupFragment.isAdded()) {
                    if (Xb.I.b(baseBeautyMakeupFragment.getContext())) {
                        baseBeautyMakeupFragment.f13566u.scroll(-1, 0);
                        return;
                    } else {
                        baseBeautyMakeupFragment.f13566u.scroll(1, 0);
                        return;
                    }
                }
                return;
            case 19:
                ((FunModule) this.b).lambda$notifyFirstFrameArrived$2();
                return;
            case 20:
                ((TimeFreezeModule) this.b).onReviewDoneClicked();
                return;
            case 21:
                ((VideoBase) this.b).lambda$exitSavePowerMode$6();
                return;
            case 22:
                ((FragmentCineManually) this.b).lambda$notifyDataSetChange$29();
                return;
            case 23:
                ((SearchView) this.b).show();
                return;
            case 24:
                ((ImageReceiverExecutor) this.b).lambda$start$0();
                return;
            case 25:
                IDMBase$mConnection$1.m41onNullBinding$lambda6((IDMBase) this.b);
                return;
            case 26:
                LogU.i(((FragmentVVProcess) this.b).TAG, "showReverseConfirmDialog onClick negative");
                return;
            case 27:
                int i24 = FilterSortView2.TabView.f25795k;
                ((FilterSortView2.TabView) this.b).getClass();
                return;
            case 28:
                ((CosmeticMirrorModule) this.b).startPreview();
                return;
            default:
                FragmentManually fragmentManually = (FragmentManually) this.b;
                RecyclerView recyclerView = fragmentManually.f14312c;
                if (recyclerView == null || recyclerView.getAdapter() == null) {
                    return;
                }
                fragmentManually.f14312c.getAdapter().notifyDataSetChanged();
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ F(Object obj, int i10) {
        this.f463a = i10;
        this.b = obj;
    }
}

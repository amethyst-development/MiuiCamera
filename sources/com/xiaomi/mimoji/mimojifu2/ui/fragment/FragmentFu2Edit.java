package com.xiaomi.mimoji.mimojifu2.ui.fragment;

import A.C0577j0;
import A.C0628t2;
import A.E1;
import A.N2;
import A.Y0;
import Dd.d;
import Jg.i;
import K4.h;
import K4.k;
import S3.g;
import Tc.v;
import V3.InterfaceC1065d0;
import V3.Y;
import Wc.c;
import Xb.I;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import ce.C1440a;
import ce.C1441b;
import ce.l;
import com.android.camera.R;
import com.android.camera.features.mode.capture.j;
import com.android.camera.features.mode.capture.p;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.fragment.s;
import com.android.camera.log.LogU;
import com.android.camera2.compat.theme.custom.mm.top.C1615j;
import com.android.camera2.compat.theme.custom.mm.top.C1638v;
import com.faceunity.core.avatar.avatar.AnimationGraph;
import com.faceunity.core.avatar.avatar.TransForm;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.avatar.scene.Camera;
import com.faceunity.core.avatar.scene.CameraAnimation;
import com.faceunity.core.avatar.scene.CameraAnimationGraph;
import com.faceunity.core.avatar.scene.ProcessorConfig;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FUCoordinate3DData;
import com.faceunity.toolbox.async.FUSerialScheduler;
import com.faceunity.toolbox.media.FUMediaUtils;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.iqiyi.android.qigsaw.core.common.SplitElfFile;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget.CustomCategoryLinearLayout;
import com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget.ScaleGLTextureView;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseListAdapter;
import com.xiaomi.mimoji.mimojifu2.ui.adapter.BaseViewHolder;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import de.InterfaceC2240a;
import de.InterfaceC2241b;
import fe.C2591b;
import fe.C2593d;
import fe.C2595f;
import fe.C2596g;
import io.reactivex.Completable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import miuix.appcompat.app.AlertDialog;
import org.json.JSONException;
import org.json.JSONObject;
import s0.C3294f;
import xd.C3635a;
import zd.e;
import zd.f;

/* JADX INFO: loaded from: classes6.dex */
public class FragmentFu2Edit extends BaseFragment implements View.OnClickListener, Y, InterfaceC2240a, InterfaceC2241b {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public LinearLayout f19522V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public boolean f19523W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f19524Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public boolean f19525Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f19526a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f19527a0;
    public d b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public Bitmap f19528b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ScaleGLTextureView f19529c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public Button f19530c0;
    public CustomCategoryLinearLayout d;
    public RecyclerView e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public BaseListAdapter<f> f19533f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LinearLayout f19540l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public TextView f19542n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f19543o;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public zd.d f19546r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public v f19547s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f19548t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f19549u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public AlertDialog f19550w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public LinearLayout f19551x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public RelativeLayout f19552y;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap<String, BaseListAdapter<e>> f19535g = new HashMap<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final CompositeDisposable f19536h = new CompositeDisposable();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap<String, Integer> f19537i = new HashMap<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final HashMap<Integer, Integer> f19538j = new HashMap<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f19539k = 203;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f19541m = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f19544p = true;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f19545q = true;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final C0577j0 f19531d0 = new C0577j0(this, 6);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final a f19532e0 = new a();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final b f19534f0 = new b();

    public class a {
        public a() {
        }

        public final void a(int i10, @NonNull zd.d dVar) throws JSONException {
            FragmentFu2Edit fragmentFu2Edit = FragmentFu2Edit.this;
            zd.d dVar2 = fragmentFu2Edit.f19546r;
            if (dVar2 == null || !dVar.f30765a.equals(dVar2.f30765a)) {
                fragmentFu2Edit.d.setNeedShake(true);
                fragmentFu2Edit.f19546r = dVar;
                fragmentFu2Edit.f19538j.put(Integer.valueOf(fragmentFu2Edit.f19541m), Integer.valueOf(i10));
                fragmentFu2Edit.f19526a.b(dVar);
            }
        }
    }

    public class b {
        public b() {
        }
    }

    public static void ud() {
        String str = C3635a.f30146a;
        Gd.d dVar = Gd.d.f3091h;
        C3635a.a(dVar.i("config/editor_config.json"), dVar.i("config/color.json"), dVar.i(i.n()));
        String recordJson = dVar.i("others/capture_config.json");
        kotlin.jvm.internal.l.f(recordJson, "recordJson");
        String strV = i.v(recordJson);
        kotlin.jvm.internal.l.e(strV, "mappingToAbsolutePaths(...)");
        C3635a.d = strV;
        String controlBundle = dVar.j(Id.b.f3749a);
        String configBundle = dVar.f();
        kotlin.jvm.internal.l.f(controlBundle, "controlBundle");
        kotlin.jvm.internal.l.f(configBundle, "configBundle");
        C3635a.e = controlBundle;
        C3635a.f30148f = configBundle;
        C3635a.f30150h.addAll(Arrays.asList(Id.a.e));
    }

    public static void wc(FragmentFu2Edit fragmentFu2Edit) {
        if (fragmentFu2Edit.f19548t) {
            return;
        }
        fragmentFu2Edit.f19548t = true;
        int i10 = fragmentFu2Edit.f19539k;
        if (i10 == 203) {
            fragmentFu2Edit.f19542n.setText(R.string.fwu);
            fragmentFu2Edit.f19549u = 2;
        } else if (i10 == 201) {
            fragmentFu2Edit.f19543o.setEnabled(true);
            fragmentFu2Edit.f19543o.setTextColor(fragmentFu2Edit.getResources().getColor(R.color.white, null));
        }
    }

    public final void Ac(ArrayList arrayList) {
        this.f19535g.clear();
        this.f19537i.clear();
        BaseListAdapter<f> baseListAdapter = this.f19533f;
        ArrayList arrayList2 = baseListAdapter.f19515a;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        baseListAdapter.notifyDataSetChanged();
    }

    public final void Gd(BaseViewHolder baseViewHolder, zd.b bVar) {
        ImageView imageView = (ImageView) baseViewHolder.getView(R.id.iv_loading);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.a9);
        if (bVar == zd.b.b) {
            imageView.startAnimation(animationLoadAnimation);
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
            imageView.clearAnimation();
        }
    }

    public final void Td() {
        if (getActivity() == null) {
            return;
        }
        AlertDialog alertDialog = this.f19550w;
        if (alertDialog != null) {
            alertDialog.dismiss();
            this.f19550w = null;
        }
        AlertDialog.a aVar = new AlertDialog.a(getActivity());
        int i10 = this.f19549u;
        aVar.o(getString(i10 != 1 ? i10 != 2 ? i10 != 3 ? -1 : R.string.fv1 : R.string.fv2 : R.string.fv3));
        aVar.d(true);
        aVar.B(R.string.fuk, new C2596g(this));
        aVar.s(R.string.fu2, new C2595f(this));
        this.f19550w = aVar.L();
    }

    public final void Zc() {
        int i10 = this.f19549u;
        if (i10 == 1) {
            Yc.f.impl().ifPresent(new j(29));
            if (this.f19523W) {
                InterfaceC1065d0.impl().ifPresent(new Wc.a(28));
                return;
            } else {
                InterfaceC1065d0.impl().ifPresent(new C1638v(4));
                return;
            }
        }
        if (i10 == 3 || i10 == 2) {
            requireActivity().runOnUiThread(new c(4));
            InterfaceC1065d0.impl().ifPresent(new p(26));
        }
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    public final void configFragmentData(T.b bVar) {
        super.configFragmentData(bVar);
        bVar.a(1, new int[0]);
        bVar.a(6, new int[0]);
        bVar.a(11, new int[0]);
        bVar.a(5, new int[0]);
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    /* JADX INFO: renamed from: getFragmentId */
    public final int getB() {
        return SplitElfFile.SectionHeader.SHN_ABS;
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final int getLayoutResourceId() {
        return R.layout.ec7;
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2
    @NonNull
    public final String getLogTag() {
        return "MIMOJI_FragmentFu2Edit";
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.avatar.AnimationGraph.setAnimationGraphAndLogic$default(com.faceunity.core.avatar.avatar.AnimationGraph, java.lang.String, java.lang.String, boolean, int, java.lang.Object):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.avatar.TransForm.setPosition$default(com.faceunity.core.avatar.avatar.TransForm, com.faceunity.core.entity.FUCoordinate3DData, boolean, int, java.lang.Object):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.scene.Camera.setEnableRenderCamera$default(com.faceunity.core.avatar.scene.Camera, boolean, boolean, int, java.lang.Object):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.scene.CameraAnimationGraph.setAnimationGraphParam$default(com.faceunity.core.avatar.scene.CameraAnimationGraph, java.lang.String, float, boolean, int, java.lang.Object):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.scene.ProcessorConfig.setEnableDynamicBone$default(com.faceunity.core.avatar.scene.ProcessorConfig, boolean, boolean, int, java.lang.Object):void */
    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v3, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.AbstractFragment
    public final void initView(@NonNull View view) {
        super.initView(view);
        this.f19525Z = I.b(getContext());
        this.f19547s = (v) Z.a.d().a(v.class);
        this.f19526a = new l(this);
        this.f19529c = (ScaleGLTextureView) view.findViewById(R.id.gl_texture_view);
        this.f19540l = (LinearLayout) view.findViewById(R.id.master_category);
        this.d = (CustomCategoryLinearLayout) view.findViewById(R.id.minor_category_view);
        this.e = (RecyclerView) view.findViewById(R.id.sub_category_view);
        this.f19551x = (LinearLayout) view.findViewById(R.id.operate_select_layout);
        this.f19552y = (RelativeLayout) view.findViewById(R.id.rv_navigation_layout);
        this.f19522V = (LinearLayout) view.findViewById(R.id.subcategory_layout);
        this.f19530c0 = (Button) view.findViewById(R.id.btn_create_emoticon);
        Button button = (Button) view.findViewById(R.id.btn_save_finish);
        this.f19542n = (TextView) view.findViewById(R.id.tv_back);
        this.f19543o = (TextView) view.findViewById(R.id.btn_confirm);
        this.f19542n.setOnClickListener(this);
        this.f19543o.setOnClickListener(this);
        this.f19530c0.setOnClickListener(this);
        button.setOnClickListener(this);
        byte b4 = 0;
        this.f19529c.setOpaque(false);
        l lVar = this.f19526a;
        lVar.getClass();
        d dVar = new d();
        lVar.f11813r = dVar;
        d.a(dVar, 720, 1280);
        d dVar2 = lVar.f11813r;
        String str = null;
        if (dVar2 == null) {
            kotlin.jvm.internal.l.n("mCustomRenderer");
            throw null;
        }
        dVar2.bindListener(lVar.f11820y);
        d dVar3 = lVar.f11813r;
        if (dVar3 == null) {
            kotlin.jvm.internal.l.n("mCustomRenderer");
            throw null;
        }
        this.b = dVar3;
        dVar3.bindGLTextureView(this.f19529c);
        CustomCategoryLinearLayout customCategoryLinearLayout = this.d;
        customCategoryLinearLayout.getClass();
        a listener = this.f19532e0;
        kotlin.jvm.internal.l.f(listener, "listener");
        customCategoryLinearLayout.f19501s = listener;
        this.f19523W = false;
        this.f19527a0 = false;
        M.i.g(R.color.btn_normal_pressed_dark, this.f19530c0);
        M.i.g(R.color.btn_primary_pressed_dark, button);
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.bfi);
        ViewGroup.LayoutParams layoutParams = this.f19530c0.getLayoutParams();
        layoutParams.width = dimensionPixelSize;
        this.f19530c0.setLayoutParams(layoutParams);
        ViewGroup.LayoutParams layoutParams2 = button.getLayoutParams();
        layoutParams2.width = dimensionPixelSize;
        button.setLayoutParams(layoutParams2);
        this.e.setPadding(this.e.getPaddingLeft(), this.e.getPaddingTop(), this.e.getPaddingRight(), C3294f.i());
        int i10 = this.f19547s.f8615p;
        Yc.f fVarA = Yc.f.a();
        if (fVarA == null) {
            InterfaceC1065d0.impl().ifPresent(new s(22, b4));
            return;
        }
        if (i10 == 201) {
            fVarA.Y0(4);
            ud();
            AvatarItem avatarItem = (AvatarItem) this.f19547s.a(1);
            l.f11798z = Gd.d.f3091h.e(avatarItem).clone();
            l.f11797B = avatarItem;
            this.f19539k = 201;
            this.f19542n.setText(R.string.fu2);
            this.f19543o.setEnabled(false);
            this.f19543o.setTextColor(getResources().getColor(R.color.white_alpha_30, null));
            this.f19549u = 3;
        } else if (i10 == 203) {
            fVarA.Y0(4);
            fVarA.sa(false);
            this.f19542n.setText(R.string.fwr);
            this.f19539k = 203;
            this.f19549u = 1;
        }
        if (C0628t2.f402f.d) {
            view.postDelayed(new E1(this, 29), 100L);
        }
        this.e.setHasFixedSize(true);
        this.e.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        RecyclerView.ItemAnimator itemAnimator = this.e.getItemAnimator();
        if (itemAnimator instanceof SimpleItemAnimator) {
            ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        }
        BaseListAdapter<f> baseListAdapter = new BaseListAdapter<>(new ArrayList(), new C2593d(this), R.layout.eh0);
        this.f19533f = baseListAdapter;
        this.e.setAdapter(baseListAdapter);
        l lVar2 = this.f19526a;
        lVar2.getClass();
        C0577j0 updateListener = this.f19531d0;
        kotlin.jvm.internal.l.f(updateListener, "updateListener");
        b dynamicListener = this.f19534f0;
        kotlin.jvm.internal.l.f(dynamicListener, "dynamicListener");
        FULogger.i("KIT_EditorViewModel", new H9.a(5));
        lVar2.f11805j = updateListener;
        lVar2.f11808m = dynamicListener;
        Ed.c cVar = new Ed.c();
        lVar2.b = cVar;
        lVar2.f11804i = new Bd.c(cVar);
        Ed.c cVar2 = lVar2.b;
        if (cVar2 == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        lVar2.f11800c = new Ed.b(cVar2);
        Ed.c cVar3 = lVar2.b;
        if (cVar3 == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        lVar2.d = new Ed.d(cVar3);
        lVar2.e = new Ad.c();
        Avatar avatar = l.f11798z;
        kotlin.jvm.internal.l.c(avatar);
        Avatar avatar2 = avatar.clone();
        kotlin.jvm.internal.l.f(avatar2, "avatar");
        int i11 = 2;
        Scene scene = new Scene(new FUBundleData(C3635a.f30148f, null, null, null, 14, null), str, i11, null == true ? 1 : 0);
        ProcessorConfig.setEnableDynamicBone$default(scene.processorConfig, false, false, 2, null);
        if (FUVerifyUtils.isNotBlank("") && FUVerifyUtils.isNotBlank("")) {
            AnimationGraph.setAnimationGraphAndLogic$default(avatar2.animationGraph, "", "", false, 4, null);
        }
        com.faceunity.core.avatar.avatar.Animation.removeAllAnimations$default(avatar2.animation, false, 1, null);
        Gd.d dVar4 = Gd.d.f3091h;
        FUBundleData component = avatar2.getComponent("age");
        String strG = Ed.c.g(dVar4.c(component != null ? component.getPath() : null));
        JSONObject jSONObjectOptJSONObject = cVar3.f2236k.optJSONObject(strG.concat("light"));
        String strOptString = jSONObjectOptJSONObject == null ? null : jSONObjectOptJSONObject.optString("icon");
        JSONObject jSONObjectOptJSONObject2 = cVar3.f2236k.optJSONObject(strG.concat("animation"));
        String strOptString2 = jSONObjectOptJSONObject2 == null ? null : jSONObjectOptJSONObject2.optString("icon");
        if (FUVerifyUtils.isNotBlank(strOptString)) {
            kotlin.jvm.internal.l.c(strOptString);
            Scene.setLightingBundle$default(scene, new FUBundleData(strOptString, null, null, null, 14, null), false, 2, null);
        }
        Scene.setEnableShadow$default(scene, true, false, 2, null);
        CameraAnimationGraph.setAnimationGraphParam$default(scene.cameraAnimationGraph, "BaseBlendNodeBlendTime0", 0.0f, false, 4, (Object) null);
        Camera.setEnableRenderCamera$default(scene.camera, false, false, 2, null);
        if (FUVerifyUtils.isNotBlank(strOptString2)) {
            com.faceunity.core.avatar.avatar.Animation animation = avatar2.animation;
            kotlin.jvm.internal.l.c(strOptString2);
            com.faceunity.core.avatar.avatar.Animation.playAnimation$default(animation, new FUAnimationBundleData(strOptString2, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null), false, 2, (Object) null);
        }
        TransForm.setPosition$default(avatar2.transForm, new FUCoordinate3DData(0.0f, 0.0f, 0.0f), false, 2, null);
        TransForm.setRotate$default(avatar2.transForm, 0.0f, false, 2, null);
        Scene.addAvatar$default(scene, avatar2, null, false, 6, null);
        lVar2.f11810o = scene;
        Ed.d dVar5 = lVar2.d;
        if (dVar5 == null) {
            kotlin.jvm.internal.l.n("mSceneRepo");
            throw null;
        }
        Avatar avatar3 = l.f11798z;
        kotlin.jvm.internal.l.c(avatar3);
        Scene scene2 = new Scene(new FUBundleData(C3635a.f30148f, null, null, null, 14, null), null == true ? 1 : 0, i11, null == true ? 1 : 0);
        ProcessorConfig.setEnableDynamicBone$default(scene2.processorConfig, true, false, 2, null);
        if (FUVerifyUtils.isNotBlank("") && FUVerifyUtils.isNotBlank("")) {
            AnimationGraph.setAnimationGraphAndLogic$default(avatar3.animationGraph, "", "", false, 4, null);
        }
        com.faceunity.core.avatar.avatar.Animation.removeAllAnimations$default(avatar3.animation, false, 1, null);
        FUBundleData component2 = avatar3.getComponent("age");
        int iC = dVar4.c(component2 != null ? component2.getPath() : null);
        Ed.c cVar4 = dVar5.f2237a;
        cVar4.getClass();
        String strG2 = Ed.c.g(iC);
        JSONObject jSONObjectOptJSONObject3 = cVar4.f2236k.optJSONObject(strG2.concat("light"));
        String strOptString3 = jSONObjectOptJSONObject3 == null ? null : jSONObjectOptJSONObject3.optString("preview");
        JSONObject jSONObjectOptJSONObject4 = cVar4.f2236k.optJSONObject(strG2.concat("animation"));
        String strOptString4 = jSONObjectOptJSONObject4 == null ? null : jSONObjectOptJSONObject4.optString("preview");
        if (FUVerifyUtils.isNotBlank(strOptString3)) {
            kotlin.jvm.internal.l.c(strOptString3);
            Scene.setLightingBundle$default(scene2, new FUBundleData(strOptString3, null, null, null, 14, null), false, 2, null);
        }
        Scene.setEnableShadow$default(scene2, true, false, 2, null);
        CameraAnimationGraph.setAnimationGraphParam$default(scene2.cameraAnimationGraph, "BaseBlendNodeBlendTime0", 0.0f, false, 4, (Object) null);
        if (FUVerifyUtils.isNotBlank(strOptString4)) {
            com.faceunity.core.avatar.avatar.Animation animation2 = avatar3.animation;
            kotlin.jvm.internal.l.c(strOptString4);
            com.faceunity.core.avatar.avatar.Animation.playAnimation$default(animation2, new FUAnimationBundleData(strOptString4, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null), false, 2, (Object) null);
        }
        Scene.addAvatar$default(scene2, avatar3, null, false, 6, null);
        lVar2.f11809n = scene2;
        Ed.b bVar = lVar2.f11800c;
        if (bVar == null) {
            kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
            throw null;
        }
        Avatar avatar4 = l.f11798z;
        kotlin.jvm.internal.l.c(avatar4);
        bVar.a(avatar4);
        Ed.c cVar5 = lVar2.b;
        if (cVar5 == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        final ArrayList<zd.c> arrayList = cVar5.f2230c;
        final FragmentFu2Edit fragmentFu2Edit = lVar2.f11799a;
        if (!arrayList.isEmpty()) {
            fragmentFu2Edit.f19540l.setVisibility(0);
            for (final int i12 = 0; i12 < arrayList.size(); i12++) {
                ImageView imageView = new ImageView(fragmentFu2Edit.getContext());
                imageView.setLayoutParams(new ViewGroup.LayoutParams(fragmentFu2Edit.getResources().getDimensionPixelOffset(R.dimen.bq9), fragmentFu2Edit.getResources().getDimensionPixelOffset(R.dimen.bq9)));
                final zd.c cVar6 = arrayList.get(i12);
                if (i12 == fragmentFu2Edit.f19541m) {
                    Bitmap bitmapLoadBitmap = FUMediaUtils.loadBitmap(fragmentFu2Edit.requireContext(), cVar6.d);
                    if (bitmapLoadBitmap != null) {
                        imageView.setImageBitmap(bitmapLoadBitmap);
                    }
                } else {
                    Bitmap bitmapLoadBitmap2 = FUMediaUtils.loadBitmap(fragmentFu2Edit.requireContext(), cVar6.f30764c);
                    if (bitmapLoadBitmap2 != null) {
                        imageView.setImageBitmap(bitmapLoadBitmap2);
                    }
                }
                imageView.setOnClickListener(new View.OnClickListener() { // from class: fe.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FragmentFu2Edit fragmentFu2Edit2 = this.f22148a;
                        int i13 = fragmentFu2Edit2.f19541m;
                        int i14 = i12;
                        if (i13 == i14) {
                            return;
                        }
                        fragmentFu2Edit2.d.setNeedShake(false);
                        int i15 = fragmentFu2Edit2.f19541m;
                        ArrayList arrayList2 = arrayList;
                        String str2 = ((zd.c) arrayList2.get(i15)).f30764c;
                        ImageView imageView2 = (ImageView) fragmentFu2Edit2.f19540l.getChildAt(fragmentFu2Edit2.f19541m);
                        Bitmap bitmapLoadBitmap3 = FUMediaUtils.loadBitmap(fragmentFu2Edit2.requireContext(), str2);
                        if (bitmapLoadBitmap3 != null) {
                            imageView2.setImageBitmap(bitmapLoadBitmap3);
                        }
                        String str3 = cVar6.d;
                        ImageView imageView3 = (ImageView) fragmentFu2Edit2.f19540l.getChildAt(i14);
                        Bitmap bitmapLoadBitmap4 = FUMediaUtils.loadBitmap(fragmentFu2Edit2.requireContext(), str3);
                        if (bitmapLoadBitmap4 != null) {
                            imageView3.setImageBitmap(bitmapLoadBitmap4);
                        }
                        fragmentFu2Edit2.f19541m = i14;
                        fragmentFu2Edit2.f19538j.put(Integer.valueOf(i14), 0);
                        fragmentFu2Edit2.f19526a.a((zd.c) arrayList2.get(i14));
                    }
                });
                imageView.setContentDescription(fragmentFu2Edit.getString(cVar6.f30763a.equals(TtmlNode.TAG_HEAD) ? R.string.f1r : R.string.f1u));
                fragmentFu2Edit.f19540l.addView(imageView);
            }
            fragmentFu2Edit.f19526a.a(arrayList.get(0));
        }
        Ed.c cVar7 = lVar2.b;
        if (cVar7 == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        JSONObject jSONObject = cVar7.f2236k;
        String str2 = C3635a.f30146a;
        if (jSONObject.has("animation_engine")) {
            if (lVar2.f11800c == null) {
                kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
                throw null;
            }
            Scene scene3 = lVar2.f11809n;
            if (scene3 == null) {
                kotlin.jvm.internal.l.n("mPreviewScene");
                throw null;
            }
            Avatar avatarB = Ed.b.b(scene3);
            if (avatarB != null) {
                Ed.c cVar8 = lVar2.b;
                if (cVar8 == null) {
                    kotlin.jvm.internal.l.n("mEditorSourceRepo");
                    throw null;
                }
                ArrayList arrayListD = cVar8.d();
                Ed.c cVar9 = lVar2.b;
                if (cVar9 == null) {
                    kotlin.jvm.internal.l.n("mEditorSourceRepo");
                    throw null;
                }
                HashMap<String, List<FUAnimationBundleData>> mapE = cVar9.e();
                Ed.c cVar10 = lVar2.b;
                if (cVar10 == null) {
                    kotlin.jvm.internal.l.n("mEditorSourceRepo");
                    throw null;
                }
                ArrayList<String> arrayListF = cVar10.f();
                yd.c cVar11 = new yd.c(avatarB);
                cVar11.a(arrayListD, mapE, arrayListF);
                lVar2.f11815t = cVar11;
                Iterator it = arrayListD.iterator();
                while (it.hasNext()) {
                    com.faceunity.core.avatar.avatar.Animation.addAnimation$default(avatarB.animation, (FUAnimationBundleData) it.next(), false, 2, (Object) null);
                }
            }
        }
        FULogger.i("KIT_EditorViewModel", new D9.b(6));
        this.f19529c.setOnTouchListener(new C2591b(this));
    }

    @Override // V3.Y
    public final boolean onBackEvent(int i10) {
        if (!this.f19547s.d() || i10 != 1) {
            return false;
        }
        Td();
        return true;
    }

    @Override // android.view.View.OnClickListener
    @SuppressLint({"NonConstantResourceId"})
    public final void onClick(View view) throws InterruptedException {
        com.faceunity.core.avatar.avatar.Animation animation;
        switch (view.getId()) {
            case R.id.btn_confirm /* 2131427600 */:
                this.f19549u = 3;
                this.f19527a0 = true;
                l lVar = this.f19526a;
                Scene scene = lVar.f11809n;
                if (scene == null) {
                    kotlin.jvm.internal.l.n("mPreviewScene");
                    throw null;
                }
                CameraAnimation.setAnimation$default(scene.cameraAnimation, new FUAnimationBundleData("pta/camera/adult/cam_huanxing.bundle", null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null), false, 2, null);
                if (lVar.f11800c == null) {
                    kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
                    throw null;
                }
                Scene scene2 = lVar.f11809n;
                if (scene2 == null) {
                    kotlin.jvm.internal.l.n("mPreviewScene");
                    throw null;
                }
                Gd.d.f3091h.d = Ed.b.b(scene2);
                this.b.pauseRender();
                this.f19536h.add(Single.create(new N2(17)).subscribeOn(Schedulers.io()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Y0(this, 9)));
                return;
            case R.id.btn_create_emoticon /* 2131427602 */:
                this.f19524Y = true;
                this.b.pauseRender();
                return;
            case R.id.btn_save_finish /* 2131427605 */:
                this.f19530c0.setClickable(false);
                l lVar2 = this.f19526a;
                lVar2.getClass();
                FULogger.i("KIT_EditorViewModel", new K4.f(4));
                lVar2.f11814s = true;
                return;
            case R.id.tv_back /* 2131429612 */:
                LogU.i(this.TAG, "onClick: tv_back");
                if (this.f19549u != 2) {
                    Td();
                    return;
                }
                l lVar3 = this.f19526a;
                lVar3.getClass();
                Avatar avatar = l.f11796A;
                Avatar avatarClone = avatar != null ? avatar.clone() : null;
                l.f11798z = avatarClone;
                if (avatarClone != null && (animation = avatarClone.animation) != null) {
                    com.faceunity.core.avatar.avatar.Animation.playAnimation$default(animation, new FUAnimationBundleData("pta/animation/ani_xiaomi_huxi.bundle", null, null, true, null, 0, null, null, null, TypedValues.PositionType.TYPE_DRAWPATH, null), false, 2, (Object) null);
                }
                Scene scene3 = lVar3.f11809n;
                if (scene3 == null) {
                    kotlin.jvm.internal.l.n("mPreviewScene");
                    throw null;
                }
                scene3.getAvatars().get(0).animation.resetCurrentAnimation(false);
                Scene scene4 = lVar3.f11810o;
                if (scene4 == null) {
                    kotlin.jvm.internal.l.n("mDynamicScene");
                    throw null;
                }
                Avatar avatar2 = scene4.getAvatars().get(0);
                Avatar avatar3 = l.f11798z;
                scene4.replaceAvatar(avatar2, avatar3 != null ? avatar3.clone() : null, null, false);
                Scene scene5 = lVar3.f11809n;
                if (scene5 == null) {
                    kotlin.jvm.internal.l.n("mPreviewScene");
                    throw null;
                }
                scene5.replaceAvatar(scene5.getAvatars().get(0), l.f11798z, new Pd.a(lVar3), false);
                Ed.b bVar = lVar3.f11800c;
                if (bVar == null) {
                    kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
                    throw null;
                }
                Avatar avatar4 = l.f11798z;
                kotlin.jvm.internal.l.c(avatar4);
                bVar.a(avatar4);
                zd.d dVar = lVar3.f11816u;
                if (dVar != null) {
                    String str = dVar.f30765a;
                    FULogger.i("KIT_EditorViewModel", new C1440a(str, null));
                    C3635a.f30150h.contains(str);
                    lVar3.f11817v.put(str, "");
                }
                lVar3.f11799a.Ac(lVar3.f11803h);
                this.f19542n.setText(R.string.fwr);
                this.f19549u = 1;
                this.f19548t = false;
                return;
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.b.release();
        this.b = null;
        l lVar = this.f19526a;
        lVar.getClass();
        FULogger.i("KIT_EditorViewModel", new h(4));
        l.f11798z = null;
        lVar.f11805j = null;
        lVar.f11808m = null;
        Bd.c cVar = lVar.f11804i;
        if (cVar != null) {
            cVar.d.clear();
        }
        Cd.f fVar = lVar.f11807l;
        if (fVar != null) {
            fVar.a();
        }
        lVar.f11807l = null;
        super.onDestroy();
        if (this.f19523W) {
            return;
        }
        Yc.b.impl().ifPresent(new C1615j(9));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z4) throws InterruptedException {
        super.onHiddenChanged(z4);
        if (z4) {
            this.b.pauseRender();
        } else {
            this.b.resumeRender();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws InterruptedException {
        super.onPause();
        this.f19544p = true;
        if (this.f19547s.d()) {
            this.b.pauseRender();
        }
    }

    @Override // com.android.camera.fragment.BaseFragment, androidx.fragment.app.Fragment
    public final void onResume() throws JSONException {
        super.onResume();
        this.f19544p = false;
        if (this.f19547s.d()) {
            this.b.resumeRender();
            q2();
        }
        if (this.f19545q) {
            this.f19545q = false;
            return;
        }
        l lVar = this.f19526a;
        lVar.getClass();
        FULogger.i("KIT_EditorViewModel", new k(3));
        zd.d dVar = lVar.f11816u;
        if (dVar != null) {
            FULogger.i("KIT_EditorViewModel", new C9.a(dVar, 3));
            if (C3635a.f30150h.contains(dVar.f30765a)) {
                FULogger.i("KIT_EditorViewModel", new C1441b(0, dVar));
                ((FUSerialScheduler) lVar.f11806k.getValue()).execute(new Dd.c(4, lVar, dVar));
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.f19536h.clear();
    }

    @Override // com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, V3.InterfaceC1061b0
    public final void pendingShow() {
        d dVar;
        super.pendingShow();
        if (!isAdded() || (dVar = this.b) == null) {
            return;
        }
        dVar.resumeRender();
    }

    @Override // com.android.camera.fragment.BaseFragment, com.xiaomi.camera.base.ui.fragments.BaseFragmentV2, com.android.camera.fragment.InterfaceC1480a
    public final void provideAnimateElement(int i10, List<Completable> list, int i11) {
        super.provideAnimateElement(i10, list, i11);
        if (i11 == 4) {
            this.f19523W = true;
            Zc();
        }
    }

    @Override // de.InterfaceC2240a
    public final void q2() throws JSONException {
        if (this.f19527a0) {
            return;
        }
        ud();
        l lVar = this.f19526a;
        int i10 = this.f19541m;
        Ed.c cVar = lVar.b;
        if (cVar == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        cVar.j();
        Ed.b bVar = lVar.f11800c;
        if (bVar == null) {
            kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
            throw null;
        }
        Avatar avatar = l.f11798z;
        kotlin.jvm.internal.l.c(avatar);
        bVar.a(avatar);
        Ed.c cVar2 = lVar.b;
        if (cVar2 == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        zd.c cVar3 = cVar2.f2230c.get(i10);
        kotlin.jvm.internal.l.e(cVar3, "get(...)");
        lVar.a(cVar3);
        zd.d dVar = this.f19546r;
        if (dVar != null) {
            this.f19526a.b(dVar);
        }
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void register(S3.f fVar) {
        super.register(fVar);
        registerBackStack(this);
        ((g) fVar).a(InterfaceC2240a.class, this);
    }

    @Override // com.android.camera.fragment.AbstractFragment
    public final void unRegister(S3.f fVar) {
        super.unRegister(fVar);
        unRegisterBackStack(this);
        ((g) fVar).b(InterfaceC2240a.class, this);
    }
}

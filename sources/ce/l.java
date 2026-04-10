package ce;

import A.C0577j0;
import K4.r;
import K4.s;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.view.MutableLiveData;
import cc.C1439d;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.avatar.scene.CameraAnimation;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.entity.FUCoordinate3DData;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.toolbox.async.FUSerialScheduler;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.mimojifu2.faceunity.editor.widget.CustomCategoryLinearLayout;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONException;
import xd.C3635a;

/* JADX INFO: loaded from: classes6.dex */
public final class l {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static Avatar f11796A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static AvatarItem f11797B;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static Avatar f11798z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FragmentFu2Edit f11799a;
    public Ed.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Ed.b f11800c;
    public Ed.d d;
    public Ad.c e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public zd.c f11802g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Bd.c f11804i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C0577j0 f11805j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Cd.f f11807l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public FragmentFu2Edit.b f11808m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Scene f11809n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Scene f11810o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final FUSceneKit f11811p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11812q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Dd.d f11813r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile boolean f11814s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public yd.c f11815t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public zd.d f11816u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final HashMap<String, String> f11817v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final g f11818w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final h f11819x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Nf.j f11820y;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final MutableLiveData<Boolean> f11801f = new MutableLiveData<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList<zd.f> f11803h = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final We.n f11806k = Ag.a.w(new K4.g(3));

    public l(FragmentFu2Edit fragmentFu2Edit) {
        this.f11799a = fragmentFu2Edit;
        Ag.a.w(new Dd.a(this, 1));
        FURenderKit.INSTANCE.getInstance();
        this.f11811p = FUSceneKit.INSTANCE.getInstance();
        this.f11812q = true;
        this.f11817v = new HashMap<>();
        this.f11818w = new g();
        this.f11819x = new h(this);
        this.f11820y = new Nf.j(this);
    }

    public final void a(zd.c master) {
        kotlin.jvm.internal.l.f(master, "master");
        FULogger.i("KIT_EditorViewModel", new r(master, 1));
        Ed.c cVar = this.b;
        if (cVar == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        String str = master.f30763a;
        ArrayList<zd.d> arrayList = cVar.d.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        FragmentFu2Edit fragmentFu2Edit = this.f11799a;
        Integer num = fragmentFu2Edit.f19538j.get(Integer.valueOf(fragmentFu2Edit.f19541m));
        if (num == null) {
            num = 0;
        }
        final CustomCategoryLinearLayout customCategoryLinearLayout = fragmentFu2Edit.d;
        int iIntValue = num.intValue();
        customCategoryLinearLayout.getClass();
        ArrayList<zd.d> arrayList2 = customCategoryLinearLayout.f19500r;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        customCategoryLinearLayout.f19489g = -1;
        customCategoryLinearLayout.e = 0;
        if (iIntValue <= -1 || iIntValue >= arrayList.size()) {
            iIntValue = -1;
        }
        customCategoryLinearLayout.f19488f = iIntValue;
        if (customCategoryLinearLayout.getChildCount() > 0) {
            customCategoryLinearLayout.removeAllViews();
        }
        final int i10 = 0;
        for (zd.d dVar : arrayList2) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Xe.m.E();
                throw null;
            }
            TextView textView = new TextView(customCategoryLinearLayout.getContext());
            textView.setText(dVar.b);
            textView.setSingleLine();
            textView.setTextSize(0, customCategoryLinearLayout.f19487c);
            textView.setTextColor(customCategoryLinearLayout.b);
            textView.setGravity(16);
            int i12 = customCategoryLinearLayout.d;
            textView.setPadding(i12, 0, i12, 0);
            textView.setMaxLines(1);
            textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
            textView.setOnClickListener(new View.OnClickListener() { // from class: Fd.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    CustomCategoryLinearLayout customCategoryLinearLayout2 = customCategoryLinearLayout;
                    int i13 = customCategoryLinearLayout2.f19489g;
                    int i14 = i10;
                    if (i13 == i14) {
                        return;
                    }
                    C1439d.f().a();
                    customCategoryLinearLayout2.f19503u = false;
                    customCategoryLinearLayout2.c(i14, customCategoryLinearLayout2.f19491i);
                }
            });
            customCategoryLinearLayout.addView(textView);
            i10 = i11;
        }
        this.f11802g = master;
        if (this.f11800c == null) {
            kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
            throw null;
        }
        Scene scene = this.f11809n;
        if (scene == null) {
            kotlin.jvm.internal.l.n("mPreviewScene");
            throw null;
        }
        Avatar avatarB = Ed.b.b(scene);
        if (avatarB != null) {
            avatarB.transForm.setPosition(new FUCoordinate3DData(0.0f, 0.0f, 0.0f), false);
            avatarB.transForm.setRotate(0.0f, false);
        }
        if (!str.equals(TtmlNode.TAG_HEAD)) {
            yd.c cVar2 = this.f11815t;
            if (cVar2 != null) {
                cVar2.e();
                return;
            }
            return;
        }
        yd.c cVar3 = this.f11815t;
        if (cVar3 != null) {
            cVar3.d();
        }
        yd.c cVar4 = this.f11815t;
        if (cVar4 != null) {
            cVar4.c(new FUAnimationBundleData("pta/animation/ani_xiaomi_huxi.bundle", null, null, true, null, 0, null, null, null, TypedValues.PositionType.TYPE_DRAWPATH, null));
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.avatar.scene.CameraAnimation.setAnimation$default(com.faceunity.core.avatar.scene.CameraAnimation, com.faceunity.core.entity.FUAnimationBundleData, boolean, int, java.lang.Object):void */
    public final void b(zd.d minor) throws JSONException {
        int i10 = 0;
        kotlin.jvm.internal.l.f(minor, "minor");
        FULogger.i("KIT_EditorViewModel", new C1441b(1, minor));
        this.f11816u = minor;
        FULogger.i("KIT_EditorViewModel", new s(minor, 2));
        Ed.b bVar = this.f11800c;
        if (bVar == null) {
            kotlin.jvm.internal.l.n("mDataAnalyzeHelper");
            throw null;
        }
        int i11 = bVar.b;
        if (this.b == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        String strG = Ed.c.g(i11);
        String str = C3635a.f30146a;
        String string = minor.f30766c.getString(strG.concat("camera"));
        if (FUVerifyUtils.isNotBlank(string)) {
            Scene scene = this.f11809n;
            if (scene == null) {
                kotlin.jvm.internal.l.n("mPreviewScene");
                throw null;
            }
            CameraAnimation cameraAnimation = scene.cameraAnimation;
            kotlin.jvm.internal.l.c(string);
            CameraAnimation.setAnimation$default(cameraAnimation, new FUAnimationBundleData(string, null, null, false, null, 0, null, null, null, TypedValues.PositionType.TYPE_POSITION_TYPE, null), false, 2, null);
        }
        Ed.c cVar = this.b;
        if (cVar == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        String str2 = minor.f30765a;
        ArrayList<zd.f> arrayList = cVar.f2231f.get(str2);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        this.f11799a.Ac(arrayList);
        ArrayList<zd.f> arrayList2 = this.f11803h;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        C3635a.b bVar2 = C3635a.f30150h;
        if (bVar2.contains(str2)) {
            FULogger.i("KIT_EditorViewModel", new C1441b(i10, minor));
            ((FUSerialScheduler) this.f11806k.getValue()).execute(new Dd.c(4, this, minor));
        }
        FULogger.i("KIT_EditorViewModel", new C1440a(str2, null));
        bVar2.contains(str2);
    }
}

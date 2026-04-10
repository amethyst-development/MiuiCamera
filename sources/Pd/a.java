package Pd;

import Cg.m;
import Ed.c;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ce.l;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.entity.FUAnimationBundleData;
import com.faceunity.core.listener.OnExecuteListener;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
import xd.C3635a;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements OnExecuteListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f7933a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [Nd.b.<init>():void, com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit.onClick(android.view.View):void, vb.s.p(com.android.camera.module.video.x):void] */
    public /* synthetic */ a(Object obj) {
        this.f7933a = obj;
    }

    @Override // com.faceunity.core.listener.OnExecuteListener
    public void onCompleted() {
        l lVar = (l) this.f7933a;
        c cVar = lVar.b;
        if (cVar == null) {
            kotlin.jvm.internal.l.n("mEditorSourceRepo");
            throw null;
        }
        JSONObject jSONObject = cVar.f2236k;
        String str = C3635a.f30146a;
        if (jSONObject.has("animation_engine")) {
            yd.c cVar2 = lVar.f11815t;
            if (cVar2 != null) {
                cVar2.d();
            }
            Avatar avatar = l.f11798z;
            if (avatar != null) {
                c cVar3 = lVar.b;
                if (cVar3 == null) {
                    kotlin.jvm.internal.l.n("mEditorSourceRepo");
                    throw null;
                }
                ArrayList arrayListD = cVar3.d();
                c cVar4 = lVar.b;
                if (cVar4 == null) {
                    kotlin.jvm.internal.l.n("mEditorSourceRepo");
                    throw null;
                }
                HashMap<String, List<FUAnimationBundleData>> mapE = cVar4.e();
                c cVar5 = lVar.b;
                if (cVar5 == null) {
                    kotlin.jvm.internal.l.n("mEditorSourceRepo");
                    throw null;
                }
                ArrayList<String> arrayListF = cVar5.f();
                yd.c cVar6 = new yd.c(avatar);
                cVar6.a(arrayListD, mapE, arrayListF);
                lVar.f11815t = cVar6;
                Iterator it = arrayListD.iterator();
                while (it.hasNext()) {
                    avatar.animation.addAnimation((FUAnimationBundleData) it.next(), false);
                }
            }
        }
        zd.c cVar7 = lVar.f11802g;
        if (!m.I(cVar7 != null ? cVar7.f30763a : null, TtmlNode.TAG_HEAD, false)) {
            yd.c cVar8 = lVar.f11815t;
            if (cVar8 != null) {
                cVar8.e();
                return;
            }
            return;
        }
        yd.c cVar9 = lVar.f11815t;
        if (cVar9 != null) {
            cVar9.d();
        }
        yd.c cVar10 = lVar.f11815t;
        if (cVar10 != null) {
            cVar10.c(new FUAnimationBundleData("pta/animation/ani_xiaomi_huxi.bundle", null, null, true, null, 0, null, null, null, TypedValues.PositionType.TYPE_DRAWPATH, null));
        }
    }
}

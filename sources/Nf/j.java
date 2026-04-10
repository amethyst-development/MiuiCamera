package Nf;

import A.M2;
import Bf.InterfaceC0752e;
import Ef.F;
import K4.m;
import K4.n;
import K4.o;
import Tc.v;
import V3.InterfaceC1065d0;
import com.faceunity.core.avatar.model.Avatar;
import com.faceunity.core.avatar.model.Scene;
import com.faceunity.core.entity.FUBundleData;
import com.faceunity.core.entity.FURenderInputData;
import com.faceunity.core.entity.FURenderOutputData;
import com.faceunity.core.faceunity.FURenderKit;
import com.faceunity.core.faceunity.FUSceneKit;
import com.faceunity.core.renderer.entity.FUDrawFrameMatrix;
import com.faceunity.core.renderer.infe.OnGLRendererListener;
import com.faceunity.toolbox.utils.FULogger;
import com.faceunity.toolbox.utils.FUVerifyUtils;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit;
import java.util.HashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.l;
import org.json.JSONObject;
import xd.C3635a;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements OnGLRendererListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5872a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [ce.l.<init>(com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Edit):void, com.xiaomi.microfilm.vlog.vv.FragmentVVGallery.yh():void, vb.n.<init>():void] */
    public /* synthetic */ j(Object obj) {
        this.f5872a = obj;
    }

    public boolean a(String str, boolean z4) {
        Object obj = ((HashMap) this.f5872a).get(str);
        if (obj == null) {
            return z4;
        }
        try {
            return ((Boolean) obj).booleanValue();
        } catch (ClassCastException unused) {
            return z4;
        }
    }

    public int b(String str, int i10) {
        Object obj = ((HashMap) this.f5872a).get(str);
        if (obj == null) {
            return i10;
        }
        try {
            return ((Integer) obj).intValue();
        } catch (ClassCastException unused) {
            return i10;
        }
    }

    public String c(String str) {
        try {
            return (String) ((HashMap) this.f5872a).get(str);
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public String d(String str, String str2) {
        String strC = c(str);
        return strC == null ? str2 : strC;
    }

    public void e(String str, boolean z4) {
        ((HashMap) this.f5872a).put(str, Boolean.valueOf(z4));
    }

    public void f(String str, int i10) {
        ((HashMap) this.f5872a).put(str, Integer.valueOf(i10));
    }

    public void g(String str, String str2) {
        ((HashMap) this.f5872a).put(str, str2);
    }

    public InterfaceC0752e h(Rf.g gVar) {
        F f10 = (F) this.f5872a;
        if (f10 != null) {
            return f10.x(gVar);
        }
        l.n("resolver");
        throw null;
    }

    @Override // com.faceunity.core.renderer.infe.OnGLRendererListener
    public void onDrawFrameAfter() {
        Cd.f fVar = ((ce.l) this.f5872a).f11807l;
    }

    @Override // com.faceunity.core.renderer.infe.OnGLRendererListener
    public void onRenderAfter(FURenderOutputData outputData, FUDrawFrameMatrix drawMatrix) {
        l.f(outputData, "outputData");
        l.f(drawMatrix, "drawMatrix");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00fb  */
    @Override // com.faceunity.core.renderer.infe.OnGLRendererListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onRenderBefore(FURenderInputData inputData) {
        String str;
        String str2;
        JSONObject jSONObjectOptJSONObject;
        l.f(inputData, "inputData");
        if (((ce.l) this.f5872a).f11814s) {
            Dd.d dVar = ((ce.l) this.f5872a).f11813r;
            if (dVar == null) {
                l.n("mCustomRenderer");
                throw null;
            }
            if (dVar.f1924h) {
                ((ce.l) this.f5872a).f11814s = false;
                Dd.d dVar2 = ((ce.l) this.f5872a).f11813r;
                if (dVar2 == null) {
                    l.n("mCustomRenderer");
                    throw null;
                }
                dVar2.f1924h = false;
                ce.l lVar = (ce.l) this.f5872a;
                lVar.getClass();
                FULogger.i("KIT_EditorViewModel", new K4.l(3));
                if (lVar.f11800c == null) {
                    l.n("mDataAnalyzeHelper");
                    throw null;
                }
                Scene scene = lVar.f11809n;
                if (scene == null) {
                    l.n("mPreviewScene");
                    throw null;
                }
                Avatar avatarB = Ed.b.b(scene);
                if (avatarB != null) {
                    FULogger.i("KIT_EditorViewModel", new Cd.d(9));
                    AvatarItem avatarItem = ce.l.f11797B;
                    if (avatarItem == null || (str2 = avatarItem.f19359k) == null) {
                        FULogger.e("KIT_EditorViewModel", new B9.a(7));
                    } else {
                        if (lVar.d == null) {
                            l.n("mSceneRepo");
                            throw null;
                        }
                        Ad.f fVarA = (FUVerifyUtils.isBlank(C3635a.d) || (jSONObjectOptJSONObject = new JSONObject(C3635a.d).optJSONObject("icon_config")) == null) ? null : Ed.d.a(jSONObjectOptJSONObject, str2, avatarB);
                        if (fVarA != null) {
                            Ad.c cVar = lVar.e;
                            if (cVar == null) {
                                l.n("mMaterialHelper");
                                throw null;
                            }
                            Scene scene2 = lVar.f11809n;
                            if (scene2 == null) {
                                l.n("mPreviewScene");
                                throw null;
                            }
                            cVar.e(scene2, avatarB, fVarA, new Eh.a());
                        }
                    }
                    FULogger.i("KIT_EditorViewModel", new n(5));
                    AvatarItem avatarItem2 = ce.l.f11797B;
                    if (avatarItem2 == null || (str = avatarItem2.f19355g) == null) {
                        FULogger.e("KIT_EditorViewModel", new o(5));
                    } else {
                        if (lVar.d == null) {
                            l.n("mSceneRepo");
                            throw null;
                        }
                        JSONObject jSONObjectOptJSONObject2 = new JSONObject(C3635a.d).optJSONObject("gif_config");
                        Ad.f fVarA2 = jSONObjectOptJSONObject2 == null ? null : Ed.d.a(jSONObjectOptJSONObject2, str, avatarB);
                        if (fVarA2 != null) {
                            fVarA2.f917k = true;
                            Ad.c cVar2 = lVar.e;
                            if (cVar2 == null) {
                                l.n("mMaterialHelper");
                                throw null;
                            }
                            Scene scene3 = lVar.f11809n;
                            if (scene3 == null) {
                                l.n("mPreviewScene");
                                throw null;
                            }
                            cVar2.e(scene3, avatarB, fVarA2, new M2());
                        }
                    }
                    Gd.d dVar3 = Gd.d.f3091h;
                    AvatarItem avatarItem3 = ce.l.f11797B;
                    ReentrantLock reentrantLock = dVar3.e;
                    reentrantLock.lock();
                    try {
                        if (!dVar3.f3095f.get()) {
                            Cc.b.b(4, "FUDataCenter", "saveModel Uninitialized");
                        } else if (avatarItem3 == null) {
                            Cc.b.b(4, "FUDataCenter", "saveModel avatar or AvatarItem isEmpty");
                        } else {
                            dVar3.f3094c.p(avatarItem3, avatarB);
                        }
                        FragmentFu2Edit fragmentFu2Edit = lVar.f11799a;
                        v vVar = fragmentFu2Edit.f19547s;
                        if (vVar.f8615p == 203) {
                            vVar.i(dVar3.g().get(2), 1);
                        }
                        fragmentFu2Edit.f19547s.f8604c.f11664c = true;
                        fragmentFu2Edit.Zc();
                    } finally {
                        reentrantLock.unlock();
                    }
                }
            }
        }
    }

    @Override // com.faceunity.core.renderer.infe.OnGLRendererListener
    public void onSurfaceChanged(int i10, int i11) {
        FULogger.i("KIT_EditorViewModel", new n(6));
        ce.l lVar = (ce.l) this.f5872a;
        lVar.getClass();
        Dd.d dVar = lVar.f11813r;
        if (dVar != null) {
            Dd.d.a(dVar, i10, i11);
        } else {
            l.n("mCustomRenderer");
            throw null;
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.faceunity.core.faceunity.FUSceneKit.addScene$default(com.faceunity.core.faceunity.FUSceneKit, com.faceunity.core.avatar.model.Scene, com.faceunity.core.listener.OnExecuteListener, boolean, int, java.lang.Object):void */
    @Override // com.faceunity.core.renderer.infe.OnGLRendererListener
    public void onSurfaceCreated() {
        FULogger.i("KIT_EditorViewModel", new o(6));
        ce.l lVar = (ce.l) this.f5872a;
        lVar.getClass();
        FULogger.i("KIT_EditorViewModel", new H9.c(4));
        Cd.f fVar = new Cd.f();
        fVar.f1716a = new Cd.e();
        fVar.b = new Cd.e();
        lVar.f11807l = fVar;
        ce.g listener = lVar.f11818w;
        l.f(listener, "listener");
        Ed.d dVar = lVar.d;
        if (dVar == null) {
            l.n("mSceneRepo");
            throw null;
        }
        FURenderKit fURenderKit = dVar.b;
        fURenderKit.setRttCacheState(true);
        fURenderKit.setMultiSamples(4);
        dVar.f2238c.bindControlBundle(new FUBundleData(C3635a.e, null, null, null, 14, null));
        FULogger.i("KIT_EditorViewModel", new J9.g(5));
        Scene scene = lVar.f11809n;
        if (scene == null) {
            l.n("mPreviewScene");
            throw null;
        }
        FUSceneKit.addScene$default(lVar.f11811p, scene, new Ja.a(lVar, 3), false, 4, null);
        lVar.f11812q = false;
    }

    @Override // com.faceunity.core.renderer.infe.OnGLRendererListener
    public void onSurfaceDestroy() {
        FULogger.i("KIT_EditorViewModel", new Ed.a(7));
        ce.l lVar = (ce.l) this.f5872a;
        if (lVar.f11812q) {
            return;
        }
        lVar.f11812q = true;
        FULogger.i("KIT_EditorViewModel", new m(3));
        yd.c cVar = lVar.f11815t;
        if (cVar != null) {
            cVar.d();
        }
        Cd.f fVar = lVar.f11807l;
        if (fVar != null) {
            fVar.a();
        }
        lVar.f11807l = null;
        Ed.d dVar = lVar.d;
        if (dVar == null) {
            l.n("mSceneRepo");
            throw null;
        }
        FURenderKit fURenderKit = dVar.b;
        fURenderKit.setRttCacheState(false);
        dVar.f2238c.release();
        fURenderKit.release();
        FragmentFu2Edit fragmentFu2Edit = lVar.f11799a;
        if (fragmentFu2Edit.f19524Y) {
            fragmentFu2Edit.f19524Y = false;
            InterfaceC1065d0.impl().ifPresent(new a2.i(28));
            Yc.f fVarA = Yc.f.a();
            if (fVarA != null) {
                fVarA.Y0(5);
            }
        }
    }
}

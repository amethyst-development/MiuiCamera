package com.xiaomi.mimoji.common.module;

import A.RunnableC0609p2;
import Jg.i;
import Tc.v;
import android.text.TextUtils;
import com.android.camera.log.Log;
import com.faceunity.core.faceunity.FUSceneKit;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.mimoji.common.bean.MimojiBgItem;
import jd.C2817b;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.internal.app.widget.ActionBarImpl;
import ob.d;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19440a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f(Object obj, int i10) {
        this.f19440a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.b;
        switch (this.f19440a) {
            case 0:
                ((MimojiVideoModule) obj).lambda$notifyFirstFrameArrived$25();
                break;
            case 1:
                hd.f fVar = (hd.f) obj;
                nd.e eVar = fVar.f22447e0;
                if (eVar != null) {
                    v vVar = fVar.f22474s;
                    if (vVar.f8616q) {
                        if (fVar.f22449f0) {
                            eVar.c();
                            vVar.i(null, 2);
                        } else {
                            eVar.m(1);
                        }
                        vVar.f8616q = false;
                    } else {
                        vVar.f8616q = true;
                        boolean z4 = vVar.a(2) == null;
                        fVar.f22449f0 = z4;
                        if (z4) {
                            boolean z7 = C3593b.f29847h;
                            C3593b.C0436b.f29857a.getClass();
                            String str = C3593b.i1() ? "demo/customize_ww_background.json" : "demo/body_drive_background.json";
                            od.a.b.getClass();
                            String str2 = ((C2817b) od.a.a(str).get(1)).f23071a;
                            String strU = i.u(str2);
                            if (fVar.f22447e0 == null) {
                                Log.e("MIMOJI_MimojiFu2ControlImpl", "changeBackground glBusiness is not initialize", new Object[0]);
                            } else if (TextUtils.isEmpty(strU)) {
                                fVar.f22447e0.c();
                            } else {
                                nd.e eVar2 = fVar.f22447e0;
                                eVar2.getClass();
                                FUSceneKit.getInstance().executeGLAction(new nd.c(eVar2, strU), false);
                            }
                            MimojiBgItem mimojiBgItem = new MimojiBgItem();
                            mimojiBgItem.e = str2;
                            mimojiBgItem.f19365f = TtmlNode.TAG_BODY;
                            vVar.i(mimojiBgItem, 2);
                        }
                        fVar.f22447e0.m(2);
                    }
                    fVar.f22476t.post(new RunnableC0609p2(3));
                } else {
                    Log.e("MIMOJI_MimojiFu2ControlImpl", "showOrHideSplitScreen glBusiness is not initialize", new Object[0]);
                }
                break;
            case 2:
                AlertDialog alertDialog = (AlertDialog) obj;
                alertDialog.f24554a.e(alertDialog.d);
                break;
            case 3:
                ActionBarImpl actionBarImpl = ActionBarImpl.this;
                actionBarImpl.r(actionBarImpl.f24873g, actionBarImpl.f24874h);
                break;
            case 4:
                ob.d dVar = (ob.d) obj;
                dVar.b.clear();
                d.a aVar = dVar.d;
                if (aVar != null) {
                    aVar.a();
                    dVar.d = null;
                }
                dVar.f27168c.shutdown();
                break;
            default:
                t2.b bVar = (t2.b) obj;
                if (bVar.f28446Y != 0) {
                    bVar.f28446Y = 0;
                }
                break;
        }
    }
}

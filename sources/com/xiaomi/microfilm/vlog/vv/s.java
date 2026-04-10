package com.xiaomi.microfilm.vlog.vv;

import A.J2;
import A.b4;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.net.Uri;
import android.os.Trace;
import com.android.camera.R;
import com.android.camera.features.mode.cinemaster.CinemasterModule;
import com.android.camera.features.mode.doc.DocModule;
import com.android.camera.fragment.settings.CameraPreferenceFragment;
import com.android.camera.fragment.settings.common.OtherSettingFragments;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.ui.d0;
import com.android.camera2.compat.theme.custom.mm.cinemaster.view.StreamTextureView;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.xiaomi.camera.features.ocr.ui.widgets.ParticleAnimView;
import com.xiaomi.camera.videocast.DiagnoseActivity;
import com.xiaomi.mimoji.common.module.MimojiVideoModule;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import g3.C2626b;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import miuix.appcompat.app.AlertDialog;
import o5.C3090f;
import ob.C3107a;
import ob.r;
import w3.C3581a;
import y9.C3706c;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19020a;
    public final /* synthetic */ Object b;

    public /* synthetic */ s(Object obj, int i10) {
        this.f19020a = i10;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i10;
        int i11;
        Q0.b bVar;
        switch (this.f19020a) {
            case 0:
                int i12 = VVWorkspaceActivity.f18966p;
                VVWorkspaceActivity vVWorkspaceActivity = (VVWorkspaceActivity) this.b;
                vVWorkspaceActivity.getClass();
                LogU.i("VVWorkspaceActivity", "mDeleteDialog onClick positive");
                Ib.i iVar = new Ib.i();
                iVar.f3746a = "key_vlog";
                Ib.g gVar = new Ib.g();
                gVar.f3742a = new LinkedHashMap();
                gVar.b = new LinkedHashMap();
                gVar.e = new LinkedHashMap();
                iVar.b = gVar;
                iVar.c(String.valueOf(vVWorkspaceActivity.f18971j.e()), "value_vv_click_workspace_delete_confirm");
                iVar.d();
                VVWorkspaceAdapter vVWorkspaceAdapter = vVWorkspaceActivity.f18971j;
                vVWorkspaceAdapter.f();
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int i13 = 0;
                while (true) {
                    List<v> list = vVWorkspaceAdapter.f18980a;
                    int size = list.size();
                    ArrayList arrayList3 = vVWorkspaceAdapter.f18982f;
                    if (i13 >= size) {
                        list.removeAll(arrayList);
                        arrayList3.removeAll(arrayList2);
                        vVWorkspaceAdapter.notifyDataSetChanged();
                        if (vVWorkspaceActivity.Ki()) {
                            vVWorkspaceActivity.Ji(false);
                            return;
                        }
                        return;
                    }
                    v vVar = list.get(i13);
                    if (vVar.f19029j) {
                        vVar.b();
                        arrayList.add(vVar);
                        arrayList2.add((w) arrayList3.get(i13));
                    }
                    i13++;
                }
                break;
            case 1:
                ((MimojiVideoModule) this.b).lambda$setOrientationParameter$21();
                return;
            case 2:
                int i14 = DiagnoseActivity.f18591f;
                DiagnoseActivity diagnoseActivity = (DiagnoseActivity) this.b;
                if (diagnoseActivity.isFinishing()) {
                    return;
                }
                diagnoseActivity.finish();
                return;
            case 3:
                ((CinemasterModule) this.b).lambda$new$9();
                return;
            case 4:
                CompositeDisposable compositeDisposable = FragmentFu2Emoticon.f19555W;
                b4.c(((FragmentFu2Emoticon) this.b).getContext(), R.string.fun, false);
                return;
            case 5:
                C2626b c2626b = (C2626b) this.b;
                if (!c2626b.f22199a || c2626b.f22201f.f11993n) {
                    return;
                }
                try {
                    Log.d("HandleDetectorImpl", "setMiChargeValue: methodName: setTypeCCommonInfo, nodeName: setCameraStateToUsbHandle, value: " + IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE + ", res = " + ((Boolean) Ec.a.d(Ec.a.f(Class.forName("miui.util.IMiCharge"), "getInstance", null, new Object[0]), "setTypeCCommonInfo", new Class[]{String.class, String.class}, "setCameraStateToUsbHandle", IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE)).booleanValue(), new Object[0]);
                    return;
                } catch (ClassNotFoundException e) {
                    Log.w("HandleDetectorImpl", "setMiChargeValue: " + e, new Object[0]);
                    return;
                }
            case 6:
                DocModule.lambda$handleSaveFinishIfNeed$20((Uri) this.b);
                return;
            case 7:
                C3090f c3090f = (C3090f) this.b;
                c3090f.getClass();
                Trace.beginSection("RenderEngineV2::onSurfaceTextureUpdated");
                O5.d dVar = c3090f.f27131o;
                if (dVar != null) {
                    dVar.f();
                }
                J2 j22 = c3090f.f27126j;
                int i15 = j22.f71m;
                int i16 = j22.f72n;
                Rect rect = new Rect(i15, i16, j22.f62a + i15, j22.b + i16);
                Be.k kVar = c3090f.f27132p;
                synchronized (kVar.f1154p) {
                    try {
                        i10 = kVar.e() ? kVar.f1162x.f1717a.b[0] : -1;
                    } finally {
                    }
                    break;
                }
                int i17 = c3090f.d;
                if ((i17 == 183 || i17 == 190) && com.android.camera.data.data.m.q() && Y.a.f10219f.f10223a) {
                    Be.k kVar2 = c3090f.f27132p;
                    synchronized (kVar2.f1154p) {
                        try {
                            i11 = kVar2.e() ? kVar2.f1162x.b.b[0] : -1;
                        } finally {
                        }
                        break;
                    }
                    i10 = i11;
                }
                if (!c3090f.f27130n || i10 <= 0) {
                    c3090f.f27141y.a(c3090f.h(), (float[]) c3090f.f27132p.f1155q.d.clone(), rect);
                    bVar = c3090f.f27141y;
                } else {
                    Q0.g gVar2 = c3090f.f27140x;
                    gVar2.b.set(rect);
                    gVar2.f7961c = i10;
                    gVar2.f7951a = 6;
                    gVar2.d = false;
                    bVar = c3090f.f27140x;
                }
                d0 d0VarQ = c3090f.q();
                if (d0VarQ != null) {
                    if (bVar == c3090f.f27140x) {
                        c3090f.f27141y.a(c3090f.h(), (float[]) c3090f.f27132p.f1155q.d.clone(), rect);
                    }
                    d0VarQ.L6(c3090f.f27131o, c3090f.f27141y);
                    d0VarQ.onSurfaceTextureUpdated(bVar);
                }
                Trace.endSection();
                return;
            case 8:
                r.a aVar = (r.a) this.b;
                aVar.getClass();
                String str = ob.r.d;
                boolean z4 = ob.t.f27213a;
                android.util.Log.println(3, str, "Run onTCPConnected");
                C3107a c3107a = ob.r.this.b;
                boolean zC = aVar.c();
                c3107a.d = C3107a.EnumC0371a.b;
                c3107a.f27161c.onConnected(zC);
                return;
            case 9:
                ArrayList<String> arrayList4 = CameraPreferenceFragment.f14574c0;
                CameraPreferenceFragment cameraPreferenceFragment = (CameraPreferenceFragment) this.b;
                cameraPreferenceFragment.getClass();
                LogU.i("CameraPreferenceFragment", "onClick PermissionNotAskDialog cancel");
                cameraPreferenceFragment.mi();
                cameraPreferenceFragment.ri();
                return;
            case 10:
                ParticleAnimView particleAnimView = (ParticleAnimView) this.b;
                for (ParticleAnimView.a aVar2 : particleAnimView.f18437a) {
                    long j10 = aVar2.f18443g + 10;
                    aVar2.f18443g = j10;
                    if (j10 > 0) {
                        int i18 = ((int) j10) % 400;
                        float f10 = (i18 < 200 ? i18 * 1.0f : 400.0f - i18) / 200.0f;
                        aVar2.f18441c = aVar2.f18440a * f10;
                        aVar2.d = Math.max(aVar2.b * f10, 0.2f);
                        if (i18 >= 0 && i18 < 10) {
                            aVar2.a();
                        }
                    } else {
                        aVar2.f18441c = 0.0f;
                    }
                }
                particleAnimView.postDelayed(particleAnimView.d, 10L);
                particleAnimView.invalidate();
                return;
            case 11:
                ((AnimatedVectorDrawable) this.b).stop();
                return;
            case 12:
                C3581a c3581a = (C3581a) this.b;
                c3581a.c(c3581a.f29823a);
                return;
            case 13:
                ArrayList arrayList5 = OtherSettingFragments.f14599f0;
                OtherSettingFragments otherSettingFragments = (OtherSettingFragments) this.b;
                AlertDialog alertDialog = otherSettingFragments.f14575a0;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    otherSettingFragments.f14575a0 = null;
                    return;
                }
                return;
            default:
                StreamTextureView streamTextureView = ((C3706c) this.b).f30314o;
                if (streamTextureView != null) {
                    streamTextureView.onStreamingServerExit();
                    return;
                }
                return;
        }
    }
}

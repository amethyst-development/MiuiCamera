package L2;

import A.b4;
import Dh.n;
import P5.G0;
import V1.v;
import android.app.KeyguardManager;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.view.MenuItem;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.preference.CheckBoxPreference;
import androidx.view.result.ActivityResultCallback;
import com.android.camera.R;
import com.android.camera.data.data.w;
import com.android.camera.fragment.beauty.AmbientLightingFragment;
import com.android.camera.fragment.beauty.BaseImageTextAdapter;
import com.android.camera.fragment.beauty.BaseTemplateFragment;
import com.android.camera.fragment.settings.CameraCommonPreferenceFragment;
import com.android.camera.fragment.watermark.wmSettingV2.WmSettingFragment;
import com.android.camera.fragment.watermark.wmSettingV2.preference.WmSignaturePreference;
import com.android.camera.fragment.watermark.wmSettingV2.signature.SignatureByHandActivity;
import com.android.camera.log.Log;
import com.android.camera.ui.ModeSelectView;
import com.android.camera.ui.N;
import com.android.camera.ui.StrokeAdaptiveTextView;
import com.android.camera2.compat.theme.MiThemeCompat;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.AnalyticsDeferredProxy;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler;
import com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorker;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import com.xiaomi.continuity.netbus.AdvertisingResultData;
import com.xiaomi.microfilm.vlogpro.vp.FragmentVlogProProcess;
import com.xiaomi.milab.videosdk.interfaces.SurfaceCreatedCallback;
import j6.C2802g;
import lc.C2901c;
import miuix.animation.Folme;
import miuix.animation.base.AnimConfig;
import miuix.animation.controller.AnimState;
import miuix.animation.property.ViewProperty;
import n9.C3012E;
import okhttp3.Call;
import okhttp3.EventListener;
import okhttp3.internal.Util;
import rb.h;
import v4.C3483a;
import xc.C3634a;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements n.b, SurfaceCreatedCallback, OfflineSessionManager.OfflineStateListener, EventListener.Factory, BaseImageTextAdapter.a, ModeSelectView.a, BreadcrumbSource, Continuation, C2901c.b, ActivityResultCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4637a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k(Object obj, int i10) {
        this.f4637a = i10;
        this.b = obj;
    }

    @Override // com.xiaomi.milab.videosdk.interfaces.SurfaceCreatedCallback
    public void SurfaceCreated() {
        FragmentVlogProProcess fragmentVlogProProcess = (FragmentVlogProProcess) this.b;
        fragmentVlogProProcess.ui(fragmentVlogProProcess.f19100l0);
        if (fragmentVlogProProcess.f19096j0) {
            fragmentVlogProProcess.f19096j0 = false;
            fragmentVlogProProcess.Ai(fragmentVlogProProcess.f19116t0.f19178f, true, false);
        }
    }

    @Override // com.android.camera.ui.ModeSelectView.a
    public void a(ModeSelectView.ModeSelectViewHolder modeSelectViewHolder, boolean z4) {
        int i10 = ModeSelectView.f16419o;
        ModeSelectView modeSelectView = (ModeSelectView) this.b;
        modeSelectView.getClass();
        float alpha = modeSelectViewHolder.f16432a.getAlpha();
        float modeItemTextAlpha = MiThemeCompat.getImpl().getOperationTab().getModeItemTextAlpha();
        StrokeAdaptiveTextView strokeAdaptiveTextView = modeSelectViewHolder.f16432a;
        if (alpha != modeItemTextAlpha && !z4) {
            AnimState animState = new AnimState("mode item src");
            ViewProperty viewProperty = ViewProperty.AUTO_ALPHA;
            Folme.useAt(strokeAdaptiveTextView).state().fromTo(animState.add(viewProperty, alpha), new AnimState("mode item dst").add(viewProperty, modeItemTextAlpha), new AnimConfig().setEase(18, 200.0f).addListeners(new N(modeSelectViewHolder)));
        }
        modeSelectView.j(z4, strokeAdaptiveTextView);
    }

    /* JADX DEBUG: Class process forced to load method for inline: okhttp3.internal.Util.b(okhttp3.EventListener, okhttp3.Call):okhttp3.EventListener */
    @Override // okhttp3.EventListener.Factory
    public EventListener create(Call call) {
        return Util.m183asFactory$lambda8((EventListener) this.b, call);
    }

    @Override // com.android.camera.fragment.beauty.BaseImageTextAdapter.a
    public void d1(int i10, boolean z4, View view) {
        switch (this.f4637a) {
            case 6:
                AmbientLightingFragment ambientLightingFragment = (AmbientLightingFragment) this.b;
                ambientLightingFragment.f13530m = ambientLightingFragment.f13680i.get(i10).f12825c;
                X3.e.impl().ifPresent(new v(12));
                break;
            default:
                BaseTemplateFragment baseTemplateFragment = (BaseTemplateFragment) this.b;
                BaseImageTextAdapter.a aVar = baseTemplateFragment.f13577n;
                if (aVar != null) {
                    aVar.d1(i10, z4, view);
                }
                Object tag = view.getTag();
                if (!(tag instanceof w) || !((w) tag).f12827g) {
                    baseTemplateFragment.onItemSelected(i10, true);
                    C3483a.a(baseTemplateFragment.yi(), baseTemplateFragment.f13582s.get(baseTemplateFragment.f13578o).f12825c);
                }
                break;
        }
    }

    @Override // lc.C2901c.b
    public void e(Parcelable parcelable) {
        ((h.b) this.b).onSuccess((AdvertisingResultData) parcelable);
    }

    @Override // androidx.view.result.ActivityResultCallback
    public void onActivityResult(Object obj) {
        int i10 = CameraCommonPreferenceFragment.f14565i0;
        CameraCommonPreferenceFragment cameraCommonPreferenceFragment = (CameraCommonPreferenceFragment) this.b;
        cameraCommonPreferenceFragment.getClass();
        q3.b bVarJ = q3.b.j();
        bVarJ.b = q3.b.h(cameraCommonPreferenceFragment.getContext());
        bVarJ.i();
        cameraCommonPreferenceFragment.vi((CheckBoxPreference) cameraCommonPreferenceFragment.f14568f0);
    }

    @Override // Dh.n.b
    public void onMenuItemClick(MenuItem menuItem) {
        C3634a c3634a;
        C3634a c3634a2;
        C3634a c3634a3;
        int itemId = menuItem.getItemId();
        WmSignaturePreference wmSignaturePreference = (WmSignaturePreference) this.b;
        if (itemId == 1) {
            WmSettingFragment wmSettingFragment = wmSignaturePreference.f15258i;
            if (wmSettingFragment != null) {
                wmSettingFragment.f15142m0.Af();
            }
            com.xiaomi.cam.watermark.b bVarA = C3012E.f26691a.a();
            if (bVarA == null || (c3634a = bVarA.l().f28812c) == null) {
                return;
            }
            G4.a.h("signature_keyboard_add", c3634a.a());
            return;
        }
        if (itemId != 2) {
            if (itemId != 3) {
                return;
            }
            WmSettingFragment wmSettingFragment2 = wmSignaturePreference.f15258i;
            if (wmSettingFragment2 != null) {
                try {
                    wmSettingFragment2.f15154y0.launch(new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI));
                } catch (ActivityNotFoundException e) {
                    Log.e("WmSettingFragment", "miui gallery was not found: " + e, new Object[0]);
                    b4.c(Global.getContext(), R.string.gsp, false);
                }
            }
            com.xiaomi.cam.watermark.b bVarA2 = C3012E.f26691a.a();
            if (bVarA2 == null || (c3634a3 = bVarA2.l().f28812c) == null) {
                return;
            }
            G4.a.h("signature_photo_add", c3634a3.a());
            return;
        }
        WmSettingFragment wmSettingFragment3 = wmSignaturePreference.f15258i;
        if (wmSettingFragment3 != null) {
            Intent intent = new Intent();
            intent.setClass(wmSettingFragment3.requireActivity(), SignatureByHandActivity.class);
            FragmentActivity fragmentActivityRequireActivity = wmSettingFragment3.requireActivity();
            C2802g c2802g = C2802g.f23016a;
            kotlin.jvm.internal.l.f(fragmentActivityRequireActivity, "<this>");
            C2802g.f23016a.getClass();
            KeyguardManager keyguardManager = (KeyguardManager) C2802g.d.a(C2802g.b[1]);
            if (!(keyguardManager != null ? keyguardManager.isDeviceLocked() : false)) {
                C2802g.a(fragmentActivityRequireActivity);
            }
            wmSettingFragment3.f15155z0.launch(intent);
        }
        com.xiaomi.cam.watermark.b bVarA3 = C3012E.f26691a.a();
        if (bVarA3 == null || (c3634a2 = bVarA3.l().f28812c) == null) {
            return;
        }
        G4.a.h("signature_write_add", c3634a2.a());
    }

    @Override // com.xiaomi.camera.mivi.mtk.OfflineSessionManager.OfflineStateListener
    public void onOfflineChanged(boolean z4) {
        ((G0) this.b).f6545x = z4;
    }

    /* JADX DEBUG: Class process forced to load method for inline: com.google.firebase.crashlytics.AnalyticsDeferredProxy.c(com.google.firebase.crashlytics.AnalyticsDeferredProxy, com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbHandler):void */
    @Override // com.google.firebase.crashlytics.internal.breadcrumbs.BreadcrumbSource
    public void registerBreadcrumbHandler(BreadcrumbHandler breadcrumbHandler) {
        ((AnalyticsDeferredProxy) this.b).lambda$getDeferredBreadcrumbSource$0(breadcrumbHandler);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        return CrashlyticsWorker.lambda$submitTaskOnSuccess$5((SuccessContinuation) this.b, task);
    }
}

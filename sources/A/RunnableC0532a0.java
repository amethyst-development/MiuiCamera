package A;

import A.C0537b0.a;
import D7.b;
import Gc.e;
import Me.C0939f;
import Me.C0945l;
import Me.C0949p;
import Xb.C1112b;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.RectF;
import android.media.AudioRecord;
import android.net.Uri;
import android.os.HandlerThread;
import android.os.Process;
import android.os.Trace;
import android.os.UserManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import androidx.view.ProcessLifecycleOwner;
import androidx.view.ViewModelProvider;
import androidx.view.ViewModelStoreOwner;
import com.android.camera.R;
import com.android.camera.features.mode.polaroid.ui.FragmentPolaroidReview;
import com.android.camera.fragment.FragmentMainContent;
import com.android.camera.fragment.aiwatermark.FragmentWatermark;
import com.android.camera.fragment.beauty.BaseBeautyMakeupFragment;
import com.android.camera.fragment.settings.CameraPreferenceFragment;
import com.android.camera.log.Log;
import com.android.camera.log.LogU;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.SuperMoonModule;
import com.android.camera.module.VideoModule;
import com.android.camera.ui.DragLayout;
import com.android.camera2.compat.theme.custom.mm.friend.FragmentFriendHost;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.xiaomi.camera.base.viewmodels.CameraMainViewModel;
import com.xiaomi.camera.mivi.mtk.OfflineSessionManager;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentIDCard;
import com.xiaomi.camera.videocast.AuthoriseActivity;
import com.xiaomi.camera.videocast.VideoCastService;
import com.xiaomi.camera.videocast.WaitingActivity;
import com.xiaomi.idm.api.IDMBase;
import com.xiaomi.idm.api.IDMServer;
import com.xiaomi.microfilm.milive.mode.MiLiveModule;
import com.xiaomi.microfilm.vlog.vv.FragmentVVProcess;
import com.xiaomi.renderengine.log.LogRE;
import hd.C2701c;
import io.reactivex.disposables.Disposable;
import j6.C2800e;
import j6.C2802g;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import miuix.appcompat.app.AlertDialog;
import miuix.appcompat.internal.app.widget.ActionBarView;
import miuix.appcompat.widget.Spinner;
import p8.AbstractC3146d;
import p8.C3143a;
import p8.C3144b;
import p8.C3145c;
import s0.C3294f;
import v3.C3461e;
import w7.C3593b;

/* JADX INFO: renamed from: A.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0532a0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f242a;
    public final /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ RunnableC0532a0(D7.g gVar, b.C0019b c0019b, Context context) {
        this.f242a = 3;
        this.b = context;
    }

    /* JADX DEBUG: Class process forced to load method for inline: androidx.lifecycle.ProcessLifecycleOwner.a(androidx.lifecycle.ProcessLifecycleOwner):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.google.android.material.carousel.CarouselLayoutManager.a(com.google.android.material.carousel.CarouselLayoutManager):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.idm.api.IDMBase.a(com.xiaomi.idm.api.IDMBase):void */
    /* JADX DEBUG: Class process forced to load method for inline: com.xiaomi.microfilm.milive.mode.MiLiveModule.Pa(com.xiaomi.microfilm.milive.mode.MiLiveModule):java.lang.String */
    /* JADX DEBUG: Class process forced to load method for inline: miuix.appcompat.widget.Spinner.a(miuix.appcompat.widget.Spinner):void */
    /* JADX DEBUG: Multi-variable search result rejected for r10v46, resolved type: android.app.Activity */
    /* JADX DEBUG: Multi-variable search result rejected for r2v28, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0233  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws Throwable {
        HandlerThread handlerThread;
        Object next;
        float f10;
        float f11;
        boolean zA;
        miuix.appcompat.internal.view.menu.action.c cVar;
        Object obj = null;
        char c6 = 1;
        Object[] objArr = 0;
        switch (this.f242a) {
            case 0:
                C0537b0 c0537b0 = (C0537b0) this.b;
                synchronized (c0537b0) {
                    try {
                        File file = new File(c0537b0.e, TextUtils.isEmpty(null) ? "audio_test.pcm" : null);
                        if (file.exists()) {
                            file.delete();
                        }
                        try {
                            if (file.createNewFile()) {
                                c0537b0.f252f = new FileOutputStream(file);
                            }
                            break;
                        } catch (IOException e) {
                            Log.w("AudioCalculateDecibels", e);
                        }
                        if (c0537b0.d == null) {
                            c0537b0.d = new AudioRecord(c0537b0.f253g, 44100, 2, 2, c0537b0.b);
                        }
                        Log.d("AudioCalculateDecibels", "start record...", new Object[0]);
                        AudioRecord audioRecord = c0537b0.d;
                        if (audioRecord == null || audioRecord.getState() != 1 || c0537b0.d.getState() == 3) {
                            Log.d("AudioCalculateDecibels", "AudioRecord State is error", new Object[0]);
                            return;
                        }
                        c0537b0.d.startRecording();
                        c0537b0.f250a = c0537b0.new a();
                        synchronized (c0537b0.f257k) {
                            try {
                                if (c0537b0.f256j == null || (handlerThread = c0537b0.f255i) == null || !handlerThread.isAlive()) {
                                    HandlerThread handlerThread2 = c0537b0.f255i;
                                    Log.e("AudioCalculateDecibels", "post: failed. " + (handlerThread2 == null ? "WorkThread" : handlerThread2.getName()) + " has died!", new Object[0]);
                                } else {
                                    c0537b0.f256j.post(c0537b0.f250a);
                                }
                            } finally {
                            }
                            break;
                        }
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 1:
                C0540b3 c0540b3 = (C0540b3) this.b;
                Disposable disposable = c0540b3.e;
                if (disposable != null) {
                    if (!disposable.isDisposed()) {
                        c0540b3.e.dispose();
                    }
                    c0540b3.e = null;
                    return;
                }
                return;
            case 2:
                Be.k kVar = (Be.k) this.b;
                kVar.i();
                kVar.j();
                return;
            case 3:
                Context context = (Context) this.b;
                kotlin.jvm.internal.l.f(context, "$context");
                C3145c c3145c = C3144b.f27469c;
                c3145c.getClass();
                if (C3144b.f27468a) {
                    c3145c.f27470a.getClass();
                    android.util.Log.d("PushClient", "push client has already been initialized");
                    return;
                }
                String packageName = context.getPackageName();
                int iMyPid = Process.myPid();
                Object systemService = context.getSystemService(IDMServer.PERSIST_TYPE_ACTIVITY);
                kotlin.jvm.internal.l.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
                kotlin.jvm.internal.l.e(runningAppProcesses, "am.runningAppProcesses");
                Iterator<T> it = runningAppProcesses.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ActivityManager.RunningAppProcessInfo) next).pid == iMyPid) {
                        }
                    } else {
                        next = null;
                    }
                }
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) next;
                String packageName2 = runningAppProcessInfo != null ? runningAppProcessInfo.processName : null;
                if (packageName2 == null) {
                    packageName2 = context.getPackageName();
                    kotlin.jvm.internal.l.e(packageName2, "context.packageName");
                }
                if (!kotlin.jvm.internal.l.a(packageName, packageName2)) {
                    C3144b.f27469c.f27470a.getClass();
                    android.util.Log.d("PushClient", "push client can be only initialized on main process");
                    return;
                }
                C3144b.a("com.miui.camerainfra.cloudconfig.push.cn.MiPushInitializer");
                C3144b.a("com.miui.camerainfra.cloudconfig.push.global.GlobalPushInitializer");
                if (C3144b.f27469c.b == null) {
                    Iterator it2 = C3144b.b.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next2 = it2.next();
                            if (((AbstractC3146d) next2).a()) {
                                obj = next2;
                            }
                        }
                    }
                    AbstractC3146d abstractC3146d = (AbstractC3146d) obj;
                    if (abstractC3146d != null) {
                        C3145c c3145c2 = C3144b.f27469c;
                        c3145c2.getClass();
                        c3145c2.b = abstractC3146d;
                    }
                }
                UserManager userManager = (UserManager) context.getSystemService("user");
                if (userManager != null ? userManager.isUserUnlocked() : false) {
                    AbstractC3146d abstractC3146d2 = C3144b.f27469c.b;
                    if (abstractC3146d2 != null) {
                        abstractC3146d2.b();
                    }
                } else {
                    context.registerReceiver(new C3143a(context.getApplicationContext()), new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
                C3144b.f27468a = true;
                return;
            case 4:
                Spinner spinner = (Spinner) this.b;
                spinner.setChildEnabled(spinner.isEnabled());
                return;
            case 5:
                Fc.l lVar = (Fc.l) this.b;
                e.a aVar = lVar.f2862f;
                if (aVar == null || lVar.e == null) {
                    return;
                }
                MiLiveModule miLiveModule = MiLiveModule.this;
                Log.d(miLiveModule.TAG, "onRecorderError", new Object[0]);
                miLiveModule.resetToIdle();
                miLiveModule.listenPhoneState(false);
                return;
            case 6:
                ((FragmentPolaroidReview) this.b).We();
                return;
            case 7:
                He.e eVar = (He.e) this.b;
                eVar.getClass();
                Trace.beginSection("LivePhotoRenderEngine::init");
                Ge.i.d(36197, eVar.f3517m);
                eVar.f3525u = new Ke.a(De.e.b);
                De.d dVar = De.d.f1965p;
                Me.t tVarB = eVar.f3508a.b(dVar);
                if (tVarB != null) {
                    LogRE.d("LivePhotoRenderEngine", "Add livephoto renderer " + tVarB);
                    ArrayList arrayList = eVar.f3509c;
                    if (!arrayList.contains(tVarB)) {
                        arrayList.add(tVarB);
                        tVarB.b(null);
                    }
                } else {
                    LogRE.w("LivePhotoRenderEngine", "addWKSampleRenderer fail, unknown renderer:" + dVar);
                }
                eVar.a(De.d.e);
                eVar.a(De.d.f1963n);
                eVar.a(De.d.f1964o);
                eVar.a(De.d.f1966q);
                eVar.a(De.d.f1948b0);
                eVar.a(De.d.f1969t);
                C0945l c0945l = new C0945l();
                eVar.e = c0945l;
                c0945l.b(null);
                C0939f c0939f = new C0939f();
                eVar.d = c0939f;
                c0939f.b(null);
                C0949p c0949p = new C0949p(eVar.f3524t);
                eVar.f3510f = c0949p;
                c0949p.b(null);
                eVar.f3526v = new Ge.h();
                eVar.f3527w = Be.m.b;
                LogRE.d("LivePhotoRenderEngine", "LivePhotoRenderEngine init");
                Trace.endSection();
                return;
            case 8:
                O5.k kVar2 = (O5.k) this.b;
                if (kVar2.f6013q != null) {
                    Log.d("ZoomMap", "removePipWindowTextureView: E", new Object[0]);
                    ViewGroup viewGroup = (ViewGroup) kVar2.f6013q.getParent();
                    if (viewGroup != null) {
                        viewGroup.removeView(kVar2.f6013q);
                    }
                    Log.d("ZoomMap", "removePipWindowTextureView: X", new Object[0]);
                    return;
                }
                return;
            case 9:
                OfflineSessionManager.getInstance().tryCloseOfflineSession(((P5.J0) this.b).e());
                return;
            case 10:
                ((FragmentWatermark) this.b).b.setAlpha(1.0f);
                return;
            case 11:
                ((FragmentFriendHost) this.b).lambda$showInviteDialog$12();
                return;
            case 12:
                EditText editText = (EditText) this.b;
                editText.setFocusable(true);
                editText.setFocusableInTouchMode(true);
                editText.requestFocus();
                Object systemService2 = editText.getContext().getApplicationContext().getSystemService("input_method");
                if (systemService2 instanceof InputMethodManager) {
                    ((InputMethodManager) systemService2).showSoftInput(editText, 0);
                    return;
                }
                return;
            case 13:
                FragmentIDCard fragmentIDCard = (FragmentIDCard) this.b;
                RectF iDCardRectF = fragmentIDCard.f18494a.getIDCardRectF();
                int width = fragmentIDCard.b.getWidth();
                int height = fragmentIDCard.b.getHeight();
                if (Xb.I.d(fragmentIDCard.b)) {
                    fragmentIDCard.b.setTranslationX((width / 2.0f) - C3294f.f28101g);
                } else {
                    fragmentIDCard.b.setTranslationX((-width) / 2.0f);
                }
                fragmentIDCard.b.setTranslationY((-height) / 2.0f);
                if (C3294f.z()) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.getClass();
                    if (C3593b.T()) {
                        f10 = (iDCardRectF.left + iDCardRectF.right) / 2.0f;
                        f11 = (height / 2.0f) + iDCardRectF.top + fragmentIDCard.f18500j;
                    } else {
                        f10 = (iDCardRectF.right - (height / 2.0f)) - fragmentIDCard.f18500j;
                        f11 = (iDCardRectF.top + iDCardRectF.bottom) / 2.0f;
                        fragmentIDCard.b.setRotation(90.0f);
                    }
                }
                TextView textView = fragmentIDCard.b;
                textView.setTranslationX(textView.getTranslationX() + f10);
                TextView textView2 = fragmentIDCard.b;
                textView2.setTranslationY(textView2.getTranslationY() + f11);
                return;
            case 14:
                ProcessLifecycleOwner.delayedPauseRunnable$lambda$0((ProcessLifecycleOwner) this.b);
                return;
            case 15:
                We.n nVar = C2800e.f23013a;
                Activity activity = (Activity) this.b;
                kotlin.jvm.internal.l.f(activity, "<this>");
                if (((Boolean) C2800e.f23013a.getValue()).booleanValue()) {
                    C2802g.a(activity);
                    Intent intent = new Intent("android.intent.action.VIEW");
                    intent.setData(Uri.parse("google://lens"));
                    intent.setPackage("com.google.android.googlequicksearchbox");
                    zA = C1112b.a(activity, intent, 20230407);
                } else {
                    Log.d("GoogleLensHelper", "launchLens: lens not installed", new Object[0]);
                    zA = false;
                }
                if (!zA) {
                    b4.c(activity, R.string.gsp, false);
                    return;
                } else {
                    Xb.G.a();
                    ((CameraMainViewModel) new ViewModelProvider((ViewModelStoreOwner) activity).get(CameraMainViewModel.class)).c().ifPresent(new H(c6 == true ? 1 : 0));
                    return;
                }
            case 16:
                ((FragmentMainContent) this.b).f13372j.setVisibility(0);
                return;
            case 17:
                ((BaseBeautyMakeupFragment) this.b).f13566u.scroll(0, -1);
                return;
            case 18:
                ((SuperMoonModule) this.b).configParallelSession();
                return;
            case 19:
                ((VideoModule) this.b).lambda$doStop$35();
                return;
            case 20:
                ((DragLayout) this.b).setState(4);
                return;
            case 21:
                ((View) this.b).sendAccessibilityEvent(128);
                return;
            case 22:
                ((CarouselLayoutManager) this.b).refreshKeylineState();
                return;
            case 23:
                IDMBase.m38init$lambda9$lambda8((IDMBase) this.b);
                return;
            case 24:
                LogU.i(((FragmentVVProcess) this.b).TAG, "showShareSheet onClick negative");
                return;
            case 25:
                AuthoriseActivity authoriseActivity = (AuthoriseActivity) this.b;
                AlertDialog alertDialog = authoriseActivity.e;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                }
                authoriseActivity.Ji(VideoCastService.e.f18606c);
                Intent intent2 = new Intent();
                intent2.setClass(authoriseActivity, WaitingActivity.class);
                intent2.addFlags(268435456);
                intent2.addFlags(32768);
                intent2.addFlags(8388608);
                intent2.addFlags(1073741824);
                intent2.putExtra("ShowCameraWhenLocked", true);
                intent2.putExtra("StartActivityWhenLocked", true);
                authoriseActivity.startActivity(intent2);
                authoriseActivity.overridePendingTransition(0, 0);
                return;
            case 26:
                hd.f fVar = (hd.f) this.b;
                if (fVar.f22447e0 == null) {
                    Log.e("MIMOJI_MimojiFu2ControlImpl", "updateVersion glBusiness is not initialize", new Object[0]);
                    return;
                }
                Tc.v vVar = fVar.f22474s;
                synchronized (vVar) {
                    vVar.d = true;
                }
                vVar.f8603a = false;
                hd.f.m();
                fVar.f22468p.c();
                fVar.s();
                Gd.d dVar2 = Gd.d.f3091h;
                String str = Tc.t.f8590f;
                dVar2.k(str);
                try {
                    ud.d.b(str, null);
                    synchronized (vVar) {
                        vVar.d = false;
                    }
                    nd.e eVar2 = fVar.f22447e0;
                    int iH = dVar2.h();
                    eVar2.f26768o = iH;
                    eVar2.e = eVar2.f26758c.b(iH);
                    Tc.u uVar = vVar.f8604c;
                    if (uVar != null) {
                        uVar.f11664c = true;
                    }
                    fVar.T();
                    return;
                } catch (UnsatisfiedLinkError e2) {
                    Log.e("MIMOJI_MimojiFu2ControlImpl", "updateVersion: error " + e2.getMessage(), new Object[0]);
                    fVar.f22473r0 = false;
                    V3.E0.impl().ifPresent(new C2701c(objArr == true ? 1 : 0));
                    return;
                }
            case 27:
                ActionBarView actionBarView = (ActionBarView) this.b;
                LifecycleOwner lifecycleOwner = actionBarView.f25074p0;
                if ((lifecycleOwner != null ? lifecycleOwner.getLifecycle().getState().equals(Lifecycle.State.RESUMED) : true) && (cVar = actionBarView.f25027P0) != null && actionBarView.f25231k) {
                    cVar.s();
                    return;
                }
                return;
            case 28:
                ArrayList<String> arrayList2 = CameraPreferenceFragment.f14574c0;
                CameraPreferenceFragment cameraPreferenceFragment = (CameraPreferenceFragment) this.b;
                cameraPreferenceFragment.mi();
                cameraPreferenceFragment.ri();
                return;
            default:
                Camera2Module camera2Module = ((C3461e) this.b).f28950a.get();
                if (camera2Module != null) {
                    camera2Module.getUserEventMgr().enableCameraControls(false);
                    camera2Module.doAttach();
                    camera2Module.getUserEventMgr().enableCameraControls(true);
                    return;
                }
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ RunnableC0532a0(Object obj, int i10) {
        this.f242a = i10;
        this.b = obj;
    }
}

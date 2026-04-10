package com.android.camera.base.activity;

import Bg.m;
import Eg.C0833f;
import Eg.X;
import Hg.InterfaceC0882e;
import Hg.g;
import Hg.y;
import P9.B;
import Q1.d;
import R.e;
import R.f;
import R.i;
import S.c;
import We.l;
import We.n;
import We.s;
import android.os.Bundle;
import android.os.Looper;
import android.view.WindowManager;
import androidx.annotation.IntRange;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import androidx.view.ViewModelStore;
import androidx.view.viewmodel.CreationExtras;
import b1.InterfaceC1337a;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import com.android.camera.SensorStateManager;
import com.android.camera.base.activity.BaseActivity;
import com.android.camera.base.activity.BaseActivityViewModel;
import com.xiaomi.idm.api.IDMServer;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.internal.D;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import miuix.appcompat.app.AppCompatActivity;
import tv.danmaku.ijk.media.player.IjkMediaMeta;
import w7.C3593b;
import w7.C3594c;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000k\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0014\b&\u0018\u0000 02\u00020\u00012\u00020\u0002:\u00010B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0012\u0010\u001c\u001a\u00020\u00192\b\b\u0001\u0010\u001d\u001a\u00020\u001eH\u0016J\u0012\u0010\u001f\u001a\u00020\u00192\b\b\u0001\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0016J\b\u0010 \u001a\u00020\u001eH\u0017J\b\u0010!\u001a\u00020\u0019H\u0002J\b\u0010\"\u001a\u00020\u0019H\u0004J\b\u0010#\u001a\u00020$H\u0004J\u000e\u0010%\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u0010&J\b\u0010'\u001a\u00020(H&J\u0010\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020+H\u0016J \u0010,\u001a\u00020\u00192\u0006\u0010-\u001a\u00020.2\u0006\u0010*\u001a\u00020+2\u0006\u0010/\u001a\u00020$H\u0016R\u001c\u0010\u0005\u001a\u00020\u00068EX\u0084\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0007\u0010\u0004\u001a\u0004\b\u0005\u0010\bR\u001b\u0010\t\u001a\u00020\n8EX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\t\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/android/camera/base/activity/BaseActivity;", "Lmiuix/appcompat/app/AppCompatActivity;", "Lcom/android/camera/features/function/IBrightnessController;", "<init>", "()V", "sensorStateManager", "Lcom/android/camera/SensorStateManager;", "sensorStateManager$annotations", "()Lcom/android/camera/SensorStateManager;", "baseActivityViewModel", "Lcom/android/camera/base/activity/BaseActivityViewModel;", "()Lcom/android/camera/base/activity/BaseActivityViewModel;", "baseActivityViewModel$delegate", "Lkotlin/Lazy;", "storageDialog", "Lmiuix/appcompat/app/AlertDialog;", "getStorageDialog", "()Lmiuix/appcompat/app/AlertDialog;", "storageDialog$delegate", "ctaCallback", "com/android/camera/base/activity/BaseActivity$ctaCallback$1", "Lcom/android/camera/base/activity/BaseActivity$ctaCallback$1;", "lastScreenBrightness", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "setWindowBrightness", "brightness", "", "restoreWindowBrightness", "getWindowBrightness", "checkStorageStatePeriodically", "checkStorageState", "isStorageDialogShowing", "", "checkStorageStateInternal", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "identifier", "", "notifyLiteGalleryItemDeleted", "uri", "Landroid/net/Uri;", "shareMedia", IDMServer.PERSIST_TYPE_ACTIVITY, "Landroid/app/Activity;", "isVideo", "Companion", "base-module_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class BaseActivity extends AppCompatActivity implements InterfaceC1337a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f12764j = 0;
    public final SensorStateManager e = new SensorStateManager(this);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ViewModelLazy f12765f = new ViewModelLazy(D.f23411a.b(BaseActivityViewModel.class), new c(), new C9.a(this, 2), new d());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n f12766g = Ag.a.w(new m(this, 2));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f12767h = new b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f12768i = -1.0f;

    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f12769a;

        static {
            int[] iArr = new int[Lifecycle.Event.values().length];
            try {
                iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f12769a = iArr;
        }
    }

    public static final class b implements Q9.b {
        public b() {
        }

        @Override // Q9.b
        public final void a() {
            SensorStateManager sensorStateManager = BaseActivity.this.e;
            Looper mainLooper = Looper.getMainLooper();
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            String str = C3594c.f29858a;
            sensorStateManager.c(mainLooper);
        }
    }

    public static final class c extends Lambda implements InterfaceC2906a<ViewModelStore> {
        public c() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final ViewModelStore invoke() {
            return BaseActivity.this.getViewModelStore();
        }
    }

    public static final class d extends Lambda implements InterfaceC2906a<CreationExtras> {
        public d() {
            super(0);
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final CreationExtras invoke() {
            return BaseActivity.this.getDefaultViewModelCreationExtras();
        }
    }

    public BaseActivity() {
        getLifecycle().addObserver(new LifecycleEventObserver() { // from class: R.a
            @Override // androidx.view.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                int i10 = BaseActivity.f12764j;
                kotlin.jvm.internal.l.f(lifecycleOwner, "<unused var>");
                kotlin.jvm.internal.l.f(event, "event");
                int i11 = BaseActivity.a.f12769a[event.ordinal()];
                BaseActivity baseActivity = this.f8105a;
                switch (i11) {
                    case 1:
                        com.xiaomi.camera.cta.requester.c.d(baseActivity.f12767h);
                        final BaseActivityViewModel baseActivityViewModelKi = baseActivity.Ki();
                        baseActivityViewModelKi.getClass();
                        boolean z4 = C3593b.f29847h;
                        C3593b.C0436b.f29857a.getClass();
                        if (C3593b.G()) {
                            Lg.c cVar = X.f2441a;
                            n nVar = new n(baseActivityViewModelKi, Lg.b.f5006a, baseActivityViewModelKi);
                            com.xiaomi.camera.cta.requester.c.d(nVar);
                            baseActivityViewModelKi.addCloseable(new o(nVar));
                            baseActivityViewModelKi.addCloseable(new Closeable() { // from class: R.h
                                @Override // java.io.Closeable, java.lang.AutoCloseable
                                public final void close() {
                                    S.c cVar2 = (S.c) baseActivityViewModelKi.f12774c.getValue();
                                    cVar2.getClass();
                                    boolean z7 = C3593b.f29847h;
                                    C3593b.C0436b.f29857a.getClass();
                                    if (C3593b.G()) {
                                        SensorStateManager sensorStateManager = cVar2.f8327a;
                                        c.a aVar = (c.a) cVar2.f8328c.getValue();
                                        synchronized (sensorStateManager) {
                                            sensorStateManager.f12687e0.remove(aVar);
                                        }
                                        Q1.e.c().f7980a.d((d.InterfaceC0089d) cVar2.d.getValue());
                                    }
                                }
                            });
                            break;
                        }
                        break;
                    case 2:
                        BaseActivityViewModel baseActivityViewModelKi2 = baseActivity.Ki();
                        baseActivityViewModelKi2.getClass();
                        Lg.c cVar2 = X.f2441a;
                        l lVar = new l(baseActivityViewModelKi2, Lg.b.f5006a, baseActivityViewModelKi2);
                        com.xiaomi.camera.cta.requester.c.d(lVar);
                        baseActivityViewModelKi2.addCloseable(new m(lVar));
                        break;
                    case 3:
                        hb.b.c().a(baseActivity.Li().concat("_onResume"));
                        break;
                    case 4:
                        hb.b.c().a(baseActivity.Li().concat("_onPause"));
                        break;
                    case 5:
                        BaseActivityViewModel baseActivityViewModelKi3 = baseActivity.Ki();
                        baseActivityViewModelKi3.getClass();
                        Lg.c cVar3 = X.f2441a;
                        j jVar = new j(baseActivityViewModelKi3, Lg.b.f5006a, baseActivityViewModelKi3);
                        com.xiaomi.camera.cta.requester.c.d(jVar);
                        baseActivityViewModelKi3.addCloseable(new k(jVar));
                        break;
                    case 6:
                        baseActivity.e.k(false);
                        baseActivity.e.e();
                        com.xiaomi.camera.cta.requester.c.e(baseActivity.f12767h);
                        break;
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object Ji(BaseActivity baseActivity, AbstractC1446c abstractC1446c) {
        R.d dVar;
        baseActivity.getClass();
        if (abstractC1446c instanceof R.d) {
            dVar = (R.d) abstractC1446c;
            int i10 = dVar.f8109c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f8109c = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new R.d(baseActivity, abstractC1446c);
            }
        }
        Object objM = dVar.f8108a;
        Object obj = EnumC1371a.f11494a;
        int i11 = dVar.f8109c;
        if (i11 == 0) {
            l.b(objM);
            BaseActivityViewModel baseActivityViewModelKi = baseActivity.Ki();
            dVar.f8109c = 1;
            baseActivityViewModelKi.getClass();
            y yVar = new y(new i(2, null));
            Lg.c cVar = X.f2441a;
            objM = g.m(yVar, Lg.b.f5006a);
            if (objM == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(objM);
                return s.f9920a;
            }
            l.b(objM);
        }
        Lg.c cVar2 = X.f2441a;
        InterfaceC0882e interfaceC0882eM = g.m((InterfaceC0882e) objM, Lg.b.f5006a);
        e eVar = new e(baseActivity);
        dVar.f8109c = 2;
        if (interfaceC0882eM.collect(eVar, dVar) == obj) {
            return obj;
        }
        return s.f9920a;
    }

    public void Ac(@IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK) int i10) {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        float f10 = i10 / 255.0f;
        this.f12768i = f10;
        attributes.screenBrightness = f10;
        getWindow().setAttributes(attributes);
    }

    @Override // b1.InterfaceC1337a
    public final void Cb() {
        if (this.f12768i == -1.0f) {
            return;
        }
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.screenBrightness = this.f12768i / 255.0f;
        getWindow().setAttributes(attributes);
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v2, resolved type: VM */
    /* JADX WARN: Multi-variable type inference failed */
    public final BaseActivityViewModel Ki() {
        return (BaseActivityViewModel) this.f12765f.getValue();
    }

    public abstract String Li();

    @Override // b1.InterfaceC1337a
    @IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK)
    public final int Q5() {
        int iM = B.m(getWindow().getAttributes().screenBrightness * 255.0f);
        if (iM > 255) {
            return 255;
        }
        return iM;
    }

    public void fa(@IntRange(from = 0, to = IjkMediaMeta.AV_CH_LAYOUT_7POINT1_WIDE_BACK) int i10) {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        float f10 = i10 / 255.0f;
        attributes.screenBrightness = f10;
        this.f12768i = f10;
        getWindow().setAttributes(attributes);
    }

    @Override // miuix.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C0833f.b(LifecycleOwnerKt.getLifecycleScope(this), null, new f(this, null), 3);
    }
}

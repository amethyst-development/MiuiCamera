package com.android.camera.litegallery;

import A.A1;
import A.A2;
import A.B2;
import A.C0542c0;
import A.C0576j;
import A.C0644w3;
import A.D0;
import A.N;
import A.O;
import A.RunnableC0650y;
import A.ThreadFactoryC0575i3;
import A.W;
import A3.H2;
import A3.K;
import A3.Q;
import A3.n2;
import C3.C;
import E2.e;
import E2.q;
import F1.j;
import He.d;
import L0.L;
import L0.T;
import Nc.t;
import Tc.f;
import Xb.p;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.HandlerThread;
import android.provider.MediaStore;
import android.util.ArrayMap;
import android.util.LongSparseArray;
import androidx.annotation.MainThread;
import androidx.fragment.app.FragmentActivity;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import com.android.camera.base.activity.BaseActivity;
import com.android.camera.fragment.BaseFragment;
import com.android.camera.log.Log;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.microfilm.dualcam.mode.g;
import com.xiaomi.onetrack.util.ab;
import d3.i;
import gd.C2643b;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.FlowableEmitter;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import l4.w;
import m2.C2944b;
import m3.k;
import m3.n;
import m3.x;
import m3.y;
import miuix.appcompat.app.AlertDialog;

/* JADX INFO: loaded from: classes2.dex */
public class GalleryContainerManager implements LifecycleObserver {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f15485s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile GalleryContainerManager f15486t;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public HandlerThread f15490g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f15491h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BaseFragment f15492i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ExecutorService f15494k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public n f15498o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AlertDialog f15499p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f15500q;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f15493j = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile boolean f15495l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile boolean f15496m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f15497n = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f15501r = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList f15487a = new LinkedList();
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayMap<String, com.android.camera.litegallery.a> f15488c = new ArrayMap<>();
    public final LinkedList d = new LinkedList();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CopyOnWriteArrayList<y> f15489f = new CopyOnWriteArrayList<>();
    public final ConcurrentHashMap<com.android.camera.litegallery.a, Boolean> e = new ConcurrentHashMap<>();

    public interface a {
        void E9(Uri uri);

        void K9(int i10, boolean z4);

        void S(int i10);

        void U7(int i10, boolean z4);

        void fa(int i10);

        void n3();

        void v9();
    }

    static {
        String str = b.f15543a;
        f15485s = "LGal_".concat("GalleryContainerManager");
        f15486t = null;
    }

    private GalleryContainerManager() {
    }

    public static GalleryContainerManager d() {
        if (f15486t == null) {
            synchronized (GalleryContainerManager.class) {
                try {
                    if (f15486t == null) {
                        f15486t = new GalleryContainerManager();
                    }
                } finally {
                }
            }
        }
        return f15486t;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: com.android.camera.litegallery.GalleryContainerManager$a */
    /* JADX WARN: Multi-variable type inference failed */
    public final void a(a aVar) {
        Log.d(f15485s, "addListener: " + aVar + ", mAllItems.size(): " + this.f15487a.size(), new Object[0]);
        if (this.f15492i != aVar) {
            this.f15492i = (BaseFragment) aVar;
            if (aVar == 0 || !this.f15493j) {
                return;
            }
            aVar.n3();
        }
    }

    public final void b() {
        AlertDialog alertDialog = this.f15499p;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        Log.d(f15485s, "dismissDeleteDialog", new Object[0]);
        this.f15499p.dismiss();
        this.f15499p = null;
    }

    @MainThread
    public final int c(com.android.camera.litegallery.a aVar) {
        LinkedList linkedList = this.f15487a;
        if (linkedList.size() > 0) {
            return linkedList.indexOf(aVar);
        }
        return -1;
    }

    @MainThread
    public final int e(int i10) {
        int size = (this.f15487a.size() - 1) - i10;
        Log.d(f15485s, B2.e(i10, size, "getItemPositionInAdapter positionInList: ", ", positionInAdapter: "), new Object[0]);
        return size;
    }

    public final boolean f() {
        boolean zAnyMatch = this.b.stream().map(new C0576j(25)).filter(new D0(6)).anyMatch(new L(4));
        Log.d(f15485s, O.b("isAnyVideoPlaying: ", zAnyMatch), new Object[0]);
        return zAnyMatch;
    }

    public final void g() {
        String str = f15485s;
        Log.d(str, "notifyCheckValidDone", new Object[0]);
        this.e.clear();
        this.f15493j = true;
        Log.d(str, "checkNotCompleteRealJpegLoad", new Object[0]);
        this.b.stream().filter(new C(5)).forEach(new g(this, 11));
        Optional.ofNullable(this.f15492i).ifPresent(new i(7));
    }

    @MainThread
    public final void h(com.android.camera.litegallery.a aVar) {
        String str = f15485s;
        Log.d(str, "notifyDataReleased positionInList: " + c(aVar), new Object[0]);
        RecyclerBaseItemHolder recyclerBaseItemHolder = aVar.f15542i;
        if (recyclerBaseItemHolder != null) {
            recyclerBaseItemHolder.b();
            return;
        }
        Log.w(str, "notifyDataReleased item.getListener() == null, positionInList: " + c(aVar), new Object[0]);
    }

    public final void i(com.android.camera.litegallery.a aVar) {
        Log.d(f15485s, "pauseOtherVideoPlay currentItemPara: " + aVar, new Object[0]);
        this.b.stream().filter(new T(aVar, 3)).map(new C2944b(1)).filter(new d(1)).forEach(new C2643b(4));
    }

    public final void j(com.android.camera.litegallery.a aVar, boolean z4) {
        Optional.ofNullable(this.f15491h).ifPresent(new K(aVar, z4, 6));
    }

    public final void k(com.android.camera.litegallery.a aVar) {
        if ((aVar.f15537a & 4) == 4) {
            return;
        }
        if ((aVar.f15537a & 8) != 8) {
            b.a(aVar);
        } else {
            aVar.g(false);
            l(aVar);
        }
    }

    public final void l(com.android.camera.litegallery.a aVar) {
        Log.d(f15485s, "reloadItemWithConsumer", new Object[0]);
        Optional.ofNullable(b.a(aVar)).ifPresent(new S0.g(5, this, aVar));
    }

    public final void m(Runnable runnable) {
        Optional optionalOfNullable = Optional.ofNullable(null);
        if (optionalOfNullable.isPresent()) {
            ((BaseActivity) optionalOfNullable.get()).runOnUiThread(runnable);
        } else {
            Log.e(f15485s, "runOnMainThread mCamera is null", new Object[0]);
        }
    }

    public final void n(com.android.camera.litegallery.a aVar, FragmentActivity fragmentActivity) {
        String str = f15485s;
        Log.d(str, "showDeleteDialog", new Object[0]);
        if (aVar == null || fragmentActivity == null || fragmentActivity.isDestroyed()) {
            Log.w(str, "showDeleteDialog activity == null || activity.isDestroyed(), item: " + aVar, new Object[0]);
        } else {
            b();
            AlertDialog alertDialogB = p.b(fragmentActivity, fragmentActivity.getString(x.gallery_delete_dialog_title), fragmentActivity.getString(x.gallery_delete_dialog_msg), fragmentActivity.getString(x.gallery_delete_dialog_confirm), new A1(11, this, aVar), null, null, fragmentActivity.getString(x.dialog_button_cancel), new j(2));
            this.f15499p = alertDialogB;
            alertDialogB.setOnDismissListener(new t(this, 2));
        }
    }

    public final void o() {
        String str = m3.g.f24032a;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onCreate() {
        Log.d(f15485s, "onCreate", new Object[0]);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        Log.d(f15485s, "onDestroy", new Object[0]);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onStart() {
        CompletableFuture completableFutureExceptionally;
        int i10 = 5;
        int i11 = 1;
        int i12 = 8;
        int i13 = 7;
        String str = f15485s;
        Log.d(str, "onStart", new Object[0]);
        String str2 = f15485s;
        Log.d(str2, "init", new Object[0]);
        if (this.f15497n) {
            Log.d(str2, "already init", new Object[0]);
        } else {
            Log.d(str2, "mIsOpen " + this.f15495l, new Object[0]);
            if (this.f15495l) {
                this.f15497n = true;
                HandlerThread handlerThread = new HandlerThread("REAL_JPEG_LISTENER");
                this.f15490g = handlerThread;
                handlerThread.start();
                this.f15491h = new Handler(this.f15490g.getLooper());
                int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                int i14 = iAvailableProcessors < 7 ? 7 : iAvailableProcessors;
                Log.d(str2, C0644w3.i("availableProcessors: ", iAvailableProcessors), new Object[0]);
                this.f15494k = Executors.newFixedThreadPool(i14, new ThreadFactoryC0575i3("LiteGalleryLoader", 5));
                String str3 = k.f24036a;
                d().f15494k.execute(new Hc.b(2));
                n nVar = new n();
                nVar.f24041f = new LinkedList();
                nVar.f24040c = RxJavaPlugins.createSingleScheduler(new ThreadFactoryC0575i3("GalleryThumbnailLoader", 5));
                Flowable flowableCreate = Flowable.create(new com.google.android.material.search.d(nVar), BackpressureStrategy.LATEST);
                Scheduler scheduler = CameraSchedulers.sMainThreadScheduler;
                nVar.b = flowableCreate.observeOn(scheduler).doOnNext(new e(nVar, 6)).onBackpressureLatest().observeOn(nVar.f24040c, false, 1).doOnNext(new A2(nVar, i12)).observeOn(scheduler).doOnNext(new f(nVar, i13)).subscribe(new Fc.g(nVar, i10));
                nVar.e = Flowable.create(new Fc.b(nVar, 9), BackpressureStrategy.MISSING).observeOn(scheduler).observeOn(nVar.f24040c).doOnNext(new Q(nVar, i12)).observeOn(scheduler).doOnNext(new q(nVar, i13)).subscribe(new n2(nVar, i12));
                this.f15498o = nVar;
            } else {
                Log.d(str2, "init: not open", new Object[0]);
            }
        }
        Log.d(str, "checkValid mFirstOpenDate : " + this.f15501r, new Object[0]);
        this.f15493j = false;
        if (this.f15501r <= 0 || this.f15487a.size() <= 0) {
            g();
            return;
        }
        final long j10 = this.f15501r;
        String str4 = b.f15543a;
        Log.d(str4, "getAllMatchIdAsync", new Object[0]);
        ExecutorService executorService = d().f15494k;
        if (executorService == null || executorService.isShutdown()) {
            Log.w(str4, "getAllMatchIdAsync executor == null || executor.isShutdown()", new Object[0]);
            completableFutureExceptionally = null;
        } else {
            completableFutureExceptionally = CompletableFuture.supplyAsync(new Supplier() { // from class: m3.p
                @Override // java.util.function.Supplier
                public final Object get() {
                    StringBuilder sb2;
                    int i15;
                    String str5 = com.android.camera.litegallery.b.f15543a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    LongSparseArray longSparseArray = new LongSparseArray();
                    MediaStore.Files.getContentUri("external");
                    StringBuilder sbI = H2.i(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g(androidx.concurrent.futures.a.g((Build.VERSION.SDK_INT >= 30 ? "is_favorite != -1 AND " : "").concat("((("), "mime_type='image/jpeg'"), " OR "), "mime_type='image/heic'"), " OR "), "mime_type='image/gif'"), " OR "), "mime_type='image/x-adobe-dng'"), ") AND media_type = 1)"), " OR media_type = 3)"), " AND ");
                    String str6 = l4.C.f23450a;
                    String str7 = l4.C.b + File.separator + Environment.DIRECTORY_DCIM;
                    if (!l4.C.l() || l4.C.f(null, str7) <= 0) {
                        sb2 = new StringBuilder("bucket_id IN (");
                        sb2.append(l4.C.f23456j);
                        sb2.append(ab.b);
                        i15 = l4.C.f23458l;
                    } else {
                        sb2 = new StringBuilder("bucket_id IN (");
                        sb2.append(l4.C.f23456j);
                        sb2.append(ab.b);
                        sb2.append(l4.C.f23457k);
                        sb2.append(ab.b);
                        sb2.append(l4.C.f23458l);
                        sb2.append(ab.b);
                        i15 = l4.C.f23459m;
                    }
                    StringBuilder sbI2 = H2.i(W.h(sbI, C0542c0.k(sb2, ")", i15), " AND _size > 0"), " AND datetaken >= ");
                    long j11 = j10;
                    sbI2.append(j11);
                    String string = sbI2.toString();
                    Bundle bundle = new Bundle();
                    bundle.putString("android:query-arg-sql-sort-order", "datetaken DESC,_id DESC");
                    bundle.putString("android:query-arg-sql-selection", string);
                    try {
                        throw null;
                    } catch (Exception e) {
                        Log.w(str5, "getAllMatchId error: ", e);
                        Log.d(str5, "getAllMatchId cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + ", dateTaken: " + j11 + ", size: " + longSparseArray.size(), new Object[0]);
                        return longSparseArray;
                    }
                }
            }, executorService).exceptionally((Function) new C0576j(26));
        }
        Optional optionalOfNullable = Optional.ofNullable(completableFutureExceptionally);
        if (optionalOfNullable.isPresent()) {
            ((CompletableFuture) optionalOfNullable.get()).thenAccept((Consumer) new w(this, i11));
        } else {
            Log.e(str, "checkValid future is null", new Object[0]);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        String str = f15485s;
        StringBuilder sbJ = N.j(str, "onStop", new Object[0], "mIsOpen ");
        sbJ.append(this.f15495l);
        Log.d(str, sbJ.toString(), new Object[0]);
        if (this.f15495l) {
            Log.d(str, "close", new Object[0]);
            Log.d(str, "pauseAllVideoPlay", new Object[0]);
            i(null);
            b();
        } else {
            Log.d(str, "close skip", new Object[0]);
        }
        Log.d(str, "unInit", new Object[0]);
        if (!this.f15497n) {
            Log.d(str, "already unInit", new Object[0]);
            return;
        }
        this.f15497n = false;
        ExecutorService executorService = this.f15494k;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        this.f15494k = null;
        this.f15491h.removeCallbacksAndMessages(null);
        this.f15491h.post(new RunnableC0650y(this, 28));
        HandlerThread handlerThread = this.f15490g;
        if (handlerThread != null) {
            handlerThread.quitSafely();
            this.f15490g = null;
        }
        this.f15491h = null;
        n nVar = this.f15498o;
        if (nVar != null) {
            FlowableEmitter<com.android.camera.litegallery.a> flowableEmitter = nVar.f24039a;
            if (flowableEmitter != null) {
                flowableEmitter.onComplete();
            }
            nVar.f24039a = null;
            Disposable disposable = nVar.b;
            if (disposable != null && !disposable.isDisposed()) {
                nVar.b.dispose();
            }
            nVar.b = null;
            FlowableEmitter<com.android.camera.litegallery.a> flowableEmitter2 = nVar.d;
            if (flowableEmitter2 != null) {
                flowableEmitter2.onComplete();
            }
            nVar.d = null;
            Disposable disposable2 = nVar.e;
            if (disposable2 != null && !disposable2.isDisposed()) {
                nVar.e.dispose();
            }
            nVar.e = null;
            Scheduler scheduler = nVar.f24040c;
            if (scheduler != null) {
                scheduler.shutdown();
            }
            nVar.f24040c = null;
            nVar.f24041f.clear();
        }
        this.f15498o = null;
    }
}

package com.android.camera.data.observeable;

import A.X;
import A.b4;
import Ib.g;
import Ib.i;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.fragment.app.FragmentActivity;
import androidx.view.LifecycleOwner;
import c4.q;
import c4.t;
import com.android.camera.R;
import com.android.camera.data.observeable.RxData;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.resource.BaseResourceItem;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.xiaomi.camera.rx.CameraSchedulers;
import h0.AbstractC2668c;
import h0.C2669d;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class VMResource extends AbstractC2668c {
    private static final String TAG = "VMResource";
    private CompositeDisposable mDisposable;
    public RxData<HashMap<String, Integer>> mRxDownloadState = new RxData<>(new HashMap());

    @JacocoForceIgnore
    private boolean checkStatus(FragmentActivity activity) {
        if (!com.xiaomi.camera.cta.requester.c.c()) {
            Log.d(TAG, "check cta", new Object[0]);
            l.f(activity, "activity");
            com.xiaomi.camera.cta.requester.d.c(activity, null);
            return false;
        }
        if (Eh.a.d()) {
            return true;
        }
        Log.d(TAG, "check network", new Object[0]);
        b4.c(activity, R.string.fqc, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ObservableSource lambda$startAndGetDownloadDisposable$0(String str, I3.a aVar) throws Exception {
        return new t(aVar.f3692a, str).h(aVar.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ObservableSource lambda$startAndGetDownloadDisposable$1(BaseResourceItem baseResourceItem) throws Exception {
        String str = baseResourceItem.mZipPath;
        String str2 = baseResourceItem.baseArchivesFolder;
        q qVar = new q();
        qVar.f11672c = str;
        qVar.d = str2;
        return qVar.h(baseResourceItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ BaseResourceItem lambda$startAndGetDownloadDisposable$2(ObservableEmitter observableEmitter, BaseResourceItem baseResourceItem) throws Exception {
        if (observableEmitter != null) {
            observableEmitter.onNext(baseResourceItem);
        }
        return baseResourceItem;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAndGetDownloadDisposable$3(boolean z4, String str, BaseResourceItem baseResourceItem) throws Exception {
        trackResourceDownloadResult(baseResourceItem.f15870id, 5);
        Log.d(TAG, "download ok: " + baseResourceItem.f15870id, new Object[0]);
        updateItemState(baseResourceItem, 5);
        removeItem(baseResourceItem);
        if (z4) {
            Xb.t.b(str);
        }
    }

    private void removeItem(BaseResourceItem baseResourceItem) {
        ((HashMap) this.mRxDownloadState.b).remove(baseResourceItem.f15870id);
    }

    /* JADX DEBUG: Method merged with bridge method: lambda$startAndGetDownloadDisposable$4(Lcom/android/camera/resource/BaseResourceItem;Ljava/lang/Throwable;)V */
    /* JADX INFO: Access modifiers changed from: private */
    @JacocoForceIgnore
    /* JADX INFO: renamed from: throwError, reason: merged with bridge method [inline-methods] */
    public void lambda$startAndGetDownloadDisposable$4(Throwable th2, BaseResourceItem baseResourceItem) {
        trackResourceDownloadResult(baseResourceItem.f15870id, 4);
        Log.e(TAG, X.j(th2, new StringBuilder("download error")), new Object[0]);
        updateItemState(baseResourceItem, 4);
        updateItemState(baseResourceItem, 0);
    }

    private static void trackResourceDownloadResult(String str, int i10) {
        i iVar = new i();
        iVar.f3746a = "key_resource";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(str + "_" + i10, "attr_resource_download_result");
        iVar.d();
    }

    @Override // h0.AbstractC2668c
    public boolean achieveEndOfCycle() {
        return false;
    }

    public void onDestroy() {
        CompositeDisposable compositeDisposable = this.mDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // h0.AbstractC2668c
    @JacocoForceIgnore
    public void rollbackData() {
    }

    @MainThread
    public Disposable startAndGetDownloadDisposable(BaseResourceItem baseResourceItem, FragmentActivity fragmentActivity, ObservableEmitter<BaseResourceItem> observableEmitter, final boolean z4) {
        Observable observableFlatMap;
        Log.d(TAG, "check :" + baseResourceItem.f15870id, new Object[0]);
        if (!checkStatus(fragmentActivity)) {
            return null;
        }
        i iVar = new i();
        iVar.f3746a = "key_resource";
        g gVar = new g();
        gVar.f3742a = new LinkedHashMap();
        gVar.b = new LinkedHashMap();
        gVar.e = new LinkedHashMap();
        iVar.b = gVar;
        iVar.c(baseResourceItem.f15870id, "attr_resource_id");
        iVar.d();
        updateItemState(baseResourceItem, 2);
        final String str = baseResourceItem.mZipPath;
        if (baseResourceItem.uri.startsWith("http")) {
            observableFlatMap = new t(baseResourceItem.uri, str).h(baseResourceItem);
        } else {
            String downloadUrl = baseResourceItem.getDownloadUrl();
            I3.b bVar = new I3.b("https://i.mi.com/gallery/public/resource/download");
            bVar.i(TtmlNode.ATTR_ID, downloadUrl);
            bVar.f3693g = baseResourceItem;
            observableFlatMap = bVar.g(I3.a.class).flatMap(new G3.c(str, 3));
        }
        Disposable disposableSubscribe = observableFlatMap.observeOn(Schedulers.io()).flatMap(new C2669d(0)).map(new Rc.c(observableEmitter, 3)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Consumer() { // from class: h0.e
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws Exception {
                this.f22300a.lambda$startAndGetDownloadDisposable$3(z4, str, (BaseResourceItem) obj);
            }
        }, new com.android.camera.module.X(1, this, baseResourceItem));
        if (this.mDisposable == null) {
            this.mDisposable = new CompositeDisposable();
        }
        this.mDisposable.add(disposableSubscribe);
        return disposableSubscribe;
    }

    @MainThread
    public void startObservable(LifecycleOwner lifecycleOwner, Consumer<RxData.c<HashMap<String, Integer>>> consumer) {
        this.mRxDownloadState.a(lifecycleOwner).subscribe(consumer);
    }

    @MainThread
    public void updateItemState(BaseResourceItem baseResourceItem, Integer num) {
        if (baseResourceItem != null) {
            baseResourceItem.setState(num.intValue());
            HashMap map = (HashMap) this.mRxDownloadState.b;
            map.put(baseResourceItem.f15870id, num);
            this.mRxDownloadState.b(map);
            judge();
        }
    }
}

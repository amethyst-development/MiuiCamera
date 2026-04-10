package Tc;

import A.C0577j0;
import A.C0642w1;
import A.W0;
import A.Y0;
import A3.n2;
import Xb.J;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.android.camera.data.observeable.VMResource;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.mimoji.MimojiAvatarAdapterMM;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.xiaomi.camera.base.ui.fragments.BaseFragmentV2;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.common.bean.AvatarItem;
import com.xiaomi.mimoji.common.fragment.bottomlist.FragmentMimojiBottomList;
import hd.C2699a;
import id.C2770a;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipFile;
import miuix.appcompat.app.ProgressDialog;
import w7.C3593b;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"RestrictedApi"})
public final class l {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final CompositeDisposable f8549o = new CompositeDisposable();
    public WeakReference<Context> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f8551c;
    public u d;
    public VMResource e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public FragmentMimojiBottomList.d f8552f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public FragmentMimojiBottomList.c f8553g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public FragmentMimojiBottomList.b f8554h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f8555i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ObservableEmitter<Integer> f8556j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ObservableEmitter<Object> f8557k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f8558l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f8560n;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Handler f8559m = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f8550a = (v) Z.a.d().a(v.class);

    public class a extends c4.t<String> {
        public a(String str, String str2) {
            super(str, str2);
        }

        @Override // c4.AbstractC1425b, c4.n
        public final void a(long j10, long j11) {
            ProgressDialog progressDialog;
            int i10 = (int) ((j10 * 90) / j11);
            FragmentMimojiBottomList.c cVar = l.this.f8553g;
            if (cVar == null || (progressDialog = FragmentMimojiBottomList.this.f19370V) == null) {
                return;
            }
            if (cVar.f19402a != i10) {
                progressDialog.s(i10);
            }
            cVar.f19402a = i10;
        }
    }

    @JacocoForceIgnore
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f8562a = new l();
    }

    public final void a() {
        boolean z4 = true;
        this.f8558l = true;
        a aVar = this.f8555i;
        if (aVar != null) {
            aVar.c();
        }
        this.f8559m.post(new h(this, z4, this.f8550a.f8604c.c("add_state")));
    }

    public final void b(u uVar) {
        String str;
        if (this.e == null) {
            this.e = (VMResource) Z.a.d().a(VMResource.class);
        }
        final AvatarItem avatarItemC = uVar.c("add_state");
        this.e.updateItemState(avatarItemC, 7);
        final String str2 = t.c() + SplitConstants.DOT_ZIP;
        boolean z4 = C2770a.f22739a;
        boolean z7 = C3593b.f29847h;
        if (C3593b.C0436b.f29857a.E0()) {
            str = C2770a.a() + "pta_kit.zip";
        } else {
            str = null;
        }
        this.f8555i = new a(str, str2);
        Disposable disposableSubscribe = Observable.create(new C0642w1(this)).sample(120L, TimeUnit.MILLISECONDS).subscribe(new Gd.a(1, this, str2), new Consumer() { // from class: Tc.i
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f8546a.c(avatarItemC, (Throwable) obj);
            }
        });
        Disposable disposableSubscribe2 = this.f8555i.h(str2).observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: Tc.j
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws IOException {
                l lVar = this.f8547a;
                lVar.getClass();
                if (new File(t.c()).exists()) {
                    Xb.t.c(t.c() + File.separator);
                }
                lVar.f8558l = false;
                String str3 = t.c() + File.separator;
                ObservableEmitter<Integer> observableEmitter = lVar.f8556j;
                ZipFile zipFile = new ZipFile(str2);
                try {
                    File file = new File(str3);
                    Objects.requireNonNull(observableEmitter);
                    J.a(zipFile, file, new L2.i(observableEmitter));
                    zipFile.close();
                } catch (Throwable th2) {
                    try {
                        zipFile.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        }, new Consumer() { // from class: Tc.k
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f8548a.c(avatarItemC, (Throwable) obj);
            }
        });
        Disposable disposableSubscribe3 = Observable.create(new C0577j0(this, 2)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new Tc.a(this, avatarItemC, 0), new Consumer() { // from class: Tc.b
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.f8538a.c(avatarItemC, (Throwable) obj);
            }
        });
        CompositeDisposable compositeDisposable = f8549o;
        compositeDisposable.add(disposableSubscribe2);
        compositeDisposable.add(disposableSubscribe);
        compositeDisposable.add(disposableSubscribe3);
    }

    @JacocoForceIgnore
    public final void c(AvatarItem avatarItem, Throwable th2) {
        Log.e("exceptionProcess", th2.toString(), new Object[0]);
        String string = th2.toString();
        this.f8559m.post(new h(this, string.contains("CANCEL") || string.contains("Canceled"), avatarItem));
    }

    public final void d(u uVar) {
        if (uVar == null) {
            Log.e("MIMOJI_AvatarRepository", "mimojiList is null: ", new Object[0]);
            return;
        }
        if (!t.e()) {
            Z.a.g().B(false);
        }
        if (uVar.c("add_state") != null) {
            if (Z.a.g().g("material_download_state", false)) {
                uVar.c("add_state").setState(7);
            } else {
                uVar.c("add_state").setState(0);
            }
        }
        this.f8550a.f8604c = uVar;
        FragmentMimojiBottomList.d dVar = this.f8552f;
        if (dVar != null) {
            FragmentMimojiBottomList fragmentMimojiBottomList = FragmentMimojiBottomList.this;
            C2699a c2699a = fragmentMimojiBottomList.f19384h;
            c2699a.getClass();
            Gd.d.f3091h.l();
            u uVar2 = c2699a.f22429k.f8604c;
            int size = uVar2.b.size();
            ArrayList arrayList = new ArrayList();
            if (size > 0) {
                for (int i10 = 0; i10 < size; i10++) {
                    arrayList.add(uVar2.b(i10));
                }
            }
            if (fragmentMimojiBottomList.isAdded()) {
                Log.d(((BaseFragmentV2) fragmentMimojiBottomList).TAG, "onMimojiListUpdate: ", new Object[0]);
                fragmentMimojiBottomList.f19373Z = true;
                if (fragmentMimojiBottomList.f19379d0.f8603a) {
                    Completable.create(new O.a(fragmentMimojiBottomList.f19381f)).subscribe();
                    fragmentMimojiBottomList.s5(false);
                }
                if (fragmentMimojiBottomList.f19400y == null) {
                    VMResource vMResource = (VMResource) Z.a.d().a(VMResource.class);
                    fragmentMimojiBottomList.f19400y = vMResource;
                    vMResource.startObservable(fragmentMimojiBottomList, new Y0(dVar, 4));
                }
                MimojiAvatarAdapterMM mimojiAvatarAdapterMM = fragmentMimojiBottomList.f19385i;
                if (mimojiAvatarAdapterMM != null) {
                    mimojiAvatarAdapterMM.setItems(arrayList);
                    FragmentMimojiBottomList.Bi(arrayList.size());
                    AvatarItem avatarItem = (AvatarItem) fragmentMimojiBottomList.f19379d0.a(1);
                    List<AvatarItem> items = fragmentMimojiBottomList.f19385i.getItems();
                    if (items != null && avatarItem != null) {
                        int i11 = 0;
                        while (true) {
                            if (i11 >= items.size()) {
                                break;
                            }
                            AvatarItem avatarItem2 = items.get(i11);
                            if (avatarItem2 != null && avatarItem2.f19358j.equals(avatarItem.f19358j)) {
                                fragmentMimojiBottomList.f19394r = i11;
                                break;
                            }
                            i11++;
                        }
                    }
                    fragmentMimojiBottomList.f19385i.setLastSelectPosition(fragmentMimojiBottomList.f19394r);
                    fragmentMimojiBottomList.xi();
                    fragmentMimojiBottomList.f19385i.setRotation(fragmentMimojiBottomList.getDegree());
                    fragmentMimojiBottomList.f19385i.setRotation(0);
                    fragmentMimojiBottomList.f19385i.notifyDataSetChanged();
                }
            }
        }
        d0.j jVarG = Z.a.g();
        String str = uVar.d;
        u uVar3 = this.d;
        String str2 = uVar3 == null ? null : uVar3.f11663a;
        jVarG.f();
        jVarG.q(str, str2);
        jVarG.b();
    }

    public final void e(int i10) {
        if (i10 == 100) {
            try {
                u uVar = ((w) Z.a.d().a(w.class)).f8618a;
                if (uVar == null || uVar.f11664c) {
                    f(i10);
                } else {
                    d(uVar);
                }
            } catch (Exception e) {
                Log.w("MIMOJI_AvatarRepository", e);
            }
        }
    }

    public final void f(int i10) {
        Disposable disposableSubscribe;
        if (i10 == 100) {
            w wVar = (w) Z.a.d().a(w.class);
            String str = this.f8560n;
            wVar.getClass();
            disposableSubscribe = new c4.r("human.json", str, "mimoji_human_version").g(u.class).map(new W0(wVar, 4)).subscribeOn(Schedulers.io()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new n2(this, 5), new F3.h(this, 3));
        } else {
            disposableSubscribe = null;
        }
        if (disposableSubscribe != null) {
            f8549o.add(disposableSubscribe);
        }
    }
}

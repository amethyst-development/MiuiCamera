package G3;

import A.C0590l3;
import P5.AbstractC0984a;
import android.media.Image;
import com.xiaomi.camera.rx.CameraSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import v9.C3497a;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList<Image> f3002a = new LinkedList<>();
    public final LinkedList b = new LinkedList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f3003c = new ConcurrentHashMap(20);
    public final AtomicInteger d = new AtomicInteger(0);
    public final AtomicBoolean e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ReentrantReadWriteLock.ReadLock f3004f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ReentrantReadWriteLock.WriteLock f3005g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public WeakReference<AbstractC0984a.InterfaceC0086a> f3006h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PublishSubject<a> f3007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Disposable f3008j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final G3.a f3009k;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f3010a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3011c;
        public b d;
        public C3497a e;
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Image f3012a;
        public boolean b;
    }

    public e() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f3004f = reentrantReadWriteLock.readLock();
        this.f3005g = reentrantReadWriteLock.writeLock();
        this.f3009k = new G3.a(this, 0);
        PublishSubject<a> publishSubjectCreate = PublishSubject.create();
        this.f3007i = publishSubjectCreate;
        this.f3008j = publishSubjectCreate.observeOn(CameraSchedulers.sCameraWorkScheduler).map(new G3.b(this, 0)).map(new c(this, 0)).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new d(this, 0), new C0590l3(1));
    }

    public final void a(long j10, int i10, int i11, C3497a c3497a) {
        Disposable disposable;
        if (!this.e.get() || this.f3007i == null || (disposable = this.f3008j) == null || disposable.isDisposed()) {
            return;
        }
        a aVar = new a();
        aVar.f3010a = j10;
        aVar.b = i10;
        aVar.f3011c = i11;
        aVar.e = c3497a;
        this.f3007i.onNext(aVar);
    }
}

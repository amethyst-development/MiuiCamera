package G3;

import G3.e;
import aa.C1171b;
import android.media.Image;
import c2.C1416a;
import com.android.camera.log.Log;
import com.xiaomi.milive.data.LiveWorkspace;
import com.xiaomi.milive.ui.LiveWorkspaceActivity;
import h0.C2667b;
import io.reactivex.Observable;
import io.reactivex.functions.Function;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.internal.l;
import z8.C3765e;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2999a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b(Object obj, int i10) {
        this.f2999a = i10;
        this.b = obj;
    }

    @Override // io.reactivex.functions.Function
    public final Object apply(Object p02) {
        e eVar;
        boolean z4 = true;
        Object obj = this.b;
        switch (this.f2999a) {
            case 0:
                e.a aVar = (e.a) p02;
                e eVar2 = (e) obj;
                eVar2.getClass();
                long j10 = aVar.f3010a;
                ReentrantReadWriteLock.ReadLock readLock = eVar2.f3004f;
                readLock.lock();
                Image image = null;
                boolean z7 = false;
                try {
                    try {
                        StringBuilder sb2 = new StringBuilder("target timestamp is ");
                        sb2.append(j10);
                        sb2.append(" count size: ");
                        AtomicInteger atomicInteger = eVar2.d;
                        sb2.append(atomicInteger.get());
                        sb2.append(" queue size ");
                        LinkedList<Image> linkedList = eVar2.f3002a;
                        sb2.append(linkedList.size());
                        Log.d("CacheImageDecoder", sb2.toString(), new Object[0]);
                        ConcurrentHashMap concurrentHashMap = eVar2.f3003c;
                        if (concurrentHashMap.containsKey(Long.valueOf(j10))) {
                            Image image2 = (Image) concurrentHashMap.remove(Long.valueOf(j10));
                            try {
                                Log.d("CacheImageDecoder", "find image in cache " + j10 + " index " + linkedList.indexOf(image2), new Object[0]);
                                linkedList.remove(image2);
                                image = image2;
                                readLock.unlock();
                                z7 = z4;
                            } catch (Exception e) {
                                e = e;
                                image = image2;
                                Log.e("CacheImageDecoder", "error getAnchorImage " + e, new Object[0]);
                            }
                        } else {
                            Log.d("CacheImageDecoder", "could not find image in cache " + j10 + " use nearest", new Object[0]);
                            long j11 = Long.MAX_VALUE;
                            Image image3 = null;
                            for (Image image4 : linkedList) {
                                try {
                                    long jAbs = Math.abs(image4.getTimestamp() - j10);
                                    if (jAbs < j11) {
                                        StringBuilder sb3 = new StringBuilder();
                                        sb3.append("preview timestamp is ");
                                        eVar = eVar2;
                                        sb3.append(image4.getTimestamp());
                                        Log.d("CacheImageDecoder", sb3.toString(), new Object[0]);
                                        image3 = image4;
                                        j11 = jAbs;
                                    } else {
                                        eVar = eVar2;
                                    }
                                    eVar2 = eVar;
                                } catch (Exception e2) {
                                    e = e2;
                                    image = image3;
                                }
                            }
                            e eVar3 = eVar2;
                            if (image3 != null) {
                                Image image5 = (Image) concurrentHashMap.remove(Long.valueOf(image3.getTimestamp()));
                                try {
                                    linkedList.remove(image5);
                                    if (Math.abs(image5.getTimestamp() - j10) < 60000000) {
                                        Log.d("CacheImageDecoder", "nearest timestamp is small than 60000000, no gaussian", new Object[0]);
                                        image = image5;
                                        z4 = true;
                                        readLock.unlock();
                                        z7 = z4;
                                    } else if (j10 - image5.getTimestamp() > 60000000) {
                                        image5.close();
                                        LinkedList linkedList2 = eVar3.b;
                                        linkedList2.add(aVar);
                                        atomicInteger.decrementAndGet();
                                        Log.i("CacheImageDecoder", "anchor timestamp is bigger than the queue max timestamp, wait size: " + linkedList2.size(), new Object[0]);
                                    } else {
                                        image = image5;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    image = image5;
                                    Log.e("CacheImageDecoder", "error getAnchorImage " + e, new Object[0]);
                                }
                            } else {
                                image = image3;
                            }
                            z4 = false;
                            readLock.unlock();
                            z7 = z4;
                        }
                    } finally {
                        readLock.unlock();
                    }
                } catch (Exception e7) {
                    e = e7;
                }
                e.b bVar = new e.b();
                bVar.f3012a = image;
                bVar.b = z7;
                aVar.d = bVar;
                return aVar;
            case 1:
                int i10 = LiveWorkspaceActivity.f19336j;
                LiveWorkspaceActivity liveWorkspaceActivity = (LiveWorkspaceActivity) obj;
                liveWorkspaceActivity.getClass();
                LiveWorkspace liveWorkspace = new LiveWorkspace();
                liveWorkspaceActivity.f19340i = liveWorkspace;
                liveWorkspace.restoreWorkspace(190);
                return Boolean.TRUE;
            case 2:
                l.f(p02, "p0");
                return (Boolean) ((C1171b.a) obj).invoke(p02);
            case 3:
                C1416a c1416a = (C1416a) p02;
                ((C2667b) obj).f22298a = c1416a;
                return c1416a;
            default:
                Throwable it = (Throwable) p02;
                C3765e this$0 = (C3765e) obj;
                l.f(this$0, "this$0");
                l.f(it, "it");
                int i11 = this$0.f30663c + 1;
                this$0.f30663c = i11;
                return i11 <= this$0.f30662a ? Observable.timer(this$0.b, TimeUnit.MILLISECONDS) : Observable.error(it);
        }
    }
}

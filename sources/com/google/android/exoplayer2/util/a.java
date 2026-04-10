package com.google.android.exoplayer2.util;

import A.A2;
import L2.i;
import com.android.camera.log.FileLogger;
import com.google.android.exoplayer2.util.ListenerSet;
import com.xiaomi.camera.rx.CameraSchedulers;
import com.xiaomi.mimoji.mimojifu2.ui.fragment.FragmentFu2Emoticon;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.concurrent.CopyOnWriteArraySet;
import rb.e;
import rb.f;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f17782a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f17783c;
    public final /* synthetic */ Object d;

    public /* synthetic */ a(Object obj, int i10, int i11, Object obj2) {
        this.f17782a = i11;
        this.f17783c = obj;
        this.b = i10;
        this.d = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f17782a) {
            case 0:
                ListenerSet.lambda$queueEvent$0((CopyOnWriteArraySet) this.f17783c, this.b, (ListenerSet.Event) this.d);
                return;
            case 1:
                FragmentFu2Emoticon fragmentFu2Emoticon = (FragmentFu2Emoticon) this.f17783c;
                if (fragmentFu2Emoticon.f19565l != null) {
                    int size = (this.b * 100) / fragmentFu2Emoticon.f19575w.size();
                    fragmentFu2Emoticon.f19565l.s(size);
                    String str = File.separator;
                    String str2 = (String) this.d;
                    fragmentFu2Emoticon.f19572s.add(str2.substring(str2.lastIndexOf(str) + 1));
                    if (size == 100) {
                        FragmentFu2Emoticon.f19555W.add(Single.create(new i(fragmentFu2Emoticon)).subscribeOn(Schedulers.io()).observeOn(CameraSchedulers.sMainThreadScheduler).subscribe(new A2(fragmentFu2Emoticon, 7)));
                        return;
                    }
                    return;
                }
                return;
            case 2:
                FileLogger.lambda$d$5((String) this.f17783c, this.b, (String) this.d);
                return;
            default:
                e.f fVar = (e.f) this.f17783c;
                int i10 = this.b;
                String str3 = (String) this.d;
                synchronized (e.this.f27929m) {
                    try {
                        for (f fVar2 : e.this.f27929m) {
                            if (fVar2 != null) {
                                fVar2.onServiceError(i10, str3);
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
        }
    }
}

package A3;

import A.C0587l0;
import A.b4;
import V3.InterfaceC1065d0;
import com.android.camera.R;
import com.android.camera.fragment.top.C1528o;
import com.android.camera.log.Log;
import com.android.camera.ui.TextureVideoView;
import com.xiaomi.camera.basic.Global;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.function.Consumer;
import ob.C3107a;
import s0.C3290b;

/* JADX INFO: renamed from: A3.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC0674d1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f654a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f655c;

    public /* synthetic */ RunnableC0674d1(Object obj, boolean z4, int i10) {
        this.f654a = i10;
        this.f655c = obj;
        this.b = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f654a) {
            case 0:
                Optional<V3.N0> optionalImpl = V3.N0.impl();
                final b0.B0 b02 = (b0.B0) this.f655c;
                final boolean z4 = this.b;
                optionalImpl.ifPresent(new Consumer() { // from class: A3.j1
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        ((V3.N0) obj).onCustomWheelScroll(b02, z4);
                    }
                });
                break;
            case 1:
                ((TextureVideoView) this.f655c).f16652n = this.b;
                break;
            default:
                ob.q qVar = (ob.q) this.f655c;
                boolean z7 = this.b;
                if (z7) {
                    C3107a c3107a = qVar.d;
                    if (c3107a != null) {
                        c3107a.f27162f = false;
                    }
                    ob.j jVar = qVar.f27198f;
                    if (jVar.b != null) {
                        Log.d("FileChannelSession", "stopServer: ", new Object[0]);
                        ob.f fVar = jVar.b;
                        ExecutorService executorService = fVar.b;
                        if (executorService != null && !executorService.isShutdown() && !executorService.isTerminated()) {
                            executorService.execute(new B2(fVar, 25));
                        }
                        jVar.b = null;
                    }
                } else {
                    qVar.getClass();
                    Z.a.g().f20609l = false;
                    V3.j1.impl().ifPresent(new C0587l0(25));
                    C3107a c3107a2 = qVar.f27197c;
                    if (c3107a2 != null) {
                        boolean zA = c3107a2.a();
                        boolean z10 = qVar.f27197c.f27162f;
                        Log.d("SocketManager", A.M.f("onChannelClose: isConnected = ", ",FriendReady = ", zA, z10), new Object[0]);
                        ob.j jVar2 = qVar.f27198f;
                        if (z10) {
                            if (jVar2.f27189a != null) {
                                Log.d("FileChannelSession", "stopClient: ", new Object[0]);
                                ob.d dVar = jVar2.f27189a;
                                ExecutorService executorService2 = dVar.f27168c;
                                if (executorService2 != null && !executorService2.isShutdown() && !executorService2.isTerminated()) {
                                    executorService2.execute(new com.xiaomi.mimoji.common.module.f(dVar, 4));
                                }
                                jVar2.f27189a = null;
                            }
                            if (V3.U.impl().isPresent()) {
                                V3.U.impl().ifPresent(new a2.d(28));
                            } else if (!C3290b.Z()) {
                                b4.c(Global.getApplication(), R.string.gr7, false);
                            }
                            Ib.i iVar = new Ib.i();
                            iVar.f3746a = "key_multi_link_click";
                            Ib.g gVar = new Ib.g();
                            gVar.f3742a = new LinkedHashMap();
                            gVar.b = new LinkedHashMap();
                            gVar.e = new LinkedHashMap();
                            iVar.b = gVar;
                            iVar.a(new Nb.a("tips_exit_opposite", "master", null));
                            iVar.d();
                            if (V3.U.impl().isPresent()) {
                                InterfaceC1065d0.impl().ifPresent(new C1528o(18));
                            }
                        }
                        C3107a c3107a3 = qVar.f27197c;
                        c3107a3.f27162f = false;
                        if (zA) {
                            if (c3107a3 != null) {
                                c3107a3.f27160a.execute(new gd.i(c3107a3, 5));
                                qVar.f27197c = null;
                            }
                            if (jVar2.f27189a != null) {
                                Log.d("FileChannelSession", "stopClient: ", new Object[0]);
                                ob.d dVar2 = jVar2.f27189a;
                                ExecutorService executorService3 = dVar2.f27168c;
                                if (executorService3 != null && !executorService3.isShutdown() && !executorService3.isTerminated()) {
                                    executorService3.execute(new com.xiaomi.mimoji.common.module.f(dVar2, 4));
                                }
                                jVar2.f27189a = null;
                            }
                        }
                    }
                }
                Iterator it = qVar.b.iterator();
                while (it.hasNext()) {
                    ((ob.k) it.next()).onChannelClose(z7);
                }
                break;
        }
    }
}

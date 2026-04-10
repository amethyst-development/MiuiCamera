package com.faceunity.toolbox.async;

import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ThreadPoolExecutor;", "invoke"}, k = 3, mv = {1, 1, 15})
public final class FUParallelScheduler$mThreadPool$2 extends Lambda implements InterfaceC2906a<ThreadPoolExecutor> {
    public static final FUParallelScheduler$mThreadPool$2 INSTANCE = new FUParallelScheduler$mThreadPool$2();

    public FUParallelScheduler$mThreadPool$2() {
        super(0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
    @Override // lf.InterfaceC2906a
    public final ThreadPoolExecutor invoke() {
        return new ThreadPoolExecutor(8, 128, 1L, TimeUnit.SECONDS, new LinkedBlockingDeque());
    }
}

package lc;

import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public interface i extends Executor {
    @Override // java.util.concurrent.Executor
    default void execute(Runnable runnable) {
        Objects.requireNonNull(runnable);
        runnable.run();
    }
}

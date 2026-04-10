package net.majorkernelpanic.streaming.io;

import java.util.Objects;
import java.util.function.Predicate;
import net.majorkernelpanic.streaming.io.ArrayByteBufferPool;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Predicate {
    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        return Objects.nonNull((ArrayByteBufferPool.Bucket) obj);
    }
}

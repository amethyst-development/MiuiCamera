package net.majorkernelpanic.streaming.io;

import java.util.function.ToLongFunction;
import net.majorkernelpanic.streaming.io.ArrayByteBufferPool;

/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class b implements ToLongFunction {
    @Override // java.util.function.ToLongFunction
    public final long applyAsLong(Object obj) {
        return ((ArrayByteBufferPool.Bucket) obj).size();
    }
}

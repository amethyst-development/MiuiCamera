package com.faceunity.pta_helper.gif;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GifImageIterator implements Iterator<GifImage> {
    public abstract void close();

    @Override // java.util.Iterator
    public abstract boolean hasNext();

    /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // java.util.Iterator
    public abstract GifImage next();

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}

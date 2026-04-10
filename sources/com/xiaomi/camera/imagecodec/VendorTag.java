package com.xiaomi.camera.imagecodec;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public abstract class VendorTag<K> {
    private final AtomicReference<Optional<K>> mCachedValue = new AtomicReference<>(Optional.empty());

    public abstract K create();

    public final K getKey() {
        if (!this.mCachedValue.get().isPresent()) {
            synchronized (this.mCachedValue) {
                try {
                    if (!this.mCachedValue.get().isPresent()) {
                        this.mCachedValue.set(Optional.ofNullable(create()));
                    }
                } finally {
                }
            }
        }
        return this.mCachedValue.get().get();
    }

    public abstract String getName();

    public String toString() {
        return getName();
    }
}

package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface BiMap<K, V> extends Map<K, V> {
    @CanIgnoreReturnValue
    @CheckForNull
    V forcePut(@ParametricNullness K k10, @ParametricNullness V v2);

    BiMap<V, K> inverse();

    @CanIgnoreReturnValue
    @CheckForNull
    V put(@ParametricNullness K k10, @ParametricNullness V v2);

    void putAll(Map<? extends K, ? extends V> map);

    /* JADX DEBUG: Method merged with bridge method: values()Ljava/util/Collection; */
    @Override // com.google.common.collect.BiMap
    Set<V> values();
}

package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.MapDifference;
import java.util.SortedMap;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface SortedMapDifference<K, V> extends MapDifference<K, V> {
    /* JADX DEBUG: Method merged with bridge method: entriesDiffering()Ljava/util/Map; */
    @Override // com.google.common.collect.MapDifference
    SortedMap<K, MapDifference.ValueDifference<V>> entriesDiffering();

    /* JADX DEBUG: Method merged with bridge method: entriesInCommon()Ljava/util/Map; */
    @Override // com.google.common.collect.MapDifference
    SortedMap<K, V> entriesInCommon();

    /* JADX DEBUG: Method merged with bridge method: entriesOnlyOnLeft()Ljava/util/Map; */
    @Override // com.google.common.collect.MapDifference
    SortedMap<K, V> entriesOnlyOnLeft();

    /* JADX DEBUG: Method merged with bridge method: entriesOnlyOnRight()Ljava/util/Map; */
    @Override // com.google.common.collect.MapDifference
    SortedMap<K, V> entriesOnlyOnRight();
}

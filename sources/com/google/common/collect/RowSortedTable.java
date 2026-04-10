package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Map;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface RowSortedTable<R, C, V> extends Table<R, C, V> {
    /* JADX DEBUG: Method merged with bridge method: rowKeySet()Ljava/util/Set; */
    @Override // com.google.common.collect.Table
    SortedSet<R> rowKeySet();

    /* JADX DEBUG: Method merged with bridge method: rowMap()Ljava/util/Map; */
    @Override // com.google.common.collect.Table
    SortedMap<R, Map<C, V>> rowMap();
}

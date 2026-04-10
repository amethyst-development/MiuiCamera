package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.collect.ImmutableMap;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.DoNotCall;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible(emulated = true, serializable = true)
@ElementTypesAreNonnullByDefault
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements BiMap<K, V> {

    public static final class Builder<K, V> extends ImmutableMap.Builder<K, V> {
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public Builder() {
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        public Builder(int i10) {
            super(i10);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: build()Lcom/google/common/collect/ImmutableMap; */
        @Override // com.google.common.collect.ImmutableMap.Builder
        public ImmutableBiMap<K, V> build() {
            return buildOrThrow();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: buildOrThrow()Lcom/google/common/collect/ImmutableMap; */
        @Override // com.google.common.collect.ImmutableMap.Builder
        public ImmutableBiMap<K, V> buildOrThrow() {
            if (this.size == 0) {
                return ImmutableBiMap.of();
            }
            sortEntries();
            this.entriesUsed = true;
            return new RegularImmutableBiMap(this.alternatingKeysAndValues, this.size);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: combine(Lcom/google/common/collect/ImmutableMap$Builder;)Lcom/google/common/collect/ImmutableMap$Builder; */
        @Override // com.google.common.collect.ImmutableMap.Builder
        @CanIgnoreReturnValue
        public Builder<K, V> combine(ImmutableMap.Builder<K, V> builder) {
            super.combine((ImmutableMap.Builder) builder);
            return this;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: orderEntriesByValue(Ljava/util/Comparator;)Lcom/google/common/collect/ImmutableMap$Builder; */
        @Override // com.google.common.collect.ImmutableMap.Builder
        @CanIgnoreReturnValue
        @Beta
        public Builder<K, V> orderEntriesByValue(Comparator<? super V> comparator) {
            super.orderEntriesByValue((Comparator) comparator);
            return this;
        }

        /* JADX DEBUG: Method merged with bridge method: put(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableMap$Builder; */
        @Override // com.google.common.collect.ImmutableMap.Builder
        @CanIgnoreReturnValue
        public Builder<K, V> put(K k10, V v2) {
            super.put((Object) k10, (Object) v2);
            return this;
        }

        /* JADX DEBUG: Method merged with bridge method: putAll(Ljava/util/Map;)Lcom/google/common/collect/ImmutableMap$Builder; */
        @Override // com.google.common.collect.ImmutableMap.Builder
        @CanIgnoreReturnValue
        public Builder<K, V> putAll(Map<? extends K, ? extends V> map) {
            super.putAll((Map) map);
            return this;
        }

        /* JADX DEBUG: Method merged with bridge method: put(Ljava/util/Map$Entry;)Lcom/google/common/collect/ImmutableMap$Builder; */
        @Override // com.google.common.collect.ImmutableMap.Builder
        @CanIgnoreReturnValue
        public Builder<K, V> put(Map.Entry<? extends K, ? extends V> entry) {
            super.put((Map.Entry) entry);
            return this;
        }

        /* JADX DEBUG: Method merged with bridge method: putAll(Ljava/lang/Iterable;)Lcom/google/common/collect/ImmutableMap$Builder; */
        @Override // com.google.common.collect.ImmutableMap.Builder
        @CanIgnoreReturnValue
        @Beta
        public Builder<K, V> putAll(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
            super.putAll((Iterable) iterable);
            return this;
        }
    }

    public static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
        private static final long serialVersionUID = 0;

        public SerializedForm(ImmutableBiMap<K, V> immutableBiMap) {
            super(immutableBiMap);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        /* JADX DEBUG: Method merged with bridge method: makeBuilder(I)Lcom/google/common/collect/ImmutableMap$Builder; */
        @Override // com.google.common.collect.ImmutableMap.SerializedForm
        public Builder<K, V> makeBuilder(int i10) {
            return new Builder<>(i10);
        }
    }

    public static <K, V> Builder<K, V> builder() {
        return new Builder<>();
    }

    @Beta
    public static <K, V> Builder<K, V> builderWithExpectedSize(int i10) {
        CollectPreconditions.checkNonnegative(i10, "expectedSize");
        return new Builder<>(i10);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <K, V> ImmutableBiMap<K, V> copyOf(Map<? extends K, ? extends V> map) {
        if (map instanceof ImmutableBiMap) {
            ImmutableBiMap<K, V> immutableBiMap = (ImmutableBiMap) map;
            if (!immutableBiMap.isPartialView()) {
                return immutableBiMap;
            }
        }
        return copyOf((Iterable) map.entrySet());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static <K, V> ImmutableBiMap<K, V> of() {
        return RegularImmutableBiMap.EMPTY;
    }

    @SafeVarargs
    public static <K, V> ImmutableBiMap<K, V> ofEntries(Map.Entry<? extends K, ? extends V>... entryArr) {
        return copyOf((Iterable) Arrays.asList(entryArr));
    }

    @Override // com.google.common.collect.BiMap
    @CheckForNull
    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    @CanIgnoreReturnValue
    public final V forcePut(K k10, V v2) {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Method merged with bridge method: inverse()Lcom/google/common/collect/BiMap; */
    @Override // com.google.common.collect.BiMap
    public abstract ImmutableBiMap<V, K> inverse();

    @Override // com.google.common.collect.ImmutableMap
    public Object writeReplace() {
        return new SerializedForm(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        return new RegularImmutableBiMap(new Object[]{k10, v2}, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: createValues()Lcom/google/common/collect/ImmutableCollection; */
    @Override // com.google.common.collect.ImmutableMap
    public final ImmutableSet<V> createValues() {
        throw new AssertionError("should never be called");
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2, K k11, V v10) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        CollectPreconditions.checkEntryNotNull(k11, v10);
        return new RegularImmutableBiMap(new Object[]{k10, v2, k11, v10}, 2);
    }

    /* JADX DEBUG: Method merged with bridge method: values()Lcom/google/common/collect/ImmutableCollection; */
    /* JADX DEBUG: Method merged with bridge method: values()Ljava/util/Collection; */
    /* JADX DEBUG: Method merged with bridge method: values()Ljava/util/Set; */
    @Override // com.google.common.collect.ImmutableMap, java.util.Map, com.google.common.collect.BiMap
    public ImmutableSet<V> values() {
        return inverse().keySet();
    }

    @Beta
    public static <K, V> ImmutableBiMap<K, V> copyOf(Iterable<? extends Map.Entry<? extends K, ? extends V>> iterable) {
        return new Builder(iterable instanceof Collection ? ((Collection) iterable).size() : 4).putAll((Iterable) iterable).build();
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2, K k11, V v10, K k12, V v11) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        CollectPreconditions.checkEntryNotNull(k11, v10);
        CollectPreconditions.checkEntryNotNull(k12, v11);
        return new RegularImmutableBiMap(new Object[]{k10, v2, k11, v10, k12, v11}, 3);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2, K k11, V v10, K k12, V v11, K k13, V v12) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        CollectPreconditions.checkEntryNotNull(k11, v10);
        CollectPreconditions.checkEntryNotNull(k12, v11);
        CollectPreconditions.checkEntryNotNull(k13, v12);
        return new RegularImmutableBiMap(new Object[]{k10, v2, k11, v10, k12, v11, k13, v12}, 4);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2, K k11, V v10, K k12, V v11, K k13, V v12, K k14, V v13) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        CollectPreconditions.checkEntryNotNull(k11, v10);
        CollectPreconditions.checkEntryNotNull(k12, v11);
        CollectPreconditions.checkEntryNotNull(k13, v12);
        CollectPreconditions.checkEntryNotNull(k14, v13);
        return new RegularImmutableBiMap(new Object[]{k10, v2, k11, v10, k12, v11, k13, v12, k14, v13}, 5);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2, K k11, V v10, K k12, V v11, K k13, V v12, K k14, V v13, K k15, V v14) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        CollectPreconditions.checkEntryNotNull(k11, v10);
        CollectPreconditions.checkEntryNotNull(k12, v11);
        CollectPreconditions.checkEntryNotNull(k13, v12);
        CollectPreconditions.checkEntryNotNull(k14, v13);
        CollectPreconditions.checkEntryNotNull(k15, v14);
        return new RegularImmutableBiMap(new Object[]{k10, v2, k11, v10, k12, v11, k13, v12, k14, v13, k15, v14}, 6);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2, K k11, V v10, K k12, V v11, K k13, V v12, K k14, V v13, K k15, V v14, K k16, V v15) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        CollectPreconditions.checkEntryNotNull(k11, v10);
        CollectPreconditions.checkEntryNotNull(k12, v11);
        CollectPreconditions.checkEntryNotNull(k13, v12);
        CollectPreconditions.checkEntryNotNull(k14, v13);
        CollectPreconditions.checkEntryNotNull(k15, v14);
        CollectPreconditions.checkEntryNotNull(k16, v15);
        return new RegularImmutableBiMap(new Object[]{k10, v2, k11, v10, k12, v11, k13, v12, k14, v13, k15, v14, k16, v15}, 7);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2, K k11, V v10, K k12, V v11, K k13, V v12, K k14, V v13, K k15, V v14, K k16, V v15, K k17, V v16) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        CollectPreconditions.checkEntryNotNull(k11, v10);
        CollectPreconditions.checkEntryNotNull(k12, v11);
        CollectPreconditions.checkEntryNotNull(k13, v12);
        CollectPreconditions.checkEntryNotNull(k14, v13);
        CollectPreconditions.checkEntryNotNull(k15, v14);
        CollectPreconditions.checkEntryNotNull(k16, v15);
        CollectPreconditions.checkEntryNotNull(k17, v16);
        return new RegularImmutableBiMap(new Object[]{k10, v2, k11, v10, k12, v11, k13, v12, k14, v13, k15, v14, k16, v15, k17, v16}, 8);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2, K k11, V v10, K k12, V v11, K k13, V v12, K k14, V v13, K k15, V v14, K k16, V v15, K k17, V v16, K k18, V v17) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        CollectPreconditions.checkEntryNotNull(k11, v10);
        CollectPreconditions.checkEntryNotNull(k12, v11);
        CollectPreconditions.checkEntryNotNull(k13, v12);
        CollectPreconditions.checkEntryNotNull(k14, v13);
        CollectPreconditions.checkEntryNotNull(k15, v14);
        CollectPreconditions.checkEntryNotNull(k16, v15);
        CollectPreconditions.checkEntryNotNull(k17, v16);
        CollectPreconditions.checkEntryNotNull(k18, v17);
        return new RegularImmutableBiMap(new Object[]{k10, v2, k11, v10, k12, v11, k13, v12, k14, v13, k15, v14, k16, v15, k17, v16, k18, v17}, 9);
    }

    public static <K, V> ImmutableBiMap<K, V> of(K k10, V v2, K k11, V v10, K k12, V v11, K k13, V v12, K k14, V v13, K k15, V v14, K k16, V v15, K k17, V v16, K k18, V v17, K k19, V v18) {
        CollectPreconditions.checkEntryNotNull(k10, v2);
        CollectPreconditions.checkEntryNotNull(k11, v10);
        CollectPreconditions.checkEntryNotNull(k12, v11);
        CollectPreconditions.checkEntryNotNull(k13, v12);
        CollectPreconditions.checkEntryNotNull(k14, v13);
        CollectPreconditions.checkEntryNotNull(k15, v14);
        CollectPreconditions.checkEntryNotNull(k16, v15);
        CollectPreconditions.checkEntryNotNull(k17, v16);
        CollectPreconditions.checkEntryNotNull(k18, v17);
        CollectPreconditions.checkEntryNotNull(k19, v18);
        return new RegularImmutableBiMap(new Object[]{k10, v2, k11, v10, k12, v11, k13, v12, k14, v13, k15, v14, k16, v15, k17, v16, k18, v17, k19, v18}, 10);
    }
}

package com.google.common.collect;

import com.google.common.annotations.Beta;
import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSortedSet;
import com.google.errorprone.annotations.DoNotCall;
import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible(emulated = true)
@ElementTypesAreNonnullByDefault
public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {
    final DiscreteDomain<C> domain;

    public ContiguousSet(DiscreteDomain<C> discreteDomain) {
        super(Ordering.natural());
        this.domain = discreteDomain;
    }

    @DoNotCall("Always throws UnsupportedOperationException")
    @Deprecated
    public static <E> ImmutableSortedSet.Builder<E> builder() {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Beta
    public static ContiguousSet<Integer> closed(int i10, int i11) {
        return create(Range.closed(Integer.valueOf(i10), Integer.valueOf(i11)), DiscreteDomain.integers());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Beta
    public static ContiguousSet<Integer> closedOpen(int i10, int i11) {
        return create(Range.closedOpen(Integer.valueOf(i10), Integer.valueOf(i11)), DiscreteDomain.integers());
    }

    public static <C extends Comparable> ContiguousSet<C> create(Range<C> range, DiscreteDomain<C> discreteDomain) {
        Preconditions.checkNotNull(range);
        Preconditions.checkNotNull(discreteDomain);
        try {
            Range<C> rangeIntersection = !range.hasLowerBound() ? range.intersection(Range.atLeast(discreteDomain.minValue())) : range;
            if (!range.hasUpperBound()) {
                rangeIntersection = rangeIntersection.intersection(Range.atMost(discreteDomain.maxValue()));
            }
            if (!rangeIntersection.isEmpty()) {
                Comparable comparableLeastValueAbove = range.lowerBound.leastValueAbove(discreteDomain);
                Objects.requireNonNull(comparableLeastValueAbove);
                Comparable comparableGreatestValueBelow = range.upperBound.greatestValueBelow(discreteDomain);
                Objects.requireNonNull(comparableGreatestValueBelow);
                if (Range.compareOrThrow(comparableLeastValueAbove, comparableGreatestValueBelow) <= 0) {
                    return new RegularContiguousSet(rangeIntersection, discreteDomain);
                }
            }
            return new EmptyContiguousSet(discreteDomain);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    @Override // com.google.common.collect.ImmutableSortedSet
    @GwtIncompatible
    public ImmutableSortedSet<C> createDescendingSet() {
        return new DescendingImmutableSortedSet(this);
    }

    /* JADX DEBUG: Method merged with bridge method: headSetImpl(Ljava/lang/Object;Z)Lcom/google/common/collect/ImmutableSortedSet; */
    @Override // com.google.common.collect.ImmutableSortedSet
    public abstract ContiguousSet<C> headSetImpl(C c6, boolean z4);

    public abstract ContiguousSet<C> intersection(ContiguousSet<C> contiguousSet);

    public abstract Range<C> range();

    public abstract Range<C> range(BoundType boundType, BoundType boundType2);

    /* JADX DEBUG: Method merged with bridge method: subSetImpl(Ljava/lang/Object;ZLjava/lang/Object;Z)Lcom/google/common/collect/ImmutableSortedSet; */
    @Override // com.google.common.collect.ImmutableSortedSet
    public abstract ContiguousSet<C> subSetImpl(C c6, boolean z4, C c10, boolean z7);

    /* JADX DEBUG: Method merged with bridge method: tailSetImpl(Ljava/lang/Object;Z)Lcom/google/common/collect/ImmutableSortedSet; */
    @Override // com.google.common.collect.ImmutableSortedSet
    public abstract ContiguousSet<C> tailSetImpl(C c6, boolean z4);

    @Override // java.util.AbstractCollection
    public String toString() {
        return range().toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Beta
    public static ContiguousSet<Long> closed(long j10, long j11) {
        return create(Range.closed(Long.valueOf(j10), Long.valueOf(j11)), DiscreteDomain.longs());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Beta
    public static ContiguousSet<Long> closedOpen(long j10, long j11) {
        return create(Range.closedOpen(Long.valueOf(j10), Long.valueOf(j11)), DiscreteDomain.longs());
    }

    /* JADX DEBUG: Method merged with bridge method: headSet(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableSortedSet; */
    /* JADX DEBUG: Method merged with bridge method: headSet(Ljava/lang/Object;)Ljava/util/SortedSet; */
    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    public ContiguousSet<C> headSet(C c6) {
        return headSetImpl((Comparable) Preconditions.checkNotNull(c6), false);
    }

    /* JADX DEBUG: Method merged with bridge method: subSet(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/ImmutableSortedSet; */
    /* JADX DEBUG: Method merged with bridge method: subSet(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/SortedSet; */
    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    public ContiguousSet<C> subSet(C c6, C c10) {
        Preconditions.checkNotNull(c6);
        Preconditions.checkNotNull(c10);
        Preconditions.checkArgument(comparator().compare(c6, c10) <= 0);
        return subSetImpl((Comparable) c6, true, (Comparable) c10, false);
    }

    /* JADX DEBUG: Method merged with bridge method: tailSet(Ljava/lang/Object;)Lcom/google/common/collect/ImmutableSortedSet; */
    /* JADX DEBUG: Method merged with bridge method: tailSet(Ljava/lang/Object;)Ljava/util/SortedSet; */
    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet, java.util.SortedSet
    public ContiguousSet<C> tailSet(C c6) {
        return tailSetImpl((Comparable) Preconditions.checkNotNull(c6), true);
    }

    /* JADX DEBUG: Method merged with bridge method: headSet(Ljava/lang/Object;Z)Lcom/google/common/collect/ImmutableSortedSet; */
    /* JADX DEBUG: Method merged with bridge method: headSet(Ljava/lang/Object;Z)Ljava/util/NavigableSet; */
    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @GwtIncompatible
    public ContiguousSet<C> headSet(C c6, boolean z4) {
        return headSetImpl((Comparable) Preconditions.checkNotNull(c6), z4);
    }

    /* JADX DEBUG: Method merged with bridge method: tailSet(Ljava/lang/Object;Z)Lcom/google/common/collect/ImmutableSortedSet; */
    /* JADX DEBUG: Method merged with bridge method: tailSet(Ljava/lang/Object;Z)Ljava/util/NavigableSet; */
    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @GwtIncompatible
    public ContiguousSet<C> tailSet(C c6, boolean z4) {
        return tailSetImpl((Comparable) Preconditions.checkNotNull(c6), z4);
    }

    /* JADX DEBUG: Method merged with bridge method: subSet(Ljava/lang/Object;ZLjava/lang/Object;Z)Lcom/google/common/collect/ImmutableSortedSet; */
    /* JADX DEBUG: Method merged with bridge method: subSet(Ljava/lang/Object;ZLjava/lang/Object;Z)Ljava/util/NavigableSet; */
    @Override // com.google.common.collect.ImmutableSortedSet, java.util.NavigableSet
    @GwtIncompatible
    public ContiguousSet<C> subSet(C c6, boolean z4, C c10, boolean z7) {
        Preconditions.checkNotNull(c6);
        Preconditions.checkNotNull(c10);
        Preconditions.checkArgument(comparator().compare(c6, c10) <= 0);
        return subSetImpl((Comparable) c6, z4, (Comparable) c10, z7);
    }
}

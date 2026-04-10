package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@GwtCompatible(serializable = true)
@ElementTypesAreNonnullByDefault
final class ReverseNaturalOrdering extends Ordering<Comparable<?>> implements Serializable {
    static final ReverseNaturalOrdering INSTANCE = new ReverseNaturalOrdering();
    private static final long serialVersionUID = 0;

    private ReverseNaturalOrdering() {
    }

    private Object readResolve() {
        return INSTANCE;
    }

    @Override // com.google.common.collect.Ordering
    public <S extends Comparable<?>> Ordering<S> reverse() {
        return Ordering.natural();
    }

    public String toString() {
        return "Ordering.natural().reverse()";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: compare(Ljava/lang/Object;Ljava/lang/Object;)I */
    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public int compare(Comparable<?> comparable, Comparable<?> comparable2) {
        Preconditions.checkNotNull(comparable);
        if (comparable == comparable2) {
            return 0;
        }
        return comparable2.compareTo(comparable);
    }

    /* JADX DEBUG: Method merged with bridge method: max(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E max(E e, E e2) {
        return (E) NaturalOrdering.INSTANCE.min(e, e2);
    }

    /* JADX DEBUG: Method merged with bridge method: min(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E min(E e, E e2) {
        return (E) NaturalOrdering.INSTANCE.max(e, e2);
    }

    /* JADX DEBUG: Method merged with bridge method: max(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E max(E e, E e2, E e4, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.min(e, e2, e4, eArr);
    }

    /* JADX DEBUG: Method merged with bridge method: min(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E min(E e, E e2, E e4, E... eArr) {
        return (E) NaturalOrdering.INSTANCE.max(e, e2, e4, eArr);
    }

    /* JADX DEBUG: Method merged with bridge method: max(Ljava/util/Iterator;)Ljava/lang/Object; */
    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E max(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.min(it);
    }

    /* JADX DEBUG: Method merged with bridge method: min(Ljava/util/Iterator;)Ljava/lang/Object; */
    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E min(Iterator<E> it) {
        return (E) NaturalOrdering.INSTANCE.max(it);
    }

    /* JADX DEBUG: Method merged with bridge method: max(Ljava/lang/Iterable;)Ljava/lang/Object; */
    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E max(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.min(iterable);
    }

    /* JADX DEBUG: Method merged with bridge method: min(Ljava/lang/Iterable;)Ljava/lang/Object; */
    @Override // com.google.common.collect.Ordering
    public <E extends Comparable<?>> E min(Iterable<E> iterable) {
        return (E) NaturalOrdering.INSTANCE.max(iterable);
    }
}

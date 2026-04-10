package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes3.dex */
@GwtIncompatible
@ElementTypesAreNonnullByDefault
interface SortedMultisetBridge<E> extends Multiset<E> {
    /* JADX DEBUG: Method merged with bridge method: elementSet()Ljava/util/Set; */
    @Override // com.google.common.collect.Multiset
    SortedSet<E> elementSet();
}

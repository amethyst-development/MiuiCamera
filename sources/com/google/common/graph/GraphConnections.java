package com.google.common.graph;

import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
interface GraphConnections<N, V> {
    void addPredecessor(N n5, V v2);

    @CanIgnoreReturnValue
    @CheckForNull
    V addSuccessor(N n5, V v2);

    Set<N> adjacentNodes();

    Iterator<EndpointPair<N>> incidentEdgeIterator(N n5);

    Set<N> predecessors();

    void removePredecessor(N n5);

    @CanIgnoreReturnValue
    @CheckForNull
    V removeSuccessor(N n5);

    Set<N> successors();

    @CheckForNull
    V value(N n5);
}

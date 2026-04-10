package com.google.common.graph;

import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@ElementTypesAreNonnullByDefault
interface BaseGraph<N> extends SuccessorsFunction<N>, PredecessorsFunction<N> {
    Set<N> adjacentNodes(N n5);

    boolean allowsSelfLoops();

    int degree(N n5);

    Set<EndpointPair<N>> edges();

    boolean hasEdgeConnecting(EndpointPair<N> endpointPair);

    boolean hasEdgeConnecting(N n5, N n10);

    int inDegree(N n5);

    ElementOrder<N> incidentEdgeOrder();

    Set<EndpointPair<N>> incidentEdges(N n5);

    boolean isDirected();

    ElementOrder<N> nodeOrder();

    Set<N> nodes();

    int outDegree(N n5);

    /* JADX DEBUG: Method merged with bridge method: predecessors(Ljava/lang/Object;)Ljava/lang/Iterable; */
    @Override // com.google.common.graph.PredecessorsFunction, com.google.common.graph.Graph
    Set<N> predecessors(N n5);

    /* JADX DEBUG: Method merged with bridge method: successors(Ljava/lang/Object;)Ljava/lang/Iterable; */
    @Override // com.google.common.graph.SuccessorsFunction, com.google.common.graph.Graph
    Set<N> successors(N n5);
}

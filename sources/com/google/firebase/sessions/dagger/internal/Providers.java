package com.google.firebase.sessions.dagger.internal;

import Ve.a;

/* JADX INFO: loaded from: classes3.dex */
public final class Providers {
    private Providers() {
    }

    public static <T> Provider<T> asDaggerProvider(final a<T> aVar) {
        Preconditions.checkNotNull(aVar);
        return new Provider<T>() { // from class: com.google.firebase.sessions.dagger.internal.Providers.1
            @Override // com.google.firebase.sessions.dagger.internal.Provider, Ve.a
            public T get() {
                return (T) aVar.get();
            }
        };
    }
}

package org.w3c.dom.events;

/* JADX INFO: loaded from: classes8.dex */
public interface EventTarget {
    void addEventListener(String str, EventListener eventListener, boolean z4);

    boolean dispatchEvent(Event event) throws EventException;

    void removeEventListener(String str, EventListener eventListener, boolean z4);
}

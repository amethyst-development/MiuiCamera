package org.w3c.dom.html;

import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes8.dex */
public interface HTMLCollection {
    int getLength();

    Node item(int i10);

    Node namedItem(String str);
}

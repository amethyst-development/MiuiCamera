package org.w3c.dom.events;

import org.w3c.dom.views.AbstractView;

/* JADX INFO: loaded from: classes8.dex */
public interface UIEvent extends Event {
    int getDetail();

    AbstractView getView();

    void initUIEvent(String str, boolean z4, boolean z7, AbstractView abstractView, int i10);
}

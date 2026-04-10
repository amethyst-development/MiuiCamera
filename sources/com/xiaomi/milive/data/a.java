package com.xiaomi.milive.data;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class a implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return LiveWorkspaceItem.lambda$restoreFromFolder$0((File) obj, (File) obj2);
    }
}

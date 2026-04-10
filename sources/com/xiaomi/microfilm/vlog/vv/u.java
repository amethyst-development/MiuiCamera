package com.xiaomi.microfilm.vlog.vv;

import java.io.File;
import java.util.Comparator;
import n9.C3009B;

/* JADX INFO: loaded from: classes6.dex */
public final class u implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19022a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f19022a) {
            case 0:
                File file = (File) obj;
                File file2 = (File) obj2;
                if (file.lastModified() == file2.lastModified()) {
                    return 0;
                }
                return file.lastModified() > file2.lastModified() ? 1 : -1;
            default:
                C3009B.a aVar = ((C3009B) obj).d;
                Double dValueOf = aVar != null ? Double.valueOf(aVar.f26687c) : null;
                C3009B.a aVar2 = ((C3009B) obj2).d;
                return Ti.b.c(dValueOf, aVar2 != null ? Double.valueOf(aVar2.f26687c) : null);
        }
    }
}

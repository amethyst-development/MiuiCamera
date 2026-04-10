package Nc;

import java.io.File;
import java.util.Comparator;

/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class A implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5750a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f5750a) {
            case 0:
                return Long.compare(((File) obj).lastModified(), ((File) obj2).lastModified());
            default:
                return Integer.compare(((Integer) obj).intValue(), ((Integer) obj2).intValue());
        }
    }
}

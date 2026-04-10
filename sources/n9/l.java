package n9;

import java.io.File;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends Lambda implements lf.l<File, String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f26716a = new l(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final String invoke(File file) {
        File obj = file;
        kotlin.jvm.internal.l.f(obj, "obj");
        return obj.getName();
    }
}

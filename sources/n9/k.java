package n9;

import java.io.File;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends Lambda implements lf.l<File, CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f26715a = new k(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final CharSequence invoke(File file) {
        String name = file.getName();
        kotlin.jvm.internal.l.e(name, "it.name");
        return name;
    }
}

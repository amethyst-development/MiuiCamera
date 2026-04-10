package N7;

import com.miui.camerainfra.cloudconfig.data.http.bean.Rule;
import kotlin.jvm.internal.Lambda;
import lf.l;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends Lambda implements l<Rule, CharSequence> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f5693a = new b(1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final CharSequence invoke(Rule rule) {
        Rule it = rule;
        kotlin.jvm.internal.l.f(it, "it");
        return it.f18078c + NameUtil.COLON + it.d;
    }
}

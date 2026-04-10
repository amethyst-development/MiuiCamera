package bc;

import android.view.KeyEvent;
import kotlin.jvm.internal.k;
import lf.l;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class e extends k implements l<g, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f11485a = new e(1, f.class, "handleTextViewEditorActionEvent", "handleTextViewEditorActionEvent$RxView__RxViewEditorActionKt(Lcom/xiaomi/camera/utils/rx/TextViewEditorActionEvent;)Z", 1);

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final Boolean invoke(g gVar) {
        KeyEvent keyEvent;
        g p02 = gVar;
        kotlin.jvm.internal.l.f(p02, "p0");
        return Boolean.valueOf(p02.b == 6 || ((keyEvent = p02.f11489c) != null && keyEvent.getKeyCode() == 66));
    }
}

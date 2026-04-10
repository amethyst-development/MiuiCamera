package bc;

import A.C0594m2;
import android.view.KeyEvent;
import android.widget.TextView;
import bc.AbstractC1368a;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements AbstractC1368a.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f11488a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final KeyEvent f11489c;

    public g(TextView view, int i10, KeyEvent keyEvent) {
        l.f(view, "view");
        this.f11488a = view;
        this.b = i10;
        this.f11489c = keyEvent;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return l.a(this.f11488a, gVar.f11488a) && this.b == gVar.b && l.a(this.f11489c, gVar.f11489c);
    }

    public final int hashCode() {
        int iA = C0594m2.a(this.b, this.f11488a.hashCode() * 31, 31);
        KeyEvent keyEvent = this.f11489c;
        return iA + (keyEvent == null ? 0 : keyEvent.hashCode());
    }

    public final String toString() {
        return "TextViewEditorActionEvent(view=" + this.f11488a + ", actionId=" + this.b + ", keyEvent=" + this.f11489c + ")";
    }
}

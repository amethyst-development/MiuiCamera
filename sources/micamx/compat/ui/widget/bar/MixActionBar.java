package micamx.compat.ui.widget.bar;

import android.annotation.SuppressLint;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0017J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0005\u0010\tJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\rR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lmicamx/compat/ui/widget/bar/MixActionBar;", "Lmicamx/compat/ui/widget/bar/MixBar;", "", "text", "LWe/s;", "setText", "(Ljava/lang/String;)V", "", "textId", "(I)V", "", "enable", "setStartViewEnable", "(Z)V", "setEndViewEnable", "setMiddleViewEnable", "Lmicamx/compat/ui/widget/bar/MixActionBar$a;", "actionBarClickListener", "Lmicamx/compat/ui/widget/bar/MixActionBar$a;", "getActionBarClickListener", "()Lmicamx/compat/ui/widget/bar/MixActionBar$a;", "setActionBarClickListener", "(Lmicamx/compat/ui/widget/bar/MixActionBar$a;)V", "a", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SuppressLint({"UseCompatLoadingForDrawables"})
public class MixActionBar extends MixBar {

    public interface a {
    }

    public final a getActionBarClickListener() {
        return null;
    }

    public final void setActionBarClickListener(a aVar) {
    }

    public final void setEnableView(int i10) {
    }

    public final void setEndViewEnable(boolean enable) {
        throw null;
    }

    public final void setMiddleViewEnable(boolean enable) {
        throw null;
    }

    public final void setStartViewEnable(boolean enable) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setText(String text) {
        l.f(text, "text");
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void setText(int textId) {
        if (textId > 0) {
            throw null;
        }
    }
}

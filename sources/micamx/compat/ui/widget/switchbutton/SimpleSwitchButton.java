package micamx.compat.ui.widget.switchbutton;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import micamx.compat.ui.widget.switchbutton.SwitchButton;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001J\u001b\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lmicamx/compat/ui/widget/switchbutton/SimpleSwitchButton;", "Lmicamx/compat/ui/widget/switchbutton/SwitchButton;", "", "", "items", "LWe/s;", "setItems", "(Ljava/util/List;)V", "Lmicamx/compat/ui/widget/switchbutton/SwitchButton$a$a;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnItemClickListener", "(Lmicamx/compat/ui/widget/switchbutton/SwitchButton$a$a;)V", "uicompat_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SimpleSwitchButton extends SwitchButton {
    public final void setItems(List<Object> items) {
        l.f(items, "items");
        Context context = getContext();
        l.e(context, "context");
        setAdapter(new a(items));
    }

    public final void setOnItemClickListener(SwitchButton.a.InterfaceC0341a listener) {
        l.f(listener, "listener");
    }
}

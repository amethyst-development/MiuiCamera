package sf;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: sf.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public interface InterfaceC3331c<R> extends InterfaceC3330b {
    R call(Object... objArr);

    R callBy(Map<InterfaceC3338j, ? extends Object> map);

    String getName();

    List<InterfaceC3338j> getParameters();

    InterfaceC3343o getReturnType();

    List<InterfaceC3344p> getTypeParameters();

    EnumC3347s getVisibility();

    boolean isAbstract();

    boolean isFinal();

    boolean isOpen();

    boolean isSuspend();
}

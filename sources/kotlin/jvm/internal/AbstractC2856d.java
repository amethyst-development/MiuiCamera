package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kf.C2850a;
import sf.EnumC3347s;
import sf.InterfaceC3331c;
import sf.InterfaceC3334f;
import sf.InterfaceC3338j;
import sf.InterfaceC3343o;
import sf.InterfaceC3344p;

/* JADX INFO: renamed from: kotlin.jvm.internal.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC2856d implements InterfaceC3331c, Serializable {
    public static final Object NO_RECEIVER = a.f23417a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient InterfaceC3331c reflected;
    private final String signature;

    /* JADX INFO: renamed from: kotlin.jvm.internal.d$a */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f23417a = new a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC2856d() {
        this(NO_RECEIVER);
    }

    @Override // sf.InterfaceC3331c
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // sf.InterfaceC3331c
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public InterfaceC3331c compute() {
        InterfaceC3331c interfaceC3331c = this.reflected;
        if (interfaceC3331c != null) {
            return interfaceC3331c;
        }
        InterfaceC3331c interfaceC3331cComputeReflected = computeReflected();
        this.reflected = interfaceC3331cComputeReflected;
        return interfaceC3331cComputeReflected;
    }

    public abstract InterfaceC3331c computeReflected();

    @Override // sf.InterfaceC3330b
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    @Override // sf.InterfaceC3331c
    public String getName() {
        return this.name;
    }

    public InterfaceC3334f getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? D.f23411a.c(cls, "") : D.f23411a.b(cls);
    }

    @Override // sf.InterfaceC3331c
    public List<InterfaceC3338j> getParameters() {
        return getReflected().getParameters();
    }

    public InterfaceC3331c getReflected() {
        InterfaceC3331c interfaceC3331cCompute = compute();
        if (interfaceC3331cCompute != this) {
            return interfaceC3331cCompute;
        }
        throw new C2850a();
    }

    @Override // sf.InterfaceC3331c
    public InterfaceC3343o getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // sf.InterfaceC3331c
    public List<InterfaceC3344p> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // sf.InterfaceC3331c
    public EnumC3347s getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // sf.InterfaceC3331c
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // sf.InterfaceC3331c
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // sf.InterfaceC3331c
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // sf.InterfaceC3331c
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AbstractC2856d(Object obj) {
        this(obj, null, null, null, false);
    }

    public AbstractC2856d(Object obj, Class cls, String str, String str2, boolean z4) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z4;
    }
}

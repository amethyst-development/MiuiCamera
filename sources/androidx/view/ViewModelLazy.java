package androidx.view;

import A.C0535a3;
import We.f;
import androidx.view.ViewModel;
import androidx.view.ViewModelProvider;
import androidx.view.viewmodel.CreationExtras;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import sf.InterfaceC3332d;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BC\b\u0007\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0013R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00028\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/lifecycle/ViewModelLazy;", "Landroidx/lifecycle/ViewModel;", "VM", "LWe/f;", "Lsf/d;", "viewModelClass", "Lkotlin/Function0;", "Landroidx/lifecycle/ViewModelStore;", "storeProducer", "Landroidx/lifecycle/ViewModelProvider$Factory;", "factoryProducer", "Landroidx/lifecycle/viewmodel/CreationExtras;", "extrasProducer", "<init>", "(Lsf/d;Llf/a;Llf/a;Llf/a;)V", "", "isInitialized", "()Z", "Lsf/d;", "Llf/a;", "cached", "Landroidx/lifecycle/ViewModel;", "getValue", "()Landroidx/lifecycle/ViewModel;", "value", "lifecycle-viewmodel_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ViewModelLazy<VM extends ViewModel> implements f<VM> {
    private VM cached;
    private final InterfaceC2906a<CreationExtras> extrasProducer;
    private final InterfaceC2906a<ViewModelProvider.Factory> factoryProducer;
    private final InterfaceC2906a<ViewModelStore> storeProducer;
    private final InterfaceC3332d<VM> viewModelClass;

    /* JADX INFO: renamed from: androidx.lifecycle.ViewModelLazy$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/viewmodel/CreationExtras$Empty;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class AnonymousClass1 extends Lambda implements InterfaceC2906a<CreationExtras.Empty> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(0);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // lf.InterfaceC2906a
        public final CreationExtras.Empty invoke() {
            return CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ViewModelLazy(InterfaceC3332d<VM> viewModelClass, InterfaceC2906a<? extends ViewModelStore> storeProducer, InterfaceC2906a<? extends ViewModelProvider.Factory> factoryProducer) {
        this(viewModelClass, storeProducer, factoryProducer, null, 8, null);
        l.f(viewModelClass, "viewModelClass");
        l.f(storeProducer, "storeProducer");
        l.f(factoryProducer, "factoryProducer");
    }

    @Override // We.f
    public boolean isInitialized() {
        return this.cached != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: lf.a<? extends androidx.lifecycle.ViewModelStore> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: lf.a<? extends androidx.lifecycle.ViewModelProvider$Factory> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: lf.a<? extends androidx.lifecycle.viewmodel.CreationExtras> */
    /* JADX WARN: Multi-variable type inference failed */
    public ViewModelLazy(InterfaceC3332d<VM> viewModelClass, InterfaceC2906a<? extends ViewModelStore> storeProducer, InterfaceC2906a<? extends ViewModelProvider.Factory> factoryProducer, InterfaceC2906a<? extends CreationExtras> extrasProducer) {
        l.f(viewModelClass, "viewModelClass");
        l.f(storeProducer, "storeProducer");
        l.f(factoryProducer, "factoryProducer");
        l.f(extrasProducer, "extrasProducer");
        this.viewModelClass = viewModelClass;
        this.storeProducer = storeProducer;
        this.factoryProducer = factoryProducer;
        this.extrasProducer = extrasProducer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: getValue()Ljava/lang/Object; */
    @Override // We.f
    public VM getValue() {
        VM vm = this.cached;
        if (vm != null) {
            return vm;
        }
        VM vm2 = (VM) new ViewModelProvider(this.storeProducer.invoke(), this.factoryProducer.invoke(), this.extrasProducer.invoke()).get(C0535a3.m(this.viewModelClass));
        this.cached = vm2;
        return vm2;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0006: CONSTRUCTOR 
      (r1v0 sf.d)
      (r2v0 lf.a)
      (r3v0 lf.a)
      (wrap:lf.a:?: TERNARY null = ((wrap:int:0x0000: ARITH (r5v0 int) & (8 int) A[WRAPPED]) != (0 int)) ? (wrap:lf.a:0x0004: SGET  A[WRAPPED] (LINE:7) androidx.lifecycle.ViewModelLazy.1.INSTANCE androidx.lifecycle.ViewModelLazy$1) : (r4v0 lf.a))
     A[MD:(sf.d<VM extends androidx.lifecycle.ViewModel>, lf.a<? extends androidx.lifecycle.ViewModelStore>, lf.a<? extends androidx.lifecycle.ViewModelProvider$Factory>, lf.a<? extends androidx.lifecycle.viewmodel.CreationExtras>):void (m)] (LINE:8) call: androidx.lifecycle.ViewModelLazy.<init>(sf.d, lf.a, lf.a, lf.a):void type: THIS */
    public /* synthetic */ ViewModelLazy(InterfaceC3332d interfaceC3332d, InterfaceC2906a interfaceC2906a, InterfaceC2906a interfaceC2906a2, InterfaceC2906a interfaceC2906a3, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3332d, interfaceC2906a, interfaceC2906a2, (i10 & 8) != 0 ? AnonymousClass1.INSTANCE : interfaceC2906a3);
    }
}

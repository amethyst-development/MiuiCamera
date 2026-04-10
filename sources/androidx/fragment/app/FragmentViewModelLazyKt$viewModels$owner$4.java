package androidx.fragment.app;

import androidx.view.ViewModelStoreOwner;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Landroidx/lifecycle/ViewModelStoreOwner;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
public final class FragmentViewModelLazyKt$viewModels$owner$4 extends Lambda implements InterfaceC2906a<ViewModelStoreOwner> {
    final /* synthetic */ InterfaceC2906a<ViewModelStoreOwner> $ownerProducer;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: lf.a<? extends androidx.lifecycle.ViewModelStoreOwner> */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FragmentViewModelLazyKt$viewModels$owner$4(InterfaceC2906a<? extends ViewModelStoreOwner> interfaceC2906a) {
        super(0);
        this.$ownerProducer = interfaceC2906a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke()Ljava/lang/Object; */
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // lf.InterfaceC2906a
    public final ViewModelStoreOwner invoke() {
        return this.$ownerProducer.invoke();
    }
}

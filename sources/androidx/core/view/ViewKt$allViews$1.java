package androidx.core.view;

import af.InterfaceC1188e;
import android.view.View;
import android.view.ViewGroup;
import bf.EnumC1371a;
import cf.AbstractC1451h;
import cf.InterfaceC1448e;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LBg/j;", "Landroid/view/View;", "LWe/s;", "<anonymous>", "(LBg/j;)V"}, k = 3, mv = {1, 8, 0})
@InterfaceC1448e(c = "androidx.core.view.ViewKt$allViews$1", f = "View.kt", l = {409, 411}, m = "invokeSuspend")
public final class ViewKt$allViews$1 extends AbstractC1451h implements lf.p<Bg.j<? super View>, InterfaceC1188e<? super We.s>, Object> {
    final /* synthetic */ View $this_allViews;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewKt$allViews$1(View view, InterfaceC1188e<? super ViewKt$allViews$1> interfaceC1188e) {
        super(2, interfaceC1188e);
        this.$this_allViews = view;
    }

    @Override // cf.AbstractC1444a
    public final InterfaceC1188e<We.s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
        ViewKt$allViews$1 viewKt$allViews$1 = new ViewKt$allViews$1(this.$this_allViews, interfaceC1188e);
        viewKt$allViews$1.L$0 = obj;
        return viewKt$allViews$1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    @Override // lf.p
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo1invoke(Bg.j<? super View> jVar, InterfaceC1188e<? super We.s> interfaceC1188e) {
        return ((ViewKt$allViews$1) create(jVar, interfaceC1188e)).invokeSuspend(We.s.f9920a);
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        int i10 = this.label;
        if (i10 == 0) {
            We.l.b(obj);
            Bg.j jVar = (Bg.j) this.L$0;
            View view = this.$this_allViews;
            this.L$0 = jVar;
            this.label = 1;
            jVar.c(view, this);
            return enumC1371a;
        }
        if (i10 == 1) {
            Bg.j jVar2 = (Bg.j) this.L$0;
            We.l.b(obj);
            View view2 = this.$this_allViews;
            if (view2 instanceof ViewGroup) {
                Bg.h<View> descendants = ViewGroupKt.getDescendants((ViewGroup) view2);
                this.L$0 = null;
                this.label = 2;
                jVar2.getClass();
                Object objF = jVar2.f(descendants.iterator(), this);
                if (objF != enumC1371a) {
                    objF = We.s.f9920a;
                }
                if (objF == enumC1371a) {
                    return enumC1371a;
                }
            }
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            We.l.b(obj);
        }
        return We.s.f9920a;
    }
}

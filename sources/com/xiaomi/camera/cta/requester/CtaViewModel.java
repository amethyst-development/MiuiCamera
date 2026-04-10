package com.xiaomi.camera.cta.requester;

import A.C0542c0;
import Hg.A;
import Hg.B;
import androidx.view.SavedStateHandle;
import androidx.view.ViewModel;
import com.android.camera.log.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0002\u0010\u0011B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/xiaomi/camera/cta/requester/CtaViewModel;", "Landroidx/lifecycle/ViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "_ctaStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/xiaomi/camera/cta/requester/CtaViewModel$CtaRequestState;", "ctaState", "Lkotlinx/coroutines/flow/StateFlow;", "getCtaState", "()Lkotlinx/coroutines/flow/StateFlow;", "setState", "", "newState", "Companion", "CtaRequestState", "cta-requester_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CtaViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SavedStateHandle f18351a;
    public final A b;

    public static abstract class a {

        /* JADX INFO: renamed from: com.xiaomi.camera.cta.requester.CtaViewModel$a$a, reason: collision with other inner class name */
        public static final class C0265a extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final C0265a f18352a = new C0265a();
        }

        public static final class b extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final b f18353a = new b();
        }

        public static final class c extends a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final int f18354a;

            public c(int i10) {
                this.f18354a = i10;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && this.f18354a == ((c) obj).f18354a;
            }

            public final int hashCode() {
                return Integer.hashCode(this.f18354a);
            }

            public final String toString() {
                return C0542c0.k(new StringBuilder("Result(code="), ")", this.f18354a);
            }
        }
    }

    public CtaViewModel(SavedStateHandle savedStateHandle) {
        l.f(savedStateHandle, "savedStateHandle");
        this.f18351a = savedStateHandle;
        this.b = B.a(l.a(savedStateHandle.get("cta_requesting_state"), Boolean.TRUE) ? a.b.f18353a : a.C0265a.f18352a);
    }

    public final void a(a newState) {
        A a10;
        Object value;
        l.f(newState, "newState");
        do {
            a10 = this.b;
            value = a10.getValue();
            Log.i("CtaViewModel", "cta request state is " + newState, new Object[0]);
            this.f18351a.set("cta_requesting_state", Boolean.valueOf(newState.equals(a.b.f18353a)));
        } while (!a10.compareAndSet(value, newState));
    }
}

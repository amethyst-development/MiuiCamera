package androidx.window.layout;

import Gg.c;
import Gg.h;
import Gg.j;
import Gg.k;
import Hg.InterfaceC0882e;
import Hg.InterfaceC0883f;
import Hg.y;
import We.s;
import af.InterfaceC1188e;
import android.app.Activity;
import androidx.core.util.Consumer;
import androidx.profileinstaller.b;
import androidx.window.layout.WindowInfoTrackerImpl;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.xiaomi.idm.api.IDMServer;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import lf.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/window/layout/WindowInfoTrackerImpl;", "Landroidx/window/layout/WindowInfoTracker;", "Landroidx/window/layout/WindowMetricsCalculator;", "windowMetricsCalculator", "Landroidx/window/layout/WindowBackend;", "windowBackend", "<init>", "(Landroidx/window/layout/WindowMetricsCalculator;Landroidx/window/layout/WindowBackend;)V", "Landroid/app/Activity;", IDMServer.PERSIST_TYPE_ACTIVITY, "LHg/e;", "Landroidx/window/layout/WindowLayoutInfo;", "windowLayoutInfo", "(Landroid/app/Activity;)LHg/e;", "Landroidx/window/layout/WindowMetricsCalculator;", "Landroidx/window/layout/WindowBackend;", "Companion", "window_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class WindowInfoTrackerImpl implements WindowInfoTracker {
    private static final int BUFFER_CAPACITY = 10;
    private final WindowBackend windowBackend;
    private final WindowMetricsCalculator windowMetricsCalculator;

    /* JADX INFO: renamed from: androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LHg/f;", "Landroidx/window/layout/WindowLayoutInfo;", "LWe/s;", "<anonymous>", "(LHg/f;)V"}, k = 3, mv = {1, 6, 0})
    @InterfaceC1448e(c = "androidx.window.layout.WindowInfoTrackerImpl$windowLayoutInfo$1", f = "WindowInfoTrackerImpl.kt", l = {54, 55}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends AbstractC1452i implements p<InterfaceC0883f<? super WindowLayoutInfo>, InterfaceC1188e<? super s>, Object> {
        final /* synthetic */ Activity $activity;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Activity activity, InterfaceC1188e<? super AnonymousClass1> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.$activity = activity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
        public static final void m26invokeSuspend$lambda0(h hVar, WindowLayoutInfo info) {
            l.e(info, "info");
            hVar.j(info);
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            AnonymousClass1 anonymousClass1 = WindowInfoTrackerImpl.this.new AnonymousClass1(this.$activity, interfaceC1188e);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX DEBUG: Method merged with bridge method: invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo1invoke(InterfaceC0883f<? super WindowLayoutInfo> interfaceC0883f, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((AnonymousClass1) create(interfaceC0883f, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0071 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[Catch: all -> 0x001e, TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:7:0x0018, B:18:0x0063, B:22:0x0076, B:24:0x007e, B:14:0x0035, B:17:0x005e), top: B:31:0x0006 }] */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0093  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0090 -> B:8:0x001b). Please report as a decompilation issue!!! */
        @Override // cf.AbstractC1444a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC0883f interfaceC0883f;
            Consumer<WindowLayoutInfo> consumer;
            j aVar;
            InterfaceC0883f interfaceC0883f2;
            j jVar;
            Object objA;
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    We.l.b(obj);
                    interfaceC0883f = (InterfaceC0883f) this.L$0;
                    final c cVarA = k.a(10, Gg.a.b, 4);
                    consumer = new Consumer() { // from class: androidx.window.layout.a
                        @Override // androidx.core.util.Consumer
                        public final void accept(Object obj2) {
                            WindowInfoTrackerImpl.AnonymousClass1.m26invokeSuspend$lambda0(cVarA, (WindowLayoutInfo) obj2);
                        }
                    };
                    WindowInfoTrackerImpl.this.windowBackend.registerLayoutChangeCallback(this.$activity, new b(), consumer);
                    aVar = new c.a();
                    this.L$0 = interfaceC0883f;
                    this.L$1 = consumer;
                    this.L$2 = aVar;
                    this.label = 1;
                    objA = aVar.a(this);
                    if (objA == enumC1371a) {
                    }
                } else if (i10 == 1) {
                    jVar = (j) this.L$2;
                    consumer = (Consumer) this.L$1;
                    interfaceC0883f2 = (InterfaceC0883f) this.L$0;
                    We.l.b(obj);
                    if (((Boolean) obj).booleanValue()) {
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    jVar = (j) this.L$2;
                    consumer = (Consumer) this.L$1;
                    interfaceC0883f2 = (InterfaceC0883f) this.L$0;
                    We.l.b(obj);
                    interfaceC0883f = interfaceC0883f2;
                    aVar = jVar;
                    this.L$0 = interfaceC0883f;
                    this.L$1 = consumer;
                    this.L$2 = aVar;
                    this.label = 1;
                    objA = aVar.a(this);
                    if (objA == enumC1371a) {
                        return enumC1371a;
                    }
                    j jVar2 = aVar;
                    interfaceC0883f2 = interfaceC0883f;
                    obj = objA;
                    jVar = jVar2;
                    if (((Boolean) obj).booleanValue()) {
                        WindowInfoTrackerImpl.this.windowBackend.unregisterLayoutChangeCallback(consumer);
                        return s.f9920a;
                    }
                    WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) jVar.next();
                    this.L$0 = interfaceC0883f2;
                    this.L$1 = consumer;
                    this.L$2 = jVar;
                    this.label = 2;
                    if (interfaceC0883f2.emit(windowLayoutInfo, this) == enumC1371a) {
                        return enumC1371a;
                    }
                    interfaceC0883f = interfaceC0883f2;
                    aVar = jVar;
                    this.L$0 = interfaceC0883f;
                    this.L$1 = consumer;
                    this.L$2 = aVar;
                    this.label = 1;
                    objA = aVar.a(this);
                    if (objA == enumC1371a) {
                    }
                }
            } catch (Throwable th2) {
                WindowInfoTrackerImpl.this.windowBackend.unregisterLayoutChangeCallback(consumer);
                throw th2;
            }
        }
    }

    public WindowInfoTrackerImpl(WindowMetricsCalculator windowMetricsCalculator, WindowBackend windowBackend) {
        l.f(windowMetricsCalculator, "windowMetricsCalculator");
        l.f(windowBackend, "windowBackend");
        this.windowMetricsCalculator = windowMetricsCalculator;
        this.windowBackend = windowBackend;
    }

    @Override // androidx.window.layout.WindowInfoTracker
    public InterfaceC0882e<WindowLayoutInfo> windowLayoutInfo(Activity activity) {
        l.f(activity, "activity");
        return new y(new AnonymousClass1(activity, null));
    }
}

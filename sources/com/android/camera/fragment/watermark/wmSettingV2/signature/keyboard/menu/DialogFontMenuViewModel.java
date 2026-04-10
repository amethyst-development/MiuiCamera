package com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu;

import Cg.m;
import Eg.C0833f;
import Eg.C0843k;
import Eg.F;
import Eg.X;
import Lg.b;
import Lg.c;
import Tc.e;
import V2.f;
import V2.g;
import W2.d;
import We.l;
import We.s;
import Xe.u;
import af.InterfaceC1188e;
import androidx.view.ViewModel;
import androidx.view.ViewModelKt;
import bf.EnumC1371a;
import cf.AbstractC1452i;
import cf.InterfaceC1448e;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.UnStickLiveData;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.MarketTextStyle;
import com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.textstyle.TextStyle;
import com.android.camera.log.Log;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import kotlin.Metadata;
import lf.p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0006J&\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0002\u0010\u0013R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/menu/DialogFontMenuViewModel;", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "_textStyleLiveData", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/UnStickLiveData;", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/textstyle/TextStyle;", "textStyleLiveData", "Landroidx/lifecycle/LiveData;", "getTextStyleLiveData", "()Landroidx/lifecycle/LiveData;", "downloadTextResource", "", "textStyle", "realDownloadResource", "Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/textstyle/MarketTextStyle;", "sourceUrl", "", "filePath", "(Lcom/android/camera/fragment/watermark/wmSettingV2/signature/keyboard/textstyle/MarketTextStyle;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app_globalRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DialogFontMenuViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UnStickLiveData<TextStyle> f15327a = new UnStickLiveData<>();

    @InterfaceC1448e(c = "com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.DialogFontMenuViewModel$downloadTextResource$1", f = "DialogFontMenuViewModel.kt", l = {43}, m = "invokeSuspend")
    public static final class a extends AbstractC1452i implements p<F, InterfaceC1188e<? super s>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15328a;
        public final /* synthetic */ TextStyle b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ DialogFontMenuViewModel f15329c;
        public final /* synthetic */ MarketTextStyle d;
        public final /* synthetic */ String e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f15330f;

        /* JADX INFO: renamed from: com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.DialogFontMenuViewModel$a$a, reason: collision with other inner class name */
        @InterfaceC1448e(c = "com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.menu.DialogFontMenuViewModel$downloadTextResource$1$result$1", f = "DialogFontMenuViewModel.kt", l = {45}, m = "invokeSuspend")
        public static final class C0214a extends AbstractC1452i implements p<F, InterfaceC1188e<? super TextStyle>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f15331a;
            public final /* synthetic */ DialogFontMenuViewModel b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public final /* synthetic */ MarketTextStyle f15332c;
            public final /* synthetic */ String d;
            public final /* synthetic */ String e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0214a(DialogFontMenuViewModel dialogFontMenuViewModel, MarketTextStyle marketTextStyle, String str, String str2, InterfaceC1188e<? super C0214a> interfaceC1188e) {
                super(2, interfaceC1188e);
                this.b = dialogFontMenuViewModel;
                this.f15332c = marketTextStyle;
                this.d = str;
                this.e = str2;
            }

            @Override // cf.AbstractC1444a
            public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
                return new C0214a(this.b, this.f15332c, this.d, this.e, interfaceC1188e);
            }

            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // lf.p
            /* JADX INFO: renamed from: invoke */
            public final Object mo1invoke(F f10, InterfaceC1188e<? super TextStyle> interfaceC1188e) {
                return ((C0214a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
            }

            @Override // cf.AbstractC1444a
            public final Object invokeSuspend(Object obj) {
                EnumC1371a enumC1371a = EnumC1371a.f11494a;
                int i10 = this.f15331a;
                MarketTextStyle marketTextStyle = this.f15332c;
                try {
                    if (i10 == 0) {
                        l.b(obj);
                        DialogFontMenuViewModel dialogFontMenuViewModel = this.b;
                        String str = this.d;
                        String str2 = this.e;
                        this.f15331a = 1;
                        obj = DialogFontMenuViewModel.a(dialogFontMenuViewModel, marketTextStyle, str, str2, this);
                        if (obj == enumC1371a) {
                            return enumC1371a;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        l.b(obj);
                    }
                    ((TextStyle) obj).f15346g = 3;
                    return (TextStyle) obj;
                } catch (Throwable unused) {
                    marketTextStyle.f15346g = 4;
                    return marketTextStyle;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TextStyle textStyle, DialogFontMenuViewModel dialogFontMenuViewModel, MarketTextStyle marketTextStyle, String str, String str2, InterfaceC1188e<? super a> interfaceC1188e) {
            super(2, interfaceC1188e);
            this.b = textStyle;
            this.f15329c = dialogFontMenuViewModel;
            this.d = marketTextStyle;
            this.e = str;
            this.f15330f = str2;
        }

        @Override // cf.AbstractC1444a
        public final InterfaceC1188e<s> create(Object obj, InterfaceC1188e<?> interfaceC1188e) {
            return new a(this.b, this.f15329c, this.d, this.e, this.f15330f, interfaceC1188e);
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // lf.p
        /* JADX INFO: renamed from: invoke */
        public final Object mo1invoke(F f10, InterfaceC1188e<? super s> interfaceC1188e) {
            return ((a) create(f10, interfaceC1188e)).invokeSuspend(s.f9920a);
        }

        @Override // cf.AbstractC1444a
        public final Object invokeSuspend(Object obj) {
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            int i10 = this.f15328a;
            DialogFontMenuViewModel dialogFontMenuViewModel = this.f15329c;
            if (i10 == 0) {
                l.b(obj);
                TextStyle textStyle = this.b;
                ((MarketTextStyle) textStyle).f15346g = 2;
                dialogFontMenuViewModel.f15327a.setValue(textStyle);
                c cVar = X.f2441a;
                b bVar = b.f5006a;
                C0214a c0214a = new C0214a(this.f15329c, this.d, this.e, this.f15330f, null);
                this.f15328a = 1;
                obj = C0833f.e(c0214a, bVar, this);
                if (obj == enumC1371a) {
                    return enumC1371a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                l.b(obj);
            }
            dialogFontMenuViewModel.f15327a.setValue((TextStyle) obj);
            return s.f9920a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(DialogFontMenuViewModel dialogFontMenuViewModel, MarketTextStyle marketTextStyle, final String url, final String fullFilePath, a.C0214a c0214a) throws Throwable {
        int i10 = 1;
        int i11 = 0;
        dialogFontMenuViewModel.getClass();
        C0843k c0843k = new C0843k(1, Ae.b.m(c0214a));
        c0843k.s();
        final d dVar = new d(marketTextStyle, c0843k);
        V2.a aVar = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.a.f15325a;
        kotlin.jvm.internal.l.f(url, "url");
        kotlin.jvm.internal.l.f(fullFilePath, "fullFilePath");
        Log.d("TextEditDialogViewModel", "download onStart: %s", (String) marketTextStyle.f10413c);
        if (kotlin.jvm.internal.l.a(u.c0(Cg.p.h0(fullFilePath, new String[]{"."}, 0, 6)), "mtz")) {
            File file = new File(m.N(fullFilePath, ".mtz", ".ttf"));
            if (file.exists()) {
                Log.d("MarketFontRequestManager", "file %s already downloaded", file);
                dVar.a(url);
            } else {
                Observable<R> newObservable = com.android.camera.fragment.watermark.wmSettingV2.signature.keyboard.mark.a.f15325a.b(url).f30651a.flatMap(new e(new V2.d(fullFilePath, i11), i10));
                kotlin.jvm.internal.l.e(newObservable, "newObservable");
                Scheduler schedulerIo = Schedulers.io();
                kotlin.jvm.internal.l.e(schedulerIo, "io(...)");
                Observable observableSubscribeOn = newObservable.subscribeOn(schedulerIo);
                kotlin.jvm.internal.l.e(observableSubscribeOn, "defaultObservable.subscribeOn(scheduler)");
                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                kotlin.jvm.internal.l.e(schedulerMainThread, "mainThread(...)");
                Observable observableObserveOn = observableSubscribeOn.observeOn(schedulerMainThread);
                kotlin.jvm.internal.l.e(observableObserveOn, "defaultObservable.observeOn(scheduler)");
                f fVar = new f(new V2.e(i11));
                g gVar = new g(dVar, url, i11);
                kotlin.jvm.internal.l.e(observableObserveOn.subscribe(fVar, new Fc.g(gVar, 8), new Action() { // from class: V2.h
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        Z2.d dVar2 = new Z2.d();
                        dVar2.f10420a = fullFilePath;
                        dVar2.d = "mtz";
                        dVar2.f10421c = new b(dVar, url);
                        dVar2.execute(new Void[0]);
                    }
                }), "defaultObservable.subscr…     onComplete\n        )");
            }
        }
        Object objQ = c0843k.q();
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objQ;
    }

    public final void b(TextStyle textStyle) {
        kotlin.jvm.internal.l.f(textStyle, "textStyle");
        MarketTextStyle marketTextStyle = (MarketTextStyle) textStyle;
        String str = marketTextStyle.f15344m;
        String strG = androidx.concurrent.futures.a.g(marketTextStyle.h(), ".mtz");
        if (str != null) {
            C0833f.b(ViewModelKt.getViewModelScope(this), null, new a(textStyle, this, marketTextStyle, str, strG, null), 3);
        } else {
            marketTextStyle.f15346g = 4;
            this.f15327a.setValue(textStyle);
        }
    }
}

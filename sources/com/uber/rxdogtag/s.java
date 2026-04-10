package com.uber.rxdogtag;

import com.uber.rxdogtag.RxDogTag;
import io.reactivex.Maybe;
import io.reactivex.MaybeObserver;
import io.reactivex.functions.BiFunction;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s implements RxDogTag.NonCheckingConsumer, BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f18184a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.uber.rxdogtag.DogTagObserver.onSubscribe(io.reactivex.disposables.Disposable):void, com.uber.rxdogtag.RxDogTag.installWithBuilder(com.uber.rxdogtag.RxDogTag$Configuration):void] */
    public /* synthetic */ s(Object obj) {
        this.f18184a = obj;
    }

    @Override // com.uber.rxdogtag.RxDogTag.NonCheckingConsumer
    public void accept(Object obj) {
        ((DogTagObserver) this.f18184a).lambda$onSubscribe$0((Throwable) obj);
    }

    @Override // io.reactivex.functions.BiFunction
    public Object apply(Object obj, Object obj2) {
        return RxDogTag.lambda$installWithBuilder$3((RxDogTag.Configuration) this.f18184a, (Maybe) obj, (MaybeObserver) obj2);
    }
}

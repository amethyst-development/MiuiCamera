package com.uber.rxdogtag;

import com.uber.rxdogtag.RxDogTag;
import io.reactivex.Flowable;
import io.reactivex.functions.BiFunction;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class q implements RxDogTag.NonCheckingConsumer, BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f18182a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [com.uber.rxdogtag.DogTagObserver.onNext(T):void, com.uber.rxdogtag.RxDogTag.installWithBuilder(com.uber.rxdogtag.RxDogTag$Configuration):void] */
    public /* synthetic */ q(Object obj) {
        this.f18182a = obj;
    }

    @Override // com.uber.rxdogtag.RxDogTag.NonCheckingConsumer
    public void accept(Object obj) {
        ((DogTagObserver) this.f18182a).lambda$onNext$2((Throwable) obj);
    }

    @Override // io.reactivex.functions.BiFunction
    public Object apply(Object obj, Object obj2) {
        return RxDogTag.lambda$installWithBuilder$1((RxDogTag.Configuration) this.f18182a, (Flowable) obj, (tj.c) obj2);
    }
}

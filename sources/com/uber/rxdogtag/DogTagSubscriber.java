package com.uber.rxdogtag;

import com.uber.rxdogtag.RxDogTag;
import io.reactivex.FlowableSubscriber;
import io.reactivex.observers.LambdaConsumerIntrospection;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class DogTagSubscriber<T> implements FlowableSubscriber<T>, LambdaConsumerIntrospection {
    private final RxDogTag.Configuration config;
    private final tj.c<T> delegate;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final Throwable f18155t = new Throwable();

    public DogTagSubscriber(RxDogTag.Configuration configuration, tj.c<T> cVar) {
        this.config = configuration;
        this.delegate = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onComplete$6(Throwable th2) {
        RxDogTag.reportError(this.config, this.f18155t, th2, "onComplete");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onError$4(Throwable th2) {
        RxDogTag.reportError(this.config, this.f18155t, th2, "onError");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onError$5(Throwable th2) {
        this.delegate.onError(th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNext$2(Throwable th2) {
        RxDogTag.reportError(this.config, this.f18155t, th2, "onNext");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onNext$3(Object obj) {
        this.delegate.onNext(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSubscribe$0(Throwable th2) {
        RxDogTag.reportError(this.config, this.f18155t, th2, "onSubscribe");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSubscribe$1(tj.d dVar) {
        this.delegate.onSubscribe(dVar);
    }

    @Override // io.reactivex.observers.LambdaConsumerIntrospection
    public boolean hasCustomOnError() {
        tj.c<T> cVar = this.delegate;
        return (cVar instanceof LambdaConsumerIntrospection) && ((LambdaConsumerIntrospection) cVar).hasCustomOnError();
    }

    @Override // io.reactivex.FlowableSubscriber, tj.c
    public void onComplete() {
        if (!this.config.guardObserverCallbacks) {
            this.delegate.onComplete();
            return;
        }
        RxDogTag.NonCheckingConsumer nonCheckingConsumer = new RxDogTag.NonCheckingConsumer() { // from class: com.uber.rxdogtag.E
            @Override // com.uber.rxdogtag.RxDogTag.NonCheckingConsumer
            public final void accept(Object obj) {
                this.f18156a.lambda$onComplete$6((Throwable) obj);
            }
        };
        final tj.c<T> cVar = this.delegate;
        Objects.requireNonNull(cVar);
        RxDogTag.guardedDelegateCall(nonCheckingConsumer, new Runnable() { // from class: com.uber.rxdogtag.F
            @Override // java.lang.Runnable
            public final void run() {
                cVar.onComplete();
            }
        });
    }

    @Override // io.reactivex.FlowableSubscriber, tj.c
    public void onError(final Throwable th2) {
        tj.c<T> cVar = this.delegate;
        if (!(cVar instanceof RxDogTagErrorReceiver)) {
            RxDogTag.reportError(this.config, this.f18155t, th2, null);
            return;
        }
        if (cVar instanceof RxDogTagTaggedExceptionReceiver) {
            cVar.onError(RxDogTag.createException(this.config, this.f18155t, th2, null));
        } else if (this.config.guardObserverCallbacks) {
            RxDogTag.guardedDelegateCall(new RxDogTag.NonCheckingConsumer() { // from class: com.uber.rxdogtag.I
                @Override // com.uber.rxdogtag.RxDogTag.NonCheckingConsumer
                public final void accept(Object obj) {
                    this.f18160a.lambda$onError$4((Throwable) obj);
                }
            }, new Runnable() { // from class: com.uber.rxdogtag.J
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18161a.lambda$onError$5(th2);
                }
            });
        } else {
            cVar.onError(th2);
        }
    }

    @Override // io.reactivex.FlowableSubscriber, tj.c
    public void onNext(final T t10) {
        if (this.config.guardObserverCallbacks) {
            RxDogTag.guardedDelegateCall(new RxDogTag.NonCheckingConsumer() { // from class: com.uber.rxdogtag.C
                @Override // com.uber.rxdogtag.RxDogTag.NonCheckingConsumer
                public final void accept(Object obj) {
                    this.f18149a.lambda$onNext$2((Throwable) obj);
                }
            }, new Runnable() { // from class: com.uber.rxdogtag.D
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18150a.lambda$onNext$3(t10);
                }
            });
        } else {
            this.delegate.onNext(t10);
        }
    }

    @Override // io.reactivex.FlowableSubscriber, tj.c
    public void onSubscribe(final tj.d dVar) {
        if (this.config.guardObserverCallbacks) {
            RxDogTag.guardedDelegateCall(new RxDogTag.NonCheckingConsumer() { // from class: com.uber.rxdogtag.G
                @Override // com.uber.rxdogtag.RxDogTag.NonCheckingConsumer
                public final void accept(Object obj) {
                    this.f18158a.lambda$onSubscribe$0((Throwable) obj);
                }
            }, new Runnable() { // from class: com.uber.rxdogtag.H
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18159a.lambda$onSubscribe$1(dVar);
                }
            });
        } else {
            this.delegate.onSubscribe(dVar);
        }
    }
}

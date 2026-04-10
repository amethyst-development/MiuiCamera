package com.android.camera.data.observeable;

import com.android.camera.data.observeable.RxData;
import io.reactivex.Observable;
import io.reactivex.functions.Function;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Function<Observable<Object>, RxData.DataObservable<Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RxData.a f12838a;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public c(RxData.a aVar) {
        this.f12838a = aVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // io.reactivex.functions.Function
    public final RxData.DataObservable<Object> apply(Observable<Object> observable) throws Exception {
        return new RxData.DataObservable<>(observable, this.f12838a);
    }
}

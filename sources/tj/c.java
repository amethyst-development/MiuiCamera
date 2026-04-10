package tj;

/* JADX INFO: loaded from: classes8.dex */
public interface c<T> {
    void onComplete();

    void onError(Throwable th2);

    void onNext(T t10);

    void onSubscribe(d dVar);
}

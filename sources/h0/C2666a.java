package h0;

import A.W;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import java.util.HashMap;

/* JADX INFO: renamed from: h0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2666a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap<String, AbstractC2668c> f22297a = new HashMap<>();

    @NonNull
    @MainThread
    public final <T extends AbstractC2668c> T a(@NonNull Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        String strConcat = "com.android.camera.ViewModelProvider.DefaultKey:".concat(canonicalName);
        HashMap<String, AbstractC2668c> map = this.f22297a;
        T t10 = (T) map.get(strConcat);
        if (cls.isInstance(t10)) {
            return t10;
        }
        try {
            T tNewInstance = cls.newInstance();
            AbstractC2668c abstractC2668cPut = map.put(strConcat, tNewInstance);
            if (abstractC2668cPut != null) {
                abstractC2668cPut.onCleared();
            }
            return tNewInstance;
        } catch (IllegalAccessException e) {
            throw new RuntimeException(W.c(cls, "Cannot create an instance of "), e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(W.c(cls, "Cannot create an instance of "), e2);
        }
    }
}

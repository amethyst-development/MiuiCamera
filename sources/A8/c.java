package A8;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.reactivex.Observable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public final class c implements ParameterizedType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type[] f895a;

    public c(Type[] typeArr) {
        this.f895a = typeArr;
    }

    @Override // java.lang.reflect.ParameterizedType
    @NonNull
    public final Type[] getActualTypeArguments() {
        return this.f895a;
    }

    @Override // java.lang.reflect.ParameterizedType
    @Nullable
    public final Type getOwnerType() {
        return null;
    }

    @Override // java.lang.reflect.ParameterizedType
    @NonNull
    public final Type getRawType() {
        return Observable.class;
    }
}

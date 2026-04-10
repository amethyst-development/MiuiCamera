package sf;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import okhttp3.HttpUrl;

/* JADX INFO: renamed from: sf.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3329a implements GenericArrayType, Type {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Type f28337a;

    public C3329a(Type elementType) {
        kotlin.jvm.internal.l.f(elementType, "elementType");
        this.f28337a = elementType;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof GenericArrayType) {
            if (kotlin.jvm.internal.l.a(this.f28337a, ((GenericArrayType) obj).getGenericComponentType())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.f28337a;
    }

    @Override // java.lang.reflect.Type
    public final String getTypeName() {
        return C3350v.a(this.f28337a) + HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public final int hashCode() {
        return this.f28337a.hashCode();
    }

    public final String toString() {
        return getTypeName();
    }
}

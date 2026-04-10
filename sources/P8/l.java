package P8;

import A.W;
import P8.q;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Set;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;
import okio.Buffer;
import okio.BufferedSink;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes4.dex */
public abstract class l<T> {

    public class a extends l<T> {
        public a() {
        }

        @Override // P8.l
        @Nullable
        public final T fromJson(q qVar) throws IOException {
            return (T) l.this.fromJson(qVar);
        }

        @Override // P8.l
        public final boolean isLenient() {
            return l.this.isLenient();
        }

        @Override // P8.l
        public final void toJson(v vVar, @Nullable T t10) throws IOException {
            boolean z4 = vVar.f7643g;
            vVar.f7643g = true;
            try {
                l.this.toJson(vVar, t10);
            } finally {
                vVar.f7643g = z4;
            }
        }

        public final String toString() {
            return l.this + ".serializeNulls()";
        }
    }

    public class b extends l<T> {
        public b() {
        }

        @Override // P8.l
        @Nullable
        public final T fromJson(q qVar) throws IOException {
            boolean z4 = qVar.e;
            qVar.e = true;
            try {
                return (T) l.this.fromJson(qVar);
            } finally {
                qVar.e = z4;
            }
        }

        @Override // P8.l
        public final boolean isLenient() {
            return true;
        }

        @Override // P8.l
        public final void toJson(v vVar, @Nullable T t10) throws IOException {
            boolean z4 = vVar.f7642f;
            vVar.f7642f = true;
            try {
                l.this.toJson(vVar, t10);
            } finally {
                vVar.f7642f = z4;
            }
        }

        public final String toString() {
            return l.this + ".lenient()";
        }
    }

    public class c extends l<T> {
        public c() {
        }

        @Override // P8.l
        @Nullable
        public final T fromJson(q qVar) throws IOException {
            boolean z4 = qVar.f7609f;
            qVar.f7609f = true;
            try {
                return (T) l.this.fromJson(qVar);
            } finally {
                qVar.f7609f = z4;
            }
        }

        @Override // P8.l
        public final boolean isLenient() {
            return l.this.isLenient();
        }

        @Override // P8.l
        public final void toJson(v vVar, @Nullable T t10) throws IOException {
            l.this.toJson(vVar, t10);
        }

        public final String toString() {
            return l.this + ".failOnUnknown()";
        }
    }

    public class d extends l<T> {
        public final /* synthetic */ String b;

        public d(String str) {
            this.b = str;
        }

        @Override // P8.l
        @Nullable
        public final T fromJson(q qVar) throws IOException {
            return (T) l.this.fromJson(qVar);
        }

        @Override // P8.l
        public final boolean isLenient() {
            return l.this.isLenient();
        }

        @Override // P8.l
        public final void toJson(v vVar, @Nullable T t10) throws IOException {
            String str = vVar.e;
            if (str == null) {
                str = "";
            }
            vVar.j(this.b);
            try {
                l.this.toJson(vVar, t10);
            } finally {
                vVar.j(str);
            }
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(l.this);
            sb2.append(".indent(\"");
            return W.h(sb2, this.b, "\")");
        }
    }

    public interface e {
        @CheckReturnValue
        @Nullable
        l<?> a(Type type, Set<? extends Annotation> set, y yVar);
    }

    @CheckReturnValue
    public final l<T> failOnUnknown() {
        return new c();
    }

    @CheckReturnValue
    @Nullable
    public abstract T fromJson(q qVar) throws IOException;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @CheckReturnValue
    @Nullable
    public final T fromJson(String str) throws IOException {
        r rVar = new r(new Buffer().writeUtf8(str));
        T tFromJson = fromJson(rVar);
        if (isLenient() || rVar.m() == q.b.f7617j) {
            return tFromJson;
        }
        throw new n("JSON document was not fully consumed.");
    }

    @CheckReturnValue
    @Nullable
    public final T fromJsonValue(@Nullable Object obj) {
        t tVar = new t();
        int[] iArr = tVar.b;
        int i10 = tVar.f7607a;
        iArr[i10] = 7;
        Object[] objArr = new Object[32];
        tVar.f7635g = objArr;
        tVar.f7607a = i10 + 1;
        objArr[i10] = obj;
        try {
            return fromJson(tVar);
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    @CheckReturnValue
    public l<T> indent(String str) {
        if (str != null) {
            return new d(str);
        }
        throw new NullPointerException("indent == null");
    }

    public boolean isLenient() {
        return false;
    }

    @CheckReturnValue
    public final l<T> lenient() {
        return new b();
    }

    @CheckReturnValue
    public final l<T> nonNull() {
        return this instanceof Q8.a ? this : new Q8.a(this);
    }

    @CheckReturnValue
    public final l<T> nullSafe() {
        return this instanceof Q8.b ? this : new Q8.b(this);
    }

    @CheckReturnValue
    public final l<T> serializeNulls() {
        return new a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @CheckReturnValue
    public final String toJson(@Nullable T t10) {
        Buffer buffer = new Buffer();
        try {
            toJson(buffer, t10);
            return buffer.readUtf8();
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public abstract void toJson(v vVar, @Nullable T t10) throws IOException;

    @CheckReturnValue
    @Nullable
    public final Object toJsonValue(@Nullable T t10) {
        u uVar = new u();
        try {
            toJson(uVar, t10);
            int i10 = uVar.f7640a;
            if (i10 > 1 || (i10 == 1 && uVar.b[i10 - 1] != 7)) {
                throw new IllegalStateException("Incomplete document");
            }
            return uVar.f7638j[0];
        } catch (IOException e2) {
            throw new AssertionError(e2);
        }
    }

    public final void toJson(BufferedSink bufferedSink, @Nullable T t10) throws IOException {
        toJson(new s(bufferedSink), t10);
    }

    @CheckReturnValue
    @Nullable
    public final T fromJson(BufferedSource bufferedSource) throws IOException {
        return fromJson(new r(bufferedSource));
    }
}

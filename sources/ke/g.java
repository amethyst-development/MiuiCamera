package ke;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import ie.C2772a;
import java.io.IOException;
import le.EnumC2904a;

/* JADX INFO: loaded from: classes6.dex */
public interface g {
    @Nullable
    String a(String str);

    boolean b(int i10);

    void c(int i10, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException);

    boolean d();

    void e(@NonNull c cVar, int i10, long j10) throws IOException;

    @Nullable
    c f(@NonNull C2772a c2772a, @NonNull c cVar);

    boolean g(int i10);

    @Nullable
    c get(int i10);

    void h(int i10);

    @NonNull
    c i(@NonNull C2772a c2772a) throws IOException;

    int j(@NonNull C2772a c2772a);

    boolean k(@NonNull c cVar) throws IOException;

    boolean l(int i10);

    void remove(int i10);
}

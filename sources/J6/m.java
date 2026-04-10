package J6;

import java.io.IOException;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public interface m {

    public static abstract class a implements m {
        @Override // J6.m
        public void b(AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
            f(abstractC3745f, c6);
        }

        public boolean isEmpty() {
            return false;
        }
    }

    void b(AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException;

    void f(AbstractC3745f abstractC3745f, C c6) throws IOException;
}

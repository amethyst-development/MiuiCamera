package hf;

import java.io.BufferedReader;
import java.io.IOException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import mf.InterfaceC2980a;

/* JADX INFO: renamed from: hf.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2713k implements Bg.h<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BufferedReader f22501a;

    /* JADX INFO: renamed from: hf.k$a */
    public static final class a implements Iterator<String>, InterfaceC2980a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f22502a;
        public boolean b;

        public a() {
        }

        @Override // java.util.Iterator
        public final boolean hasNext() throws IOException {
            if (this.f22502a == null && !this.b) {
                String line = C2713k.this.f22501a.readLine();
                this.f22502a = line;
                if (line == null) {
                    this.b = true;
                }
            }
            return this.f22502a != null;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public final String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f22502a;
            this.f22502a = null;
            kotlin.jvm.internal.l.c(str);
            return str;
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C2713k(BufferedReader bufferedReader) {
        this.f22501a = bufferedReader;
    }

    @Override // Bg.h
    public final Iterator<String> iterator() {
        return new a();
    }
}

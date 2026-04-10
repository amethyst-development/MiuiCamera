package Ih;

import Ih.l;
import java.io.ByteArrayOutputStream;
import java.io.CharArrayWriter;
import java.io.Closeable;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    public class a extends l.c<ByteArrayOutputStream> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Ih.l.c
        public final ByteArrayOutputStream a() {
            return new ByteArrayOutputStream();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // Ih.l.c
        public final void b(ByteArrayOutputStream byteArrayOutputStream) {
            byteArrayOutputStream.reset();
        }
    }

    public class b extends l.c<CharArrayWriter> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Ih.l.c
        public final CharArrayWriter a() {
            return new CharArrayWriter();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // Ih.l.c
        public final void b(CharArrayWriter charArrayWriter) {
            charArrayWriter.reset();
        }
    }

    public class c extends l.c<StringWriter> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Ih.l.c
        public final StringWriter a() {
            return new StringWriter();
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // Ih.l.c
        public final void b(StringWriter stringWriter) {
            stringWriter.getBuffer().setLength(0);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    static {
        new ThreadLocal();
        new ThreadLocal();
        a aVar = new a();
        HashMap<Class<?>, l.d<?>> map = l.f3827a;
        new l.e(aVar, 2);
        new l.e(new b(), 2);
        l.e eVar = new l.e(new c(), 2);
        StringWriter stringWriter = (StringWriter) eVar.a();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.println();
        printWriter.flush();
        stringWriter.toString();
        printWriter.close();
        eVar.b(stringWriter);
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}

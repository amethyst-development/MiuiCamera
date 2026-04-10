package vb;

import android.media.AudioParaManger;
import android.view.Surface;
import com.android.camera.module.video.x;
import java.io.File;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes4.dex */
public interface p {

    public interface a {
        void onError(int i10, int i11);
    }

    public interface b {
        void a(int i10);
    }

    default void a(com.android.camera.module.video.v vVar) throws IllegalStateException {
        stop();
    }

    void b(b bVar);

    default void c(boolean z4) {
    }

    void d(Surface surface);

    void e(File file) throws IOException;

    void f(long j10) throws IllegalArgumentException;

    default AudioParaManger.TuneListener g() {
        return null;
    }

    default void h() {
    }

    void i(int i10) throws IllegalStateException;

    void j(q qVar);

    default String k() {
        return null;
    }

    default void l(IntFunction intFunction) throws IllegalStateException {
        pause();
    }

    void m(a aVar);

    void n(FileDescriptor fileDescriptor) throws IllegalStateException;

    default void o() {
    }

    default void p(x xVar) {
    }

    void pause() throws IllegalStateException;

    void prepare() throws IllegalStateException, IOException;

    void q(String str) throws IllegalStateException;

    void release() throws IllegalStateException;

    void reset() throws IllegalStateException;

    void resume() throws IllegalStateException;

    void start() throws IllegalStateException;

    void stop() throws IllegalStateException;
}

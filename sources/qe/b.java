package qe;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import androidx.annotation.NonNull;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: classes6.dex */
public final class b implements InterfaceC3193a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FileChannel f27722a;

    @NonNull
    public final ParcelFileDescriptor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final BufferedOutputStream f27723c;

    @NonNull
    public final FileOutputStream d;

    public static class a {
    }

    public b(Context context, Uri uri, int i10) throws FileNotFoundException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "rw");
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            throw new FileNotFoundException("result of " + uri + " is null!");
        }
        this.b = parcelFileDescriptorOpenFileDescriptor;
        FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
        this.d = fileOutputStream;
        this.f27722a = fileOutputStream.getChannel();
        this.f27723c = new BufferedOutputStream(fileOutputStream, i10);
    }

    @Override // qe.InterfaceC3193a
    public final void a(byte[] bArr, int i10) throws IOException {
        this.f27723c.write(bArr, 0, i10);
    }

    @Override // qe.InterfaceC3193a
    public final void b() throws IOException {
        this.f27723c.flush();
        this.b.getFileDescriptor().sync();
    }

    public final void c(long j10) {
        ParcelFileDescriptor parcelFileDescriptor = this.b;
        try {
            Os.posix_fallocate(parcelFileDescriptor.getFileDescriptor(), 0L, j10);
        } catch (Throwable th2) {
            if (!(th2 instanceof ErrnoException)) {
                th2.toString();
                return;
            }
            int i10 = th2.errno;
            if (i10 == OsConstants.ENOSYS || i10 == OsConstants.ENOTSUP) {
                try {
                    Os.ftruncate(parcelFileDescriptor.getFileDescriptor(), j10);
                } catch (Throwable th3) {
                    th3.toString();
                }
            }
        }
    }

    @Override // qe.InterfaceC3193a
    public final void close() throws IOException {
        this.f27723c.close();
        this.d.close();
        this.b.close();
    }
}

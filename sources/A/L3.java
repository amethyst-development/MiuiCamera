package A;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.MemoryFile;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Nullable;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class L3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f99f = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public MemoryFile f100a;
    public int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f101c;
    public int d;
    public Uri e;

    public class a extends Wb.d<L3> {
        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // Wb.d
        public final L3 a() {
            return new L3();
        }
    }

    @JacocoForceIgnore
    public final void a(IOException iOException) {
        Log.d("ShareableMemoryFileBitmap", "exception = " + iOException, new Object[0]);
        if (b() != null) {
            b().close();
            synchronized (this) {
                this.f100a = null;
            }
            this.b = 0;
            this.f101c = 0;
            this.d = 0;
            this.e = null;
        }
    }

    public final synchronized MemoryFile b() {
        return this.f100a;
    }

    @JacocoForceIgnore
    public final synchronized ParcelFileDescriptor c() {
        ParcelFileDescriptor parcelFileDescriptorDup = null;
        if (b() == null) {
            return null;
        }
        try {
            parcelFileDescriptorDup = ParcelFileDescriptor.dup(b().getFileDescriptor());
        } catch (IOException e) {
            Log.w("ShareableMemoryFileBitmap", e);
        }
        return parcelFileDescriptorDup;
    }

    public final synchronized boolean d(@Nullable Uri uri, @Nullable Bitmap bitmap) {
        boolean z4 = false;
        if (uri != null && bitmap != null) {
            if (!bitmap.isRecycled()) {
                try {
                    int byteCount = bitmap.getByteCount();
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(byteCount);
                    bitmap.copyPixelsToBuffer(byteBufferAllocate);
                    byte[] bArrArray = byteBufferAllocate.array();
                    if (b() == null) {
                        MemoryFile memoryFile = new MemoryFile("preview", byteCount);
                        memoryFile.writeBytes(bArrArray, 0, 0, byteCount);
                        synchronized (this) {
                            this.f100a = memoryFile;
                            this.b = bitmap.getWidth();
                            this.f101c = bitmap.getHeight();
                            this.d = byteCount;
                            this.e = uri;
                            Log.d("ShareableMemoryFileBitmap", "case: null", new Object[0]);
                        }
                    } else if (b().length() < byteCount) {
                        b().close();
                        MemoryFile memoryFile2 = new MemoryFile("preview", byteCount);
                        memoryFile2.writeBytes(bArrArray, 0, 0, byteCount);
                        synchronized (this) {
                            this.f100a = memoryFile2;
                            this.b = bitmap.getWidth();
                            this.f101c = bitmap.getHeight();
                            this.d = byteCount;
                            this.e = uri;
                            Log.d("ShareableMemoryFileBitmap", "case: small", new Object[0]);
                        }
                    } else {
                        MemoryFile memoryFileB = b();
                        memoryFileB.writeBytes(bArrArray, 0, 0, byteCount);
                        this.b = bitmap.getWidth();
                        this.f101c = bitmap.getHeight();
                        this.d = byteCount;
                        this.e = uri;
                        Log.d("ShareableMemoryFileBitmap", "case: reuse " + memoryFileB, new Object[0]);
                    }
                    z4 = true;
                } catch (IOException e) {
                    a(e);
                }
                return z4;
            }
        }
        return false;
    }
}

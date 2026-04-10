package l4;

import A.B2;
import A.C0589l2;
import A.O;
import android.media.Image;
import com.android.camera.log.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class i {
    public static ByteBuffer a(Image.Plane plane, int i10, int i11) {
        int iRemaining;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ByteBuffer buffer = plane.getBuffer();
        int rowStride = plane.getRowStride();
        int pixelStride = plane.getPixelStride();
        Locale locale = Locale.ENGLISH;
        int i12 = 0;
        Log.d("ImageSaveUtil", O.c(C0589l2.b(rowStride, pixelStride, "removePadding: rowStride=", " pixelStride=", " size="), i10, i11, "x"), new Object[0]);
        int i13 = i10 * pixelStride;
        if (rowStride == i13) {
            return buffer;
        }
        int i14 = i13 * i11;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i14);
        int iPosition = buffer.position();
        int iPosition2 = byteBufferAllocateDirect.position();
        int i15 = 0;
        while (i15 < i11) {
            if (i15 != i11 - 1 || i13 <= (iRemaining = buffer.remaining() - iPosition)) {
                iRemaining = i13;
            } else {
                Log.d("ImageSaveUtil", B2.e(iRemaining, i13, "removePadding: ", "/"), new Object[i12]);
            }
            try {
                Class<?> cls = Class.forName("libcore.io.Memory");
                Class cls2 = Integer.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("memmove", Object.class, cls2, Object.class, cls2, Long.TYPE);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, byteBufferAllocateDirect, Integer.valueOf(iPosition2), buffer, Integer.valueOf(iPosition), Integer.valueOf(iRemaining));
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                Log.w("ImageSaveUtil", "Failed to memmove: ", e);
            }
            iPosition += rowStride;
            iPosition2 += iRemaining;
            i15++;
            i13 = iRemaining;
            i12 = 0;
        }
        if (iPosition2 < i14) {
            Log.d("ImageSaveUtil", B2.e(iPosition2, i14, "removePadding: add data: ", "|"), new Object[0]);
            while (iPosition2 < i14) {
                byteBufferAllocateDirect.put(iPosition2, byteBufferAllocateDirect.get(iPosition2 - 2));
                iPosition2++;
            }
        }
        Log.v("ImageSaveUtil", "removePadding: cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return byteBufferAllocateDirect;
    }
}

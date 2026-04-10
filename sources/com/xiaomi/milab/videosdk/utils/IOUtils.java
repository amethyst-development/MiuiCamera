package com.xiaomi.milab.videosdk.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;

/* JADX INFO: loaded from: classes6.dex */
public final class IOUtils {
    private static final String TAG = "IOUtils";

    private IOUtils() {
    }

    public static byte[] cache(InputStream inputStream, int i10) {
        if (i10 <= 0) {
            i10 = 1048576;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i10);
        byte[] bArr = new byte[524288];
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            } catch (IOException e) {
                Log.w(TAG, e);
                return null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void close(Closeable closeable) {
        close(TAG, closeable);
    }

    public static String loadAssetFileString(AssetManager assetManager, String str) throws Throwable {
        InputStream inputStreamOpen;
        InputStream inputStream = null;
        String inputStreamToString = null;
        try {
            inputStreamOpen = assetManager.open(str);
            try {
                try {
                    inputStreamToString = readInputStreamToString(TAG, inputStreamOpen);
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = inputStreamOpen;
                close(inputStream);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            close(inputStream);
            throw th;
        }
        close(inputStreamOpen);
        return inputStreamToString;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static InputStream openInputStream(Context context, Uri uri) throws FileNotFoundException {
        return "file".equals(uri.getScheme()) ? new FileInputStream(uri.getPath()) : context.getContentResolver().openInputStream(uri);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static OutputStream openOutputStream(Context context, Uri uri) throws FileNotFoundException {
        return "file".equals(uri.getScheme()) ? new FileOutputStream(uri.getPath()) : context.getContentResolver().openOutputStream(uri);
    }

    public static Reader openReader(File file) {
        try {
            return new FileReader(file);
        } catch (FileNotFoundException e) {
            Log.w(TAG, e);
            return null;
        }
    }

    public static Writer openWriter(File file) {
        try {
            return new FileWriter(file);
        } catch (IOException e) {
            Log.w(TAG, e);
            return null;
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:16:0x002d */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r0v2 */
    public static String readFile(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        ?? r02 = 0;
        try {
            try {
                inputStreamOpen = context.getResources().getAssets().open(str);
                try {
                    byte[] bArr = new byte[inputStreamOpen.available()];
                    inputStreamOpen.read(bArr);
                    String str2 = new String(bArr, "UTF-8");
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return str2;
                } catch (FileNotFoundException e2) {
                    e = e2;
                    e.printStackTrace();
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                    return null;
                } catch (IOException e7) {
                    e = e7;
                    e.printStackTrace();
                    try {
                        inputStreamOpen.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r02 = context;
                try {
                    r02.close();
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
                throw th;
            }
        } catch (FileNotFoundException e12) {
            e = e12;
            inputStreamOpen = null;
        } catch (IOException e13) {
            e = e13;
            inputStreamOpen = null;
        } catch (Throwable th3) {
            th = th3;
            r02.close();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String readInputStreamToString(String str, InputStream inputStream) {
        return readInputStreamToString(str, inputStream, "UTF-8");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final void close(String str, Closeable closeable) {
        try {
            if (closeable != null) {
                closeable.close();
            } else {
                Log.d(str, "res is null");
            }
        } catch (IOException e) {
            Log.w(str, e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String readInputStreamToString(String str, InputStream inputStream, String str2) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                try {
                    int i10 = inputStream.read(bArr);
                    if (i10 == -1) {
                        String string = byteArrayOutputStream.toString(str2);
                        close(str, inputStream);
                        close(str, byteArrayOutputStream);
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                } catch (IOException e) {
                    e.printStackTrace();
                    close(str, inputStream);
                    close(str, byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th2) {
                close(str, inputStream);
                close(str, byteArrayOutputStream);
                throw th2;
            }
            close(str, inputStream);
            close(str, byteArrayOutputStream);
            throw th2;
        }
    }

    public static InputStream openInputStream(String str, Context context, Uri uri) {
        try {
            return openInputStream(context, uri);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static OutputStream openOutputStream(String str, Context context, Uri uri) {
        try {
            return openOutputStream(context, uri);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }
}

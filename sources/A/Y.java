package A;

import android.content.Context;
import android.content.res.AssetManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.Data;
import com.android.camera.CameraAppImpl;
import com.android.camera.log.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;

/* JADX INFO: loaded from: classes.dex */
public final class Y {
    public static void a(CameraAppImpl cameraAppImpl, String str, File file, boolean z4) throws IOException {
        String[] list = cameraAppImpl.getAssets().list(str);
        if (list != null && list.length != 0) {
            for (String str2 : list) {
                a(cameraAppImpl, str.isEmpty() ? str2 : B2.g(str, "/", str2), new File(file, str2), z4);
            }
            return;
        }
        File parentFile = file.getParentFile();
        AssetManager assets = cameraAppImpl.getAssets();
        String strSubstring = str.contains("/") ? str.substring(str.lastIndexOf("/") + 1) : str;
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            throw new IOException(Mf.f.e(parentFile, new StringBuilder("Failed to create directory: ")));
        }
        File file2 = new File(parentFile, strSubstring);
        if (z4 || !file2.exists()) {
            InputStream inputStreamOpen = assets.open(str);
            try {
                OutputStream outputStreamNewOutputStream = Files.newOutputStream(file2.toPath(), new OpenOption[0]);
                try {
                    byte[] bArr = new byte[Data.MAX_DATA_BYTES];
                    while (true) {
                        int i10 = inputStreamOpen.read(bArr);
                        if (i10 <= 0) {
                            break;
                        } else {
                            outputStreamNewOutputStream.write(bArr, 0, i10);
                        }
                    }
                    if (outputStreamNewOutputStream != null) {
                        outputStreamNewOutputStream.close();
                    }
                    inputStreamOpen.close();
                } finally {
                }
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        }
    }

    public static void b(@Nullable File file) {
        File[] fileArrListFiles;
        if (file == null) {
            return;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    b(file2);
                } else {
                    file2.delete();
                }
            }
        }
        file.delete();
    }

    public static void c(File file) {
        File[] fileArrListFiles;
        if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                if (file2.getName().equals("userData")) {
                    b(file2);
                } else {
                    c(file2);
                }
            }
        }
    }

    public static void d(@NonNull CameraAppImpl cameraAppImpl, File file, boolean z4) throws IOException {
        if (!file.exists()) {
            Log.e("AssetsUtils", "tryCopyAssets: targetDir2 is null", new Object[0]);
            return;
        }
        Log.d("AssetsUtils", Mf.f.e(file, new StringBuilder("doCopy targetDir: ")), new Object[0]);
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            a(cameraAppImpl, file.getName(), file, z4);
            File file2 = new File(file, "assets_copied");
            if (!file2.exists() && !file2.createNewFile()) {
                Log.e("AssetsUtils", "failed to create assets_copied flag file", new Object[0]);
            }
            Log.d("AssetsUtils", "copyAssetsRecursively: " + (System.currentTimeMillis() - jCurrentTimeMillis), new Object[0]);
        } catch (IOException e) {
            Log.d("AssetsUtils", X.h(e, new StringBuilder("copyAssetsRecursively: ")), new Object[0]);
            throw e;
        }
    }

    @Nullable
    public static File e(@NonNull Context context) {
        File file;
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            if (!new File(externalFilesDir, "watermarks").exists()) {
            }
            file = new File(externalFilesDir, "watermarks");
            if (!file.exists() || file.mkdirs()) {
                return file;
            }
            Log.e("AssetsUtils", "initWmManager: create dir failed", new Object[0]);
            return null;
        }
        Log.e("AssetsUtils", "initWmManager: external is null", new Object[0]);
        externalFilesDir = context.getFilesDir();
        file = new File(externalFilesDir, "watermarks");
        if (file.exists()) {
        }
        return file;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public static int f(@NonNull CameraAppImpl cameraAppImpl, @NonNull String str) {
        try {
            InputStream inputStreamOpen = cameraAppImpl.getAssets().open(str);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpen));
                try {
                    String line = bufferedReader.readLine();
                    i = line != null ? Integer.parseInt(line.trim()) : -1;
                    bufferedReader.close();
                    if (inputStreamOpen != null) {
                        inputStreamOpen.close();
                    }
                } finally {
                }
            } catch (Throwable th2) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException e) {
            Log.e("AssetsUtils", "getVersionFromAsset: failed to read version file " + str, e);
        } catch (NumberFormatException e2) {
            Log.e("AssetsUtils", "getVersionFromAsset: invalid version format in " + str, e2);
        }
        return i;
    }

    public static synchronized void g(@NonNull CameraAppImpl cameraAppImpl) throws IOException {
        File fileE = e(cameraAppImpl);
        if (fileE != null && fileE.exists()) {
            String[] list = fileE.list();
            if (list == null) {
                Log.e("AssetsUtils", "tryCopyAssets: content is null", new Object[0]);
                return;
            }
            if (list.length == 0) {
                Log.i("AssetsUtils", "tryCopyAssets: targetDir is empty", new Object[0]);
                d(cameraAppImpl, fileE, false);
            } else {
                File file = new File(fileE, "assets_copied");
                int iF = f(cameraAppImpl, fileE.getName() + "/version");
                boolean z4 = iF == -1 || h(new File(fileE, "version"), iF);
                if (file.exists() && z4) {
                    Log.i("AssetsUtils", "assets_copied exists and version check pass", new Object[0]);
                    return;
                }
                d(cameraAppImpl, fileE, true);
            }
            return;
        }
        Log.e("AssetsUtils", "tryCopyAssets: targetDir is null", new Object[0]);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public static boolean h(@NonNull File file, int i10) {
        int i11;
        FileWriter fileWriter;
        try {
            if (!file.exists()) {
                File parentFile = file.getParentFile();
                if (parentFile != null && !parentFile.exists() && !parentFile.mkdirs()) {
                    return false;
                }
                fileWriter = new FileWriter(file, false);
                try {
                    fileWriter.write(String.valueOf(i10));
                    fileWriter.close();
                    return false;
                } finally {
                }
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                if (line != null) {
                    try {
                        i11 = Integer.parseInt(line.trim());
                    } catch (NumberFormatException unused) {
                        i11 = -1;
                    }
                } else {
                    i11 = -1;
                }
                if (i11 > i10) {
                    Log.e("AssetsUtils", "writeVersion: dataVersion > assetVersion", new Object[0]);
                }
                if (i11 >= i10) {
                    return true;
                }
                fileWriter = new FileWriter(file, false);
                try {
                    fileWriter.write(String.valueOf(i10));
                    fileWriter.close();
                    return false;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            Log.e("AssetsUtils", "writeVersion: failed to write version", e);
            return false;
        }
        Log.e("AssetsUtils", "writeVersion: failed to write version", e);
        return false;
    }
}

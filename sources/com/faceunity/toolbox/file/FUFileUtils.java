package com.faceunity.toolbox.file;

import A3.H2;
import Cg.p;
import android.annotation.TargetApi;
import android.content.ContentUris;
import android.content.Context;
import android.content.CursorLoader;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.al;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.apache.xmlbeans.impl.common.NameUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0014\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u001f2\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\nH\u0007¢\u0006\u0004\b \u0010!J!\u0010$\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b&\u0010%J!\u0010'\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b'\u0010%J!\u0010(\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010%J;\u0010,\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010\n2\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b1\u0010/J!\u00104\u001a\u0004\u0018\u0001032\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00102\u001a\u00020\nH\u0007¢\u0006\u0004\b4\u00105J!\u00108\u001a\u0004\u0018\u0001072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u00020\nH\u0007¢\u0006\u0004\b8\u00109JC\u0010<\u001a&\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010:j\u0012\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u0001`;2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u00020\nH\u0007¢\u0006\u0004\b<\u0010=J+\u0010?\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00106\u001a\u00020\n2\b\b\u0002\u0010>\u001a\u00020\nH\u0007¢\u0006\u0004\b?\u0010@J\u001f\u0010C\u001a\u00020\f2\u0006\u0010A\u001a\u00020\u00062\u0006\u0010B\u001a\u000203H\u0007¢\u0006\u0004\bC\u0010DJ\u001f\u0010C\u001a\u00020\f2\u0006\u0010A\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\nH\u0007¢\u0006\u0004\bC\u0010FJ\u001f\u0010C\u001a\u00020\f2\u0006\u0010A\u001a\u00020\u00062\u0006\u0010G\u001a\u000207H\u0007¢\u0006\u0004\bC\u0010HJ\u0017\u0010I\u001a\u00020\n2\u0006\u00106\u001a\u00020\nH\u0007¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\n2\u0006\u00106\u001a\u00020\nH\u0007¢\u0006\u0004\bK\u0010JJ\u0017\u0010L\u001a\u00020\n2\u0006\u00102\u001a\u00020\nH\u0007¢\u0006\u0004\bL\u0010JJ\u0017\u0010M\u001a\u00020\n2\u0006\u00102\u001a\u00020\nH\u0007¢\u0006\u0004\bM\u0010J¨\u0006N"}, d2 = {"Lcom/faceunity/toolbox/file/FUFileUtils;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Ljava/io/File;", "getExternalRootFileDir", "(Landroid/content/Context;)Ljava/io/File;", "getExternalCacheFileDir", "", "fileDir", "", "createFileDir", "(Ljava/lang/String;)Z", "dir", "LWe/s;", "deleteFileDir", "(Ljava/io/File;)V", "targetFilePath", "needDeleteOriginal", "getExternalFile", "(Ljava/lang/String;Z)Ljava/io/File;", "assetsFilePath", "copyAssetsFile", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Z", "sourceFilePath", "copyExternalFile", "(Ljava/lang/String;Ljava/lang/String;)Z", "sourceDirPath", "targetDirPath", "", "copyExternalDir", "(Ljava/lang/String;Ljava/lang/String;)I", "Landroid/net/Uri;", "uri", "getAbsolutePathByUri", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "getRealPathFromUriAboveApi19", "getRealPathFromUriApi11To18", "getRealPathFromUriBelowApi11", "selection", "", "selectionArgs", "getDataColumn", "(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;", "isExternalStorageDocument", "(Landroid/net/Uri;)Z", "isDownloadsDocument", "isMediaDocument", al.f19770I, "Ljava/io/InputStream;", "readInputStreamByPath", "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/InputStream;", "filePath", "", "readByteArrayByPath", "(Landroid/content/Context;Ljava/lang/String;)[B", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "readJSONObjectMapByPath", "(Landroid/content/Context;Ljava/lang/String;)Ljava/util/HashMap;", "charsetName", "readContentByPath", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "targetFile", "inputStream", "writeToFile", "(Ljava/io/File;Ljava/io/InputStream;)Z", "content", "(Ljava/io/File;Ljava/lang/String;)Z", "byteArray", "(Ljava/io/File;[B)Z", "getFileDirPath", "(Ljava/lang/String;)Ljava/lang/String;", "getFileExtension", "getFileName", "getFileShortName", "lib_toolbox_release"}, k = 1, mv = {1, 4, 0})
public final class FUFileUtils {
    public static final FUFileUtils INSTANCE = new FUFileUtils();

    private FUFileUtils() {
    }

    public static final boolean copyAssetsFile(Context context, String assetsFilePath, String targetFilePath) {
        l.g(context, "context");
        l.g(assetsFilePath, "assetsFilePath");
        l.g(targetFilePath, "targetFilePath");
        File externalFile = getExternalFile(targetFilePath, true);
        InputStream inputStreamOpen = null;
        try {
            try {
                inputStreamOpen = context.getAssets().open(assetsFilePath);
                return writeToFile(externalFile, inputStreamOpen);
            } catch (IOException e) {
                e.printStackTrace();
                if (inputStreamOpen == null) {
                    return false;
                }
                try {
                    inputStreamOpen.close();
                    return false;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }
        } finally {
            if (inputStreamOpen != null) {
                try {
                    inputStreamOpen.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        }
    }

    public static final int copyExternalDir(String sourceDirPath, String targetDirPath) {
        l.g(sourceDirPath, "sourceDirPath");
        l.g(targetDirPath, "targetDirPath");
        File file = new File(sourceDirPath);
        if (file.exists() && file.isDirectory()) {
            File file2 = new File(targetDirPath);
            if (!file2.exists()) {
                file2.mkdirs();
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                int iCopyExternalDir = 0;
                for (File file3 : fileArrListFiles) {
                    l.b(file3, "file");
                    if (file3.isDirectory()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(file3.getPath());
                        String str = File.separator;
                        sb2.append(str);
                        String string = sb2.toString();
                        StringBuilder sbI = H2.i(targetDirPath, str);
                        sbI.append(file3.getName());
                        sbI.append(str);
                        iCopyExternalDir = copyExternalDir(string, sbI.toString()) + iCopyExternalDir;
                    } else {
                        String path = file3.getPath();
                        l.b(path, "file.path");
                        if (copyExternalFile(path, targetDirPath + File.separator + file3.getName())) {
                            iCopyExternalDir++;
                        }
                    }
                }
                return iCopyExternalDir;
            }
        }
        return 0;
    }

    public static final boolean copyExternalFile(String sourceFilePath, String targetFilePath) throws Throwable {
        FileInputStream fileInputStream;
        l.g(sourceFilePath, "sourceFilePath");
        l.g(targetFilePath, "targetFilePath");
        File file = new File(sourceFilePath);
        File externalFile = getExternalFile(targetFilePath, true);
        if (!file.exists() || file.isDirectory()) {
            return false;
        }
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e) {
            e = e;
        }
        try {
            boolean zWriteToFile = writeToFile(externalFile, fileInputStream);
            try {
                fileInputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            return zWriteToFile;
        } catch (FileNotFoundException e4) {
            e = e4;
            fileInputStream2 = fileInputStream;
            e.printStackTrace();
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e7) {
                    e7.printStackTrace();
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static final boolean createFileDir(String fileDir) {
        l.g(fileDir, "fileDir");
        File file = new File(fileDir);
        if (file.exists()) {
            return true;
        }
        return file.mkdirs();
    }

    public static final void deleteFileDir(File dir) {
        l.g(dir, "dir");
        if (dir.exists() && dir.isDirectory()) {
            File[] fileArrListFiles = dir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    l.b(file, "file");
                    if (file.isFile()) {
                        file.delete();
                    } else if (file.isDirectory()) {
                        deleteFileDir(file);
                    }
                }
            }
            dir.delete();
        }
    }

    public static final String getAbsolutePathByUri(Context context, Uri uri) {
        l.g(context, "context");
        l.g(uri, "uri");
        return INSTANCE.getRealPathFromUriAboveApi19(context, uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String getDataColumn(Context context, Uri uri, String selection, String[] selectionArgs) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = null;
        try {
            cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, selection, selectionArgs, null);
            if (cursorQuery != null) {
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            cursorQuery.close();
                            return string;
                        }
                    } catch (Exception e) {
                        e = e;
                        e.printStackTrace();
                        if (cursorQuery != null) {
                        }
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
        } catch (Exception e2) {
            e = e2;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            if (cursor != null) {
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return null;
    }

    public static final File getExternalCacheFileDir(Context context) {
        l.g(context, "context");
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        if (externalCacheDir != null) {
            return externalCacheDir;
        }
        l.l();
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final File getExternalFile(String str) {
        return getExternalFile$default(str, false, 2, null);
    }

    public static /* synthetic */ File getExternalFile$default(String str, boolean z4, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z4 = false;
        }
        return getExternalFile(str, z4);
    }

    public static final File getExternalRootFileDir(Context context) {
        l.g(context, "context");
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        if (externalFilesDir != null) {
            return externalFilesDir;
        }
        l.l();
        throw null;
    }

    public static final String getFileDirPath(String filePath) {
        l.g(filePath, "filePath");
        if (TextUtils.isEmpty(filePath)) {
            return filePath;
        }
        String str = File.separator;
        l.b(str, "File.separator");
        int iZ = p.Z(6, filePath, str);
        if (iZ == -1) {
            return "";
        }
        String strSubstring = filePath.substring(0, iZ);
        l.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public static final String getFileExtension(String filePath) {
        l.g(filePath, "filePath");
        if (TextUtils.isEmpty(filePath)) {
            return filePath;
        }
        int iZ = p.Z(6, filePath, ".");
        String str = File.separator;
        l.b(str, "File.separator");
        int iZ2 = p.Z(6, filePath, str);
        if (iZ == -1 || iZ2 >= iZ) {
            return "";
        }
        String strSubstring = filePath.substring(iZ + 1);
        l.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static final String getFileName(String path) {
        l.g(path, "path");
        if (TextUtils.isEmpty(path)) {
            return "";
        }
        int iA0 = p.a0(path, '?', 0, 6);
        if (iA0 > 0) {
            path = path.substring(0, iA0);
            l.b(path, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        }
        int iA02 = p.a0(path, File.separatorChar, 0, 6);
        if (iA02 < 0) {
            return path;
        }
        String strSubstring = path.substring(iA02 + 1);
        l.b(strSubstring, "(this as java.lang.String).substring(startIndex)");
        return strSubstring;
    }

    public static final String getFileShortName(String path) {
        l.g(path, "path");
        String fileName = getFileName(path);
        int iA0 = p.a0(fileName, NameUtil.PERIOD, 0, 6);
        if (iA0 <= 0) {
            return fileName;
        }
        if (fileName == null) {
            throw new We.p("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = fileName.substring(0, iA0);
        l.b(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        return strSubstring;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f2  */
    @TargetApi(19)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String getRealPathFromUriAboveApi19(Context context, Uri uri) {
        Uri contentUri;
        if (DocumentsContract.isDocumentUri(context, uri)) {
            if (isExternalStorageDocument(uri)) {
                String docId = DocumentsContract.getDocumentId(uri);
                l.b(docId, "docId");
                Object[] array = p.h0(docId, new String[]{":"}, 0, 6).toArray(new String[0]);
                if (array == null) {
                    throw new We.p("null cannot be cast to non-null type kotlin.Array<T>");
                }
                String[] strArr = (String[]) array;
                if ("primary".equalsIgnoreCase(strArr[0])) {
                    return Environment.getExternalStorageDirectory().toString() + "/" + strArr[1];
                }
            } else {
                if (isDownloadsDocument(uri)) {
                    String documentId = DocumentsContract.getDocumentId(uri);
                    Uri uri2 = Uri.parse("content://downloads/public_downloads");
                    Long lValueOf = Long.valueOf(documentId);
                    l.b(lValueOf, "java.lang.Long.valueOf(id)");
                    Uri contentUri2 = ContentUris.withAppendedId(uri2, lValueOf.longValue());
                    l.b(contentUri2, "contentUri");
                    return getDataColumn(context, contentUri2, null, null);
                }
                if (isMediaDocument(uri)) {
                    String docId2 = DocumentsContract.getDocumentId(uri);
                    l.b(docId2, "docId");
                    Object[] array2 = p.h0(docId2, new String[]{":"}, 0, 6).toArray(new String[0]);
                    if (array2 == null) {
                        throw new We.p("null cannot be cast to non-null type kotlin.Array<T>");
                    }
                    String[] strArr2 = (String[]) array2;
                    String str = strArr2[0];
                    int iHashCode = str.hashCode();
                    if (iHashCode != 93166550) {
                        if (iHashCode != 100313435) {
                            if (iHashCode == 112202875 && str.equals("video")) {
                                contentUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                                l.b(contentUri, "MediaStore.Video.Media.EXTERNAL_CONTENT_URI");
                            } else {
                                contentUri = MediaStore.Files.getContentUri("external");
                                l.b(contentUri, "MediaStore.Files.getContentUri(\"external\")");
                            }
                        } else if (str.equals("image")) {
                            contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                            l.b(contentUri, "MediaStore.Images.Media.EXTERNAL_CONTENT_URI");
                        }
                    } else if (str.equals("audio")) {
                        contentUri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
                        l.b(contentUri, "MediaStore.Audio.Media.EXTERNAL_CONTENT_URI");
                    }
                    return getDataColumn(context, contentUri, "_id=?", new String[]{strArr2[1]});
                }
            }
        } else {
            if ("content".equalsIgnoreCase(uri.getScheme())) {
                return getDataColumn(context, uri, null, null);
            }
            if ("file".equalsIgnoreCase(uri.getScheme())) {
                return uri.getPath();
            }
        }
        return null;
    }

    private final String getRealPathFromUriApi11To18(Context context, Uri uri) {
        String[] strArr = {"_data"};
        Cursor cursorLoadInBackground = new CursorLoader(context, uri, strArr, null, null, null).loadInBackground();
        if (cursorLoadInBackground == null) {
            return null;
        }
        cursorLoadInBackground.moveToFirst();
        String string = cursorLoadInBackground.getString(cursorLoadInBackground.getColumnIndex(strArr[0]));
        cursorLoadInBackground.close();
        return string;
    }

    private final String getRealPathFromUriBelowApi11(Context context, Uri uri) {
        String[] strArr = {"_data"};
        Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
        if (cursorQuery == null || !cursorQuery.moveToFirst()) {
            return null;
        }
        String string = cursorQuery.getString(cursorQuery.getColumnIndex(strArr[0]));
        cursorQuery.close();
        return string;
    }

    private final boolean isDownloadsDocument(Uri uri) {
        return "com.android.providers.downloads.documents".equals(uri.getAuthority());
    }

    private final boolean isExternalStorageDocument(Uri uri) {
        return "com.android.externalstorage.documents".equals(uri.getAuthority());
    }

    private final boolean isMediaDocument(Uri uri) {
        return "com.android.providers.media.documents".equals(uri.getAuthority());
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x002f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    public static final byte[] readByteArrayByPath(Context context, String filePath) throws Throwable {
        InputStream inputStreamByPath;
        l.g(context, "context");
        l.g(filePath, "filePath");
        ?? r12 = 0;
        try {
            if (TextUtils.isEmpty(filePath)) {
                return null;
            }
            try {
                inputStreamByPath = readInputStreamByPath(context, filePath);
                if (inputStreamByPath != null) {
                    try {
                        byte[] bArr = new byte[inputStreamByPath.available()];
                        inputStreamByPath.read(bArr);
                        try {
                            inputStreamByPath.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        return bArr;
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        if (inputStreamByPath != null) {
                            try {
                                inputStreamByPath.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        return null;
                    }
                }
            } catch (IOException e7) {
                e = e7;
                inputStreamByPath = null;
            } catch (Throwable th2) {
                th = th2;
                if (r12 != 0) {
                    try {
                        r12.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                throw th;
            }
            return null;
        } catch (Throwable th3) {
            th = th3;
            r12 = context;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String readContentByPath(Context context, String str) {
        return readContentByPath$default(context, str, null, 4, null);
    }

    public static /* synthetic */ String readContentByPath$default(Context context, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = "UTF-8";
        }
        return readContentByPath(context, str, str2);
    }

    public static final InputStream readInputStreamByPath(Context context, String path) {
        l.g(context, "context");
        l.g(path, "path");
        if (TextUtils.isEmpty(path)) {
            return null;
        }
        try {
            try {
                return context.getAssets().open(path);
            } catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        } catch (IOException unused) {
            return new FileInputStream(path);
        }
    }

    public static final HashMap<String, Object> readJSONObjectMapByPath(Context context, String filePath) {
        l.g(context, "context");
        l.g(filePath, "filePath");
        if (TextUtils.isEmpty(filePath)) {
            return null;
        }
        String contentByPath$default = readContentByPath$default(context, filePath, null, 4, null);
        if (TextUtils.isEmpty(contentByPath$default)) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        try {
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (contentByPath$default == null) {
            l.l();
            throw null;
        }
        JSONObject jSONObject = new JSONObject(contentByPath$default);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object objOpt = jSONObject.opt(key);
            l.b(key, "key");
            map.put(key, objOpt);
        }
        return map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0093 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean writeToFile(File targetFile, InputStream inputStream) throws Throwable {
        FileOutputStream fileOutputStream;
        BufferedInputStream bufferedInputStream;
        l.g(targetFile, "targetFile");
        l.g(inputStream, "inputStream");
        BufferedOutputStream bufferedOutputStream = null;
        try {
            fileOutputStream = new FileOutputStream(targetFile);
            try {
                BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                try {
                    bufferedInputStream = new BufferedInputStream(inputStream);
                    try {
                        byte[] bArr = new byte[1024];
                        for (int i10 = bufferedInputStream.read(bArr); i10 > 0; i10 = bufferedInputStream.read(bArr)) {
                            bufferedOutputStream2.write(bArr, 0, i10);
                            bufferedOutputStream2.flush();
                        }
                        try {
                            bufferedOutputStream2.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            e2.printStackTrace();
                        }
                        try {
                            bufferedInputStream.close();
                            return true;
                        } catch (IOException e4) {
                            e4.printStackTrace();
                            return true;
                        }
                    } catch (IOException e7) {
                        e = e7;
                        bufferedOutputStream = bufferedOutputStream2;
                        try {
                            e.printStackTrace();
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (IOException e10) {
                                    e10.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e11) {
                                    e11.printStackTrace();
                                }
                            }
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException e12) {
                                    e12.printStackTrace();
                                }
                            }
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            if (bufferedOutputStream != null) {
                                try {
                                    bufferedOutputStream.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e14) {
                                    e14.printStackTrace();
                                }
                            }
                            if (bufferedInputStream != null) {
                                throw th;
                            }
                            try {
                                bufferedInputStream.close();
                                throw th;
                            } catch (IOException e15) {
                                e15.printStackTrace();
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                        }
                        if (fileOutputStream != null) {
                        }
                        if (bufferedInputStream != null) {
                        }
                    }
                } catch (IOException e16) {
                    e = e16;
                    bufferedInputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    bufferedInputStream = null;
                }
            } catch (IOException e17) {
                e = e17;
                bufferedInputStream = null;
            } catch (Throwable th5) {
                th = th5;
                bufferedInputStream = null;
            }
        } catch (IOException e18) {
            e = e18;
            fileOutputStream = null;
            bufferedInputStream = null;
        } catch (Throwable th6) {
            th = th6;
            fileOutputStream = null;
            bufferedInputStream = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final File getExternalFile(String targetFilePath, boolean needDeleteOriginal) {
        l.g(targetFilePath, "targetFilePath");
        File file = new File(targetFilePath);
        String parent = file.getParent();
        if (parent != null) {
            createFileDir(parent);
        }
        if (needDeleteOriginal && file.exists()) {
            file.delete();
        }
        return file;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static final String readContentByPath(Context context, String filePath, String charsetName) {
        l.g(context, "context");
        l.g(filePath, "filePath");
        l.g(charsetName, "charsetName");
        InputStream inputStreamByPath = null;
        if (TextUtils.isEmpty(filePath)) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        try {
            try {
                try {
                    inputStreamByPath = readInputStreamByPath(context, filePath);
                    if (inputStreamByPath != null) {
                        char[] cArr = new char[1024];
                        InputStreamReader inputStreamReader = new InputStreamReader(inputStreamByPath, charsetName);
                        while (true) {
                            int i10 = inputStreamReader.read(cArr, 0, 1024);
                            if (i10 < 0) {
                                break;
                            }
                            sb2.append(cArr, 0, i10);
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    if (inputStreamByPath != null) {
                        inputStreamByPath.close();
                    }
                }
                if (inputStreamByPath != null) {
                    inputStreamByPath.close();
                }
            } catch (Throwable th2) {
                if (inputStreamByPath != null) {
                    try {
                        inputStreamByPath.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
        return sb2.toString();
    }

    public static final boolean writeToFile(File targetFile, String content) throws Throwable {
        FileOutputStream fileOutputStream;
        l.g(targetFile, "targetFile");
        l.g(content, "content");
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(targetFile);
            } catch (IOException e) {
                e = e;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            Charset charsetForName = Charset.forName("utf-8");
            l.b(charsetForName, "Charset.forName(charsetName)");
            byte[] bytes = content.getBytes(charsetForName);
            l.b(bytes, "(this as java.lang.String).getBytes(charset)");
            fileOutputStream.write(bytes);
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e2) {
                e2.printStackTrace();
                return true;
            }
        } catch (IOException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 == null) {
                return false;
            }
            try {
                fileOutputStream2.close();
                return false;
            } catch (IOException e7) {
                e7.printStackTrace();
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
    }

    public static final boolean writeToFile(File targetFile, byte[] byteArray) throws Throwable {
        FileOutputStream fileOutputStream;
        l.g(targetFile, "targetFile");
        l.g(byteArray, "byteArray");
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(targetFile);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e) {
            e = e;
        }
        try {
            fileOutputStream.write(byteArray);
            try {
                fileOutputStream.close();
                return true;
            } catch (IOException e2) {
                e2.printStackTrace();
                return true;
            }
        } catch (IOException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            e.printStackTrace();
            if (fileOutputStream2 == null) {
                return false;
            }
            try {
                fileOutputStream2.close();
                return false;
            } catch (IOException e7) {
                e7.printStackTrace();
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            throw th;
        }
    }
}

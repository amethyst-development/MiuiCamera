package C7;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.onetrack.api.al;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a extends ContentProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final File f1700a = new File("/");
    public static volatile HashMap<String, File> b = new HashMap<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f1701c;

    public static HashMap<String, File> a(Context context, String str) {
        HashMap<String, File> map = new HashMap<>();
        try {
            XmlResourceParser xmlResourceParserLoadXmlMetaData = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).loadXmlMetaData(context.getPackageManager(), str);
            if (xmlResourceParserLoadXmlMetaData == null) {
                return map;
            }
            while (true) {
                int next = xmlResourceParserLoadXmlMetaData.next();
                if (next == 1) {
                    break;
                }
                if (next == 2) {
                    String name = xmlResourceParserLoadXmlMetaData.getName();
                    File externalStorageDirectory = null;
                    String attributeValue = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, "name");
                    String attributeValue2 = xmlResourceParserLoadXmlMetaData.getAttributeValue(null, al.f19770I);
                    if ("root-path".equals(name)) {
                        externalStorageDirectory = f1700a;
                    } else if ("files-path".equals(name)) {
                        externalStorageDirectory = context.getFilesDir();
                    } else if ("cache-path".equals(name)) {
                        externalStorageDirectory = context.getCacheDir();
                    } else if ("external-path".equals(name)) {
                        externalStorageDirectory = Environment.getExternalStorageDirectory();
                    } else if ("external-files-path".equals(name)) {
                        File[] externalFilesDirs = context.getExternalFilesDirs(null);
                        if (externalFilesDirs.length > 0) {
                            externalStorageDirectory = externalFilesDirs[0];
                        }
                    } else if ("external-cache-path".equals(name)) {
                        File[] externalCacheDirs = context.getExternalCacheDirs();
                        if (externalCacheDirs.length > 0) {
                            externalStorageDirectory = externalCacheDirs[0];
                        }
                    } else if ("external-media-path".equals(name)) {
                        File[] externalMediaDirs = context.getExternalMediaDirs();
                        if (externalMediaDirs.length > 0) {
                            externalStorageDirectory = externalMediaDirs[0];
                        }
                    }
                    if (externalStorageDirectory != null) {
                        String[] strArr = {attributeValue2};
                        for (int i10 = 0; i10 < 1; i10++) {
                            String str2 = strArr[i10];
                            if (str2 != null) {
                                externalStorageDirectory = new File(externalStorageDirectory, str2);
                            }
                        }
                        if (!TextUtils.isEmpty(attributeValue)) {
                            try {
                                b.put(attributeValue, externalStorageDirectory.getCanonicalFile());
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return map;
    }

    @Override // android.content.ContentProvider
    public final int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final String getType(@NonNull Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public final Uri insert(@NonNull Uri uri, @Nullable ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        boolean z4 = false;
        try {
            if ((getContext().getPackageManager().getPackageInfo("com.miui.bugreport", 0).applicationInfo.flags & 1) != 0) {
                z4 = true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        f1701c = z4;
        b.putAll(a(getContext(), "com.miui.bugreport.DEFAULT_LOG_DIR"));
        b.putAll(a(getContext(), "com.miui.bugreport.LOG_DIR"));
        return true;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public ParcelFileDescriptor openFile(@NonNull Uri uri, @NonNull String str) throws FileNotFoundException {
        File file;
        String canonicalPath;
        Iterator<Map.Entry<String, File>> it;
        if (!f1701c) {
            return null;
        }
        String path = Uri.parse(Uri.decode(uri.toString())).getPath();
        if (TextUtils.isEmpty(path)) {
            throw new FileNotFoundException();
        }
        try {
            file = new File(path);
            canonicalPath = file.getCanonicalPath();
            it = b.entrySet().iterator();
        } catch (IOException e) {
            e.printStackTrace();
        }
        while (it.hasNext()) {
            if (canonicalPath.startsWith(it.next().getValue().getPath())) {
                return ParcelFileDescriptor.open(file, 268435456);
            }
            return null;
        }
        return null;
    }

    @Override // android.content.ContentProvider
    @Nullable
    public Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2) {
        if (!f1701c) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        ArrayList<String> arrayList = new ArrayList<>();
        Iterator<Map.Entry<String, File>> it = b.entrySet().iterator();
        while (it.hasNext()) {
            File value = it.next().getValue();
            if (value.exists()) {
                linkedList.offer(value);
                while (linkedList.size() != 0) {
                    File file = (File) linkedList.poll();
                    if (file.isFile()) {
                        arrayList.add(file.getPath());
                    } else {
                        File[] fileArrListFiles = file.listFiles();
                        if (fileArrListFiles != null) {
                            for (File file2 : fileArrListFiles) {
                                if (file2.isFile()) {
                                    arrayList.add(file2.getPath());
                                } else if (file2.isDirectory()) {
                                    linkedList.offer(file2);
                                }
                            }
                        }
                    }
                }
            }
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[0]);
        Bundle bundle = new Bundle();
        bundle.putStringArrayList("logDir", arrayList);
        matrixCursor.setExtras(bundle);
        return matrixCursor;
    }

    @Override // android.content.ContentProvider
    public final int update(@NonNull Uri uri, @Nullable ContentValues contentValues, @Nullable String str, @Nullable String[] strArr) {
        return 0;
    }
}

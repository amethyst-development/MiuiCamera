package q4;

import A.N2;
import A.W;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import androidx.documentfile.provider.DocumentFile;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: renamed from: q4.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3177a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0385a f27613a;

    /* JADX INFO: renamed from: q4.a$a, reason: collision with other inner class name */
    public static class C0385a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String[] f27614a;
        public HashMap<String, DocumentFile> b;

        @JacocoForceIgnore
        public final DocumentFile a(String str) {
            String str2;
            Log.d("FileCompat", "getDocumentFileByPath start>>", new Object[0]);
            String[] strArr = this.f27614a;
            if (strArr == null) {
                str2 = null;
            } else {
                int length = strArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    str2 = strArr[i10];
                    if (str.startsWith(str2)) {
                        break;
                    }
                }
                str2 = null;
            }
            if (str2 == null) {
                Log.w("FileCompat", N2.g("getDocumentFileByPath: no sd path for ", str), new Object[0]);
                return null;
            }
            HashMap<String, DocumentFile> map = this.b;
            DocumentFile documentFile = map.get(str);
            if (documentFile != null && documentFile.exists()) {
                return documentFile;
            }
            String string = Global.getApplication().getSharedPreferences("sd_path_tree_uri", 0).getString(str2, null);
            Uri uri = string == null ? null : Uri.parse(string);
            if (uri == null) {
                Log.w("FileCompat", "getDocumentFileByPath: no tree uri for ".concat(str2), new Object[0]);
                return null;
            }
            DocumentFile documentFileFromTreeUri = DocumentFile.fromTreeUri(Global.getApplication(), uri);
            StringBuilder sbG = androidx.constraintlayout.core.a.g(str2);
            String str3 = File.separator;
            sbG.append(str3);
            sbG.append(Environment.DIRECTORY_DCIM);
            String string2 = sbG.toString();
            if (str.equals(string2)) {
                return documentFileFromTreeUri;
            }
            String strSubstring = str.substring(string2.length() + 1);
            if (TextUtils.isEmpty(strSubstring)) {
                Log.w("FileCompat", "getDocumentFileByPath: empty relative path", new Object[0]);
                return null;
            }
            String[] strArrSplit = strSubstring.split(str3);
            int length2 = strArrSplit.length - 1;
            String[] strArr2 = new String[length2];
            System.arraycopy(strArrSplit, 0, strArr2, 0, strArrSplit.length - 1);
            for (int i11 = 0; i11 < length2; i11++) {
                String str4 = strArr2[i11];
                if (documentFileFromTreeUri == null) {
                    break;
                }
                documentFileFromTreeUri = documentFileFromTreeUri.findFile(str4);
                if (documentFileFromTreeUri == null) {
                    Log.d("FileCompat", N2.g("getDocumentFileByPath: no document for ", str4), new Object[0]);
                    return null;
                }
            }
            if (documentFileFromTreeUri == null) {
                Log.d("FileCompat", "getDocumentFileByPath: no document for ".concat(strSubstring), new Object[0]);
                return null;
            }
            String str5 = strArrSplit[strArrSplit.length - 1];
            Log.d("FileCompat", "getDocumentFileByPath: createIfNotFound = false", new Object[0]);
            long jCurrentTimeMillis = System.currentTimeMillis();
            DocumentFile documentFileFindFile = documentFileFromTreeUri.findFile(str5);
            if (documentFileFindFile != null) {
                map.put(str, documentFileFindFile);
            }
            Log.d("FileCompat", W.a(jCurrentTimeMillis, " ms", new StringBuilder("getDocumentFileByPath end<< cost time = ")), new Object[0]);
            return documentFileFindFile;
        }

        public final void b() {
            String[] strArr = new String[0];
            ArrayList arrayList = new ArrayList();
            String strC = C3178b.c(Global.getApplication());
            Log.d("FileCompat", N2.g("updateSDPath: activePath = ", strC), new Object[0]);
            if (!TextUtils.isEmpty(strC)) {
                arrayList.add(strC);
            }
            if (!arrayList.isEmpty()) {
                strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            }
            this.f27614a = strArr;
        }
    }

    static {
        C0385a c0385a = new C0385a();
        c0385a.b = new HashMap<>(1);
        c0385a.b();
        f27613a = c0385a;
    }

    @JacocoForceIgnore
    public static boolean a(String str) {
        C0385a c0385a = f27613a;
        c0385a.getClass();
        if (new File(str).exists()) {
            return true;
        }
        String[] strArr = c0385a.f27614a;
        if (strArr != null) {
            int length = strArr.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    break;
                }
                if (!str.startsWith(strArr[i10])) {
                    i10++;
                } else if (c0385a.a(str) != null) {
                    return true;
                }
            }
        }
        return false;
    }

    @JacocoForceIgnore
    public static String b(String str) {
        int iLastIndexOf = str.lastIndexOf(".");
        if (iLastIndexOf < 0) {
            return null;
        }
        String lowerCase = str.substring(iLastIndexOf + 1).toLowerCase(Locale.ENGLISH);
        lowerCase.getClass();
        switch (lowerCase) {
        }
        return null;
    }

    @JacocoForceIgnore
    public static void c(String str, String str2) throws IOException {
        C0385a c0385a = f27613a;
        c0385a.getClass();
        if (new File(str).renameTo(new File(str2))) {
            return;
        }
        String parent = new File(str).getParent();
        String parent2 = new File(str2).getParent();
        Objects.requireNonNull(parent);
        if (!parent.equalsIgnoreCase(parent2)) {
            Log.w("FileCompat", "only support rename to the same folder", new Object[0]);
            return;
        }
        String name = new File(str2).getName();
        DocumentFile documentFileA = c0385a.a(str);
        if (documentFileA == null) {
            Log.w("FileCompat", "renameFile: null document", new Object[0]);
            return;
        }
        try {
            documentFileA.renameTo(name);
        } catch (Exception e) {
            throw new IOException(N2.g("renameFile error, path = ", str), e);
        }
    }
}

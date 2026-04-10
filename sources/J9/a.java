package J9;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.android.camera.log.Log;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import ie.C2772a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import le.EnumC2904a;
import te.AbstractC3383a;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: J9.a$a, reason: collision with other inner class name */
    public class C0056a extends AbstractC3383a {
        public final /* synthetic */ String b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f4045c;
        public final /* synthetic */ b d;
        public final /* synthetic */ String e;

        public C0056a(String str, String str2, b bVar, String str3) {
            this.b = str;
            this.f4045c = str2;
            this.d = bVar;
            this.e = str3;
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void a(@NonNull C2772a c2772a) {
            Log.d("CloudResDownload", "okDownload retry: " + c2772a.f22752p.f27257a, new Object[0]);
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void b(@NonNull C2772a c2772a) {
            Log.d("CloudResDownload", "okDownload connected: " + c2772a.f22752p.f27257a, new Object[0]);
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void c(@NonNull C2772a c2772a) {
            Log.d("CloudResDownload", "okDownload taskStart: " + c2772a.f22752p.f27257a, new Object[0]);
        }

        /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
        /* JADX WARN: Removed duplicated region for block: B:34:0x00d0  */
        @Override // ue.C3422a.InterfaceC0410a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void d(@NonNull C2772a c2772a, @NonNull EnumC2904a enumC2904a, @Nullable IOException iOException) {
            String string;
            MessageDigest messageDigest;
            FileInputStream fileInputStream;
            byte[] bArr;
            Log.d("CloudResDownload", "okDownload taskEnd: " + c2772a.f22752p.f27257a + ", endCause=" + enumC2904a, new Object[0]);
            int iOrdinal = enumC2904a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3 && iOrdinal != 4 && iOrdinal != 5) {
                    this.d.a();
                    return;
                }
                this.d.a();
                StringBuilder sb2 = new StringBuilder("okDownload error:");
                sb2.append(iOException == null ? enumC2904a.toString() : iOException.getMessage());
                Log.e("CloudResDownload", sb2.toString(), new Object[0]);
                return;
            }
            File file = new File(this.b, c2772a.f22752p.f27257a);
            String str = this.f4045c;
            try {
                messageDigest = MessageDigest.getInstance("MD5");
                fileInputStream = new FileInputStream(file);
                bArr = new byte[8192];
            } catch (Exception unused) {
                Log.d("CloudResDownload", "calculateMD5 fail！", new Object[0]);
                string = null;
            }
            while (true) {
                int i10 = fileInputStream.read(bArr);
                if (i10 == -1) {
                    break;
                } else {
                    messageDigest.update(bArr, 0, i10);
                }
                if (str.equals(string)) {
                    Log.d("CloudResDownload", "taskEnd: MD5 verify fail", new Object[0]);
                    this.d.a();
                    return;
                }
                File file2 = new File(this.b, this.e);
                Log.d("CloudResDownload", "taskEnd: prepare decompressZip", new Object[0]);
                try {
                    a.a(file, file2);
                    boolean zDelete = file.delete();
                    this.d.b();
                    Log.d("CloudResDownload", "taskEnd: " + zDelete, new Object[0]);
                    Log.d("CloudResDownload", "taskEnd: decompressZip success", new Object[0]);
                    return;
                } catch (IOException e) {
                    this.d.a();
                    Log.d("CloudResDownload", "taskEnd: decompressZip fail", new Object[0]);
                    throw new RuntimeException(e);
                }
            }
            fileInputStream.close();
            StringBuilder sb3 = new StringBuilder();
            for (byte b : messageDigest.digest()) {
                sb3.append(String.format("%02x", Byte.valueOf(b)));
            }
            string = sb3.toString();
            if (str.equals(string)) {
            }
        }

        @Override // ue.C3422a.InterfaceC0410a
        public final void e(@NonNull C2772a c2772a, long j10) {
            Log.d("CloudResDownload", "okDownload progress: " + c2772a.f22752p.f27257a, new Object[0]);
        }
    }

    public interface b {
        void a();

        void b();
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, MOVE_EXCEPTION, INVOKE, MOVE_EXCEPTION] complete} */
    public static void a(File file, File file2) throws IOException {
        if (!file2.exists()) {
            file2.mkdirs();
        }
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(file));
        while (true) {
            try {
                ZipEntry nextEntry = zipInputStream.getNextEntry();
                if (nextEntry == null) {
                    zipInputStream.close();
                    return;
                }
                File file3 = new File(file2, nextEntry.getName());
                if (nextEntry.isDirectory()) {
                    file3.mkdirs();
                } else {
                    file3.getParentFile().mkdirs();
                    FileOutputStream fileOutputStream = new FileOutputStream(file3);
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i10 = zipInputStream.read(bArr);
                            if (i10 <= 0) {
                                break;
                            } else {
                                fileOutputStream.write(bArr, 0, i10);
                            }
                        }
                        fileOutputStream.close();
                    } finally {
                    }
                }
                zipInputStream.closeEntry();
            } catch (Throwable th2) {
                try {
                    zipInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void b(Context context, @NonNull String str, @NonNull String str2, @NonNull String str3, Boolean bool, b bVar) {
        int iLastIndexOf;
        String strSubstring = null;
        StringBuilder sbG = androidx.constraintlayout.core.a.g((bool.booleanValue() ? context.getExternalFilesDir(null) : context.getFilesDir()).getAbsolutePath());
        sbG.append(str.isEmpty() ? "" : "/".concat(str));
        String string = sbG.toString();
        if (str3 != null && !str3.isEmpty() && (iLastIndexOf = (strSubstring = str3.substring(str3.lastIndexOf(47) + 1)).lastIndexOf(46)) != -1) {
            strSubstring = strSubstring.substring(0, iLastIndexOf);
        }
        C2772a.C0313a c0313a = new C2772a.C0313a(str3, string, androidx.concurrent.futures.a.g(str2, SplitConstants.DOT_ZIP));
        c0313a.f22761h = 150;
        c0313a.f22763j = false;
        c0313a.a().i(new C0056a(string, strSubstring, bVar, str2));
    }
}

package com.iqiyi.android.qigsaw.core.splitinstall;

import A.Q;
import O8.d;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.Signature;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
class SignatureValidator {
    private static final String TAG = "SignatureValidator";

    private SignatureValidator() {
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE] complete} */
    private static boolean a(String str, List<X509Certificate> list) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            try {
                X509Certificate[][] x509CertificateArrI = d.i(randomAccessFile);
                randomAccessFile.close();
                if (x509CertificateArrI == null || x509CertificateArrI.length == 0 || x509CertificateArrI[0].length == 0) {
                    SplitLog.e(TAG, Q.e("Downloaded split ", str, " is not signed."), new Object[0]);
                    return false;
                }
                if (list.isEmpty()) {
                    SplitLog.e(TAG, "No certificates found for app.", new Object[0]);
                    return false;
                }
                for (X509Certificate x509Certificate : list) {
                    for (X509Certificate[] x509CertificateArr : x509CertificateArrI) {
                        if (x509CertificateArr[0].equals(x509Certificate)) {
                            break;
                        }
                    }
                    SplitLog.i(TAG, "There's an app certificate that doesn't sign the split.", new Object[0]);
                    return false;
                }
                return true;
            } finally {
                try {
                    randomAccessFile.close();
                } catch (IOException unused) {
                }
            }
        } catch (Exception e) {
            SplitLog.e(TAG, "Downloaded split " + str + " is not signed.", e);
            return false;
        }
    }

    private static X509Certificate decodeCertificate(Signature signature) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(signature.toByteArray()));
        } catch (CertificateException e) {
            SplitLog.e(TAG, "Cannot decode certificate.", e);
            return null;
        }
    }

    @SuppressLint({"PackageManagerGetSignatures"})
    private static Signature[] getAppSignature(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 64).signatures;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean validateSplit(Context context, File file) {
        ArrayList arrayList;
        Signature[] appSignature = getAppSignature(context);
        if (appSignature == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Signature signature : appSignature) {
                X509Certificate x509CertificateDecodeCertificate = decodeCertificate(signature);
                if (x509CertificateDecodeCertificate != null) {
                    arrayList2.add(x509CertificateDecodeCertificate);
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return false;
        }
        return a(file.getAbsolutePath(), arrayList);
    }
}

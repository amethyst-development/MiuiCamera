package com.iqiyi.android.qigsaw.core.splitinstall;

import A.N;
import A.O;
import A.W;
import Mf.f;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.iqiyi.android.qigsaw.core.common.FileUtil;
import com.iqiyi.android.qigsaw.core.common.OEMCompat;
import com.iqiyi.android.qigsaw.core.common.SplitBaseInfoProvider;
import com.iqiyi.android.qigsaw.core.common.SplitConstants;
import com.iqiyi.android.qigsaw.core.common.SplitLog;
import com.iqiyi.android.qigsaw.core.splitinstall.SplitInstaller;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitInfo;
import com.iqiyi.android.qigsaw.core.splitrequest.splitinfo.SplitPathManager;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.security.SignatureException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
final class SplitInstallerImpl extends SplitInstaller {
    private static final boolean IS_VM_MULTIDEX_CAPABLE = isVMMultiDexCapable(System.getProperty("java.vm.version"));
    private static final String TAG = "SplitInstallerImpl";
    private final Context appContext;
    private final boolean verifySignature;

    public SplitInstallerImpl(Context context, boolean z4) {
        this.appContext = context;
        this.verifySignature = z4;
    }

    private void deleteCorruptedFiles(List<File> list) {
        Iterator<File> it = list.iterator();
        while (it.hasNext()) {
            FileUtil.deleteFileSafely(it.next());
        }
    }

    private boolean isLibExtractNeeded(SplitInfo splitInfo) {
        return splitInfo.hasLibs();
    }

    private boolean isMultiDexExtractNeeded(SplitInfo splitInfo) {
        return splitInfo.isMultiDex();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private boolean isVMMultiDexCapable() {
        return IS_VM_MULTIDEX_CAPABLE;
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstaller
    public void checkSplitMD5(File file, String str) throws Throwable {
        String md5 = FileUtil.getMD5(file);
        if (str.equals(md5)) {
            return;
        }
        deleteCorruptedFiles(Collections.singletonList(file));
        throw new SplitInstaller.InstallException(-13, new IOException(N.g("Failed to check split apk md5, expect ", str, " but ", md5)));
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstaller
    public boolean createInstalledMark(File file) throws SplitInstaller.InstallException {
        if (file.exists()) {
            return false;
        }
        try {
            FileUtil.createFileSafely(file);
            return true;
        } catch (IOException e) {
            throw new SplitInstaller.InstallException(-16, e);
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstaller
    public boolean createInstalledMarkLock(File file, File file2) throws SplitInstaller.InstallException {
        if (file.exists()) {
            return false;
        }
        try {
            FileUtil.createFileSafelyLock(file, file2);
            return true;
        } catch (IOException e) {
            throw new SplitInstaller.InstallException(-16, e);
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstaller
    public void extractLib(SplitInfo splitInfo, File file) throws SplitInstaller.InstallException {
        try {
            SplitLibExtractor splitLibExtractor = new SplitLibExtractor(file, SplitPathManager.require().getSplitLibDir(splitInfo));
            try {
                try {
                    SplitLog.i(TAG, "Succeed to extract libs:  %s", splitLibExtractor.load(splitInfo, false).toString());
                } catch (IOException e) {
                    SplitLog.w(TAG, "Failed to load or extract lib files", e);
                    throw new SplitInstaller.InstallException(-15, e);
                }
            } finally {
                FileUtil.closeQuietly(splitLibExtractor);
            }
        } catch (IOException e2) {
            throw new SplitInstaller.InstallException(-15, e2);
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstaller
    public List<String> extractMultiDex(SplitInfo splitInfo, File file) throws SplitInstaller.InstallException {
        SplitLog.w(TAG, "VM do not support multi-dex, but split %s has multi dex files, so we need install other dex files manually", file.getName());
        File splitCodeCacheDir = SplitPathManager.require().getSplitCodeCacheDir(splitInfo);
        String str = splitInfo.getSplitName() + "@" + SplitBaseInfoProvider.getVersionName() + "@" + splitInfo.getSplitVersion();
        try {
            SplitMultiDexExtractor splitMultiDexExtractor = new SplitMultiDexExtractor(file, splitCodeCacheDir);
            try {
                try {
                    List<? extends File> listLoad = splitMultiDexExtractor.load(this.appContext, str, false);
                    ArrayList arrayList = new ArrayList(listLoad.size());
                    Iterator<? extends File> it = listLoad.iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next().getAbsolutePath());
                    }
                    SplitLog.w(TAG, "Succeed to load or extract dex files", listLoad.toString());
                    FileUtil.closeQuietly(splitMultiDexExtractor);
                    return arrayList;
                } catch (IOException e) {
                    SplitLog.w(TAG, "Failed to load or extract dex files", e);
                    throw new SplitInstaller.InstallException(-14, e);
                }
            } catch (Throwable th2) {
                FileUtil.closeQuietly(splitMultiDexExtractor);
                throw th2;
            }
        } catch (IOException e2) {
            throw new SplitInstaller.InstallException(-14, e2);
        }
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstaller
    public SplitInstaller.InstallResult install(boolean z4, SplitInfo splitInfo) throws Throwable {
        File file;
        File splitLibDir;
        ArrayList arrayList;
        long jCurrentTimeMillis = System.currentTimeMillis();
        File splitRootDir = SplitPathManager.require().getSplitRootDir(splitInfo);
        boolean zDeleteDir = FileUtil.deleteDir(splitRootDir, splitInfo.getSplitVersion());
        StringBuilder sb2 = new StringBuilder("delete splits: splitRootDir=");
        sb2.append(splitRootDir);
        sb2.append(", result=");
        sb2.append(zDeleteDir);
        sb2.append(", cost=");
        SplitLog.d(TAG, W.a(jCurrentTimeMillis, "ms", sb2), new Object[0]);
        File splitDir = SplitPathManager.require().getSplitDir(splitInfo);
        if (splitInfo.isBuiltIn() && splitInfo.getUrl().startsWith(SplitConstants.URL_NATIVE)) {
            file = new File(this.appContext.getApplicationInfo().nativeLibraryDir, System.mapLibraryName(SplitConstants.SPLIT_PREFIX + splitInfo.getSplitName()));
        } else {
            file = new File(splitDir, splitInfo.getSplitName() + SplitConstants.DOT_APK);
        }
        file.setReadOnly();
        if (!FileUtil.isLegalFile(file)) {
            throw new SplitInstaller.InstallException(-11, new FileNotFoundException("Split apk " + file.getAbsolutePath() + " is illegal!"));
        }
        if (this.verifySignature) {
            SplitLog.d(TAG, "Need to verify split %s signature!", file.getAbsolutePath());
            verifySignature(file);
        }
        checkSplitMD5(file, splitInfo.getMd5());
        if (isLibExtractNeeded(splitInfo)) {
            extractLib(splitInfo, file);
            splitLibDir = SplitPathManager.require().getSplitLibDir(splitInfo);
        } else {
            splitLibDir = null;
        }
        if (splitInfo.hasDex()) {
            arrayList = new ArrayList();
            arrayList.add(file.getAbsolutePath());
            if (!isVMMultiDexCapable() && isMultiDexExtractNeeded(splitInfo)) {
                arrayList.addAll(extractMultiDex(splitInfo, file));
            }
        } else {
            arrayList = null;
        }
        File splitMarkFile = SplitPathManager.require().getSplitMarkFile(splitInfo);
        if (arrayList != null) {
            String strJoin = TextUtils.join(File.pathSeparator, arrayList);
            File splitOptDir = SplitPathManager.require().getSplitOptDir(splitInfo);
            String absolutePath = splitLibDir != null ? splitLibDir.getAbsolutePath() : null;
            if (!splitMarkFile.exists()) {
                try {
                    new DexClassLoader(strJoin, splitOptDir.getAbsolutePath(), absolutePath, SplitInstallerImpl.class.getClassLoader());
                } catch (Throwable th2) {
                    throw new SplitInstaller.InstallException(-17, th2);
                }
            }
            if (OEMCompat.shouldCheckOatFileInCurrentSys()) {
                SplitLog.v(TAG, "Start to check oat file, current api level is " + Build.VERSION.SDK_INT, new Object[0]);
                boolean zIsSpecialManufacturer = OEMCompat.isSpecialManufacturer();
                File oatFilePath = OEMCompat.getOatFilePath(file, splitOptDir);
                if (FileUtil.isLegalFile(oatFilePath)) {
                    boolean zCheckOatFile = OEMCompat.checkOatFile(oatFilePath);
                    SplitLog.v(TAG, O.b("Result of oat file %s is ", zCheckOatFile), oatFilePath.getAbsoluteFile());
                    if (!zCheckOatFile) {
                        SplitLog.w(TAG, f.e(oatFilePath, new StringBuilder("Failed to check oat file ")), new Object[0]);
                        if (zIsSpecialManufacturer) {
                            try {
                                FileUtil.deleteFileSafelyLock(oatFilePath, SplitPathManager.require().getSplitSpecialLockFile(splitInfo));
                            } catch (IOException unused) {
                                SplitLog.w(TAG, "Failed to delete corrupted oat file " + oatFilePath.exists(), new Object[0]);
                            }
                        } else {
                            FileUtil.deleteFileSafely(oatFilePath);
                        }
                        throw new SplitInstaller.InstallException(-18, new FileNotFoundException("System generate split " + splitInfo.getSplitName() + " oat file failed!"));
                    }
                } else if (zIsSpecialManufacturer) {
                    SplitLog.v(TAG, "Oat file %s is not exist in vivo & oppo, system would use interpreter mode.", oatFilePath.getAbsoluteFile());
                    File splitSpecialMarkFile = SplitPathManager.require().getSplitSpecialMarkFile(splitInfo);
                    if (!splitMarkFile.exists() && !splitSpecialMarkFile.exists()) {
                        return new SplitInstaller.InstallResult(splitInfo.getSplitName(), file, arrayList, createInstalledMarkLock(splitSpecialMarkFile, SplitPathManager.require().getSplitSpecialLockFile(splitInfo)));
                    }
                }
            }
        }
        return new SplitInstaller.InstallResult(splitInfo.getSplitName(), file, arrayList, createInstalledMark(splitMarkFile));
    }

    @Override // com.iqiyi.android.qigsaw.core.splitinstall.SplitInstaller
    public void verifySignature(File file) throws SplitInstaller.InstallException {
        if (SignatureValidator.validateSplit(this.appContext, file)) {
            return;
        }
        deleteCorruptedFiles(Collections.singletonList(file));
        throw new SplitInstaller.InstallException(-12, new SignatureException("Failed to check split apk " + file.getAbsolutePath() + " signature!"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean isVMMultiDexCapable(String str) {
        boolean z4;
        int i10;
        int i11;
        if (str != null) {
            Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(str);
            if (matcher.matches()) {
                z4 = true;
                try {
                    i10 = Integer.parseInt(matcher.group(1));
                    i11 = Integer.parseInt(matcher.group(2));
                } catch (NumberFormatException unused) {
                }
                if (i10 <= 2 && (i10 != 2 || i11 < 1)) {
                    z4 = false;
                }
            }
        }
        StringBuilder sb2 = new StringBuilder("VM with version ");
        sb2.append(str);
        sb2.append(z4 ? " has multidex support" : " does not have multidex support");
        SplitLog.i("Split:MultiDex", sb2.toString(), new Object[0]);
        return z4;
    }
}

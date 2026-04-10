package org.apache.xmlbeans.impl.tool;

import A.C0542c0;
import A.S;
import com.google.android.exoplayer2.C;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;
import org.apache.xmlbeans.SchemaTypeSystem;
import org.apache.xmlbeans.SystemProperties;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.util.FilerImpl;
import uj.a;

/* JADX INFO: loaded from: classes7.dex */
public class SchemaCodeGenerator {
    static final /* synthetic */ boolean $assertionsDisabled;
    static /* synthetic */ Class class$org$apache$xmlbeans$impl$tool$SchemaCodeGenerator;
    private static Set deleteFileQueue;
    private static int triesRemaining;

    static {
        if (class$org$apache$xmlbeans$impl$tool$SchemaCodeGenerator == null) {
            class$org$apache$xmlbeans$impl$tool$SchemaCodeGenerator = class$("org.apache.xmlbeans.impl.tool.SchemaCodeGenerator");
        }
        $assertionsDisabled = true;
        deleteFileQueue = new HashSet();
        triesRemaining = 0;
    }

    public static /* synthetic */ Class class$(String str) throws Throwable {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e) {
            throw C0542c0.l(e);
        }
    }

    public static File createTempDir() throws IOException {
        String str;
        try {
            new File(SystemProperties.getProperty("java.io.tmpdir")).mkdirs();
        } catch (Exception e) {
            e.printStackTrace();
        }
        File file = null;
        File fileCreateTempFile = File.createTempFile("xbean", null);
        String absolutePath = fileCreateTempFile.getAbsolutePath();
        if (!absolutePath.endsWith(".tmp")) {
            throw new IOException("Error: createTempFile did not create a file ending with .tmp");
        }
        int i10 = 0;
        String strI = S.i(absolutePath, 4, 0);
        while (true) {
            if (i10 >= 100) {
                break;
            }
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(strI);
            stringBuffer.append(".d");
            if (i10 == 0) {
                str = "";
            } else {
                int i11 = i10 + 1;
                String string = Integer.toString(i10);
                i10 = i11;
                str = string;
            }
            stringBuffer.append(str);
            File file2 = new File(stringBuffer.toString());
            if (file2.exists()) {
                i10++;
                file = file2;
            } else {
                boolean zMkdirs = file2.mkdirs();
                if (!$assertionsDisabled && !zMkdirs) {
                    StringBuffer stringBuffer2 = new StringBuffer("Could not create ");
                    stringBuffer2.append(file2.getAbsolutePath());
                    throw new AssertionError(stringBuffer2.toString());
                }
                file = file2;
            }
        }
        fileCreateTempFile.deleteOnExit();
        return file;
    }

    private static void deleteDirRecursively(File file, File file2) {
        String[] list = file2.list();
        while (list != null && list.length == 0 && !file2.equals(file)) {
            file2.delete();
            file2 = file2.getParentFile();
            list = file2.list();
        }
    }

    public static void deleteObsoleteFiles(File file, File file2, Set set) {
        if (!file.isDirectory() || !file2.isDirectory()) {
            throw new IllegalArgumentException();
        }
        String absolutePath = file2.getAbsolutePath();
        if (absolutePath.length() <= 5) {
            return;
        }
        if (!absolutePath.startsWith("/home/") || (absolutePath.indexOf("/", 6) < absolutePath.length() - 1 && absolutePath.indexOf("/", 6) >= 0)) {
            File[] fileArrListFiles = file2.listFiles();
            for (int i10 = 0; i10 < fileArrListFiles.length; i10++) {
                if (fileArrListFiles[i10].isDirectory()) {
                    deleteObsoleteFiles(file, fileArrListFiles[i10], set);
                } else if (!set.contains(fileArrListFiles[i10])) {
                    deleteXmlBeansFile(fileArrListFiles[i10]);
                    deleteDirRecursively(file, fileArrListFiles[i10].getParentFile());
                }
            }
        }
    }

    private static void deleteXmlBeansFile(File file) {
        if (file.getName().endsWith(".java")) {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void giveUp() {
        synchronized (deleteFileQueue) {
            deleteFileQueue.clear();
            triesRemaining = 0;
        }
    }

    public static void saveTypeSystem(SchemaTypeSystem schemaTypeSystem, File file, File file2, a aVar, XmlOptions xmlOptions) throws IOException {
        schemaTypeSystem.save(new FilerImpl(file, null, aVar, false, false));
    }

    public static void tryHardToDelete(File file) {
        tryToDelete(file);
        if (file.exists()) {
            tryToDeleteLater(file);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean tryNowThatItsLater() {
        ArrayList<File> arrayList;
        boolean z4;
        synchronized (deleteFileQueue) {
            arrayList = new ArrayList(deleteFileQueue);
            deleteFileQueue.clear();
        }
        ArrayList arrayList2 = new ArrayList();
        for (File file : arrayList) {
            tryToDelete(file);
            if (file.exists()) {
                arrayList2.add(file);
            }
        }
        synchronized (deleteFileQueue) {
            try {
                int i10 = triesRemaining;
                z4 = true;
                if (i10 > 0) {
                    triesRemaining = i10 - 1;
                }
                if (triesRemaining <= 0 || arrayList2.size() == 0) {
                    triesRemaining = 0;
                } else {
                    deleteFileQueue.addAll(arrayList2);
                }
                if (triesRemaining > 0) {
                    z4 = false;
                }
            } finally {
            }
        }
        return z4;
    }

    private static void tryToDelete(File file) {
        String[] list;
        if (file.exists()) {
            if (file.isDirectory() && (list = file.list()) != null) {
                for (String str : list) {
                    tryToDelete(new File(file, str));
                }
            }
            file.delete();
        }
    }

    private static void tryToDeleteLater(File file) {
        synchronized (deleteFileQueue) {
            try {
                deleteFileQueue.add(file);
                if (triesRemaining == 0) {
                    new Thread() { // from class: org.apache.xmlbeans.impl.tool.SchemaCodeGenerator.1
                        @Override // java.lang.Thread, java.lang.Runnable
                        public void run() {
                            while (!SchemaCodeGenerator.tryNowThatItsLater()) {
                                try {
                                    Thread.sleep(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
                                } catch (InterruptedException unused) {
                                    SchemaCodeGenerator.giveUp();
                                    return;
                                }
                            }
                        }
                    };
                }
                if (triesRemaining < 10) {
                    triesRemaining = 10;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}

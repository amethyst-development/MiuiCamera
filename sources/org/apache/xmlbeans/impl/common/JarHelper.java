package org.apache.xmlbeans.impl.common;

import A.C0594m2;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;
import java.util.jar.JarOutputStream;

/* JADX INFO: loaded from: classes7.dex */
public class JarHelper {
    private static final int BUFFER_SIZE = 2156;
    private static final char SEP = '/';
    private byte[] mBuffer = new byte[BUFFER_SIZE];
    private int mByteCount = 0;
    private boolean mVerbose = false;
    private String mDestJarName = "";

    public static void main(String[] strArr) throws IOException {
        if (strArr.length < 2) {
            System.err.println("Usage: JarHelper jarname.jar directory");
            return;
        }
        JarHelper jarHelper = new JarHelper();
        jarHelper.mVerbose = true;
        jarHelper.jarDir(new File(strArr[1]), new File(strArr[0]));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void jarDir(File file, File file2) throws IOException {
        if (file == null || file2 == null) {
            throw new IllegalArgumentException();
        }
        this.mDestJarName = file2.getCanonicalPath();
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        JarOutputStream jarOutputStream = new JarOutputStream(fileOutputStream);
        try {
            try {
                jarDir(file, jarOutputStream, null);
            } catch (IOException e) {
                throw e;
            }
        } finally {
            jarOutputStream.close();
            fileOutputStream.close();
        }
    }

    public void setVerbose(boolean z4) {
        this.mVerbose = z4;
    }

    public void unjar(InputStream inputStream, File file) throws IOException {
        JarInputStream jarInputStream = new JarInputStream(inputStream);
        while (true) {
            JarEntry nextJarEntry = jarInputStream.getNextJarEntry();
            if (nextJarEntry == null) {
                jarInputStream.close();
                return;
            }
            if (nextJarEntry.isDirectory()) {
                File file2 = new File(file, nextJarEntry.getName());
                file2.mkdir();
                if (nextJarEntry.getTime() != -1) {
                    file2.setLastModified(nextJarEntry.getTime());
                }
            } else {
                byte[] bArr = new byte[BUFFER_SIZE];
                File file3 = new File(file, nextJarEntry.getName());
                if (this.mVerbose) {
                    PrintStream printStream = System.out;
                    StringBuffer stringBuffer = new StringBuffer("unjarring ");
                    stringBuffer.append(file3);
                    stringBuffer.append(" from ");
                    stringBuffer.append(nextJarEntry.getName());
                    printStream.println(stringBuffer.toString());
                }
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file3), BUFFER_SIZE);
                while (true) {
                    int i10 = jarInputStream.read(bArr, 0, BUFFER_SIZE);
                    if (i10 == -1) {
                        break;
                    } else {
                        bufferedOutputStream.write(bArr, 0, i10);
                    }
                }
                bufferedOutputStream.flush();
                bufferedOutputStream.close();
                if (nextJarEntry.getTime() != -1) {
                    file3.setLastModified(nextJarEntry.getTime());
                }
            }
        }
    }

    public void unjarDir(File file, File file2) throws IOException {
        unjar(new FileInputStream(file), file2);
    }

    private void jarDir(File file, JarOutputStream jarOutputStream, String str) throws IOException {
        String string;
        if (this.mVerbose) {
            PrintStream printStream = System.out;
            StringBuffer stringBuffer = new StringBuffer("checking ");
            stringBuffer.append(file);
            printStream.println(stringBuffer.toString());
        }
        if (file.isDirectory()) {
            String[] list = file.list();
            if (str == null) {
                string = "";
            } else {
                StringBuffer stringBufferJ = C0594m2.j(str);
                stringBufferJ.append(file.getName());
                stringBufferJ.append(SEP);
                string = stringBufferJ.toString();
            }
            if (str != null) {
                JarEntry jarEntry = new JarEntry(string);
                jarEntry.setTime(file.lastModified());
                jarOutputStream.putNextEntry(jarEntry);
                jarOutputStream.flush();
                jarOutputStream.closeEntry();
            }
            for (String str2 : list) {
                jarDir(new File(file, str2), jarOutputStream, string);
            }
            return;
        }
        if (file.getCanonicalPath().equals(this.mDestJarName)) {
            if (this.mVerbose) {
                PrintStream printStream2 = System.out;
                StringBuffer stringBuffer2 = new StringBuffer("skipping ");
                stringBuffer2.append(file.getPath());
                printStream2.println(stringBuffer2.toString());
                return;
            }
            return;
        }
        if (this.mVerbose) {
            PrintStream printStream3 = System.out;
            StringBuffer stringBuffer3 = new StringBuffer("adding ");
            stringBuffer3.append(file.getPath());
            printStream3.println(stringBuffer3.toString());
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                StringBuffer stringBuffer4 = new StringBuffer();
                stringBuffer4.append(str);
                stringBuffer4.append(file.getName());
                JarEntry jarEntry2 = new JarEntry(stringBuffer4.toString());
                jarEntry2.setTime(file.lastModified());
                jarOutputStream.putNextEntry(jarEntry2);
            } catch (IOException e) {
                throw e;
            }
        } catch (Throwable th2) {
            fileInputStream.close();
            throw th2;
        }
        while (true) {
            int i10 = fileInputStream.read(this.mBuffer);
            this.mByteCount = i10;
            if (i10 != -1) {
                jarOutputStream.write(this.mBuffer, 0, i10);
                if (this.mVerbose) {
                    PrintStream printStream4 = System.out;
                    StringBuffer stringBuffer5 = new StringBuffer();
                    stringBuffer5.append("wrote ");
                    stringBuffer5.append(this.mByteCount);
                    stringBuffer5.append(" bytes");
                    printStream4.println(stringBuffer5.toString());
                }
            } else {
                jarOutputStream.flush();
                jarOutputStream.closeEntry();
                fileInputStream.close();
                return;
            }
            fileInputStream.close();
            throw th2;
        }
    }
}

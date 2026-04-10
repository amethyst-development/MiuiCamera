package org.apache.xmlbeans.impl.jam.provider;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.StringWriter;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

/* JADX INFO: loaded from: classes7.dex */
public class ResourcePath {
    private File[] mFiles;

    private ResourcePath(File[] fileArr) {
        if (fileArr == null) {
            throw new IllegalArgumentException("null files");
        }
        this.mFiles = fileArr;
    }

    public static ResourcePath forFiles(File[] fileArr) {
        return new ResourcePath(fileArr);
    }

    public InputStream findInPath(String str) {
        for (int i10 = 0; i10 < this.mFiles.length; i10++) {
            File file = new File(this.mFiles[i10], str);
            try {
                if (file.exists()) {
                    return new FileInputStream(file);
                }
                continue;
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public String toString() {
        StringWriter stringWriter = new StringWriter();
        int i10 = 0;
        while (true) {
            File[] fileArr = this.mFiles;
            if (i10 >= fileArr.length) {
                return stringWriter.toString();
            }
            stringWriter.write(fileArr[i10].getAbsolutePath());
            stringWriter.write(File.pathSeparatorChar);
            i10++;
        }
    }

    public URI[] toUriPath() {
        URI[] uriArr = new URI[this.mFiles.length];
        int i10 = 0;
        while (true) {
            File[] fileArr = this.mFiles;
            if (i10 >= fileArr.length) {
                return uriArr;
            }
            uriArr[i10] = fileArr[i10].toURI();
            i10++;
        }
    }

    public URL[] toUrlPath() throws MalformedURLException {
        URL[] urlArr = new URL[this.mFiles.length];
        int i10 = 0;
        while (true) {
            File[] fileArr = this.mFiles;
            if (i10 >= fileArr.length) {
                return urlArr;
            }
            urlArr[i10] = fileArr[i10].toURL();
            i10++;
        }
    }
}

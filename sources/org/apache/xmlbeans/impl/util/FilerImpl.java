package org.apache.xmlbeans.impl.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.apache.xmlbeans.Filer;
import org.apache.xmlbeans.impl.common.NameUtil;
import uj.a;

/* JADX INFO: loaded from: classes7.dex */
public class FilerImpl implements Filer {
    private static final Charset CHARSET;
    private File classdir;
    private boolean incrSrcGen;
    private a repackager;
    private Set seenTypes;
    private List sourceFiles;
    private File srcdir;
    private boolean verbose;

    public static class IncrFileWriter extends StringWriter {
        private File _file;
        private a _repackager;

        public IncrFileWriter(File file, a aVar) {
            this._file = file;
            this._repackager = aVar;
        }

        @Override // java.io.StringWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            a aVar = this._repackager;
            String string = (aVar != null ? aVar.b(getBuffer()) : getBuffer()).toString();
            ArrayList arrayList = new ArrayList();
            StringReader stringReader = new StringReader(string);
            FileReader fileReader = new FileReader(this._file);
            try {
                Diff.readersAsText(stringReader, "<generated>", fileReader, this._file.getName(), arrayList);
                stringReader.close();
                fileReader.close();
                if (arrayList.size() > 0) {
                    Writer writerWriterForFile = FilerImpl.writerForFile(this._file);
                    try {
                        writerWriterForFile.write(string);
                    } finally {
                        writerWriterForFile.close();
                    }
                }
            } catch (Throwable th2) {
                stringReader.close();
                fileReader.close();
                throw th2;
            }
        }
    }

    public static class RepackagingWriter extends StringWriter {
        private File _file;
        private a _repackager;

        public RepackagingWriter(File file, a aVar) {
            this._file = file;
            this._repackager = aVar;
        }

        @Override // java.io.StringWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            super.close();
            Writer writerWriterForFile = FilerImpl.writerForFile(this._file);
            try {
                writerWriterForFile.write(this._repackager.b(getBuffer()).toString());
            } finally {
                writerWriterForFile.close();
            }
        }
    }

    static {
        Charset charsetForName;
        try {
            charsetForName = Charset.forName(System.getProperty("file.encoding"));
        } catch (Exception unused) {
            charsetForName = null;
        }
        CHARSET = charsetForName;
    }

    public FilerImpl(File file, File file2, a aVar, boolean z4, boolean z7) {
        this.classdir = file;
        this.srcdir = file2;
        this.repackager = aVar;
        this.verbose = z4;
        List list = this.sourceFiles;
        this.sourceFiles = list == null ? new ArrayList() : list;
        this.incrSrcGen = z7;
        if (z7) {
            this.seenTypes = new HashSet();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Writer writerForFile(File file) throws IOException {
        Charset charset = CHARSET;
        if (charset == null) {
            return new FileWriter(file);
        }
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        charsetEncoderNewEncoder.onUnmappableCharacter(CodingErrorAction.REPORT);
        return new OutputStreamWriter(fileOutputStream, charsetEncoderNewEncoder);
    }

    @Override // org.apache.xmlbeans.Filer
    public OutputStream createBinaryFile(String str) throws IOException {
        if (this.verbose) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer = new StringBuffer("created binary: ");
            stringBuffer.append(str);
            printStream.println(stringBuffer.toString());
        }
        File file = new File(this.classdir, str);
        file.getParentFile().mkdirs();
        return new FileOutputStream(file);
    }

    @Override // org.apache.xmlbeans.Filer
    public Writer createSourceFile(String str) throws IOException {
        if (this.incrSrcGen) {
            this.seenTypes.add(str);
        }
        if (str.indexOf(36) > 0) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(str.substring(0, str.lastIndexOf(46)));
            stringBuffer.append(".");
            stringBuffer.append(str.substring(str.indexOf(36) + 1));
            str = stringBuffer.toString();
        }
        StringBuffer stringBuffer2 = new StringBuffer();
        stringBuffer2.append(str.replace(NameUtil.PERIOD, File.separatorChar));
        stringBuffer2.append(".java");
        File file = new File(this.srcdir, stringBuffer2.toString());
        file.getParentFile().mkdirs();
        if (this.verbose) {
            PrintStream printStream = System.err;
            StringBuffer stringBuffer3 = new StringBuffer("created source: ");
            stringBuffer3.append(file.getAbsolutePath());
            printStream.println(stringBuffer3.toString());
        }
        this.sourceFiles.add(file);
        return (this.incrSrcGen && file.exists()) ? new IncrFileWriter(file, this.repackager) : this.repackager == null ? writerForFile(file) : new RepackagingWriter(file, this.repackager);
    }

    public a getRepackager() {
        return this.repackager;
    }

    public List getSourceFiles() {
        return new ArrayList(this.sourceFiles);
    }
}

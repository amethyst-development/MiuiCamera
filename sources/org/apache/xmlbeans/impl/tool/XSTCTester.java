package org.apache.xmlbeans.impl.tool;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.apache.xmlbeans.SystemProperties;
import org.apache.xmlbeans.XmlCalendar;
import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.XmlException;
import org.apache.xmlbeans.XmlOptions;
import org.apache.xmlbeans.impl.xb.ltgfmt.FileDesc;
import org.apache.xmlbeans.impl.xb.ltgfmt.TestsDocument;

/* JADX INFO: loaded from: classes7.dex */
public class XSTCTester {
    private static final Pattern leadingSpace = Pattern.compile("^\\s+", 8);

    public interface Harness {
        void runTestCase(TestCaseResult testCaseResult);
    }

    public static class TestCase {
        private String description;
        private String errorCode;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        private String f27301id;
        private File instanceFile;
        private boolean ivExpected;
        private File ltgFile;
        private String origin;
        private File resourceFile;
        private boolean rvExpected;
        private File schemaFile;
        private boolean svExpected;

        public String getDescription() {
            return this.description;
        }

        public String getErrorCode() {
            return this.errorCode;
        }

        public String getId() {
            return this.f27301id;
        }

        public File getInstanceFile() {
            return this.instanceFile;
        }

        public File getLtgFile() {
            return this.ltgFile;
        }

        public String getOrigin() {
            return this.origin;
        }

        public File getResourceFile() {
            return this.resourceFile;
        }

        public File getSchemaFile() {
            return this.schemaFile;
        }

        public boolean isIvExpected() {
            return this.ivExpected;
        }

        public boolean isRvExpected() {
            return this.rvExpected;
        }

        public boolean isSvExpected() {
            return this.svExpected;
        }
    }

    public static class TestCaseResult {
        private boolean crash;
        private boolean ivActual;
        private boolean svActual;
        private TestCase testCase;
        private Collection svMessages = new ArrayList();
        private Collection ivMessages = new ArrayList();

        public void addIvMessages(Collection collection) {
            this.ivMessages.addAll(collection);
        }

        public void addSvMessages(Collection collection) {
            this.svMessages.addAll(collection);
        }

        public Collection getIvMessages() {
            return Collections.unmodifiableCollection(this.ivMessages);
        }

        public Collection getSvMessages() {
            return Collections.unmodifiableCollection(this.svMessages);
        }

        public TestCase getTestCase() {
            return this.testCase;
        }

        public boolean isCrash() {
            return this.crash;
        }

        public boolean isIvActual() {
            return this.ivActual;
        }

        public boolean isSvActual() {
            return this.svActual;
        }

        public void setCrash(boolean z4) {
            this.crash = z4;
        }

        public void setIvActual(boolean z4) {
            this.ivActual = z4;
        }

        public void setSvActual(boolean z4) {
            this.svActual = z4;
        }

        public boolean succeeded(boolean z4) {
            boolean z7 = !this.crash && isIvActual() == this.testCase.isIvExpected() && isSvActual() == this.testCase.isSvExpected();
            if (!z4 || this.testCase.getErrorCode() == null) {
                return z7;
            }
            return z7 & (XSTCTester.errorReported(this.testCase.getErrorCode(), this.svMessages) || XSTCTester.errorReported(this.testCase.getErrorCode(), this.ivMessages));
        }
    }

    public static boolean errorReported(String str, Collection collection) {
        if (str != null && collection != null && collection.size() != 0) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (str.equals(((XmlError) it.next()).getErrorCode())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void main(String[] strArr) throws IOException {
        HashSet hashSet = new HashSet();
        hashSet.add("h");
        hashSet.add("help");
        hashSet.add("usage");
        hashSet.add("version");
        hashSet.add("showpass");
        hashSet.add("errcode");
        long jCurrentTimeMillis = System.currentTimeMillis();
        CommandLine commandLine = new CommandLine(strArr, hashSet, Collections.EMPTY_SET);
        int i10 = 0;
        if (commandLine.getOpt("h") != null || commandLine.getOpt("help") != null || commandLine.getOpt("usage") != null) {
            printUsage();
            System.exit(0);
            return;
        }
        if (commandLine.getOpt("version") != null) {
            CommandLine.printVersion();
            System.exit(0);
            return;
        }
        String[] badOpts = commandLine.getBadOpts();
        if (badOpts.length > 0) {
            for (String str : badOpts) {
                PrintStream printStream = System.out;
                StringBuffer stringBuffer = new StringBuffer("Unrecognized option: ");
                stringBuffer.append(str);
                printStream.println(stringBuffer.toString());
            }
            printUsage();
            System.exit(0);
            return;
        }
        if (commandLine.args().length == 0) {
            printUsage();
            return;
        }
        boolean z4 = commandLine.getOpt("showpass") != null;
        boolean z7 = commandLine.getOpt("errcode") != null;
        File[] files = commandLine.getFiles();
        ArrayList arrayList = new ArrayList();
        XMLBeanXSTCHarness xMLBeanXSTCHarness = new XMLBeanXSTCHarness();
        for (int i11 = 0; i11 < files.length; i11++) {
            if (files[i11].getName().indexOf("LTG") >= 0) {
                arrayList.add(files[i11]);
            }
        }
        File file = new File("out.html");
        PrintWriter printWriter = new PrintWriter(new FileWriter(file));
        printWriter.println("<html>");
        printWriter.println("<style>td {border-bottom: 1px solid black} xmp {white-space: normal; word-wrap: break-word; word-break: break-all} </style>");
        printWriter.println("<body>");
        printWriter.println("<script language='JavaScript' type='text/javascript'>");
        printWriter.println("var w;");
        printWriter.println("function openWindow(schema, instance) {");
        printWriter.println("  if (w == null) {");
        printWriter.println("    w = window.open('about:blank', 'xstc');");
        printWriter.println("  }");
        printWriter.println("  if (w.closed) {");
        printWriter.println("    w = window.open('about:blank', 'xstc');");
        printWriter.println("  }");
        printWriter.println("  w.document.open();");
        printWriter.println("  w.document.write(\"<frameset rows=*,*><frame src='\" + schema + \"'><frame src='\" + instance + \"'></frameset>\");");
        printWriter.println("  w.document.close();");
        printWriter.println("  w.focus();");
        printWriter.println("}");
        printWriter.println("</script>");
        printWriter.println("<h1>XML Schema Test Collection Results</h1>");
        StringBuffer stringBuffer2 = new StringBuffer("<p>Run on ");
        stringBuffer2.append(new XmlCalendar(new Date()));
        stringBuffer2.append("</p>");
        printWriter.println(stringBuffer2.toString());
        printWriter.println("<p>Values in schema or instance valid columns are results from compiling or validating respectively.");
        printWriter.println("Red or orange background mean the test failed.</p>");
        printWriter.println("<table style='border: 1px solid black' cellpadding=0 cellspacing=0>");
        printWriter.println("<tr><td witdh=10%>id</td><td width=70%>Description</td><td width=10%>sch v</td><td width=10%>ins v</td></tr>");
        Iterator it = arrayList.iterator();
        int i12 = 0;
        int i13 = 0;
        while (it.hasNext()) {
            File file2 = (File) it.next();
            PrintStream printStream2 = System.out;
            StringBuffer stringBuffer3 = new StringBuffer("Processing test cases in ");
            stringBuffer3.append(file2);
            printStream2.println(stringBuffer3.toString());
            ArrayList arrayList2 = new ArrayList();
            TestCase[] lTGFile = parseLTGFile(file2, arrayList2);
            ArrayList arrayList3 = new ArrayList();
            if (lTGFile != null) {
                int i14 = i10;
                while (i14 < lTGFile.length) {
                    TestCaseResult testCaseResult = new TestCaseResult();
                    Iterator it2 = it;
                    testCaseResult.testCase = lTGFile[i14];
                    xMLBeanXSTCHarness.runTestCase(testCaseResult);
                    i13++;
                    if (testCaseResult.succeeded(z7)) {
                        if (!z4) {
                        }
                        i14++;
                        it = it2;
                    } else {
                        i12++;
                    }
                    arrayList3.add(testCaseResult);
                    i14++;
                    it = it2;
                }
            }
            Iterator it3 = it;
            StringBuffer stringBuffer4 = new StringBuffer("<tr><td colspan=4 bgcolor=skyblue>");
            stringBuffer4.append(file2);
            stringBuffer4.append("</td></tr>");
            printWriter.println(stringBuffer4.toString());
            if (!arrayList2.isEmpty()) {
                printWriter.println("<tr><td>Errors within the LTG file:");
                printWriter.println("<xmp>");
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    printWriter.println(it4.next());
                }
                printWriter.println("</xmp>");
                printWriter.println("</td></tr>");
            } else if (arrayList3.size() == 0) {
                printWriter.println("<tr><td colspan=4 bgcolor=green>Nothing to report</td></tr>");
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                summarizeResultAsHTMLTableRows((TestCaseResult) it5.next(), printWriter, z7);
            }
            it = it3;
            i10 = 0;
        }
        StringBuffer stringBuffer5 = new StringBuffer("<tr><td colspan=4>Summary: ");
        stringBuffer5.append(i12);
        stringBuffer5.append(" failures out of ");
        stringBuffer5.append(i13);
        stringBuffer5.append(" cases run.</td></tr>");
        printWriter.println(stringBuffer5.toString());
        printWriter.println("</table>");
        printWriter.close();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        PrintStream printStream3 = System.out;
        StringBuffer stringBuffer6 = new StringBuffer("Time run tests: ");
        stringBuffer6.append((jCurrentTimeMillis2 - jCurrentTimeMillis) / 1000.0d);
        stringBuffer6.append(" seconds");
        printStream3.println(stringBuffer6.toString());
        StringBuffer stringBuffer7 = new StringBuffer("Results output to ");
        stringBuffer7.append(file);
        printStream3.println(stringBuffer7.toString());
        if (SystemProperties.getProperty("os.name").toLowerCase().indexOf("windows") < 0) {
            Runtime runtime = Runtime.getRuntime();
            StringBuffer stringBuffer8 = new StringBuffer("mozilla file://");
            stringBuffer8.append(file.getAbsolutePath());
            runtime.exec(stringBuffer8.toString());
            return;
        }
        Runtime runtime2 = Runtime.getRuntime();
        StringBuffer stringBuffer9 = new StringBuffer("cmd /c start iexplore \"");
        stringBuffer9.append(file.getAbsolutePath());
        stringBuffer9.append("\"");
        runtime2.exec(stringBuffer9.toString());
    }

    public static String makeHTMLDescription(TestCase testCase) {
        StringBuffer stringBuffer = new StringBuffer("<a class=noline href='javascript:openWindow(\"");
        if (testCase.getSchemaFile() == null) {
            stringBuffer.append("about:No schema");
        } else {
            stringBuffer.append(testCase.getSchemaFile().getAbsolutePath().replaceAll("\\\\", "\\\\\\\\"));
        }
        stringBuffer.append("\", \"");
        if (testCase.getInstanceFile() == null) {
            stringBuffer.append("about:No instance");
        } else {
            stringBuffer.append(testCase.getInstanceFile().getAbsolutePath().replaceAll("\\\\", "\\\\\\\\"));
        }
        stringBuffer.append("\")'><xmp>");
        stringBuffer.append(leadingSpace.matcher(testCase.getDescription()).replaceAll(""));
        stringBuffer.append("</xmp></a>");
        return stringBuffer.toString();
    }

    public static String makeHTMLLink(File file, boolean z4) {
        if (file == null) {
            return "&nbsp;";
        }
        URI uri = file.getAbsoluteFile().toURI();
        StringBuffer stringBuffer = new StringBuffer("<a href=\"");
        stringBuffer.append(uri);
        stringBuffer.append("\" target=_blank>");
        stringBuffer.append(Boolean.toString(z4));
        stringBuffer.append("</a>");
        return stringBuffer.toString();
    }

    public static TestCase[] parseLTGFile(File file, Collection collection) {
        ArrayList arrayList = new ArrayList();
        try {
            XmlOptions xmlOptions = new XmlOptions();
            xmlOptions.setLoadSubstituteNamespaces(Collections.singletonMap("", "http://www.bea.com/2003/05/xmlbean/ltgfmt"));
            xmlOptions.setErrorListener(arrayList);
            xmlOptions.setLoadLineNumbers();
            TestsDocument testsDocument = TestsDocument.Factory.parse(file, xmlOptions);
            if (!testsDocument.validate(xmlOptions)) {
                StringBuffer stringBuffer = new StringBuffer("Document ");
                stringBuffer.append(file);
                stringBuffer.append(" not valid.");
                throw new Exception(stringBuffer.toString());
            }
            org.apache.xmlbeans.impl.xb.ltgfmt.TestCase[] testArray = testsDocument.getTests().getTestArray();
            ArrayList arrayList2 = new ArrayList();
            for (int i10 = 0; i10 < testArray.length; i10++) {
                TestCase testCase = new TestCase();
                testCase.ltgFile = file;
                testCase.f27301id = testArray[i10].getId();
                testCase.origin = testArray[i10].getOrigin();
                testCase.description = testArray[i10].getDescription();
                FileDesc[] fileArray = testArray[i10].getFiles().getFileArray();
                testArray[i10].getOrigin();
                for (int i11 = 0; i11 < fileArray.length; i11++) {
                    String folder = fileArray[i11].getFolder();
                    String fileName = fileArray[i11].getFileName();
                    File parentFile = file.getParentFile();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    stringBuffer2.append(folder);
                    stringBuffer2.append("/");
                    stringBuffer2.append(fileName);
                    File file2 = new File(parentFile, stringBuffer2.toString());
                    if (file2.exists() && file2.isFile() && file2.canRead()) {
                        int iIntValue = fileArray[i11].getRole().intValue();
                        if (iIntValue == 1) {
                            if (testCase.schemaFile != null) {
                                collection.add(XmlError.forObject("More than one schema file speicifed - ignoring all but last", fileArray[i11]).toString());
                            }
                            testCase.schemaFile = file2;
                            testCase.svExpected = fileArray[i11].getValidity();
                        } else if (iIntValue == 2) {
                            if (testCase.instanceFile != null) {
                                collection.add(XmlError.forObject("More than one instance file speicifed - ignoring all but last", fileArray[i11]).toString());
                            }
                            testCase.instanceFile = file2;
                            testCase.ivExpected = fileArray[i11].getValidity();
                        } else {
                            if (iIntValue != 3) {
                                throw new XmlException(XmlError.forObject("Unexpected file role", fileArray[i11]));
                            }
                            if (testCase.resourceFile != null) {
                                collection.add(XmlError.forObject("More than one resource file speicifed - ignoring all but last", fileArray[i11]).toString());
                            }
                            testCase.resourceFile = file2;
                            testCase.rvExpected = fileArray[i11].getValidity();
                        }
                        if (fileArray[i11].getCode() != null) {
                            testCase.errorCode = fileArray[i11].getCode().getID();
                        }
                    } else {
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append("Can't read file ");
                        stringBuffer3.append(file2);
                        collection.add(XmlError.forObject(stringBuffer3.toString(), fileArray[i11]).toString());
                    }
                }
                arrayList2.add(testCase);
            }
            return (TestCase[]) arrayList2.toArray(new TestCase[arrayList2.size()]);
        } catch (Exception e) {
            if (arrayList.isEmpty()) {
                collection.add(e.getMessage());
                return null;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                collection.add(it.next().toString());
            }
            return null;
        }
    }

    public static void printUsage() {
        System.out.println("Usage: xstc [-showpass] [-errcode] foo_LTGfmt.xml ...");
    }

    public static void summarizeResultAsHTMLTableRows(TestCaseResult testCaseResult, PrintWriter printWriter, boolean z4) {
        String string;
        TestCase testCase = testCaseResult.getTestCase();
        boolean z7 = true;
        int i10 = (!z4 || testCase.getErrorCode() == null) ? 0 : 1;
        int i11 = (testCaseResult.getIvMessages().isEmpty() && testCaseResult.getSvMessages().isEmpty()) ? 0 : 1;
        boolean z10 = testCase.getSchemaFile() == null || testCase.isSvExpected() == testCaseResult.isSvActual();
        boolean z11 = testCase.getInstanceFile() == null || testCase.isIvExpected() == testCaseResult.isIvActual();
        if (i10 != 0) {
            z7 = errorReported(testCase.getErrorCode(), testCaseResult.svMessages) || errorReported(testCase.getErrorCode(), testCaseResult.ivMessages);
        }
        printWriter.println(testCaseResult.isCrash() ? "<tr bgcolor=black color=white>" : "<tr>");
        StringBuffer stringBuffer = new StringBuffer("<td rowspan=");
        stringBuffer.append(i10 + 1 + i11);
        stringBuffer.append(" valign=top>");
        stringBuffer.append(testCase.getId());
        stringBuffer.append("</td>");
        printWriter.println(stringBuffer.toString());
        StringBuffer stringBuffer2 = new StringBuffer("<td valign=top>");
        stringBuffer2.append(makeHTMLDescription(testCase));
        stringBuffer2.append("</td>");
        printWriter.println(stringBuffer2.toString());
        if (testCase.getResourceFile() == null) {
            string = makeHTMLLink(testCase.getSchemaFile(), testCaseResult.isSvActual());
        } else {
            StringBuffer stringBuffer3 = new StringBuffer();
            stringBuffer3.append(makeHTMLLink(testCase.getSchemaFile(), testCaseResult.isSvActual()));
            stringBuffer3.append("<br>");
            stringBuffer3.append(makeHTMLLink(testCase.getResourceFile(), testCaseResult.isSvActual()));
            string = stringBuffer3.toString();
        }
        StringBuffer stringBuffer4 = new StringBuffer();
        stringBuffer4.append(z10 ? "<td valign=top>" : testCaseResult.isSvActual() ? "<td bgcolor=orange valign=top>" : "<td bgcolor=red valign=top>");
        stringBuffer4.append(string);
        stringBuffer4.append("</td>");
        printWriter.println(stringBuffer4.toString());
        StringBuffer stringBuffer5 = new StringBuffer();
        stringBuffer5.append(z11 ? "<td valign=top>" : testCaseResult.isIvActual() ? "<td bgcolor=orange valign=top>" : "<td bgcolor=red valign=top>");
        stringBuffer5.append(makeHTMLLink(testCase.getInstanceFile(), testCaseResult.isIvActual()));
        stringBuffer5.append("</td>");
        printWriter.println(stringBuffer5.toString());
        printWriter.println("</tr>");
        if (i10 != 0) {
            printWriter.println("<tr>");
            StringBuffer stringBuffer6 = new StringBuffer();
            stringBuffer6.append(z7 ? "<td colspan=4 valid=top>" : "<td colspan=4 bgcolor=orange valign=top>");
            stringBuffer6.append("expected error: ");
            stringBuffer6.append(testCase.getErrorCode());
            stringBuffer6.append("</td>");
            printWriter.println(stringBuffer6.toString());
            printWriter.println("</tr>");
        }
        if (i11 != 0) {
            if (testCaseResult.succeeded(z4)) {
                printWriter.println("<tr><td colspan=4><xmp>");
            } else {
                printWriter.println("<tr><td colspan=4 bgcolor=yellow><xmp>");
            }
            Iterator it = testCaseResult.getSvMessages().iterator();
            while (it.hasNext()) {
                printWriter.println(it.next());
            }
            Iterator it2 = testCaseResult.getIvMessages().iterator();
            while (it2.hasNext()) {
                printWriter.println(it2.next());
            }
            printWriter.println("</xmp></tr></td>");
        }
    }
}

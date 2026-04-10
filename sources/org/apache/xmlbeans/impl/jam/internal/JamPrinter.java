package org.apache.xmlbeans.impl.jam.internal;

import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.xmlbeans.impl.jam.JAnnotation;
import org.apache.xmlbeans.impl.jam.JClass;
import org.apache.xmlbeans.impl.jam.JConstructor;
import org.apache.xmlbeans.impl.jam.JElement;
import org.apache.xmlbeans.impl.jam.JMethod;
import org.apache.xmlbeans.impl.jam.JamClassIterator;

/* JADX INFO: loaded from: classes7.dex */
public class JamPrinter {
    private static final String INDENT = "  ";

    private JamPrinter() {
    }

    private static JElement[] getChildrenFor(JElement jElement) {
        ArrayList arrayList = new ArrayList();
        if (jElement instanceof JClass) {
            JClass jClass = (JClass) jElement;
            arrayList.addAll(Arrays.asList(jClass.getDeclaredFields()));
            arrayList.addAll(Arrays.asList(jClass.getDeclaredMethods()));
            arrayList.addAll(Arrays.asList(jClass.getConstructors()));
            arrayList.addAll(Arrays.asList(jClass.getClasses()));
        } else if (jElement instanceof JConstructor) {
            arrayList.addAll(Arrays.asList(((JConstructor) jElement).getParameters()));
        } else if (jElement instanceof JMethod) {
            arrayList.addAll(Arrays.asList(((JMethod) jElement).getParameters()));
        }
        JElement[] jElementArr = new JElement[arrayList.size()];
        arrayList.toArray(jElementArr);
        return jElementArr;
    }

    private String getTypeKey(Object obj) {
        int i10;
        if (obj == null) {
            return "[?UNKNOWN!]";
        }
        String name = obj.getClass().getName();
        int iLastIndexOf = name.lastIndexOf(".");
        return (iLastIndexOf == -1 || (i10 = iLastIndexOf + 1) >= name.length()) ? name : name.substring(i10);
    }

    private void indent(int i10, PrintWriter printWriter) {
        for (int i11 = 0; i11 < i10; i11++) {
            printWriter.print(INDENT);
        }
    }

    public static JamPrinter newInstance() {
        return new JamPrinter();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void print(JElement jElement, PrintWriter printWriter) {
        print(jElement, 0, printWriter);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public void print(JamClassIterator jamClassIterator, PrintWriter printWriter) {
        while (jamClassIterator.hasNext()) {
            JClass jClassNextClass = jamClassIterator.nextClass();
            printWriter.println("------------------------------");
            printWriter.println(jClassNextClass.getQualifiedName());
            printWriter.println("------------------------------");
            print(jClassNextClass, printWriter);
            printWriter.println();
        }
    }

    private void print(JElement jElement, int i10, PrintWriter printWriter) {
        indent(i10, printWriter);
        printWriter.print("[");
        printWriter.print(getTypeKey(jElement));
        printWriter.print("] ");
        if (jElement instanceof JMethod) {
            printWriter.print(((JMethod) jElement).getReturnType().getFieldDescriptor());
            printWriter.print(" ");
            printWriter.println(jElement.getSimpleName());
            return;
        }
        printWriter.println(jElement.getSimpleName());
    }

    private void print(JAnnotation[] jAnnotationArr, int i10, PrintWriter printWriter) {
        for (int i11 = 0; i11 < jAnnotationArr.length; i11++) {
            indent(i10, printWriter);
            printWriter.print("<");
            printWriter.print(getTypeKey(jAnnotationArr[i11]));
            printWriter.print("> ");
            printWriter.print(jAnnotationArr[i11].getSimpleName());
        }
    }
}

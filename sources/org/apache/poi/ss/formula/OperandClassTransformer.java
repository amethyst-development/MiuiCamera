package org.apache.poi.ss.formula;

import A.C0542c0;
import K2.j;
import org.apache.poi.ss.formula.ptg.AbstractFunctionPtg;
import org.apache.poi.ss.formula.ptg.AttrPtg;
import org.apache.poi.ss.formula.ptg.ControlPtg;
import org.apache.poi.ss.formula.ptg.FuncVarPtg;
import org.apache.poi.ss.formula.ptg.MemAreaPtg;
import org.apache.poi.ss.formula.ptg.MemFuncPtg;
import org.apache.poi.ss.formula.ptg.Ptg;
import org.apache.poi.ss.formula.ptg.RangePtg;
import org.apache.poi.ss.formula.ptg.UnionPtg;
import org.apache.poi.ss.formula.ptg.ValueOperatorPtg;

/* JADX INFO: loaded from: classes7.dex */
final class OperandClassTransformer {
    private final int _formulaType;

    public OperandClassTransformer(int i10) {
        this._formulaType = i10;
    }

    private static boolean isSimpleValueFunction(Ptg ptg) {
        if (!(ptg instanceof AbstractFunctionPtg)) {
            return false;
        }
        AbstractFunctionPtg abstractFunctionPtg = (AbstractFunctionPtg) ptg;
        if (abstractFunctionPtg.getDefaultOperandClass() != 32) {
            return false;
        }
        for (int numberOfOperands = abstractFunctionPtg.getNumberOfOperands() - 1; numberOfOperands >= 0; numberOfOperands--) {
            if (abstractFunctionPtg.getParameterClass(numberOfOperands) != 32) {
                return false;
            }
        }
        return true;
    }

    private static boolean isSingleArgSum(Ptg ptg) {
        if (ptg instanceof AttrPtg) {
            return ((AttrPtg) ptg).isSum();
        }
        return false;
    }

    private void setSimpleValueFuncClass(AbstractFunctionPtg abstractFunctionPtg, byte b, boolean z4) {
        if (z4 || b == 64) {
            abstractFunctionPtg.setClass((byte) 64);
        } else {
            abstractFunctionPtg.setClass((byte) 32);
        }
    }

    private byte transformClass(byte b, byte b4, boolean z4) {
        if (b4 == 0) {
            if (z4) {
                return (byte) 0;
            }
            return b;
        }
        if (b4 != 32) {
            if (b4 != 64) {
                throw new IllegalStateException(j.g(b4, "Unexpected operand class (", ")"));
            }
        } else if (!z4) {
            return (byte) 32;
        }
        return (byte) 64;
    }

    private void transformFunctionNode(AbstractFunctionPtg abstractFunctionPtg, ParseNode[] parseNodeArr, byte b, boolean z4) {
        byte defaultOperandClass = abstractFunctionPtg.getDefaultOperandClass();
        boolean z7 = true;
        if (z4) {
            if (defaultOperandClass != 0) {
                if (defaultOperandClass == 32) {
                    abstractFunctionPtg.setClass((byte) 64);
                } else {
                    if (defaultOperandClass != 64) {
                        throw new IllegalStateException(j.g(defaultOperandClass, "Unexpected operand class (", ")"));
                    }
                    abstractFunctionPtg.setClass((byte) 64);
                }
            } else if (b == 0) {
                abstractFunctionPtg.setClass((byte) 0);
            } else {
                abstractFunctionPtg.setClass((byte) 64);
            }
            z7 = false;
        } else {
            if (defaultOperandClass == b) {
                abstractFunctionPtg.setClass(defaultOperandClass);
            } else if (b != 0) {
                if (b == 32) {
                    abstractFunctionPtg.setClass((byte) 32);
                } else {
                    if (b != 64) {
                        throw new IllegalStateException(j.g(b, "Unexpected operand class (", ")"));
                    }
                    if (defaultOperandClass == 0) {
                        abstractFunctionPtg.setClass((byte) 0);
                    } else {
                        if (defaultOperandClass != 32) {
                            throw new IllegalStateException(j.g(defaultOperandClass, "Unexpected operand class (", ")"));
                        }
                        abstractFunctionPtg.setClass((byte) 64);
                    }
                    if (defaultOperandClass != 32) {
                    }
                }
            } else if (defaultOperandClass == 32) {
                abstractFunctionPtg.setClass((byte) 32);
            } else {
                if (defaultOperandClass != 64) {
                    throw new IllegalStateException(j.g(defaultOperandClass, "Unexpected operand class (", ")"));
                }
                abstractFunctionPtg.setClass((byte) 64);
            }
            z7 = false;
        }
        for (int i10 = 0; i10 < parseNodeArr.length; i10++) {
            transformNode(parseNodeArr[i10], abstractFunctionPtg.getParameterClass(i10), z7);
        }
    }

    private void transformNode(ParseNode parseNode, byte b, boolean z4) {
        Ptg token = parseNode.getToken();
        ParseNode[] children = parseNode.getChildren();
        int i10 = 0;
        if (isSimpleValueFunction(token)) {
            boolean z7 = b == 64;
            while (i10 < children.length) {
                transformNode(children[i10], b, z7);
                i10++;
            }
            setSimpleValueFuncClass((AbstractFunctionPtg) token, b, z4);
            return;
        }
        if (isSingleArgSum(token)) {
            token = FuncVarPtg.SUM;
        }
        if ((token instanceof ValueOperatorPtg) || (token instanceof ControlPtg) || (token instanceof MemFuncPtg) || (token instanceof MemAreaPtg) || (token instanceof UnionPtg)) {
            if (b == 0) {
                b = 32;
            }
            while (i10 < children.length) {
                transformNode(children[i10], b, z4);
                i10++;
            }
            return;
        }
        if (token instanceof AbstractFunctionPtg) {
            transformFunctionNode((AbstractFunctionPtg) token, children, b, z4);
            return;
        }
        if (children.length > 0) {
            if (token != RangePtg.instance) {
                throw new IllegalStateException("Node should not have any children");
            }
        } else {
            if (token.isBaseToken()) {
                return;
            }
            token.setClass(transformClass(token.getPtgClass(), b, z4));
        }
    }

    public void transformFormula(ParseNode parseNode) {
        byte b;
        int i10 = this._formulaType;
        if (i10 == 0) {
            b = 32;
        } else if (i10 == 2) {
            b = 64;
        } else {
            if (i10 != 4 && i10 != 5) {
                throw new RuntimeException(C0542c0.k(new StringBuilder("Incomplete code - formula type ("), ") not supported yet", this._formulaType));
            }
            b = 0;
        }
        transformNode(parseNode, b, false);
    }
}

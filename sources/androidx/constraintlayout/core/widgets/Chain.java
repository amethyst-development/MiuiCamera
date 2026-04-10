package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class Chain {
    private static final boolean DEBUG = false;
    public static final boolean USE_CHAIN_OPTIMIZATION = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, ArrayList<ConstraintWidget> arrayList, int i10) {
        int i11;
        ChainHead[] chainHeadArr;
        int i12;
        if (i10 == 0) {
            i11 = constraintWidgetContainer.mHorizontalChainsSize;
            chainHeadArr = constraintWidgetContainer.mHorizontalChainsArray;
            i12 = 0;
        } else {
            i11 = constraintWidgetContainer.mVerticalChainsSize;
            chainHeadArr = constraintWidgetContainer.mVerticalChainsArray;
            i12 = 2;
        }
        for (int i13 = 0; i13 < i11; i13++) {
            ChainHead chainHead = chainHeadArr[i13];
            chainHead.define();
            if (arrayList == null || arrayList.contains(chainHead.mFirst)) {
                applyChainConstraints(constraintWidgetContainer, linearSystem, i10, i12, chainHead);
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:304:0x0505 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:316:0x0126 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[PHI: r8 r16
      0x0033: PHI (r8v39 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0033: PHI (r16v6 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[PHI: r8 r16
      0x0035: PHI (r8v3 boolean) = (r8v1 boolean), (r8v41 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]
      0x0035: PHI (r16v3 boolean) = (r16v1 boolean), (r16v8 boolean) binds: [B:26:0x004b, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:202:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x03a9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016a  */
    /* JADX WARN: Type inference failed for: r38v0, types: [androidx.constraintlayout.core.LinearSystem] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31, types: [androidx.constraintlayout.core.SolverVariable] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void applyChainConstraints(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, int i10, int i11, ChainHead chainHead) {
        boolean z4;
        boolean z7;
        boolean z10;
        ConstraintWidget constraintWidget;
        int i12;
        ConstraintWidget constraintWidget2;
        ConstraintAnchor constraintAnchor;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        ConstraintWidget constraintWidget3;
        ConstraintAnchor constraintAnchor2;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariable3;
        ConstraintWidget constraintWidget5;
        ConstraintWidget constraintWidget6;
        float f10;
        int size;
        ArrayList<ConstraintWidget> arrayList;
        int i13;
        boolean z11;
        boolean z12;
        ConstraintWidget constraintWidget7;
        ConstraintWidget constraintWidget8;
        int i14;
        int i15 = i10;
        ConstraintWidget constraintWidget9 = chainHead.mFirst;
        ConstraintWidget constraintWidget10 = chainHead.mLast;
        ConstraintWidget constraintWidget11 = chainHead.mFirstVisibleWidget;
        ConstraintWidget constraintWidget12 = chainHead.mLastVisibleWidget;
        ConstraintWidget constraintWidget13 = chainHead.mHead;
        float f11 = chainHead.mTotalWeight;
        boolean z13 = constraintWidgetContainer.mListDimensionBehaviors[i15] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (i15 == 0) {
            int i16 = constraintWidget13.mHorizontalChainStyle;
            z4 = i16 == 0;
            z7 = i16 == 1;
            z10 = i16 == 2;
        } else {
            int i17 = constraintWidget13.mVerticalChainStyle;
            z4 = i17 == 0;
            z7 = i17 == 1;
            if (i17 == 2) {
            }
        }
        boolean z14 = z7;
        boolean z15 = false;
        boolean z16 = z4;
        ?? r82 = constraintWidget9;
        while (true) {
            if (z15) {
                break;
            }
            ConstraintAnchor constraintAnchor3 = r82.mListAnchors[i11];
            int i18 = z10 ? 1 : 4;
            int margin = constraintAnchor3.getMargin();
            ConstraintWidget.DimensionBehaviour dimensionBehaviour = r82.mListDimensionBehaviors[i15];
            float f12 = f11;
            ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
            if (dimensionBehaviour == dimensionBehaviour2 && r82.mResolvedMatchConstraintDefault[i15] == 0) {
                z11 = z15;
                z12 = true;
            } else {
                z11 = z15;
                z12 = false;
            }
            ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
            if (constraintAnchor4 != null && r82 != constraintWidget9) {
                margin = constraintAnchor4.getMargin() + margin;
            }
            int i19 = margin;
            if (!z10 || r82 == constraintWidget9 || r82 == constraintWidget11) {
                constraintWidget7 = constraintWidget13;
            } else {
                constraintWidget7 = constraintWidget13;
                i18 = 8;
            }
            ConstraintAnchor constraintAnchor5 = constraintAnchor3.mTarget;
            if (constraintAnchor5 != null) {
                if (r82 == constraintWidget11) {
                    constraintWidget8 = constraintWidget9;
                    linearSystem.addGreaterThan(constraintAnchor3.mSolverVariable, constraintAnchor5.mSolverVariable, i19, 6);
                } else {
                    constraintWidget8 = constraintWidget9;
                    linearSystem.addGreaterThan(constraintAnchor3.mSolverVariable, constraintAnchor5.mSolverVariable, i19, 8);
                }
                if (z12 && !z10) {
                    i18 = 5;
                }
                linearSystem.addEquality(constraintAnchor3.mSolverVariable, constraintAnchor3.mTarget.mSolverVariable, i19, (r82 == constraintWidget11 && z10 && r82.isInBarrier(i15)) ? 5 : i18);
            } else {
                constraintWidget8 = constraintWidget9;
            }
            if (z13) {
                if (r82.getVisibility() == 8 || r82.mListDimensionBehaviors[i15] != dimensionBehaviour2) {
                    i14 = 0;
                } else {
                    ConstraintAnchor[] constraintAnchorArr = r82.mListAnchors;
                    i14 = 0;
                    linearSystem.addGreaterThan(constraintAnchorArr[i11 + 1].mSolverVariable, constraintAnchorArr[i11].mSolverVariable, 0, 5);
                }
                linearSystem.addGreaterThan(r82.mListAnchors[i11].mSolverVariable, constraintWidgetContainer.mListAnchors[i11].mSolverVariable, i14, 8);
            }
            ConstraintAnchor constraintAnchor6 = r82.mListAnchors[i11 + 1].mTarget;
            if (constraintAnchor6 != null) {
                ConstraintWidget constraintWidget14 = constraintAnchor6.mOwner;
                ConstraintAnchor constraintAnchor7 = constraintWidget14.mListAnchors[i11].mTarget;
                if (constraintAnchor7 != null && constraintAnchor7.mOwner == r82) {
                    obj = constraintWidget14;
                }
            }
            if (obj != null) {
                r82 = obj;
                z15 = z11;
            } else {
                z15 = true;
            }
            constraintWidget13 = constraintWidget7;
            f11 = f12;
            constraintWidget9 = constraintWidget8;
            r82 = r82;
        }
        ConstraintWidget constraintWidget15 = constraintWidget13;
        float f13 = f11;
        ConstraintWidget constraintWidget16 = constraintWidget9;
        if (constraintWidget12 != null) {
            int i20 = i11 + 1;
            if (constraintWidget10.mListAnchors[i20].mTarget != null) {
                ConstraintAnchor constraintAnchor8 = constraintWidget12.mListAnchors[i20];
                if (constraintWidget12.mListDimensionBehaviors[i15] == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget12.mResolvedMatchConstraintDefault[i15] == 0 && !z10) {
                    ConstraintAnchor constraintAnchor9 = constraintAnchor8.mTarget;
                    if (constraintAnchor9.mOwner == constraintWidgetContainer) {
                        linearSystem.addEquality(constraintAnchor8.mSolverVariable, constraintAnchor9.mSolverVariable, -constraintAnchor8.getMargin(), 5);
                    }
                    linearSystem.addLowerThan(constraintAnchor8.mSolverVariable, constraintWidget10.mListAnchors[i20].mTarget.mSolverVariable, -constraintAnchor8.getMargin(), 6);
                } else {
                    if (z10) {
                        ConstraintAnchor constraintAnchor10 = constraintAnchor8.mTarget;
                        if (constraintAnchor10.mOwner == constraintWidgetContainer) {
                            linearSystem.addEquality(constraintAnchor8.mSolverVariable, constraintAnchor10.mSolverVariable, -constraintAnchor8.getMargin(), 4);
                        }
                    }
                    linearSystem.addLowerThan(constraintAnchor8.mSolverVariable, constraintWidget10.mListAnchors[i20].mTarget.mSolverVariable, -constraintAnchor8.getMargin(), 6);
                }
            }
        }
        if (z13) {
            int i21 = i11 + 1;
            SolverVariable solverVariable4 = constraintWidgetContainer.mListAnchors[i21].mSolverVariable;
            ConstraintAnchor constraintAnchor11 = constraintWidget10.mListAnchors[i21];
            linearSystem.addGreaterThan(solverVariable4, constraintAnchor11.mSolverVariable, constraintAnchor11.getMargin(), 8);
        }
        ArrayList<ConstraintWidget> arrayList2 = chainHead.mWeightedMatchConstraintsWidgets;
        if (arrayList2 != null && (size = arrayList2.size()) > 1) {
            float f14 = (!chainHead.mHasUndefinedWeights || chainHead.mHasComplexMatchWeights) ? f13 : chainHead.mWidgetsMatchCount;
            float f15 = 0.0f;
            float f16 = 0.0f;
            ConstraintWidget constraintWidget17 = null;
            int i22 = 0;
            while (i22 < size) {
                ConstraintWidget constraintWidget18 = arrayList2.get(i22);
                float f17 = constraintWidget18.mWeight[i15];
                if (f17 < f15) {
                    if (chainHead.mHasComplexMatchWeights) {
                        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget18.mListAnchors;
                        linearSystem.addEquality(constraintAnchorArr2[i11 + 1].mSolverVariable, constraintAnchorArr2[i11].mSolverVariable, 0, 4);
                        arrayList = arrayList2;
                        i13 = size;
                        i22++;
                        size = i13;
                        arrayList2 = arrayList;
                        f15 = 0.0f;
                    } else {
                        f17 = 1.0f;
                    }
                }
                if (f17 == 0.0f) {
                    ConstraintAnchor[] constraintAnchorArr3 = constraintWidget18.mListAnchors;
                    linearSystem.addEquality(constraintAnchorArr3[i11 + 1].mSolverVariable, constraintAnchorArr3[i11].mSolverVariable, 0, 8);
                    arrayList = arrayList2;
                    i13 = size;
                    i22++;
                    size = i13;
                    arrayList2 = arrayList;
                    f15 = 0.0f;
                } else {
                    if (constraintWidget17 != null) {
                        ConstraintAnchor[] constraintAnchorArr4 = constraintWidget17.mListAnchors;
                        SolverVariable solverVariable5 = constraintAnchorArr4[i11].mSolverVariable;
                        int i23 = i11 + 1;
                        SolverVariable solverVariable6 = constraintAnchorArr4[i23].mSolverVariable;
                        ConstraintAnchor[] constraintAnchorArr5 = constraintWidget18.mListAnchors;
                        arrayList = arrayList2;
                        SolverVariable solverVariable7 = constraintAnchorArr5[i11].mSolverVariable;
                        SolverVariable solverVariable8 = constraintAnchorArr5[i23].mSolverVariable;
                        i13 = size;
                        ArrayRow arrayRowCreateRow = linearSystem.createRow();
                        arrayRowCreateRow.createRowEqualMatchDimensions(f16, f14, f17, solverVariable5, solverVariable6, solverVariable7, solverVariable8);
                        linearSystem.addConstraint(arrayRowCreateRow);
                    } else {
                        arrayList = arrayList2;
                        i13 = size;
                    }
                    constraintWidget17 = constraintWidget18;
                    f16 = f17;
                    i22++;
                    size = i13;
                    arrayList2 = arrayList;
                    f15 = 0.0f;
                }
            }
        }
        if (constraintWidget11 != null && (constraintWidget11 == constraintWidget12 || z10)) {
            ConstraintAnchor constraintAnchor12 = constraintWidget16.mListAnchors[i11];
            int i24 = i11 + 1;
            ConstraintAnchor constraintAnchor13 = constraintWidget10.mListAnchors[i24];
            ConstraintAnchor constraintAnchor14 = constraintAnchor12.mTarget;
            SolverVariable solverVariable9 = constraintAnchor14 != null ? constraintAnchor14.mSolverVariable : null;
            ConstraintAnchor constraintAnchor15 = constraintAnchor13.mTarget;
            SolverVariable solverVariable10 = constraintAnchor15 != null ? constraintAnchor15.mSolverVariable : null;
            ConstraintAnchor constraintAnchor16 = constraintWidget11.mListAnchors[i11];
            if (constraintWidget12 != null) {
                constraintAnchor13 = constraintWidget12.mListAnchors[i24];
            }
            if (solverVariable9 != null && solverVariable10 != null) {
                if (i15 == 0) {
                    f10 = constraintWidget15.mHorizontalBiasPercent;
                } else {
                    f10 = constraintWidget15.mVerticalBiasPercent;
                }
                linearSystem.addCentering(constraintAnchor16.mSolverVariable, solverVariable9, constraintAnchor16.getMargin(), f10, solverVariable10, constraintAnchor13.mSolverVariable, constraintAnchor13.getMargin(), 7);
            }
        } else if (!z16 || constraintWidget11 == null) {
            int i25 = 8;
            if (z14 && constraintWidget11 != null) {
                int i26 = chainHead.mWidgetsMatchCount;
                boolean z17 = i26 > 0 && chainHead.mWidgetsCount == i26;
                ConstraintWidget constraintWidget19 = constraintWidget11;
                ConstraintWidget constraintWidget20 = constraintWidget19;
                while (constraintWidget20 != null) {
                    ConstraintWidget constraintWidget21 = constraintWidget20.mNextChainWidget[i15];
                    while (constraintWidget21 != null && constraintWidget21.getVisibility() == i25) {
                        constraintWidget21 = constraintWidget21.mNextChainWidget[i15];
                    }
                    if (constraintWidget20 == constraintWidget11 || constraintWidget20 == constraintWidget12 || constraintWidget21 == null) {
                        constraintWidget = constraintWidget19;
                        i12 = i25;
                    } else {
                        ConstraintWidget constraintWidget22 = constraintWidget21 == constraintWidget12 ? null : constraintWidget21;
                        ConstraintAnchor constraintAnchor17 = constraintWidget20.mListAnchors[i11];
                        SolverVariable solverVariable11 = constraintAnchor17.mSolverVariable;
                        ConstraintAnchor constraintAnchor18 = constraintAnchor17.mTarget;
                        if (constraintAnchor18 != null) {
                            SolverVariable solverVariable12 = constraintAnchor18.mSolverVariable;
                        }
                        int i27 = i11 + 1;
                        SolverVariable solverVariable13 = constraintWidget19.mListAnchors[i27].mSolverVariable;
                        int margin2 = constraintAnchor17.getMargin();
                        int margin3 = constraintWidget20.mListAnchors[i27].getMargin();
                        if (constraintWidget22 != null) {
                            constraintAnchor = constraintWidget22.mListAnchors[i11];
                            SolverVariable solverVariable14 = constraintAnchor.mSolverVariable;
                            constraintWidget2 = constraintWidget22;
                            ConstraintAnchor constraintAnchor19 = constraintAnchor.mTarget;
                            solverVariable2 = constraintAnchor19 != null ? constraintAnchor19.mSolverVariable : null;
                            solverVariable = solverVariable14;
                        } else {
                            constraintWidget2 = constraintWidget22;
                            constraintAnchor = constraintWidget12.mListAnchors[i11];
                            solverVariable = constraintAnchor != null ? constraintAnchor.mSolverVariable : null;
                            solverVariable2 = constraintWidget20.mListAnchors[i27].mSolverVariable;
                        }
                        int margin4 = constraintAnchor != null ? constraintAnchor.getMargin() + margin3 : margin3;
                        int margin5 = constraintWidget19.mListAnchors[i27].getMargin() + margin2;
                        int i28 = z17 ? 8 : 4;
                        if (solverVariable11 == null || solverVariable13 == null || solverVariable == null || solverVariable2 == null) {
                            constraintWidget3 = constraintWidget2;
                            constraintWidget = constraintWidget19;
                            i12 = 8;
                        } else {
                            constraintWidget3 = constraintWidget2;
                            constraintWidget = constraintWidget19;
                            i12 = 8;
                            linearSystem.addCentering(solverVariable11, solverVariable13, margin5, 0.5f, solverVariable, solverVariable2, margin4, i28);
                        }
                        constraintWidget21 = constraintWidget3;
                    }
                    constraintWidget19 = constraintWidget20.getVisibility() != i12 ? constraintWidget20 : constraintWidget;
                    constraintWidget20 = constraintWidget21;
                    i25 = i12;
                    i15 = i10;
                }
                ConstraintAnchor constraintAnchor20 = constraintWidget11.mListAnchors[i11];
                ConstraintAnchor constraintAnchor21 = constraintWidget16.mListAnchors[i11].mTarget;
                int i29 = i11 + 1;
                ConstraintAnchor constraintAnchor22 = constraintWidget12.mListAnchors[i29];
                ConstraintAnchor constraintAnchor23 = constraintWidget10.mListAnchors[i29].mTarget;
                if (constraintAnchor21 != null) {
                    if (constraintWidget11 != constraintWidget12) {
                        linearSystem.addEquality(constraintAnchor20.mSolverVariable, constraintAnchor21.mSolverVariable, constraintAnchor20.getMargin(), 5);
                    } else if (constraintAnchor23 != null) {
                        linearSystem.addCentering(constraintAnchor20.mSolverVariable, constraintAnchor21.mSolverVariable, constraintAnchor20.getMargin(), 0.5f, constraintAnchor22.mSolverVariable, constraintAnchor23.mSolverVariable, constraintAnchor22.getMargin(), 5);
                    }
                }
                if (constraintAnchor23 != null && constraintWidget11 != constraintWidget12) {
                    linearSystem.addEquality(constraintAnchor22.mSolverVariable, constraintAnchor23.mSolverVariable, -constraintAnchor22.getMargin(), 5);
                }
            }
        } else {
            int i30 = chainHead.mWidgetsMatchCount;
            boolean z18 = i30 > 0 && chainHead.mWidgetsCount == i30;
            ConstraintWidget constraintWidget23 = constraintWidget11;
            ConstraintWidget constraintWidget24 = constraintWidget23;
            while (constraintWidget24 != null) {
                ConstraintWidget constraintWidget25 = constraintWidget24.mNextChainWidget[i15];
                while (constraintWidget25 != null && constraintWidget25.getVisibility() == 8) {
                    constraintWidget25 = constraintWidget25.mNextChainWidget[i15];
                }
                if (constraintWidget25 != null || constraintWidget24 == constraintWidget12) {
                    ConstraintAnchor constraintAnchor24 = constraintWidget24.mListAnchors[i11];
                    SolverVariable solverVariable15 = constraintAnchor24.mSolverVariable;
                    ConstraintAnchor constraintAnchor25 = constraintAnchor24.mTarget;
                    SolverVariable solverVariable16 = constraintAnchor25 != null ? constraintAnchor25.mSolverVariable : null;
                    if (constraintWidget23 != constraintWidget24) {
                        solverVariable16 = constraintWidget23.mListAnchors[i11 + 1].mSolverVariable;
                    } else if (constraintWidget24 == constraintWidget11) {
                        ConstraintAnchor constraintAnchor26 = constraintWidget16.mListAnchors[i11].mTarget;
                        solverVariable16 = constraintAnchor26 != null ? constraintAnchor26.mSolverVariable : null;
                    }
                    int margin6 = constraintAnchor24.getMargin();
                    int i31 = i11 + 1;
                    int margin7 = constraintWidget24.mListAnchors[i31].getMargin();
                    if (constraintWidget25 != null) {
                        constraintAnchor2 = constraintWidget25.mListAnchors[i11];
                        solverVariable3 = constraintAnchor2.mSolverVariable;
                    } else {
                        constraintAnchor2 = constraintWidget10.mListAnchors[i31].mTarget;
                        if (constraintAnchor2 != null) {
                            solverVariable3 = constraintAnchor2.mSolverVariable;
                        } else {
                            constraintWidget4 = constraintWidget25;
                            solverVariable3 = null;
                            SolverVariable solverVariable17 = constraintWidget24.mListAnchors[i31].mSolverVariable;
                            if (constraintAnchor2 != null) {
                                margin7 += constraintAnchor2.getMargin();
                            }
                            int margin8 = constraintWidget23.mListAnchors[i31].getMargin() + margin6;
                            if (solverVariable15 != null || solverVariable16 == null || solverVariable3 == null || solverVariable17 == null) {
                                constraintWidget5 = constraintWidget4;
                            } else {
                                if (constraintWidget24 == constraintWidget11) {
                                    margin8 = constraintWidget11.mListAnchors[i11].getMargin();
                                }
                                constraintWidget5 = constraintWidget4;
                                constraintWidget6 = constraintWidget23;
                                linearSystem.addCentering(solverVariable15, solverVariable16, margin8, 0.5f, solverVariable3, solverVariable17, constraintWidget24 == constraintWidget12 ? constraintWidget12.mListAnchors[i31].getMargin() : margin7, z18 ? 8 : 5);
                                if (constraintWidget24.getVisibility() != 8) {
                                    constraintWidget24 = constraintWidget6;
                                }
                                constraintWidget23 = constraintWidget24;
                                constraintWidget24 = constraintWidget5;
                            }
                        }
                    }
                    constraintWidget4 = constraintWidget25;
                    SolverVariable solverVariable172 = constraintWidget24.mListAnchors[i31].mSolverVariable;
                    if (constraintAnchor2 != null) {
                    }
                    int margin82 = constraintWidget23.mListAnchors[i31].getMargin() + margin6;
                    if (solverVariable15 != null) {
                    }
                    constraintWidget5 = constraintWidget4;
                } else {
                    constraintWidget5 = constraintWidget25;
                }
                constraintWidget6 = constraintWidget23;
                if (constraintWidget24.getVisibility() != 8) {
                }
                constraintWidget23 = constraintWidget24;
                constraintWidget24 = constraintWidget5;
            }
        }
        if ((!z16 && !z14) || constraintWidget11 == null || constraintWidget11 == constraintWidget12) {
            return;
        }
        ConstraintAnchor[] constraintAnchorArr6 = constraintWidget11.mListAnchors;
        ConstraintAnchor constraintAnchor27 = constraintAnchorArr6[i11];
        if (constraintWidget12 == null) {
            constraintWidget12 = constraintWidget11;
        }
        int i32 = i11 + 1;
        ConstraintAnchor constraintAnchor28 = constraintWidget12.mListAnchors[i32];
        ConstraintAnchor constraintAnchor29 = constraintAnchor27.mTarget;
        SolverVariable solverVariable18 = constraintAnchor29 != null ? constraintAnchor29.mSolverVariable : null;
        ConstraintAnchor constraintAnchor30 = constraintAnchor28.mTarget;
        ?? r52 = constraintAnchor30 != null ? constraintAnchor30.mSolverVariable : 0;
        if (constraintWidget10 != constraintWidget12) {
            ConstraintAnchor constraintAnchor31 = constraintWidget10.mListAnchors[i32].mTarget;
            r52 = constraintAnchor31 != null ? constraintAnchor31.mSolverVariable : null;
        }
        if (constraintWidget11 == constraintWidget12) {
            constraintAnchor28 = constraintAnchorArr6[i32];
        }
        if (solverVariable18 == null || r52 == 0) {
            return;
        }
        linearSystem.addCentering(constraintAnchor27.mSolverVariable, solverVariable18, constraintAnchor27.getMargin(), 0.5f, r52, constraintAnchor28.mSolverVariable, constraintWidget12.mListAnchors[i32].getMargin(), 5);
    }
}

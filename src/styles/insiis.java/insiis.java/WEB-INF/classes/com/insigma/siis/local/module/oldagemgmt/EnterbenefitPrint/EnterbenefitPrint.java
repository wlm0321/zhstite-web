/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.EnterbenefitPrint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ 
/*    */ public class EnterbenefitPrint extends VSSupport {
/*    */   public String selePrint(Long aac001, String eie001, Long aaz002, Long aic162, String eic071, Long eic020, String eic072) throws AppException {
/*  9 */     if (eie001 == null || !eie001.equals("1"))
/*    */     {
/*    */       
/* 12 */       if (eic072 != null && eic072.equals("2")) {
/* 13 */         if (eic020 != null && eic020.longValue() > 0L) {
/* 14 */           if (aic162 != null && aic162.longValue() < 2006L) {
/* 15 */             PrintManager.addBillPrint("JX02010036", "", "YWRZID " + aaz002 + " RYID " + aac001, false, 1);
/* 16 */           } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 17 */             if (eic071 != null && eic071.equals("1")) {
/* 18 */               PrintManager.addBillPrint("JX02010086", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */             } else {
/* 20 */               PrintManager.addBillPrint("JX02010084", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */             } 
/*    */           } else {
/* 23 */             System.out.println(eic071);
/* 24 */             if (eic071 != null && eic071.equals("1")) {
/* 25 */               PrintManager.addBillPrint("JX02010044", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */             } else {
/* 27 */               PrintManager.addBillPrint("JX02010035", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */             }
/*    */           
/*    */           } 
/* 31 */         } else if (aic162 != null && aic162.longValue() < 2006L) {
/* 32 */           PrintManager.addBillPrint("JX02010041", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/* 33 */         } else if (aic162 != null && aic162.longValue() == 2006L) {
/* 34 */           PrintManager.addBillPrint("JX02010042", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/* 35 */         } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 36 */           if (eic071 != null && eic071.equals("1")) {
/* 37 */             PrintManager.addBillPrint("JX02010085", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */           } else {
/* 39 */             PrintManager.addBillPrint("JX02010241", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */           }
/*    */         
/* 42 */         } else if (eic071 != null && eic071.equals("1")) {
/* 43 */           PrintManager.addBillPrint("JX02010043", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */         } else {
/* 45 */           PrintManager.addBillPrint("JX02010023", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */         
/*    */         }
/*    */       
/*    */       }
/* 50 */       else if (eic020 != null && eic020.longValue() > 0L) {
/* 51 */         if (aic162 != null && aic162.longValue() < 2006L) {
/* 52 */           PrintManager.addBillPrint("JX02010036", "", "YWRZID " + aaz002 + " RYID " + aac001, false, 1);
/* 53 */         } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 54 */           if (eic071 != null && eic071.equals("1")) {
/* 55 */             PrintManager.addBillPrint("JX02010076", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */           } else {
/* 57 */             PrintManager.addBillPrint("JX02010235", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */           } 
/*    */         } else {
/* 60 */           System.out.println(eic071);
/* 61 */           if (eic071 != null && eic071.equals("1")) {
/* 62 */             PrintManager.addBillPrint("JX02010054", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */           } else {
/* 64 */             PrintManager.addBillPrint("JX02010051", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */           }
/*    */         
/*    */         } 
/* 68 */       } else if (aic162 != null && aic162.longValue() < 2006L) {
/* 69 */         PrintManager.addBillPrint("JX02010041", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/* 70 */       } else if (aic162 != null && aic162.longValue() == 2006L) {
/* 71 */         PrintManager.addBillPrint("JX02010052", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/* 72 */       } else if (aic162 != null && aic162.longValue() > 2010L) {
/* 73 */         if (eic071 != null && eic071.equals("1")) {
/* 74 */           PrintManager.addBillPrint("JX02010075", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */         } else {
/* 76 */           PrintManager.addBillPrint("JX02010238", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */         }
/*    */       
/* 79 */       } else if (eic071 != null && eic071.equals("1")) {
/* 80 */         PrintManager.addBillPrint("JX02010053", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */       } else {
/* 82 */         PrintManager.addBillPrint("JX02010050", "", "YWRZID " + aaz002 + " RYNM " + aac001, false, 1);
/*    */       } 
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 88 */     return "鎵撳嵃瀹屾垚";
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\EnterbenefitPrint\EnterbenefitPrint.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

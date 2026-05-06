/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medexpensereturn;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.MedExpenseReturnBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.MedExpenseReturnDTO;
/*    */ 
/*    */ public class MedExpenseReturnVS extends VSSupport {
/*    */   public void expReturn(MedExpenseReturnDTO merDTO) throws AppException {
/* 11 */     MedExpenseReturnBS merBS = new MedExpenseReturnBS();
/* 12 */     Long aaz002 = new Long(0L);
/*    */     try {
/* 14 */       aaz002 = BusinessLogBS.initializeBusLog("K10064", "1");
/*    */     }
/* 16 */     catch (Exception e) {
/* 17 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 19 */     merDTO.setAaz002(aaz002);
/* 20 */     if (merDTO.getFlag().equals("1")) {
/* 21 */       merBS.expReturn(merDTO);
/*    */     } else {
/* 23 */       merBS.applyCan(merDTO);
/*    */     } 
/*    */   }
/*    */   public MedExpenseReturnDTO getExpInfo(MedExpenseReturnDTO merDTO) throws AppException {
/* 27 */     return (new MedExpenseReturnBS()).getExpInfo(merDTO);
/*    */   }
/*    */   public MedExpenseReturnDTO getMedOrgInfo(Long aac001) throws AppException {
/* 30 */     return (new MedExpenseReturnBS()).getMedOrgInfo(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medexpensereturn\MedExpenseReturnVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.module.fundcollection.farmerback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.FarmerBackBS;
/*    */ import com.insigma.siis.local.module.fundcollection.farmerback.FarmerBackDTO;
/*    */ 
/*    */ public class FarmerBackVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void check(Long aac001) throws AppException {
/* 15 */     FarmerBackBS bs = new FarmerBackBS();
/* 16 */     bs.check(aac001);
/*    */   }
/*    */   
/*    */   public FarmerBackDTO getAb10Info(Long aac001) throws AppException {
/* 20 */     FarmerBackBS bs = new FarmerBackBS();
/* 21 */     return bs.getAb10Info(aac001);
/*    */   }
/*    */   
/*    */   public FarmerBackDTO getAc43Info(Long eaz035) throws AppException {
/* 25 */     FarmerBackBS bs = new FarmerBackBS();
/* 26 */     return bs.getAc43Info(eaz035);
/*    */   }
/*    */   
/*    */   public Long save(FarmerBackDTO farmerbackDTO) throws AppException {
/* 30 */     Long aaz002 = null;
/*    */     try {
/* 32 */       aaz002 = BusinessLogBS.initializeBusLog("A20128", "1");
/* 33 */     } catch (Exception e) {
/* 34 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 36 */     farmerbackDTO.setAaz002(aaz002);
/*    */     
/* 38 */     FarmerBackBS bs = new FarmerBackBS();
/* 39 */     bs.save(farmerbackDTO);
/* 40 */     AuditManager.addAudit(aaz002);
/*    */     
/* 42 */     PrintManager.addBillPrint("JX01010088", "", "aaz002 " + aaz002, true, 1);
/* 43 */     PrintManager.addBillPrint("JX01010089", "", "aaz002 " + aaz002, true, 2);
/* 44 */     PrintManager.addBillPrint("JX01010090", "", "aaz002 " + aaz002, true, 3);
/* 45 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 52 */     FarmerBackBS bs = new FarmerBackBS();
/* 53 */     bs.audit(aaz002);
/* 54 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\farmerback\FarmerBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.module.financemgmt.yhfailimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.finance.bs.CentralizedPaymentBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayFailBS;
/*    */ import com.insigma.siis.local.module.financemgmt.financepayfail2.FinancePayFail2DTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class YhFailImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FinancePayDTO> querySendInfo(String balanceproject, Long ead185, String aac003, String aae135) throws AppException {
/* 28 */     CentralizedPaymentBS bs = new CentralizedPaymentBS();
/* 29 */     return bs.queryPayInfoWe24Fail(balanceproject, ead185, aac003, aae135);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(FinancePayFail2DTO dto) throws AppException {
/* 34 */     FinancePayFailBS bs = new FinancePayFailBS();
/* 35 */     String jsonstr = dto.getEzd001s();
/* 36 */     String[] vounoArray = jsonstr.split(",");
/* 37 */     for (int i = 0; i < vounoArray.length; i++) {
/* 38 */       String vouno = vounoArray[i];
/* 39 */       if (!"0".equals(vouno)) {
/* 40 */         bs.save(Long.valueOf(vouno), dto.getEad185());
/* 41 */         String updateSQL = "update we24 set aae117='1' where dealmoney<0 and sbno=(select ead001 from acdh where ezd001='" + vouno + "')";
/* 42 */         HBUtil.executeUpdate(updateSQL);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 52 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\yhfailimport\YhFailImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

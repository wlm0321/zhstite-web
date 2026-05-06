/*    */ package WEB.com.insigma.siis.local.module.financemgmt.yhsuccessimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.finance.bs.CentralizedPaymentBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayImportBS;
/*    */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ public class YhSuccessImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FinancePayDTO> querySendInfo(String balanceproject, Long begin, Long end, String aac003, String aae135) throws AppException {
/* 23 */     CentralizedPaymentBS bs = new CentralizedPaymentBS();
/* 24 */     return bs.queryPayInfoWe24(balanceproject, begin, end, aac003, aae135);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(FinancePayDTO financepayimportDTO) throws AppException {
/* 29 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 31 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10028", "2");
/* 32 */     String jsonstr = financepayimportDTO.getEzd001s();
/* 33 */     String[] vounoArray = jsonstr.split(",");
/* 34 */     FinancePayImportBS bs = new FinancePayImportBS();
/* 35 */     List<Ad11> list = new ArrayList<Ad11>();
/* 36 */     for (int i = 0; i < vounoArray.length; i++) {
/* 37 */       String vouno = vounoArray[i];
/* 38 */       if (!"0".equals(vouno)) {
/* 39 */         Query query = sess.createQuery("select c from Ad11 c where c.ead001=:vouno").setString("vouno", vouno);
/* 40 */         Ad11 ad11 = (Ad11)query.uniqueResult();
/* 41 */         list.add(ad11);
/* 42 */         String updateSQL = "update we24 set aae117='1' where dealmoney>0 and trim(sbno)='" + vouno + "'";
/* 43 */         HBUtil.executeUpdate(updateSQL);
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 48 */     bs.save(aaz002, list, Long.valueOf(financepayimportDTO.getBegin()));
/* 49 */     sess.flush();
/*    */     
/* 51 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 60 */     PublicDefrayal def = new PublicDefrayal();
/* 61 */     def.setSno(aaz002);
/* 62 */     def.audit();
/* 63 */     FinancePayImportBS bs = new FinancePayImportBS();
/* 64 */     bs.audit(aaz002);
/* 65 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\yhsuccessimport\YhSuccessImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

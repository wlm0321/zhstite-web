/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.banksuccimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayImportBS;
/*    */ import com.insigma.siis.local.business.finance.bs.PublicDefrayal;
/*    */ import com.insigma.siis.local.business.finance.entity.Ad11;
/*    */ import com.insigma.siis.local.module.medicalmgmt.banksuccimport.BankQueryDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.banksuccimport.BankSuccImportBS;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class BankSuccImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BankQueryDTO> querySendInfo(Long begin, Long end, String recaccountname, String recaccount) throws AppException {
/* 22 */     BankSuccImportBS bs = new BankSuccImportBS();
/* 23 */     return bs.queryPayInfo(begin, end, recaccountname, recaccount);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(BankQueryDTO financepayimportDTO) throws AppException {
/* 28 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 30 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10028", "2");
/* 31 */     String jsonstr = financepayimportDTO.getEzd001s();
/* 32 */     String[] vounoArray = jsonstr.split(",");
/* 33 */     FinancePayImportBS bs = new FinancePayImportBS();
/* 34 */     List<Ad11> list = new ArrayList<Ad11>();
/* 35 */     for (int i = 0; i < vounoArray.length; i++) {
/* 36 */       String vouno = vounoArray[i];
/* 37 */       if (!"0".equals(vouno)) {
/* 38 */         Query query = sess.createQuery("select c from Ad11 c where c.ead001=:vouno").setString("vouno", vouno);
/* 39 */         Ad11 ad11 = (Ad11)query.uniqueResult();
/*    */ 
/*    */         
/* 42 */         list.add(ad11);
/*    */       } 
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 49 */     bs.save(aaz002, list, Long.valueOf(financepayimportDTO.getBegin()));
/* 50 */     sess.flush();
/*    */     
/* 52 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 61 */     PublicDefrayal def = new PublicDefrayal();
/* 62 */     def.setSno(aaz002);
/* 63 */     def.audit();
/* 64 */     FinancePayImportBS bs = new FinancePayImportBS();
/* 65 */     bs.audit(aaz002);
/* 66 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\banksuccimport\BankSuccImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

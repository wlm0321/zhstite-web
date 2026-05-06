/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financepayimport;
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
/*    */ import com.insigma.siis.local.module.financemgmt.financepayimport.FinancePayImportDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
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
/*    */ public class FinancePayImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(FinancePayImportDTO financepayimportDTO) throws AppException {
/* 32 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 34 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10028", "2");
/* 35 */     String jsonstr = financepayimportDTO.getGridvouno();
/* 36 */     String[] vounoArray = jsonstr.split(",");
/* 37 */     FinancePayImportBS bs = new FinancePayImportBS();
/* 38 */     List<Ad11> list = new ArrayList<Ad11>();
/* 39 */     for (int i = 0; i < vounoArray.length; i++) {
/* 40 */       String vouno = vounoArray[i];
/* 41 */       Query query = sess.createQuery("select c from Adf7 a,Adf8 b,Ad11 c where a.vouno=:vouno and a.ezd001=b.id.ezd001 and b.id.ead001=c.ead001").setString("vouno", vouno);
/* 42 */       Ad11 ad11 = (Ad11)query.uniqueResult();
/* 43 */       list.add(ad11);
/* 44 */       bs.updateResult(vouno);
/*    */     } 
/*    */     
/* 47 */     bs.save(aaz002, list, financepayimportDTO.getEad131());
/*    */     
/* 49 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 58 */     PublicDefrayal def = new PublicDefrayal();
/* 59 */     def.setSno(aaz002);
/* 60 */     def.audit();
/* 61 */     FinancePayImportBS bs = new FinancePayImportBS();
/* 62 */     bs.audit(aaz002);
/* 63 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financepayimport\FinancePayImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

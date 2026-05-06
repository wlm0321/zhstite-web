/*    */ package WEB.com.insigma.siis.local.module.financemgmt.mzfinancepayimport;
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
/*    */ 
/*    */ public class MzFinancePayImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(FinancePayImportDTO financepayimportDTO) throws AppException {
/* 33 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 35 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10100", "2");
/* 36 */     String jsonstr = financepayimportDTO.getGridvouno();
/* 37 */     String[] vounoArray = jsonstr.split(",");
/* 38 */     FinancePayImportBS bs = new FinancePayImportBS();
/* 39 */     List<Ad11> list = new ArrayList<Ad11>();
/* 40 */     for (int i = 0; i < vounoArray.length; i++) {
/* 41 */       String vouno = vounoArray[i];
/* 42 */       Query query = sess.createQuery("select c from Adf7 a,Adf8 b,Ad11 c where a.vouno=:vouno and a.ezd001=b.id.ezd001 and b.id.ead001=c.ead001").setString("vouno", vouno);
/* 43 */       Ad11 ad11 = (Ad11)query.uniqueResult();
/* 44 */       list.add(ad11);
/* 45 */       bs.updateResult(vouno);
/*    */     } 
/*    */     
/* 48 */     bs.save(aaz002, list, financepayimportDTO.getEad131());
/*    */     
/* 50 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 59 */     PublicDefrayal def = new PublicDefrayal();
/* 60 */     def.setSno(aaz002);
/* 61 */     def.audit();
/* 62 */     FinancePayImportBS bs = new FinancePayImportBS();
/* 63 */     bs.audit(aaz002);
/* 64 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\mzfinancepayimport\MzFinancePayImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

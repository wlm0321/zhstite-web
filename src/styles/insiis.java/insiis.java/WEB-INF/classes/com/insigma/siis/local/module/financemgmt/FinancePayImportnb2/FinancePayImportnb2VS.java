/*    */ package WEB.com.insigma.siis.local.module.financemgmt.FinancePayImportnb2;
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
/*    */ public class FinancePayImportnb2VS
/*    */   extends VSSupport {
/*    */   public void save(FinancePayImportDTO financepayimportDTO) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/*    */     
/* 22 */     Long aaz002 = BusinessLogBS.initializeBusLog("D10043", "2");
/* 23 */     String jsonstr = financepayimportDTO.getGridvouno();
/* 24 */     String[] vounoArray = jsonstr.split(",");
/* 25 */     FinancePayImportBS bs = new FinancePayImportBS();
/* 26 */     List<Ad11> list = new ArrayList<Ad11>();
/* 27 */     for (int i = 0; i < vounoArray.length; i++) {
/* 28 */       String vouno = vounoArray[i];
/* 29 */       Query query = sess.createQuery("select c from Adf7 a,Adf8 b,Ad11 c where a.vouno=:vouno and a.ezd001=b.id.ezd001 and b.id.ead001=c.ead001").setString("vouno", vouno);
/* 30 */       Ad11 ad11 = (Ad11)query.uniqueResult();
/* 31 */       list.add(ad11);
/* 32 */       bs.updateResult(vouno);
/*    */     } 
/*    */     
/* 35 */     bs.save(aaz002, list, financepayimportDTO.getEad131());
/*    */     
/* 37 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 46 */     PublicDefrayal def = new PublicDefrayal();
/* 47 */     def.setSno(aaz002);
/* 48 */     def.audit();
/*    */ 
/*    */     
/* 51 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\FinancePayImportnb2\FinancePayImportnb2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

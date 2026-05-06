/*    */ package WEB.com.insigma.siis.local.module.financemgmt.dbwypayments;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.entity.Ae02;
/*    */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*    */ import com.insigma.siis.local.business.finance.bs.InjuryPaymentsBS;
/*    */ import com.insigma.siis.local.module.financemgmt.dbwypayments.DbwyPaymentsBS;
/*    */ import com.insigma.siis.local.module.financemgmt.dbwypayments.DbwyPaymentsDto;
/*    */ import java.text.ParseException;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DbwyPaymentsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ad11DTO> getFinanceanteDefray(String aae117, String begin_date, String end_date, String parm, String aab301, String aaa121_s, String aac001) throws AppException {
/* 24 */     DbwyPaymentsBS bs = new DbwyPaymentsBS();
/* 25 */     return bs.getFinanceanteDefray(aae117, begin_date, end_date, parm, aab301, aaa121_s, aac001);
/*    */   }
/*    */   
/*    */   public Long save(DbwyPaymentsDto dto) throws AppException, ParseException {
/* 29 */     Long aaz002 = null;
/*    */     try {
/* 31 */       aaz002 = BusinessLogBS.initializeBusLog("D10024", "2");
/* 32 */     } catch (Exception exception) {}
/*    */     
/* 34 */     dto.setAaz002(aaz002);
/* 35 */     DbwyPaymentsBS bs = new DbwyPaymentsBS();
/* 36 */     bs.save(dto);
/* 37 */     AuditManager.addAudit(aaz002);
/* 38 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 48 */     HBSession sess = HBUtil.getHBSession();
/* 49 */     Query query = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and a.aaa121 in ('D10024','D10043','D10023','D10028')");
/* 50 */     query.setLong("aaz002", aaz002.longValue());
/*    */     
/* 52 */     List<Ae02> list = query.list();
/* 53 */     if (list.size() <= 0) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 59 */       InjuryPaymentsBS bs = new InjuryPaymentsBS();
/* 60 */       bs.setSno(aaz002);
/* 61 */       bs.audit(aaz002);
/* 62 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\dbwypayments\DbwyPaymentsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

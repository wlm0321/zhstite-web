/*    */ package WEB.com.insigma.siis.local.module.financemgmt.injurypayments;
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
/*    */ import com.insigma.siis.local.module.financemgmt.injurypayments.InjuryPaymentsDto;
/*    */ import java.text.ParseException;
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
/*    */ public class InjuryPaymentsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Ad11DTO> getFinanceanteDefray(String aae117, String begin_date, String end_date, String parm, String aab301, String aaa121_s, String aac001) throws AppException {
/* 32 */     InjuryPaymentsBS bs = new InjuryPaymentsBS();
/* 33 */     return bs.getFinanceanteDefray(aae117, begin_date, end_date, parm, aab301, aaa121_s, aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(InjuryPaymentsDto dto) throws AppException, ParseException {
/* 44 */     Long aaz002 = null;
/*    */     try {
/* 46 */       if (dto.getParm().equals("L")) {
/* 47 */         aaz002 = BusinessLogBS.initializeBusLog("D10021", "2");
/*    */       }
/* 49 */       else if (dto.getParm().equals("M")) {
/* 50 */         aaz002 = BusinessLogBS.initializeBusLog("D10023", "2");
/*    */       }
/* 52 */       else if (dto.getParm().equals("K")) {
/*    */         
/* 54 */         aaz002 = BusinessLogBS.initializeBusLog("D10024", "2");
/*    */       }
/* 56 */       else if (dto.getParm().equals("T30015")) {
/*    */         
/* 58 */         aaz002 = BusinessLogBS.initializeBusLog("D10043", "2");
/*    */       }
/* 60 */       else if (dto.getParm().equals("N")) {
/*    */         
/* 62 */         aaz002 = BusinessLogBS.initializeBusLog("D10028", "2");
/*    */       }
/*    */     
/* 65 */     } catch (Exception exception) {}
/*    */ 
/*    */     
/* 68 */     dto.setAaz002(aaz002);
/* 69 */     InjuryPaymentsBS bs = new InjuryPaymentsBS();
/* 70 */     bs.save(dto);
/* 71 */     AuditManager.addAudit(aaz002);
/* 72 */     return aaz002;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 82 */     HBSession sess = HBUtil.getHBSession();
/* 83 */     Query query = sess.createQuery("from Ae02 a where a.aaz002=:aaz002 and a.aaa121 in ('D10024','D10043','D10023','D10028')");
/* 84 */     query.setLong("aaz002", aaz002.longValue());
/*    */     
/* 86 */     List<Ae02> list = query.list();
/* 87 */     if (list.size() <= 0) {
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 93 */       InjuryPaymentsBS bs = new InjuryPaymentsBS();
/* 94 */       bs.setSno(aaz002);
/* 95 */       bs.audit(aaz002);
/* 96 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\injurypayments\InjuryPaymentsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

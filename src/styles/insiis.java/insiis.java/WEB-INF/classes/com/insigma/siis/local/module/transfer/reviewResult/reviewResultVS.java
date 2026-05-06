/*    */ package WEB.com.insigma.siis.local.module.transfer.reviewResult;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.transfer.bs.reviewResultBS;
/*    */ import com.insigma.siis.local.business.transfer.entity.BptIc87;
/*    */ import com.insigma.siis.local.business.transfer.entity.SBPZ_IC88;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.transfer.reviewResult.reviewResultForm;
/*    */ import java.util.List;
/*    */ 
/*    */ public class reviewResultVS
/*    */   extends VSSupport {
/*    */   public BptIc87 getBptic87(String aaz341, String aae408) throws AppException {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     String sql2 = "from SBPZ_IC88 where aae408='" + aae408 + "'";
/* 21 */     List<SBPZ_IC88> ic88List = sess.createQuery(sql2.toString()).list();
/* 22 */     if (ic88List.size() > 0) {
/* 23 */       throw new AppException("璇ョ紪鍙峰鏍哥粨鏋滃凡涓婁紶锛?);
/*    */     }
/*    */     
/* 26 */     StringBuilder sql = new StringBuilder();
/* 27 */     sql = sql.append("from BptIc87 where 1=1");
/* 28 */     if (!aaz341.equals("") && aaz341 != null) {
/* 29 */       sql = sql.append(" and aaz341='" + aaz341 + "'");
/*    */     }
/* 31 */     if (!aae408.equals("") && aae408 != null) {
/* 32 */       sql = sql.append(" and aae408='" + aae408 + "'");
/*    */     }
/* 34 */     List<BptIc87> ic87List = sess.createQuery(sql.toString()).list();
/* 35 */     BptIc87 ic87 = new BptIc87();
/* 36 */     if (ic87List.size() == 1) {
/* 37 */       ic87 = ic87List.get(0);
/*    */     } else {
/* 39 */       throw new AppException("涓嶅瓨鍦ㄦ垨瀛樺湪澶氭潯杞Щ淇℃伅锛?);
/*    */     } 
/* 41 */     return ic87;
/*    */   }
/*    */ 
/*    */   
/*    */   public String getaae270() throws AppException {
/* 46 */     String aae270 = DateFactory.getAae270();
/* 47 */     return aae270;
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(reviewResultForm ic88Form) throws AppException {
/* 53 */     Long aaz002 = BusinessLogBS.initializeBusLog("A78799", "1");
/* 54 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "BPT_IC");
/*    */     
/* 56 */     ic88Form.setAaz308(aaz308);
/* 57 */     ic88Form.setAaz002(aaz002);
/*    */     
/* 59 */     reviewResultBS rBs = new reviewResultBS();
/* 60 */     rBs.save(ic88Form);
/*    */ 
/*    */     
/* 63 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 67 */     (new reviewResultBS()).audit(aaz002);
/* 68 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\transfer\reviewResult\reviewResultVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

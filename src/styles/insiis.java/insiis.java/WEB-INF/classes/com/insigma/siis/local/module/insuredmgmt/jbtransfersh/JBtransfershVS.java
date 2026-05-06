/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.jbtransfersh;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.landtransmgmt.jbtransfer.JBtransferBS;
/*    */ import com.insigma.siis.local.business.landtransmgmt.jbtransfer.JBtransfershBS;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.insuredmgmt.jbtransfersh.JBtransfershForm;
/*    */ import java.util.Date;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JBtransfershVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long getAaz159(Long aac001, String aae140) throws AppException {
/* 21 */     return (new JBtransferBS()).getAaz159(aac001, aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Long save(JBtransfershForm form) throws AppException {
/* 27 */     Long aaz002 = null;
/*    */     try {
/* 29 */       aaz002 = BusinessLogBS.initializeBusLog("A20130", "2");
/* 30 */     } catch (Exception e) {
/* 31 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 33 */     form.setAaz001(form.getAaz001a());
/* 34 */     JBtransfershBS bs = new JBtransfershBS();
/* 35 */     bs.save(form, aaz002);
/* 36 */     AuditManager.addAudit(aaz002);
/* 37 */     Long aaz341 = new Long(HBUtil.getSequence("SQ_JBAAZ341"));
/* 38 */     Long aae001 = Long.valueOf(DateFactory.DateTranLong6(new Date()).longValue() / 100L);
/* 39 */     return aaz002;
/*    */   }
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {}
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\jbtransfersh\JBtransfershVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

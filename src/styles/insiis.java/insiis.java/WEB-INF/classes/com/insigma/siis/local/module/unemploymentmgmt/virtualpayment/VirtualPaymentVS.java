/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.virtualpayment;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.unemployment.bs.VirtualPaymentBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.VirtualPaymentDTO;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.virtualpayment.VirtualPaymentFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class VirtualPaymentVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long queryPerson(Long aac001) throws AppException {
/* 20 */     VirtualPaymentBS bs = new VirtualPaymentBS();
/* 21 */     return bs.queryPerson(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(VirtualPaymentFormDTO formdto) throws AppException {
/* 27 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10017", "2");
/* 28 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA2");
/* 29 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/*    */ 
/*    */     
/* 32 */     VirtualPaymentDTO dto = new VirtualPaymentDTO();
/* 33 */     dto.setAae041(new Long(String.valueOf(formdto.getAae041().substring(0, 4)) + formdto.getAae041().substring(5, 7)));
/* 34 */     dto.setAae042(new Long(String.valueOf(formdto.getAae042().substring(0, 4)) + formdto.getAae042().substring(5, 7)));
/* 35 */     dto.setAaz308(aaz308);
/* 36 */     dto.setAaz002(aaz002);
/* 37 */     dto.setAae002(aae002);
/*    */     
/* 39 */     dto.setAac001(formdto.getAac001());
/* 40 */     dto.setAaz001(formdto.getAaz001());
/* 41 */     dto.setEac071(formdto.getEac071());
/* 42 */     dto.setAac076(formdto.getAac076());
/* 43 */     dto.setAac077(formdto.getAac077());
/* 44 */     dto.setEjc002(new Long(0L));
/* 45 */     dto.setEjc003(new Double(0.0D));
/* 46 */     dto.setEac170("0");
/*    */     
/* 48 */     VirtualPaymentBS bs = new VirtualPaymentBS();
/* 49 */     bs.setDto(dto);
/* 50 */     bs.save();
/* 51 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 60 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\virtualpayment\VirtualPaymentVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

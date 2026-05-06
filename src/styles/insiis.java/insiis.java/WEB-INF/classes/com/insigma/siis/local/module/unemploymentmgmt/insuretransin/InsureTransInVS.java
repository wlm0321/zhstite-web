/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.insuretransin;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.unemployment.bs.InsureTransInDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.InsureTransInEventBS;
/*    */ import com.insigma.siis.local.module.unemploymentmgmt.insuretransin.InsureTransInFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class InsureTransInVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(InsureTransInFormDTO insureTransInFormDTO) throws AppException {
/* 25 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10017", "2");
/* 26 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "JCA2");
/* 27 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/*    */ 
/*    */ 
/*    */     
/* 31 */     InsureTransInDTO insureTransInDTO = new InsureTransInDTO();
/* 32 */     insureTransInDTO.setAaz308(aaz308);
/* 33 */     insureTransInDTO.setAaz002(aaz002);
/* 34 */     insureTransInDTO.setAae002(aae002);
/*    */     
/* 36 */     insureTransInDTO.setAac001(insureTransInFormDTO.getAac001());
/* 37 */     insureTransInDTO.setAaz001(new Long(24661L));
/* 38 */     insureTransInDTO.setEac071(insureTransInFormDTO.getEac071());
/* 39 */     insureTransInDTO.setAac076(insureTransInFormDTO.getAac076());
/* 40 */     insureTransInDTO.setAac077(insureTransInFormDTO.getAac077());
/* 41 */     insureTransInDTO.setEjc002(new Long(0L));
/* 42 */     insureTransInDTO.setEjc003(new Double(0.0D));
/* 43 */     insureTransInDTO.setEac170("0");
/* 44 */     insureTransInDTO.setAae041(new Long(String.valueOf(insureTransInFormDTO.getAae041().substring(0, 4)) + insureTransInFormDTO.getAae041().substring(5, 7)));
/* 45 */     insureTransInDTO.setAae042(new Long(String.valueOf(insureTransInFormDTO.getAae042().substring(0, 4)) + insureTransInFormDTO.getAae042().substring(5, 7)));
/*    */     
/* 47 */     InsureTransInEventBS insureTransInEventBS = new InsureTransInEventBS();
/* 48 */     insureTransInEventBS.setInsureTransInDTO(insureTransInDTO);
/* 49 */     insureTransInEventBS.save();
/*    */     
/* 51 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 59 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\insuretransin\InsureTransInVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

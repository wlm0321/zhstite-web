/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitbatchpause;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchPauseDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitBatchPauseEventBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitPauseDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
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
/*    */ public class BenefitBatchPauseVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BenefitBatchPauseDTO> retrivePerson(String aae002) throws AppException {
/* 29 */     return (new BenefitBatchPauseEventBS()).retrivePerson(aae002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BenefitBatchPauseDTO benefitBatchPauseDTO) throws AppException {
/* 38 */     Long aaz002 = BusinessLogBS.initializeBusLog("I19997", "2");
/* 39 */     Long aae002 = (new SysCal()).getPyym();
/* 40 */     String jsonstr = benefitBatchPauseDTO.getGridAac001();
/* 41 */     if (jsonstr == null || jsonstr.equals("")) {
/* 42 */       throw new AppException("璇烽€夋嫨浜哄憳");
/*    */     }
/* 44 */     String[] aac001Array = jsonstr.split(",");
/* 45 */     for (int i = 0; i < aac001Array.length; i++) {
/* 46 */       Long aac001 = Long.valueOf(aac001Array[i]);
/* 47 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 48 */       BenefitPauseDTO benefitPauseDTO = new BenefitPauseDTO();
/* 49 */       benefitPauseDTO.setAaz002(aaz002);
/* 50 */       benefitPauseDTO.setAaz308(aaz308);
/* 51 */       benefitPauseDTO.setAae002(aae002);
/* 52 */       benefitPauseDTO.setAac001(aac001);
/*    */       
/* 54 */       BenefitChangeDTO benefitChangeDTO = (new BenefitBatchPauseEventBS()).retriveInfo(aac001);
/* 55 */       benefitPauseDTO.setAaz159(benefitChangeDTO.getAaz159());
/* 56 */       benefitPauseDTO.setEae003(benefitChangeDTO.getEae003());
/* 57 */       benefitPauseDTO.setAaz001(benefitChangeDTO.getAaz001());
/* 58 */       benefitPauseDTO.setEac059("1001");
/* 59 */       benefitPauseDTO.setEac060("100105");
/* 60 */       benefitPauseDTO.setEac061((new SysCal()).getPyym());
/* 61 */       BeanUtil.propertyCopy(benefitPauseDTO, benefitChangeDTO);
/* 62 */       BenefitBatchPauseEventBS benefitBatchPauseEventBS = new BenefitBatchPauseEventBS();
/* 63 */       benefitBatchPauseEventBS.setBenefitChangeDTO(benefitChangeDTO);
/* 64 */       benefitBatchPauseEventBS.save();
/*    */     } 
/* 66 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 74 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 88 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitbatchpause\BenefitBatchPauseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

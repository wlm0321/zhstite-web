/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.archivesalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.DateUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentArchivesAlterDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentArchivesAlterEventBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBenefitConfirmEventBS;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArchivesAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Long retriveAac001(String ejc001) throws AppException {
/* 25 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public UnemploymentArchivesAlterDTO retrieveArchive(Long aac001) throws AppException {
/* 35 */     return (new UnemploymentArchivesAlterEventBS()).retrieveArchive(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public boolean checkTermTime(Long aac001, Long eae008) throws AppException {
/* 46 */     SysCal syscal = new SysCal();
/* 47 */     int remain = (new UnemploymentBenefitConfirmEventBS()).calcLastBenefit(aac001);
/* 48 */     if (eae008.intValue() > DateUtil.addMonths(DateUtil.getYM((new SysCal()).getSysdate()).intValue(), remain)) {
/* 49 */       return false;
/*    */     }
/*    */     
/* 52 */     return true;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(UnemploymentArchivesAlterDTO unemploymentArchivesAlterDTO) throws AppException {
/* 60 */     ArchivesAlterDTO newArchivesAlterDTO = new ArchivesAlterDTO();
/* 61 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10010", "2");
/* 62 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/* 63 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/* 64 */     newArchivesAlterDTO.setAaz002(aaz002);
/* 65 */     newArchivesAlterDTO.setAaz308(aaz308);
/* 66 */     newArchivesAlterDTO.setAae002(aae002);
/* 67 */     newArchivesAlterDTO.setAac001(unemploymentArchivesAlterDTO.getAac001());
/*    */     
/* 69 */     UnemploymentArchivesAlterEventBS unemploymentArchivesAlterEventBS = new UnemploymentArchivesAlterEventBS();
/* 70 */     unemploymentArchivesAlterDTO.setAaz308(aaz308);
/* 71 */     unemploymentArchivesAlterEventBS.setUnemploymentArchivesAlterDTO(unemploymentArchivesAlterDTO);
/* 72 */     newArchivesAlterDTO.setAaz159(unemploymentArchivesAlterEventBS.retriveAaz159());
/* 73 */     unemploymentArchivesAlterEventBS.setArchivesAlterDTO(newArchivesAlterDTO);
/* 74 */     List<ArchivesAlterDetailDTO> ac60Items = unemploymentArchivesAlterEventBS.compare();
/* 75 */     unemploymentArchivesAlterEventBS.setItems(ac60Items);
/* 76 */     unemploymentArchivesAlterEventBS.save();
/* 77 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 85 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 98 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\archivesalter\ArchivesAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

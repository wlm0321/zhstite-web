/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.ruralarchivesalter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*    */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.injury.bs.ArchivesAlterBS;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralBasicArchivesAlterBS;
/*    */ import com.insigma.siis.local.module.ruralmgmt.ruralarchivesalter.RuralArchivesAlterFormDTO;
/*    */ import com.insigma.siis.local.util.SysCal;
/*    */ import java.util.ArrayList;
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
/*    */ public class RuralArchivesAlterVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(RuralArchivesAlterFormDTO ruralArchivesAlterFormDTO) throws AppException {
/* 32 */     Long aaz002 = BusinessLogBS.initializeBusLog("T30010", "2");
/*    */     
/* 34 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC01");
/*    */ 
/*    */     
/* 37 */     SysCal syscal = new SysCal();
/*    */     
/* 39 */     RuralBasicArchivesAlterBS ruralBasicArchivesAlterBS = new RuralBasicArchivesAlterBS();
/*    */ 
/*    */     
/* 42 */     List<ArchivesAlterDetailDTO> items = new ArrayList<ArchivesAlterDetailDTO>();
/*    */ 
/*    */     
/* 45 */     Ac01 ac01_old = (Ac01)ruralBasicArchivesAlterBS.loadEntity(ruralArchivesAlterFormDTO.getAac001());
/* 46 */     Ac01 ac01_new = new Ac01();
/* 47 */     BeanUtil.propertyCopy(ac01_old, ac01_new);
/* 48 */     ac01_new.setAac003(ruralArchivesAlterFormDTO.getAac003_n());
/* 49 */     ac01_new.setAac004(ruralArchivesAlterFormDTO.getAac004_n());
/* 50 */     ac01_new.setAac006(Long.valueOf(Long.parseLong(ruralArchivesAlterFormDTO.getAac006_n().replaceAll("-", ""))));
/*    */     
/* 52 */     ac01_new.setAae006(ruralArchivesAlterFormDTO.getAae006_n());
/* 53 */     ac01_new.setAae013(ruralArchivesAlterFormDTO.getAae013_n());
/*    */ 
/*    */     
/* 56 */     items = ArchivesAlterBS.propertyCompare(ac01_old, ac01_new, "AC01");
/*    */     
/* 58 */     if (items.isEmpty()) {
/* 59 */       throw new AppException("娌℃湁淇敼锛屼笉闇€瑕佷繚瀛橈紒");
/*    */     }
/*    */     
/* 62 */     for (ArchivesAlterDetailDTO dto : items) {
/* 63 */       dto.setAaz308(aaz308);
/*    */     }
/*    */     
/* 66 */     ArchivesAlterDTO archivesAlterDTO = new ArchivesAlterDTO();
/* 67 */     archivesAlterDTO.setAaz308(aaz308);
/* 68 */     archivesAlterDTO.setAaz002(aaz002);
/* 69 */     archivesAlterDTO.setAae002(syscal.getPjym());
/* 70 */     archivesAlterDTO.setAac001(ruralArchivesAlterFormDTO.getAac001());
/* 71 */     archivesAlterDTO.setAaz159(ruralBasicArchivesAlterBS.loadAaz159(ruralArchivesAlterFormDTO.getAac001()));
/*    */     
/* 73 */     ruralBasicArchivesAlterBS.setArchivesAlterDTO(archivesAlterDTO);
/* 74 */     ruralBasicArchivesAlterBS.setItems(items);
/* 75 */     ruralBasicArchivesAlterBS.save();
/*    */     
/* 77 */     AuditManager.addAudit(aaz002);
/*    */   }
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
/*    */   public void audit(Long aaz002) throws AppException {
/* 90 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\ruralarchivesalter\RuralArchivesAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

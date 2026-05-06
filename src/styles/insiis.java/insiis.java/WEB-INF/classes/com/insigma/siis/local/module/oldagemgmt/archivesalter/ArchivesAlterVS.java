/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.archivesalter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.module.oldagemgmt.archivesalter.OldAgeArchivesAlterFormDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArchivesAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/*  30 */     OldAgeArchivesAlterEventBS bs = new OldAgeArchivesAlterEventBS();
/*     */     
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  34 */     List<Ac60> li_ac60 = sess.createQuery("from Ac60 where eae003 in ('10','13','16') and aac001=" + aac001 + " and aae010='" + aae010 + "'").list();
/*  35 */     if (li_ac60.size() > 0 && (
/*  36 */       (Ac60)li_ac60.get(0)).getAae010().equals(aae010)) {
/*     */       return;
/*     */     }
/*     */     
/*  40 */     bs.searchaae010(aae010, aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldAgeArchivesAlterDTO retrieveOldAgeArchive(Long aac001) throws AppException {
/*  51 */     return (new OldAgeArchivesAlterEventBS()).retrieveOldAgeArchive(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OldAgeArchivesAlterFormDTO oldAgeArchivesAlterFormDTO) throws AppException {
/*  60 */     OldAgeArchivesAlterDTO oldAgeArchivesAlterDTO = new OldAgeArchivesAlterDTO();
/*  61 */     CopyEventBeanExtends.copy(oldAgeArchivesAlterFormDTO, oldAgeArchivesAlterDTO);
/*     */     
/*  63 */     oldAgeArchivesAlterDTO.setAic162(DateUtil.parseDate(oldAgeArchivesAlterFormDTO.getAic162()));
/*     */     
/*  65 */     if (oldAgeArchivesAlterDTO.getAac054s() != null && !oldAgeArchivesAlterDTO.getAac054s().trim().equalsIgnoreCase("")) {
/*  66 */       oldAgeArchivesAlterDTO.setAac054(DateUtil.parseDate(oldAgeArchivesAlterDTO.getAac054s()));
/*     */     }
/*     */     
/*  69 */     ArchivesAlterDTO newArchivesAlterDTO = new ArchivesAlterDTO();
/*     */     
/*  71 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10010", "2");
/*  72 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/*     */     
/*  74 */     Long aae002 = (new SysCal()).getPyym();
/*     */     
/*  76 */     newArchivesAlterDTO.setAaz002(aaz002);
/*  77 */     newArchivesAlterDTO.setAaz308(aaz308);
/*  78 */     newArchivesAlterDTO.setAae002(aae002);
/*  79 */     newArchivesAlterDTO.setEic021(oldAgeArchivesAlterDTO.getEic021());
/*  80 */     newArchivesAlterDTO.setAac001(oldAgeArchivesAlterDTO.getAac001());
/*     */ 
/*     */     
/*  83 */     OldAgeArchivesAlterEventBS oldAgeArchivesAlterEventBS = new OldAgeArchivesAlterEventBS();
/*  84 */     oldAgeArchivesAlterDTO.setAaz308(aaz308);
/*  85 */     oldAgeArchivesAlterDTO.setAac054(DateUtil.parseDate(oldAgeArchivesAlterDTO.getAac054s()));
/*  86 */     oldAgeArchivesAlterEventBS.setOldAgeArchivesAlterDTO(oldAgeArchivesAlterDTO);
/*  87 */     newArchivesAlterDTO.setAaz159(oldAgeArchivesAlterEventBS.retriveAaz159());
/*  88 */     oldAgeArchivesAlterDTO.setAic334(DateUtil.strDateToNum1(oldAgeArchivesAlterDTO.getAic334s()));
/*  89 */     oldAgeArchivesAlterEventBS.setArchivesAlterDTO(newArchivesAlterDTO);
/*  90 */     List<ArchivesAlterDetailDTO> ac60Items = oldAgeArchivesAlterEventBS.compare();
/*     */ 
/*     */     
/*  93 */     if (oldAgeArchivesAlterFormDTO.getTda001() != null && (oldAgeArchivesAlterFormDTO.getTda001().equals("0") || oldAgeArchivesAlterFormDTO.getTda001().equals("1"))) {
/*  94 */       HBSession sess = HBUtil.getHBSession();
/*  95 */       List<Ic10> li_ic10 = sess.createQuery("from Ic10 where aae140='10' and aac001=" + oldAgeArchivesAlterFormDTO.getAac001()).list();
/*  96 */       if (li_ic10.size() > 0) {
/*  97 */         ((Ic10)li_ic10.get(0)).setTda001(oldAgeArchivesAlterFormDTO.getTda001());
/*  98 */         sess.update(li_ic10.get(0));
/*     */       } 
/*     */     } 
/*     */     
/* 102 */     if (ac60Items.isEmpty()) {
/* 103 */       throw new AppException("浜哄憳淇℃伅鏃犱慨鏀癸紒");
/*     */     }
/* 105 */     oldAgeArchivesAlterEventBS.setItems(ac60Items);
/* 106 */     oldAgeArchivesAlterEventBS.save();
/*     */     
/* 108 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 116 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 129 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\archivesalter\ArchivesAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

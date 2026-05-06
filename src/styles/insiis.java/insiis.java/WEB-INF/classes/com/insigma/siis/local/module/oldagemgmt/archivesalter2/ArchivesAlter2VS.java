/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.archivesalter2;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.ArchivesAlterDetailDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.module.oldagemgmt.archivesalter2.OldAgeArchivesAlter2DTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.archivesalter2.OldAgeArchivesAlter2EventBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.archivesalter2.OldAgeArchivesAlter2FormDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ArchivesAlter2VS
/*     */   extends VSSupport
/*     */ {
/*     */   public void searchaae010(String aae010, Long aac001) throws AppException {
/*  27 */     OldAgeArchivesAlter2EventBS bs = new OldAgeArchivesAlter2EventBS();
/*  28 */     bs.searchaae010(aae010, aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public OldAgeArchivesAlter2DTO retrieveOldAgeArchive(Long aac001) throws AppException {
/*  39 */     return (new OldAgeArchivesAlter2EventBS()).retrieveOldAgeArchive(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(OldAgeArchivesAlter2FormDTO oldAgeArchivesAlter2FormDTO) throws AppException {
/*  48 */     OldAgeArchivesAlter2DTO oldAgeArchivesAlter2DTO = new OldAgeArchivesAlter2DTO();
/*  49 */     CopyEventBeanExtends.copy(oldAgeArchivesAlter2FormDTO, oldAgeArchivesAlter2DTO);
/*     */ 
/*     */ 
/*     */     
/*  53 */     ArchivesAlterDTO newArchivesAlterDTO = new ArchivesAlterDTO();
/*     */     
/*  55 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10110", "2");
/*  56 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD3");
/*     */     
/*  58 */     Long aae002 = (new SysCal()).getPyym();
/*     */     
/*  60 */     newArchivesAlterDTO.setAaz002(aaz002);
/*  61 */     newArchivesAlterDTO.setAaz308(aaz308);
/*  62 */     newArchivesAlterDTO.setAae002(aae002);
/*  63 */     newArchivesAlterDTO.setEic021(oldAgeArchivesAlter2FormDTO.getEic021());
/*  64 */     newArchivesAlterDTO.setAac001(oldAgeArchivesAlter2DTO.getAac001());
/*     */ 
/*     */     
/*  67 */     OldAgeArchivesAlter2EventBS oldAgeArchivesAlter2EventBS = new OldAgeArchivesAlter2EventBS();
/*  68 */     oldAgeArchivesAlter2DTO.setAaz308(aaz308);
/*  69 */     oldAgeArchivesAlter2EventBS.setOldAgeArchivesAlterDTO(oldAgeArchivesAlter2DTO);
/*  70 */     newArchivesAlterDTO.setAaz159(oldAgeArchivesAlter2EventBS.retriveAaz159());
/*  71 */     oldAgeArchivesAlter2EventBS.setArchivesAlterDTO(newArchivesAlterDTO);
/*  72 */     List<ArchivesAlterDetailDTO> ac60Items = oldAgeArchivesAlter2EventBS.compare();
/*     */ 
/*     */     
/*  75 */     if (oldAgeArchivesAlter2FormDTO.getTda001() != null && (oldAgeArchivesAlter2FormDTO.getTda001().equals("0") || oldAgeArchivesAlter2FormDTO.getTda001().equals("1"))) {
/*  76 */       HBSession sess = HBUtil.getHBSession();
/*  77 */       List<Ic10> li_ic10 = sess.createQuery("from Ic10 where aae140='10' and aac001=" + oldAgeArchivesAlter2FormDTO.getAac001()).list();
/*  78 */       if (li_ic10.size() > 0) {
/*  79 */         ((Ic10)li_ic10.get(0)).setTda001(oldAgeArchivesAlter2FormDTO.getTda001());
/*  80 */         sess.update(li_ic10.get(0));
/*     */       } 
/*     */     } 
/*     */     
/*  84 */     if (ac60Items.isEmpty()) {
/*  85 */       throw new AppException("浜哄憳淇℃伅鏃犱慨鏀癸紒");
/*     */     }
/*  87 */     oldAgeArchivesAlter2EventBS.setItems(ac60Items);
/*  88 */     oldAgeArchivesAlter2EventBS.save();
/*     */     
/*  90 */     PrintManager.addBillPrint("JX04210100", " ", "aac001 " + oldAgeArchivesAlter2FormDTO.getAac001(), true, 1);
/*     */     
/*  92 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 100 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 113 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\archivesalter2\ArchivesAlter2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

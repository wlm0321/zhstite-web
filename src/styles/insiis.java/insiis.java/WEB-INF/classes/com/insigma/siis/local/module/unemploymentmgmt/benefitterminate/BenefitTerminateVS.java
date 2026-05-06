/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.unemployment.bs.ArchivesQueryEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitTerminateEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPauseDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ 
/*     */ 
/*     */ public class BenefitTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Long retriveAac001(String ejc001) throws AppException {
/*  37 */     return (new ArchivesQueryEventBS()).retriveAac001(ejc001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public UnemploymentPauseDTO canChange(Long aac001) throws AppException {
/*  47 */     return (new BenefitTerminateEventBS()).canChange(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(BenefitChangeDTO benefitChangeDTO) throws AppException {
/*  57 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10005", "2");
/*  58 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*  59 */     Long aae002 = new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue());
/*  60 */     benefitChangeDTO.setAaz002(aaz002);
/*  61 */     benefitChangeDTO.setAaz308(aaz308);
/*  62 */     benefitChangeDTO.setAae002(aae002);
/*     */     
/*  64 */     Query queryAc60 = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('50')");
/*  65 */     queryAc60.setLong("aac001", benefitChangeDTO.getAac001().longValue());
/*  66 */     List<Ac60> Ac60Lst = queryAc60.list();
/*  67 */     if (!Ac60Lst.isEmpty()) {
/*  68 */       benefitChangeDTO.setAaz159(((Ac60)Ac60Lst.get(0)).getAaz159());
/*  69 */       benefitChangeDTO.setAaz001(((Ac60)Ac60Lst.get(0)).getAaz001());
/*     */     } else {
/*  71 */       throw new AppException("鍦ˋC60涓棤娉曟壘鍒颁汉鍛樺弬淇濆叧绯籌D");
/*     */     } 
/*  73 */     benefitChangeDTO.setEae003("50");
/*  74 */     benefitChangeDTO.setEac059("4003");
/*     */     
/*  76 */     BenefitTerminateEventBS benefitTerminateEventBS = new BenefitTerminateEventBS();
/*  77 */     benefitTerminateEventBS.setBenefitChangeDTO(benefitChangeDTO);
/*  78 */     benefitTerminateEventBS.save();
/*     */     
/*  80 */     AuditManager.addAudit(aaz002);
/*  81 */     PrintManager.addBillPrint("JX02010028", "", "YWRZID " + aaz002, true, 1);
/*     */     
/*  83 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  91 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 104 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitterminate\BenefitTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitrecover;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.unemployment.bs.BenefitRecoverEventBs;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitRecoverVS
/*     */   extends VSSupport
/*     */ {
/*     */   public UnemploymentPauseDTO canChange(Long aac001) throws AppException {
/*  41 */     return (new BenefitRecoverEventBs()).canChange(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(BenefitChangeDTO benefitChangeDTO) throws AppException {
/*  51 */     Long aaz002 = BusinessLogBS.initializeBusLog("J10004", "2");
/*  52 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*  53 */     Long aae002 = (new SysCal()).getPyym();
/*  54 */     benefitChangeDTO.setAaz002(aaz002);
/*  55 */     benefitChangeDTO.setAaz308(aaz308);
/*  56 */     benefitChangeDTO.setAae002(aae002);
/*     */     
/*  58 */     Long aaz159 = new Long(0L);
/*  59 */     Long aaz001 = new Long(0L);
/*     */     
/*  61 */     Query queryAc60 = HBUtil.getHBSession().createQuery(" from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('50')");
/*  62 */     queryAc60.setLong("aac001", benefitChangeDTO.getAac001().longValue());
/*  63 */     List<Ac60> Ac60Lst = queryAc60.list();
/*  64 */     if (!Ac60Lst.isEmpty()) {
/*     */       
/*  66 */       aaz159 = ((Ac60)Ac60Lst.get(0)).getAaz159();
/*  67 */       aaz001 = ((Ac60)Ac60Lst.get(0)).getAaz001();
/*     */     } else {
/*  69 */       throw new AppException("鍦ˋC60涓棤娉曟壘鍒颁汉鍛樺弬淇濆叧绯籌D");
/*     */     } 
/*  71 */     benefitChangeDTO.setAaz159(aaz159);
/*     */     
/*  73 */     Long aac001 = benefitChangeDTO.getAac001();
/*  74 */     benefitChangeDTO.setAaz159(aaz159);
/*  75 */     benefitChangeDTO.setAaz001(aaz001);
/*  76 */     benefitChangeDTO.setEae003("50");
/*  77 */     benefitChangeDTO.setEac059("4002");
/*     */     
/*  79 */     BenefitRecoverEventBs benefitRecoverEventBs = new BenefitRecoverEventBs();
/*  80 */     benefitRecoverEventBs.setBenefitChangeDTO(benefitChangeDTO);
/*  81 */     benefitRecoverEventBs.save();
/*  82 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  90 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 103 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitrecover\BenefitRecoverVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

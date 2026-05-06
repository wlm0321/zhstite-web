/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.benefitterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.medicalmgmt.blacklistmgmt.entity.Kc51;
/*     */ import com.insigma.siis.local.business.oldage.bs.HistoryPayInfoDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitterminateBS;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.benefitterminate.OldBenefitterminateForm;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class BenefitterminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  40 */     BenefitterminateBS benefitTerminateBS = new BenefitterminateBS();
/*  41 */     benefitTerminateBS.checkJoinInsurance(aac001);
/*     */     
/*  43 */     return benefitTerminateBS.loadBasicMessage(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<HistoryPayInfoDTO> retrieveHisPayInfo(Long aac001, Long eaz047) throws AppException {
/*  54 */     return (new AllAroundQueryBS()).retrieveHisPayInfo(aac001, eaz047);
/*     */   }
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
/*     */   public void save(OldBenefitterminateForm FormDTO) throws AppException {
/*  72 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20004", "2");
/*     */     
/*  74 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/*     */     
/*  76 */     SysCal syscal = new SysCal();
/*     */     
/*  78 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/*  79 */     BeanUtil.propertyCopy(FormDTO, benefitChangeDTO);
/*     */     
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  83 */     if ("800314".equals(benefitChangeDTO.getEac060())) {
/*  84 */       Query queryKc51 = sess.createQuery("from Kc51 a where a.aae100='1' and a.aae140='25' and a.aac001=:aac001 and to_char(sysdate,'yyyymmdd')>=aae030 and (to_char(sysdate,'yyyymmdd')<=aae031 or aae031 is null)");
/*  85 */       queryKc51.setLong("aac001", benefitChangeDTO.getAac001().longValue());
/*  86 */       List<Kc51> kc51List = queryKc51.list();
/*  87 */       if (kc51List.size() > 0) {
/*  88 */         ((Kc51)kc51List.get(0)).setAae031(Long.valueOf(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  89 */         ((Kc51)kc51List.get(0)).setAae013("灞呮皯鍏昏€侀珮榫勮€佷汉姝讳骸缁堟鏀粯缁堟");
/*  90 */         ((Kc51)kc51List.get(0)).setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  91 */         ((Kc51)kc51List.get(0)).setAae036(HBUtil.getSysdate());
/*  92 */         sess.update(kc51List.get(0));
/*  93 */         sess.flush();
/*     */       } 
/*     */     } 
/*     */     
/*  97 */     benefitChangeDTO.setAaz308(aaz308);
/*  98 */     benefitChangeDTO.setAaz002(aaz002);
/*  99 */     benefitChangeDTO.setAae002(syscal.getPyym());
/* 100 */     benefitChangeDTO.setEae003("12");
/* 101 */     benefitChangeDTO.setEac059("6003");
/* 102 */     benefitChangeDTO.setAae013("鏃犵即璐逛汉鍛樺緟閬囩粓姝?);
/* 103 */     benefitChangeDTO.setAaz159(new Long(0L));
/* 104 */     benefitChangeDTO.setAaz001(FormDTO.getAaz001());
/* 105 */     BenefitterminateBS benefitTerminateBS = new BenefitterminateBS();
/* 106 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */     
/* 108 */     benefitTerminateBS.save();
/*     */     
/* 110 */     AuditManager.addAudit(aaz002);
/*     */   }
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 124 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 132 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<String> findOther(Long aac001) throws AppException {
/* 143 */     BenefitterminateBS bs = new BenefitterminateBS();
/* 144 */     return bs.findOther(aac001);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\benefitterminate\BenefitterminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

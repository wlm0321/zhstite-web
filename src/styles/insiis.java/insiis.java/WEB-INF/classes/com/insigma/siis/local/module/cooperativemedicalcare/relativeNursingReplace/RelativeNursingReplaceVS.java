/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingReplace;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.RelativeNursingBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.RelativeNursingReplaceBS;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursing.RelativeNursingDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingReplace.RelativeNursingReplaceForm;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ public class RelativeNursingReplaceVS
/*     */   extends VSSupport
/*     */ {
/*  48 */   RelativeNursingReplaceBS bs = new RelativeNursingReplaceBS();
/*     */   
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  51 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */   
/*     */   public RelativeNursingDTO getPersonById(Long aac001) throws AppException {
/*  56 */     RelativeNursingBS bs = new RelativeNursingBS();
/*  57 */     return bs.getPersonById(aac001);
/*     */   }
/*     */ 
/*     */   
/*     */   public void checkdy(Long aac001) throws AppException {
/*  62 */     this.bs.checkdy(aac001);
/*     */   }
/*     */   public Long save(RelativeNursingReplaceForm dto) throws AppException {
/*  65 */     SysCal syscal = new SysCal();
/*  66 */     Long aaz002 = null;
/*  67 */     aaz002 = BusinessLogBS.initializeBusLog("N20033", "2");
/*  68 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC76");
/*  69 */     dto.setAaz002(aaz002);
/*  70 */     dto.setAaz308(aaz308);
/*  71 */     this.bs.save(dto);
/*     */ 
/*     */     
/*  74 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/*  75 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*  76 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/*  78 */     String aaa036 = "270001";
/*  79 */     Double aae019 = dto.getAae019();
/*  80 */     if (aae019 == null) {
/*  81 */       throw new AppException("搴旀敮浠橀噾棰濅笉鑳戒负绌?);
/*     */     }
/*  83 */     Double aae019_3 = Double.valueOf(dto.getAae019().doubleValue() / 300.0D);
/*  84 */     Long eac062 = Long.valueOf(aae019_3.longValue());
/*  85 */     Double eac063 = dto.getAae019();
/*  86 */     if (eac062 != null && eac063 != null && eac063.doubleValue() != 0.0D && eac063.doubleValue() != 0.0D) {
/*  87 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/*  88 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  89 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/*  90 */       onceBenefitItemDTO.setAaa036(aaa036);
/*  91 */       onceBenefitItemDTO.setAae019(aae019);
/*  92 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  93 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  94 */       onceBenefitItemDTO.setEac062(eac062);
/*  95 */       onceBenefitItemDTO.setEac063(eac063);
/*  96 */       onceBenefitList.add(onceBenefitItemDTO);
/*  97 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/*  99 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 100 */       HBSession sess = HBUtil.getHBSession();
/* 101 */       Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/* 102 */       query_ac02.setLong("aac001", dto.getAac001().longValue());
/* 103 */       query_ac02.setString("aae140", "20");
/* 104 */       List<Ac02> list = query_ac02.list();
/* 105 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac031='1'");
/* 106 */       query_ac20.setLong("aac001", dto.getAac001().longValue());
/* 107 */       query_ac20.setString("aae140", "20");
/* 108 */       List<Ac20> ac20list = query_ac20.list();
/* 109 */       if (list.size() == 0 || ac20list.size() == 0) {
/* 110 */         query_ac02.setLong("aac001", dto.getAac001().longValue());
/* 111 */         query_ac02.setString("aae140", "25");
/* 112 */         list = query_ac02.list();
/* 113 */         query_ac20.setLong("aac001", dto.getAac001().longValue());
/* 114 */         query_ac20.setString("aae140", "25");
/* 115 */         ac20list = query_ac20.list();
/*     */       } 
/* 117 */       if (list.size() == 0 || ac20list.size() == 0) {
/* 118 */         throw new AppException("璇ヤ汉鍛樻病鏈夊尰淇濋櫓绉?);
/*     */       }
/* 120 */       Ac02 ac02 = list.get(0);
/* 121 */       Ac20 ac20 = ac20list.get(0);
/* 122 */       BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 123 */       onceBenefitDTO.setAaz159(ac02.getAaz159());
/* 124 */       onceBenefitDTO.setAaz001(ac20.getAaz001());
/* 125 */       onceBenefitDTO.setEae003("27");
/* 126 */       onceBenefitDTO.setAaz308(aaz308_once);
/* 127 */       onceBenefitDTO.setEac046(eac063);
/* 128 */       onceBenefitDTO.setAaz002(aaz002);
/* 129 */       onceBenefitDTO.setAae002(syscal.getPyym());
/* 130 */       onceBenefitDTO.setAae008(dto.getAae008());
/* 131 */       onceBenefitDTO.setAae010(dto.getAae010());
/* 132 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 133 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */     
/* 137 */     AuditManager.addAudit(aaz002);
/* 138 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 146 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 162 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\relativeNursingReplace\RelativeNursingReplaceVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

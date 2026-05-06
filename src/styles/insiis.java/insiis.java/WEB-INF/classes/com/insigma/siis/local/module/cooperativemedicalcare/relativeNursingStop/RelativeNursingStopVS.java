/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingStop;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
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
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.Jcxx;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.RelativeNursingStopBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Ac75;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursingStop.RelativeNursingStopDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class RelativeNursingStopVS
/*     */   extends VSSupport
/*     */ {
/*  31 */   RelativeNursingStopBS bs = new RelativeNursingStopBS();
/*     */   public void checkdy(Long aac001) throws AppException {
/*  33 */     this.bs.checkdy(aac001);
/*     */   }
/*     */   public Ac75 getdy(Long aac001) throws AppException {
/*  36 */     return this.bs.getdy(aac001);
/*     */   }
/*     */   
/*     */   public List<Jcxx> getXx(String aae135) {
/*  40 */     return this.bs.getXx(aae135);
/*     */   }
/*     */   public Long save(RelativeNursingStopDTO dto) throws AppException {
/*  43 */     SysCal syscal = new SysCal();
/*  44 */     Long aaz002 = null;
/*  45 */     aaz002 = BusinessLogBS.initializeBusLog("N20033", "2");
/*  46 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC76");
/*  47 */     dto.setAaz002(aaz002);
/*  48 */     dto.setAaz308(aaz308);
/*  49 */     this.bs.save(dto);
/*     */ 
/*     */     
/*  52 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/*  53 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*  54 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/*  56 */     String aaa036 = "270001";
/*  57 */     Double aae019 = dto.getAae019();
/*  58 */     if (aae019 == null) {
/*  59 */       throw new AppException("搴旀敮浠橀噾棰濅笉鑳戒负绌?);
/*     */     }
/*  61 */     Double aae019_3 = Double.valueOf(dto.getAae019().doubleValue() / 300.0D);
/*  62 */     Long eac062 = Long.valueOf(aae019_3.longValue());
/*  63 */     Double eac063 = dto.getAae019();
/*  64 */     if (eac062 != null && eac063 != null && eac063.doubleValue() != 0.0D && eac063.doubleValue() != 0.0D) {
/*  65 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/*  66 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/*  67 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/*  68 */       onceBenefitItemDTO.setAaa036(aaa036);
/*  69 */       onceBenefitItemDTO.setAae019(aae019);
/*  70 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/*  71 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/*  72 */       onceBenefitItemDTO.setEac062(eac062);
/*  73 */       onceBenefitItemDTO.setEac063(eac063);
/*  74 */       onceBenefitList.add(onceBenefitItemDTO);
/*  75 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/*  77 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*  78 */       HBSession sess = HBUtil.getHBSession();
/*  79 */       Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  80 */       query_ac02.setLong("aac001", dto.getAac001().longValue());
/*  81 */       query_ac02.setString("aae140", "20");
/*  82 */       List<Ac02> list = query_ac02.list();
/*  83 */       Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac031='1'");
/*  84 */       query_ac20.setLong("aac001", dto.getAac001().longValue());
/*  85 */       query_ac20.setString("aae140", "20");
/*  86 */       List<Ac20> ac20list = query_ac20.list();
/*  87 */       if (list.size() == 0 || ac20list.size() == 0) {
/*  88 */         query_ac02.setLong("aac001", dto.getAac001().longValue());
/*  89 */         query_ac02.setString("aae140", "25");
/*  90 */         list = query_ac02.list();
/*  91 */         query_ac20.setLong("aac001", dto.getAac001().longValue());
/*  92 */         query_ac20.setString("aae140", "25");
/*  93 */         ac20list = query_ac20.list();
/*     */       } 
/*  95 */       if (list.size() == 0 || ac20list.size() == 0) {
/*  96 */         throw new AppException("璇ヤ汉鍛樻病鏈夊尰淇濋櫓绉?);
/*     */       }
/*  98 */       Ac02 ac02 = list.get(0);
/*  99 */       Ac20 ac20 = ac20list.get(0);
/* 100 */       BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 101 */       onceBenefitDTO.setAaz159(ac02.getAaz159());
/* 102 */       onceBenefitDTO.setAaz001(ac20.getAaz001());
/* 103 */       onceBenefitDTO.setEae003("27");
/* 104 */       onceBenefitDTO.setAaz308(aaz308_once);
/* 105 */       onceBenefitDTO.setEac046(eac063);
/* 106 */       onceBenefitDTO.setAaz002(aaz002);
/* 107 */       onceBenefitDTO.setAae002(syscal.getPyym());
/* 108 */       onceBenefitDTO.setAae008(dto.getAaf008());
/* 109 */       onceBenefitDTO.setAae010(dto.getAaf010());
/* 110 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 111 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */     
/* 115 */     AuditManager.addAudit(aaz002);
/* 116 */     PrintManager.addBillPrint("JX03020203", "", "aaz002 " + aaz002, true, 1);
/* 117 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 125 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 146 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\relativeNursingStop\RelativeNursingStopVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

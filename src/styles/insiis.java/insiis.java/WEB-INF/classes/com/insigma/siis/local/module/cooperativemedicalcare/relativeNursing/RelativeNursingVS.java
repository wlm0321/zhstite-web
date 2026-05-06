/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.relativeNursing;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.RelativeNursingBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountDTO;
/*     */ import com.insigma.siis.local.common.BankAccount.BankAccountPublic;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.relativeNursing.RelativeNursingDTO;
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
/*     */ public class RelativeNursingVS
/*     */   extends VSSupport
/*     */ {
/*     */   public BankAccountDTO getBankAcc(String aae136) throws AppException {
/*  46 */     return BankAccountPublic.getBankAcc(aae136);
/*     */   }
/*     */ 
/*     */   
/*     */   public RelativeNursingDTO getPersonById(Long aac001) throws AppException {
/*  51 */     RelativeNursingBS bs = new RelativeNursingBS();
/*  52 */     return bs.getPersonById(aac001);
/*     */   }
/*     */   
/*     */   public String checkSame(Long aac001) throws AppException {
/*  56 */     return (new RelativeNursingBS()).checkSame(aac001);
/*     */   }
/*     */   public Long save(RelativeNursingDTO dto) throws AppException {
/*  59 */     SysCal syscal = new SysCal();
/*  60 */     Long aaz002 = null;
/*  61 */     aaz002 = BusinessLogBS.initializeBusLog("N20032", "2");
/*  62 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "AC75");
/*  63 */     Long aac001 = dto.getAac001();
/*  64 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  65 */     HBSession sess = HBUtil.getHBSession();
/*  66 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac008='1'");
/*  67 */     query_ac02.setLong("aac001", aac001.longValue());
/*  68 */     query_ac02.setString("aae140", "20");
/*  69 */     List<Ac02> list = query_ac02.list();
/*  70 */     Query query_ac20 = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aae140=:aae140 and a.aac031='1'");
/*  71 */     query_ac20.setLong("aac001", aac001.longValue());
/*  72 */     query_ac20.setString("aae140", "20");
/*  73 */     List<Ac20> ac20list = query_ac20.list();
/*  74 */     if (list.size() == 0 || ac20list.size() == 0) {
/*  75 */       query_ac02.setLong("aac001", aac001.longValue());
/*  76 */       query_ac02.setString("aae140", "25");
/*  77 */       list = query_ac02.list();
/*  78 */       query_ac20.setLong("aac001", aac001.longValue());
/*  79 */       query_ac20.setString("aae140", "25");
/*  80 */       ac20list = query_ac20.list();
/*     */     } 
/*  82 */     if (list.size() == 0 || ac20list.size() == 0) {
/*  83 */       throw new AppException("璇ヤ汉鍛樻病鏈夊尰淇濋櫓绉?);
/*     */     }
/*  85 */     Ac02 ac02 = list.get(0);
/*  86 */     Ac20 ac20 = ac20list.get(0);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  92 */     dto.setAaz159(ac02.getAaz159());
/*  93 */     dto.setAaz308(aaz308);
/*  94 */     dto.setAae002(syscal.getPyym());
/*  95 */     dto.setAaz002(aaz002);
/*  96 */     dto.setAaz001(ac20.getAaz001());
/*  97 */     RelativeNursingBS bs = new RelativeNursingBS();
/*  98 */     RelationDTO relationDTO = new RelationDTO();
/*  99 */     BeanUtil.propertyCopy(dto, relationDTO);
/* 100 */     bs.setRelationDTO(relationDTO);
/* 101 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 102 */     BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 103 */     benefitConfirmItemDTO.setAaz308(aaz308);
/* 104 */     benefitConfirmItemDTO.setAaa036("270001");
/* 105 */     benefitConfirmItemDTO.setAae019(dto.getEnc015());
/* 106 */     ac73ItemLst.add(benefitConfirmItemDTO);
/* 107 */     bs.setAc73ItemLst(ac73ItemLst);
/* 108 */     bs.save(dto);
/*     */ 
/*     */     
/* 111 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 112 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 113 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */     
/* 115 */     String aaa036 = "270001";
/* 116 */     Double aae019 = dto.getEnc015();
/* 117 */     Long eac062 = dto.getEnc016();
/* 118 */     Double eac063 = dto.getEnc017();
/* 119 */     if (eac062 != null && eac063 != null && eac062.longValue() != 0L && eac063.doubleValue() != 0.0D) {
/* 120 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 121 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 122 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 123 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 124 */       onceBenefitItemDTO.setAae019(aae019);
/* 125 */       onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 126 */       onceBenefitItemDTO.setAae042(syscal.getPjym());
/* 127 */       onceBenefitItemDTO.setEac062(eac062);
/* 128 */       onceBenefitItemDTO.setEac063(eac063);
/* 129 */       onceBenefitList.add(onceBenefitItemDTO);
/* 130 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */       
/* 132 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/*     */ 
/*     */       
/* 135 */       BeanUtil.propertyCopy(dto, onceBenefitDTO);
/* 136 */       onceBenefitDTO.setAaz001(ac20.getAaz001());
/* 137 */       onceBenefitDTO.setEae003("27");
/* 138 */       onceBenefitDTO.setAaz308(aaz308_once);
/* 139 */       onceBenefitDTO.setEac046(eac063);
/* 140 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 141 */       onceBenefitEventBS.save();
/*     */     } 
/*     */ 
/*     */     
/* 145 */     AuditManager.addAudit(aaz002);
/* 146 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 154 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 174 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\relativeNursing\RelativeNursingVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

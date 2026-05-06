/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.entergovbenefitverify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPayBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FixBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmSyzrDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterGovBenefitVerifyBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class EnterGovBenefitVerifyVS
/*     */   extends VSSupport
/*     */ {
/*     */   public RetireAdminAuditDTO canEnjoyVerifyBenefit(Long aac001) throws AppException {
/*  39 */     return (new EnterGovBenefitVerifyBS()).canEnjoyVerifyBenefit(aac001);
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
/*     */   public Long save(EnterbenefitConfirmDTO enterbenefitConfirmDTO) throws AppException {
/*  52 */     EnterGovBenefitVerifyBS enterGovBenefitVerifyBS = new EnterGovBenefitVerifyBS();
/*  53 */     AcceptConfirmSyzrDTO acceptConfirmSyzrDTO = enterGovBenefitVerifyBS
/*  54 */       .loadIC11(enterbenefitConfirmDTO.getAac001(), enterbenefitConfirmDTO.getAae140());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  62 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10030", "2");
/*  63 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "IC09");
/*     */     
/*  65 */     SysCal syscal = new SysCal();
/*     */     
/*  67 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  68 */     PeopleInsuranceDTO personelDto = personnelCollectBS
/*  69 */       .getPersonInsureInfoByStatus1(enterbenefitConfirmDTO.getAac001(), acceptConfirmSyzrDTO.getAae140s());
/*     */ 
/*     */     
/*  72 */     double eic010 = acceptConfirmSyzrDTO.getEic010().doubleValue();
/*  73 */     acceptConfirmSyzrDTO.setEic010(null);
/*     */     
/*  75 */     AcceptConfirmDTO ic09DTO = new AcceptConfirmDTO();
/*  76 */     BeanUtil.propertyCopy(acceptConfirmSyzrDTO, ic09DTO);
/*  77 */     ic09DTO.setAaz308(aaz308);
/*  78 */     ic09DTO.setAae002(syscal.getPyym());
/*  79 */     ic09DTO.setAaz002(aaz002);
/*  80 */     ic09DTO.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*  81 */     ic09DTO.setAae199(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*  82 */     ic09DTO.setAaz159(personelDto.getAaz159());
/*  83 */     ic09DTO.setAae140(acceptConfirmSyzrDTO.getAae140s());
/*     */     
/*  85 */     if (enterbenefitConfirmDTO.getAae140().equals("11")) {
/*  86 */       ic09DTO.setAic165(acceptConfirmSyzrDTO.getAic165s());
/*  87 */       ic09DTO.setEic009(Double.valueOf(eic010));
/*  88 */       ic09DTO.setAic166(acceptConfirmSyzrDTO.getAic169());
/*  89 */       ic09DTO.setAic167(acceptConfirmSyzrDTO.getAic167s());
/*  90 */       ic09DTO.setEac062(acceptConfirmSyzrDTO.getEac066());
/*  91 */       ic09DTO.setEac063(acceptConfirmSyzrDTO.getEac067());
/*     */     } 
/*     */     
/*  94 */     enterGovBenefitVerifyBS.setIc09DTO(ic09DTO);
/*     */     
/*  96 */     RelationDTO relationDTO = new RelationDTO();
/*  97 */     BeanUtil.propertyCopy(acceptConfirmSyzrDTO, relationDTO);
/*  98 */     relationDTO.setAaz308(aaz308);
/*  99 */     enterGovBenefitVerifyBS.setRelationDTO(relationDTO);
/* 100 */     enterGovBenefitVerifyBS.setAc73ItemLst(acceptConfirmSyzrDTO.getAc73Item());
/* 101 */     enterGovBenefitVerifyBS.save();
/*     */     
/* 103 */     List<String> aaa036Lst = new ArrayList<String>();
/* 104 */     for (BenefitConfirmItemDTO dto : acceptConfirmSyzrDTO.getAc73Item()) {
/* 105 */       aaa036Lst.add(dto.getAaa036());
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 110 */     Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/* 111 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 112 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 113 */     for (int i = 0; i < acceptConfirmSyzrDTO.getAc73Item().size(); i++) {
/* 114 */       String aaa036 = ((BenefitConfirmItemDTO)acceptConfirmSyzrDTO.getAc73Item().get(i)).getAaa036();
/* 115 */       Double aae019 = ((BenefitConfirmItemDTO)acceptConfirmSyzrDTO.getAc73Item().get(i)).getAae019();
/* 116 */       BenefitItemDTO benefitItemDTO = BenefitPayBS.getFixBenefitItem(aaa036);
/* 117 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 118 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 119 */       onceBenefitItemDTO.setAaa036(aaa036);
/* 120 */       onceBenefitItemDTO.setAae019(aae019);
/* 121 */       if (benefitItemDTO.getEae004().equals("1")) {
/* 122 */         onceBenefitItemDTO.setAae041(syscal.getPjym());
/* 123 */         onceBenefitItemDTO.setAae042(syscal.getPjym());
/*     */       } 
/*     */       
/* 126 */       if (benefitItemDTO.getEae004().equals("0")) {
/* 127 */         if ((aaa036.equals("119064") || aaa036.equals("119065") || aaa036.equals("105041") || aaa036.equals("105042")) && ic09DTO.getEae007().longValue() < 201101L) {
/* 128 */           onceBenefitItemDTO.setAae041(Long.valueOf(201101L));
/*     */         } else {
/* 130 */           onceBenefitItemDTO.setAae041(ic09DTO.getEae007());
/*     */         } 
/*     */       }
/*     */       
/* 134 */       onceBenefitItemDTO.setEac062(ic09DTO.getEac062());
/* 135 */       Double eac062 = new Double(ic09DTO.getEac062().longValue());
/* 136 */       onceBenefitItemDTO.setEac063(Double.valueOf(Arith.mul(ic09DTO.getEac063().doubleValue(), eac062.doubleValue())));
/* 137 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 140 */     List<FixBenefitItemDTO> oldLst = BenefitPayBS.retrieveHistoryItems(enterbenefitConfirmDTO.getAac001(), enterbenefitConfirmDTO.getAae140());
/* 141 */     int flag = 0;
/* 142 */     List<FixBenefitItemDTO> aae019Lst = new ArrayList<FixBenefitItemDTO>(); int j;
/* 143 */     for (j = 0; j < oldLst.size(); j++) {
/* 144 */       String aaa036 = ((FixBenefitItemDTO)oldLst.get(j)).getAaa036();
/* 145 */       if (aaa036.equals("111012") || aaa036.equals("111014") || aaa036.equals("101010") || aaa036.equals("101020") || 
/* 146 */         aaa036.equals("101030") || aaa036.equals("101040") || aaa036.equals("101050") || aaa036.equals("111042") || aaa036.equals("101060") || (
/* 147 */         ic09DTO.getAic161().equals("26") && aaa036.equals("101339"))) {
/* 148 */         flag = 0;
/* 149 */         for (int k = 0; k < aaa036Lst.size(); k++) {
/* 150 */           if (aaa036.equals(aaa036Lst.get(k))) {
/* 151 */             flag = 1;
/*     */           }
/*     */         } 
/* 154 */         if (flag == 0) {
/* 155 */           aae019Lst.add(oldLst.get(j));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 160 */     for (j = 0; j < aae019Lst.size(); j++) {
/* 161 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 162 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/* 163 */       onceBenefitItemDTO.setAaa036(((FixBenefitItemDTO)aae019Lst.get(j)).getAaa036());
/* 164 */       onceBenefitItemDTO.setAae019(new Double(0.0D));
/* 165 */       onceBenefitItemDTO.setAae041(ic09DTO.getEae007());
/* 166 */       onceBenefitItemDTO.setEac062(new Long(0L));
/* 167 */       onceBenefitItemDTO.setEac063(new Double(0.0D));
/* 168 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/*     */     
/* 171 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */     
/* 173 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 174 */     BeanUtil.propertyCopy(ic09DTO, onceBenefitDTO);
/* 175 */     BeanUtil.propertyCopy(relationDTO, onceBenefitDTO);
/* 176 */     onceBenefitDTO.setAaz001(ic09DTO.getAae199());
/* 177 */     onceBenefitDTO.setEae003(acceptConfirmSyzrDTO.getAae140s());
/* 178 */     onceBenefitDTO.setAaz308(aaz308_once);
/* 179 */     onceBenefitDTO.setEac046(ic09DTO.getEac063());
/* 180 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 181 */     onceBenefitEventBS.save();
/*     */     
/* 183 */     AuditManager.addAudit(aaz002);
/* 184 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 192 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 209 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\entergovbenefitverify\EnterGovBenefitVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

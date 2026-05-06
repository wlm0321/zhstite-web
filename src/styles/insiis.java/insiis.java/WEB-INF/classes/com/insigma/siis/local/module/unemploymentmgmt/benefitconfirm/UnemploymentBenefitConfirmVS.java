/*     */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.benefitconfirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.CalcUnemploymentBenefitOutDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBenefitConfirmEventBS;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBenefitDTO;
/*     */ import com.insigma.siis.local.business.unemployment.entity.Jc22;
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
/*     */ public class UnemploymentBenefitConfirmVS
/*     */   extends VSSupport
/*     */ {
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentCheck(Long aac001) throws AppException {
/*  44 */     UnemploymentBenefitConfirmEventBS bs = new UnemploymentBenefitConfirmEventBS();
/*  45 */     return bs.calcUnemploymentCheck(aac001);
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
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentBenefit(Long aac001, Long ajc092, Long ajc059, Long ejc006) throws AppException {
/*  58 */     return (new UnemploymentBenefitConfirmEventBS()).calcUnemploymentBenefit(aac001, ajc092, ajc059, ejc006);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CalcUnemploymentBenefitOutDTO calcUnemploymentBenefit1(Long aac001, Long ajc092, Long ajc059, Long ejc006, String eje002) throws AppException {
/*  65 */     return (new UnemploymentBenefitConfirmEventBS()).calcUnemploymentBenefit1(aac001, ajc092, ajc059, ejc006, eje002);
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
/*     */   public Long save(UnemploymentBenefitDTO unemploymentBenefitdto) throws AppException {
/*  80 */     String aaa121 = "J10002";
/*  81 */     String bus_Type = "2";
/*  82 */     String aaz309 = "JC22";
/*     */     
/*  84 */     UnemploymentBenefitConfirmEventBS bs = new UnemploymentBenefitConfirmEventBS();
/*  85 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, bus_Type);
/*  86 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, aaz309);
/*     */     
/*  88 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*  89 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfo(unemploymentBenefitdto.getAac001(), "50");
/*     */     
/*  91 */     SysCal syscal = new SysCal();
/*  92 */     unemploymentBenefitdto.setAaz308(aaz308);
/*  93 */     unemploymentBenefitdto.setAaz002(aaz002);
/*     */     
/*  95 */     unemploymentBenefitdto.setAae002(syscal.getOpym());
/*  96 */     unemploymentBenefitdto.setAaz001(((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001());
/*  97 */     unemploymentBenefitdto.setEjc001(bs.queryEjc001(unemploymentBenefitdto.getAac001()));
/*  98 */     unemploymentBenefitdto.setAaz159(personelDto.getAaz159());
/*  99 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 100 */     BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 101 */     benefitConfirmItemDTO.setAaa036("500001");
/* 102 */     benefitConfirmItemDTO.setAae019(unemploymentBenefitdto.getAjc151());
/* 103 */     benefitConfirmItemDTO.setAaz308(aaz308);
/* 104 */     ac73ItemLst.add(benefitConfirmItemDTO);
/* 105 */     BenefitConfirmItemDTO ajc076BenefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 106 */     ajc076BenefitConfirmItemDTO.setAaa036("500002");
/* 107 */     ajc076BenefitConfirmItemDTO.setAae019(unemploymentBenefitdto.getAjc076());
/* 108 */     ajc076BenefitConfirmItemDTO.setAaz308(aaz308);
/* 109 */     ac73ItemLst.add(ajc076BenefitConfirmItemDTO);
/* 110 */     RelationDTO relationDTO = new RelationDTO();
/* 111 */     BeanUtil.propertyCopy(unemploymentBenefitdto, relationDTO);
/* 112 */     bs.setUnemploymentBenefitDTO(unemploymentBenefitdto);
/* 113 */     bs.setAc73ItemLst(ac73ItemLst);
/* 114 */     bs.setRelationDTO(relationDTO);
/* 115 */     bs.save();
/* 116 */     if (unemploymentBenefitdto.getEje002().equals("1")) {
/*     */ 
/*     */       
/* 119 */       List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/*     */ 
/*     */       
/* 122 */       Long month = unemploymentBenefitdto.getAjc097();
/*     */       
/* 124 */       Double money = Double.valueOf(unemploymentBenefitdto.getAjc151().doubleValue() + 
/* 125 */           unemploymentBenefitdto.getAjc076().doubleValue());
/*     */       
/* 127 */       Long aaz308_once = BusinessLogBS.initializeBusEvent(aaz002, "ACD1");
/*     */       
/* 129 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 130 */       onceBenefitItemDTO.setAaz308(aaz308_once);
/*     */       
/* 132 */       onceBenefitItemDTO.setAaa036("500001");
/* 133 */       onceBenefitItemDTO.setAae019(unemploymentBenefitdto.getAjc151());
/*     */       
/* 135 */       onceBenefitItemDTO.setAae041(unemploymentBenefitdto.getEae007());
/*     */       
/* 137 */       onceBenefitItemDTO.setAae042(unemploymentBenefitdto.getEae008());
/*     */       
/* 139 */       onceBenefitItemDTO.setEac062(month);
/* 140 */       onceBenefitItemDTO.setEac063(Double.valueOf(month.longValue() * unemploymentBenefitdto.getAjc151().doubleValue()));
/* 141 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */       
/* 143 */       OnceBenefitItemDTO onceBenefitItemDTO1 = new OnceBenefitItemDTO();
/* 144 */       onceBenefitItemDTO1.setAaz308(aaz308_once);
/*     */       
/* 146 */       onceBenefitItemDTO1.setAaa036("500002");
/* 147 */       onceBenefitItemDTO1.setAae019(unemploymentBenefitdto.getAjc076());
/*     */       
/* 149 */       onceBenefitItemDTO1.setAae041(unemploymentBenefitdto.getEae007());
/*     */       
/* 151 */       onceBenefitItemDTO1.setAae042(unemploymentBenefitdto.getEae008());
/*     */       
/* 153 */       onceBenefitItemDTO1.setEac062(month);
/* 154 */       onceBenefitItemDTO1.setEac063(Double.valueOf(month.longValue() * unemploymentBenefitdto.getAjc076().doubleValue()));
/* 155 */       onceBenefitList.add(onceBenefitItemDTO1);
/*     */ 
/*     */       
/* 158 */       OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/* 159 */       onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */       
/* 162 */       OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 163 */       BeanUtil.propertyCopy(unemploymentBenefitdto, onceBenefitDTO);
/* 164 */       onceBenefitDTO.setAaz308(aaz308_once);
/* 165 */       onceBenefitDTO.setEae003("50");
/* 166 */       onceBenefitDTO.setEac046(Double.valueOf(money.doubleValue() * month.longValue()));
/* 167 */       onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/* 168 */       onceBenefitEventBS.save();
/*     */     } 
/*     */     
/* 171 */     HBSession sess = HBUtil.getHBSession();
/* 172 */     String hql = "from Jc22 a where a.aac001=:aac001";
/* 173 */     Query query = sess.createQuery(hql);
/* 174 */     query.setLong("aac001", unemploymentBenefitdto.getAac001().longValue());
/* 175 */     Jc22 jc22 = (Jc22)query.uniqueResult();
/*     */     
/* 177 */     if (jc22.getEje002().equals("1")) {
/* 178 */       PrintManager.addBillPrint("JX02010018", "", "YWRZID " + aaz002, true, 1);
/*     */     } else {
/* 180 */       PrintManager.addBillPrint("JX02010019", "", "YWRZID " + aaz002, true, 1);
/* 181 */       PrintManager.addBillPrint("JX02010020", "", "YWRZID " + aaz002, true, 2);
/*     */     } 
/* 183 */     AuditManager.addAudit(aaz002);
/*     */     
/* 185 */     return aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 195 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 210 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\benefitconfirm\UnemploymentBenefitConfirmVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

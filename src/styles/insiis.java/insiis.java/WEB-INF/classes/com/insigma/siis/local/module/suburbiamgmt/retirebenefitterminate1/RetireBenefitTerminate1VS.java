/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.retirebenefitterminate1;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.OnceBenefitItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOtherOncePayItemDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitTerminateDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.RetireBenefitTerminate1BS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Icn2;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.retirebenefitterminate1.SuburRetireTerminate1FormDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class RetireBenefitTerminate1VS
/*     */   extends VSSupport
/*     */ {
/*     */   public String checkJubaoArrears(Long aac001) {
/*  46 */     HBSession sess = HBUtil.getHBSession();
/*  47 */     List<Icn2> li_icn2 = sess.createQuery("from Icn2 where aae140=12 and aac001=" + aac001).list();
/*  48 */     List<Ac43> li_ac43 = sess.createQuery("from Ac43 where aae140='12' and aae003>201800 and aae003<201813 and aae078='1' and aac001=" + aac001).list();
/*  49 */     String tip = "";
/*  50 */     if ((li_ac43.size() == 0 || li_ac43.isEmpty()) && (li_icn2.size() == 0 || li_icn2.isEmpty())) {
/*  51 */       tip = "璇ヤ汉2018骞村眳淇濇湭浜よ垂涓旀湭閫€浼?;
/*     */     }
/*  53 */     if ((li_ac43.size() == 0 || li_ac43.isEmpty()) && (li_icn2.size() != 0 || !li_icn2.isEmpty())) {
/*  54 */       tip = "璇ヤ汉2018骞村眳淇濇湭浜よ垂宸查€€浼?;
/*     */     }
/*  56 */     List<Ac60> li_ac60 = sess.createQuery("from Ac60 where aac001=" + aac001 + " and eae003='14' and aae116='0' ").list();
/*  57 */     if (li_ac60.size() > 0) {
/*  58 */       tip = String.valueOf(tip) + ";璇ヤ汉鍛樺瓨鍦ㄥ啘淇濆緟閬?;
/*     */     }
/*  60 */     return tip;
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
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/*  73 */     RetireBenefitTerminate1BS benefitTerminateBS = new RetireBenefitTerminate1BS();
/*  74 */     benefitTerminateBS.checkJoinInsurance(aac001);
/*     */     
/*  76 */     return benefitTerminateBS.loadBasicMessage(aac001);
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
/*     */   public BenefitTerminateDTO calculateBenefit(Long aac001, Long aaz159, Long eac061) throws AppException {
/*  90 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/*  91 */     benefitChangedDTO.setAac001(aac001);
/*  92 */     benefitChangedDTO.setAaz159(aaz159);
/*  93 */     benefitChangedDTO.setEac061(eac061);
/*     */     
/*  95 */     RetireBenefitTerminate1BS benefitTerminateBS = new RetireBenefitTerminate1BS();
/*  96 */     return benefitTerminateBS.calculateBenefit(benefitChangedDTO);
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
/*     */   public Long save(SuburRetireTerminate1FormDTO benefitTerminateFormDTO) throws AppException {
/* 111 */     Long aaz002 = BusinessLogBS.initializeBusLog("T20025", "2");
/*     */     
/* 113 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD7");
/* 114 */     Long aaz308s = BusinessLogBS.initializeBusEvent(aaz002, "IC06");
/*     */     
/* 116 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/* 119 */     BenefitChangeDTO benefitChangeDTO = new BenefitChangeDTO();
/* 120 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitChangeDTO);
/*     */     
/* 122 */     benefitChangeDTO.setAaz308s(aaz308s);
/* 123 */     benefitChangeDTO.setAaz308(aaz308);
/* 124 */     benefitChangeDTO.setAaz002(aaz002);
/* 125 */     benefitChangeDTO.setAae002(syscal.getPyym());
/* 126 */     benefitChangeDTO.setEae003("12");
/* 127 */     benefitChangeDTO.setEac059("6003");
/* 128 */     benefitChangeDTO.setEac046(Double.valueOf(benefitTerminateFormDTO.getEac046sss().doubleValue() * -1.0D));
/*     */ 
/*     */ 
/*     */     
/* 132 */     RetireBenefitTerminate1BS benefitTerminateBS = new RetireBenefitTerminate1BS();
/* 133 */     benefitTerminateBS.setBenefitChangeDTO(benefitChangeDTO);
/*     */ 
/*     */     
/* 136 */     BenefitTerminateDTO benefitTerminateSaveDTO = new BenefitTerminateDTO();
/* 137 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, benefitTerminateSaveDTO);
/* 138 */     benefitTerminateSaveDTO.setAaz308s(aaz308s);
/* 139 */     benefitTerminateSaveDTO.setAaz308(aaz308);
/* 140 */     benefitTerminateSaveDTO.setAaz002(aaz002);
/* 141 */     benefitTerminateSaveDTO.setAae002(syscal.getPyym());
/* 142 */     benefitTerminateSaveDTO.setAae140("12");
/* 143 */     benefitTerminateSaveDTO.setEac070("2");
/*     */     
/* 145 */     benefitTerminateBS.setBenefitTerminateSaveDTO(benefitTerminateSaveDTO);
/*     */ 
/*     */ 
/*     */     
/* 149 */     BenefitOtherOncePayItemDTO items = new BenefitOtherOncePayItemDTO();
/* 150 */     BeanUtil.propertyCopy(benefitTerminateFormDTO, items);
/* 151 */     items.setAaz308(benefitTerminateSaveDTO.getAaz308s());
/* 152 */     benefitTerminateBS.setItem(items);
/*     */     
/* 154 */     List<String> aaa036Lst = new ArrayList<String>();
/*     */     
/* 156 */     List<BenefitConfirmItemDTO> ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 157 */     if (benefitTerminateFormDTO.getAac013().equals("2")) {
/*     */       
/* 159 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 160 */       benefitConfirmItemDTO.setAaz308(aaz308s);
/* 161 */       benefitConfirmItemDTO.setAaa036("122589");
/* 162 */       benefitConfirmItemDTO.setAae019(Double.valueOf(benefitTerminateFormDTO.getEic005sss().doubleValue() * -1.0D));
/* 163 */       ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       
/* 165 */       BenefitConfirmItemDTO benefitConfirmItemDTO1 = new BenefitConfirmItemDTO();
/* 166 */       benefitConfirmItemDTO1.setAaz308(aaz308s);
/* 167 */       benefitConfirmItemDTO1.setAaa036("122591");
/* 168 */       benefitConfirmItemDTO1.setAae019(Double.valueOf(benefitTerminateFormDTO.getEic006sss().doubleValue() * -1.0D));
/* 169 */       ac73ItemLst.add(benefitConfirmItemDTO1);
/*     */     }
/* 171 */     else if (benefitTerminateFormDTO.getAac013().equals("3")) {
/*     */       
/* 173 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 174 */       benefitConfirmItemDTO.setAaz308(aaz308s);
/* 175 */       benefitConfirmItemDTO.setAaa036("122590");
/* 176 */       benefitConfirmItemDTO.setAae019(Double.valueOf(benefitTerminateFormDTO.getEic005sss().doubleValue() * -1.0D));
/* 177 */       ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       
/* 179 */       BenefitConfirmItemDTO benefitConfirmItemDTO1 = new BenefitConfirmItemDTO();
/* 180 */       benefitConfirmItemDTO1.setAaz308(aaz308s);
/* 181 */       benefitConfirmItemDTO1.setAaa036("122592");
/* 182 */       benefitConfirmItemDTO1.setAae019(Double.valueOf(benefitTerminateFormDTO.getEic006sss().doubleValue() * -1.0D));
/* 183 */       ac73ItemLst.add(benefitConfirmItemDTO1);
/*     */     } else {
/*     */       
/* 186 */       throw new AppException("璇ヤ汉鍛樻埛绫嶅嚭閿?");
/*     */     } 
/* 188 */     benefitTerminateBS.setAc73ItemLst(ac73ItemLst);
/*     */     
/* 190 */     benefitTerminateBS.save();
/*     */ 
/*     */     
/* 193 */     long one_benefit_aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ACD1").longValue();
/* 194 */     OnceBenefitEventBS onceBenefitEventBS = new OnceBenefitEventBS();
/*     */     
/* 196 */     OnceBenefitDTO onceBenefitDTO = new OnceBenefitDTO();
/* 197 */     CopyIgnoreProperty.copy(benefitChangeDTO, onceBenefitDTO);
/* 198 */     CopyIgnoreProperty.copy(items, onceBenefitDTO);
/* 199 */     onceBenefitDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 200 */     onceBenefitDTO.setEae003("12");
/* 201 */     onceBenefitEventBS.setOnceBenefitDTO(onceBenefitDTO);
/*     */ 
/*     */ 
/*     */     
/* 205 */     List<OnceBenefitItemDTO> onceBenefitList = new ArrayList<OnceBenefitItemDTO>();
/* 206 */     for (int i = 0; i < ac73ItemLst.size(); i++) {
/* 207 */       OnceBenefitItemDTO onceBenefitItemDTO = new OnceBenefitItemDTO();
/* 208 */       onceBenefitItemDTO.setAaz308(Long.valueOf(one_benefit_aaz308));
/* 209 */       onceBenefitItemDTO.setAaa036(((BenefitConfirmItemDTO)ac73ItemLst.get(i)).getAaa036());
/* 210 */       onceBenefitItemDTO.setAae019(((BenefitConfirmItemDTO)ac73ItemLst.get(i)).getAae019());
/* 211 */       onceBenefitItemDTO.setAaa037("221鏂囦欢璐㈠姟鏀跺洖");
/* 212 */       onceBenefitItemDTO.setAae041(syscal.getPyym());
/* 213 */       onceBenefitItemDTO.setAae042(syscal.getPyym());
/* 214 */       onceBenefitItemDTO.setEac062(new Long(1L));
/* 215 */       onceBenefitItemDTO.setEac063(((BenefitConfirmItemDTO)ac73ItemLst.get(i)).getAae019());
/* 216 */       onceBenefitList.add(onceBenefitItemDTO);
/*     */     } 
/* 218 */     onceBenefitEventBS.setItems(onceBenefitList);
/*     */ 
/*     */     
/* 221 */     onceBenefitEventBS.save();
/*     */ 
/*     */ 
/*     */     
/* 225 */     AuditManager.addAudit(aaz002);
/*     */ 
/*     */     
/* 228 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 241 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 255 */     RetireBenefitTerminate1BS benefitTerminateBS1 = new RetireBenefitTerminate1BS();
/* 256 */     benefitTerminateBS1.updateac38(aaz002);
/* 257 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\retirebenefitterminate1\RetireBenefitTerminate1VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

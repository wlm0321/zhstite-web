/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic12;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitConfirmItemInfoChangeBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePayBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeBenefitCalcBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RecalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa1;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic08;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic20;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterPauseBenefitConfirmBS extends BSSupport implements IEvent {
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private List<AcceptItemsDTO> iaa2ItemLst;
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/*  53 */     return this.ic09DTO;
/*     */   }
/*     */   private RelationDTO relationDTO; private BenefitOncePaySaveDTO benefitOncePaySaveDTO; private BenefitChangeDTO benefitChangeDTO;
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/*  57 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  61 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  65 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */   
/*     */   public List<AcceptItemsDTO> getIaa2ItemLst() {
/*  69 */     return this.iaa2ItemLst;
/*     */   }
/*     */   
/*     */   public void setIaa2ItemLst(List<AcceptItemsDTO> iaa2ItemLst) {
/*  73 */     this.iaa2ItemLst = iaa2ItemLst;
/*     */   }
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/*  77 */     return this.relationDTO;
/*     */   }
/*     */   
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/*  81 */     this.relationDTO = relationDTO;
/*     */   }
/*     */   
/*     */   public BenefitOncePaySaveDTO getBenefitOncePaySaveDTO() {
/*  85 */     return this.benefitOncePaySaveDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitOncePaySaveDTO(BenefitOncePaySaveDTO benefitOncePaySaveDTO) {
/*  89 */     this.benefitOncePaySaveDTO = benefitOncePaySaveDTO;
/*     */   }
/*     */   
/*     */   public BenefitChangeDTO getBenefitChangeDTO() {
/*  93 */     return this.benefitChangeDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitChangeDTO(BenefitChangeDTO benefitChangeDTO) {
/*  97 */     this.benefitChangeDTO = benefitChangeDTO;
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
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001) throws Exception {
/* 109 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 112 */     List<Ic09> ic09List = sess.createQuery("from Ic09 a where a.aac001=:aac001 and a.aae140='10' and a.eie001='1'").setLong("aac001", aac001.longValue()).list();
/* 113 */     if (ic09List.size() > 0) {
/* 114 */       List<Ic09> list = sess.createQuery("from Ic09 a where a.aac001=:aac001 and a.aae140='10' and a.eie001='0' order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/* 115 */       if (list.size() > 0) {
/* 116 */         Long aaz002 = ((Ic09)ic09List.get(0)).getAaz002();
/* 117 */         Ae02 ae02 = (Ae02)sess.get(Ae02.class, aaz002);
/* 118 */         if (ae02 != null && ae02.getAae016().equals("0")) {
/* 119 */           throw new AppException("璇ヤ汉鍛樺凡缁忛噸鏂拌鍙戯紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */         }
/* 121 */         throw new AppException("璇ヤ汉鍛樼粡閲嶆柊璁″彂锛?);
/*     */       } 
/*     */       
/* 124 */       List<Ac60> list_ac60 = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='10' and a.aae116 in ('2')").setLong("aac001", aac001.longValue()).list();
/* 125 */       if (list_ac60.isEmpty()) {
/* 126 */         throw new AppException("璇ヤ汉鍛樹笉鏄粓姝㈠彂鏀剧姸鎬侊紒");
/*     */       }
/*     */     } else {
/*     */       
/* 130 */       throw new AppException("璇ヤ汉鍛樻湭棰勫彂杩囧吇鑰侀噾锛?);
/*     */     } 
/*     */     
/* 133 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/* 134 */     Ac01 ac01_temp = (Ac01)sess.load(Ac01.class, aac001);
/* 135 */     dto.setEab009(ac01_temp.getEab009());
/* 136 */     dto.setEab030(ac01_temp.getEab030());
/* 137 */     dto.setAac014(ac01_temp.getAac014());
/* 138 */     dto.setAac015(ac01_temp.getAac015());
/* 139 */     dto.setAac020(ac01_temp.getAac020());
/* 140 */     dto.setAae005(ac01_temp.getAae005());
/* 141 */     dto.setAae006(ac01_temp.getAae006());
/* 142 */     dto.setAae007(ac01_temp.getAae007());
/* 143 */     dto.setAic334s(DateUtil.numDateToStr(ac01_temp.getAac006()));
/* 144 */     dto.setAae140("10");
/*     */     
/* 146 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 147 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus1(aac001, dto.getAae140());
/*     */     
/* 149 */     dto.setAae200(new Long(0L));
/* 150 */     if (personelDto.getAic001() != null && personelDto.getAic001().longValue() > 0L) {
/* 151 */       dto.setAae200(personelDto.getAic001());
/*     */     }
/*     */     
/* 154 */     Long aaz001 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001();
/* 155 */     Query query = HBUtil.getHBSession().createQuery("from Ic08 a where a.aac001=:aac001");
/* 156 */     query.setLong("aac001", aac001.longValue());
/* 157 */     List<Ic08> ic08List = query.list();
/* 158 */     if (!ic08List.isEmpty()) {
/* 159 */       Ic08 ic08 = ic08List.get(0);
/* 160 */       aaz001 = ic08.getAaz001();
/*     */     } 
/*     */     
/* 163 */     if (!BenefitPublicBS.isUserArea(aaz001)) {
/* 164 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/*     */     
/* 167 */     dto.setAaz001(aaz001);
/* 168 */     dto.setAaz159(personelDto.getAaz159());
/* 169 */     dto.setAic161("20");
/*     */     
/* 171 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/* 172 */     dto.setAab001(ab01.getAab001());
/* 173 */     Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*     */     
/* 175 */     if (aic162 == null) {
/* 176 */       dto.setAic162t((new SysCal()).getPjym());
/* 177 */       dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */     } else {
/* 179 */       dto.setAic162t(aic162);
/* 180 */       dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */     } 
/*     */     
/* 183 */     List<Ic05> ic05List = sess.createQuery("from Ic05 a where a.aac001=:aac001 and a.aae140='10' and a.eac044='05'").setLong("aac001", (new Long(aac001.longValue())).longValue()).list();
/* 184 */     if (!ic05List.isEmpty()) {
/* 185 */       dto.setAae042(((Ic05)ic05List.get(0)).getAae042());
/*     */     } else {
/* 187 */       dto.setAae042((new SysCal()).getPyym());
/*     */     } 
/*     */     
/* 190 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/* 200 */     Query query = HBUtil.getHBSession().createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10'");
/* 201 */     query.setLong("aac001", aac001.longValue());
/* 202 */     List<Ic10> oldLst = query.list();
/* 203 */     RecalDTO recalDTO = new RecalDTO();
/* 204 */     if (!oldLst.isEmpty()) {
/* 205 */       BeanUtil.propertyCopy(oldLst.get(0), recalDTO);
/* 206 */       recalDTO.setAic162t(new Long(DateUtil.getYM(((Ic10)oldLst.get(0)).getAic162()).intValue()));
/* 207 */       recalDTO.setAic334s(DateUtil.numDateToStr(((Ic10)oldLst.get(0)).getAic334()));
/* 208 */       Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='10'").setLong("aac001", aac001.longValue());
/* 209 */       if (ac60Query.list().isEmpty()) {
/* 210 */         throw new AppException("瀹氭湡寰呴亣妗ｆ鏁版嵁鏈夎锛?);
/*     */       }
/* 212 */       BeanUtil.propertyCopy(ac60Query.list().get(0), recalDTO);
/* 213 */       return recalDTO;
/*     */     } 
/* 215 */     recalDTO.setEae007(Long.valueOf(1L));
/*     */     
/* 217 */     return recalDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String param1) throws AppException {
/* 228 */     List<CalcRuleDTO> iaa1Lst = new ArrayList<CalcRuleDTO>();
/* 229 */     Query aa01query = HBUtil.getHBSession().createQuery("select t.aaa005 from Aa01 t where t.aaa001=:param1");
/* 230 */     aa01query.setString("param1", param1);
/* 231 */     String aaa005 = aa01query.list().get(0).toString();
/* 232 */     Query query = HBUtil.getHBSession().createQuery("from Iaa1 t where t.id.eia003=:aaa005 order by eia004");
/* 233 */     query.setString("aaa005", aaa005);
/* 234 */     List<Iaa1> iaa1It = query.list();
/* 235 */     if (!iaa1It.isEmpty()) {
/* 236 */       for (int i = 0; i < iaa1It.size(); i++) {
/* 237 */         CalcRuleDTO calRuleDTO = new CalcRuleDTO();
/* 238 */         BeanUtil.propertyCopy(iaa1It.get(i), calRuleDTO);
/* 239 */         String eia003 = ((Iaa1)iaa1It.get(i)).getId().getEia003();
/* 240 */         String eia004 = ((Iaa1)iaa1It.get(i)).getId().getEia004();
/* 241 */         String aaa036 = ((Iaa1)iaa1It.get(i)).getAaa036();
/* 242 */         if (aaa036 != null && aaa036 != "") {
/* 243 */           Query newQuery = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 244 */           newQuery.setString("aaa036", aaa036);
/* 245 */           List<String> aaa037Lst = newQuery.list();
/* 246 */           if (!aaa037Lst.isEmpty()) {
/* 247 */             calRuleDTO.setAaa037(aaa037Lst.get(0));
/*     */           }
/*     */         } 
/* 250 */         calRuleDTO.setEia003(eia003);
/* 251 */         calRuleDTO.setEia004(eia004);
/* 252 */         iaa1Lst.add(calRuleDTO);
/*     */       } 
/*     */     }
/* 255 */     return iaa1Lst;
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
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/* 268 */     CalcResultDTO calcResultDTO = new CalcResultDTO();
/* 269 */     OldAgeBenefitCalcBS oldAgeBenefitCalcBS = new OldAgeBenefitCalcBS(iaa1Lst);
/* 270 */     oldAgeBenefitCalcBS.calc();
/* 271 */     List<CalcRuleDTO> ruleList = oldAgeBenefitCalcBS.getCalcRuleList();
/*     */     
/* 273 */     calcResultDTO.setRuleList(ruleList);
/* 274 */     calcResultDTO.setResultList(BenefitConfirmItemInfoChangeBS.calcResultItems(ruleList));
/* 275 */     calcResultDTO.setElementList(BenefitConfirmItemInfoChangeBS.loadElementItems(ruleList));
/* 276 */     calcResultDTO.setOldAgeLowFeeList(BenefitConfirmItemInfoChangeBS.loadoldAgeLowFee(ruleList));
/* 277 */     calcResultDTO = calculateDeathBenefit(calcResultDTO);
/*     */     
/* 279 */     return calcResultDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private CalcResultDTO calculateDeathBenefit(CalcResultDTO calcResultDTO) throws AppException {
/* 286 */     String aac001 = null;
/* 287 */     String aaz159 = null;
/* 288 */     String aae042 = null;
/* 289 */     String aac007 = null;
/* 290 */     String aae200 = null;
/* 291 */     String eae007 = null;
/* 292 */     String eac062 = null;
/* 293 */     String eac063 = null;
/* 294 */     String grzhylj = null;
/* 295 */     String lgrzhylj = null;
/* 296 */     String gzgrbf = null;
/* 297 */     String gzbl = null;
/*     */     
/* 299 */     for (CalcRuleDTO dto : calcResultDTO.getRuleList()) {
/* 300 */       if (dto.getEia004().equals("0100")) {
/* 301 */         aac001 = dto.getEia008();
/*     */       }
/* 303 */       if (dto.getEia004().equals("0400")) {
/* 304 */         aac007 = dto.getEia008();
/*     */       }
/* 306 */       if (dto.getEia004().equals("0710")) {
/* 307 */         aaz159 = dto.getEia008();
/*     */       }
/* 309 */       if (dto.getEia004().equals("1000")) {
/* 310 */         eae007 = dto.getEia008();
/*     */       }
/* 312 */       if (dto.getEia004().equals("1020")) {
/* 313 */         aae200 = dto.getEia008();
/*     */       }
/* 315 */       if (dto.getEia004().equals("1100")) {
/* 316 */         gzgrbf = dto.getEia008();
/*     */       }
/* 318 */       if (dto.getEia004().equals("1110")) {
/* 319 */         gzbl = dto.getEia008();
/*     */       }
/* 321 */       if (dto.getEia004().equals("4051")) {
/* 322 */         lgrzhylj = dto.getEia008();
/*     */       }
/* 324 */       if (dto.getEia004().equals("6020")) {
/* 325 */         grzhylj = dto.getEia008();
/*     */       }
/* 327 */       if (dto.getEia004().equals("7030")) {
/* 328 */         aae042 = dto.getEia008();
/*     */       }
/* 330 */       if (dto.getEia004().equals("7040")) {
/* 331 */         eac062 = dto.getEia008();
/*     */       }
/* 333 */       if (dto.getEia004().equals("7050")) {
/* 334 */         eac063 = dto.getEia008();
/*     */       }
/*     */     } 
/*     */     
/* 338 */     HBSession sess = HBUtil.getHBSession();
/* 339 */     List<Ac60> ac60List = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='10' and a.aae116='2'").setLong("aac001", (new Long(aac001)).longValue()).list();
/* 340 */     if (ac60List.isEmpty()) {
/* 341 */       OldageAccountBS.calculatertOldAgeAccount(new Long(aaz159), new Long(aae042), "2");
/* 342 */       BenefitCalculateDTO benefitCalculateDTO = new BenefitCalculateDTO();
/* 343 */       benefitCalculateDTO.setAac001(new Long(aac001));
/* 344 */       benefitCalculateDTO.setAae140("10");
/* 345 */       benefitCalculateDTO.setEac070("2");
/* 346 */       benefitCalculateDTO.setEac044("05");
/* 347 */       benefitCalculateDTO.setAae042(new Long(aae042));
/* 348 */       benefitCalculateDTO.setAac007(Long.valueOf((new Long(aac007)).longValue() / 100L));
/* 349 */       benefitCalculateDTO.setAaz159(new Long(aaz159));
/* 350 */       benefitCalculateDTO.setAae200(new Long(aae200));
/* 351 */       benefitCalculateDTO.setEae007(new Long(eae007));
/* 352 */       benefitCalculateDTO.setFlag1("1");
/*     */       
/* 354 */       BenefitOncePayBS benefitOncePayBS = new BenefitOncePayBS();
/* 355 */       benefitCalculateDTO = benefitOncePayBS.calculateBenefit(benefitCalculateDTO);
/*     */       
/* 357 */       calcResultDTO.setEac044(benefitCalculateDTO.getEac044());
/* 358 */       calcResultDTO.setEic005(benefitCalculateDTO.getEic005());
/* 359 */       calcResultDTO.setEic006(benefitCalculateDTO.getEic006());
/* 360 */       calcResultDTO.setEic007(benefitCalculateDTO.getEic007());
/* 361 */       calcResultDTO.setEic008(benefitCalculateDTO.getEic008());
/* 362 */       calcResultDTO.setAic249(benefitCalculateDTO.getAic249());
/* 363 */       calcResultDTO.setAic250(benefitCalculateDTO.getAic250());
/* 364 */       calcResultDTO.setEic015(new Double(0.0D));
/* 365 */       calcResultDTO.setEic007s(new Double(0.0D));
/* 366 */       calcResultDTO.setAic249s(new Double(0.0D));
/* 367 */       calcResultDTO.setAic250s(new Double(0.0D));
/* 368 */       calcResultDTO.setEic015s(new Double(0.0D));
/* 369 */       calcResultDTO.setEac046(Double.valueOf(Arith.add(Arith.add(benefitCalculateDTO.getEac046().doubleValue(), (new Double(eac063)).doubleValue()), -1.0D * benefitCalculateDTO.getEic015().doubleValue())));
/* 370 */       calcResultDTO.setAae116("0");
/*     */     } else {
/* 372 */       calcResultDTO.setEac044("05");
/* 373 */       List<Ic05> ic05List = sess.createQuery("from Ic05 a where a.aac001=:aac001 and a.aae140='10' and a.eac044='05'").setLong("aac001", (new Long(aac001)).longValue()).list();
/* 374 */       List<Ic12> ic12List = sess.createQuery("from Ic12 a where a.aac001=:aac001 and a.aae140='10'").setLong("aac001", (new Long(aac001)).longValue()).list();
/*     */       
/* 376 */       if (!ic05List.isEmpty()) {
/* 377 */         double gzkh = Arith.add(Arith.sub(Arith.sub((new Double(gzgrbf)).doubleValue(), 
/* 378 */                 Arith.mul(Arith.round(Arith.mul((new Double(grzhylj)).doubleValue(), (new Double(gzbl)).doubleValue()), 2), (new Double(eac062)).doubleValue())), ((Ic05)ic05List.get(0)).getEic007().doubleValue()), Arith.sub(((Ic12)ic12List.get(0)).getAic201().doubleValue(), ((Ic12)ic12List.get(0)).getAic202().doubleValue()));
/* 379 */         calcResultDTO.setEic005(Double.valueOf(gzkh));
/* 380 */         calcResultDTO.setEic006(Double.valueOf(gzkh));
/* 381 */         calcResultDTO.setEic007(Double.valueOf(gzkh));
/* 382 */         calcResultDTO.setEic008(new Double(0.0D));
/* 383 */         calcResultDTO.setAic249(new Double(0.0D));
/* 384 */         calcResultDTO.setAic250(new Double(0.0D));
/* 385 */         calcResultDTO.setEic015(new Double(0.0D));
/* 386 */         calcResultDTO.setEac046(Double.valueOf(Arith.add((new Double(eac063)).doubleValue(), gzkh)));
/* 387 */         calcResultDTO.setEic007s(((Ic05)ic05List.get(0)).getEic007());
/* 388 */         calcResultDTO.setAic249s(((Ic05)ic05List.get(0)).getAic249());
/* 389 */         calcResultDTO.setAic250s(((Ic05)ic05List.get(0)).getAic250());
/* 390 */         calcResultDTO.setEic015s(((Ic05)ic05List.get(0)).getEic015());
/* 391 */         calcResultDTO.setAae116("2");
/*     */       } else {
/* 393 */         calcResultDTO.setEic005(new Double(0.0D));
/* 394 */         calcResultDTO.setEic006(new Double(0.0D));
/* 395 */         calcResultDTO.setEic007(new Double(0.0D));
/* 396 */         calcResultDTO.setEic008(new Double(0.0D));
/* 397 */         calcResultDTO.setAic249(new Double(0.0D));
/* 398 */         calcResultDTO.setAic250(new Double(0.0D));
/* 399 */         calcResultDTO.setEic015(new Double(0.0D));
/* 400 */         calcResultDTO.setEac046(new Double(eac063));
/* 401 */         calcResultDTO.setEic007s(new Double(0.0D));
/* 402 */         calcResultDTO.setAic249s(new Double(0.0D));
/* 403 */         calcResultDTO.setAic250s(new Double(0.0D));
/* 404 */         calcResultDTO.setEic015s(new Double(0.0D));
/* 405 */         calcResultDTO.setAae116("2");
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 414 */     return calcResultDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 432 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 434 */     Ic20 ic20 = new Ic20();
/* 435 */     BeanUtil.propertyCopy(this.ic09DTO, ic20);
/* 436 */     ic20.setAkc021("1");
/* 437 */     sess.save(ic20);
/* 438 */     Ac72 ac72 = new Ac72();
/* 439 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 440 */     sess.save(ac72);
/* 441 */     Long aaz308 = this.ic09DTO.getAaz308(); int i;
/* 442 */     for (i = 0; i < this.iaa2ItemLst.size(); i++) {
/* 443 */       Iaa2 iaa2 = new Iaa2();
/* 444 */       Iaa2Id iaa2Id = new Iaa2Id();
/* 445 */       iaa2Id.setEia003(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia003());
/* 446 */       iaa2Id.setEia004(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia004());
/* 447 */       iaa2Id.setAaz308(aaz308);
/* 448 */       iaa2.setEia008(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia008());
/* 449 */       iaa2.setId(iaa2Id);
/* 450 */       sess.save(iaa2);
/*     */     } 
/*     */     
/* 453 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 454 */       Ac73 ac73 = new Ac73();
/* 455 */       Ac73Id ac73Id = new Ac73Id();
/* 456 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 457 */       ac73Id.setAaz308(aaz308);
/* 458 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 459 */       ac73.setId(ac73Id);
/* 460 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 463 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterPauseBenefitConfirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

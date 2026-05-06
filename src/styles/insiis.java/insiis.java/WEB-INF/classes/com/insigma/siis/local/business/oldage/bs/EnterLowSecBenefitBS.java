/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitConfirmItemInfoChangeBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeBenefitCalcBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RecalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa1;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterLowSecBenefitBS extends BSSupport implements IEvent {
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/*  51 */     return this.ic09DTO;
/*     */   }
/*     */   private List<AcceptItemsDTO> iaa2ItemLst; private RelationDTO relationDTO;
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/*  55 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  59 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  63 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */   
/*     */   public List<AcceptItemsDTO> getIaa2ItemLst() {
/*  67 */     return this.iaa2ItemLst;
/*     */   }
/*     */   
/*     */   public void setIaa2ItemLst(List<AcceptItemsDTO> iaa2ItemLst) {
/*  71 */     this.iaa2ItemLst = iaa2ItemLst;
/*     */   }
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/*  75 */     return this.relationDTO;
/*     */   }
/*     */   
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/*  79 */     this.relationDTO = relationDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  88 */     List<Ac60> ac60temp = null;
/*  89 */     if (param1.equals("RTTRMT_CALC_LOW_SEC")) {
/*  90 */       ac60temp = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='10' and a.aae116='0'").setLong("aac001", aac001.longValue()).list();
/*  91 */       if (ac60temp.isEmpty()) {
/*  92 */         throw new AppException("璇ヤ汉鍛樹笉鏄吇鑰佸緟閬囦韩鍙椾汉鍛橈紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/*  97 */     List<Ac60> ac60_jb = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/*  98 */     if (ac60_jb.size() > 0) {
/*  99 */       throw new AppException("璇ヤ汉鍛樿繕鍦ㄤ韩鍙楀煄涔″眳姘戝吇鑰佸緟閬囷紝璇峰厛缁堟鍏跺緟閬囷紒");
/*     */     }
/*     */     
/* 102 */     List<Ic10> ic10temp = null;
/* 103 */     if (param1.equals("RTTRMT_CALC_LOW_SEC")) {
/* 104 */       ic10temp = sess.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10' and a.eic071='1'").setLong("aac001", aac001.longValue()).list();
/* 105 */       if (ic10temp.isEmpty()) {
/* 106 */         throw new AppException("璇ヤ汉鍛樹笉鏄吇鑰佸緟閬囦韩鍙椾汉鍛橈紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 111 */     List<Ic09> ic09List = sess.createQuery("from Ic09 a where a.aac001=:aac001 and a.aae140='10' and a.eic081 in ('07','08') order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/* 112 */     if (ic09List.size() > 0) {
/* 113 */       Long aaz002 = ((Ic09)ic09List.get(0)).getAaz002();
/* 114 */       Ae02 ae02 = (Ae02)sess.get(Ae02.class, aaz002);
/* 115 */       if (ae02 != null && ae02.getAae016().equals("0")) {
/* 116 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔牳瀹氾紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */     
/* 120 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/* 121 */     Ac01 ac01_temp = (Ac01)sess.load(Ac01.class, aac001);
/* 122 */     dto.setAac014(ac01_temp.getAac014());
/* 123 */     dto.setAac015(ac01_temp.getAac015());
/* 124 */     dto.setAac020(ac01_temp.getAac020());
/* 125 */     dto.setAae005(ac01_temp.getAae005());
/* 126 */     dto.setAae006(ac01_temp.getAae006());
/* 127 */     dto.setAae007(ac01_temp.getAae007());
/* 128 */     dto.setAic334s(DateUtil.numDateToStr(ac01_temp.getAac006()));
/*     */     
/* 130 */     String aae140 = "10";
/* 131 */     dto.setAae140(aae140);
/*     */     
/* 133 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 134 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/* 135 */     dto.setAae200(new Long(0L));
/*     */     
/* 137 */     Long aaz001 = ((Ac60)ac60temp.get(0)).getAaz001();
/* 138 */     Long aaz001old = ((Ac60)ac60temp.get(0)).getAaz001();
/*     */ 
/*     */ 
/*     */     
/* 142 */     dto.setAaz001(aaz001);
/* 143 */     dto.setAaz001old(aaz001old);
/* 144 */     dto.setAaz159(personelDto.getAaz159());
/* 145 */     dto.setAic161("20");
/*     */     
/* 147 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/* 148 */     dto.setAab001(ab01.getAab001());
/*     */ 
/*     */     
/* 151 */     ab01 = (Ab01)sess.load(Ab01.class, ((Ac60)ac60temp.get(0)).getAaz001());
/* 152 */     dto.setAab001o(ab01.getAab001());
/*     */     
/* 154 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, ((Ac60)ac60temp.get(0)).getAaz001());
/* 155 */     dto.setAab004o(ae10.getAab004());
/*     */     
/* 157 */     dto.setEic022oy(Long.valueOf(((Ic10)ic10temp.get(0)).getEic022().longValue() / 12L));
/* 158 */     dto.setEic022om(Long.valueOf(((Ic10)ic10temp.get(0)).getEic022().longValue() % 12L));
/*     */     
/* 160 */     dto.setEae007o(((Ac60)ac60temp.get(0)).getEae007());
/* 161 */     dto.setAic162o(new Long(DateUtil.getYM(((Ic10)ic10temp.get(0)).getAic162()).intValue()));
/* 162 */     dto.setEac115o(((Ic10)ic10temp.get(0)).getEac115());
/*     */     
/* 164 */     String eac310 = getTueiXTime(aac001, "EAC310");
/* 165 */     if (eac310 == null) {
/* 166 */       eac310 = "0";
/*     */     }
/*     */     
/* 169 */     if (eac310.equals("0")) {
/* 170 */       Long eae007 = ((Ac60)ac60temp.get(0)).getEae007();
/* 171 */       if (eae007.longValue() >= 201109L) {
/* 172 */         dto.setAic162t(new Long(DateUtil.getYM(((Ic10)ic10temp.get(0)).getAic162()).intValue()));
/* 173 */         dto.setAic162(((Ic10)ic10temp.get(0)).getAic162());
/*     */       } else {
/* 175 */         dto.setAic162t(Long.valueOf(201108L));
/* 176 */         dto.setAic162(DateUtil.parseDate("2011-08-31"));
/*     */       } 
/*     */     } else {
/* 179 */       Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/* 180 */       if (aic162 == null) {
/* 181 */         dto.setAic162t((new SysCal()).getPjym());
/* 182 */         dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */       } else {
/* 184 */         dto.setAic162t(aic162);
/* 185 */         dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */       } 
/*     */     } 
/* 188 */     dto.setEac310(eac310);
/* 189 */     dto.setAae008(((Ac60)ac60temp.get(0)).getAae008());
/* 190 */     dto.setAae010(((Ac60)ac60temp.get(0)).getAae010());
/* 191 */     dto.setEaz049(((Ac60)ac60temp.get(0)).getEaz049());
/*     */ 
/*     */     
/* 194 */     String eac304 = getTueiXTime(aac001, "EAC304");
/* 195 */     if (eac304 != null) {
/* 196 */       dto.setEac304(new Long(eac304));
/*     */     } else {
/* 198 */       dto.setEac304(new Long(0L));
/*     */     } 
/*     */     
/* 201 */     dto.setEab009(((Ac60)ac60temp.get(0)).getEab009());
/* 202 */     dto.setEab030(((Ac60)ac60temp.get(0)).getEab030());
/*     */     
/* 204 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String param1) throws AppException {
/* 214 */     List<CalcRuleDTO> iaa1Lst = new ArrayList<CalcRuleDTO>();
/* 215 */     Query aa01query = HBUtil.getHBSession().createQuery("select t.aaa005 from Aa01 t where t.aaa001=:param1");
/* 216 */     aa01query.setString("param1", param1);
/* 217 */     String aaa005 = aa01query.list().get(0).toString();
/* 218 */     Query query = HBUtil.getHBSession().createQuery("from Iaa1 t where t.id.eia003=:aaa005 order by eia004");
/* 219 */     query.setString("aaa005", aaa005);
/* 220 */     List<Iaa1> iaa1It = query.list();
/* 221 */     if (!iaa1It.isEmpty()) {
/* 222 */       for (int i = 0; i < iaa1It.size(); i++) {
/* 223 */         CalcRuleDTO calRuleDTO = new CalcRuleDTO();
/* 224 */         BeanUtil.propertyCopy(iaa1It.get(i), calRuleDTO);
/* 225 */         String eia003 = ((Iaa1)iaa1It.get(i)).getId().getEia003();
/* 226 */         String eia004 = ((Iaa1)iaa1It.get(i)).getId().getEia004();
/* 227 */         String aaa036 = ((Iaa1)iaa1It.get(i)).getAaa036();
/* 228 */         if (aaa036 != null && aaa036 != "") {
/* 229 */           Query newQuery = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 230 */           newQuery.setString("aaa036", aaa036);
/* 231 */           List<String> aaa037Lst = newQuery.list();
/* 232 */           if (!aaa037Lst.isEmpty()) {
/* 233 */             calRuleDTO.setAaa037(aaa037Lst.get(0));
/*     */           }
/*     */         } 
/* 236 */         calRuleDTO.setEia003(eia003);
/* 237 */         calRuleDTO.setEia004(eia004);
/* 238 */         iaa1Lst.add(calRuleDTO);
/*     */       } 
/*     */     }
/* 241 */     return iaa1Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/* 251 */     Query query = HBUtil.getHBSession().createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10'");
/* 252 */     query.setLong("aac001", aac001.longValue());
/* 253 */     List<Ic10> oldLst = query.list();
/* 254 */     RecalDTO recalDTO = new RecalDTO();
/* 255 */     if (!oldLst.isEmpty()) {
/* 256 */       BeanUtil.propertyCopy(oldLst.get(0), recalDTO);
/* 257 */       recalDTO.setAic162t(new Long(DateUtil.getYM(((Ic10)oldLst.get(0)).getAic162()).intValue()));
/* 258 */       recalDTO.setAic334s(DateUtil.numDateToStr(((Ic10)oldLst.get(0)).getAic334()));
/* 259 */       Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='10'").setLong("aac001", aac001.longValue());
/* 260 */       if (ac60Query.list().isEmpty()) {
/* 261 */         throw new AppException("瀹氭湡寰呴亣妗ｆ鏁版嵁鏈夎锛?);
/*     */       }
/* 263 */       Ac60 ac60 = ac60Query.list().get(0);
/* 264 */       if (ac60.getAae116().equals("1"))
/* 265 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸鏆傚仠鐘舵€?涓嶈兘浜屾璁″彂锛?); 
/* 266 */       if (ac60.getAae116().equals("2")) {
/* 267 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸缁堟鐘舵€?涓嶈兘浜屾璁″彂锛?);
/*     */       }
/*     */       
/* 270 */       BeanUtil.propertyCopy(ac60Query.list().get(0), recalDTO);
/* 271 */       return recalDTO;
/*     */     } 
/* 273 */     recalDTO.setEae007(Long.valueOf(1L));
/*     */     
/* 275 */     return recalDTO;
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
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/* 287 */     CalcResultDTO calcResultDTO = new CalcResultDTO();
/* 288 */     OldAgeBenefitCalcBS oldAgeBenefitCalcBS = new OldAgeBenefitCalcBS(iaa1Lst);
/* 289 */     oldAgeBenefitCalcBS.calc();
/* 290 */     List<CalcRuleDTO> ruleList = oldAgeBenefitCalcBS.getCalcRuleList();
/*     */     
/* 292 */     calcResultDTO.setRuleList(ruleList);
/* 293 */     calcResultDTO.setResultList(BenefitConfirmItemInfoChangeBS.calcResultItems(ruleList));
/* 294 */     calcResultDTO.setElementList(BenefitConfirmItemInfoChangeBS.loadElementItems(ruleList));
/* 295 */     calcResultDTO.setOldAgeLowFeeList(BenefitConfirmItemInfoChangeBS.loadoldAgeLowFee(ruleList));
/*     */     
/* 297 */     return calcResultDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 307 */     HBSession sess = HBUtil.getHBSession();
/* 308 */     Query ab03Query = sess.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 309 */     ab03Query.setLong("aaz001", this.ic09DTO.getAae199().longValue());
/* 310 */     Ab03 ab03 = (Ab03)ab03Query.uniqueResult();
/*     */     
/* 312 */     if (ab03 == null) {
/* 313 */       ab03 = new Ab03();
/* 314 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/* 315 */       ab03.setAaz001(this.ic09DTO.getAae199());
/* 316 */       ab03.setAaz312("AAA111");
/* 317 */       ab03.setAaz313("3");
/* 318 */       sess.save(ab03);
/*     */     } 
/*     */     
/* 321 */     Ic09 ic09 = new Ic09();
/* 322 */     BeanUtil.propertyCopy(this.ic09DTO, ic09);
/* 323 */     ic09.setAkc021("1");
/* 324 */     ic09.setEic083(this.ic09DTO.getEac304());
/* 325 */     sess.save(ic09);
/* 326 */     Ac72 ac72 = new Ac72();
/* 327 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 328 */     sess.save(ac72);
/* 329 */     Long aaz308 = this.ic09DTO.getAaz308(); int i;
/* 330 */     for (i = 0; i < this.iaa2ItemLst.size(); i++) {
/* 331 */       Iaa2 iaa2 = new Iaa2();
/* 332 */       Iaa2Id iaa2Id = new Iaa2Id();
/* 333 */       iaa2Id.setEia003(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia003());
/* 334 */       iaa2Id.setEia004(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia004());
/* 335 */       iaa2Id.setAaz308(aaz308);
/* 336 */       iaa2.setEia008(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia008());
/* 337 */       iaa2.setId(iaa2Id);
/* 338 */       sess.save(iaa2);
/*     */     } 
/*     */     
/* 341 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 342 */       Ac73 ac73 = new Ac73();
/* 343 */       Ac73Id ac73Id = new Ac73Id();
/* 344 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 345 */       ac73Id.setAaz308(aaz308);
/* 346 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 347 */       ac73.setId(ac73Id);
/* 348 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 351 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 360 */     HBSession sess = HBUtil.getHBSession();
/* 361 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 362 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 363 */     this.ic09DTO = new AcceptConfirmDTO();
/* 364 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 365 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 366 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 367 */     query.setLong("aaz308", aaz308.longValue());
/* 368 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 369 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 370 */     while (ac73Lst.hasNext()) {
/* 371 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 372 */       Ac73 ac73 = ac73Lst.next();
/* 373 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 374 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 375 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 376 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/* 377 */       if (aa17.getEae004().equals("0")) {
/* 378 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 390 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 392 */     Query ab03Query = sess.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 393 */     ab03Query.setLong("aaz001", this.ic09DTO.getAaz101().longValue());
/* 394 */     List<Ab03> ab03Lst = ab03Query.list();
/* 395 */     String aaa111 = ((Ab03)ab03Lst.get(0)).getAaz313();
/*     */     
/* 397 */     Aa50 aa50tmp = (Aa50)sess.load(Aa50.class, this.ic09DTO.getAaz308());
/* 398 */     Query aa50Query = sess.createQuery("from Aa50 t where t.aaz002=:aaz002 and t.aaz309='ACD7'");
/* 399 */     aa50Query.setLong("aaz002", aa50tmp.getAaz002().longValue());
/* 400 */     Aa50 aa50 = (Aa50)aa50Query.uniqueResult();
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
/* 413 */     SysCal syscal = new SysCal();
/* 414 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, this.ic09DTO.getAaz308());
/* 415 */     if (ic09.getAae002() != syscal.getPyym()) {
/* 416 */       ic09.setAae002(syscal.getPyym());
/* 417 */       sess.update(ic09);
/*     */     } 
/* 419 */     sess.flush();
/*     */     
/* 421 */     Long aac001 = this.ic09DTO.getAac001();
/*     */ 
/*     */     
/* 424 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11')");
/* 425 */     ic10Query.setLong("aac001", aac001.longValue());
/*     */     
/* 427 */     List<Ic10> ic10Lst = ic10Query.list();
/* 428 */     if (ic10Lst.isEmpty()) {
/* 429 */       Ic10 ic10 = new Ic10();
/* 430 */       Ic10Id ic10Id = new Ic10Id();
/* 431 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 432 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 433 */       ic10Id.setAae140(this.ic09DTO.getAae140());
/* 434 */       ic10.setId(ic10Id);
/* 435 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 436 */       sess.save(ic10);
/*     */     } else {
/* 438 */       Ic10 ic10 = ic10Lst.get(0);
/* 439 */       Long ekc002 = ic10.getEkc002();
/* 440 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 441 */       ic10.setEkc002(ekc002);
/* 442 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 446 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/* 447 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 449 */     List<Ac60> ac60Lst = ac60Query.list();
/* 450 */     if (ac60Lst.isEmpty()) {
/* 451 */       Ac60 ac60 = new Ac60();
/* 452 */       Ac60Id ac60Id = new Ac60Id();
/* 453 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 454 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 455 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 456 */       ac60.setId(ac60Id);
/* 457 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 459 */       ac60.setAae116("0");
/* 460 */       sess.save(ac60);
/*     */     } else {
/* 462 */       Ac60 ac60 = ac60Lst.get(0);
/* 463 */       Ac60Id ac60Id = new Ac60Id();
/* 464 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 465 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 466 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 467 */       ac60.setId(ac60Id);
/* 468 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 470 */       ac60.setAae116("0");
/* 471 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 476 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11'))")
/* 477 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 478 */     for (i = 0; i < ac61List.size(); i++) {
/* 479 */       sess.delete(ac61List.get(i));
/*     */     }
/* 481 */     sess.flush();
/* 482 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 483 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(i);
/* 484 */       Ac61 ac61 = new Ac61();
/* 485 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 486 */       ac61.setAaz179(aaz179);
/* 487 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 488 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 489 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 490 */       if (benefitConfirmItemDTO.getAaa036().equals("103075") || benefitConfirmItemDTO.getAaa036().equals("103067") || 
/* 491 */         benefitConfirmItemDTO.getAaa036().equals("103068")) {
/* 492 */         ac61.setAae041(Long.valueOf(201201L));
/*     */       } else {
/* 494 */         ac61.setAae041(this.ic09DTO.getEae007());
/*     */       } 
/* 496 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 499 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), this.ic09DTO.getAaz308());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTueiXTime(Long aac001, String aac155) throws AppException {
/* 505 */     HBSession sess = HBUtil.getHBSession();
/* 506 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 507 */     query_ac10.setLong("aac001", aac001.longValue());
/* 508 */     query_ac10.setString("aac155", aac155);
/* 509 */     List<Ac10> list = query_ac10.list();
/* 510 */     if (list != null && !list.isEmpty()) {
/* 511 */       return ((Ac10)list.get(0)).getAac156();
/*     */     }
/* 513 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterLowSecBenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

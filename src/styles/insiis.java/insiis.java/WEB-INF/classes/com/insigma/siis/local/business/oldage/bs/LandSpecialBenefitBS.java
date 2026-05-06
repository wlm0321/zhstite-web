/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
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
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class LandSpecialBenefitBS extends BSSupport implements IEvent {
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/*  49 */     return this.ic09DTO;
/*     */   }
/*     */   private List<AcceptItemsDTO> iaa2ItemLst; private RelationDTO relationDTO;
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/*  53 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/*  57 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/*  61 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */   
/*     */   public List<AcceptItemsDTO> getIaa2ItemLst() {
/*  65 */     return this.iaa2ItemLst;
/*     */   }
/*     */   
/*     */   public void setIaa2ItemLst(List<AcceptItemsDTO> iaa2ItemLst) {
/*  69 */     this.iaa2ItemLst = iaa2ItemLst;
/*     */   }
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/*  73 */     return this.relationDTO;
/*     */   }
/*     */   
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/*  77 */     this.relationDTO = relationDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  83 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  86 */     List<Ac60> ac60temp = null;
/*  87 */     if (param1.equals("RTTRMT_CALC_LAND")) {
/*  88 */       ac60temp = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='13' and a.aae116='0'").setLong("aac001", aac001.longValue()).list();
/*  89 */       if (ac60temp.isEmpty()) {
/*  90 */         throw new AppException("璇ヤ汉鍛樹笉鏄寰佸湴浜彈浜哄憳锛?);
/*     */       }
/*     */     } else {
/*  93 */       ac60temp = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='16' and a.aae116='0'").setLong("aac001", aac001.longValue()).list();
/*  94 */       if (ac60temp.isEmpty()) {
/*     */         
/*  96 */         List<Ac60> ac60temp1 = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='16' and a.aae116 ='2'").setLong("aac001", aac001.longValue()).list();
/*  97 */         if (ac60temp1.isEmpty()) {
/*  98 */           throw new AppException("璇ヤ汉鍛樹笉鏄啘濠氱煡闈掍韩鍙椾汉鍛橈紒");
/*     */         }
/*     */         
/* 101 */         ac60temp = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003='10' and a.aae116='0'").setLong("aac001", aac001.longValue()).list();
/* 102 */         if (ac60temp.isEmpty()) {
/* 103 */           throw new AppException("璇ヤ汉鍛樹笉鏄啘濠氱煡闈掍韩鍙椾汉鍛橈紒");
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 110 */     List<Ac60> ac60_jb = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/* 111 */     if (ac60_jb.size() > 0) {
/* 112 */       throw new AppException("璇ヤ汉鍛樿繕鍦ㄤ韩鍙楀煄涔″眳姘戝吇鑰佸緟閬囷紝璇峰厛缁堟鍏跺緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 117 */     List<Ic10> ic10temp = null;
/* 118 */     if (param1.equals("RTTRMT_CALC_LAND")) {
/* 119 */       ic10temp = sess.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='13' and a.eae028 in ('0','1')").setLong("aac001", aac001.longValue()).list();
/* 120 */       if (ic10temp.isEmpty()) {
/* 121 */         throw new AppException("璇ヤ汉鍛樹笉鏄?3骞村墠琚緛鍦颁韩鍙椾汉鍛橈紒");
/*     */       }
/*     */     } else {
/* 124 */       ic10temp = sess.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='16'").setLong("aac001", aac001.longValue()).list();
/* 125 */       if (ic10temp.isEmpty()) {
/* 126 */         throw new AppException("璇ヤ汉鍛樹笉鏄啘濠氱煡闈掍韩鍙椾汉鍛橈紒");
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 131 */     List<Ic09> ic09List = sess.createQuery("from Ic09 a where a.aac001=:aac001 and a.aae140='10' and a.eic081 in ('07','08') order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/* 132 */     if (ic09List.size() > 0) {
/* 133 */       Long aaz002 = ((Ic09)ic09List.get(0)).getAaz002();
/* 134 */       Ae02 ae02 = (Ae02)sess.get(Ae02.class, aaz002);
/* 135 */       if (ae02 != null && ae02.getAae016().equals("0")) {
/* 136 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔牳瀹氾紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */     } 
/*     */     
/* 140 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/* 141 */     Ac01 ac01_temp = (Ac01)sess.load(Ac01.class, aac001);
/*     */ 
/*     */     
/* 144 */     dto.setAac014(ac01_temp.getAac014());
/* 145 */     dto.setAac015(ac01_temp.getAac015());
/* 146 */     dto.setAac020(ac01_temp.getAac020());
/* 147 */     dto.setAae005(ac01_temp.getAae005());
/* 148 */     dto.setAae006(ac01_temp.getAae006());
/* 149 */     dto.setAae007(ac01_temp.getAae007());
/* 150 */     dto.setAic334s(DateUtil.numDateToStr(ac01_temp.getAac006()));
/*     */     
/* 152 */     String aae140 = "10";
/* 153 */     dto.setAae140(aae140);
/*     */     
/* 155 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 156 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/* 157 */     dto.setAae200(new Long(0L));
/*     */     
/* 159 */     Long aaz001 = null;
/* 160 */     Long aaz001old = ((Ac60)ac60temp.get(0)).getAaz001();
/*     */     
/* 162 */     if (((Ac60)ac60temp.get(0)).getId().getEae003().equals("13")) {
/* 163 */       if (((Ic10)ic10temp.get(0)).getEae028().equals("0")) {
/* 164 */         aaz001 = Long.valueOf(47535L);
/*     */       } else {
/* 166 */         aaz001 = Long.valueOf(47534L);
/*     */       } 
/*     */     } else {
/* 169 */       aaz001 = Long.valueOf(47538L);
/*     */     } 
/*     */     
/* 172 */     dto.setAaz001(aaz001);
/* 173 */     dto.setAaz001old(aaz001old);
/* 174 */     dto.setAaz159(personelDto.getAaz159());
/* 175 */     dto.setAic161("20");
/*     */     
/* 177 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/* 178 */     dto.setAab001(ab01.getAab001());
/*     */ 
/*     */     
/* 181 */     ab01 = (Ab01)sess.load(Ab01.class, ((Ac60)ac60temp.get(0)).getAaz001());
/* 182 */     dto.setAab001o(ab01.getAab001());
/*     */     
/* 184 */     Ae10 ae10 = (Ae10)sess.load(Ae10.class, ((Ac60)ac60temp.get(0)).getAaz001());
/* 185 */     dto.setAab004o(ae10.getAab004());
/*     */     
/* 187 */     dto.setEic022oy(Long.valueOf(((Ic10)ic10temp.get(0)).getEic022().longValue() / 12L));
/* 188 */     dto.setEic022om(Long.valueOf(((Ic10)ic10temp.get(0)).getEic022().longValue() % 12L));
/*     */     
/* 190 */     dto.setEae007o(((Ac60)ac60temp.get(0)).getEae007());
/* 191 */     dto.setAic162o(new Long(DateUtil.getYM(((Ic10)ic10temp.get(0)).getAic162()).intValue()));
/* 192 */     dto.setEac115o(((Ic10)ic10temp.get(0)).getEac115());
/*     */     
/* 194 */     String eac310 = getTueiXTime(aac001, "EAC310");
/* 195 */     if (eac310 == null) {
/* 196 */       eac310 = "0";
/*     */     }
/*     */     
/* 199 */     if (eac310.equals("0")) {
/* 200 */       Long eae007 = ((Ac60)ac60temp.get(0)).getEae007();
/* 201 */       if (eae007.longValue() >= 201109L) {
/* 202 */         dto.setAic162t(new Long(DateUtil.getYM(((Ic10)ic10temp.get(0)).getAic162()).intValue()));
/* 203 */         dto.setAic162(((Ic10)ic10temp.get(0)).getAic162());
/*     */       } else {
/* 205 */         dto.setAic162t(Long.valueOf(201108L));
/* 206 */         dto.setAic162(DateUtil.parseDate("2011-08-31"));
/*     */       } 
/*     */     } else {
/* 209 */       Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/* 210 */       if (aic162 == null) {
/* 211 */         dto.setAic162t((new SysCal()).getPjym());
/* 212 */         dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */       } else {
/* 214 */         dto.setAic162t(aic162);
/* 215 */         dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */       } 
/*     */     } 
/* 218 */     dto.setEac310(eac310);
/* 219 */     dto.setAae008(((Ac60)ac60temp.get(0)).getAae008());
/* 220 */     dto.setAae010(((Ac60)ac60temp.get(0)).getAae010());
/* 221 */     dto.setEaz049(((Ac60)ac60temp.get(0)).getEaz049());
/*     */ 
/*     */     
/* 224 */     String eac304 = getTueiXTime(aac001, "EAC304");
/* 225 */     if (eac304 != null) {
/* 226 */       dto.setEac304(new Long(eac304));
/*     */     } else {
/* 228 */       dto.setEac304(new Long(0L));
/*     */     } 
/*     */     
/* 231 */     dto.setEab009(((Ac60)ac60temp.get(0)).getEab009());
/* 232 */     dto.setEab030(((Ac60)ac60temp.get(0)).getEab030());
/*     */     
/* 234 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String param1) throws AppException {
/* 244 */     List<CalcRuleDTO> iaa1Lst = new ArrayList<CalcRuleDTO>();
/* 245 */     Query aa01query = HBUtil.getHBSession().createQuery("select t.aaa005 from Aa01 t where t.aaa001=:param1");
/* 246 */     aa01query.setString("param1", param1);
/* 247 */     String aaa005 = aa01query.list().get(0).toString();
/* 248 */     Query query = HBUtil.getHBSession().createQuery("from Iaa1 t where t.id.eia003=:aaa005 order by eia004");
/* 249 */     query.setString("aaa005", aaa005);
/* 250 */     List<Iaa1> iaa1It = query.list();
/* 251 */     if (!iaa1It.isEmpty()) {
/* 252 */       for (int i = 0; i < iaa1It.size(); i++) {
/* 253 */         CalcRuleDTO calRuleDTO = new CalcRuleDTO();
/* 254 */         BeanUtil.propertyCopy(iaa1It.get(i), calRuleDTO);
/* 255 */         String eia003 = ((Iaa1)iaa1It.get(i)).getId().getEia003();
/* 256 */         String eia004 = ((Iaa1)iaa1It.get(i)).getId().getEia004();
/* 257 */         String aaa036 = ((Iaa1)iaa1It.get(i)).getAaa036();
/* 258 */         if (aaa036 != null && aaa036 != "") {
/* 259 */           Query newQuery = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 260 */           newQuery.setString("aaa036", aaa036);
/* 261 */           List<String> aaa037Lst = newQuery.list();
/* 262 */           if (!aaa037Lst.isEmpty()) {
/* 263 */             calRuleDTO.setAaa037(aaa037Lst.get(0));
/*     */           }
/*     */         } 
/* 266 */         calRuleDTO.setEia003(eia003);
/* 267 */         calRuleDTO.setEia004(eia004);
/* 268 */         iaa1Lst.add(calRuleDTO);
/*     */       } 
/*     */     }
/* 271 */     return iaa1Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/* 281 */     Query query = HBUtil.getHBSession().createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10'");
/* 282 */     query.setLong("aac001", aac001.longValue());
/* 283 */     List<Ic10> oldLst = query.list();
/* 284 */     RecalDTO recalDTO = new RecalDTO();
/* 285 */     if (!oldLst.isEmpty()) {
/* 286 */       BeanUtil.propertyCopy(oldLst.get(0), recalDTO);
/* 287 */       recalDTO.setAic162t(new Long(DateUtil.getYM(((Ic10)oldLst.get(0)).getAic162()).intValue()));
/* 288 */       recalDTO.setAic334s(DateUtil.numDateToStr(((Ic10)oldLst.get(0)).getAic334()));
/* 289 */       Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='10'").setLong("aac001", aac001.longValue());
/* 290 */       if (ac60Query.list().isEmpty()) {
/* 291 */         throw new AppException("瀹氭湡寰呴亣妗ｆ鏁版嵁鏈夎锛?);
/*     */       }
/* 293 */       Ac60 ac60 = ac60Query.list().get(0);
/* 294 */       if (ac60.getAae116().equals("1"))
/* 295 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸鏆傚仠鐘舵€?涓嶈兘浜屾璁″彂锛?); 
/* 296 */       if (ac60.getAae116().equals("2")) {
/* 297 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸缁堟鐘舵€?涓嶈兘浜屾璁″彂锛?);
/*     */       }
/*     */       
/* 300 */       BeanUtil.propertyCopy(ac60Query.list().get(0), recalDTO);
/* 301 */       return recalDTO;
/*     */     } 
/* 303 */     recalDTO.setEae007(Long.valueOf(1L));
/*     */     
/* 305 */     return recalDTO;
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
/* 317 */     CalcResultDTO calcResultDTO = new CalcResultDTO();
/* 318 */     OldAgeBenefitCalcBS oldAgeBenefitCalcBS = new OldAgeBenefitCalcBS(iaa1Lst);
/* 319 */     oldAgeBenefitCalcBS.calc();
/* 320 */     List<CalcRuleDTO> ruleList = oldAgeBenefitCalcBS.getCalcRuleList();
/*     */     
/* 322 */     calcResultDTO.setRuleList(ruleList);
/* 323 */     calcResultDTO.setResultList(BenefitConfirmItemInfoChangeBS.calcResultItems(ruleList));
/* 324 */     calcResultDTO.setElementList(BenefitConfirmItemInfoChangeBS.loadElementItems(ruleList));
/* 325 */     calcResultDTO.setOldAgeLowFeeList(BenefitConfirmItemInfoChangeBS.loadoldAgeLowFee(ruleList));
/*     */     
/* 327 */     return calcResultDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 337 */     HBSession sess = HBUtil.getHBSession();
/* 338 */     Query ab03Query = sess.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 339 */     ab03Query.setLong("aaz001", this.ic09DTO.getAae199().longValue());
/* 340 */     Ab03 ab03 = (Ab03)ab03Query.uniqueResult();
/*     */     
/* 342 */     if (ab03 == null) {
/* 343 */       ab03 = new Ab03();
/* 344 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/* 345 */       ab03.setAaz001(this.ic09DTO.getAae199());
/* 346 */       ab03.setAaz312("AAA111");
/* 347 */       ab03.setAaz313("3");
/* 348 */       sess.save(ab03);
/*     */     } 
/*     */     
/* 351 */     Ic09 ic09 = new Ic09();
/* 352 */     BeanUtil.propertyCopy(this.ic09DTO, ic09);
/* 353 */     ic09.setAkc021("1");
/* 354 */     ic09.setEic083(this.ic09DTO.getEac304());
/* 355 */     sess.save(ic09);
/* 356 */     Ac72 ac72 = new Ac72();
/* 357 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 358 */     sess.save(ac72);
/* 359 */     Long aaz308 = this.ic09DTO.getAaz308(); int i;
/* 360 */     for (i = 0; i < this.iaa2ItemLst.size(); i++) {
/* 361 */       Iaa2 iaa2 = new Iaa2();
/* 362 */       Iaa2Id iaa2Id = new Iaa2Id();
/* 363 */       iaa2Id.setEia003(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia003());
/* 364 */       iaa2Id.setEia004(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia004());
/* 365 */       iaa2Id.setAaz308(aaz308);
/* 366 */       iaa2.setEia008(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia008());
/* 367 */       iaa2.setId(iaa2Id);
/* 368 */       sess.save(iaa2);
/*     */     } 
/*     */     
/* 371 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 372 */       Ac73 ac73 = new Ac73();
/* 373 */       Ac73Id ac73Id = new Ac73Id();
/* 374 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 375 */       ac73Id.setAaz308(aaz308);
/* 376 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 377 */       ac73.setId(ac73Id);
/* 378 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 381 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 390 */     HBSession sess = HBUtil.getHBSession();
/* 391 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 392 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 393 */     this.ic09DTO = new AcceptConfirmDTO();
/* 394 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 395 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 396 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 397 */     query.setLong("aaz308", aaz308.longValue());
/* 398 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 399 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 400 */     while (ac73Lst.hasNext()) {
/* 401 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 402 */       Ac73 ac73 = ac73Lst.next();
/* 403 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 404 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 405 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 406 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/* 407 */       if (aa17.getEae004().equals("0")) {
/* 408 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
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
/* 420 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 422 */     Query ab03Query = sess.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 423 */     ab03Query.setLong("aaz001", this.ic09DTO.getAaz101().longValue());
/* 424 */     List<Ab03> ab03Lst = ab03Query.list();
/* 425 */     String aaa111 = ((Ab03)ab03Lst.get(0)).getAaz313();
/*     */     
/* 427 */     Aa50 aa50tmp = (Aa50)sess.load(Aa50.class, this.ic09DTO.getAaz308());
/* 428 */     Query aa50Query = sess.createQuery("from Aa50 t where t.aaz002=:aaz002 and t.aaz309='ACD7'");
/* 429 */     aa50Query.setLong("aaz002", aa50tmp.getAaz002().longValue());
/* 430 */     Aa50 aa50 = (Aa50)aa50Query.uniqueResult();
/*     */     
/* 432 */     if (aaa111.equals("0")) {
/* 433 */       aa50.setAae011("13800079");
/* 434 */     } else if (aaa111.equals("1")) {
/* 435 */       aa50.setAae011("13800080");
/*     */     } else {
/* 437 */       aa50.setAae011("13800083");
/*     */     } 
/*     */     
/* 440 */     sess.update(aa50);
/* 441 */     sess.flush();
/*     */     
/* 443 */     SysCal syscal = new SysCal();
/* 444 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, this.ic09DTO.getAaz308());
/* 445 */     if (ic09.getAae002() != syscal.getPyym()) {
/* 446 */       ic09.setAae002(syscal.getPyym());
/* 447 */       sess.update(ic09);
/*     */     } 
/* 449 */     sess.flush();
/*     */     
/* 451 */     Long aac001 = this.ic09DTO.getAac001();
/*     */ 
/*     */     
/* 454 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11')");
/* 455 */     ic10Query.setLong("aac001", aac001.longValue());
/*     */     
/* 457 */     List<Ic10> ic10Lst = ic10Query.list();
/* 458 */     if (ic10Lst.isEmpty()) {
/* 459 */       Ic10 ic10 = new Ic10();
/* 460 */       Ic10Id ic10Id = new Ic10Id();
/* 461 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 462 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 463 */       ic10Id.setAae140(this.ic09DTO.getAae140());
/* 464 */       ic10.setId(ic10Id);
/* 465 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 466 */       sess.save(ic10);
/*     */     } else {
/* 468 */       Ic10 ic10 = ic10Lst.get(0);
/* 469 */       Long ekc002 = ic10.getEkc002();
/* 470 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 471 */       ic10.setEkc002(ekc002);
/* 472 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 476 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/* 477 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 479 */     List<Ac60> ac60Lst = ac60Query.list();
/* 480 */     if (ac60Lst.isEmpty()) {
/* 481 */       Ac60 ac60 = new Ac60();
/* 482 */       Ac60Id ac60Id = new Ac60Id();
/* 483 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 484 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 485 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 486 */       ac60.setId(ac60Id);
/* 487 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 489 */       ac60.setAae116("0");
/* 490 */       sess.save(ac60);
/*     */     } else {
/* 492 */       Ac60 ac60 = ac60Lst.get(0);
/* 493 */       Ac60Id ac60Id = new Ac60Id();
/* 494 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 495 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 496 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 497 */       ac60.setId(ac60Id);
/* 498 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 500 */       ac60.setAae116("0");
/* 501 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 506 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11'))")
/* 507 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 508 */     for (i = 0; i < ac61List.size(); i++) {
/* 509 */       sess.delete(ac61List.get(i));
/*     */     }
/* 511 */     sess.flush();
/* 512 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 513 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(i);
/* 514 */       Ac61 ac61 = new Ac61();
/* 515 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 516 */       ac61.setAaz179(aaz179);
/* 517 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 518 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 519 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 520 */       if (benefitConfirmItemDTO.getAaa036().equals("103075") || benefitConfirmItemDTO.getAaa036().equals("103067") || 
/* 521 */         benefitConfirmItemDTO.getAaa036().equals("103068")) {
/* 522 */         ac61.setAae041(Long.valueOf(201201L));
/*     */       } else {
/* 524 */         ac61.setAae041(this.ic09DTO.getEae007());
/*     */       } 
/* 526 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 529 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), this.ic09DTO.getAaz308());
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getTueiXTime(Long aac001, String aac155) throws AppException {
/* 535 */     HBSession sess = HBUtil.getHBSession();
/* 536 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 537 */     query_ac10.setLong("aac001", aac001.longValue());
/* 538 */     query_ac10.setString("aac155", aac155);
/* 539 */     List<Ac10> list = query_ac10.list();
/* 540 */     if (list != null && !list.isEmpty()) {
/* 541 */       return ((Ac10)list.get(0)).getAac156();
/*     */     }
/* 543 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\LandSpecialBenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

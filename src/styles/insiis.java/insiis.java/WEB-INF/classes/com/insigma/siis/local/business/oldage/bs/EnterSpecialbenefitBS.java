/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.AlertRetireEbentBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitConfirmItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitPublicBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitConfirmItemInfoChangeBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.EnterbenefitConfirmEventBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeBenefitCalcBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.RecalDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.RetireAdminAuditDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa1;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2;
/*     */ import com.insigma.siis.local.business.oldage.entity.Iaa2Id;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic08;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic09;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic10Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterSpecialbenefitBS
/*     */   extends BSSupport implements IEvent {
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private List<AcceptItemsDTO> iaa2ItemLst;
/*     */   private RelationDTO relationDTO;
/*     */   
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  61 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  64 */     List<Ac10> list_ac10 = sess.createQuery("from Ac10 where aac155 in('EAC300','EAC301','EAC302','EAC303') and aac001=" + aac001).list();
/*  65 */     if (list_ac10 == null || list_ac10.size() <= 0) {
/*  66 */       throw new AppException("璇ヤ汉鍛樹笉鏄?21閫€浼戜汉鍛橈紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  71 */     List<Ac60> ac60temp = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('13','16') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/*  72 */     if (ac60temp.size() > 0) {
/*  73 */       throw new AppException("璇ヤ汉鍛樿繕鍦ㄤ韩鍙楀叾浠栧吇鑰佸緟閬囷紝璇峰厛缁堟鍏跺緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  78 */     List<Ac60> ac60_jb = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/*  79 */     if (ac60_jb.size() > 0) {
/*  80 */       throw new AppException("璇ヤ汉鍛樿繕鍦ㄤ韩鍙楀煄涔″眳姘戝吇鑰佸緟閬囷紝璇峰厛缁堟鍏跺緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  86 */     List<Ic09> ic09List = sess.createQuery("from Ic09 a where a.aac001=:aac001 and a.eic081 is not null order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/*  87 */     if (ic09List.size() > 0) {
/*  88 */       Long aaz002 = ((Ic09)ic09List.get(0)).getAaz002();
/*  89 */       Ae02 ae02 = (Ae02)sess.get(Ae02.class, aaz002);
/*  90 */       if (ae02 != null && ae02.getAae016().equals("0")) {
/*  91 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔牳瀹氾紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*  93 */       if (((Ic09)ic09List.get(0)).getEie001().equals("1")) {
/*  94 */         if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/*  95 */           throw new AppException("璇ヤ汉鍛樿繕鍦ㄩ鍙戝吇鑰侀噾,璇峰姙鐞嗚繃閫€浼戝緟閬囨牳瀹氾紒");
/*     */         }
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
/*     */ 
/*     */         
/* 119 */         Long long_ = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*     */         
/* 121 */         if (long_ == null) {
/* 122 */           long_ = (new SysCal()).getPjym();
/*     */         }
/* 124 */         (new EnterbenefitConfirmEventBS()).newElementInfo(aac001, long_);
/*     */       
/*     */       }
/* 127 */       else if (param1.equals("RTTRMT_CALC_SPEC") && !((Ic09)ic09List.get(0)).getEie001().equals("1")) {
/* 128 */         throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗚繃閫€浼戝緟閬囨牳瀹氾紒");
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 133 */       List<Ic10> ic10List = sess.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10' and a.eic081 is not null").setLong("aac001", aac001.longValue()).list();
/* 134 */       if (ic10List.isEmpty()) {
/* 135 */         if (param1.equals("RTTRMT_CALC_SPEC_PATCH")) {
/* 136 */           throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗛€€浼戝緟閬囨牳瀹氾紒");
/*     */         }
/*     */       }
/* 139 */       else if (param1.equals("RTTRMT_CALC_SPEC")) {
/* 140 */         throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗚繃閫€浼戝緟閬囨牳瀹氾紒");
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 145 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/*     */     
/* 147 */     Ac01 ac01_temp = (Ac01)sess.load(Ac01.class, aac001);
/*     */ 
/*     */     
/* 150 */     dto.setAac014(ac01_temp.getAac014());
/* 151 */     dto.setAac015(ac01_temp.getAac015());
/* 152 */     dto.setAac020(ac01_temp.getAac020());
/* 153 */     dto.setAae005(ac01_temp.getAae005());
/* 154 */     dto.setAae006(ac01_temp.getAae006());
/* 155 */     dto.setAae007(ac01_temp.getAae007());
/* 156 */     dto.setAic334s(DateUtil.numDateToStr(ac01_temp.getAac006()));
/*     */     
/* 158 */     String aae140 = "10";
/* 159 */     dto.setAae140(aae140);
/*     */     
/* 161 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*     */     
/* 163 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/*     */ 
/*     */     
/* 166 */     if (personelDto.getEac070().equals("0")) {
/* 167 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗭紙鍦ㄨ亴杞€€浼戯級涓氬姟锛?);
/*     */     }
/*     */     
/* 170 */     dto.setAae200(new Long(0L));
/* 171 */     if (personelDto.getAic001() != null && personelDto.getAic001().longValue() > 0L) {
/* 172 */       dto.setAae200(personelDto.getAic001());
/*     */     }
/*     */     
/* 175 */     Long aaz001 = null;
/* 176 */     if (personelDto.getEac070().equals("1")) {
/*     */       
/* 178 */       aaz001 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001();
/* 179 */       Query query = HBUtil.getHBSession().createQuery("from Ic08 a where a.aac001=:aac001");
/* 180 */       query.setLong("aac001", aac001.longValue());
/* 181 */       List<Ic08> ic08List = query.list();
/* 182 */       if (!ic08List.isEmpty()) {
/* 183 */         Ic08 ic08 = ic08List.get(0);
/* 184 */         aaz001 = ic08.getAaz001();
/*     */       } 
/*     */     } else {
/* 187 */       List<Ac60> ac60List = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','13')").setLong("aac001", aac001.longValue()).list();
/* 188 */       aaz001 = ((Ac60)ac60List.get(0)).getAaz001();
/*     */     } 
/*     */     
/* 191 */     BenefitPublicBS.isUserArea(aaz001);
/*     */ 
/*     */ 
/*     */     
/* 195 */     dto.setAaz001(aaz001);
/* 196 */     dto.setAaz159(personelDto.getAaz159());
/* 197 */     dto.setAic161("20");
/*     */ 
/*     */     
/* 200 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/* 201 */     dto.setAab001(ab01.getAab001());
/*     */     
/* 203 */     Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*     */     
/* 205 */     if (aic162 == null) {
/* 206 */       dto.setAic162t((new SysCal()).getPjym());
/* 207 */       dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */     } else {
/* 209 */       dto.setAic162t(aic162);
/* 210 */       dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */     } 
/*     */ 
/*     */     
/* 214 */     String eac304 = getTueiXTime(aac001, "EAC304");
/* 215 */     if (eac304 != null) {
/* 216 */       dto.setEac304(new Long(eac304));
/*     */     } else {
/* 218 */       dto.setEac304(new Long(0L));
/*     */     } 
/*     */ 
/*     */     
/* 222 */     String aac022 = getTueiXTime(aac001, "AAC022");
/* 223 */     if (aac022 != null) {
/* 224 */       dto.setAac022(new Long(aac022));
/*     */     } else {
/* 226 */       dto.setAac022(new Long(0L));
/*     */     } 
/*     */ 
/*     */     
/* 230 */     String eac310 = getTueiXTime(aac001, "EAC310");
/* 231 */     if (eac310 != null) {
/* 232 */       dto.setEac310(eac310);
/*     */     } else {
/* 234 */       dto.setEac310("0");
/*     */     } 
/*     */     
/* 237 */     return dto;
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
/* 248 */     List<CalcRuleDTO> iaa1Lst = new ArrayList<CalcRuleDTO>();
/* 249 */     Query aa01query = HBUtil.getHBSession().createQuery("select t.aaa005 from Aa01 t where t.aaa001=:param1");
/* 250 */     aa01query.setString("param1", param1);
/* 251 */     String aaa005 = aa01query.list().get(0).toString();
/* 252 */     Query query = HBUtil.getHBSession().createQuery("from Iaa1 t where t.id.eia003=:aaa005 order by eia004");
/* 253 */     query.setString("aaa005", aaa005);
/* 254 */     List<Iaa1> iaa1It = query.list();
/* 255 */     if (!iaa1It.isEmpty()) {
/* 256 */       for (int i = 0; i < iaa1It.size(); i++) {
/* 257 */         CalcRuleDTO calRuleDTO = new CalcRuleDTO();
/* 258 */         BeanUtil.propertyCopy(iaa1It.get(i), calRuleDTO);
/* 259 */         String eia003 = ((Iaa1)iaa1It.get(i)).getId().getEia003();
/* 260 */         String eia004 = ((Iaa1)iaa1It.get(i)).getId().getEia004();
/* 261 */         String aaa036 = ((Iaa1)iaa1It.get(i)).getAaa036();
/* 262 */         if (aaa036 != null && aaa036 != "") {
/* 263 */           Query newQuery = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 264 */           newQuery.setString("aaa036", aaa036);
/* 265 */           List<String> aaa037Lst = newQuery.list();
/* 266 */           if (!aaa037Lst.isEmpty()) {
/* 267 */             calRuleDTO.setAaa037(aaa037Lst.get(0));
/*     */           }
/*     */         } 
/* 270 */         calRuleDTO.setEia003(eia003);
/* 271 */         calRuleDTO.setEia004(eia004);
/* 272 */         iaa1Lst.add(calRuleDTO);
/*     */       } 
/*     */     }
/* 275 */     return iaa1Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/* 285 */     Query query = HBUtil.getHBSession().createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10'");
/* 286 */     query.setLong("aac001", aac001.longValue());
/* 287 */     List<Ic10> oldLst = query.list();
/* 288 */     RecalDTO recalDTO = new RecalDTO();
/* 289 */     if (!oldLst.isEmpty()) {
/* 290 */       BeanUtil.propertyCopy(oldLst.get(0), recalDTO);
/* 291 */       recalDTO.setAic162t(new Long(DateUtil.getYM(((Ic10)oldLst.get(0)).getAic162()).intValue()));
/* 292 */       recalDTO.setAic334s(DateUtil.numDateToStr(((Ic10)oldLst.get(0)).getAic334()));
/* 293 */       Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='10'").setLong("aac001", aac001.longValue());
/* 294 */       if (ac60Query.list().isEmpty()) {
/* 295 */         throw new AppException("瀹氭湡寰呴亣妗ｆ鏁版嵁鏈夎锛?);
/*     */       }
/* 297 */       Ac60 ac60 = ac60Query.list().get(0);
/* 298 */       if (ac60.getAae116().equals("1"))
/* 299 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸鏆傚仠鐘舵€?涓嶈兘浜屾璁″彂锛?); 
/* 300 */       if (ac60.getAae116().equals("2")) {
/* 301 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸缁堟鐘舵€?涓嶈兘浜屾璁″彂锛?);
/*     */       }
/*     */       
/* 304 */       BeanUtil.propertyCopy(ac60Query.list().get(0), recalDTO);
/* 305 */       return recalDTO;
/*     */     } 
/* 307 */     recalDTO.setEae007(Long.valueOf(1L));
/*     */     
/* 309 */     return recalDTO;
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
/* 321 */     CalcResultDTO calcResultDTO = new CalcResultDTO();
/* 322 */     OldAgeBenefitCalcBS oldAgeBenefitCalcBS = new OldAgeBenefitCalcBS(iaa1Lst);
/* 323 */     oldAgeBenefitCalcBS.calc();
/* 324 */     List<CalcRuleDTO> ruleList = oldAgeBenefitCalcBS.getCalcRuleList();
/*     */     
/* 326 */     calcResultDTO.setRuleList(ruleList);
/* 327 */     calcResultDTO.setResultList(BenefitConfirmItemInfoChangeBS.calcResultItems(ruleList));
/* 328 */     calcResultDTO.setElementList(BenefitConfirmItemInfoChangeBS.loadElementItems(ruleList));
/* 329 */     calcResultDTO.setOldAgeLowFeeList(BenefitConfirmItemInfoChangeBS.loadoldAgeLowFee(ruleList));
/*     */     
/* 331 */     return calcResultDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTueiXTime(Long aac001, String aac155) throws AppException {
/* 336 */     HBSession sess = HBUtil.getHBSession();
/* 337 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 338 */     query_ac10.setLong("aac001", aac001.longValue());
/* 339 */     query_ac10.setString("aac155", aac155);
/* 340 */     List<Ac10> list = query_ac10.list();
/* 341 */     if (list != null && !list.isEmpty()) {
/* 342 */       return ((Ac10)list.get(0)).getAac156();
/*     */     }
/* 344 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 355 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 357 */     SysCal syscal = new SysCal();
/* 358 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, this.ic09DTO.getAaz308());
/* 359 */     if (ic09.getAae002() != syscal.getPyym()) {
/* 360 */       ic09.setAae002(syscal.getPyym());
/* 361 */       sess.update(ic09);
/*     */     } 
/* 363 */     sess.flush();
/*     */     
/* 365 */     Long aac001 = this.ic09DTO.getAac001();
/*     */ 
/*     */     
/* 368 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11')");
/* 369 */     ic10Query.setLong("aac001", aac001.longValue());
/*     */     
/* 371 */     List<Ic10> ic10Lst = ic10Query.list();
/* 372 */     if (ic10Lst.isEmpty()) {
/* 373 */       Ic10 ic10 = new Ic10();
/* 374 */       Ic10Id ic10Id = new Ic10Id();
/* 375 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 376 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 377 */       ic10Id.setAae140(this.ic09DTO.getAae140());
/* 378 */       ic10.setId(ic10Id);
/* 379 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 380 */       sess.save(ic10);
/*     */     } else {
/* 382 */       Ic10 ic10 = ic10Lst.get(0);
/* 383 */       Long ekc002 = ic10.getEkc002();
/* 384 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 385 */       ic10.setEkc002(ekc002);
/* 386 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 390 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/* 391 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 393 */     List<Ac60> ac60Lst = ac60Query.list();
/* 394 */     if (ac60Lst.isEmpty()) {
/* 395 */       Ac60 ac60 = new Ac60();
/* 396 */       Ac60Id ac60Id = new Ac60Id();
/* 397 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 398 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 399 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 400 */       ac60.setId(ac60Id);
/* 401 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 403 */       ac60.setAae116("0");
/* 404 */       sess.save(ac60);
/*     */     } else {
/* 406 */       Ac60 ac60 = ac60Lst.get(0);
/* 407 */       Ac60Id ac60Id = new Ac60Id();
/* 408 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 409 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 410 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 411 */       ac60.setId(ac60Id);
/* 412 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 414 */       ac60.setAae116("0");
/* 415 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 420 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11'))")
/* 421 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 422 */     for (i = 0; i < ac61List.size(); i++) {
/* 423 */       sess.delete(ac61List.get(i));
/*     */     }
/* 425 */     sess.flush();
/* 426 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 427 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(i);
/* 428 */       Ac61 ac61 = new Ac61();
/* 429 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 430 */       ac61.setAaz179(aaz179);
/* 431 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 432 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 433 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 434 */       if (benefitConfirmItemDTO.getAaa036().equals("103075") || benefitConfirmItemDTO.getAaa036().equals("103067") || 
/* 435 */         benefitConfirmItemDTO.getAaa036().equals("103068")) {
/* 436 */         ac61.setAae041(Long.valueOf(201201L));
/*     */       } else {
/* 438 */         ac61.setAae041(this.ic09DTO.getEae007());
/*     */       } 
/* 440 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 443 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), this.ic09DTO.getAaz308());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 453 */     HBSession sess = HBUtil.getHBSession();
/* 454 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 455 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 456 */     this.ic09DTO = new AcceptConfirmDTO();
/* 457 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 458 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 459 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 460 */     query.setLong("aaz308", aaz308.longValue());
/* 461 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 462 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 463 */     while (ac73Lst.hasNext()) {
/* 464 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 465 */       Ac73 ac73 = ac73Lst.next();
/* 466 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 467 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 468 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 469 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/* 470 */       if (aa17.getEae004().equals("0")) {
/* 471 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 481 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 483 */     Query ab03Query = sess.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 484 */     ab03Query.setLong("aaz001", this.ic09DTO.getAae199().longValue());
/* 485 */     Ab03 ab03 = (Ab03)ab03Query.uniqueResult();
/*     */     
/* 487 */     if (ab03 == null) {
/* 488 */       ab03 = new Ab03();
/* 489 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/* 490 */       ab03.setAaz001(this.ic09DTO.getAae199());
/* 491 */       ab03.setAaz312("AAA111");
/*     */       
/* 493 */       String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 494 */       if (username.equals("13800079") || username.equals("13800081") || username.equals("dingl")) {
/* 495 */         ab03.setAaz313("0");
/* 496 */       } else if (username.equals("13800077") || username.equals("13800080")) {
/* 497 */         ab03.setAaz313("1");
/*     */       } else {
/* 499 */         ab03.setAaz313("2");
/*     */       } 
/* 501 */       sess.save(ab03);
/*     */     } 
/*     */     
/* 504 */     Ic09 ic09 = new Ic09();
/* 505 */     BeanUtil.propertyCopy(this.ic09DTO, ic09);
/* 506 */     ic09.setAkc021("1");
/* 507 */     sess.save(ic09);
/* 508 */     Ac72 ac72 = new Ac72();
/* 509 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 510 */     sess.save(ac72);
/* 511 */     Long aaz308 = this.ic09DTO.getAaz308(); int i;
/* 512 */     for (i = 0; i < this.iaa2ItemLst.size(); i++) {
/* 513 */       Iaa2 iaa2 = new Iaa2();
/* 514 */       Iaa2Id iaa2Id = new Iaa2Id();
/* 515 */       iaa2Id.setEia003(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia003());
/* 516 */       iaa2Id.setEia004(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia004());
/* 517 */       iaa2Id.setAaz308(aaz308);
/* 518 */       iaa2.setEia008(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia008());
/* 519 */       iaa2.setId(iaa2Id);
/* 520 */       sess.save(iaa2);
/*     */     } 
/*     */     
/* 523 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 524 */       Ac73 ac73 = new Ac73();
/* 525 */       Ac73Id ac73Id = new Ac73Id();
/* 526 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 527 */       ac73Id.setAaz308(aaz308);
/* 528 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 529 */       ac73.setId(ac73Id);
/* 530 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 533 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/* 538 */     return this.ic09DTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/* 543 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 548 */     return this.ac73ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 553 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<AcceptItemsDTO> getIaa2ItemLst() {
/* 558 */     return this.iaa2ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIaa2ItemLst(List<AcceptItemsDTO> iaa2ItemLst) {
/* 563 */     this.iaa2ItemLst = iaa2ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/* 568 */     return this.relationDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/* 573 */     this.relationDTO = relationDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterSpecialbenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

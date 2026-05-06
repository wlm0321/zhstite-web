/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopleInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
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
/*     */ import com.insigma.siis.local.business.common.entity.Aa01;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn2;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.AcceptItemsDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitConfirmItemInfoChangeBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcResultDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.CalcRuleDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeBenefitCalcBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeElementDTO;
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
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic13;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic13Id;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterbenefitConfirmEventBS extends BSSupport implements IEvent {
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/*  65 */     return this.relationDTO;
/*     */   }
/*     */   private List<AcceptItemsDTO> iaa2ItemLst; RelationDTO relationDTO;
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/*  69 */     this.relationDTO = relationDTO;
/*     */   }
/*     */   
/*     */   public String checkTreat(Long aac001) throws AppException {
/*  73 */     HBSession sess = HBUtil.getHBSession();
/*  74 */     Query query = sess.createQuery("from Ac01 where aac001=:aac001");
/*  75 */     query.setLong("aac001", aac001.longValue());
/*  76 */     List<Ac01> li_ac01 = query.list();
/*  77 */     String tip = "";
/*     */ 
/*     */     
/*  80 */     if (li_ac01.size() > 0) {
/*  81 */       QmcbService qs = new QmcbService();
/*  82 */       int errcode = qs.qmcb_6331_code(null, null, null, (
/*  83 */           (Ac01)li_ac01.get(0)).getAae135());
/*  84 */       if (errcode != 1) {
/*  85 */         List list = sess
/*  86 */           .createSQLQuery(
/*  87 */             "select aac002 from QMCB_CX_BC22 where aac002= '" + (
/*  88 */             (Ac01)li_ac01.get(0)).getAae135() + 
/*  89 */             "' and aae116='1' and aab301 not in('330499','330400') and aae140 in" + 
/*  90 */             "('110','120','210','410','510','310','320','150','160','170')")
/*  91 */           .list();
/*     */       }
/*     */     } 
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
/*     */ 
/*     */     
/* 118 */     return tip;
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
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/* 132 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 134 */     Query query_ac10 = sess
/* 135 */       .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155 in ('EAC300','EAC301','EAC302','EAC303') and a.aac156 !='0'");
/* 136 */     query_ac10.setLong("aac001", aac001.longValue());
/* 137 */     List<Ac10> list = query_ac10.list();
/* 138 */     if (list != null && !list.isEmpty()) {
/* 139 */       throw new AppException("璇ヤ汉鍛樻槸221閫€浼戜汉鍛橈紝涓嶈兘鍐嶈妯″潡璁″彂锛?);
/*     */     }
/*     */ 
/*     */     
/* 143 */     List<Ic09> ic09List = sess
/* 144 */       .createQuery(
/* 145 */         "from Ic09 a where a.aac001=:aac001 and a.aae140='10' order by a.aaz308 desc")
/* 146 */       .setLong("aac001", aac001.longValue()).list();
/* 147 */     if (ic09List.size() > 0) {
/* 148 */       Long aaz002 = ((Ic09)ic09List.get(0)).getAaz002();
/* 149 */       Ae02 ae02 = (Ae02)sess.get(Ae02.class, aaz002);
/* 150 */       if (ae02 != null && ae02.getAae016().equals("0")) {
/* 151 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔牳瀹氾紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*     */       
/* 154 */       if (((Ic09)ic09List.get(0)).getEie001().equals("1")) {
/* 155 */         if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/* 156 */           throw new AppException("璇ヤ汉鍛樿繕鍦ㄩ鍙戝吇鑰侀噾,璇峰姙鐞嗚繃閫€浼戝緟閬囨牳瀹氾紒");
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 187 */         Long long_ = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*     */         
/* 189 */         if (long_ == null) {
/* 190 */           long_ = (new SysCal()).getPjym();
/*     */         }
/* 192 */         newElementInfo(aac001, long_);
/*     */       
/*     */       }
/* 195 */       else if (param1.equals("RTTRMT_CALC_CORP")) {
/* 196 */         throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗚繃閫€浼戝緟閬囨牳瀹氾紒");
/*     */       } 
/*     */     } else {
/*     */       
/* 200 */       List<Ic10> ic10List = sess
/* 201 */         .createQuery(
/* 202 */           "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10'")
/* 203 */         .setLong("aac001", aac001.longValue()).list();
/* 204 */       if (ic10List.isEmpty()) {
/* 205 */         if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/* 206 */           throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗛€€浼戝緟閬囨牳瀹氾紒");
/*     */         }
/*     */       }
/* 209 */       else if (param1.equals("RTTRMT_CALC_CORP")) {
/* 210 */         throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗚繃閫€浼戝緟閬囨牳瀹氾紒");
/*     */       } 
/*     */     } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 241 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/*     */     
/* 243 */     Ac01 ac01_temp = (Ac01)sess.load(Ac01.class, aac001);
/* 244 */     dto.setEab009(ac01_temp.getEab009());
/* 245 */     dto.setEab030(ac01_temp.getEab030());
/* 246 */     dto.setAac014(ac01_temp.getAac014());
/* 247 */     dto.setAac015(ac01_temp.getAac015());
/* 248 */     dto.setAac020(ac01_temp.getAac020());
/* 249 */     dto.setAae005(ac01_temp.getAae005());
/* 250 */     dto.setAae006(ac01_temp.getAae006());
/* 251 */     dto.setAae007(ac01_temp.getAae007());
/* 252 */     dto.setAic334s(DateUtil.numDateToStr(ac01_temp.getAac006()));
/*     */     
/* 254 */     String aae140 = "";
/* 255 */     if (param1.equals("RTTRMT_CALC_CORP") || 
/* 256 */       param1.equals("RTTRMT_CALC_CORP_PATCH") || 
/* 257 */       param1.equals("RTTRMT_CALC_CORP_XXZQ")) {
/* 258 */       aae140 = "10";
/* 259 */     } else if (param1.equals("RTTRMT_CALC_GOV") || 
/* 260 */       param1.equals("RTTRMT_CALC_GOV_PATCH")) {
/* 261 */       aae140 = "11";
/*     */     } else {
/* 263 */       throw new AppException("閫€浼戣鍙戠被鍨嬭缃笉姝ｇ‘锛?);
/*     */     } 
/* 265 */     dto.setAae140(aae140);
/*     */     
/* 267 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/* 268 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonUnit(
/* 269 */         aac001, aae140);
/*     */ 
/*     */ 
/*     */     
/* 273 */     if (personelDto.getEac070().equals("0")) {
/* 274 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗭紙鍦ㄨ亴杞€€浼戯級涓氬姟锛?);
/*     */     }
/*     */     
/* 277 */     dto.setAae200(new Long(0L));
/* 278 */     if (personelDto.getAic001() != null && personelDto.getAic001().longValue() > 0L) {
/* 279 */       dto.setAae200(personelDto.getAic001());
/*     */     }
/*     */     
/* 282 */     Long aaz001 = null;
/* 283 */     if (personelDto.getEac070().equals("1")) {
/* 284 */       aaz001 = personelDto.getAaz001();
/* 285 */       Query query = HBUtil.getHBSession().createQuery(
/* 286 */           "from Ic08 a where a.aac001=:aac001");
/* 287 */       query.setLong("aac001", aac001.longValue());
/* 288 */       List<Ic08> ic08List = query.list();
/* 289 */       if (!ic08List.isEmpty()) {
/* 290 */         Ic08 ic08 = ic08List.get(0);
/* 291 */         aaz001 = ic08.getAaz001();
/*     */       } 
/*     */     } else {
/* 294 */       List<Ac60> list1 = sess
/* 295 */         .createQuery(
/* 296 */           "from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','13')")
/* 297 */         .setLong("aac001", aac001.longValue()).list();
/* 298 */       aaz001 = ((Ac60)list1.get(0)).getAaz001();
/*     */     } 
/*     */     
/* 301 */     if (!BenefitPublicBS.isUserArea(aaz001)) {
/* 302 */       throw new AppException("鎮ㄦ病鏈夎鍗曚綅鐨勬搷浣滄潈闄愶紒");
/*     */     }
/*     */     
/* 305 */     dto.setAaz001(aaz001);
/* 306 */     dto.setAaz159(personelDto.getAaz159());
/* 307 */     dto.setAic161("20");
/*     */     
/* 309 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/* 310 */     dto.setAab001(ab01.getAab001());
/*     */     
/* 312 */     Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*     */     
/* 314 */     if (aic162 == null) {
/* 315 */       dto.setAic162t((new SysCal()).getPjym());
/* 316 */       dto.setAic162(
/* 317 */           DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */     } else {
/* 319 */       dto.setAic162t(aic162);
/* 320 */       dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 331 */     if (param1.equals("RTTRMT_CALC_CORP_XXZQ")) {
/*     */       
/* 333 */       String eac304 = getTueiXTime(aac001, "EAC304");
/* 334 */       if (eac304 != null) {
/* 335 */         dto.setEac304(new Long(eac304));
/*     */       } else {
/* 337 */         dto.setEac304(new Long(0L));
/*     */       } 
/*     */     } else {
/* 340 */       dto.setEac304(new Long(0L));
/*     */     } 
/*     */     
/* 343 */     List<Ac60> ac60List = sess
/* 344 */       .createQuery(
/* 345 */         "from Ac60 a where a.id.aac001=:aac001 and a.aae116='0' and a.id.eae003 in ('50') ")
/* 346 */       .setLong("aac001", aac001.longValue()).list();
/* 347 */     Long aae002s = (new SysCal()).getPyym();
/* 348 */     if (!ac60List.isEmpty()) {
/* 349 */       Long eae008 = ((Ac60)ac60List.get(0)).getEae008();
/* 350 */       if (eae008.longValue() > aae002s.longValue()) {
/* 351 */         throw new AppException("璇ヤ汉鍛樺け涓氶噾杩樺浜庢甯哥敵棰嗙姸鎬侊紝鍏昏€佽鍙戝墠锛岃鍏堢粓姝㈣浜虹殑澶变笟寰呴亣鍙戞斁");
/*     */       }
/*     */     } 
/*     */     
/* 355 */     return dto;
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
/*     */   public void getPerInfo_Qmcb(String aae135, String param1) throws AppException {
/* 367 */     String aae140 = "";
/* 368 */     if (param1.equals("RTTRMT_CALC_CORP") || 
/* 369 */       param1.equals("RTTRMT_CALC_CORP_PATCH") || 
/* 370 */       param1.equals("RTTRMT_CALC_CORP_XXZQ")) {
/* 371 */       aae140 = "10";
/* 372 */     } else if (param1.equals("RTTRMT_CALC_GOV") || 
/* 373 */       param1.equals("RTTRMT_CALC_GOV_PATCH")) {
/* 374 */       aae140 = "11";
/*     */     } else {
/* 376 */       throw new AppException("閫€浼戣鍙戠被鍨嬭缃笉姝ｇ‘锛?);
/*     */     } 
/* 378 */     (new QmcbService()).qmcb_6331(null, null, aae140, aae135);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/* 389 */     Query query = 
/* 390 */       HBUtil.getHBSession()
/* 391 */       .createQuery(
/* 392 */         "from Ic10 a where a.id.aac001=:aac001 and a.id.aae140 in ('10','11')");
/* 393 */     query.setLong("aac001", aac001.longValue());
/* 394 */     List<Ic10> oldLst = query.list();
/* 395 */     RecalDTO recalDTO = new RecalDTO();
/* 396 */     if (!oldLst.isEmpty()) {
/*     */       
/* 398 */       BeanUtil.propertyCopy(oldLst.get(0), recalDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 405 */       recalDTO.setAic162t(new Long(DateUtil.getYM((
/* 406 */               (Ic10)oldLst.get(0)).getAic162()).intValue()));
/* 407 */       recalDTO.setAic334s(
/* 408 */           DateUtil.numDateToStr(((Ic10)oldLst.get(0)).getAic334()));
/* 409 */       Query ac60Query = 
/* 410 */         HBUtil.getHBSession()
/* 411 */         .createQuery(
/* 412 */           "from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in('10','11')")
/* 413 */         .setLong("aac001", aac001.longValue());
/* 414 */       if (ac60Query.list().isEmpty()) {
/* 415 */         throw new AppException("瀹氭湡寰呴亣妗ｆ鏁版嵁鏈夎锛?);
/*     */       }
/* 417 */       Ac60 ac60 = ac60Query.list().get(0);
/* 418 */       if (ac60.getAae116().equals("1"))
/* 419 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸鏆傚仠鐘舵€?涓嶈兘浜屾璁″彂锛?); 
/* 420 */       if (ac60.getAae116().equals("2")) {
/* 421 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸缁堟鐘舵€?涓嶈兘浜屾璁″彂锛?);
/*     */       }
/*     */       
/* 424 */       BeanUtil.propertyCopy(ac60Query.list().get(0), recalDTO);
/* 425 */       return recalDTO;
/*     */     } 
/* 427 */     recalDTO.setEae007(Long.valueOf(1L));
/*     */     
/* 429 */     return recalDTO;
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
/*     */   public List<CalcRuleDTO> retrieveCalcRule(String param1) throws AppException {
/* 441 */     List<CalcRuleDTO> iaa1Lst = new ArrayList<CalcRuleDTO>();
/* 442 */     Query aa01query = HBUtil.getHBSession().createQuery(
/* 443 */         "select t.aaa005 from Aa01 t where t.aaa001=:param1");
/* 444 */     aa01query.setString("param1", param1);
/* 445 */     String aaa005 = aa01query.list().get(0).toString();
/* 446 */     Query query = HBUtil.getHBSession().createQuery(
/* 447 */         "from Iaa1 t where t.id.eia003=:aaa005 order by eia004");
/* 448 */     query.setString("aaa005", aaa005);
/* 449 */     List<Iaa1> iaa1It = query.list();
/* 450 */     if (!iaa1It.isEmpty()) {
/* 451 */       for (int i = 0; i < iaa1It.size(); i++) {
/* 452 */         CalcRuleDTO calRuleDTO = new CalcRuleDTO();
/* 453 */         BeanUtil.propertyCopy(iaa1It.get(i), calRuleDTO);
/* 454 */         String eia003 = ((Iaa1)iaa1It.get(i)).getId().getEia003();
/* 455 */         String eia004 = ((Iaa1)iaa1It.get(i)).getId().getEia004();
/* 456 */         String aaa036 = ((Iaa1)iaa1It.get(i)).getAaa036();
/* 457 */         if (aaa036 != null && aaa036 != "") {
/* 458 */           Query newQuery = 
/* 459 */             HBUtil.getHBSession()
/* 460 */             .createQuery(
/* 461 */               "select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 462 */           newQuery.setString("aaa036", aaa036);
/* 463 */           List<String> aaa037Lst = newQuery.list();
/* 464 */           if (!aaa037Lst.isEmpty()) {
/* 465 */             calRuleDTO.setAaa037(aaa037Lst.get(0));
/*     */           }
/*     */         } 
/* 468 */         calRuleDTO.setEia003(eia003);
/* 469 */         calRuleDTO.setEia004(eia004);
/* 470 */         iaa1Lst.add(calRuleDTO);
/*     */       } 
/*     */     }
/* 473 */     return iaa1Lst;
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
/*     */   public CalcResultDTO calcBenefit(List<CalcRuleDTO> iaa1Lst) throws AppException {
/* 510 */     CalcResultDTO calcResultDTO = new CalcResultDTO();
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
/* 532 */     OldAgeBenefitCalcBS oldAgeBenefitCalcBS = new OldAgeBenefitCalcBS(
/* 533 */         iaa1Lst);
/* 534 */     oldAgeBenefitCalcBS.calc();
/* 535 */     List<CalcRuleDTO> ruleList = oldAgeBenefitCalcBS.getCalcRuleList();
/*     */     
/* 537 */     calcResultDTO.setRuleList(ruleList);
/* 538 */     calcResultDTO.setResultList(
/* 539 */         BenefitConfirmItemInfoChangeBS.calcResultItems(ruleList));
/* 540 */     calcResultDTO.setElementList(
/* 541 */         BenefitConfirmItemInfoChangeBS.loadElementItems(ruleList));
/* 542 */     calcResultDTO.setOldAgeLowFeeList(
/* 543 */         BenefitConfirmItemInfoChangeBS.loadoldAgeLowFee(ruleList));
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
/* 565 */     return calcResultDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 575 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 577 */     SysCal syscal = new SysCal();
/* 578 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, this.ic09DTO.getAaz308());
/* 579 */     if (ic09.getAae002() != syscal.getPyym()) {
/* 580 */       ic09.setAae002(syscal.getPyym());
/* 581 */       sess.update(ic09);
/*     */     } 
/* 583 */     sess.flush();
/*     */     
/* 585 */     Long aac001 = this.ic09DTO.getAac001();
/*     */ 
/*     */     
/* 588 */     Query ic10Query = sess
/* 589 */       .createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11')");
/* 590 */     ic10Query.setLong("aac001", aac001.longValue());
/*     */     
/* 592 */     List<Ic10> ic10Lst = ic10Query.list();
/* 593 */     if (ic10Lst.isEmpty()) {
/* 594 */       Ic10 ic10 = new Ic10();
/* 595 */       Ic10Id ic10Id = new Ic10Id();
/* 596 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 597 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 598 */       ic10Id.setAae140(this.ic09DTO.getAae140());
/* 599 */       ic10.setId(ic10Id);
/* 600 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 601 */       sess.save(ic10);
/*     */     } else {
/* 603 */       Ic10 ic10 = ic10Lst.get(0);
/* 604 */       Long ekc002 = ic10.getEkc002();
/* 605 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 606 */       ic10.setEkc002(ekc002);
/* 607 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 611 */     Query ac60Query = sess
/* 612 */       .createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/* 613 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 615 */     List<Ac60> ac60Lst = ac60Query.list();
/* 616 */     if (ac60Lst.isEmpty()) {
/* 617 */       Ac60 ac60 = new Ac60();
/* 618 */       Ac60Id ac60Id = new Ac60Id();
/* 619 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 620 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 621 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 622 */       ac60.setId(ac60Id);
/* 623 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 625 */       ac60.setAae116("0");
/* 626 */       sess.save(ac60);
/*     */     } else {
/* 628 */       Ac60 ac60 = ac60Lst.get(0);
/* 629 */       Ac60Id ac60Id = new Ac60Id();
/* 630 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 631 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 632 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 633 */       ac60.setId(ac60Id);
/* 634 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 636 */       ac60.setAae116("0");
/* 637 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 642 */     List<Ac61> ac61List = sess
/* 643 */       .createQuery(
/* 644 */         "from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11'))")
/* 645 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 646 */     for (i = 0; i < ac61List.size(); i++) {
/* 647 */       sess.delete(ac61List.get(i));
/*     */     }
/* 649 */     sess.flush();
/* 650 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 651 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(i);
/* 652 */       Ac61 ac61 = new Ac61();
/* 653 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 654 */       ac61.setAaz179(aaz179);
/* 655 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 656 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 657 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 658 */       if (benefitConfirmItemDTO.getAaa036().equals("103075") || 
/* 659 */         benefitConfirmItemDTO.getAaa036().equals("103067") || 
/* 660 */         benefitConfirmItemDTO.getAaa036().equals("103068")) {
/* 661 */         ac61.setAae041(Long.valueOf(201201L));
/*     */       } else {
/* 663 */         ac61.setAae041(this.ic09DTO.getEae007());
/*     */       } 
/* 665 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 668 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), 
/* 669 */         this.ic09DTO.getAaz308());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 679 */     HBSession sess = HBUtil.getHBSession();
/* 680 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 681 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 682 */     this.ic09DTO = new AcceptConfirmDTO();
/* 683 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 684 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 685 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 686 */     query.setLong("aaz308", aaz308.longValue());
/* 687 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 688 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 689 */     while (ac73Lst.hasNext()) {
/* 690 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 691 */       Ac73 ac73 = ac73Lst.next();
/* 692 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 693 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 694 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 695 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, 
/* 696 */           benefitConfirmItemDTO.getAaa036());
/* 697 */       if (aa17.getEae004().equals("0")) {
/* 698 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 709 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 711 */     Query ab03Query = sess
/* 712 */       .createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 713 */     ab03Query.setLong("aaz001", this.ic09DTO.getAae199().longValue());
/* 714 */     Ab03 ab03 = (Ab03)ab03Query.uniqueResult();
/*     */     
/* 716 */     if (ab03 == null) {
/* 717 */       ab03 = new Ab03();
/* 718 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/* 719 */       ab03.setAaz001(this.ic09DTO.getAae199());
/* 720 */       ab03.setAaz312("AAA111");
/*     */       
/* 722 */       String username = SysUtil.getCacheCurrentUser().getUser()
/* 723 */         .getUsername();
/* 724 */       if (username.equals("13800079") || username.equals("13800081") || 
/* 725 */         username.equals("dingl") || username.equals("13800258")) {
/* 726 */         ab03.setAaz313("0");
/* 727 */       } else if (username.equals("13800077") || 
/* 728 */         username.equals("13800080") || 
/* 729 */         username.equals("13800204")) {
/* 730 */         ab03.setAaz313("1");
/*     */       } else {
/* 732 */         ab03.setAaz313("2");
/*     */       } 
/* 734 */       sess.save(ab03);
/*     */     } 
/*     */     
/* 737 */     Ic09 ic09 = new Ic09();
/* 738 */     BeanUtil.propertyCopy(this.ic09DTO, ic09);
/* 739 */     ic09.setAkc021("1");
/* 740 */     sess.save(ic09);
/* 741 */     Ac72 ac72 = new Ac72();
/* 742 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 743 */     sess.save(ac72);
/* 744 */     Long aaz308 = this.ic09DTO.getAaz308(); int i;
/* 745 */     for (i = 0; i < this.iaa2ItemLst.size(); i++) {
/* 746 */       Iaa2 iaa2 = new Iaa2();
/* 747 */       Iaa2Id iaa2Id = new Iaa2Id();
/* 748 */       iaa2Id.setEia003(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia003());
/* 749 */       iaa2Id.setEia004(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia004());
/* 750 */       iaa2Id.setAaz308(aaz308);
/* 751 */       iaa2.setEia008(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia008());
/* 752 */       iaa2.setId(iaa2Id);
/* 753 */       sess.save(iaa2);
/*     */     } 
/*     */     
/* 756 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 757 */       Ac73 ac73 = new Ac73();
/* 758 */       Ac73Id ac73Id = new Ac73Id();
/* 759 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 760 */       ac73Id.setAaz308(aaz308);
/* 761 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 762 */       ac73.setId(ac73Id);
/* 763 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 766 */     return null;
/*     */   }
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/* 770 */     return this.ic09DTO;
/*     */   }
/*     */   
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/* 774 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 778 */     return this.ac73ItemLst;
/*     */   }
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 782 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */   
/*     */   public List<AcceptItemsDTO> getIaa2ItemLst() {
/* 786 */     return this.iaa2ItemLst;
/*     */   }
/*     */   
/*     */   public void setIaa2ItemLst(List<AcceptItemsDTO> iaa2ItemLst) {
/* 790 */     this.iaa2ItemLst = iaa2ItemLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean findadvance(Long date) throws AppException {
/* 799 */     Boolean flag1 = Boolean.valueOf(false);
/* 800 */     Query newQuery = HBUtil.getHBSession().createQuery(
/* 801 */         "from  Aa01 t  where t.aaa001='RTTRMT_CALC_CORP_FLAG'");
/* 802 */     List<Aa01> aaa005Lst = newQuery.list();
/*     */     
/* 804 */     if (!aaa005Lst.isEmpty())
/*     */     {
/* 806 */       if (date.longValue() > Long.valueOf(((Aa01)aaa005Lst.get(0)).getAaa005()).longValue()) {
/*     */         
/* 808 */         flag1 = Boolean.valueOf(false);
/*     */       }
/* 810 */       else if (date.longValue() <= Long.valueOf(((Aa01)aaa005Lst.get(0)).getAaa005()).longValue()) {
/*     */         
/* 812 */         flag1 = Boolean.valueOf(true);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 818 */     return flag1.booleanValue();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTueiXTime(Long aac001, String aac155) throws AppException {
/* 823 */     HBSession sess = HBUtil.getHBSession();
/* 824 */     Query query_ac10 = sess
/* 825 */       .createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 826 */     query_ac10.setLong("aac001", aac001.longValue());
/* 827 */     query_ac10.setString("aac155", aac155);
/* 828 */     List<Ac10> list = query_ac10.list();
/* 829 */     if (list != null && !list.isEmpty()) {
/* 830 */       return ((Ac10)list.get(0)).getAac156();
/*     */     }
/* 832 */     return null;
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
/*     */   public void newElementInfo(Long aac001, Long aic162) throws AppException {
/* 844 */     PeopleInsuranceDTO dto = (new PersonnelCollectBS())
/* 845 */       .getPersonInsureInfoByStatus1(aac001);
/* 846 */     Long aaz159 = dto.getAaz159();
/* 847 */     List<OldAgeElementDTO> list = (new OldAgeElementBS()).newElementInfo(
/* 848 */         aac001, aaz159, aic162);
/* 849 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 851 */     List<Ic13> ic13Lst = sess.createQuery(
/* 852 */         "from Ic13 t where t.id.aac001=:aac001").setLong("aac001", 
/* 853 */         aac001.longValue()).list();
/* 854 */     for (int j = 0; j < ic13Lst.size(); j++) {
/* 855 */       sess.delete(ic13Lst.get(j));
/*     */     }
/* 857 */     for (int i = 0; i < list.size(); i++) {
/* 858 */       Ic13 ic13 = new Ic13();
/* 859 */       Ic13Id id = new Ic13Id();
/* 860 */       BeanUtil.propertyCopy(list.get(i), ic13);
/* 861 */       BeanUtil.propertyCopy(list.get(i), id);
/* 862 */       ic13.setId(id);
/* 863 */       sess.save(ic13);
/*     */     } 
/* 865 */     sess.flush();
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
/*     */   public String judgeRescue(Long aac001) throws AppException {
/* 877 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 879 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 880 */     Date date = new Date();
/* 881 */     String str = sdf.format(date);
/* 882 */     Long sysdate = Long.valueOf(str.trim());
/* 883 */     Query query = sess
/* 884 */       .createQuery("from Hkm1 where aac001=:aac001 and aae030<=:sysdate and (aae031>=:sysdate or aae031 is null) ");
/* 885 */     query.setLong("aac001", aac001.longValue());
/* 886 */     query.setLong("sysdate", sysdate.longValue());
/*     */     
/* 888 */     return "0";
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
/*     */   
/*     */   public String checkDbAndBzd(Long aac001) throws AppException {
/* 904 */     String tip = "";
/* 905 */     HBSession sess = HBUtil.getHBSession();
/* 906 */     List<BigDecimal> li_count = sess.createSQLQuery("select count(*) from ac43 where aae140='13' and aae078='1' and aae017='0' and aac001=" + aac001).list();
/* 907 */     Long count = Long.valueOf(0L);
/* 908 */     if (li_count.size() > 0)
/* 909 */       count = Long.valueOf(((BigDecimal)li_count.get(0)).longValue()); 
/* 910 */     List<Acn2> li_acn2 = sess.createQuery("from Acn2 where eac133='01' and aac001=" + aac001).list();
/* 911 */     if (li_acn2.size() > 0 && count.longValue() <= 180L) tip = "璇ヤ汉鍛樺湪浣庝繚鐘舵€侊紝鏄惁缁х画"; 
/* 912 */     if (li_acn2.size() > 0 && count.longValue() > 180L) tip = "璇ヤ汉鍛樿寰佸湴鏃堕棿瓒呰繃15骞村拰鍦ㄤ綆淇濈姸鎬侊紝鏄惁缁х画"; 
/* 913 */     if (li_acn2.size() == 0 && count.longValue() > 180L) tip = "璇ヤ汉鍛樿寰佸湴鏃堕棿瓒呰繃15骞达紝鏄惁缁х画"; 
/* 914 */     if (li_acn2.size() == 0 && count.longValue() <= 180L) tip = null; 
/* 915 */     return tip;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterbenefitConfirmEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

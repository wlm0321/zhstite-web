/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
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
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class EnterSpecialLandbenefitBS
/*     */   extends BSSupport
/*     */   implements IEvent {
/*     */   private AcceptConfirmDTO ic09DTO;
/*     */   private List<BenefitConfirmItemDTO> ac73ItemLst;
/*     */   private List<AcceptItemsDTO> iaa2ItemLst;
/*     */   private RelationDTO relationDTO;
/*     */   
/*     */   public RetireAdminAuditDTO canEnjoyFixBenefit(Long aac001, String param1) throws Exception {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/*  67 */     List<Ac10> list_ac10 = sess.createQuery("from Ac10 where aac155 in('EAC300','EAC301','EAC302','EAC303') and aac001=" + aac001).list();
/*  68 */     if (list_ac10 == null || list_ac10.size() <= 0) {
/*  69 */       throw new AppException("璇ヤ汉鍛樹笉鏄?21閫€浼戜汉鍛橈紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  74 */     List<Ac60> ac60temp = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('13','16') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/*  75 */     if (ac60temp.size() > 0) {
/*  76 */       throw new AppException("璇ヤ汉鍛樿繕鍦ㄤ韩鍙楀叾浠栧吇鑰佸緟閬囷紝璇峰厛缁堟鍏跺緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  81 */     List<Ac60> ac60_jb = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('12') and a.aae116<>'2'").setLong("aac001", aac001.longValue()).list();
/*  82 */     if (ac60_jb.size() > 0) {
/*  83 */       throw new AppException("璇ヤ汉鍛樿繕鍦ㄤ韩鍙楀煄涔″眳姘戝吇鑰佸緟閬囷紝璇峰厛缁堟鍏跺緟閬囷紒");
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  89 */     List<Ic09> ic09List = sess.createQuery("from Ic09 a where a.aac001=:aac001 and a.eic081 is not null order by a.aaz308 desc").setLong("aac001", aac001.longValue()).list();
/*  90 */     if (ic09List.size() > 0) {
/*  91 */       Long aaz002 = ((Ic09)ic09List.get(0)).getAaz002();
/*  92 */       Ae02 ae02 = (Ae02)sess.get(Ae02.class, aaz002);
/*  93 */       if (ae02 != null && ae02.getAae016().equals("0")) {
/*  94 */         throw new AppException("璇ヤ汉鍛橀€€浼戝緟閬囧凡缁忔牳瀹氾紝浣嗚繕鏈鏍革紝璇峰姞蹇鏍歌繘搴︼紒");
/*     */       }
/*  96 */       if (((Ic09)ic09List.get(0)).getEie001().equals("1")) {
/*  97 */         if (param1.equals("RTTRMT_CALC_CORP_PATCH")) {
/*  98 */           throw new AppException("璇ヤ汉鍛樿繕鍦ㄩ鍙戝吇鑰侀噾,璇峰姙鐞嗚繃閫€浼戝緟閬囨牳瀹氾紒");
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
/* 122 */         Long long_ = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*     */         
/* 124 */         if (long_ == null) {
/* 125 */           long_ = (new SysCal()).getPjym();
/*     */         }
/* 127 */         (new EnterbenefitConfirmEventBS()).newElementInfo(aac001, long_);
/*     */       
/*     */       }
/* 130 */       else if (param1.equals("RTTRMT_CALC_SPEC") && !((Ic09)ic09List.get(0)).getEie001().equals("1")) {
/* 131 */         throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗚繃閫€浼戝緟閬囨牳瀹氾紒");
/*     */       }
/*     */     
/*     */     } else {
/*     */       
/* 136 */       List<Ic10> ic10List = sess.createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10' and a.eic081 is not null").setLong("aac001", aac001.longValue()).list();
/* 137 */       if (ic10List.isEmpty()) {
/* 138 */         if (param1.equals("RTTRMT_CALC_SPEC_PATCH")) {
/* 139 */           throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗛€€浼戝緟閬囨牳瀹氾紒");
/*     */         }
/*     */       }
/* 142 */       else if (param1.equals("RTTRMT_CALC_SPEC")) {
/* 143 */         throw new AppException("璇ヤ汉鍛樺凡缁忓姙鐞嗚繃閫€浼戝緟閬囨牳瀹氾紒");
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 148 */     RetireAdminAuditDTO dto = new RetireAdminAuditDTO();
/*     */     
/* 150 */     Ac01 ac01_temp = (Ac01)sess.load(Ac01.class, aac001);
/*     */ 
/*     */     
/* 153 */     dto.setAac014(ac01_temp.getAac014());
/* 154 */     dto.setAac015(ac01_temp.getAac015());
/* 155 */     dto.setAac020(ac01_temp.getAac020());
/* 156 */     dto.setAae005(ac01_temp.getAae005());
/* 157 */     dto.setAae006(ac01_temp.getAae006());
/* 158 */     dto.setAae007(ac01_temp.getAae007());
/* 159 */     dto.setAic334s(DateUtil.numDateToStr(ac01_temp.getAac006()));
/*     */     
/* 161 */     String aae140 = "10";
/* 162 */     dto.setAae140(aae140);
/*     */     
/* 164 */     PersonnelCollectBS personnelCollectBS = new PersonnelCollectBS();
/*     */     
/* 166 */     PeopleInsuranceDTO personelDto = personnelCollectBS.getPersonInsureInfoByStatus(aac001, aae140);
/*     */ 
/*     */     
/* 169 */     if (personelDto.getEac070().equals("0")) {
/* 170 */       throw new AppException("璇ヤ汉鍛樿繕鏈姙鐞嗭紙鍦ㄨ亴杞€€浼戯級涓氬姟锛?);
/*     */     }
/*     */     
/* 173 */     dto.setAae200(new Long(0L));
/* 174 */     if (personelDto.getAic001() != null && personelDto.getAic001().longValue() > 0L) {
/* 175 */       dto.setAae200(personelDto.getAic001());
/*     */     }
/*     */     
/* 178 */     Long aaz001 = null;
/* 179 */     if (personelDto.getEac070().equals("1")) {
/*     */       
/* 181 */       aaz001 = ((Ac20ac25)personelDto.getAc20List().get(0)).getAaz001();
/* 182 */       Query query = HBUtil.getHBSession().createQuery("from Ic08 a where a.aac001=:aac001");
/* 183 */       query.setLong("aac001", aac001.longValue());
/* 184 */       List<Ic08> ic08List = query.list();
/* 185 */       if (!ic08List.isEmpty()) {
/* 186 */         Ic08 ic08 = ic08List.get(0);
/* 187 */         aaz001 = ic08.getAaz001();
/*     */       } 
/*     */     } else {
/* 190 */       List<Ac60> ac60List = sess.createQuery("from Ac60 a where a.id.aac001=:aac001 and a.id.eae003 in ('10','13')").setLong("aac001", aac001.longValue()).list();
/* 191 */       aaz001 = ((Ac60)ac60List.get(0)).getAaz001();
/*     */     } 
/*     */     
/* 194 */     BenefitPublicBS.isUserArea(aaz001);
/*     */ 
/*     */ 
/*     */     
/* 198 */     dto.setAaz001(aaz001);
/* 199 */     dto.setAaz159(personelDto.getAaz159());
/* 200 */     dto.setAic161("20");
/*     */ 
/*     */     
/* 203 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, dto.getAaz001());
/* 204 */     dto.setAab001(ab01.getAab001());
/*     */     
/* 206 */     Long aic162 = (new AlertRetireEbentBS()).getTueiXTime(aac001);
/*     */     
/* 208 */     if (aic162 == null) {
/* 209 */       dto.setAic162t((new SysCal()).getPjym());
/* 210 */       dto.setAic162(DateUtil.compactStringToDate((new SysCal()).getPjym() + "01"));
/*     */     } else {
/* 212 */       dto.setAic162t(aic162);
/* 213 */       dto.setAic162(DateUtil.compactStringToDate(aic162 + "01"));
/*     */     } 
/*     */ 
/*     */     
/* 217 */     String eac304 = getTueiXTime(aac001, "EAC304");
/* 218 */     if (eac304 != null) {
/* 219 */       dto.setEac304(new Long(eac304));
/*     */     } else {
/* 221 */       dto.setEac304(new Long(0L));
/*     */     } 
/*     */ 
/*     */     
/* 225 */     String aac022 = getTueiXTime(aac001, "AAC022");
/* 226 */     if (aac022 != null) {
/* 227 */       dto.setAac022(new Long(aac022));
/*     */     } else {
/* 229 */       dto.setAac022(new Long(0L));
/*     */     } 
/*     */ 
/*     */     
/* 233 */     String eac310 = getTueiXTime(aac001, "EAC310");
/* 234 */     if (eac310 != null) {
/* 235 */       dto.setEac310(eac310);
/*     */     } else {
/* 237 */       dto.setEac310("0");
/*     */     } 
/*     */     
/* 240 */     return dto;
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
/* 251 */     List<CalcRuleDTO> iaa1Lst = new ArrayList<CalcRuleDTO>();
/* 252 */     Query aa01query = HBUtil.getHBSession().createQuery("select t.aaa005 from Aa01 t where t.aaa001=:param1");
/* 253 */     aa01query.setString("param1", param1);
/* 254 */     String aaa005 = aa01query.list().get(0).toString();
/* 255 */     Query query = HBUtil.getHBSession().createQuery("from Iaa1 t where t.id.eia003=:aaa005 order by eia004");
/* 256 */     query.setString("aaa005", aaa005);
/* 257 */     List<Iaa1> iaa1It = query.list();
/* 258 */     if (!iaa1It.isEmpty()) {
/* 259 */       for (int i = 0; i < iaa1It.size(); i++) {
/* 260 */         CalcRuleDTO calRuleDTO = new CalcRuleDTO();
/* 261 */         BeanUtil.propertyCopy(iaa1It.get(i), calRuleDTO);
/* 262 */         String eia003 = ((Iaa1)iaa1It.get(i)).getId().getEia003();
/* 263 */         String eia004 = ((Iaa1)iaa1It.get(i)).getId().getEia004();
/* 264 */         String aaa036 = ((Iaa1)iaa1It.get(i)).getAaa036();
/* 265 */         if (aaa036 != null && aaa036 != "") {
/* 266 */           Query newQuery = HBUtil.getHBSession().createQuery("select t.aaa037 from Aa17 t where t.aaa036=:aaa036");
/* 267 */           newQuery.setString("aaa036", aaa036);
/* 268 */           List<String> aaa037Lst = newQuery.list();
/* 269 */           if (!aaa037Lst.isEmpty()) {
/* 270 */             calRuleDTO.setAaa037(aaa037Lst.get(0));
/*     */           }
/*     */         } 
/* 273 */         calRuleDTO.setEia003(eia003);
/* 274 */         calRuleDTO.setEia004(eia004);
/* 275 */         iaa1Lst.add(calRuleDTO);
/*     */       } 
/*     */     }
/* 278 */     return iaa1Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RecalDTO checkReCalc(Long aac001) throws AppException {
/* 288 */     Query query = HBUtil.getHBSession().createQuery("from Ic10 a where a.id.aac001=:aac001 and a.id.aae140='10'");
/* 289 */     query.setLong("aac001", aac001.longValue());
/* 290 */     List<Ic10> oldLst = query.list();
/* 291 */     RecalDTO recalDTO = new RecalDTO();
/* 292 */     if (!oldLst.isEmpty()) {
/* 293 */       BeanUtil.propertyCopy(oldLst.get(0), recalDTO);
/* 294 */       recalDTO.setAic162t(new Long(DateUtil.getYM(((Ic10)oldLst.get(0)).getAic162()).intValue()));
/* 295 */       recalDTO.setAic334s(DateUtil.numDateToStr(((Ic10)oldLst.get(0)).getAic334()));
/* 296 */       Query ac60Query = HBUtil.getHBSession().createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003='10'").setLong("aac001", aac001.longValue());
/* 297 */       if (ac60Query.list().isEmpty()) {
/* 298 */         throw new AppException("瀹氭湡寰呴亣妗ｆ鏁版嵁鏈夎锛?);
/*     */       }
/* 300 */       Ac60 ac60 = ac60Query.list().get(0);
/* 301 */       if (ac60.getAae116().equals("1"))
/* 302 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸鏆傚仠鐘舵€?涓嶈兘浜屾璁″彂锛?); 
/* 303 */       if (ac60.getAae116().equals("2")) {
/* 304 */         throw new AppException("璇ヤ汉鍛樺綋鍓嶆槸缁堟鐘舵€?涓嶈兘浜屾璁″彂锛?);
/*     */       }
/*     */       
/* 307 */       BeanUtil.propertyCopy(ac60Query.list().get(0), recalDTO);
/* 308 */       return recalDTO;
/*     */     } 
/* 310 */     recalDTO.setEae007(Long.valueOf(1L));
/*     */     
/* 312 */     return recalDTO;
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
/* 324 */     CalcResultDTO calcResultDTO = new CalcResultDTO();
/* 325 */     OldAgeBenefitCalcBS oldAgeBenefitCalcBS = new OldAgeBenefitCalcBS(iaa1Lst);
/* 326 */     oldAgeBenefitCalcBS.calc();
/* 327 */     List<CalcRuleDTO> ruleList = oldAgeBenefitCalcBS.getCalcRuleList();
/*     */     
/* 329 */     calcResultDTO.setRuleList(ruleList);
/* 330 */     calcResultDTO.setResultList(BenefitConfirmItemInfoChangeBS.calcResultItems(ruleList));
/* 331 */     calcResultDTO.setElementList(BenefitConfirmItemInfoChangeBS.loadElementItems(ruleList));
/* 332 */     calcResultDTO.setOldAgeLowFeeList(BenefitConfirmItemInfoChangeBS.loadoldAgeLowFee(ruleList));
/*     */     
/* 334 */     return calcResultDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTueiXTime(Long aac001, String aac155) throws AppException {
/* 339 */     HBSession sess = HBUtil.getHBSession();
/* 340 */     Query query_ac10 = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155=:aac155");
/* 341 */     query_ac10.setLong("aac001", aac001.longValue());
/* 342 */     query_ac10.setString("aac155", aac155);
/* 343 */     List<Ac10> list = query_ac10.list();
/* 344 */     if (list != null && !list.isEmpty()) {
/* 345 */       return ((Ac10)list.get(0)).getAac156();
/*     */     }
/* 347 */     return null;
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
/* 358 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 360 */     SysCal syscal = new SysCal();
/* 361 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, this.ic09DTO.getAaz308());
/* 362 */     if (ic09.getAae002() != syscal.getPyym()) {
/* 363 */       ic09.setAae002(syscal.getPyym());
/* 364 */       sess.update(ic09);
/*     */     } 
/* 366 */     sess.flush();
/*     */     
/* 368 */     Long aac001 = this.ic09DTO.getAac001();
/*     */ 
/*     */     
/* 371 */     Query ic10Query = sess.createQuery("from Ic10 t where t.id.aac001=:aac001 and t.id.aae140 in ('10','11')");
/* 372 */     ic10Query.setLong("aac001", aac001.longValue());
/*     */     
/* 374 */     List<Ic10> ic10Lst = ic10Query.list();
/* 375 */     if (ic10Lst.isEmpty()) {
/* 376 */       Ic10 ic10 = new Ic10();
/* 377 */       Ic10Id ic10Id = new Ic10Id();
/* 378 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 379 */       ic10Id.setAac001(this.ic09DTO.getAac001());
/* 380 */       ic10Id.setAae140(this.ic09DTO.getAae140());
/* 381 */       ic10.setId(ic10Id);
/* 382 */       ic10.setEkc008(Double.valueOf(0.0D));
/* 383 */       sess.save(ic10);
/*     */     } else {
/* 385 */       Ic10 ic10 = ic10Lst.get(0);
/* 386 */       Long ekc002 = ic10.getEkc002();
/* 387 */       BeanUtil.propertyCopy(this.ic09DTO, ic10);
/* 388 */       ic10.setEkc002(ekc002);
/* 389 */       sess.update(ic10);
/*     */     } 
/*     */ 
/*     */     
/* 393 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('10','11')");
/* 394 */     ac60Query.setLong("aac001", aac001.longValue());
/*     */     
/* 396 */     List<Ac60> ac60Lst = ac60Query.list();
/* 397 */     if (ac60Lst.isEmpty()) {
/* 398 */       Ac60 ac60 = new Ac60();
/* 399 */       Ac60Id ac60Id = new Ac60Id();
/* 400 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 401 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 402 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 403 */       ac60.setId(ac60Id);
/* 404 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 406 */       ac60.setAae116("0");
/* 407 */       sess.save(ac60);
/*     */     } else {
/* 409 */       Ac60 ac60 = ac60Lst.get(0);
/* 410 */       Ac60Id ac60Id = new Ac60Id();
/* 411 */       BeanUtil.propertyCopy(this.ic09DTO, ac60);
/* 412 */       ac60Id.setAac001(this.ic09DTO.getAac001());
/* 413 */       ac60Id.setEae003(this.ic09DTO.getAae140());
/* 414 */       ac60.setId(ac60Id);
/* 415 */       ac60.setAaz001(this.ic09DTO.getAae199());
/*     */       
/* 417 */       ac60.setAae116("0");
/* 418 */       sess.update(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 423 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('10','11'))")
/* 424 */       .setLong("aac001", aac001.longValue()).list(); int i;
/* 425 */     for (i = 0; i < ac61List.size(); i++) {
/* 426 */       sess.delete(ac61List.get(i));
/*     */     }
/* 428 */     sess.flush();
/* 429 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 430 */       BenefitConfirmItemDTO benefitConfirmItemDTO = this.ac73ItemLst.get(i);
/* 431 */       Ac61 ac61 = new Ac61();
/* 432 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 433 */       ac61.setAaz179(aaz179);
/* 434 */       ac61.setAac001(this.ic09DTO.getAac001());
/* 435 */       ac61.setAaa036(benefitConfirmItemDTO.getAaa036());
/* 436 */       ac61.setAae019(benefitConfirmItemDTO.getAae019());
/* 437 */       if (benefitConfirmItemDTO.getAaa036().equals("103075") || benefitConfirmItemDTO.getAaa036().equals("103067") || 
/* 438 */         benefitConfirmItemDTO.getAaa036().equals("103068")) {
/* 439 */         ac61.setAae041(Long.valueOf(201201L));
/*     */       } else {
/* 441 */         ac61.setAae041(this.ic09DTO.getEae007());
/*     */       } 
/* 443 */       sess.save(ac61);
/*     */     } 
/*     */     
/* 446 */     BankAccountInfoBS.setTreatmentIsRetire(this.ic09DTO.getAaz159(), this.ic09DTO.getAaz308());
/*     */     
/* 448 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 457 */     HBSession sess = HBUtil.getHBSession();
/* 458 */     Ic09 ic09 = (Ic09)sess.load(Ic09.class, aaz308);
/* 459 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 460 */     this.ic09DTO = new AcceptConfirmDTO();
/* 461 */     BeanUtil.propertyCopy(ic09, this.ic09DTO);
/* 462 */     BeanUtil.propertyCopy(ac72, this.ic09DTO);
/* 463 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 464 */     query.setLong("aaz308", aaz308.longValue());
/* 465 */     Iterator<Ac73> ac73Lst = query.list().iterator();
/* 466 */     this.ac73ItemLst = new ArrayList<BenefitConfirmItemDTO>();
/* 467 */     while (ac73Lst.hasNext()) {
/* 468 */       BenefitConfirmItemDTO benefitConfirmItemDTO = new BenefitConfirmItemDTO();
/* 469 */       Ac73 ac73 = ac73Lst.next();
/* 470 */       benefitConfirmItemDTO.setAaz308(aaz308);
/* 471 */       benefitConfirmItemDTO.setAae019(ac73.getAae019());
/* 472 */       benefitConfirmItemDTO.setAaa036(ac73.getId().getAaa036());
/* 473 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, benefitConfirmItemDTO.getAaa036());
/* 474 */       if (aa17.getEae004().equals("0")) {
/* 475 */         this.ac73ItemLst.add(benefitConfirmItemDTO);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 485 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 487 */     Query ab03Query = sess.createQuery("from Ab03 t where t.aaz001=:aaz001 and t.aaz312='AAA111'");
/* 488 */     ab03Query.setLong("aaz001", this.ic09DTO.getAae199().longValue());
/* 489 */     Ab03 ab03 = (Ab03)ab03Query.uniqueResult();
/*     */     
/* 491 */     if (ab03 == null) {
/* 492 */       ab03 = new Ab03();
/* 493 */       ab03.setEab017(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAB017"))));
/* 494 */       ab03.setAaz001(this.ic09DTO.getAae199());
/* 495 */       ab03.setAaz312("AAA111");
/*     */       
/* 497 */       String username = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 498 */       if (username.equals("13800079") || username.equals("13800081") || username.equals("dingl")) {
/* 499 */         ab03.setAaz313("0");
/* 500 */       } else if (username.equals("13800077") || username.equals("13800080")) {
/* 501 */         ab03.setAaz313("1");
/*     */       } else {
/* 503 */         ab03.setAaz313("2");
/*     */       } 
/* 505 */       sess.save(ab03);
/*     */     } 
/*     */     
/* 508 */     Ic09 ic09 = new Ic09();
/* 509 */     BeanUtil.propertyCopy(this.ic09DTO, ic09);
/* 510 */     ic09.setAkc021("1");
/* 511 */     sess.save(ic09);
/* 512 */     Ac72 ac72 = new Ac72();
/* 513 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 514 */     sess.save(ac72);
/* 515 */     Long aaz308 = this.ic09DTO.getAaz308(); int i;
/* 516 */     for (i = 0; i < this.iaa2ItemLst.size(); i++) {
/* 517 */       Iaa2 iaa2 = new Iaa2();
/* 518 */       Iaa2Id iaa2Id = new Iaa2Id();
/* 519 */       iaa2Id.setEia003(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia003());
/* 520 */       iaa2Id.setEia004(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia004());
/* 521 */       iaa2Id.setAaz308(aaz308);
/* 522 */       iaa2.setEia008(((AcceptItemsDTO)this.iaa2ItemLst.get(i)).getEia008());
/* 523 */       iaa2.setId(iaa2Id);
/* 524 */       sess.save(iaa2);
/*     */     } 
/*     */     
/* 527 */     for (i = 0; i < this.ac73ItemLst.size(); i++) {
/* 528 */       Ac73 ac73 = new Ac73();
/* 529 */       Ac73Id ac73Id = new Ac73Id();
/* 530 */       ac73Id.setAaa036(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAaa036());
/* 531 */       ac73Id.setAaz308(aaz308);
/* 532 */       ac73.setAae019(((BenefitConfirmItemDTO)this.ac73ItemLst.get(i)).getAae019());
/* 533 */       ac73.setId(ac73Id);
/* 534 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 537 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public AcceptConfirmDTO getIc09DTO() {
/* 542 */     return this.ic09DTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIc09DTO(AcceptConfirmDTO ic09DTO) {
/* 547 */     this.ic09DTO = ic09DTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<BenefitConfirmItemDTO> getAc73ItemLst() {
/* 552 */     return this.ac73ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setAc73ItemLst(List<BenefitConfirmItemDTO> ac73ItemLst) {
/* 557 */     this.ac73ItemLst = ac73ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<AcceptItemsDTO> getIaa2ItemLst() {
/* 562 */     return this.iaa2ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setIaa2ItemLst(List<AcceptItemsDTO> iaa2ItemLst) {
/* 567 */     this.iaa2ItemLst = iaa2ItemLst;
/*     */   }
/*     */ 
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/* 572 */     return this.relationDTO;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/* 577 */     this.relationDTO = relationDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\EnterSpecialLandbenefitBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

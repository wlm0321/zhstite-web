/*     */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Aa17;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac60Id;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac61;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae02;
/*     */ import com.insigma.siis.local.business.common.search.IntelligentSearchBS;
/*     */ import com.insigma.siis.local.business.common.search.PersonDetailsDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.AcceptConfirmDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitCalculateDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.BenefitConfirmDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.CheckDeathDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.dependant.bs.RelationDTO;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac62;
/*     */ import com.insigma.siis.local.business.dependant.entity.Ac80;
/*     */ import com.insigma.siis.local.business.dependant.entity.Iaa5;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.business.injury.entity.Lc31;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitConfirmEventBS
/*     */   extends BSSupport
/*     */   implements IEvent
/*     */ {
/*     */   BenefitConfirmDTO benefitConfirmDTO;
/*     */   List<AcceptConfirmDTO> ac73DTO_List;
/*     */   RelationDTO relationDTO;
/*     */   
/*     */   public BenefitConfirmDTO getBenefitConfirmDTO() {
/*  58 */     return this.benefitConfirmDTO;
/*     */   }
/*     */   public void setBenefitConfirmDTO(BenefitConfirmDTO benefitConfirmDTO) {
/*  61 */     this.benefitConfirmDTO = benefitConfirmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonInfoDTO findAddressBS(Long aac001) throws AppException {
/*  67 */     PersonInfoDTO dto = new PersonInfoDTO();
/*     */     
/*  69 */     HBSession sess = HBUtil.getHBSession();
/*  70 */     String hql = "from Ac01 a where a.aac001=:aac001";
/*  71 */     Query query = sess.createQuery(hql);
/*  72 */     query.setLong("aac001", aac001.longValue());
/*  73 */     Ac01 ac01 = (Ac01)query.uniqueResult();
/*  74 */     CopyIgnoreProperty.copy(ac01, dto);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  79 */     String hql1 = "from Ac61 ac where ac.aac001=:aac001 and ac.aaa036 in (select a.aaa036 from Aa17 a where a.eae003='12')";
/*     */     
/*  81 */     Query query1 = sess.createQuery(hql1);
/*  82 */     query1.setLong("aac001", aac001.longValue());
/*  83 */     List<Ac61> list_ac61 = query1.list();
/*  84 */     Double aae019 = Double.valueOf(0.0D);
/*  85 */     if (list_ac61.size() > 0) {
/*  86 */       for (Ac61 ac61 : list_ac61) {
/*  87 */         aae019 = Double.valueOf(aae019.doubleValue() + ac61.getAae019().doubleValue());
/*     */       }
/*  89 */       aae019 = Double.valueOf(Arith.round(aae019.doubleValue(), 2));
/*     */     } 
/*     */     
/*  92 */     dto.setAae019s(aae019);
/*  93 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkStatus(String eac001) throws AppException {
/* 104 */     PersonDetailsDTO personDetailsDTO = (new IntelligentSearchBS()).getPersonByCode(eac001);
/* 105 */     Long aac001 = personDetailsDTO.getAac001();
/* 106 */     Query query = HBUtil.getHBSession().createQuery("from Ac80 t where t.aac001=:aac001").setLong("aac001", aac001.longValue());
/* 107 */     if (!query.list().isEmpty()) {
/* 108 */       throw new AppException("璇ヤ汉鍛樺凡缁忔牳瀹氳繃,涓嶈兘鍐嶆牳瀹?);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Boolean checkInsurance(String eac001) throws AppException {
/* 118 */     PersonDetailsDTO personDetailsDTO = (new IntelligentSearchBS()).getPersonByCode(eac001);
/* 119 */     Long aac001 = personDetailsDTO.getAac001();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 125 */     return (new PersonnelCollectBS()).getPersonInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public CheckDeathDTO checkDeath(Long aac001) throws AppException {
/* 135 */     HBSession sess = HBUtil.getHBSession();
/* 136 */     CheckDeathDTO checkDeathDTO = new CheckDeathDTO();
/* 137 */     String hql = "from Lc31 lc where lc.aac001=:aac001 and lc.ala040='00'";
/* 138 */     Query query_lc31 = sess.createQuery(hql);
/* 139 */     query_lc31.setLong("aac001", aac001.longValue());
/* 140 */     List<Lc31> list_lc31 = query_lc31.list();
/* 141 */     if (!list_lc31.isEmpty()) {
/* 142 */       Lc31 lc31 = list_lc31.get(0);
/* 143 */       checkDeathDTO.setAlc040(Long.valueOf(DateUtil.getYM(lc31.getAlc040()).intValue()));
/* 144 */       checkDeathDTO.setFlag(Boolean.valueOf(true));
/* 145 */       return checkDeathDTO;
/*     */     } 
/*     */ 
/*     */     
/* 149 */     Query query = sess.createQuery("select m.aaa036,t.aaz001,t.eae003 from Ac82 t, Ac83 m where t.aac001=:aac001 and m.aaa036 in('101930','111330','300101','500101') and t.eaz047=m.eaz047");
/* 150 */     query.setLong("aac001", aac001.longValue());
/*     */     
/* 152 */     List<?> checkDeathDTOLst = query.list();
/*     */     
/* 154 */     if (checkDeathDTOLst.isEmpty()) {
/* 155 */       checkDeathDTO.setFlag(Boolean.valueOf(false));
/* 156 */       checkDeathDTO.setAlc040((new SysCal()).getPyym());
/* 157 */       return checkDeathDTO;
/*     */     } 
/* 159 */     checkDeathDTO.setAaa036(String.valueOf(((Object[])checkDeathDTOLst.get(0))[0]));
/* 160 */     checkDeathDTO.setAaz001(Long.valueOf(String.valueOf(((Object[])checkDeathDTOLst.get(0))[1])));
/* 161 */     checkDeathDTO.setEae003(String.valueOf(((Object[])checkDeathDTOLst.get(0))[2]));
/* 162 */     checkDeathDTO.setFlag(Boolean.valueOf(true));
/*     */     
/* 164 */     if (checkDeathDTO.getEae003().equals("10") || checkDeathDTO.getEae003().equals("11")) {
/* 165 */       String hqlS = "from Ic05 a where a.aac001=:aac001 and a.eac044 in ('01','05')";
/* 166 */       Query query_ic05 = sess.createQuery(hqlS);
/* 167 */       query_ic05.setLong("aac001", aac001.longValue());
/* 168 */       List<Ic05> list_ic05 = query_ic05.list();
/* 169 */       if (list_ic05.isEmpty()) {
/* 170 */         checkDeathDTO.setAlc040((new SysCal()).getPyym());
/*     */       } else {
/* 172 */         Ic05 ic05 = list_ic05.get(0);
/* 173 */         checkDeathDTO.setAlc040(ic05.getAae042());
/*     */       } 
/*     */     } else {
/*     */       
/* 177 */       checkDeathDTO.setAlc040((new SysCal()).getPyym());
/*     */     } 
/* 179 */     return checkDeathDTO;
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
/*     */   public void audit() throws AppException {
/* 237 */     HBSession sess = HBUtil.getHBSession();
/* 238 */     Long aac001 = this.benefitConfirmDTO.getAac001();
/*     */     
/* 240 */     Query ac62Query = sess.createQuery("from Ac62 t where t.aac001=:aac001");
/* 241 */     ac62Query.setLong("aac001", aac001.longValue());
/* 242 */     List<Ac62> Ac62Lst = ac62Query.list();
/* 243 */     if (Ac62Lst.isEmpty()) {
/* 244 */       Ac62 Ac62 = new Ac62();
/* 245 */       BeanUtil.propertyCopy(this.benefitConfirmDTO, Ac62);
/* 246 */       sess.save(Ac62);
/*     */     } else {
/* 248 */       Ac62 Ac62 = Ac62Lst.get(0);
/* 249 */       BeanUtil.propertyCopy(this.benefitConfirmDTO, Ac62);
/* 250 */       sess.update(Ac62);
/*     */     } 
/*     */ 
/*     */     
/* 254 */     this.benefitConfirmDTO.setAaz159(Long.valueOf(0L));
/* 255 */     String eae003 = null;
/*     */     
/* 257 */     String eac049 = this.benefitConfirmDTO.getEac049();
/*     */     
/* 259 */     if (this.benefitConfirmDTO.getAaz001().equals("37402") || this.benefitConfirmDTO.getAaz001().longValue() == 37402L) {
/* 260 */       eae003 = "92";
/*     */     }
/* 262 */     else if (this.benefitConfirmDTO.getAaz001().equals("38214") || this.benefitConfirmDTO.getAaz001().longValue() == 38214L) {
/* 263 */       eae003 = "91";
/* 264 */     } else if (eac049.equals("17")) {
/* 265 */       eae003 = "93";
/* 266 */     } else if (eac049.equals("20")) {
/* 267 */       eae003 = "92";
/*     */     } else {
/* 269 */       eae003 = "90";
/*     */     } 
/*     */     
/* 272 */     Query ac60Query = sess.createQuery("from Ac60 t where t.id.aac001=:aac001 and t.id.eae003 in ('90','91','92','93')");
/* 273 */     ac60Query.setLong("aac001", aac001.longValue());
/* 274 */     List<Ac60> ac60Lst = ac60Query.list();
/*     */     
/* 276 */     if (ac60Lst.isEmpty()) {
/* 277 */       Ac60 ac60 = new Ac60();
/* 278 */       Ac60Id ac60Id = new Ac60Id();
/* 279 */       BeanUtil.propertyCopy(this.benefitConfirmDTO, ac60);
/* 280 */       ac60Id.setAac001(this.benefitConfirmDTO.getAac001());
/* 281 */       ac60Id.setEae003(eae003);
/* 282 */       ac60.setId(ac60Id);
/* 283 */       ac60.setAaz001(this.benefitConfirmDTO.getAaz001());
/* 284 */       if (this.benefitConfirmDTO.getEje002().equals("1")) {
/* 285 */         ac60.setAae116("2");
/*     */       } else {
/* 287 */         ac60.setAae116("0");
/*     */       } 
/*     */       
/* 290 */       sess.save(ac60);
/*     */     } else {
/* 292 */       Ac60 ac60 = ac60Lst.get(0);
/* 293 */       sess.delete(ac60);
/* 294 */       sess.flush();
/*     */       
/* 296 */       Ac60 ac60_new = new Ac60();
/* 297 */       Ac60Id ac60Id = new Ac60Id();
/* 298 */       BeanUtil.propertyCopy(this.benefitConfirmDTO, ac60_new);
/* 299 */       ac60Id.setAac001(this.benefitConfirmDTO.getAac001());
/* 300 */       ac60Id.setEae003(eae003);
/* 301 */       ac60.setId(ac60Id);
/* 302 */       ac60.setAaz001(this.benefitConfirmDTO.getAaz001());
/* 303 */       if (this.benefitConfirmDTO.getEje002().equals("1")) {
/* 304 */         ac60.setAae116("2");
/*     */       } else {
/* 306 */         ac60.setAae116("0");
/*     */       } 
/*     */       
/* 309 */       sess.save(ac60);
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 314 */     List<Ac61> ac61List = sess.createQuery("from Ac61 a where a.aac001=:aac001 and a.aaa036 in (select b.aaa036 from Aa17 b where b.eae003 in ('90','91','92','93'))")
/* 315 */       .setLong("aac001", aac001.longValue()).list();
/* 316 */     for (int i = 0; i < ac61List.size(); i++) {
/* 317 */       sess.delete(ac61List.get(i));
/*     */     }
/*     */ 
/*     */     
/* 321 */     for (AcceptConfirmDTO ac73DTO : this.ac73DTO_List) {
/* 322 */       Ac61 ac61 = new Ac61();
/* 323 */       Long aaz179 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ179")));
/* 324 */       ac61.setAaz179(aaz179);
/* 325 */       ac61.setAac001(this.benefitConfirmDTO.getAac001());
/* 326 */       ac61.setAaa036(ac73DTO.getAaa036());
/* 327 */       ac61.setAae019(ac73DTO.getAae019());
/* 328 */       ac61.setAae041(ac73DTO.getAae041());
/* 329 */       sess.save(ac61);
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
/* 380 */     sess.flush();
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
/*     */   public void load(Long aaz308) throws AppException {
/* 466 */     HBSession sess = HBUtil.getHBSession();
/* 467 */     Ac80 ac80 = (Ac80)sess.load(Ac80.class, aaz308);
/* 468 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 469 */     this.benefitConfirmDTO = new BenefitConfirmDTO();
/* 470 */     BeanUtil.propertyCopy(ac72, this.benefitConfirmDTO);
/*     */     
/* 472 */     CopyIgnoreProperty.copy(ac80, this.benefitConfirmDTO);
/* 473 */     Query query = sess.createQuery("from Ac73 where aaz308=:aaz308");
/* 474 */     query.setLong("aaz308", aaz308.longValue());
/* 475 */     List<Ac73> list = query.list();
/* 476 */     this.ac73DTO_List = new ArrayList<AcceptConfirmDTO>();
/* 477 */     for (Ac73 ac73 : list) {
/* 478 */       AcceptConfirmDTO ac73DTO = new AcceptConfirmDTO();
/* 479 */       BeanUtil.propertyCopy(ac73, ac73DTO);
/* 480 */       ac73DTO.setAaa036(ac73.getId().getAaa036());
/* 481 */       this.ac73DTO_List.add(ac73DTO);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 492 */     Ac80 ac80 = new Ac80();
/* 493 */     HBSession sess = HBUtil.getHBSession();
/* 494 */     BeanUtil.propertyCopy(this.benefitConfirmDTO, ac80);
/* 495 */     String aa = this.benefitConfirmDTO.getAlc040();
/* 496 */     if (this.benefitConfirmDTO.getAlc040() != null && !this.benefitConfirmDTO.getAlc040().equals(""))
/*     */     {
/*     */       
/* 499 */       ac80.setAlc040(DateUtil.parseDate(this.benefitConfirmDTO.getAlc040()));
/*     */     }
/*     */ 
/*     */     
/* 503 */     ac80.setEje002(this.benefitConfirmDTO.getEie001());
/* 504 */     sess.save(ac80);
/* 505 */     for (AcceptConfirmDTO dto : this.ac73DTO_List) {
/* 506 */       Ac73 ac73 = new Ac73();
/* 507 */       Ac73Id ac73Id = new Ac73Id();
/* 508 */       ac73Id.setAaa036(dto.getAaa036());
/* 509 */       ac73Id.setAaz308(dto.getAaz308());
/* 510 */       ac73.setId(ac73Id);
/* 511 */       BeanUtil.propertyCopy(dto, ac73);
/* 512 */       sess.save(ac73);
/*     */     } 
/*     */     
/* 515 */     Ac72 ac72 = new Ac72();
/* 516 */     BeanUtil.propertyCopy(this.relationDTO, ac72);
/* 517 */     sess.save(ac72);
/* 518 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public RelationDTO getRelationDTO() {
/* 528 */     return this.relationDTO;
/*     */   }
/*     */   public void setRelationDTO(RelationDTO relationDTO) {
/* 531 */     this.relationDTO = relationDTO;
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
/*     */   public PersonDetailsDTO aac001Search(String eac001) throws AppException {
/* 543 */     PersonDetailsDTO dto = new PersonDetailsDTO();
/* 544 */     HBSession sess = HBUtil.getHBSession();
/* 545 */     Query query = sess.createQuery("from Ac01 a where a.eac001=:eac001");
/* 546 */     query.setString("eac001", eac001);
/* 547 */     List<Ac01> ac01Lst = query.list();
/* 548 */     if (ac01Lst == null || ac01Lst.isEmpty())
/* 549 */       throw new AppException("鏁版嵁搴撴棤璇ヤ汉鍛樹俊鎭紒"); 
/* 550 */     if (ac01Lst.size() > 1) {
/* 551 */       throw new AppException("鏁版嵁寮傚父锛?);
/*     */     }
/* 553 */     CopyIgnoreProperty.copy(ac01Lst.get(0), dto);
/* 554 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitCalculateDTO> calculateBenefit(BenefitCalculateDTO dto) throws AppException {
/* 562 */     HBSession sess = HBUtil.getHBSession();
/* 563 */     SysCal sysCal = new SysCal();
/* 564 */     List<BenefitCalculateDTO> list = new ArrayList<BenefitCalculateDTO>();
/* 565 */     double eac050 = 0.0D;
/* 566 */     if (dto.getEac049() == null) {
/* 567 */       throw new AppException("璁＄畻澶辫触锛佲€滀緵鍏荤被鍨嬧€濅负绌猴紒");
/*     */     }
/* 569 */     String hql = null;
/* 570 */     if (dto.getEac049().equals("17")) {
/* 571 */       if (dto.getAae144() == null || dto.getAic333() == null || dto.getAaz253() == null) {
/* 572 */         throw new AppException("璁＄畻澶辫触锛佲€滃瀵℃爣蹇椻€濇垨鈥滀緵鍏诲叧绯烩€濇垨鈥滄浜′汉鍛樷€濅负绌猴紒");
/*     */       }
/* 574 */       hql = "from Iaa5 t where t.eac049='" + dto.getEac049() + "' and t.aae144='" + dto.getAae144() + "' and t.aic333='" + dto.getAic333() + "'" + 
/* 575 */         " and t.aae041<=" + sysCal.getPyym() + " and (t.aae042>=" + sysCal.getPyym() + " or t.aae042 is null)";
/*     */     } else {
/*     */       
/* 578 */       hql = "from Iaa5 t where t.eac049='" + dto.getEac049() + "'" + 
/* 579 */         " and t.aae041<=" + sysCal.getPyym() + " and (t.aae042>=" + sysCal.getPyym() + " or t.aae042 is null)";
/*     */     } 
/*     */     
/* 582 */     Query query_iaa5 = sess.createQuery(hql);
/* 583 */     List<Iaa5> Iaa5List = query_iaa5.list();
/*     */     
/* 585 */     if (!dto.getEac049().equals("18")) {
/* 586 */       if (Iaa5List.isEmpty() || Iaa5List.size() > 1) {
/* 587 */         throw new AppException("璁＄畻澶辫触锛佽鍙戣鍒欒缃敊璇紒");
/*     */       }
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
/* 603 */       for (Iaa5 iaa5 : Iaa5List) {
/* 604 */         BenefitCalculateDTO benefitdto = new BenefitCalculateDTO();
/* 605 */         benefitdto.setAaa036(iaa5.getAaa036());
/*     */         
/* 607 */         Aa17 aa17 = (Aa17)sess.load(Aa17.class, iaa5.getAaa036());
/* 608 */         benefitdto.setAaa037(aa17.getAaa037());
/*     */ 
/*     */         
/* 611 */         if (iaa5.getAae041().longValue() > dto.getAae041().longValue()) {
/* 612 */           benefitdto.setAae041(iaa5.getAae041());
/*     */         } else {
/* 614 */           benefitdto.setAae041(dto.getAae041());
/*     */         } 
/*     */ 
/*     */         
/* 618 */         if (iaa5.getEae011().equals("0")) {
/* 619 */           Double localavg = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("01", sysCal.getPyym()));
/* 620 */           eac050 = Arith.round(Arith.mul(iaa5.getEae010().doubleValue(), Arith.div(localavg.doubleValue(), 12.0D)), 2);
/* 621 */         } else if (iaa5.getEae011().equals("1")) {
/* 622 */           eac050 = Arith.round(Arith.mul(iaa5.getEae010().doubleValue(), dto.getElc001().doubleValue()), 2);
/* 623 */         } else if (iaa5.getEae011().equals("2")) {
/* 624 */           eac050 = Arith.round(iaa5.getEae010().doubleValue(), 2);
/*     */         } else {
/* 626 */           throw new AppException("璁＄畻澶辫触锛佸緟閬囧熀鏁扮被鍒缃敊璇紒");
/*     */         } 
/* 628 */         if (dto.getEie001().equals("1")) {
/* 629 */           int month = DateUtil.monthsBetween(dto.getAac006().intValue() / 100, DateUtil.getYM(dto.getAlc040()).intValue());
/* 630 */           if (month < 216) {
/* 631 */             eac050 = Arith.round(Arith.mul(eac050, (216 - month)), 2);
/*     */           }
/* 633 */           else if (month >= 840) {
/* 634 */             eac050 = Arith.round(Arith.mul(eac050, 60.0D), 2);
/* 635 */           } else if (month >= 660 && month < 840) {
/* 636 */             eac050 = Arith.round(Arith.mul(eac050, (240 - month - 660)), 2);
/*     */           } else {
/* 638 */             eac050 = Arith.round(Arith.mul(eac050, 240.0D), 2);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 643 */         benefitdto.setAae019(Double.valueOf(eac050));
/* 644 */         benefitdto.setEac062(Long.valueOf(DateUtil.monthsBetween(benefitdto.getAae041().intValue(), (new SysCal()).getPyym().intValue())));
/* 645 */         benefitdto.setEac063(Double.valueOf(benefitdto.getAae019().doubleValue() * benefitdto.getEac062().longValue()));
/* 646 */         list.add(benefitdto);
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
/* 669 */     return list;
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
/*     */   public Double calcJBReturn(Long aac001, Long aae030) throws AppException {
/* 681 */     String sql = "select nvl(sum(b.aae019),0) from Ac82 a,Ac83 b where a.eaz047=b.eaz047 and a.aac001=" + aac001 + " and b.aaa036 in ('121108','121007','121008','121921','122512','122513') and b.eac064>=" + aae030;
/* 682 */     HBSession sess = HBUtil.getHBSession();
/* 683 */     Double money = Double.valueOf(0.0D);
/* 684 */     Iterator<Double> it = sess.createQuery(sql).list().iterator();
/* 685 */     if (it.hasNext()) {
/* 686 */       money = it.next();
/*     */     }
/* 688 */     return money;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BenefitCalculateDTO> calcBenefit(BenefitCalculateDTO dto) throws AppException {
/* 696 */     HBSession sess = HBUtil.getHBSession();
/* 697 */     SysCal sysCal = new SysCal();
/* 698 */     Double eac050 = Double.valueOf(0.0D);
/* 699 */     List<BenefitCalculateDTO> list = new ArrayList<BenefitCalculateDTO>();
/* 700 */     if (dto.getEac049() == null)
/* 701 */       throw new AppException("璁＄畻澶辫触锛佲€滀緵鍏荤被鍨嬧€濅负绌猴紒"); 
/* 702 */     if (dto.getEac049().equals("15") || dto.getEac049().equals("16")) {
/* 703 */       return null;
/*     */     }
/* 705 */     String hql = "from Iaa5 t where t.eac049='" + dto.getEac049() + "' and (t.aae042>=" + sysCal.getPyym() + " or t.aae042 is null)";
/*     */     
/* 707 */     Query query_iaa5 = sess.createQuery(hql);
/* 708 */     List<Iaa5> Iaa5List = query_iaa5.list();
/*     */     
/* 710 */     if (Iaa5List.isEmpty()) {
/* 711 */       throw new AppException("璁＄畻澶辫触锛佽鍙戣鍒欒缃敊璇紒");
/*     */     }
/* 713 */     for (Iaa5 iaa5 : Iaa5List) {
/* 714 */       BenefitCalculateDTO benefitdto = new BenefitCalculateDTO();
/* 715 */       benefitdto.setAaa036(iaa5.getAaa036());
/*     */       
/* 717 */       Aa17 aa17 = (Aa17)sess.load(Aa17.class, iaa5.getAaa036());
/* 718 */       benefitdto.setAaa037(aa17.getAaa037());
/*     */ 
/*     */       
/* 721 */       if (iaa5.getAae041().longValue() > dto.getAae041().longValue()) {
/* 722 */         benefitdto.setAae041(iaa5.getAae041());
/*     */       } else {
/* 724 */         benefitdto.setAae041(dto.getAae041());
/*     */       } 
/*     */ 
/*     */       
/* 728 */       if (iaa5.getEae011().equals("0")) {
/* 729 */         Double localavg = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("01", sysCal.getPyym()));
/* 730 */         eac050 = Double.valueOf(Arith.round(Arith.mul(iaa5.getEae010().doubleValue(), Arith.div(localavg.doubleValue(), 12.0D)), 2));
/* 731 */       } else if (iaa5.getEae011().equals("1")) {
/* 732 */         eac050 = Double.valueOf(Arith.round(Arith.mul(iaa5.getEae010().doubleValue(), dto.getElc001().doubleValue()), 2));
/* 733 */       } else if (iaa5.getEae011().equals("2")) {
/* 734 */         eac050 = Double.valueOf(Arith.round(iaa5.getEae010().doubleValue(), 2));
/*     */       } else {
/* 736 */         throw new AppException("璁＄畻澶辫触锛佸緟閬囧熀鏁扮被鍒缃敊璇紒");
/*     */       } 
/* 738 */       benefitdto.setAae019(eac050);
/* 739 */       benefitdto.setEac062(Long.valueOf(DateUtil.monthsBetween(benefitdto.getAae041().intValue(), (new SysCal()).getPyym().intValue())));
/* 740 */       benefitdto.setEac063(Double.valueOf(benefitdto.getAae019().doubleValue() * benefitdto.getEac062().longValue()));
/* 741 */       list.add(benefitdto);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 747 */     return list;
/*     */   }
/*     */   public List<AcceptConfirmDTO> getAc73DTO_List() {
/* 750 */     return this.ac73DTO_List;
/*     */   }
/*     */   public void setAc73DTO_List(List<AcceptConfirmDTO> ac73DTO_List) {
/* 753 */     this.ac73DTO_List = ac73DTO_List;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String searchaae010(Long aac001) throws AppException {
/* 763 */     String aae010 = "";
/* 764 */     HBSession sess = HBUtil.getHBSession();
/* 765 */     Query query = sess.createQuery("from Ac60 a where a.id.aac001=:aac001  and a.id.eae003='12' and a.aae008='6000' and a.aae116='0'");
/* 766 */     query.setLong("aac001", aac001.longValue());
/* 767 */     List<Ac60> list = query.list();
/* 768 */     if (list.size() > 0) {
/* 769 */       aae010 = ((Ac60)list.get(0)).getAae010();
/*     */     }
/* 771 */     return aae010;
/*     */   }
/*     */ 
/*     */   
/*     */   public String aaz002getAaa121(Long aaz002) {
/* 776 */     String aaa121 = null;
/* 777 */     HBSession sess = HBUtil.getHBSession();
/* 778 */     Query query = sess.createQuery("from Ae02 a where a.aaz002=:aaz002");
/* 779 */     query.setLong("aaz002", aaz002.longValue());
/* 780 */     List<Ae02> list = query.list();
/* 781 */     if (list.size() > 0) {
/* 782 */       aaa121 = ((Ae02)list.get(0)).getAaa121();
/*     */     }
/* 784 */     return aaa121;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\BenefitConfirmEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

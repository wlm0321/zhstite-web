/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac73Id;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.oldage.bs.BenefitOncePaySaveDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.BenefitOncePayDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralAccountDetailDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Ict2;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Ict4;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Ict4Id;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.BenefitChangedDTO;
/*     */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbagricquery.JBAgricQueryDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BenefitOncePaysBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   private BenefitOncePayDTO benefitOncePayDTO;
/*     */   private List<BenefitOncePayDTO> items;
/*     */   
/*     */   public BenefitOncePayDTO getBenefitOncePayDTO() {
/*  50 */     return this.benefitOncePayDTO;
/*     */   }
/*     */   
/*     */   public void setBenefitOncePayDTO(BenefitOncePayDTO benefitOncePayDTO) {
/*  54 */     this.benefitOncePayDTO = benefitOncePayDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitOncePaySaveDTO getBankAcc(String aae136) throws AppException {
/*  64 */     HBSession sess = HBUtil.getHBSession();
/*  65 */     BenefitOncePaySaveDTO dto = new BenefitOncePaySaveDTO();
/*  66 */     List<Ac01> list_ac01 = sess.createQuery("from Ac01 a where a.aae135=:aae135").setString("aae135", aae136).list();
/*     */     
/*  68 */     Long aac001 = Long.valueOf(0L);
/*  69 */     if (list_ac01.size() > 0)
/*     */     {
/*     */       
/*  72 */       aac001 = ((Ac01)list_ac01.get(0)).getAac001();
/*     */     }
/*  74 */     List<Kc54> list_ac11 = sess.createQuery("from Kc54 a where a.aac001=:aac001 and a.eaz050='1' and a.aae100='1' order by eke100 desc").setLong("aac001", aac001.longValue()).list();
/*  75 */     if (list_ac11.size() > 0) {
/*     */       
/*  77 */       dto.setAae008(((Kc54)list_ac11.get(0)).getAae008());
/*  78 */       dto.setAae009(((Kc54)list_ac11.get(0)).getAae009());
/*  79 */       dto.setAae010(((Kc54)list_ac11.get(0)).getAae010());
/*     */     } 
/*     */     
/*  82 */     String sql = " select mobile_no  from sb_qzsr_card_mobile a where  a.clbz = '1' and a.cert_no ='" + aae136 + "' ";
/*  83 */     CommonQueryBS query = new CommonQueryBS();
/*  84 */     query.setConnection(sess.connection());
/*  85 */     query.setQuerySQL(sql.toString());
/*  86 */     Vector<?> vector = query.query();
/*  87 */     Iterator<?> iterator = vector.iterator();
/*  88 */     if (iterator.hasNext()) {
/*  89 */       while (iterator.hasNext()) {
/*  90 */         HashMap tmp = (HashMap)iterator.next();
/*  91 */         dto.setAae005(tmp.get("mobile_no").toString());
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  97 */     return dto;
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
/*     */   public Double takeCalParam() throws AppException {
/* 109 */     Double cal = Double.valueOf(0.0D);
/* 110 */     Long aae003 = Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM")));
/* 111 */     cal = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("1401", aae003));
/* 112 */     return cal;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public BenefitChangedDTO loadBasicMessage(Long aac001) throws AppException {
/* 118 */     HBSession sess = HBUtil.getHBSession();
/* 119 */     String hql = "from Ac20 ac where ac.aac001=:aac001 and ac.aae140=:aae140";
/* 120 */     Query query = sess.createQuery(hql);
/* 121 */     query.setLong("aac001", aac001.longValue());
/* 122 */     query.setString("aae140", "14");
/* 123 */     List<Ac20> list = query.list();
/*     */     
/* 125 */     if (list.isEmpty()) {
/* 126 */       throw new AppException("璇ヤ汉鍛樻棤鍙備繚璁板綍锛岃鍏堟坊鍔犲啘淇濆弬淇濊褰?");
/*     */     }
/* 128 */     String hql2 = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/* 129 */     Query query2 = sess.createQuery(hql2);
/* 130 */     query2.setLong("aac001", aac001.longValue());
/* 131 */     query2.setString("eae003", "14");
/*     */     
/* 133 */     list.size();
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 138 */     String hql4 = "from Ict2 ic where ic.aac001=:aac001";
/* 139 */     Query query4 = sess.createQuery(hql4);
/* 140 */     query4.setLong("aac001", aac001.longValue());
/* 141 */     List<Ict2> list4 = query4.list();
/* 142 */     if (list4.size() > 0) {
/* 143 */       String hql6 = "from Aa50 a where a.aaz308=:aaz308 '";
/* 144 */       Query query6 = sess.createQuery(hql6);
/* 145 */       query6.setLong("aaz308", ((Ict2)list4.get(0)).getAaz308().longValue());
/* 146 */       List<Aa50> list6 = query6.list();
/* 147 */       ((Aa50)list6.get(0)).getAae016().equals("1");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 154 */     BenefitChangedDTO benefitChangedDTO = new BenefitChangedDTO();
/* 155 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 156 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac20)list.get(0)).getAaz001());
/* 157 */     benefitChangedDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 158 */     benefitChangedDTO.setAab004(orgInfoPublicDTO.getAab004());
/* 159 */     benefitChangedDTO.setAaz159(((Ac20)list.get(0)).getAaz159());
/*     */     
/* 161 */     return benefitChangedDTO;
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
/*     */   public List<RuralAccountDetailDTO> calculateBenefit(Long aac001, Long eac038) throws AppException {
/* 200 */     String eaa022 = "70";
/* 201 */     HBSession sess = HBUtil.getHBSession();
/* 202 */     List<RuralAccountDetailDTO> list = new ArrayList<RuralAccountDetailDTO>();
/*     */     
/* 204 */     Long begin_date = null;
/* 205 */     Long end_date = null;
/*     */     
/* 207 */     String hql = "from Acn1 a where a.aac001=:aac001 and (a.aae101='0' or a.aae101 is null) order by a.eae046";
/* 208 */     Query query = sess.createQuery(hql);
/* 209 */     query.setLong("aac001", aac001.longValue());
/* 210 */     List<Acn1> list_acn1 = query.list();
/* 211 */     if (list_acn1.isEmpty()) {
/* 212 */       throw new AppException("鍙栧啘鏉戝吇鑰佺即璐规槑缁嗗け璐ワ紒");
/*     */     }
/*     */     
/* 215 */     for (int i = 0; i < list_acn1.size(); i++) {
/* 216 */       String hql2 = "from Ict4 where aac001=" + ((Acn1)list_acn1.get(i)).getAac001() + 
/* 217 */         " and eae046='" + DateFactory.DateTranString(((Acn1)list_acn1.get(i)).getEae046(), "yyyy-MM-dd") + "'";
/* 218 */       List<Ict4> li_ict4 = sess.createQuery(hql2).list();
/* 219 */       if (li_ict4.size() > 0 && !li_ict4.isEmpty()) {
/* 220 */         list_acn1.remove(i);
/* 221 */         i--;
/*     */       } 
/*     */     } 
/* 224 */     for (Acn1 acn1 : list_acn1) {
/*     */       
/* 226 */       RuralAccountDetailDTO ruralAccountDetailDTO = new RuralAccountDetailDTO();
/* 227 */       CopyIgnoreProperty.copy(acn1, ruralAccountDetailDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 233 */       Double aae058 = acn1.getAae058();
/* 234 */       begin_date = Long.valueOf(DateUtil.addMonths(DateUtil.getYM(acn1.getEae046()).intValue(), 1));
/* 235 */       end_date = eac038;
/*     */       
/* 237 */       hql = "from Aa02 a where a.eaa022=:eaa022 and a.eaa021 > :eaa021_b and a.eaa021 <= :eaa021_e order by a.eaa021 asc";
/* 238 */       query = sess.createQuery(hql);
/* 239 */       query.setLong("eaa021_b", begin_date.longValue());
/* 240 */       query.setLong("eaa021_e", end_date.longValue());
/* 241 */       query.setString("eaa022", eaa022);
/* 242 */       List<Aa02> list_aa02 = query.list();
/*     */       
/* 244 */       int loop_num = list_aa02.size() + 1;
/*     */       
/* 246 */       for (int j = 0; j < loop_num; j++) {
/* 247 */         hql = "from Aa02 a where a.eaa022=:eaa022 and a.eaa021 <= :eaa021 order by a.eaa021 desc";
/* 248 */         query = sess.createQuery(hql);
/* 249 */         query.setLong("eaa021", begin_date.longValue());
/* 250 */         query.setString("eaa022", eaa022);
/* 251 */         List<Aa02> list_aa02_b = query.list();
/* 252 */         Aa02 aa02 = null;
/*     */         
/* 254 */         if (list_aa02_b.isEmpty()) {
/* 255 */           throw new AppException("鍙栫粨鎭埄鐜囧け璐ワ紒");
/*     */         }
/* 257 */         aa02 = list_aa02_b.get(0);
/*     */ 
/*     */         
/* 260 */         hql = "from Aa02 a where a.eaa022=:eaa022 and a.eaa021 > :eaa021 order by a.eaa021 asc";
/* 261 */         query = sess.createQuery(hql);
/* 262 */         query.setLong("eaa021", begin_date.longValue());
/* 263 */         query.setString("eaa022", eaa022);
/* 264 */         List<Aa02> list_aa02_e = query.list();
/* 265 */         if (list_aa02_e.isEmpty()) {
/* 266 */           end_date = eac038;
/*     */         } else {
/* 268 */           end_date = new Long(DateUtil.addMonths(((Aa02)list_aa02_e.get(0)).getEaa021().intValue(), -1));
/* 269 */           if (end_date.longValue() > eac038.longValue()) {
/* 270 */             end_date = eac038;
/*     */           }
/*     */         } 
/*     */         
/* 274 */         int month = DateUtil.monthsBetween(begin_date.intValue(), end_date.intValue()) + 1;
/*     */         
/* 276 */         aae058 = Double.valueOf(Arith.round(Arith.mul(aae058.doubleValue(), Math.pow(Arith.add(aa02.getEaa023().doubleValue(), 1.0D), Arith.round(Arith.div(month, 12.0D), 4))), 4));
/*     */         
/* 278 */         if (end_date.longValue() < eac038.longValue()) {
/* 279 */           begin_date = ((Aa02)list_aa02_e.get(0)).getEaa021();
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 284 */       if (list.size() == 0) {
/* 285 */         if (acn1.getAac001().toString().equals("3011770065")) {
/* 286 */           aae058 = Double.valueOf(aae058.doubleValue() - 277.02D);
/*     */         }
/* 288 */         if (acn1.getAac001().toString().equals("1204938")) {
/* 289 */           aae058 = Double.valueOf(aae058.doubleValue() - 447.02D);
/*     */         }
/* 291 */         if (acn1.getAac001().toString().equals("1019777")) {
/* 292 */           aae058 = Double.valueOf(aae058.doubleValue() - 756.29D);
/*     */         }
/* 294 */         if (acn1.getAac001().toString().equals("813429")) {
/* 295 */           aae058 = Double.valueOf(aae058.doubleValue() - 20.53D);
/*     */         }
/* 297 */         if (acn1.getAac001().toString().equals("3011513702")) {
/* 298 */           aae058 = Double.valueOf(aae058.doubleValue() - 209.72D);
/*     */         }
/*     */       } 
/*     */       
/* 302 */       ruralAccountDetailDTO.setPay(aae058);
/* 303 */       list.add(ruralAccountDetailDTO);
/*     */     } 
/*     */ 
/*     */     
/* 307 */     return list;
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
/*     */   public Object save() throws AppException {
/* 319 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 322 */     Ict2 ict2 = new Ict2();
/* 323 */     BeanUtil.propertyCopy(this.benefitOncePayDTO, ict2);
/* 324 */     ict2.setEac070("0");
/* 325 */     sess.save(ict2);
/*     */ 
/*     */     
/* 328 */     for (BenefitOncePayDTO dto2 : this.items) {
/* 329 */       Ict4Id ict4Id = new Ict4Id();
/* 330 */       BeanUtil.propertyCopy(dto2, ict4Id);
/* 331 */       Ict4 ict4 = new Ict4();
/* 332 */       ict4.setId(ict4Id);
/* 333 */       sess.save(ict4);
/*     */     } 
/*     */ 
/*     */     
/* 337 */     Ac72 ac72 = new Ac72();
/* 338 */     BeanUtil.propertyCopy(this.benefitOncePayDTO, ac72);
/* 339 */     sess.save(ac72);
/*     */     
/* 341 */     Ac73Id id = null;
/* 342 */     Ac73 ac73 = null;
/*     */ 
/*     */     
/* 345 */     if (this.benefitOncePayDTO.getEac046().doubleValue() != 0.0D) {
/* 346 */       id = new Ac73Id();
/* 347 */       id.setAaz308(this.benefitOncePayDTO.getAaz308());
/* 348 */       id.setAaa036("140002");
/* 349 */       ac73 = new Ac73();
/* 350 */       ac73.setId(id);
/* 351 */       ac73.setAae019(this.benefitOncePayDTO.getEac046());
/* 352 */       sess.save(ac73);
/*     */     } 
/* 354 */     super.save();
/* 355 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 365 */     HBSession sess = HBUtil.getHBSession();
/* 366 */     Ict2 ict2 = (Ict2)sess.load(Ict2.class, aaz308);
/* 367 */     Ac72 ac72 = (Ac72)sess.load(Ac72.class, aaz308);
/* 368 */     this.benefitOncePayDTO = new BenefitOncePayDTO();
/* 369 */     BeanUtil.propertyCopy(ict2, this.benefitOncePayDTO);
/* 370 */     this.benefitOncePayDTO.setEac059("9003");
/* 371 */     BeanUtil.propertyCopy(ac72, this.benefitOncePayDTO);
/* 372 */     super.load(aaz308);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 378 */     BankAccountInfoBS.setInsureStateIsTerminate(getBenefitOncePayDTO().getAaz159(), getBenefitOncePayDTO().getAaz308());
/*     */   }
/*     */ 
/*     */   
/*     */   public List<JBAgricQueryDTO> acn1info(Long aac001) throws AppException {
/* 383 */     StringBuffer sql = new StringBuffer();
/* 384 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 386 */     sql.append("select  a.*,b.aab004  from Acn1 a ,ae10 b where  a.aac001= " + aac001 + 
/* 387 */         " and not exists (select 1 from ict4 c where aac001= " + aac001 + 
/* 388 */         "and c.eae046 = to_char(a.eae046,'yyyy-mm-dd')) and (a.aae101='0' or a.aae101 is null) and a.aaz001=b.aaz001 order by a.eae046 desc ");
/*     */     
/* 390 */     CommonQueryBS query = new CommonQueryBS();
/* 391 */     query.setConnection(sess.connection());
/* 392 */     query.setQuerySQL(sql.toString());
/* 393 */     Vector<?> vector = query.query();
/* 394 */     Iterator<?> iterator = vector.iterator();
/* 395 */     List<JBAgricQueryDTO> list = new ArrayList<JBAgricQueryDTO>();
/* 396 */     if (iterator.hasNext()) {
/* 397 */       while (iterator.hasNext()) {
/* 398 */         HashMap tmp = (HashMap)iterator.next();
/* 399 */         JBAgricQueryDTO dto = new JBAgricQueryDTO();
/* 400 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 401 */         list.add(dto);
/*     */       } 
/*     */     } else {
/* 404 */       throw new AppException("璇ヤ汉鍛樻病鏈夊啘鏉戝吇鑰佺即璐硅褰曪紒");
/*     */     } 
/* 406 */     return list;
/*     */   }
/*     */   
/*     */   public List<BenefitOncePayDTO> getItems() {
/* 410 */     return this.items;
/*     */   }
/*     */   
/*     */   public void setItems(List<BenefitOncePayDTO> items) {
/* 414 */     this.items = items;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\BenefitOncePaysBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

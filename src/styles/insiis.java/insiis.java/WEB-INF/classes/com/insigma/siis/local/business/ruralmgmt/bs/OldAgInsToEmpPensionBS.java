/*     */ package WEB.com.insigma.siis.local.business.ruralmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BenefitChangeEventBS;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinanacePayAssistantDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.FinancePayItemDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.entity.Ac72;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa02;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.finance.bs.FinanceInterface;
/*     */ import com.insigma.siis.local.business.finance.entity.Aa16;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.OldAgeArchivesAlterEventBS;
/*     */ import com.insigma.siis.local.business.ruralmgmt.bs.RuralAccountDetailDTO;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Ac74;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Acn1;
/*     */ import com.insigma.siis.local.business.ruralmgmt.entity.Ict2;
/*     */ import com.insigma.siis.local.module.oldagemgmt.jbagricquery.JBAgricQueryDTO;
/*     */ import com.insigma.siis.local.module.ruralmgmt.oldaginstoemppension.OldAgInsToEmpPensionDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldAgInsToEmpPensionBS
/*     */   extends BenefitChangeEventBS
/*     */ {
/*     */   public Double takeCalParam() throws AppException {
/*  75 */     Double cal = Double.valueOf(0.0D);
/*  76 */     Long aae003 = Long.valueOf(Long.parseLong(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMM")));
/*  77 */     cal = Double.valueOf((new YearPolicyParaBS()).getYearPolicyPara("1401", aae003));
/*  78 */     return cal;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public OldAgInsToEmpPensionDTO loadBasicMessage(Long aac001) throws AppException {
/*  84 */     HBSession sess = HBUtil.getHBSession();
/*  85 */     String hql = "from Ac20 ac where ac.aac001=:aac001 and ac.aae140=:aae140";
/*  86 */     Query query = sess.createQuery(hql);
/*  87 */     query.setLong("aac001", aac001.longValue());
/*  88 */     query.setString("aae140", "14");
/*  89 */     List<Ac20> list = query.list();
/*     */     
/*  91 */     if (list.isEmpty()) {
/*  92 */       throw new AppException("璇ヤ汉鍛樻棤鍙備繚璁板綍锛岃鍏堟坊鍔犲啘淇濆弬淇濊褰?");
/*     */     }
/*  94 */     String hql2 = "from Ac60 ac where ac.id.aac001=:aac001 and ac.id.eae003=:eae003";
/*  95 */     Query query2 = sess.createQuery(hql2);
/*  96 */     query2.setLong("aac001", aac001.longValue());
/*  97 */     query2.setString("eae003", "14");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 105 */     String hql4 = "from Ict2 ic where ic.aac001=:aac001";
/* 106 */     Query query4 = sess.createQuery(hql4);
/* 107 */     query4.setLong("aac001", aac001.longValue());
/* 108 */     List<Ict2> list4 = query4.list();
/* 109 */     if (list4.size() > 0) {
/* 110 */       String hql6 = "from Aa50 a where a.aaz308=:aaz308 '";
/* 111 */       Query query6 = sess.createQuery(hql6);
/* 112 */       query6.setLong("aaz308", ((Ict2)list4.get(0)).getAaz308().longValue());
/* 113 */       List<Aa50> list6 = query6.list();
/* 114 */       ((Aa50)list6.get(0)).getAae016().equals("1");
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 121 */     OldAgInsToEmpPensionDTO OldAgInsToEmpPensionDTO = new OldAgInsToEmpPensionDTO();
/* 122 */     OldAgeArchivesAlterEventBS orgInfoPublicBS = new OldAgeArchivesAlterEventBS();
/* 123 */     SaveOrgInsDTO orgInfoPublicDTO = orgInfoPublicBS.getInfoByAaz001(((Ac20)list.get(0)).getAaz001());
/* 124 */     OldAgInsToEmpPensionDTO.setAab001(orgInfoPublicDTO.getAab001());
/* 125 */     OldAgInsToEmpPensionDTO.setAab004(orgInfoPublicDTO.getAab004());
/* 126 */     OldAgInsToEmpPensionDTO.setAaz159(((Ac20)list.get(0)).getAaz159());
/*     */     
/* 128 */     return OldAgInsToEmpPensionDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<RuralAccountDetailDTO> calculateBenefit(Long aac001, Long eac038, String eac040) throws AppException {
/* 136 */     HBSession sess = HBUtil.getHBSession();
/* 137 */     List<RuralAccountDetailDTO> list = new ArrayList<RuralAccountDetailDTO>();
/*     */     
/* 139 */     Long begin_date = null;
/* 140 */     Long end_date = null;
/*     */     
/* 142 */     String hql = "from Acn1 a where a.aac001=:aac001 and (a.aae101='0' or a.aae101 is null) order by a.eae046";
/* 143 */     Query query = sess.createQuery(hql);
/* 144 */     query.setLong("aac001", aac001.longValue());
/* 145 */     List<Acn1> list_acn1 = query.list();
/* 146 */     if (list_acn1.isEmpty()) {
/* 147 */       throw new AppException("鍙栧啘鏉戝吇鑰佺即璐规槑缁嗗け璐ワ紒");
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
/* 166 */     for (Acn1 acn1 : list_acn1) {
/*     */       
/* 168 */       RuralAccountDetailDTO ruralAccountDetailDTO = new RuralAccountDetailDTO();
/* 169 */       CopyIgnoreProperty.copy(acn1, ruralAccountDetailDTO);
/*     */ 
/*     */ 
/*     */       
/* 173 */       Double aae058 = acn1.getAae058();
/* 174 */       begin_date = Long.valueOf(DateUtil.addMonths(DateUtil.getYM(acn1.getEae046()).intValue(), 1));
/* 175 */       end_date = eac038;
/*     */       
/* 177 */       hql = "from Aa02 a where a.eaa022=:eaa022 and a.eaa021 > :eaa021_b and a.eaa021 <= :eaa021_e order by a.eaa021 asc";
/* 178 */       query = sess.createQuery(hql);
/* 179 */       query.setLong("eaa021_b", begin_date.longValue());
/* 180 */       query.setLong("eaa021_e", end_date.longValue());
/* 181 */       query.setString("eaa022", eac040);
/* 182 */       List<Aa02> list_aa02 = query.list();
/*     */       
/* 184 */       int loop_num = list_aa02.size() + 1;
/*     */       
/* 186 */       for (int i = 0; i < loop_num; i++) {
/* 187 */         hql = "from Aa02 a where a.eaa022=:eaa022 and a.eaa021 <= :eaa021 order by a.eaa021 desc";
/* 188 */         query = sess.createQuery(hql);
/* 189 */         query.setLong("eaa021", begin_date.longValue());
/* 190 */         query.setString("eaa022", eac040);
/* 191 */         List<Aa02> list_aa02_b = query.list();
/* 192 */         Aa02 aa02 = null;
/*     */         
/* 194 */         if (list_aa02_b.isEmpty()) {
/* 195 */           throw new AppException("鍙栫粨鎭埄鐜囧け璐ワ紒");
/*     */         }
/* 197 */         aa02 = list_aa02_b.get(0);
/*     */ 
/*     */         
/* 200 */         hql = "from Aa02 a where a.eaa022=:eaa022 and a.eaa021 > :eaa021 order by a.eaa021 asc";
/* 201 */         query = sess.createQuery(hql);
/* 202 */         query.setLong("eaa021", begin_date.longValue());
/* 203 */         query.setString("eaa022", eac040);
/* 204 */         List<Aa02> list_aa02_e = query.list();
/* 205 */         if (list_aa02_e.isEmpty()) {
/* 206 */           end_date = eac038;
/*     */         } else {
/* 208 */           end_date = new Long(DateUtil.addMonths(((Aa02)list_aa02_e.get(0)).getEaa021().intValue(), -1));
/* 209 */           if (end_date.longValue() > eac038.longValue()) {
/* 210 */             end_date = eac038;
/*     */           }
/*     */         } 
/*     */         
/* 214 */         int month = DateUtil.monthsBetween(begin_date.intValue(), end_date.intValue()) + 1;
/*     */         
/* 216 */         aae058 = Double.valueOf(Arith.round(Arith.mul(aae058.doubleValue(), Math.pow(Arith.add(aa02.getEaa023().doubleValue(), 1.0D), Arith.round(Arith.div(month, 12.0D), 4))), 4));
/*     */         
/* 218 */         if (end_date.longValue() < eac038.longValue()) {
/* 219 */           begin_date = ((Aa02)list_aa02_e.get(0)).getEaa021();
/*     */         }
/*     */       } 
/*     */       
/* 223 */       ruralAccountDetailDTO.setPay(aae058);
/* 224 */       list.add(ruralAccountDetailDTO);
/*     */     } 
/*     */ 
/*     */     
/* 228 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<OldAgInsToEmpPensionDTO> calculateDataEvent(Long aac001, Double eac046, Double eaa022, Boolean flag_zdbj) throws AppException {
/* 239 */     List<OldAgInsToEmpPensionDTO> calDTOList = new ArrayList<OldAgInsToEmpPensionDTO>();
/*     */ 
/*     */     
/* 242 */     Double myzsjs = eaa022;
/*     */     
/* 244 */     Double myNum08 = Double.valueOf((new BigDecimal(myzsjs.doubleValue() * 0.28D)).setScale(0, 4).doubleValue());
/*     */     
/* 246 */     Double myNum09 = Double.valueOf((new BigDecimal(myzsjs.doubleValue() * 0.23D)).setScale(0, 4).doubleValue());
/*     */     
/* 248 */     Double myNum10 = Double.valueOf((new BigDecimal(myzsjs.doubleValue() * 0.22D)).setScale(0, 4).doubleValue());
/*     */ 
/*     */ 
/*     */     
/* 252 */     Double myBalance = eac046;
/*     */     
/* 254 */     String sql = "";
/* 255 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 257 */     if (flag_zdbj.booleanValue()) {
/*     */       
/* 259 */       sql = "select distinct days from (select to_char(to_date('1995-01-01', 'yyyy-mm-dd') + rownum - 1,'yyyymm') days from all_objects where rownum <= to_date(to_char(sysdate, 'yyyy')-1 || '-12-31','yyyy-mm-dd') - to_date('1995-01-01', 'yyyy-mm-dd') + 1 order by days desc) where days not in (select t.aae003 from ac43 t where t.aac001 = '" + 
/*     */         
/* 261 */         aac001 + "' and t.aae140 = 10) order by days desc";
/* 262 */       CommonQueryBS query = new CommonQueryBS();
/* 263 */       query.setConnection(sess.connection());
/* 264 */       query.setQuerySQL(sql);
/* 265 */       Vector<?> vector = query.query();
/* 266 */       Iterator<?> iterator = vector.iterator();
/* 267 */       if (iterator.hasNext()) {
/* 268 */         while (iterator.hasNext()) {
/* 269 */           HashMap tmp = (HashMap)iterator.next();
/* 270 */           OldAgInsToEmpPensionDTO calDTO = new OldAgInsToEmpPensionDTO();
/* 271 */           String myDate = tmp.get("days").toString();
/* 272 */           calDTO = calDateCost(myDate, myNum08, myNum09, myNum10, myBalance);
/* 273 */           if (calDTO == null) {
/*     */             break;
/*     */           }
/*     */ 
/*     */           
/* 278 */           myBalance = calDTO.getEac046();
/*     */           
/* 280 */           calDTOList.add(calDTO);
/*     */         } 
/*     */       } else {
/* 283 */         throw new AppException("璇ヤ汉鍛樻病鏈夊啘鏉戝吇鑰佺即璐硅褰曪紒");
/*     */       } 
/*     */     } else {
/*     */       
/* 287 */       sql = "select distinct days from (select to_char(to_date('1995-01-01', 'yyyy-mm-dd') + rownum - 1,'yyyymm') days from all_objects where rownum <= add_months(sysdate, -1) - to_date('1995-01-01', 'yyyy-mm-dd') + 1 order by days desc) where days < (select min(t.aae003) from ac43 t where t.aac001 = '" + 
/*     */         
/* 289 */         aac001 + "' and t.aae140 = 10) order by days desc";
/* 290 */       CommonQueryBS query = new CommonQueryBS();
/* 291 */       query.setConnection(sess.connection());
/* 292 */       query.setQuerySQL(sql);
/* 293 */       Vector<?> vector = query.query();
/* 294 */       Iterator<?> iterator = vector.iterator();
/* 295 */       if (iterator.hasNext()) {
/* 296 */         while (iterator.hasNext()) {
/* 297 */           HashMap tmp = (HashMap)iterator.next();
/* 298 */           OldAgInsToEmpPensionDTO calDTO = new OldAgInsToEmpPensionDTO();
/* 299 */           String myDate = tmp.get("days").toString();
/* 300 */           calDTO = calDateCost(myDate, myNum08, myNum09, myNum10, myBalance);
/* 301 */           if (calDTO == null) {
/*     */             break;
/*     */           }
/*     */ 
/*     */           
/* 306 */           myBalance = calDTO.getEac046();
/*     */           
/* 308 */           calDTOList.add(calDTO);
/*     */         } 
/*     */       } else {
/* 311 */         throw new AppException("璇ヤ汉鍛樻病鏈夊啘鏉戝吇鑰佺即璐硅褰曪紒");
/*     */       } 
/*     */     } 
/* 314 */     return calDTOList;
/*     */   }
/*     */   
/*     */   public OldAgInsToEmpPensionDTO calDateCost(String myDate, Double myNum08, Double myNum09, Double myNum10, Double myBalance) throws AppException {
/* 318 */     OldAgInsToEmpPensionDTO calDTO = new OldAgInsToEmpPensionDTO();
/* 319 */     Double YuE = myBalance;
/* 320 */     if (Long.valueOf(myDate).longValue() > Long.valueOf("200912").longValue()) {
/* 321 */       if (myBalance.doubleValue() > myNum10.doubleValue()) {
/* 322 */         YuE = Double.valueOf(myBalance.doubleValue() - myNum10.doubleValue());
/* 323 */         calDTO.setMyCost(myNum10.toString());
/* 324 */         calDTO.setMyDate(String.valueOf(myDate.substring(0, 4).trim()) + "骞? + myDate.substring(4, 6).trim() + "鏈?);
/*     */       } else {
/* 326 */         return null;
/*     */       } 
/* 328 */     } else if (Long.valueOf(myDate).longValue() > Long.valueOf("200812").longValue()) {
/* 329 */       if (myBalance.doubleValue() > myNum09.doubleValue()) {
/* 330 */         YuE = Double.valueOf(myBalance.doubleValue() - myNum09.doubleValue());
/* 331 */         calDTO.setMyCost(myNum09.toString());
/* 332 */         calDTO.setMyDate(String.valueOf(myDate.substring(0, 4).trim()) + "骞? + myDate.substring(4, 6).trim() + "鏈?);
/*     */       } else {
/* 334 */         return null;
/*     */       } 
/* 336 */     } else if (Long.valueOf(myDate).longValue() > Long.valueOf("199412").longValue()) {
/* 337 */       if (myBalance.doubleValue() > myNum08.doubleValue()) {
/* 338 */         YuE = Double.valueOf(myBalance.doubleValue() - myNum08.doubleValue());
/* 339 */         calDTO.setMyCost(myNum08.toString());
/* 340 */         calDTO.setMyDate(String.valueOf(myDate.substring(0, 4).trim()) + "骞? + myDate.substring(4, 6).trim() + "鏈?);
/*     */       } else {
/* 342 */         return null;
/*     */       } 
/*     */     } else {
/* 345 */       throw new AppException("鎶樼畻骞存湀寮傚父锛?);
/*     */     } 
/* 347 */     calDTO.setEac046(YuE);
/* 348 */     return calDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(OldAgInsToEmpPensionDTO dto) throws AppException {
/* 359 */     HBSession sess = HBUtil.getHBSession();
/* 360 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*     */     
/* 362 */     eventDto.setAaz002(dto.getAaz002());
/* 363 */     eventDto.setAaz309("AC74");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 371 */     JSONArray jList3 = JSONArray.fromObject(dto.getGridData());
/* 372 */     String jj = "";
/* 373 */     String yy = "";
/* 374 */     String mm = "";
/* 375 */     if (jList3.size() > 0) {
/* 376 */       for (int j = 0; j < jList3.size(); j++) {
/* 377 */         JSONObject jo = jList3.getJSONObject(j);
/* 378 */         yy = jo.getString("zsnx").substring(0, 4);
/* 379 */         mm = jo.getString("zsnx").substring(5, 7);
/* 380 */         jj = String.valueOf(jj) + yy + mm + ",";
/*     */       } 
/* 382 */       jj = jj.substring(0, jj.length() - 1);
/*     */     } 
/* 384 */     Ac74 ac74 = new Ac74();
/*     */     
/* 386 */     ac74.setAaz002(dto.getAaz002());
/*     */     
/* 388 */     ac74.setAaz308(dto.getAaz308());
/*     */     
/* 390 */     ac74.setAac001(dto.getAac001());
/*     */     
/* 392 */     ac74.setEac046(Double.valueOf(dto.getEac046bak().doubleValue()));
/*     */     
/* 394 */     ac74.setEic007(Double.valueOf(0.0D));
/*     */     
/* 396 */     ac74.setAac177(Long.valueOf(dto.getAae002().longValue()));
/*     */     
/* 398 */     ac74.setAac178(Double.valueOf(dto.getEac046bak().doubleValue() - dto.getEac046().doubleValue()));
/*     */     
/* 400 */     ac74.setAac181(dto.getAae013());
/*     */     
/* 402 */     ac74.setAac183(Double.valueOf(dto.getEac046().doubleValue()));
/*     */     
/* 404 */     ac74.setAac184(jj);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 411 */     ac74.setFlag(dto.getFlag1());
/* 412 */     sess.save(ac74);
/*     */ 
/*     */     
/* 415 */     Ac72 ac72 = new Ac72();
/* 416 */     CopyIgnoreProperty.copy(dto, ac72);
/* 417 */     sess.save(ac72);
/*     */     
/* 419 */     Query query_qy = sess.createQuery("from Ac20 i where i.aac001=:aac001 and i.aae140='10' ");
/*     */     
/* 421 */     query_qy.setLong("aac001", dto.getAac001().longValue());
/* 422 */     List<Ac20> ac20List = query_qy.list();
/*     */     
/* 424 */     String myYear = "";
/* 425 */     String myDate = "";
/* 426 */     String myCost = "";
/* 427 */     String eaa022 = dto.getEaa022();
/* 428 */     Long aac001 = dto.getAac001();
/* 429 */     if (jList3.size() > 0) {
/* 430 */       for (int j = 0; j < jList3.size(); j++) {
/* 431 */         JSONObject jo = jList3.getJSONObject(j);
/* 432 */         yy = jo.getString("zsnx").substring(0, 4);
/* 433 */         mm = jo.getString("zsnx").substring(5, 7);
/* 434 */         myYear = String.valueOf(yy) + mm;
/* 435 */         myDate = String.valueOf(yy) + mm;
/* 436 */         myCost = jo.getString("zsje");
/* 437 */         saveAc43(aac001, dto.getAaz308(), myYear, myDate, Double.valueOf(myCost), eaa022, ac20List);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 442 */     Query query = sess.createQuery("from Ac02 i where i.aac001=:aac001 and i.aae140='14' ");
/*     */     
/* 444 */     query.setLong("aac001", dto.getAac001().longValue());
/* 445 */     List<Ac02> ac02List = query.list();
/*     */     
/* 447 */     Long aaz159 = ((Ac02)ac02List.get(0)).getAaz159();
/*     */     
/* 449 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, aaz159);
/* 450 */     ac02.setAac008("4");
/* 451 */     ac02.setAae030(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 452 */     sess.update(ac02);
/* 453 */     List<Ac20> li = sess.createQuery("from Ac20 where aac001=" + aac001 + " and aae140='14' ").list();
/* 454 */     for (int i = 0; i < li.size(); i++) {
/* 455 */       ((Ac20)li.get(i)).setAac031("3");
/* 456 */       sess.update(li.get(i));
/*     */     } 
/*     */     
/* 459 */     return null;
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
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz308) throws AppException {
/* 482 */     HBSession sess = HBUtil.getHBSession();
/* 483 */     List<Ac74> list_ac74 = sess.createQuery(" from Ac74 b where b.aaz308=" + aaz308).list();
/* 484 */     List<Ac20> list_ac20 = sess.createQuery("from Ac20 a where a.aae140='14'  and a.aac001=" + ((Ac74)list_ac74.get(0)).getAac001()).list();
/* 485 */     List<Ac72> list_ac72 = sess.createQuery("from Ac72 c where c.aaz308=" + aaz308).list();
/*     */     
/* 487 */     FinancePayDTO fp = new FinancePayDTO();
/* 488 */     fp.setAac001(((Ac74)list_ac74.get(0)).getAac001());
/* 489 */     fp.setAaa121("T30019");
/* 490 */     fp.setAaz002(((Ac74)list_ac74.get(0)).getAaz002());
/* 491 */     fp.setAae002((new SysCal()).getPyym());
/* 492 */     fp.setAae145("21");
/* 493 */     fp.setEad031(((Ac74)list_ac74.get(0)).getAac178());
/* 494 */     fp.setAaz001(((Ac20)list_ac20.get(0)).getAaz001());
/* 495 */     fp.setAae008(((Ac72)list_ac72.get(0)).getAae008());
/* 496 */     fp.setAae009(((Ac72)list_ac72.get(0)).getAae009());
/*     */     
/* 498 */     fp.setAae010(((Ac72)list_ac72.get(0)).getAae010());
/* 499 */     fp.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 500 */     FinanacePayAssistantDTO fpa = new FinanacePayAssistantDTO();
/* 501 */     fpa.setAab001("");
/*     */ 
/*     */ 
/*     */     
/* 505 */     String aab031 = null;
/* 506 */     String eab009 = null;
/*     */ 
/*     */     
/* 509 */     List<Aa10> list = sess.createQuery("select b from Ae10 a,Aa10 b where a.aab301=b.aaa102 and b.aaa100='AAB301' and a.aaz001=" + (
/* 510 */         (Ac20)list_ac20.get(0)).getAaz001()).list();
/*     */ 
/*     */     
/* 513 */     if (list.size() > 0) {
/*     */       
/* 515 */       aab031 = ((Aa10)list.get(0)).getAaa103();
/*     */     }
/*     */     else {
/*     */       
/* 519 */       throw new AppException("鏃犳硶鎵惧埌鎵€鍦ㄥ尯鐨勪俊鎭紒");
/*     */     } 
/* 521 */     List<Aa10> list2 = sess.createQuery("select b from Ab01 a,Aa10 b where a.eab009=b.aaa102 and b.aaa100='EAB009' and a.aaz001=" + (
/* 522 */         (Ac20)list_ac20.get(0)).getAaz001()).list();
/* 523 */     if (list2.size() > 0) {
/*     */       
/* 525 */       eab009 = ((Aa10)list2.get(0)).getAaa103();
/*     */     }
/*     */     else {
/*     */       
/* 529 */       throw new AppException("鏃犳硶鎵惧埌鎵€鍦ㄩ晣琛楅亾鐨勪俊鎭紒");
/*     */     } 
/* 531 */     String aad006 = "鍐滄潙鍏昏€佷繚闄╅噾鏀嚭-杞叾浠栭櫓绉嶆敮鍑?" + aab031 + "-" + eab009;
/* 532 */     List<Aa16> list3 = sess.createQuery("from Aa16 a where a.aad006='" + aad006 + "'").list();
/* 533 */     ArrayList<FinancePayItemDTO> fundList = new ArrayList<FinancePayItemDTO>();
/* 534 */     if (list3.size() > 0) {
/*     */       
/* 536 */       FinancePayItemDTO item = new FinancePayItemDTO();
/* 537 */       item.setAaa157(((Aa16)list3.get(0)).getAaa157());
/* 538 */       item.setEad018(((Ac74)list_ac74.get(0)).getAac178());
/* 539 */       fundList.add(item);
/*     */     } 
/*     */     
/* 542 */     StringBuffer sb = new StringBuffer();
/* 543 */     JSONObject jsonin = JSONObject.fromObject(fp);
/* 544 */     sb.append(jsonin.toString());
/* 545 */     sb.append(";");
/* 546 */     JSONArray jsonarr = JSONArray.fromObject(fundList);
/* 547 */     sb.append(jsonarr.toString());
/* 548 */     sb.append(";");
/* 549 */     jsonin = JSONObject.fromObject(fpa);
/* 550 */     sb.append(jsonin.toString());
/*     */     
/* 552 */     String jsonout = (new FinanceInterface()).financeinterface(sb.toString());
/* 553 */     JSONObject jsonobj = JSONObject.fromObject(jsonout);
/* 554 */     if (jsonobj.getInt("ri_ret") != 0) {
/* 555 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 560 */     FinancePayDTO fp1 = new FinancePayDTO();
/* 561 */     fp1.setAac001(((Ac74)list_ac74.get(0)).getAac001());
/* 562 */     fp1.setAaa121("T30018");
/* 563 */     fp1.setAaz002(((Ac74)list_ac74.get(0)).getAaz002());
/* 564 */     fp1.setAae002((new SysCal()).getPyym());
/* 565 */     fp1.setAae145("21");
/* 566 */     fp1.setEad031(((Ac74)list_ac74.get(0)).getAac183());
/* 567 */     fp1.setAaz001(((Ac20)list_ac20.get(0)).getAaz001());
/* 568 */     fp1.setAae008(((Ac72)list_ac72.get(0)).getAae008());
/* 569 */     fp1.setAae009(((Ac72)list_ac72.get(0)).getAae009());
/*     */     
/* 571 */     fp1.setAae010(((Ac72)list_ac72.get(0)).getAae010());
/* 572 */     fp1.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 573 */     FinanacePayAssistantDTO fpa1 = new FinanacePayAssistantDTO();
/* 574 */     fpa1.setAab001("");
/*     */ 
/*     */     
/* 577 */     String aad006_2 = "鍐滄潙鍏昏€佷繚闄╅噾鏀嚭-鎶樼畻浣欓閫€鍥?" + aab031 + "-" + eab009;
/* 578 */     List<Aa16> list_3 = sess.createQuery("from Aa16 a where a.aad006='" + aad006_2 + "'").list();
/* 579 */     ArrayList<FinancePayItemDTO> fundList2 = new ArrayList<FinancePayItemDTO>();
/* 580 */     if (list_3.size() > 0) {
/*     */       
/* 582 */       FinancePayItemDTO item1 = new FinancePayItemDTO();
/* 583 */       item1.setAaa157(((Aa16)list_3.get(0)).getAaa157());
/* 584 */       item1.setEad018(((Ac74)list_ac74.get(0)).getAac183());
/* 585 */       fundList2.add(item1);
/*     */     } 
/*     */     
/* 588 */     StringBuffer sb_1 = new StringBuffer();
/* 589 */     JSONObject jsonin_1 = JSONObject.fromObject(fp1);
/* 590 */     sb_1.append(jsonin_1.toString());
/* 591 */     sb_1.append(";");
/* 592 */     JSONArray jsonarr_1 = JSONArray.fromObject(fundList2);
/* 593 */     sb_1.append(jsonarr_1.toString());
/* 594 */     sb_1.append(";");
/* 595 */     jsonin_1 = JSONObject.fromObject(fpa1);
/* 596 */     sb_1.append(jsonin_1.toString());
/*     */     
/* 598 */     String jsonout_1 = (new FinanceInterface()).financeinterface(sb_1.toString());
/* 599 */     JSONObject jsonobj_1 = JSONObject.fromObject(jsonout_1);
/* 600 */     if (jsonobj_1.getInt("ri_ret") != 0) {
/* 601 */       throw new AppException("璋冪敤璐㈠姟鎺ュ彛澶辫触锛? + jsonobj.getString("rv_msg"));
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<JBAgricQueryDTO> acn1info(Long aac001) throws AppException {
/* 609 */     String sql = "";
/* 610 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 612 */     sql = "select  a.*,b.aab004  from Acn1 a ,ae10 b where  a.aac001= " + aac001 + " and a.aaz001=b.aaz001 order by a.eae046 desc ";
/*     */     
/* 614 */     CommonQueryBS query = new CommonQueryBS();
/* 615 */     query.setConnection(sess.connection());
/* 616 */     query.setQuerySQL(sql);
/* 617 */     Vector<?> vector = query.query();
/* 618 */     Iterator<?> iterator = vector.iterator();
/* 619 */     List<JBAgricQueryDTO> list = new ArrayList<JBAgricQueryDTO>();
/* 620 */     if (iterator.hasNext()) {
/* 621 */       while (iterator.hasNext()) {
/* 622 */         HashMap tmp = (HashMap)iterator.next();
/* 623 */         JBAgricQueryDTO dto = new JBAgricQueryDTO();
/* 624 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 625 */         list.add(dto);
/*     */       } 
/*     */     } else {
/* 628 */       throw new AppException("璇ヤ汉鍛樻病鏈夊啘鏉戝吇鑰佺即璐硅褰曪紒");
/*     */     } 
/*     */     
/* 631 */     sql = "select * from ac02 t where t.aac001 = " + aac001 + " and t.aae140 = 14 and t.aac008 = 1";
/* 632 */     CommonQueryBS query_nctype = new CommonQueryBS();
/* 633 */     query_nctype.setConnection(sess.connection());
/* 634 */     query_nctype.setQuerySQL(sql);
/* 635 */     Vector<?> vector_nctype = query_nctype.query();
/* 636 */     Iterator<?> iterator_nctype = vector_nctype.iterator();
/* 637 */     if (!iterator_nctype.hasNext())
/*     */     {
/*     */       
/* 640 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犲啘鏉戝吇鑰佹垨鍐滄潙鍏昏€佸凡缁堟锛?);
/*     */     }
/*     */     
/* 643 */     sql = "select * from ac02 t where t.aac001 = " + aac001 + " and t.aae140 = 10 and t.aac008 = 1";
/* 644 */     CommonQueryBS query_type = new CommonQueryBS();
/* 645 */     query_type.setConnection(sess.connection());
/* 646 */     query_type.setQuerySQL(sql);
/* 647 */     Vector<?> vector_type = query_type.query();
/* 648 */     Iterator<?> iterator_type = vector_type.iterator();
/* 649 */     if (!iterator_type.hasNext())
/*     */     {
/*     */       
/* 652 */       throw new AppException("璇ヤ汉鍛樻病鏈夊弬鍔犱紒涓氬吇鑰佹垨浼佷笟鍏昏€佸凡缁堟锛?);
/*     */     }
/*     */     
/* 655 */     return list;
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
/*     */   public void saveAc43(Long aac001, Long aaz308, String year, String date_s, Double myCost, String myeaa022, List<Ac20> ac20List) throws NumberFormatException, AppException {
/* 673 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 675 */     Double eaa023 = Double.valueOf(myeaa022);
/*     */     
/* 677 */     Double aic020 = eaa023;
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 682 */     Long aaz157 = ((Ac20)ac20List.get(0)).getAaz157();
/* 683 */     Long aaz159_s = ((Ac20)ac20List.get(0)).getAaz159();
/* 684 */     Long aaz001 = Long.valueOf(13530L);
/* 685 */     String aac013 = ((Ac20)ac20List.get(0)).getAac013();
/* 686 */     String eac066 = ((Ac20)ac20List.get(0)).getEac066();
/* 687 */     Long aaz289 = ((Ac20)ac20List.get(0)).getAaz289();
/* 688 */     String ezd001 = ((Ac20)ac20List.get(0)).getEzd001();
/*     */     
/* 690 */     Ac43 ac43 = new Ac43();
/* 691 */     Ac43DTO dto = new Ac43DTO();
/* 692 */     dto.setAaz223(Long.valueOf(HBUtil.getSequence("SQ_AAZ223")));
/* 693 */     dto.setAae079(DateUtil.compactStringToDate(DateUtil.sysDateToNum().toString()));
/* 694 */     dto.setEaz058(Long.valueOf(0L));
/* 695 */     dto.setEaz035(Long.valueOf(0L));
/* 696 */     dto.setAaa027("330400");
/* 697 */     dto.setAae002(Long.valueOf(date_s));
/* 698 */     dto.setAae003(Long.valueOf(year));
/* 699 */     dto.setAaa115("1");
/* 700 */     dto.setAab033("0");
/* 701 */     dto.setAac001(aac001);
/* 702 */     dto.setAaz001(aaz001);
/* 703 */     dto.setAae140("10");
/* 704 */     dto.setEac002("0");
/* 705 */     dto.setEac003(Long.valueOf(1L));
/*     */     
/* 707 */     dto.setAic020(aic020);
/* 708 */     dto.setAae020(Double.valueOf(0.0D));
/* 709 */     dto.setAae021(Double.valueOf(0.0D));
/* 710 */     dto.setAae022(myCost);
/* 711 */     dto.setAae023(Double.valueOf(aic020.doubleValue() * 0.08D));
/* 712 */     dto.setAae058(myCost);
/*     */     
/* 714 */     dto.setAae024(Double.valueOf(0.0D));
/* 715 */     dto.setAae025(Double.valueOf(0.0D));
/* 716 */     dto.setAae026(Double.valueOf(0.0D));
/* 717 */     dto.setAae027(Double.valueOf(0.0D));
/* 718 */     dto.setAae028(Double.valueOf(0.0D));
/* 719 */     dto.setAae029(Double.valueOf(0.0D));
/*     */     
/* 721 */     dto.setAac013(aac013);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 726 */     if (dto.getAae003().longValue() <= 200812L) {
/* 727 */       aaz289 = Long.valueOf(1007L);
/*     */     }
/* 729 */     if (dto.getAae003().longValue() >= 200901L && dto.getAae003().longValue() <= 200912L) {
/* 730 */       aaz289 = Long.valueOf(1010L);
/*     */     }
/* 732 */     if (dto.getAae003().longValue() >= 201001L) {
/* 733 */       aaz289 = Long.valueOf(1001L);
/*     */     }
/* 735 */     dto.setAaz289(aaz289);
/*     */     
/* 737 */     dto.setAae017("0");
/* 738 */     dto.setEzd001(ezd001);
/* 739 */     dto.setAaz308(aaz308);
/* 740 */     dto.setAae078("1");
/* 741 */     dto.setAaa121("T30018");
/* 742 */     dto.setEaz137("0");
/* 743 */     dto.setAaz157(aaz157);
/* 744 */     dto.setAaz159(aaz159_s);
/* 745 */     dto.setEac066(eac066);
/* 746 */     dto.setAae300("9");
/* 747 */     CopyEventBeanExtends.copy(dto, ac43);
/*     */     
/* 749 */     sess.save(ac43);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\ruralmgmt\bs\OldAgInsToEmpPensionBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

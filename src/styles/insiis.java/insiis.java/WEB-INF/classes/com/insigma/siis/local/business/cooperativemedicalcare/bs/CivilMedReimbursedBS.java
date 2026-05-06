/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.entity.Aa10;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.CivilUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.bs.HK25DTO;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc1;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc2;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc3;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hkc8;
/*     */ import com.insigma.siis.local.business.civilmgmt.inforeg.HKC2DTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn6t;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn7t;
/*     */ import com.insigma.siis.local.module.civilmgmt.inforeg.AlterInfoDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed.CivilMedReimbursedDTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.civilmedreimbursed.MedExpensesDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.text.ParseException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.GregorianCalendar;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilMedReimbursedBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  51 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  55 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Aa10> takeUserAreaList(String userid) throws AppException {
/*  60 */     List<Aa10> list = new ArrayList<Aa10>();
/*  61 */     HBSession session = HBUtil.getHBSession();
/*  62 */     String sql = "select distinct t.aaa100,t.aaa102 from (select * from aa10 where aaa100 In ('AAB301', 'EAB009', 'EAB030') and aae100 = '1') t start with t.aaa102 In (Select areaid From Sysuserarearef Where userid = '" + 
/*     */ 
/*     */       
/*  65 */       userid + "') connect by  t.aaa102 =PRIOR  t.aaa105";
/*  66 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*  67 */     for (Object[] obj : it) {
/*  68 */       if (obj != null) {
/*  69 */         Aa10 aa10 = new Aa10();
/*  70 */         if (obj[0] != null) aa10.setAaa100(obj[0].toString()); 
/*  71 */         if (obj[1] != null) aa10.setAaa102(obj[1].toString()); 
/*  72 */         list.add(aa10);
/*     */       } 
/*     */     } 
/*  75 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Aa10> takeElements(String aaa100, String aaa105) throws AppException {
/*  80 */     List<Aa10> list = new ArrayList<Aa10>();
/*  81 */     HBSession session = HBUtil.getHBSession();
/*  82 */     String sql = "select aaa100,aaa102,aaa103,aaa105,aae100,aaa104 from aa10 where aae100='1' and aaa100='" + aaa100 + "'";
/*  83 */     if (!aaa105.equals(null) && !aaa105.equals("")) {
/*  84 */       sql = String.valueOf(sql) + " and aaa105='" + aaa105 + "'";
/*     */     }
/*  86 */     List<Object[]> it = session.createSQLQuery(sql).list();
/*  87 */     for (Object[] obj : it) {
/*  88 */       if (obj != null) {
/*  89 */         Aa10 aa10 = new Aa10();
/*  90 */         if (obj[0] != null) aa10.setAaa100(obj[0].toString()); 
/*  91 */         if (obj[1] != null) aa10.setAaa102(obj[1].toString()); 
/*  92 */         if (obj[2] != null) aa10.setAaa103(obj[2].toString()); 
/*  93 */         if (obj[3] != null) aa10.setAaa105(obj[3].toString()); 
/*  94 */         if (obj[4] != null) aa10.setAae100(obj[4].toString()); 
/*  95 */         if (obj[5] != null) aa10.setAaa104(obj[5].toString()); 
/*  96 */         list.add(aa10);
/*     */       } 
/*     */     } 
/*  99 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<CivilMedReimbursedDTO> takePerson(String filter) throws AppException {
/* 104 */     List<CivilMedReimbursedDTO> list = new ArrayList<CivilMedReimbursedDTO>();
/* 105 */     HBSession session = HBUtil.getHBSession();
/* 106 */     String sql = "select hkc1.aac001,hkc1.hkc001,ac01.aac003,ac01.aae135,hkc1.hkc009,hkc1.hkc013,hkc1.hkc010, hkc1.hkc014,hkc1.hkc176,hkc1.hkc178,hkc1.hkc177  from Hkc1 ,Ac01  where hkc1.aac001=ac01.aac001";
/*     */ 
/*     */ 
/*     */     
/* 110 */     List<Object[]> it = session.createSQLQuery(sql).list();
/* 111 */     for (Object[] obj : it) {
/* 112 */       if (obj != null) {
/* 113 */         CivilMedReimbursedDTO dto = new CivilMedReimbursedDTO();
/* 114 */         dto.setAac001(new Long(obj[0].toString()));
/* 115 */         dto.setHkc001(new Long(obj[1].toString()));
/* 116 */         dto.setAac003(obj[2].toString());
/* 117 */         list.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 121 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlterInfoDTO checkFamilyInfo(Long hkc001) throws AppException {
/* 132 */     AlterInfoDTO dto = new AlterInfoDTO();
/* 133 */     HBSession sess = HBUtil.getHBSession();
/* 134 */     Hkc1 hkc1 = (Hkc1)sess.createQuery(
/* 135 */         "from Hkc1 where hkc001=" + hkc001 + " and aae100='1'")
/* 136 */       .uniqueResult();
/* 137 */     if (hkc1 == null) {
/* 138 */       throw new AppException("璇ヤ汉鍛樼殑鐢宠淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 140 */     BeanUtil.propertyCopy(hkc1, dto);
/*     */     
/* 142 */     Ac01 ac = (Ac01)sess.createQuery("from Ac01 where aac001=" + hkc1.getAac001()).uniqueResult();
/* 143 */     if (ac == null) {
/* 144 */       throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 146 */     dto.setAac003(ac.getAac003());
/* 147 */     dto.setAac004(ac.getAac004());
/* 148 */     dto.setAae135(ac.getAae135());
/* 149 */     dto.setAac006((String)ac.getAac006());
/*     */ 
/*     */ 
/*     */     
/* 153 */     List<Hkc2> list_hkc2 = sess.createQuery(
/* 154 */         "from Hkc2 where hkc001=" + hkc001).list();
/* 155 */     List<HKC2DTO> list = new ArrayList<HKC2DTO>();
/* 156 */     if (list_hkc2 != null && list_hkc2.size() > 0) {
/* 157 */       for (Hkc2 hkc2 : list_hkc2) {
/* 158 */         HKC2DTO hkc2dto = new HKC2DTO();
/* 159 */         Ac01 ac01 = (Ac01)sess.createQuery(
/* 160 */             "from Ac01 where aac001=" + hkc2.getId().getAac001())
/* 161 */           .uniqueResult();
/* 162 */         if (ac01 == null) {
/* 163 */           throw new AppException("浜哄憳鍩烘湰淇℃伅涓嶅瓨鍦紒");
/*     */         }
/* 165 */         BeanUtil.propertyCopy(hkc2, hkc2dto);
/* 166 */         BeanUtil.propertyCopy(hkc2.getId(), hkc2dto);
/* 167 */         hkc2dto.setAac003(ac01.getAac003());
/* 168 */         hkc2dto.setAae135(ac01.getAae135());
/* 169 */         hkc2dto.setAac004(ac01.getAac004());
/*     */         
/* 171 */         hkc2dto.setAac006((String)ac01.getAac006());
/* 172 */         hkc2dto.setAge(Long.valueOf(Long.parseLong((String)hkc2.getHkc024())));
/* 173 */         list.add(hkc2dto);
/*     */       } 
/*     */     }
/* 176 */     dto.setHkc2Data(list);
/*     */ 
/*     */     
/* 179 */     Hkc3 hkc3 = (Hkc3)sess.createQuery(
/* 180 */         "from Hkc3 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 181 */     if (hkc3 == null) {
/* 182 */       throw new AppException("瀹跺涵闄勫姞鏀跺叆淇℃伅涓嶅瓨鍦紒");
/*     */     }
/* 184 */     BeanUtil.propertyCopy(hkc3, dto);
/*     */ 
/*     */     
/* 187 */     Hkc8 hkc8 = (Hkc8)sess.createQuery("from Hkc8 where hkc001=" + hkc1.getHkc001()).uniqueResult();
/* 188 */     if (hkc8 != null) {
/* 189 */       BeanUtil.propertyCopy(hkc8, dto);
/*     */     }
/*     */     
/* 192 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public CivilMedReimbursedDTO takeMedExpenses(CivilMedReimbursedDTO dto) throws AppException {
/* 197 */     CivilMedReimbursedDTO redto = new CivilMedReimbursedDTO();
/* 198 */     HBSession sess = HBUtil.getHBSession();
/* 199 */     CommonQueryBS query = new CommonQueryBS();
/* 200 */     query.setConnection(sess.connection());
/* 201 */     if (dto.getBxyxqBZ().equals("0")) {
/* 202 */       String sqla = "select max(aae030),max(aae031) from acn6 where aac001 =" + dto.getAac001();
/* 203 */       SQLQuery sQLQuery = sess.createSQLQuery(sqla);
/* 204 */       Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 205 */       if (ite.hasNext()) {
/* 206 */         Object[] obj = ite.next();
/* 207 */         if (obj[0] != null && !obj[0].equals("")) {
/* 208 */           dto.setAke010S(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 209 */           dto.setAke010E(Long.valueOf(Long.parseLong(obj[1].toString())));
/* 210 */           dto.setAae030(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 211 */           dto.setAae031(Long.valueOf(Long.parseLong(obj[1].toString())));
/* 212 */           redto.setAke010S(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 213 */           redto.setAke010E(Long.valueOf(Long.parseLong(obj[1].toString())));
/* 214 */           redto.setAae030(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 215 */           redto.setAae031(Long.valueOf(Long.parseLong(obj[1].toString())));
/* 216 */           redto.setBxyxqBZ("1");
/*     */         } 
/*     */       } 
/*     */     } else {
/* 220 */       redto.setAke010S(dto.getAke010S());
/* 221 */       redto.setAke010E(dto.getAke010E());
/* 222 */       String sqla = "select max(aae030),max(aae031) from acn6 where aac001 =" + dto.getAac001();
/* 223 */       SQLQuery sQLQuery = sess.createSQLQuery(sqla);
/* 224 */       Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 225 */       if (ite.hasNext()) {
/* 226 */         Object[] obj = ite.next();
/* 227 */         if (obj[0] != null && !obj[0].equals("")) {
/* 228 */           redto.setAae030(Long.valueOf(Long.parseLong(obj[0].toString())));
/* 229 */           redto.setAae031(Long.valueOf(Long.parseLong(obj[1].toString())));
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 234 */     String sqlS = "select aac001,aaz001,aac003,eac001,aae135,aab004,aae044,ekb065,aaz308,aaz216,aae283,aaz217,akc194,expcla from (";
/*     */ 
/*     */     
/* 237 */     String sql0 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'0' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 =" + 
/*     */       
/* 239 */       dto.getAac001() + " and t.ake010>=" + 
/* 240 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/* 241 */       "and not exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*     */     
/* 243 */     String sql1 = "select q.aac001,t.aaz001,q.aac003,q.eac001,q.aae135,r.aab004, s.aae044, t.ekb065, t.aaz308,t.aaz216,t.aae283,t.aaz217,t.akc194,'1' expcla,t.ake010,t.aka077 from kc25 t, kb01 s, ae10 r,ac01 q where t.aac001 = q.aac001 and t.aaz107 = s.aaz107 and t.aaz001 = r.aaz001 and t.aac001 =" + 
/*     */       
/* 245 */       dto.getAac001() + " and t.ake010>=" + 
/* 246 */       dto.getAke010S() + " and t.ake010<=" + dto.getAke010E() + " and t.aka077='0' " + 
/* 247 */       "and exists (select 1 from acn7 where aaz308_kc25=t.aaz308)";
/*     */     
/* 249 */     String sqlE = ") where ake010>=" + dto.getAke010S() + " and ake010<=" + dto.getAke010E() + " and aka077='0' " + 
/* 250 */       "order by akc194 desc";
/*     */     
/* 252 */     String sql = String.valueOf(sqlS) + sql0 + " union all " + sql1 + sqlE;
/* 253 */     query.setQuerySQL(sql);
/* 254 */     Vector<?> vector = query.query();
/* 255 */     Iterator<?> iterator = vector.iterator();
/* 256 */     List<MedExpensesDTO> expData = new ArrayList<MedExpensesDTO>();
/* 257 */     if (iterator != null)
/*     */     {
/* 259 */       while (iterator.hasNext()) {
/*     */         
/* 261 */         HashMap tmp = (HashMap)iterator.next();
/* 262 */         Long aac001 = Long.valueOf(Long.parseLong(tmp.get("aac001").toString()));
/* 263 */         Long aaz001 = Long.valueOf(Long.parseLong(tmp.get("aaz001").toString()));
/* 264 */         String aac003 = tmp.get("aac003").toString();
/* 265 */         String eac001 = tmp.get("eac001").toString();
/* 266 */         String aae135 = tmp.get("aae135").toString();
/* 267 */         String aab004 = tmp.get("aab004").toString();
/* 268 */         String aae044 = tmp.get("aae044").toString();
/* 269 */         Double ekb065 = Double.valueOf(Double.parseDouble(tmp.get("ekb065").toString()));
/* 270 */         Long aaz308 = Long.valueOf(Long.parseLong(tmp.get("aaz308").toString()));
/* 271 */         Long aaz216 = Long.valueOf(Long.parseLong(tmp.get("aaz216").toString()));
/* 272 */         Long aae283 = Long.valueOf(Long.parseLong(tmp.get("aae283").toString()));
/* 273 */         Long aaz217 = Long.valueOf(Long.parseLong(tmp.get("aaz217").toString()));
/* 274 */         String expcla = tmp.get("expcla").toString();
/* 275 */         String akc194 = tmp.get("akc194").toString();
/* 276 */         MedExpensesDTO expdto = new MedExpensesDTO();
/* 277 */         expdto.setAac001(aac001);
/* 278 */         expdto.setAaz001(aaz001);
/* 279 */         expdto.setAac003(aac003);
/* 280 */         expdto.setEac001(eac001);
/* 281 */         expdto.setAae135(aae135);
/* 282 */         expdto.setAab004(aab004);
/* 283 */         expdto.setAae044(aae044);
/* 284 */         expdto.setEkb065(ekb065);
/* 285 */         expdto.setAaz308(aaz308);
/* 286 */         expdto.setAaz216(aaz216);
/* 287 */         expdto.setAae283(aae283);
/* 288 */         expdto.setAaz217(aaz217);
/* 289 */         expdto.setExpcla(expcla);
/* 290 */         expdto.setAkc194(akc194);
/* 291 */         expData.add(expdto);
/*     */       } 
/*     */     }
/* 294 */     redto.setExpData(expData);
/*     */     
/* 296 */     CommonQueryBS queryHkc001 = new CommonQueryBS();
/* 297 */     queryHkc001.setConnection(sess.connection());
/* 298 */     String sqlHkc001 = "select * from hkc1 t where t.aae100=1 and t.hkc001 in (select hkc001 from hkc2 a where a.aac001 = " + dto.getAac001() + " and (a.hkc305 is null or a.hkc305=1))";
/* 299 */     queryHkc001.setQuerySQL(sqlHkc001);
/* 300 */     Vector<?> vectorHkc001 = queryHkc001.query();
/* 301 */     Iterator<?> iteratorH = vectorHkc001.iterator();
/* 302 */     if (iteratorH != null)
/*     */     {
/* 304 */       while (iteratorH.hasNext()) {
/*     */         
/* 306 */         HashMap tmp = (HashMap)iteratorH.next();
/* 307 */         Long hkc001 = Long.valueOf(Long.parseLong(tmp.get("hkc001").toString()));
/* 308 */         String hkc009 = null;
/* 309 */         if (tmp.get("hkc009") != null) {
/* 310 */           hkc009 = tmp.get("hkc009").toString();
/*     */         }
/* 312 */         String hkc010 = null;
/* 313 */         if (tmp.get("hkc010") != null) {
/* 314 */           hkc010 = tmp.get("hkc010").toString();
/*     */         }
/* 316 */         String hkc013 = null;
/* 317 */         if (tmp.get("hkc013") != null) {
/* 318 */           hkc013 = tmp.get("hkc013").toString();
/*     */         }
/* 320 */         Double hkc014 = null;
/* 321 */         if (tmp.get("hkc014") != null) {
/* 322 */           hkc014 = Double.valueOf(Double.parseDouble(tmp.get("hkc014").toString()));
/*     */         }
/* 324 */         redto.setHkc001(hkc001);
/* 325 */         redto.setHkc009(hkc009);
/* 326 */         redto.setHkc010(hkc010);
/* 327 */         redto.setHkc013(hkc013);
/* 328 */         redto.setHkc014(hkc014);
/*     */       } 
/*     */     }
/* 331 */     return redto;
/*     */   }
/*     */   
/*     */   public Object save(CivilMedReimbursedDTO dto) throws AppException {
/* 335 */     HBSession sess = HBUtil.getHBSession();
/* 336 */     Long aae002 = (new SysCal()).getOpym();
/* 337 */     Long aae030 = Long.valueOf(99999999L);
/* 338 */     Long aae031 = Long.valueOf(0L);
/* 339 */     Long aaz308_hk25 = BusinessLogBS.initializeBusEvent(this.aaz002, "HK25");
/*     */ 
/*     */     
/* 342 */     Long begin = Long.valueOf(aae002.longValue() / 100L * 100L + 1L);
/* 343 */     Long end = Long.valueOf(aae002.longValue() / 100L * 100L + 12L);
/*     */     
/* 345 */     JSONArray jList = JSONArray.fromObject(dto.getGridexpData());
/* 346 */     for (int i = 0; i < jList.size(); i++) {
/* 347 */       JSONObject jObj = jList.getJSONObject(i);
/* 348 */       String expcla = jObj.getString("expcla");
/* 349 */       if (expcla != "1" && !expcla.equals("1")) {
/* 350 */         Acn7t acn7t = new Acn7t();
/* 351 */         String aae100 = "0";
/* 352 */         boolean checked = jObj.getBoolean("check");
/* 353 */         Long aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "ACN7T");
/*     */         
/* 355 */         Long aac001 = Long.valueOf(jObj.getLong("aac001"));
/* 356 */         Long aaz001 = null;
/* 357 */         if (jObj.containsKey("aaz001")) {
/* 358 */           aaz001 = Long.valueOf(jObj.getLong("aaz001"));
/*     */         }
/* 360 */         Long hkc001 = null;
/* 361 */         if (jObj.containsKey("hkc001")) {
/* 362 */           hkc001 = Long.valueOf(jObj.getLong("hkc001"));
/*     */         }
/* 364 */         Double ekb065 = Double.valueOf(jObj.getDouble("ekb065"));
/* 365 */         Long aaz308_kc25 = Long.valueOf(jObj.getLong("aaz308"));
/* 366 */         String akc194 = jObj.getString("akc194");
/* 367 */         Long aae030t = Long.valueOf(Long.parseLong(String.valueOf(akc194.substring(0, 4)) + akc194.substring(5, 7) + akc194.substring(8, 10)));
/* 368 */         if (aae030t.longValue() < aae030.longValue()) {
/* 369 */           aae030 = aae030t;
/*     */         }
/* 371 */         if (checked) {
/* 372 */           aae100 = "1";
/*     */         }
/* 374 */         acn7t.setAaz308(aaz308);
/* 375 */         acn7t.setAac001(aac001);
/* 376 */         acn7t.setAaz001(aaz001);
/* 377 */         acn7t.setHkc001(hkc001);
/* 378 */         acn7t.setEkb065(ekb065);
/* 379 */         acn7t.setAaz308_kc25(aaz308_kc25);
/* 380 */         acn7t.setAaz308_hk25(aaz308_hk25);
/* 381 */         acn7t.setAae100(aae100);
/* 382 */         sess.save(acn7t);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*     */     try {
/* 388 */       SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 389 */       Date date = sdf.parse(aae030.toString());
/* 390 */       GregorianCalendar gc = new GregorianCalendar();
/* 391 */       gc.setTime(date);
/* 392 */       gc.add(1, 1);
/* 393 */       gc.add(5, -1);
/* 394 */       Date dateadd = gc.getTime();
/* 395 */       aae031 = Long.valueOf(Long.parseLong((new SimpleDateFormat("yyyyMMdd")).format(dateadd)));
/*     */     }
/* 397 */     catch (ParseException e) {
/*     */       
/* 399 */       throw new AppException("鏃堕棿鏍煎紡涓嶆纭紒<" + e.getMessage() + ">");
/*     */     } 
/*     */     
/* 402 */     Acn6t acn6t = new Acn6t();
/* 403 */     acn6t.setAaz308(aaz308_hk25);
/* 404 */     acn6t.setAac001(dto.getAac001());
/*     */     
/* 406 */     acn6t.setHkc001(dto.getHkc001());
/* 407 */     acn6t.setAae030(aae030);
/* 408 */     acn6t.setAae031(aae031);
/* 409 */     acn6t.setHkc050("0");
/* 410 */     sess.save(acn6t);
/*     */     
/* 412 */     HK25DTO dto1 = new HK25DTO();
/* 413 */     dto1.setHkc001(dto.getHkc001());
/* 414 */     dto1.setAac001(dto.getAac001());
/* 415 */     dto1.setHkc310("8");
/* 416 */     dto1.setHkc311(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC311"))));
/* 417 */     dto1.setHkc037((new CivilUtil()).takeUserArea());
/* 418 */     dto1.setHkc312("1");
/* 419 */     dto1.setHkc313("0");
/* 420 */     dto1.setHkc314("1");
/* 421 */     dto1.setHkc315("鏌ョ湅:queryinfo|娴佺▼:loginfo");
/* 422 */     dto1.setHkc316("1");
/* 423 */     dto1.setAaz308(aaz308_hk25);
/*     */ 
/*     */ 
/*     */     
/* 427 */     (new CivilUtil()).saveHK25(dto1);
/*     */     
/* 429 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\CivilMedReimbursedBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

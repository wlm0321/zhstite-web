/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Aa01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc25;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kc29;
/*     */ import com.insigma.siis.local.business.medicalmgmt.task.tasktable.TaskTableBS;
/*     */ import com.insigma.siis.local.util.ComParameter;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ public class ReimburseVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<ExpenseMasterDTO> queryExpMaster(QueryExpMasterDTO qemDTO) throws AppException {
/*  51 */     String sql = new String();
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     List<ExpenseMasterDTO> dtolst = new ArrayList<ExpenseMasterDTO>();
/*  54 */     if (qemDTO.getFlag().equals("25")) {
/*     */ 
/*     */       
/*  57 */       if (!qemDTO.getEac001().equals("")) {
/*  58 */         sql = String.valueOf(sql) + " and c.eac001='" + qemDTO.getEac001().toString() + "'";
/*     */       }
/*  60 */       if (!qemDTO.getAka130().equals("")) {
/*  61 */         sql = String.valueOf(sql) + " and a.aka130='" + qemDTO.getAka130().toString() + "'";
/*     */       } else {
/*  63 */         sql = String.valueOf(sql) + " and a.aka130 <> '53'";
/*     */       } 
/*  65 */       if (!qemDTO.getAac003().equals("")) {
/*  66 */         sql = String.valueOf(sql) + " and c.aac003='" + qemDTO.getAac003().toString() + "'";
/*     */       }
/*  68 */       if (!qemDTO.getAae135().equals("")) {
/*  69 */         sql = String.valueOf(sql) + " and c.aae135='" + qemDTO.getAae135().toString() + "'";
/*     */       }
/*  71 */       if (!qemDTO.getAke010_str().equals("")) {
/*  72 */         sql = String.valueOf(sql) + " and a.ake010>=" + DateUtil.strDateToNum(qemDTO.getAke010_str()).toString();
/*     */       }
/*  74 */       if (!qemDTO.getAke010_end().equals("")) {
/*  75 */         sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(qemDTO.getAke010_end()).toString();
/*     */       }
/*  77 */       if (!qemDTO.getEaz004_str().equals("")) {
/*  78 */         sql = String.valueOf(sql) + " and to_number(to_char(b.eaz004,'yyyymmdd'))>=" + DateUtil.strDateToNum(qemDTO.getEaz004_str()).toString();
/*     */       }
/*  80 */       if (!qemDTO.getEaz004_end().equals("")) {
/*  81 */         sql = String.valueOf(sql) + " and to_number(to_char(b.eaz004,'yyyymmdd'))<=" + DateUtil.strDateToNum(qemDTO.getEaz004_end()).toString();
/*     */       }
/*  83 */       if (qemDTO.getAac001() != null) {
/*  84 */         sql = String.valueOf(sql) + " and a.aac001=" + qemDTO.getAac001().toString();
/*     */       }
/*  86 */       if (!qemDTO.getAae011id().equals("")) {
/*  87 */         sql = String.valueOf(sql) + " and b.aae011='" + qemDTO.getAae011id().toString() + "'";
/*     */       }
/*  89 */       if (!qemDTO.getEaz003id().equals("")) {
/*  90 */         sql = String.valueOf(sql) + " and b.eaz003='" + qemDTO.getEaz003id().toString() + "'";
/*     */       }
/*  92 */       if (!qemDTO.getEaz002().equals("0")) {
/*  93 */         sql = String.valueOf(sql) + " and b.eaz003 is not null ";
/*     */       }
/*  95 */       if (!qemDTO.getEaz002().equals("3"))
/*     */       {
/*     */         
/*  98 */         if (qemDTO.getEaz002().equals("2")) {
/*  99 */           sql = String.valueOf(sql) + " and a.aka077='2' ";
/*     */         } else {
/* 101 */           sql = String.valueOf(sql) + " and a.aka077='0' ";
/*     */         }  } 
/* 103 */       if (qemDTO.getFlag().equals("0")) {
/* 104 */         sql = String.valueOf(sql) + " and  (a.eae020 in('20','24') or (a.aae031>=20110101 and a.eae020='29' )) ";
/*     */       }
/* 106 */       if (qemDTO.getFlag().equals("1")) {
/* 107 */         sql = String.valueOf(sql) + " and  (a.eae020='29' and a.aae031<=20101231 )";
/*     */       }
/* 109 */       if (qemDTO.getFlag().equals("2")) {
/* 110 */         sql = String.valueOf(sql) + " and a.eae020='27' ";
/*     */       }
/* 112 */       if (qemDTO.getFlag().equals("25")) {
/* 113 */         sql = String.valueOf(sql) + " and a.eae020='25' ";
/*     */       }
/* 115 */       if (!qemDTO.getEaz003().equals("") && qemDTO.getEaz003() != null) {
/* 116 */         sql = String.valueOf(sql) + " and b.eaz003='" + qemDTO.getEaz003().toString() + "'";
/*     */       }
/* 118 */       if (!qemDTO.getEaz004_str().equals("") && qemDTO.getEaz004_str() != null) {
/* 119 */         sql = String.valueOf(sql) + " and to_char(b.eaz004,'yyyymmdd')>=" + DateUtil.strDateToNum(qemDTO.getEaz004_str()).toString();
/*     */       }
/* 121 */       if (!qemDTO.getEaz004_end().equals("") && qemDTO.getEaz004_end() != null) {
/* 122 */         sql = String.valueOf(sql) + " and to_char(b.eaz004,'yyyymmdd')<=" + DateUtil.strDateToNum(qemDTO.getEaz004_end()).toString();
/*     */       }
/* 124 */       sql = " from Kc25 a,Kc29 b, Ac01 c ,Operationaudit o,SbdsUserlog s,Ae02 d,Ae10 e,Kc54 i  where a.aac001=c.aac001 and a.aaz001=e.aaz001 and o.opseno=s.opseno and o.seno=d.aaz002 and o.seno=a.aaz002 and a.aaz217=b.aaz217 " + 
/*     */         
/* 126 */         sql + " and a.aka030='1' and b.eaz002='" + qemDTO.getEaz002() + "'";
/*     */       
/* 128 */       sql = String.valueOf(sql) + " and b.eke100 = i.eke100(+) ";
/* 129 */       List<?> queryList = sess.createQuery(sql).list();
/*     */       
/* 131 */       if (queryList.isEmpty()) {
/* 132 */         throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */       }
/*     */       
/* 135 */       for (int i = 0; i < queryList.size(); i++) {
/* 136 */         ExpenseMasterDTO emDTO = new ExpenseMasterDTO();
/* 137 */         if (((Object[])queryList.get(i))[7] != null) {
/* 138 */           CopyIgnoreProperty.copy(((Object[])queryList.get(i))[7], emDTO);
/*     */         }
/* 140 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[6], emDTO);
/* 141 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], emDTO);
/* 142 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], emDTO);
/* 143 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], emDTO);
/* 144 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], emDTO);
/* 145 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], emDTO);
/* 146 */         dtolst.add(emDTO);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/*     */     else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 171 */       if (!qemDTO.getEac001().equals("")) {
/* 172 */         sql = String.valueOf(sql) + " and c.eac001='" + qemDTO.getEac001().toString() + "'";
/*     */       }
/* 174 */       if (!qemDTO.getAka130().equals("")) {
/* 175 */         sql = String.valueOf(sql) + " and a.aka130='" + qemDTO.getAka130().toString() + "'";
/*     */       }
/* 177 */       if (!qemDTO.getAac003().equals("")) {
/* 178 */         sql = String.valueOf(sql) + " and c.aac003='" + qemDTO.getAac003().toString() + "'";
/*     */       }
/* 180 */       if (!qemDTO.getAae135().equals("")) {
/* 181 */         sql = String.valueOf(sql) + " and c.aae135='" + qemDTO.getAae135().toString() + "'";
/*     */       }
/* 183 */       if (!qemDTO.getAke010_str().equals("")) {
/* 184 */         sql = String.valueOf(sql) + " and a.ake010>=" + DateUtil.strDateToNum(qemDTO.getAke010_str()).toString();
/*     */       }
/* 186 */       if (!qemDTO.getAke010_end().equals("")) {
/* 187 */         sql = String.valueOf(sql) + " and a.ake010<=" + DateUtil.strDateToNum(qemDTO.getAke010_end()).toString();
/*     */       }
/* 189 */       if (!qemDTO.getEaz004_str().equals("")) {
/* 190 */         sql = String.valueOf(sql) + " and to_number(to_char(b.eaz004,'yyyymmdd'))>=" + DateUtil.strDateToNum(qemDTO.getEaz004_str()).toString();
/*     */       }
/* 192 */       if (!qemDTO.getEaz004_end().equals("")) {
/* 193 */         sql = String.valueOf(sql) + " and to_number(to_char(b.eaz004,'yyyymmdd'))<=" + DateUtil.strDateToNum(qemDTO.getEaz004_end()).toString();
/*     */       }
/* 195 */       if (qemDTO.getAac001() != null) {
/* 196 */         sql = String.valueOf(sql) + " and a.aac001=" + qemDTO.getAac001().toString();
/*     */       }
/* 198 */       if (!qemDTO.getAae011id().equals("")) {
/* 199 */         sql = String.valueOf(sql) + " and b.aae011='" + qemDTO.getAae011id().toString() + "'";
/*     */       }
/* 201 */       if (!qemDTO.getEaz003id().equals("")) {
/* 202 */         sql = String.valueOf(sql) + " and b.eaz003='" + qemDTO.getEaz003id().toString() + "'";
/*     */       }
/* 204 */       if (!qemDTO.getEaz002().equals("0")) {
/* 205 */         sql = String.valueOf(sql) + " and b.eaz003 is not null ";
/*     */       }
/* 207 */       if (!qemDTO.getEaz002().equals("3"))
/*     */       {
/*     */         
/* 210 */         if (qemDTO.getEaz002().equals("2")) {
/* 211 */           sql = String.valueOf(sql) + " and a.aka077='2' ";
/*     */         } else {
/* 213 */           sql = String.valueOf(sql) + " and a.aka077='0' ";
/*     */         }  } 
/* 215 */       if (qemDTO.getFlag().equals("0")) {
/* 216 */         sql = String.valueOf(sql) + " and  (a.eae020 in('20','24') or (a.aae031>=20110101 and a.eae020='29' )) ";
/*     */       }
/* 218 */       if (qemDTO.getFlag().equals("1")) {
/* 219 */         sql = String.valueOf(sql) + " and  (a.eae020='29' and a.aae031<=20101231 )";
/*     */       }
/* 221 */       if (qemDTO.getFlag().equals("2")) {
/* 222 */         sql = String.valueOf(sql) + " and a.eae020='27' ";
/*     */       }
/* 224 */       if (qemDTO.getFlag().equals("25")) {
/* 225 */         sql = String.valueOf(sql) + " and a.eae020='25' ";
/*     */       }
/* 227 */       if (!qemDTO.getEaz003().equals("") && qemDTO.getEaz003() != null) {
/* 228 */         sql = String.valueOf(sql) + " and b.eaz003='" + qemDTO.getEaz003().toString() + "'";
/*     */       }
/* 230 */       if (!qemDTO.getEaz004_str().equals("") && qemDTO.getEaz004_str() != null) {
/* 231 */         sql = String.valueOf(sql) + " and to_char(b.eaz004,'yyyymmdd')>=" + DateUtil.strDateToNum(qemDTO.getEaz004_str()).toString();
/*     */       }
/* 233 */       if (!qemDTO.getEaz004_end().equals("") && qemDTO.getEaz004_end() != null) {
/* 234 */         sql = String.valueOf(sql) + " and to_char(b.eaz004,'yyyymmdd')<=" + DateUtil.strDateToNum(qemDTO.getEaz004_end()).toString();
/*     */       }
/* 236 */       sql = " from Kc25 a,Kc29 b, Ac01 c ,Operationaudit o,SbdsUserlog s,Ae02 d,Ae10 e,Kc54 i  where a.aac001=c.aac001 and a.aaz001=e.aaz001 and o.opseno=s.opseno and o.seno=d.aaz002 and o.seno=a.aaz002 and a.aaz217=b.aaz217 " + 
/*     */         
/* 238 */         sql + " and a.aka030='1' and b.eaz002='" + qemDTO.getEaz002() + "'";
/*     */       
/* 240 */       sql = String.valueOf(sql) + "  and b.eke100 = i.eke100(+)  ";
/* 241 */       List<?> queryList = sess.createQuery(sql).list();
/*     */       
/* 243 */       if (queryList.isEmpty()) {
/* 244 */         throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */       }
/*     */       
/* 247 */       for (int i = 0; i < queryList.size(); i++) {
/* 248 */         ExpenseMasterDTO emDTO = new ExpenseMasterDTO();
/* 249 */         if (((Object[])queryList.get(i))[7] != null) {
/* 250 */           CopyIgnoreProperty.copy(((Object[])queryList.get(i))[7], emDTO);
/*     */         }
/* 252 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[6], emDTO);
/* 253 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[0], emDTO);
/* 254 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[1], emDTO);
/* 255 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[2], emDTO);
/* 256 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[3], emDTO);
/* 257 */         CopyIgnoreProperty.copy(((Object[])queryList.get(i))[4], emDTO);
/* 258 */         dtolst.add(emDTO);
/*     */       } 
/*     */     } 
/* 261 */     return dtolst;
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
/*     */   public Object save(QueryExpMasterDTO qemDTO) throws Exception {
/* 308 */     JSONArray jList = JSONArray.fromObject(qemDTO.getGrid1Data());
/* 309 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 310 */     for (int i = 0; i < jList.size(); i++) {
/* 311 */       JSONObject jObj = jList.getJSONObject(i);
/* 312 */       boolean checked = jObj.getBoolean("check");
/* 313 */       HBSession sess = HBUtil.getHBSession();
/* 314 */       if (checked) {
/* 315 */         List<Kc29> kc29List = sess.createQuery(
/* 316 */             "from Kc29 where aaz217=:aaz217 ").setLong("aaz217", 
/* 317 */             jObj.getLong("aaz217")).list();
/*     */         
/* 319 */         for (int j = 0; j < kc29List.size(); j++) {
/* 320 */           Kc29 kc29 = kc29List.get(j);
/* 321 */           if (aae011.equals(kc29.getAae011())) {
/* 322 */             throw new AppException("缁忓姙浜轰笌鎶ラ攢鍒濆缁忓姙浜轰笉鑳戒负鍚屼竴浜猴紝璇锋牳瀵圭粡鍔炰汉");
/*     */           }
/* 324 */           if (aae011.equals(kc29.getEaz003())) {
/* 325 */             throw new AppException("缁忓姙浜轰笌鎶ラ攢瀹℃牳缁忓姙浜轰笉鑳戒负鍚屼竴浜猴紝璇锋牳瀵圭粡鍔炰汉");
/*     */           }
/* 327 */           if (aae011.equals(kc29.getAae014())) {
/* 328 */             throw new AppException("缁忓姙浜轰笌鎶ラ攢澶嶅缁忓姙浜轰笉鑳戒负鍚屼竴浜猴紝璇锋牳瀵圭粡鍔炰汉");
/*     */           }
/*     */         } 
/*     */         
/* 332 */         if (qemDTO.getBiaoji().toString().equals("1")) {
/* 333 */           String flag = "0";
/* 334 */           String aaa001 = null;
/* 335 */           Aa01 aa01 = null;
/* 336 */           Double elc007 = Double.valueOf(0.0D);
/* 337 */           List<Kc25> kc25List = sess.createQuery(
/* 338 */               "from Kc25 where aaz216=:aaz216 ").setLong("aaz216", 
/* 339 */               jObj.getLong("aaz216")).list(); int k;
/* 340 */           for (k = 0; k < kc25List.size(); k++) {
/* 341 */             Kc25 kc25 = kc25List.get(k);
/* 342 */             elc007 = Double.valueOf(elc007.doubleValue() + kc25.getElc007().doubleValue());
/*     */           } 
/* 344 */           if (qemDTO.getFlag().equals("25")) {
/* 345 */             aaa001 = "MEDICAL_VERIFY_QUOTA_JB";
/* 346 */             aa01 = ComParameter.getAa01(aaa001);
/* 347 */             String quote = aa01.getAaa005();
/* 348 */             long quote1 = (new Long(quote)).longValue();
/* 349 */             if (elc007.doubleValue() >= quote1) {
/* 350 */               flag = "1";
/*     */             }
/*     */           } else {
/*     */             
/* 354 */             aaa001 = "MEDICAL_VERIFY_QUOTA";
/* 355 */             aa01 = ComParameter.getAa01("MEDICAL_REVERIFY_FLAG");
/* 356 */             String reverifyflag = aa01.getAaa005();
/* 357 */             long reverifyflag1 = (new Long(reverifyflag)).longValue();
/* 358 */             if (reverifyflag1 == 0L) {
/* 359 */               flag = "0";
/*     */             } else {
/* 361 */               flag = "0";
/* 362 */               aa01 = ComParameter.getAa01(aaa001);
/* 363 */               String quote = aa01.getAaa005();
/* 364 */               long quote1 = (new Long(quote)).longValue();
/* 365 */               if (elc007.doubleValue() >= quote1) {
/* 366 */                 flag = "1";
/*     */               }
/*     */             } 
/*     */           } 
/*     */           
/* 371 */           if (flag.equals("1")) {
/* 372 */             for (k = 0; k < kc29List.size(); k++) {
/* 373 */               Kc29 kc29 = kc29List.get(k);
/*     */               
/* 375 */               if ("51".equals(kc29.getAae145())) {
/* 376 */                 String hql = " from Kc54 where aae145='51' and aae100='1' and aac001=" + kc29.getAac001();
/* 377 */                 if (kc29.getEke100() != null && kc29.getEke100().longValue() > 0L) {
/* 378 */                   hql = String.valueOf(hql) + " and eke100=" + kc29.getEke100();
/*     */                 }
/* 380 */                 List<Kc54> kc54list = sess.createQuery(hql).list();
/* 381 */                 if (kc54list.size() <= 0) {
/* 382 */                   throw new AppException("涓嶅瓨鍦ㄦ湁鏁堢殑閾惰璐﹀彿鐩稿叧淇℃伅,涓嶈兘瀹℃牳閫氳繃");
/*     */                 }
/*     */               } 
/* 385 */               kc29.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 386 */               kc29.setEaz004(HBUtil.getSysdate());
/* 387 */               kc29.setEaz002("1");
/* 388 */               kc29.setAae016("0");
/* 389 */               kc29.setAae020("0");
/* 390 */               sess.update(kc29);
/*     */             }
/*     */           
/*     */           } else {
/*     */             
/* 395 */             Integer cwid = null;
/* 396 */             Connection conn = HBUtil.getHBSession().connection();
/*     */             
/*     */             try {
/* 399 */               CallableStatement proc = conn.prepareCall("{ call SIM_MEDICARE.P_Confirm(?,?,?,?,?) }");
/*     */               
/* 401 */               proc.setLong(1, jObj.getLong("aaz216"));
/* 402 */               proc.setLong(2, jObj.getLong("aae283"));
/* 403 */               proc.registerOutParameter(3, 4);
/* 404 */               proc.registerOutParameter(4, 4);
/* 405 */               proc.registerOutParameter(5, 12);
/* 406 */               proc.execute();
/* 407 */               cwid = Integer.valueOf(proc.getInt(3));
/* 408 */               Integer retcode = Integer.valueOf(proc.getInt(4));
/* 409 */               if (retcode.intValue() < 0) {
/* 410 */                 throw new AppException(proc.getString(5));
/*     */               }
/* 412 */             } catch (SQLException e) {
/* 413 */               throw new AppException(e.toString());
/*     */             }  int m;
/* 415 */             for (m = 0; m < kc29List.size(); m++) {
/* 416 */               Kc29 kc29 = kc29List.get(m);
/* 417 */               kc29.setEad001(new Long(cwid.intValue()));
/* 418 */               kc29.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 419 */               kc29.setEaz004(HBUtil.getSysdate());
/* 420 */               kc29.setEaz002("1");
/* 421 */               kc29.setAae016("1");
/* 422 */               kc29.setAae020("1");
/* 423 */               sess.update(kc29);
/*     */             } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 439 */             for (m = 0; m < kc29List.size(); m++) {
/* 440 */               Kc29 kc29 = kc29List.get(m);
/* 441 */               Query kc25query = sess.createQuery("from Kc25 where aaz217=:aaz217");
/* 442 */               kc25query.setLong("aaz217", kc29.getAaz217().longValue());
/* 443 */               Kc25 kc25 = kc25query.list().get(0);
/* 444 */               if (kc25.getAaz219() != null && !kc25.getAaz219().equals("") && !kc25.getAaz219().equals("null")) {
/* 445 */                 (new TaskTableBS()).SaveZf_7204Zhu(Long.valueOf(Long.parseLong(kc25.getAaz219())), kc25.getAaz216(), kc29.getAkc190());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */             }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */           }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/*     */         }
/*     */         else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 645 */           Connection conn = HBUtil.getHBSession().connection();
/*     */           
/*     */           try {
/* 648 */             CallableStatement proc = conn
/* 649 */               .prepareCall("{ call SIM_MEDICARE.P_ReimburseReturn(?,?,?,?,?) }");
/*     */             
/* 651 */             proc.setDouble(1, jObj.getDouble("aaz216"));
/* 652 */             proc.setInt(2, jObj.getInt("aae283"));
/* 653 */             proc.setString(3, 
/* 654 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 655 */             proc.registerOutParameter(4, 4);
/* 656 */             proc.registerOutParameter(5, 12);
/* 657 */             proc.execute();
/* 658 */             Integer retcode = Integer.valueOf(proc.getInt(4));
/* 659 */             if (retcode.intValue() < 0) {
/* 660 */               throw new AppException(proc.getString(5));
/*     */             }
/*     */           }
/* 663 */           catch (SQLException e) {
/* 664 */             throw new AppException(e.toString());
/*     */           } 
/*     */           
/* 667 */           for (int k = 0; k < kc29List.size(); k++) {
/* 668 */             Kc29 kc29 = kc29List.get(k);
/*     */             
/* 670 */             kc29.setAae014(
/* 671 */                 SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 672 */             kc29.setAae015(HBUtil.getSysdate());
/* 673 */             kc29.setEaz002("2");
/* 674 */             sess.update(kc29);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 679 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\ReimburseVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

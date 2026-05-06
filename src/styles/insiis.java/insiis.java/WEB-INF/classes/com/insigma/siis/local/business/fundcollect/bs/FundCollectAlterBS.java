/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.Arith;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.AccoutPublicBS;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic53;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.common.entity.CommonAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundCollectAlterDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac42;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class FundCollectAlterBS
/*     */   extends BSSupport
/*     */ {
/*     */   private String aae013;
/*     */   
/*     */   public void save(FundCollectAlterDTO dto) throws AppException {
/*  41 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  42 */     eventDto.setAaz002(dto.getAaz002());
/*  43 */     eventDto.setAaz309("CAudit");
/*     */     
/*  45 */     Double length = Double.valueOf(Arith.div(Double.parseDouble(dto.getGrid3Data().length()), 2400.0D));
/*  46 */     length = Double.valueOf(Math.ceil(length.doubleValue()));
/*  47 */     int length1 = dto.getGrid3Data().length();
/*  48 */     for (int i = 0; i < length.doubleValue(); i++) {
/*     */       Long aaz308;
/*     */       try {
/*  51 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  52 */       } catch (Exception e) {
/*  53 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  55 */       HBSession sess = HBUtil.getHBSession();
/*  56 */       CommonAudit audit = new CommonAudit();
/*  57 */       audit.setAaz308(aaz308);
/*  58 */       audit.setAac001(dto.getAac001());
/*  59 */       if (length1 - i * 2400 > 2400) {
/*  60 */         audit.setJsonchan(dto.getGrid3Data().substring(i * 2400, (i + 1) * 2400));
/*     */       } else {
/*  62 */         audit.setJsonchan(dto.getGrid3Data().substring(i * 2400, length1));
/*     */       } 
/*  64 */       audit.setAae013(dto.getAae013());
/*  65 */       sess.save(audit);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     Query query = sess.createQuery("from CommonAudit b where b.aaz308 in (select a.aaz308 from Aa50 a where a.aaz002 =:aaz002 and a.aaz309='CAudit') order by b.aaz308 asc");
/*  78 */     query.setLong("aaz002", aaz002.longValue());
/*  79 */     List<CommonAudit> auditLst = query.list();
/*  80 */     String jsonchan = "";
/*  81 */     Long aac001 = null;
/*  82 */     String aae013 = "";
/*  83 */     for (int i = 0; i < auditLst.size(); i++) {
/*  84 */       CommonAudit audit = auditLst.get(i);
/*  85 */       jsonchan = String.valueOf(jsonchan) + audit.getJsonchan();
/*  86 */       aac001 = audit.getAac001();
/*  87 */       aae013 = audit.getAae013();
/*     */     } 
/*  89 */     JSONArray jList = JSONArray.fromObject(jsonchan);
/*  90 */     com.insigma.siis.local.business.fundcollect.bs.FundCollectAlterBS bs = new com.insigma.siis.local.business.fundcollect.bs.FundCollectAlterBS();
/*  91 */     bs.setAae013(aae013);
/*  92 */     for (int j = 0; j < jList.size(); j++) {
/*  93 */       JSONObject jObj = jList.getJSONObject(j);
/*  94 */       boolean checked = jObj.getBoolean("check");
/*  95 */       OrgArchiveregEventBS oaebs = new OrgArchiveregEventBS();
/*  96 */       Long aaz308 = null;
/*  97 */       if (checked && jObj.containsKey("flag") && jObj.getString("flag").equalsIgnoreCase("update")) {
/*  98 */         aaz308 = oaebs.getAaz308(aaz002, "CAudit");
/*  99 */         bs.updateFundCollectAlter(jObj, aaz308, aaz002);
/*     */       } 
/* 101 */       if (checked && jObj.containsKey("flag") && jObj.getString("flag").equalsIgnoreCase("insert")) {
/* 102 */         aaz308 = oaebs.getAaz308(aaz002, "CAudit");
/* 103 */         bs.insertFundCollectAlter(jObj, aac001, aaz308, aaz002);
/*     */       } 
/* 105 */       if (checked && jObj.containsKey("flag") && jObj.getString("flag").equalsIgnoreCase("delete")) {
/* 106 */         aaz308 = oaebs.getAaz308(aaz002, "CAudit");
/* 107 */         bs.deleteFundCollectAlter(jObj, aac001, aaz308);
/*     */       } 
/*     */     } 
/* 110 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateFundCollectAlter(JSONObject jObj, Long aaz308, Long aaz002) throws AppException {
/* 119 */     HBSession sess = HBUtil.getHBSession();
/* 120 */     boolean checked = jObj.getBoolean("check");
/*     */     
/* 122 */     if (checked && jObj.containsKey("flag") && jObj.getString("flag").equalsIgnoreCase("update")) {
/* 123 */       Long aaz223 = Long.valueOf(jObj.getLong("aaz223"));
/* 124 */       Ac43 ac43 = (Ac43)sess.get(Ac43.class, aaz223);
/* 125 */       ac43.setAaa027(jObj.getString("aaa027"));
/* 126 */       ac43.setAae002(Long.valueOf(jObj.getLong("aae002")));
/* 127 */       ac43.setAae003(Long.valueOf(jObj.getLong("aae003")));
/* 128 */       ac43.setAae140(jObj.getString("aae140"));
/* 129 */       ac43.setEzd001(jObj.getString("ezd001"));
/* 130 */       ac43.setEac002(jObj.getString("eac002"));
/* 131 */       ac43.setEac003(Long.valueOf(jObj.getLong("eac003")));
/* 132 */       ac43.setAic020(Double.valueOf(jObj.getDouble("aic020")));
/* 133 */       ac43.setAae020(Double.valueOf(jObj.getDouble("aae020")));
/* 134 */       ac43.setAae021(Double.valueOf(jObj.getDouble("aae021")));
/* 135 */       ac43.setAae022(Double.valueOf(jObj.getDouble("aae022")));
/* 136 */       ac43.setAae023(Double.valueOf(jObj.getDouble("aae023")));
/* 137 */       ac43.setAae024(Double.valueOf(jObj.getDouble("aae024")));
/* 138 */       ac43.setAae025(Double.valueOf(jObj.getDouble("aae025")));
/* 139 */       ac43.setAae026(Double.valueOf(jObj.getDouble("aae026")));
/* 140 */       ac43.setAae027(Double.valueOf(jObj.getDouble("aae027")));
/* 141 */       ac43.setAae028(Double.valueOf(jObj.getDouble("aae028")));
/* 142 */       ac43.setAae029(Double.valueOf(jObj.getDouble("aae029")));
/* 143 */       ac43.setAae058(Double.valueOf(jObj.getDouble("aae058")));
/* 144 */       ac43.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/* 145 */       ac43.setAae078(jObj.getString("aae078"));
/* 146 */       String aab001 = jObj.getString("aab001");
/* 147 */       Query query = sess.createQuery("from Ab01 a where a.aab001=:aab001");
/* 148 */       query.setString("aab001", aab001);
/* 149 */       Ab01 ab01 = query.list().get(0);
/* 150 */       Long aaz001 = ab01.getAaz001();
/* 151 */       ac43.setAaz001(aaz001);
/* 152 */       String aae079 = jObj.getString("aae079");
/* 153 */       if (ac43.getAaz289().longValue() == 1009L) {
/* 154 */         ac43.setAaa121("A20079");
/*     */       }
/* 156 */       if (aae079 != null && !"".equalsIgnoreCase(aae079)) {
/* 157 */         ac43.setAae079(DateUtil.stringToDate(aae079, "yyyyMMdd"));
/*     */       } else {
/* 159 */         ac43.setAae079(null);
/* 160 */       }  ac43.setAaa115(jObj.getString("aaa115"));
/* 161 */       ac43.setAaz308(aaz308);
/*     */       
/* 163 */       query = sess.createQuery("from Ac42 a where a.aaz223=:aaz223").setLong("aaz223", ac43.getAaz223().longValue());
/* 164 */       if (query.list().size() == 1) {
/* 165 */         sess.delete(query.list().get(0));
/*     */       }
/*     */ 
/*     */ 
/*     */       
/* 170 */       Query queryAc42 = sess.createQuery("from Ac42 where aaz223=:aaz223");
/* 171 */       queryAc42.setLong("aaz223", ac43.getAaz223().longValue());
/* 172 */       List<Ac42> ac42Lists = queryAc42.list();
/* 173 */       if (ac42Lists.size() > 0) {
/* 174 */         sess.delete(ac42Lists.get(0));
/*     */       }
/*     */ 
/*     */       
/* 178 */       Ac42 ac42 = new Ac42();
/* 179 */       BeanUtil.propertyCopy(ac43, ac42);
/* 180 */       ac42.setAae013(this.aae013);
/* 181 */       sess.save(ac42);
/*     */       
/* 183 */       sess.update(ac43);
/* 184 */       if (Integer.valueOf(ac43.getAae140()).intValue() < 20) {
/* 185 */         Query query_ic53 = sess.createQuery("from Ic53 i where i.aaz223=:aaz223");
/* 186 */         query_ic53.setLong("aaz223", aaz223.longValue());
/* 187 */         if (query_ic53.list().size() == 1) {
/* 188 */           Ic53 ic53 = (Ic53)query_ic53.uniqueResult();
/* 189 */           ic53.setAae058(Double.valueOf(Arith.add(Arith.add(Arith.add(ac43.getAae021().doubleValue(), ac43.getAae023().doubleValue()), Arith.add(ac43.getAae027().doubleValue(), ac43.getAae029().doubleValue())), ac43.getAae025().doubleValue())));
/* 190 */           ic53.setAae021(ac43.getAae021());
/* 191 */           ic53.setAae023(ac43.getAae023());
/* 192 */           ic53.setAae025(ac43.getAae025());
/* 193 */           ic53.setAae027(ac43.getAae027());
/* 194 */           ic53.setAae029(ac43.getAae029());
/* 195 */           ic53.setAic020(ac43.getAic020());
/* 196 */           ic53.setEac003(ac43.getEac003());
/* 197 */           if (ac43.getAae079() != null) {
/* 198 */             ic53.setAae228(Long.valueOf(DateUtil.dateToString(ac43.getAae079(), "yyyyMMdd")));
/*     */           } else {
/* 200 */             ic53.setAae228(Long.valueOf(0L));
/* 201 */           }  if (ac43.getAaa115().equalsIgnoreCase("009"))
/* 202 */             ic53.setEic004(Double.valueOf(Arith.div(Arith.mul(ac43.getAic020().doubleValue(), ac43.getEac003().longValue()), Arith.mul((new AccoutPublicBS()).getProvinceAveragePayBase(Long.valueOf(ac43.getAae003().toString().substring(0, 4))).doubleValue(), 12.0D), 2))); 
/* 203 */           if ("1".equalsIgnoreCase(ac43.getAae078()) || "9".equalsIgnoreCase(ac43.getAae078())) {
/* 204 */             ic53.setEac074("1");
/*     */           } else {
/* 206 */             ic53.setEac074("0");
/* 207 */           }  sess.update(ic53);
/*     */         
/*     */         }
/* 210 */         else if (ac43.getAae023().doubleValue() > 0.0D || ac43.getAae025().doubleValue() > 0.0D || ac43.getAae027().doubleValue() > 0.0D || ac43.getAae029().doubleValue() > 0.0D || 
/* 211 */           ac43.getAic020().doubleValue() != 0.0D || ac43.getEac003().longValue() != 0L) {
/* 212 */           Ic53 ic53 = new Ic53();
/* 213 */           Long aaz118 = new Long(HBUtil.getSequence("SQ_AAZ118"));
/* 214 */           ic53.setAaz118(aaz118);
/* 215 */           ic53.setAaa119(ac43.getAae140());
/* 216 */           ic53.setEzd001(jObj.getString("ezd001"));
/* 217 */           ic53.setAaz117(Long.valueOf(0L));
/* 218 */           ic53.setAaz159(ac43.getAaz159());
/* 219 */           ic53.setAac001(ac43.getAac001());
/* 220 */           ic53.setAae058(Double.valueOf(Arith.add(ac43.getAae021().doubleValue(), ac43.getAae023().doubleValue())));
/* 221 */           ic53.setAae021(ac43.getAae021());
/* 222 */           ic53.setAae023(ac43.getAae023());
/* 223 */           ic53.setAae025(ac43.getAae025());
/* 224 */           ic53.setAae027(ac43.getAae027());
/* 225 */           ic53.setAae029(ac43.getAae029());
/* 226 */           if (ac43.getAae079() != null) {
/* 227 */             ic53.setAae228(Long.valueOf(DateUtil.dateToString(ac43.getAae079(), "yyyyMMdd")));
/*     */           } else {
/* 229 */             ic53.setAae228(Long.valueOf(0L));
/* 230 */           }  ic53.setAaz223(ac43.getAaz223());
/* 231 */           ic53.setEaz058(Long.valueOf(0L));
/* 232 */           ic53.setAae003(ac43.getAae003());
/* 233 */           ic53.setAic020(ac43.getAic020());
/* 234 */           ic53.setEac003(ac43.getEac003());
/* 235 */           ic53.setEic004(Double.valueOf(0.0D));
/* 236 */           ic53.setAaa097("000");
/* 237 */           ic53.setAaz002(aaz002);
/* 238 */           ic53.setAaz116(Long.valueOf(0L));
/* 239 */           if ("1".equalsIgnoreCase(ac43.getAae078()) || "9".equalsIgnoreCase(ac43.getAae078())) {
/* 240 */             ic53.setEac074("1");
/*     */           } else {
/* 242 */             ic53.setEac074("0");
/* 243 */           }  sess.save(ic53);
/*     */         } 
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void insertFundCollectAlter(JSONObject jObj, Long aac001, Long aaz308, Long aaz002) throws AppException {
/* 287 */     HBSession sess = HBUtil.getHBSession();
/* 288 */     boolean checked = jObj.getBoolean("check");
/* 289 */     String aae140 = jObj.getString("aae140");
/* 290 */     if (checked && jObj.containsKey("flag") && jObj.getString("flag").equalsIgnoreCase("insert")) {
/* 291 */       Ac43 ac43 = new Ac43();
/* 292 */       ac43.setAaz223(Long.valueOf(jObj.getLong("aaz223")));
/* 293 */       ac43.setEaz058(Long.valueOf(0L));
/* 294 */       ac43.setEaz035(Long.valueOf(0L));
/*     */       
/* 296 */       ac43.setAaa027(jObj.getString("aaa027"));
/* 297 */       ac43.setAae002(Long.valueOf(jObj.getLong("aae002")));
/* 298 */       ac43.setAae003(Long.valueOf(jObj.getLong("aae003")));
/* 299 */       ac43.setAaa115(jObj.getString("aaa115"));
/* 300 */       ac43.setAab033(jObj.getString("aab033"));
/* 301 */       ac43.setAac001(aac001);
/* 302 */       ac43.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 303 */       ac43.setAae140(jObj.getString("aae140"));
/* 304 */       ac43.setEac002(jObj.getString("eac002"));
/* 305 */       ac43.setEac003(Long.valueOf(jObj.getLong("eac003")));
/* 306 */       ac43.setAic020(Double.valueOf(jObj.getDouble("aic020")));
/* 307 */       ac43.setAae020(Double.valueOf(jObj.getDouble("aae020")));
/* 308 */       ac43.setAae021(Double.valueOf(jObj.getDouble("aae021")));
/* 309 */       ac43.setAae022(Double.valueOf(jObj.getDouble("aae022")));
/* 310 */       ac43.setAae023(Double.valueOf(jObj.getDouble("aae023")));
/* 311 */       ac43.setAae024(Double.valueOf(jObj.getDouble("aae024")));
/* 312 */       ac43.setAae025(Double.valueOf(jObj.getDouble("aae025")));
/* 313 */       ac43.setAae026(Double.valueOf(jObj.getDouble("aae026")));
/* 314 */       ac43.setAae027(Double.valueOf(jObj.getDouble("aae027")));
/* 315 */       ac43.setAae028(Double.valueOf(jObj.getDouble("aae028")));
/* 316 */       ac43.setAae029(Double.valueOf(jObj.getDouble("aae029")));
/* 317 */       ac43.setAae058(Double.valueOf(jObj.getDouble("aae058")));
/* 318 */       ac43.setEac066(jObj.getString("eac066"));
/* 319 */       ac43.setAac013(jObj.getString("aac013"));
/*     */       
/* 321 */       ac43.setAaz157(Long.valueOf(jObj.getLong("aaz157")));
/* 322 */       ac43.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/* 323 */       ac43.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/* 324 */       ac43.setAae017("0");
/* 325 */       ac43.setEzd001(jObj.getString("ezd001"));
/* 326 */       ac43.setAaz308(aaz308);
/* 327 */       if (ac43.getAaz289().longValue() == 1009L) {
/* 328 */         ac43.setAaa121("A20079");
/*     */       }
/* 330 */       ac43.setAae078(jObj.getString("aae078"));
/* 331 */       String aae079 = jObj.getString("aae079");
/* 332 */       if (aae079 != null && !"".equalsIgnoreCase(aae079)) {
/* 333 */         ac43.setAae079(DateUtil.stringToDate(aae079, "yyyyMMdd"));
/*     */       } else {
/* 335 */         ac43.setAae079(null);
/* 336 */       }  ac43.setAae300("9");
/*     */ 
/*     */ 
/*     */       
/* 340 */       Query queryAc42 = sess.createQuery("from Ac42 where aaz223=:aaz223");
/* 341 */       queryAc42.setLong("aaz223", ac43.getAaz223().longValue());
/* 342 */       List<Ac42> ac42Lists = queryAc42.list();
/* 343 */       if (ac42Lists.size() > 0) {
/* 344 */         sess.delete(ac42Lists.get(0));
/*     */       }
/*     */       
/* 347 */       Ac42 ac42 = new Ac42();
/* 348 */       BeanUtil.propertyCopy(ac43, ac42);
/* 349 */       ac42.setAae013(this.aae013);
/* 350 */       sess.save(ac42);
/*     */       
/* 352 */       sess.save(ac43);
/* 353 */       if (Integer.valueOf(ac43.getAae140()).intValue() < 20 && (ac43.getAae023().doubleValue() > 0.0D || ac43.getAae025().doubleValue() > 0.0D || 
/* 354 */         ac43.getAae027().doubleValue() > 0.0D || ac43.getAae029().doubleValue() > 0.0D || ac43.getAic020().doubleValue() != 0.0D || ac43.getEac003().longValue() != 0L)) {
/* 355 */         Ic53 ic53 = new Ic53();
/* 356 */         Long aaz118 = new Long(HBUtil.getSequence("SQ_AAZ118"));
/* 357 */         ic53.setAaz118(aaz118);
/* 358 */         ic53.setAaa119(aae140);
/* 359 */         ic53.setEzd001(jObj.getString("ezd001"));
/* 360 */         ic53.setAaz117(Long.valueOf(0L));
/* 361 */         ic53.setAaz159(ac43.getAaz159());
/* 362 */         ic53.setAac001(ac43.getAac001());
/* 363 */         ic53.setAae058(Double.valueOf(Arith.add(ac43.getAae021().doubleValue(), ac43.getAae023().doubleValue())));
/* 364 */         ic53.setAae021(ac43.getAae021());
/* 365 */         ic53.setAae023(ac43.getAae023());
/* 366 */         ic53.setAae025(ac43.getAae025());
/* 367 */         ic53.setAae027(ac43.getAae027());
/* 368 */         ic53.setAae029(ac43.getAae029());
/* 369 */         if (ac43.getAae079() != null) {
/* 370 */           ic53.setAae228(Long.valueOf(DateUtil.dateToString(ac43.getAae079(), "yyyyMMdd")));
/*     */         } else {
/* 372 */           ic53.setAae228(Long.valueOf(0L));
/* 373 */         }  ic53.setAaz223(ac43.getAaz223());
/* 374 */         ic53.setEaz058(Long.valueOf(0L));
/* 375 */         ic53.setAae003(ac43.getAae003());
/* 376 */         ic53.setAic020(ac43.getAic020());
/* 377 */         ic53.setEac003(ac43.getEac003());
/* 378 */         ic53.setEic004(Double.valueOf(0.0D));
/* 379 */         ic53.setAaa097("000");
/* 380 */         ic53.setAaz002(aaz002);
/* 381 */         ic53.setAaz116(Long.valueOf(0L));
/* 382 */         if ("1".equalsIgnoreCase(ac43.getAae078()) || "9".equalsIgnoreCase(ac43.getAae078())) {
/* 383 */           ic53.setEac074("1");
/*     */         } else {
/* 385 */           ic53.setEac074("0");
/* 386 */         }  sess.save(ic53);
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deleteFundCollectAlter(JSONObject jObj, Long aac001, Long aaz308) throws AppException {
/* 428 */     HBSession sess = HBUtil.getHBSession();
/* 429 */     boolean checked = jObj.getBoolean("check");
/* 430 */     String aae140 = jObj.getString("aae140");
/* 431 */     if (checked && jObj.containsKey("flag") && jObj.getString("flag").equalsIgnoreCase("delete")) {
/* 432 */       Long aaz223 = Long.valueOf(jObj.getString("aaz223"));
/* 433 */       Query query = sess.createQuery("from Ac43 a where a.aaz223=:aaz223");
/* 434 */       query.setLong("aaz223", aaz223.longValue());
/* 435 */       Ac43 ac43 = (Ac43)query.uniqueResult();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 457 */       if (!"1".equalsIgnoreCase(ac43.getAae017())) {
/*     */         
/* 459 */         ac43.setAae017("1");
/* 460 */         ac43.setAaz308(aaz308);
/*     */ 
/*     */         
/* 463 */         Query queryAc42 = sess.createQuery("from Ac42 where aaz223=:aaz223");
/* 464 */         queryAc42.setLong("aaz223", ac43.getAaz223().longValue());
/* 465 */         List<Ac42> ac42Lists = queryAc42.list();
/* 466 */         if (ac42Lists.size() > 0) {
/* 467 */           sess.delete(ac42Lists.get(0));
/*     */         }
/* 469 */         Ac42 ac42 = new Ac42();
/* 470 */         BeanUtil.propertyCopy(ac43, ac42);
/* 471 */         ac42.setAae013(this.aae013);
/*     */         
/* 473 */         sess.save(ac42);
/*     */         
/* 475 */         sess.update(ac43);
/*     */       } 
/* 477 */       if (aae140.equalsIgnoreCase("10") || aae140.equalsIgnoreCase("11")) {
/* 478 */         query = sess.createQuery("from Ic53 a where a.aaz223=:aaz223");
/* 479 */         query.setLong("aaz223", aaz223.longValue());
/* 480 */         Ic53 ic53 = (Ic53)query.uniqueResult();
/* 481 */         if (ic53 != null) {
/* 482 */           sess.delete(ic53);
/*     */         }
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void deleteFundInfoWhenTerminate(Long aaz159, Long aaz157, Long aae035) throws AppException {
/* 506 */     if (aaz159 != null && aaz159.longValue() != 0L) {
/* 507 */       SysCal syscal = new SysCal();
/* 508 */       Long opym = DateUtil.addMonths(syscal, 0, 3);
/* 509 */       Long eaz037 = Long.valueOf(aae035.toString().substring(0, 6));
/* 510 */       if (eaz037.intValue() < opym.intValue()) {
/*     */         return;
/*     */       }
/* 513 */       if (eaz037.intValue() > opym.intValue()) {
/* 514 */         throw new AppException("鍙樺姩鏃ユ湡澶т簬涓氬姟鏈燂紝璇蜂粩缁嗙‘璁?);
/*     */       }
/* 516 */       List<Ac43> listac43 = gemination(opym, opym, aaz159);
/* 517 */       for (int i = 0; i < listac43.size(); i++) {
/* 518 */         Ac43 ac43 = listac43.get(i);
/* 519 */         JSONObject jObj = new JSONObject();
/* 520 */         jObj.accumulate("flag", "delete");
/* 521 */         jObj.accumulate("check", true);
/* 522 */         jObj.accumulate("aaz223", ac43.getAaz223());
/* 523 */         jObj.accumulate("aae140", ac43.getAae140());
/* 524 */         deleteFundCollectAlter(jObj, ac43.getAac001(), ac43.getAaz308());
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
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Ac43> gemination(Long aae041, Long aae042, Long aaz159) throws AppException {
/* 539 */     HBSession session = HBUtil.getHBSession();
/* 540 */     Query query = session.createQuery("from Ac43 a where a.aaz159 =:aaz159 and a.eac002 = '0' and a.aae078='0' and a.aae003 between :aae041 and :aae042 ");
/* 541 */     query.setLong("aaz159", aaz159.longValue());
/* 542 */     query.setLong("aae041", aae041.longValue());
/* 543 */     query.setLong("aae042", aae042.longValue());
/* 544 */     List<Ac43> list = query.list();
/* 545 */     return list;
/*     */   }
/*     */   
/*     */   public String getAab004(String aab001) throws AppException {
/* 549 */     HBSession session = HBUtil.getHBSession();
/* 550 */     Query query = session.createQuery("Select a from Ae10 a,Ab01 b where a.aaz001=b.aaz001 and b.aab001 =:aab001");
/* 551 */     query.setString("aab001", aab001);
/* 552 */     List<?> list = query.list();
/* 553 */     Ae10 ae10 = (Ae10)list.get(0);
/* 554 */     return ae10.getAab004();
/*     */   }
/*     */   
/*     */   public String getAae013() {
/* 558 */     return this.aae013;
/*     */   }
/*     */   
/*     */   public void setAae013(String aae013) {
/* 562 */     this.aae013 = aae013;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\FundCollectAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

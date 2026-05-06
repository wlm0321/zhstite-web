/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Bjzt;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac30;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Jcc1;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.AddRegVSDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class AddRegEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ac05> ac05List;
/*     */   private List<Ac24> ac24List;
/*     */   
/*     */   public void audit() throws AppException {
/*  53 */     HBSession session = HBUtil.getHBSession();
/*  54 */     Long aaz159 = ((Ac05)this.ac05List.get(0)).getAaz159();
/*  55 */     String eac086_new = ((Ac24)this.ac24List.get(0)).getAae124();
/*  56 */     Query query_ac02 = session.createQuery("from Ac02 a where a.aaz159=:aaz159");
/*  57 */     query_ac02.setLong("aaz159", aaz159.longValue());
/*  58 */     Ac02 ac02 = query_ac02.list().get(0);
/*  59 */     ac02.setEaz132("2");
/*  60 */     ac02.setEac086(eac086_new);
/*  61 */     session.update(ac02);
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
/*     */   public void load(Long aaz308) throws AppException {
/*  73 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/*  74 */         "from Ac05 a where a.aaz308=:aaz308");
/*  75 */     query_ac05.setLong("aaz308", aaz308.longValue());
/*  76 */     this.ac05List = query_ac05.list();
/*  77 */     Query query_ac24 = HBUtil.getHBSession().createQuery(
/*  78 */         "from Ac24 a where a.aaz308=:aaz308");
/*  79 */     query_ac24.setLong("aaz308", aaz308.longValue());
/*  80 */     this.ac24List = query_ac24.list();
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
/*     */   public Object save(AddRegVSDTO dto) throws AppException {
/*  97 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*     */     
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 101 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 102 */     eventDto.setAaz002(dto.getAaz002());
/* 103 */     InsuranceRelationDTO relationdto = new InsuranceRelationDTO();
/* 104 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 105 */     List<Ac20DTO> list1 = new ArrayList<Ac20DTO>();
/* 106 */     JSONArray jList = JSONArray.fromObject(dto.getList2Data());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 121 */     for (int i = 0; i < jList.size(); i++) {
/* 122 */       JSONObject jo = jList.getJSONObject(i);
/* 123 */       if (jo.get("check") != null && (jo.get("check").equals(Boolean.valueOf(true)) || jo.get("check").equals("1"))) {
/* 124 */         if ("30".equals(jo.getString("aae140"))) {
/* 125 */           Bjzt bjzt = new Bjzt();
/* 126 */           Long aae003begin = Long.valueOf(String.valueOf(jo.getLong("alerttime")).substring(0, 6));
/* 127 */           Long aae003end = Long.valueOf(String.valueOf(DateUtil.sysDateToNum()).substring(0, 6));
/* 128 */           if (aae003begin.longValue() < aae003end.longValue()) {
/* 129 */             bjzt.setAaz002(dto.getAaz002());
/* 130 */             bjzt.setBjzt(dto.getCheck_gsbj());
/* 131 */             bjzt.setAae003begin(aae003begin);
/* 132 */             bjzt.setAae003end(aae003end);
/* 133 */             sess.save(bjzt);
/*     */           } 
/*     */         } 
/*     */ 
/*     */         
/* 138 */         if (jo.getInt("flag1") == 2) {
/*     */           
/* 140 */           Long aac001pd = Long.valueOf(jo.getLong("aac001"));
/* 141 */           String aae140pd = jo.getString("aae140");
/* 142 */           List<Ac02> acLstpd = bs.findAc02(aac001pd, aae140pd);
/* 143 */           if (acLstpd == null || acLstpd.isEmpty())
/*     */           {
/* 145 */             Long aac001 = Long.valueOf(jo.getLong("aac001"));
/* 146 */             String aae140 = jo.getString("aae140");
/* 147 */             if ("50".equals(aae140)) {
/* 148 */               if (dto.getEaa030() == null || "".equals(dto.getEaa030())) {
/* 149 */                 throw new AppException("鍔冲悓鍚堝悓寮€濮嬫椂闂翠笉鑳戒负绌?);
/*     */               }
/* 151 */               if (dto.getEaa031() == null || "".equals(dto.getEaa031())) {
/* 152 */                 throw new AppException("鍔冲悓鍚堝悓缁撴潫鏃堕棿涓嶈兘涓虹┖");
/*     */               }
/*     */             } 
/* 155 */             List<Ac02> acLst = bs.findAc02(aac001, aae140);
/* 156 */             Ac02DTO ac02dto = new Ac02DTO();
/* 157 */             ac02dto.setAae140(aae140);
/* 158 */             ac02dto.setAaa027(jo.getString("aaa027"));
/* 159 */             if (acLst == null || acLst.isEmpty()) {
/* 160 */               ac02dto.setAic001(Long.valueOf(jo.getLong("aic001")));
/*     */             } else {
/* 162 */               ac02dto.setAic001(((Ac02)acLst.get(0)).getAic001());
/*     */             } 
/* 164 */             ac02dto.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 165 */             ac02dto.setEac086(jo.getString("eac086"));
/* 166 */             list.add(ac02dto);
/* 167 */             relationdto.setAc02(list);
/* 168 */             Long time = Long.valueOf(jo.getLong("alerttime"));
/*     */ 
/*     */             
/* 171 */             eventDto.setAaz309("AC21");
/* 172 */             Long aaz308 = null;
/*     */             try {
/* 174 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 175 */             } catch (Exception e) {
/* 176 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 178 */             Ac21 ac21 = new Ac21();
/* 179 */             if (acLst == null || acLst.isEmpty()) {
/* 180 */               ac21.setAac033(time);
/* 181 */               ac21.setAic001(Long.valueOf(jo.getLong("aic001")));
/*     */             } else {
/* 183 */               ac21.setAac033(((Ac02)acLst.get(0)).getAac033());
/* 184 */               ac21.setAic001(((Ac02)acLst.get(0)).getAic001());
/*     */             } 
/* 186 */             Long aaz159 = Long.valueOf(HBUtil.getSequence("SQ_AAZ159"));
/* 187 */             ac21.setAaz159(aaz159);
/* 188 */             ac21.setAaz308(aaz308);
/* 189 */             ac21.setAaa027(jo.getString("aaa027"));
/* 190 */             ac21.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 191 */             ac21.setAae140(jo.getString("aae140"));
/* 192 */             ac21.setAac050(dto.getAac050());
/* 193 */             ac21.setAae030(time);
/* 194 */             ac21.setAab050(time);
/* 195 */             if (jo.getString("aae140") == "21") {
/* 196 */               ac21.setEac086("0");
/*     */             } else {
/* 198 */               ac21.setEac086(jo.getString("eac086"));
/*     */             } 
/* 200 */             ac21.setAae206(Long.valueOf(time.toString().substring(0, 6)));
/* 201 */             ac21.setAae036(HBUtil.getSysdate());
/* 202 */             ac21.setAae011(name);
/* 203 */             if (time.longValue() > DateUtil.sysDateToNum().longValue()) {
/* 204 */               throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */             }
/* 206 */             ac21.setEac070(dto.getEac070());
/* 207 */             ac21.setAae013(dto.getAae013());
/* 208 */             sess.save(ac21);
/*     */ 
/*     */ 
/*     */             
/* 212 */             eventDto.setAaz309("AC22");
/* 213 */             Long aaz308_ac22 = null;
/*     */             try {
/* 215 */               aaz308_ac22 = 
/* 216 */                 BusinessLogBS.initializeBusEvent(eventDto);
/* 217 */             } catch (Exception e) {
/* 218 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 220 */             Ac22 ac22 = new Ac22();
/* 221 */             ac22.setAaz308(aaz308_ac22);
/* 222 */             ac22.setAaz159(aaz159);
/* 223 */             ac22.setAaa027(jo.getString("aaa027"));
/* 224 */             ac22.setAaz001(dto.getAaz001());
/* 225 */             ac22.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 226 */             ac22.setAae140(jo.getString("aae140"));
/* 227 */             ac22.setEzd001(jo.getString("ezd001"));
/* 228 */             ac22.setEac066(dto.getEac066());
/* 229 */             ac22.setAac050(dto.getAac050());
/* 230 */             if (jo.containsKey("aac013")) {
/* 231 */               ac22.setAac013(jo.getString("aac013"));
/*     */             } else {
/* 233 */               ac22.setAac013("9");
/*     */             } 
/*     */             
/* 236 */             if (jo.containsKey("aaz289")) {
/* 237 */               ac22.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*     */             } else {
/* 239 */               ac22.setAaz289(Long.valueOf(0L));
/*     */             } 
/* 241 */             ac22.setAab033(jo.getString("aab033"));
/* 242 */             ac22.setAae030(time);
/* 243 */             if (jo.containsKey("aic020")) {
/* 244 */               ac22.setAic020(Double.valueOf(jo.getString("aic020")));
/*     */             } else {
/* 246 */               ac22.setAic020(Double.valueOf(0.0D));
/*     */             } 
/* 248 */             ac22.setAaz157(
/* 249 */                 Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 250 */             ac22.setAae036(HBUtil.getSysdate());
/* 251 */             ac22.setAae011(name);
/* 252 */             sess.save(ac22);
/*     */ 
/*     */             
/* 255 */             Jcc1 jcc1 = new Jcc1();
/* 256 */             jcc1.setAaz308(ac22.getAaz308());
/* 257 */             jcc1.setAaz157(ac22.getAaz157());
/* 258 */             jcc1.setAaz159(ac22.getAaz159());
/* 259 */             jcc1.setAaa027("330499");
/* 260 */             jcc1.setAac001(ac22.getAac001());
/* 261 */             jcc1.setAae140(ac22.getAae140());
/* 262 */             jcc1.setAaz001(ac22.getAaz001());
/*     */ 
/*     */             
/* 265 */             if ("".equals(dto.getEaa030()) || dto.getEaa030() == null) {
/* 266 */               jcc1.setEaa030(Long.valueOf(0L));
/*     */             } else {
/* 268 */               jcc1.setEaa030(Long.valueOf(dto.getEaa030()));
/*     */             } 
/* 270 */             if ("".equals(dto.getEaa031()) || dto.getEaa031() == null) {
/* 271 */               jcc1.setEaa031(Long.valueOf(0L));
/*     */             } else {
/* 273 */               jcc1.setEaa031(Long.valueOf(dto.getEaa031()));
/*     */             } 
/*     */ 
/*     */             
/* 277 */             sess.save(jcc1);
/*     */           
/*     */           }
/*     */           else
/*     */           {
/* 282 */             Ac20DTO ac20dto = new Ac20DTO();
/* 283 */             ac20dto.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 284 */             ac20dto.setAaa027(jo.getString("aaa027"));
/* 285 */             ac20dto.setAaz001(dto.getAaz001());
/* 286 */             ac20dto.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 287 */             ac20dto.setAae140(jo.getString("aae140"));
/* 288 */             ac20dto.setEzd001(jo.getString("ezd001"));
/* 289 */             ac20dto.setAac013(jo.getString("aac013"));
/* 290 */             ac20dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 291 */             ac20dto.setAab033(jo.getString("aab033"));
/* 292 */             ac20dto.setAic020(Double.valueOf(jo.getString("aic020")));
/* 293 */             list1.add(ac20dto);
/* 294 */             relationdto.setAc20(list1);
/* 295 */             Long time = Long.valueOf(jo.getLong("alerttime"));
/* 296 */             if ("50".equals(jo.getString("aae140"))) {
/* 297 */               if (dto.getEaa030() == null || "".equals(dto.getEaa030())) {
/* 298 */                 throw new AppException("鍔冲悓鍚堝悓寮€濮嬫椂闂翠笉鑳戒负绌?);
/*     */               }
/* 300 */               if (dto.getEaa031() == null || "".equals(dto.getEaa031())) {
/* 301 */                 throw new AppException("鍔冲悓鍚堝悓缁撴潫鏃堕棿涓嶈兘涓虹┖");
/*     */               }
/*     */             } 
/* 304 */             eventDto.setAaz309("AC22");
/* 305 */             Long aaz3081 = null;
/*     */             try {
/* 307 */               aaz3081 = BusinessLogBS.initializeBusEvent(eventDto);
/* 308 */             } catch (Exception e) {
/* 309 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 311 */             Ac22 ac22 = new Ac22();
/* 312 */             ac22.setAaz308(aaz3081);
/* 313 */             ac22.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 314 */             ac22.setAaa027(jo.getString("aaa027"));
/* 315 */             ac22.setAaz001(dto.getAaz001());
/* 316 */             ac22.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 317 */             ac22.setAae140(jo.getString("aae140"));
/* 318 */             ac22.setEzd001(jo.getString("ezd001"));
/* 319 */             ac22.setAac050(dto.getAac050());
/* 320 */             ac22.setEac066(dto.getEac066());
/* 321 */             if (jo.containsKey("aac013")) {
/* 322 */               ac22.setAac013(jo.getString("aac013"));
/*     */             } else {
/* 324 */               ac22.setAac013("9");
/*     */             } 
/*     */             
/* 327 */             if (jo.containsKey("aaz289")) {
/* 328 */               ac22.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*     */             } else {
/* 330 */               ac22.setAaz289(Long.valueOf(0L));
/*     */             } 
/*     */             
/* 333 */             ac22.setAab033(jo.getString("aab033"));
/* 334 */             ac22.setAae030(time);
/* 335 */             if (jo.containsKey("aic020")) {
/* 336 */               ac22.setAic020(Double.valueOf(jo.getString("aic020")));
/*     */             } else {
/* 338 */               ac22.setAic020(Double.valueOf(0.0D));
/*     */             } 
/* 340 */             ac22.setAaz157(
/* 341 */                 Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 342 */             ac22.setAae036(HBUtil.getSysdate());
/* 343 */             ac22.setAae011(name);
/* 344 */             if (time.longValue() > DateUtil.sysDateToNum().longValue()) {
/* 345 */               throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */             }
/* 347 */             sess.save(ac22);
/*     */ 
/*     */             
/* 350 */             Jcc1 jcc1 = new Jcc1();
/* 351 */             jcc1.setAaz308(ac22.getAaz308());
/* 352 */             jcc1.setAaz157(ac22.getAaz157());
/* 353 */             jcc1.setAaz159(ac22.getAaz159());
/* 354 */             jcc1.setAaa027("330499");
/* 355 */             jcc1.setAac001(ac22.getAac001());
/* 356 */             jcc1.setAae140(ac22.getAae140());
/* 357 */             jcc1.setAaz001(ac22.getAaz001());
/*     */ 
/*     */             
/* 360 */             if ("".equals(dto.getEaa030()) || dto.getEaa030() == null) {
/* 361 */               jcc1.setEaa030(Long.valueOf(0L));
/*     */             } else {
/* 363 */               jcc1.setEaa030(Long.valueOf(dto.getEaa030()));
/*     */             } 
/* 365 */             if ("".equals(dto.getEaa031()) || dto.getEaa031() == null) {
/* 366 */               jcc1.setEaa031(Long.valueOf(0L));
/*     */             } else {
/* 368 */               jcc1.setEaa031(Long.valueOf(dto.getEaa031()));
/*     */             } 
/*     */ 
/*     */             
/* 372 */             sess.save(jcc1);
/*     */             
/* 374 */             if (!dto.getEac070().equals("0")) {
/* 375 */               Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 376 */               ac02_1.setEac070(dto.getEac070());
/* 377 */               sess.update(ac02_1);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/*     */         }
/* 488 */         else if (jo.getInt("flag1") == 1) {
/* 489 */           Ac20DTO ac20dto = new Ac20DTO();
/* 490 */           ac20dto.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 491 */           ac20dto.setAaa027(jo.getString("aaa027"));
/* 492 */           ac20dto.setAaz001(dto.getAaz001());
/* 493 */           ac20dto.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 494 */           ac20dto.setAae140(jo.getString("aae140"));
/* 495 */           ac20dto.setEzd001(jo.getString("ezd001"));
/* 496 */           ac20dto.setAac013(jo.getString("aac013"));
/* 497 */           ac20dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 498 */           ac20dto.setAab033(jo.getString("aab033"));
/* 499 */           ac20dto.setAic020(Double.valueOf(jo.getString("aic020")));
/* 500 */           list1.add(ac20dto);
/* 501 */           relationdto.setAc20(list1);
/* 502 */           Long time = Long.valueOf(jo.getLong("alerttime"));
/* 503 */           if ("50".equals(jo.getString("aae140"))) {
/* 504 */             if (dto.getEaa030() == null || "".equals(dto.getEaa030())) {
/* 505 */               throw new AppException("鍔冲悓鍚堝悓寮€濮嬫椂闂翠笉鑳戒负绌?);
/*     */             }
/* 507 */             if (dto.getEaa031() == null || "".equals(dto.getEaa031())) {
/* 508 */               throw new AppException("鍔冲悓鍚堝悓缁撴潫鏃堕棿涓嶈兘涓虹┖");
/*     */             }
/*     */           } 
/* 511 */           eventDto.setAaz309("AC22");
/* 512 */           Long aaz3081 = null;
/*     */           try {
/* 514 */             aaz3081 = BusinessLogBS.initializeBusEvent(eventDto);
/* 515 */           } catch (Exception e) {
/* 516 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 518 */           Ac22 ac22 = new Ac22();
/* 519 */           ac22.setAaz308(aaz3081);
/* 520 */           ac22.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 521 */           ac22.setAaa027(jo.getString("aaa027"));
/* 522 */           ac22.setAaz001(dto.getAaz001());
/* 523 */           ac22.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 524 */           ac22.setAae140(jo.getString("aae140"));
/* 525 */           ac22.setEzd001(jo.getString("ezd001"));
/* 526 */           ac22.setAac050(dto.getAac050());
/* 527 */           ac22.setEac066(dto.getEac066());
/* 528 */           if (jo.containsKey("aac013")) {
/* 529 */             ac22.setAac013(jo.getString("aac013"));
/*     */           } else {
/* 531 */             ac22.setAac013("9");
/*     */           } 
/*     */           
/* 534 */           if (jo.containsKey("aaz289")) {
/* 535 */             ac22.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*     */           } else {
/* 537 */             ac22.setAaz289(Long.valueOf(0L));
/*     */           } 
/*     */           
/* 540 */           ac22.setAab033(jo.getString("aab033"));
/* 541 */           ac22.setAae030(time);
/* 542 */           if (jo.containsKey("aic020")) {
/* 543 */             ac22.setAic020(Double.valueOf(jo.getString("aic020")));
/*     */           } else {
/* 545 */             ac22.setAic020(Double.valueOf(0.0D));
/*     */           } 
/* 547 */           ac22.setAaz157(
/* 548 */               Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 549 */           ac22.setAae036(HBUtil.getSysdate());
/* 550 */           ac22.setAae011(name);
/* 551 */           if (time.longValue() > DateUtil.sysDateToNum().longValue()) {
/* 552 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */           }
/* 554 */           sess.save(ac22);
/*     */ 
/*     */           
/* 557 */           Jcc1 jcc1 = new Jcc1();
/* 558 */           jcc1.setAaz308(ac22.getAaz308());
/* 559 */           jcc1.setAaz157(ac22.getAaz157());
/* 560 */           jcc1.setAaz159(ac22.getAaz159());
/* 561 */           jcc1.setAaa027("330499");
/* 562 */           jcc1.setAac001(ac22.getAac001());
/* 563 */           jcc1.setAae140(ac22.getAae140());
/* 564 */           jcc1.setAaz001(ac22.getAaz001());
/* 565 */           if ("".equals(dto.getEaa030()) || dto.getEaa030() == null) {
/* 566 */             jcc1.setEaa030(Long.valueOf(0L));
/*     */           } else {
/* 568 */             jcc1.setEaa030(Long.valueOf(dto.getEaa030()));
/*     */           } 
/* 570 */           if ("".equals(dto.getEaa031()) || dto.getEaa031() == null) {
/* 571 */             jcc1.setEaa031(Long.valueOf(0L));
/*     */           } else {
/* 573 */             jcc1.setEaa031(Long.valueOf(dto.getEaa031()));
/*     */           } 
/*     */ 
/*     */           
/* 577 */           sess.save(jcc1);
/*     */           
/* 579 */           if (!dto.getEac070().equals("0")) {
/* 580 */             Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 581 */             ac02_1.setEac070(dto.getEac070());
/* 582 */             sess.update(ac02_1);
/*     */           }
/*     */         
/* 585 */         } else if (jo.getInt("flag1") == 3) {
/* 586 */           Ac20DTO ac20dto = new Ac20DTO();
/* 587 */           ac20dto.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 588 */           ac20dto.setAaa027(jo.getString("aaa027"));
/* 589 */           ac20dto.setAaz001(dto.getAaz001());
/* 590 */           ac20dto.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 591 */           ac20dto.setAae140(jo.getString("aae140"));
/* 592 */           ac20dto.setEzd001(jo.getString("ezd001"));
/* 593 */           ac20dto.setAac013(jo.getString("aac013"));
/* 594 */           ac20dto.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/* 595 */           ac20dto.setAab033(jo.getString("aab033"));
/* 596 */           ac20dto.setAic020(Double.valueOf(jo.getString("aic020")));
/* 597 */           list1.add(ac20dto);
/* 598 */           relationdto.setAc20(list1);
/* 599 */           if ("50".equals(jo.getString("aae140"))) {
/* 600 */             if (dto.getEaa030() == null || "".equals(dto.getEaa030())) {
/* 601 */               throw new AppException("鍔冲悓鍚堝悓寮€濮嬫椂闂翠笉鑳戒负绌?);
/*     */             }
/* 603 */             if (dto.getEaa031() == null || "".equals(dto.getEaa031())) {
/* 604 */               throw new AppException("鍔冲悓鍚堝悓缁撴潫鏃堕棿涓嶈兘涓虹┖");
/*     */             }
/*     */           } 
/* 607 */           Long time = Long.valueOf(jo.getLong("alerttime"));
/* 608 */           eventDto.setAaz309("AC05");
/* 609 */           Long aaz3082 = null;
/*     */           try {
/* 611 */             aaz3082 = BusinessLogBS.initializeBusEvent(eventDto);
/* 612 */           } catch (Exception e) {
/* 613 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*     */           
/* 616 */           Ac05 ac05 = new Ac05();
/* 617 */           ac05.setAaz308(aaz3082);
/* 618 */           ac05.setAae035(time);
/* 619 */           ac05.setAae160(dto.getAae160());
/* 620 */           ac05.setAac050(dto.getAac050());
/* 621 */           ac05.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 622 */           ac05.setAae036(HBUtil.getSysdate());
/* 623 */           ac05.setAae011(name);
/* 624 */           sess.save(ac05);
/*     */ 
/*     */           
/* 627 */           Ac24 ac24 = new Ac24();
/* 628 */           ac24.setAaz162(
/* 629 */               Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 630 */           ac24.setAaz308(aaz3082);
/* 631 */           ac24.setEae001("AC02");
/* 632 */           ac24.setAae122("EAC086");
/* 633 */           ac24.setAae123(bs.findEac086_old(Long.valueOf(jo.getLong("aaz159"))));
/* 634 */           ac24.setAae124(jo.getString("eac086"));
/* 635 */           ac24.setAae121("鏄惁寤鸿处");
/* 636 */           sess.save(ac24);
/*     */ 
/*     */           
/* 639 */           eventDto.setAaz309("AC22");
/* 640 */           Long aaz3081 = null;
/*     */           try {
/* 642 */             aaz3081 = BusinessLogBS.initializeBusEvent(eventDto);
/* 643 */           } catch (Exception e) {
/* 644 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 646 */           Ac22 ac22 = new Ac22();
/* 647 */           ac22.setAaz308(aaz3081);
/* 648 */           ac22.setAaz159(Long.valueOf(jo.getLong("aaz159")));
/* 649 */           ac22.setAaa027(jo.getString("aaa027"));
/* 650 */           ac22.setAaz001(dto.getAaz001());
/* 651 */           ac22.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 652 */           ac22.setAae140(jo.getString("aae140"));
/* 653 */           ac22.setEzd001(jo.getString("ezd001"));
/* 654 */           ac22.setEac066(dto.getEac066());
/* 655 */           ac22.setAac050(dto.getAac050());
/* 656 */           if (jo.containsKey("aac013")) {
/* 657 */             ac22.setAac013(jo.getString("aac013"));
/*     */           } else {
/* 659 */             ac22.setAac013("9");
/*     */           } 
/*     */           
/* 662 */           if (jo.containsKey("aaz289")) {
/* 663 */             ac22.setAaz289(Long.valueOf(jo.getLong("aaz289")));
/*     */           } else {
/* 665 */             ac22.setAaz289(Long.valueOf(0L));
/*     */           } 
/*     */           
/* 668 */           ac22.setAab033(jo.getString("aab033"));
/* 669 */           ac22.setAae030(time);
/* 670 */           if (jo.containsKey("aic020")) {
/* 671 */             ac22.setAic020(Double.valueOf(jo.getString("aic020")));
/*     */           } else {
/* 673 */             ac22.setAic020(Double.valueOf(0.0D));
/*     */           } 
/* 675 */           ac22.setAaz157(
/* 676 */               Long.valueOf(HBUtil.getSequence("SQ_AAZ157")));
/* 677 */           ac22.setAae036(HBUtil.getSysdate());
/* 678 */           ac22.setAae011(name);
/* 679 */           if (time.longValue() > DateUtil.sysDateToNum().longValue()) {
/* 680 */             throw new AppException("鍙樺姩鏃堕棿澶т簬缁忓姙鏃堕棿锛?);
/*     */           }
/* 682 */           sess.save(ac22);
/*     */ 
/*     */           
/* 685 */           Jcc1 jcc1 = new Jcc1();
/* 686 */           jcc1.setAaz308(ac22.getAaz308());
/* 687 */           jcc1.setAaz157(ac22.getAaz157());
/* 688 */           jcc1.setAaz159(ac22.getAaz159());
/* 689 */           jcc1.setAaa027("330499");
/* 690 */           jcc1.setAac001(ac22.getAac001());
/* 691 */           jcc1.setAae140(ac22.getAae140());
/* 692 */           jcc1.setAaz001(ac22.getAaz001());
/*     */ 
/*     */           
/* 695 */           if ("".equals(dto.getEaa030()) || dto.getEaa030() == null) {
/* 696 */             jcc1.setEaa030(Long.valueOf(0L));
/*     */           } else {
/* 698 */             jcc1.setEaa030(Long.valueOf(dto.getEaa030()));
/*     */           } 
/* 700 */           if ("".equals(dto.getEaa031()) || dto.getEaa031() == null) {
/* 701 */             jcc1.setEaa031(Long.valueOf(0L));
/*     */           } else {
/* 703 */             jcc1.setEaa031(Long.valueOf(dto.getEaa031()));
/*     */           } 
/*     */ 
/*     */           
/* 707 */           sess.save(jcc1);
/*     */           
/* 709 */           if (!dto.getEac070().equals("0")) {
/* 710 */             Ac02 ac02_1 = (Ac02)sess.load(Ac02.class, ac22.getAaz159());
/* 711 */             ac02_1.setEac070(dto.getEac070());
/* 712 */             sess.update(ac02_1);
/*     */           } 
/*     */         } 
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
/* 725 */     PeopertyDTO ssdto = new PeopertyDTO();
/* 726 */     ssdto.setAac012(dto.getAac012());
/* 727 */     ssdto.setAac013(dto.getAac013());
/* 728 */     ssdto.setEac077(dto.getEac077());
/* 729 */     ssdto.setEac075(dto.getEac075());
/* 730 */     ssdto.setEac125(dto.getEac125());
/* 731 */     ssdto.setEac147(dto.getEac147());
/* 732 */     ssdto.setEac148(dto.getEac148());
/* 733 */     ssdto.setEac122(dto.getEac122());
/* 734 */     ssdto.setAae005(dto.getAae005());
/* 735 */     ssdto.setAae006(dto.getAae006());
/* 736 */     ssdto.setEac101(dto.getEac101());
/* 737 */     ssdto.setAac011(dto.getAac011());
/* 738 */     eventDto.setAaz309("AC30");
/* 739 */     Long aaz308_ac30 = null;
/*     */     try {
/* 741 */       aaz308_ac30 = BusinessLogBS.initializeBusEvent(eventDto);
/* 742 */     } catch (Exception e) {
/* 743 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 745 */     Long aaz308_final = aaz308_ac30;
/* 746 */     ShuXingAlterBS sxbs = new ShuXingAlterBS();
/* 747 */     PeopertyDTO dto_old = sxbs.getPeopertyDTO(Long.valueOf(dto.getAac001().longValue()));
/* 748 */     List<Ac31> ac31Lst = null;
/*     */     try {
/* 750 */       ac31Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, dto_old, 
/* 751 */           ssdto, Ac31.class, 
/* 752 */           (CopyEventBeanInterfaceTwo)new Object(this, aaz308_final));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     }
/* 770 */     catch (Exception e) {
/* 771 */       throw new AppException("妯悜鍊兼斁鍏ヤ簨浠剁旱琛ㄥ嚭閿檣" + e.getMessage() + "}!");
/*     */     } 
/* 773 */     Ac30 ac30 = new Ac30();
/* 774 */     ac30.setAaz308(aaz308_ac30);
/* 775 */     ac30.setAac001(Long.valueOf(dto.getAac001().longValue()));
/* 776 */     ac30.setAae035(Long.valueOf(dto.getAae035()));
/* 777 */     ac30.setAae160(dto.getAae160());
/* 778 */     ac30.setAae036(HBUtil.getSysdate());
/* 779 */     ac30.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 780 */     sess.save(ac30);
/*     */     
/* 782 */     for (int j = 0; j < ac31Lst.size(); j++) {
/* 783 */       Ac31 ac31 = ac31Lst.get(j);
/* 784 */       if (ac31.getAaz205() != null)
/*     */       {
/*     */         
/* 787 */         sess.save(ac31);
/*     */       }
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 793 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Bjzt bjzt(Long aaz002) throws AppException {
/* 799 */     HBSession sess = HBUtil.getHBSession();
/* 800 */     String sql = "SELECT * FROM bjzt WHERE aaz002=" + aaz002;
/*     */     
/* 802 */     CommonQueryBS query = new CommonQueryBS();
/* 803 */     query.setConnection(sess.connection());
/* 804 */     query.setQuerySQL(sql.toString());
/* 805 */     Vector<?> vector = query.query();
/* 806 */     Iterator<?> iterator = vector.iterator();
/* 807 */     List<Bjzt> list = new ArrayList<Bjzt>();
/* 808 */     while (iterator.hasNext()) {
/* 809 */       HashMap tmp = (HashMap)iterator.next();
/* 810 */       Bjzt dto = new Bjzt();
/* 811 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 812 */       list.add(dto);
/*     */     } 
/* 814 */     if (list.size() > 0) {
/* 815 */       return list.get(0);
/*     */     }
/* 817 */     Bjzt bjzt = new Bjzt();
/* 818 */     bjzt.setAaz002(aaz002);
/* 819 */     bjzt.setBjzt("0");
/* 820 */     return bjzt;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\AddRegEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

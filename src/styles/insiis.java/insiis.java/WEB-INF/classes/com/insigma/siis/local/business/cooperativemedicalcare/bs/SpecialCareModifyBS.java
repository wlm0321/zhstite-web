/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn4;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn5;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.specialcaremodify.Acn5DTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.specialcaremodify.SpecialCareModifyDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/*     */ public class SpecialCareModifyBS
/*     */   extends BSSupport {
/*     */   public List<Acn5DTO> getPersonnelInfos(Long aac001) throws AppException {
/*  29 */     List<Acn5DTO> acn4List = new ArrayList<Acn5DTO>();
/*  30 */     HBSession sess = HBUtil.getHBSession();
/*  31 */     CommonQueryBS query = new CommonQueryBS();
/*  32 */     Long nCount = Long.valueOf(0L);
/*  33 */     query.setConnection(sess.connection());
/*  34 */     String sql = "select a.aaz308,a.aac001,b.eac001,b.aae135,b.aac003,a.aae140,a.eae020,a.aab301,a.eab009,a.eab030,a.aaz001,a.aae006,a.eac139,a.eac140,a.eac141,a.eac142,a.eac143,a.eac144,a.eac146,a.aae013,a.aae030,a.aae031,a.aae011,a.aae036,a.aae014,a.aae015,a.eka014 from acn4 a,ac01 b where a.aac001=b.aac001 and a.aac001 = " + 
/*     */ 
/*     */       
/*  37 */       aac001 + " order by a.aae030 desc";
/*  38 */     query.setQuerySQL(sql);
/*  39 */     Vector<?> vector = query.query();
/*  40 */     Iterator<?> iterator = vector.iterator();
/*  41 */     if (iterator != null)
/*     */     {
/*  43 */       while (iterator.hasNext()) {
/*     */         try {
/*  45 */           Acn5DTO dto = new Acn5DTO();
/*  46 */           HashMap tmp = (HashMap)iterator.next();
/*  47 */           dto.setCheck(Boolean.valueOf(true));
/*  48 */           dto.setAaz308(Long.valueOf(tmp.get("aaz308").toString()));
/*  49 */           dto.setAac001(Long.valueOf(tmp.get("aac001").toString()));
/*  50 */           dto.setAac003(tmp.get("aac003").toString());
/*  51 */           dto.setEac001(tmp.get("eac001").toString());
/*  52 */           dto.setAae135(tmp.get("aae135").toString());
/*  53 */           if (tmp.get("aaz001") != null && !tmp.get("aaz001").equals("")) {
/*  54 */             dto.setAaz001(Long.valueOf(tmp.get("aaz001").toString()));
/*     */           } else {
/*  56 */             dto.setAaz001(null);
/*     */           } 
/*  58 */           if (tmp.get("aae140") != null && !tmp.get("aae140").equals("")) {
/*  59 */             dto.setAae140(tmp.get("aae140").toString());
/*     */           } else {
/*  61 */             dto.setAae140("");
/*     */           } 
/*  63 */           if (tmp.get("eae020") != null && !tmp.get("eae020").equals("")) {
/*  64 */             dto.setEae020(tmp.get("eae020").toString());
/*     */           } else {
/*  66 */             dto.setEae020("");
/*     */           } 
/*  68 */           if (tmp.get("aab301") != null && !tmp.get("aab301").equals("")) {
/*  69 */             dto.setAab301(tmp.get("aab301").toString());
/*     */           } else {
/*  71 */             dto.setAab301("");
/*     */           } 
/*  73 */           if (tmp.get("eab009") != null && !tmp.get("eab009").equals("")) {
/*  74 */             dto.setEab009(tmp.get("eab009").toString());
/*     */           } else {
/*  76 */             dto.setEab009("");
/*     */           } 
/*  78 */           if (tmp.get("eab030") != null && !tmp.get("eab030").equals("")) {
/*  79 */             dto.setEab030(tmp.get("eab030").toString());
/*     */           } else {
/*  81 */             dto.setEab030("");
/*     */           } 
/*  83 */           if (tmp.get("aae006") != null && !tmp.get("aae006").equals("")) {
/*  84 */             dto.setAae006(tmp.get("aae006").toString());
/*     */           } else {
/*  86 */             dto.setAae006("");
/*     */           } 
/*     */           
/*  89 */           if (tmp.get("eac139") != null && !tmp.get("eac139").equals("")) {
/*  90 */             dto.setEac139(tmp.get("eac139").toString());
/*     */           } else {
/*  92 */             dto.setEac139("");
/*     */           } 
/*  94 */           if (tmp.get("eac140") != null && !tmp.get("eac140").equals("")) {
/*  95 */             dto.setEac140(tmp.get("eac140").toString());
/*     */           } else {
/*  97 */             dto.setEac140("");
/*     */           } 
/*  99 */           if (tmp.get("eac141") != null && !tmp.get("eac141").equals("")) {
/* 100 */             dto.setEac141(tmp.get("eac141").toString());
/*     */           } else {
/* 102 */             dto.setEac141("");
/*     */           } 
/* 104 */           if (tmp.get("eac142") != null && !tmp.get("eac142").equals("")) {
/* 105 */             dto.setEac142(tmp.get("eac142").toString());
/*     */           } else {
/* 107 */             dto.setEac142("");
/*     */           } 
/* 109 */           if (tmp.get("eac143") != null && !tmp.get("eac143").equals("")) {
/* 110 */             dto.setEac143(tmp.get("eac143").toString());
/*     */           } else {
/* 112 */             dto.setEac143("");
/*     */           } 
/* 114 */           if (tmp.get("eac144") != null && !tmp.get("eac144").equals("")) {
/* 115 */             dto.setEac144(tmp.get("eac144").toString());
/*     */           } else {
/* 117 */             dto.setEac144("");
/*     */           } 
/* 119 */           if (tmp.get("eac146") != null && !tmp.get("eac146").equals("")) {
/* 120 */             dto.setEac146(tmp.get("eac146").toString());
/*     */           } else {
/* 122 */             dto.setEac146("");
/*     */           } 
/* 124 */           if (tmp.get("aae013") != null && !tmp.get("aae013").equals("")) {
/* 125 */             dto.setAae013(tmp.get("aae013").toString());
/*     */           } else {
/* 127 */             dto.setAae013("");
/*     */           } 
/* 129 */           if (tmp.get("aae030") != null && !tmp.get("aae030").equals("")) {
/* 130 */             dto.setAae030(tmp.get("aae030").toString());
/*     */           } else {
/* 132 */             dto.setAae030("");
/*     */           } 
/* 134 */           if (tmp.get("aae031") != null && !tmp.get("aae031").equals("")) {
/* 135 */             dto.setAae031(tmp.get("aae031").toString());
/*     */           } else {
/* 137 */             dto.setAae031("");
/*     */           } 
/* 139 */           if (tmp.get("aae011") != null && !tmp.get("aae011").equals("")) {
/* 140 */             dto.setAae011(tmp.get("aae011").toString());
/*     */           } else {
/* 142 */             dto.setAae011("");
/*     */           } 
/* 144 */           if (tmp.get("aae036") != null && !tmp.get("aae036").equals("")) {
/* 145 */             dto.setAae036(tmp.get("aae036").toString());
/*     */           } else {
/* 147 */             dto.setAae036(null);
/*     */           } 
/* 149 */           if (tmp.get("aae014") != null && !tmp.get("aae014").equals("")) {
/* 150 */             dto.setAae014(tmp.get("aae014").toString());
/*     */           } else {
/* 152 */             dto.setAae014("");
/*     */           } 
/* 154 */           if (tmp.get("aae015") != null && !tmp.get("aae015").equals("")) {
/* 155 */             dto.setAae015(tmp.get("aae015").toString());
/*     */           } else {
/* 157 */             dto.setAae015(null);
/*     */           } 
/* 159 */           if (tmp.get("eka014") != null && !tmp.get("eka014").equals("")) {
/* 160 */             dto.setEka014(tmp.get("eka014").toString());
/*     */           } else {
/* 162 */             dto.setEka014("");
/*     */           } 
/* 164 */           nCount = Long.valueOf(nCount.longValue() + 1L);
/* 165 */           acn4List.add(dto);
/* 166 */         } catch (Exception e) {
/* 167 */           throw new AppException("鑾峰彇鍖荤枟鏁戝姪浜哄憳淇℃伅鍑洪敊!", e);
/*     */         } 
/*     */       } 
/*     */     }
/* 171 */     return acn4List;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac01> getBasicMess(Long aac001) throws AppException {
/* 176 */     HBSession sess = HBUtil.getHBSession();
/* 177 */     Query query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 178 */     query.setLong("aac001", aac001.longValue());
/* 179 */     List<Ac01> list = query.list();
/*     */     
/* 181 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Acn5DTO> save(SpecialCareModifyDTO dto) throws AppException {
/* 189 */     HBSession sess = HBUtil.getHBSession();
/* 190 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 191 */     eventDto.setAaz002(dto.getAaz002());
/* 192 */     List<Acn5DTO> acn5Lst = new ArrayList<Acn5DTO>();
/* 193 */     List<Acn5DTO> batchList = new ArrayList<Acn5DTO>();
/* 194 */     JSONArray jList = JSONArray.fromObject(dto.getAcn5Data());
/* 195 */     for (int i = 0; i < jList.size(); i++) {
/* 196 */       JSONObject jo = jList.getJSONObject(i);
/* 197 */       int nowI = i + 1;
/* 198 */       boolean checked = jo.getBoolean("check");
/* 199 */       Long aaz308 = Long.valueOf(jo.getLong("aaz308"));
/* 200 */       if (aaz308.longValue() != 0L) {
/* 201 */         checked = true;
/*     */       }
/* 203 */       if (checked) {
/* 204 */         Acn5DTO acn5 = new Acn5DTO();
/* 205 */         if (jo.containsKey("error")) {
/* 206 */           if (!jo.getString("error").equals("")) {
/* 207 */             throw new AppException("绗? + nowI + "鏉℃暟鎹湁閿欒淇℃伅:" + jo.getString("error") + "!");
/*     */           }
/* 209 */           acn5.setError(jo.getString("error"));
/*     */         } else {
/*     */           
/* 212 */           acn5.setError("");
/*     */         } 
/* 214 */         acn5.setCheck(Boolean.valueOf(checked));
/* 215 */         acn5.setAac003(jo.getString("aac003"));
/* 216 */         acn5.setAae135(jo.getString("aae135"));
/* 217 */         if (jo.containsKey("aaz308")) {
/* 218 */           acn5.setAaz308(Long.valueOf(jo.getLong("aaz308")));
/*     */         } else {
/* 220 */           acn5.setAaz308(aaz308);
/*     */         } 
/* 222 */         if (jo.containsKey("aac001")) {
/* 223 */           acn5.setAac001(Long.valueOf(jo.getLong("aac001")));
/*     */         } else {
/* 225 */           throw new AppException("濮撳悕:<" + acn5.getAac003() + ">韬唤璇?<" + acn5.getAae135() + ">鍦ㄧぞ淇濈郴缁熶腑涓嶅瓨鍦?");
/*     */         } 
/* 227 */         if (jo.containsKey("eac001")) {
/* 228 */           acn5.setEac001(jo.getString("eac001"));
/*     */         } else {
/* 230 */           acn5.setEac001("");
/*     */         } 
/* 232 */         if (jo.containsKey("aae140")) {
/* 233 */           acn5.setAae140(jo.getString("aae140"));
/*     */         } else {
/* 235 */           acn5.setAae140("");
/*     */         } 
/* 237 */         if (jo.containsKey("eae020")) {
/* 238 */           acn5.setEae020(jo.getString("eae020"));
/*     */         } else {
/* 240 */           acn5.setEae020("");
/*     */         } 
/* 242 */         if (jo.containsKey("aaz001")) {
/* 243 */           acn5.setAaz001(Long.valueOf(jo.getLong("aaz001")));
/*     */         } else {
/* 245 */           acn5.setAaz001(null);
/*     */         } 
/* 247 */         if (jo.containsKey("aab301")) {
/* 248 */           acn5.setAab301(jo.getString("aab301"));
/*     */         } else {
/* 250 */           acn5.setAab301("");
/*     */         } 
/* 252 */         if (jo.containsKey("eab009")) {
/* 253 */           acn5.setEab009(jo.getString("eab009"));
/*     */         } else {
/* 255 */           acn5.setEab009("");
/*     */         } 
/* 257 */         if (jo.containsKey("eab030")) {
/* 258 */           acn5.setEab030(jo.getString("eab030"));
/*     */         } else {
/* 260 */           acn5.setEab030("");
/*     */         } 
/* 262 */         if (jo.containsKey("aae006")) {
/* 263 */           acn5.setAae006(jo.getString("aae006"));
/*     */         } else {
/* 265 */           acn5.setAae006("");
/*     */         } 
/* 267 */         if (jo.containsKey("eac139")) {
/* 268 */           acn5.setEac139(jo.getString("eac139"));
/*     */         } else {
/* 270 */           acn5.setEac139("");
/*     */         } 
/* 272 */         if (jo.containsKey("eac140")) {
/* 273 */           acn5.setEac140(jo.getString("eac140"));
/*     */         } else {
/* 275 */           acn5.setEac140("");
/*     */         } 
/* 277 */         if (jo.containsKey("eac141")) {
/* 278 */           acn5.setEac141(jo.getString("eac141"));
/*     */         } else {
/* 280 */           acn5.setEac141("");
/*     */         } 
/* 282 */         if (jo.containsKey("eac142")) {
/* 283 */           acn5.setEac142(jo.getString("eac142"));
/*     */         } else {
/* 285 */           acn5.setEac142("");
/*     */         } 
/* 287 */         if (jo.containsKey("eac143")) {
/* 288 */           acn5.setEac143(jo.getString("eac143"));
/*     */         } else {
/* 290 */           acn5.setEac143("");
/*     */         } 
/* 292 */         if (jo.containsKey("eac144")) {
/* 293 */           acn5.setEac144(jo.getString("eac144"));
/*     */         } else {
/* 295 */           acn5.setEac144("");
/*     */         } 
/* 297 */         if (jo.containsKey("aae030")) {
/* 298 */           if (jo.getString("aae030") != null && !jo.getString("aae030").equals("")) {
/* 299 */             String aae030 = jo.getString("aae030").replace("-", "");
/* 300 */             acn5.setAae030(aae030.substring(0, 8));
/*     */           } else {
/* 302 */             throw new AppException("绗? + nowI + "鏉℃暟鎹紑濮嬫椂闂翠笉鑳戒负绌?璇锋鏌?");
/*     */           } 
/*     */         } else {
/*     */           
/* 306 */           throw new AppException("绗? + nowI + "鏉℃暟寮€濮嬫椂闂翠笉鑳戒负绌?璇锋鏌?");
/*     */         } 
/*     */         
/* 309 */         if (jo.containsKey("aae031")) {
/* 310 */           if (jo.getString("aae031") != null && !jo.getString("aae031").equals("")) {
/* 311 */             String aae031 = jo.getString("aae031").replace("-", "");
/* 312 */             acn5.setAae031(aae031.substring(0, 8));
/*     */           } else {
/* 314 */             acn5.setAae031("");
/*     */           } 
/*     */         } else {
/* 317 */           acn5.setAae031("");
/*     */         } 
/*     */         
/* 320 */         if (jo.containsKey("eac146")) {
/* 321 */           if (jo.getString("eac146") != null && !jo.getString("eac146").equals("")) {
/* 322 */             acn5.setEac146(jo.getString("eac146"));
/*     */           } else {
/* 324 */             throw new AppException("绗? + nowI + "鏉℃暟鎹紭鎶氳ˉ鍔╂瘮渚嬩笉鑳戒负绌?璇锋鏌?");
/*     */           } 
/*     */         } else {
/* 327 */           throw new AppException("绗? + nowI + "鏉℃暟鎹紭鎶氳ˉ鍔╂瘮渚嬩笉鑳戒负绌?璇锋鏌?");
/*     */         } 
/* 329 */         if (jo.containsKey("eka014")) {
/* 330 */           acn5.setEka014(jo.getString("eka014"));
/*     */         } else {
/* 332 */           acn5.setEka014("10");
/*     */         } 
/* 334 */         if (jo.containsKey("aae013")) {
/* 335 */           acn5.setAae013(jo.getString("aae013"));
/*     */         } else {
/* 337 */           acn5.setAae013("");
/*     */         } 
/* 339 */         acn5Lst.add(acn5);
/*     */       } 
/*     */     } 
/*     */     
/* 343 */     Long eCount = Long.valueOf(0L);
/* 344 */     String eError = "";
/* 345 */     for (int j = 0; j < acn5Lst.size(); j++) {
/* 346 */       if (((Acn5DTO)acn5Lst.get(j)).getCheck().booleanValue()) {
/*     */         
/*     */         try {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 356 */           Acn5 acn5 = new Acn5();
/* 357 */           eventDto.setAaz309("ACN5");
/* 358 */           Long aaz308 = null;
/*     */           
/*     */           try {
/* 361 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*     */           }
/* 363 */           catch (Exception e) {
/* 364 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 366 */           Long aac001 = ((Acn5DTO)acn5Lst.get(j)).getAac001();
/* 367 */           acn5.setAaz308(aaz308);
/* 368 */           acn5.setAac001(aac001);
/* 369 */           if (((Acn5DTO)acn5Lst.get(j)).getAae140() != "" && !((Acn5DTO)acn5Lst.get(j)).getAae140().equals("")) {
/* 370 */             acn5.setAae140(((Acn5DTO)acn5Lst.get(j)).getAae140());
/*     */           } else {
/* 372 */             acn5.setAae140("");
/*     */           } 
/* 374 */           if (((Acn5DTO)acn5Lst.get(j)).getEae020() != "" && !((Acn5DTO)acn5Lst.get(j)).getEae020().equals("")) {
/* 375 */             acn5.setEae020(((Acn5DTO)acn5Lst.get(j)).getEae020());
/*     */           } else {
/* 377 */             acn5.setEae020("");
/*     */           } 
/* 379 */           if (((Acn5DTO)acn5Lst.get(j)).getAaz001() != null) {
/* 380 */             acn5.setAaz001(Long.valueOf(((Acn5DTO)acn5Lst.get(j)).getAaz001().longValue()));
/*     */           } else {
/* 382 */             acn5.setAaz001(null);
/*     */           } 
/* 384 */           if (((Acn5DTO)acn5Lst.get(j)).getAab301() != "" && !((Acn5DTO)acn5Lst.get(j)).getAab301().equals("")) {
/* 385 */             acn5.setAab301(((Acn5DTO)acn5Lst.get(j)).getAab301());
/*     */           } else {
/* 387 */             acn5.setAab301("");
/*     */           } 
/* 389 */           if (((Acn5DTO)acn5Lst.get(j)).getEab009() != "" && !((Acn5DTO)acn5Lst.get(j)).getEab009().equals("")) {
/* 390 */             acn5.setEab009(((Acn5DTO)acn5Lst.get(j)).getEab009());
/*     */           } else {
/* 392 */             acn5.setEab009("");
/*     */           } 
/* 394 */           if (((Acn5DTO)acn5Lst.get(j)).getEab030() != "" && !((Acn5DTO)acn5Lst.get(j)).getEab030().equals("")) {
/* 395 */             acn5.setEab030(((Acn5DTO)acn5Lst.get(j)).getEab030());
/*     */           } else {
/* 397 */             acn5.setEab030("");
/*     */           } 
/* 399 */           if (((Acn5DTO)acn5Lst.get(j)).getAae006() != "" && !((Acn5DTO)acn5Lst.get(j)).getAae006().equals("")) {
/* 400 */             acn5.setAae006(((Acn5DTO)acn5Lst.get(j)).getAae006());
/*     */           } else {
/* 402 */             acn5.setAae006("");
/*     */           } 
/* 404 */           if (((Acn5DTO)acn5Lst.get(j)).getEac139() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac139().equals("")) {
/* 405 */             acn5.setEac139(((Acn5DTO)acn5Lst.get(j)).getEac139());
/*     */           } else {
/* 407 */             acn5.setEac139("");
/*     */           } 
/* 409 */           if (((Acn5DTO)acn5Lst.get(j)).getEac140() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac140().equals("")) {
/* 410 */             acn5.setEac140(((Acn5DTO)acn5Lst.get(j)).getEac140());
/*     */           } else {
/* 412 */             acn5.setEac140("");
/*     */           } 
/* 414 */           if (((Acn5DTO)acn5Lst.get(j)).getEac141() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac141().equals("")) {
/* 415 */             acn5.setEac141(((Acn5DTO)acn5Lst.get(j)).getEac141());
/*     */           } else {
/* 417 */             acn5.setEac141("");
/*     */           } 
/* 419 */           if (((Acn5DTO)acn5Lst.get(j)).getEac142() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac142().equals("")) {
/* 420 */             acn5.setEac142(((Acn5DTO)acn5Lst.get(j)).getEac142());
/*     */           } else {
/* 422 */             acn5.setEac142("");
/*     */           } 
/* 424 */           if (((Acn5DTO)acn5Lst.get(j)).getEac143() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac143().equals("")) {
/* 425 */             acn5.setEac143(((Acn5DTO)acn5Lst.get(j)).getEac143());
/*     */           } else {
/* 427 */             acn5.setEac143("");
/*     */           } 
/* 429 */           if (((Acn5DTO)acn5Lst.get(j)).getEac144() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac144().equals("")) {
/* 430 */             acn5.setEac144(((Acn5DTO)acn5Lst.get(j)).getEac144());
/*     */           } else {
/* 432 */             acn5.setEac144("");
/*     */           } 
/* 434 */           if (((Acn5DTO)acn5Lst.get(j)).getEac146() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac146().equals("")) {
/* 435 */             acn5.setEac146(((Acn5DTO)acn5Lst.get(j)).getEac146());
/*     */           } else {
/* 437 */             acn5.setEac146("");
/*     */           } 
/* 439 */           if (((Acn5DTO)acn5Lst.get(j)).getEka014() != "" && !((Acn5DTO)acn5Lst.get(j)).getEka014().equals("")) {
/* 440 */             acn5.setEka014(((Acn5DTO)acn5Lst.get(j)).getEka014());
/*     */           } else {
/* 442 */             acn5.setEka014("");
/*     */           } 
/* 444 */           if (((Acn5DTO)acn5Lst.get(j)).getAae030() != null && !((Acn5DTO)acn5Lst.get(j)).getAae030().equals("")) {
/* 445 */             acn5.setAae030(Long.valueOf(((Acn5DTO)acn5Lst.get(j)).getAae030()));
/*     */           }
/* 447 */           if (((Acn5DTO)acn5Lst.get(j)).getAae031() != null && !((Acn5DTO)acn5Lst.get(j)).getAae031().equals("")) {
/* 448 */             acn5.setAae031(Long.valueOf(((Acn5DTO)acn5Lst.get(j)).getAae031()));
/*     */           }
/* 450 */           acn5.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 451 */           acn5.setAae036(HBUtil.getSysdate());
/* 452 */           sess.save(acn5);
/*     */         }
/* 454 */         catch (Exception e) {
/* 455 */           eCount = Long.valueOf(eCount.longValue() + 1L);
/* 456 */           eError = String.valueOf(eError) + "\n濮撳悕:<" + ((Acn5DTO)acn5Lst.get(j)).getAac003() + ">韬唤璇?<" + ((Acn5DTO)acn5Lst.get(j)).getAae135() + ">\n  閿欒淇℃伅:" + e.toString();
/*     */         } 
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 462 */     if (eCount.longValue() != 0L) {
/* 463 */       throw new AppException(eCount + "鏉℃暟鎹湁閿欒淇℃伅,璇锋鏌?" + eError);
/*     */     }
/*     */     
/* 466 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void auditACN5(Long aaz308) throws AppException {
/* 472 */     HBSession session = HBUtil.getHBSession();
/* 473 */     Acn5 acn5 = (Acn5)session.load(Acn5.class, aaz308);
/* 474 */     Acn4 acn4 = new Acn4();
/* 475 */     CopyEventBeanExtends.copy(acn5, acn4);
/* 476 */     acn4.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 477 */     acn4.setAae015(HBUtil.getSysdate());
/* 478 */     session.save(acn4);
/* 479 */     session.delete(acn5);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\SpecialCareModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn4;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acn5;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.specialcareentry.Acn5DTO;
/*     */ import com.insigma.siis.local.module.cooperativemedicalcare.specialcareentry.SpecialCareEntryDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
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
/*     */ public class SpecialCareEntryBS
/*     */   extends BSSupport
/*     */ {
/*     */   public String getValue(String aaa102, String aaa100) throws AppException {
/*  36 */     HBSession sess = HBUtil.getHBSession();
/*  37 */     CommonQueryBS query = new CommonQueryBS();
/*     */ 
/*     */     
/*  40 */     Long nCount = Long.valueOf(0L);
/*     */     
/*  42 */     String aaa103 = "";
/*  43 */     query.setConnection(sess.connection());
/*  44 */     String sql = "select a.aaa103 from v_aa10 a where a.aaa100 = '" + 
/*  45 */       aaa100 + "' and a.aaa102 = '" + aaa102 + "'";
/*  46 */     query.setQuerySQL(sql);
/*  47 */     Vector<?> vector = query.query();
/*  48 */     Iterator<?> iterator = vector.iterator();
/*  49 */     if (iterator != null)
/*     */     {
/*  51 */       while (iterator.hasNext()) {
/*  52 */         if (nCount.longValue() > 1L) {
/*  53 */           return nCount.toString();
/*     */         }
/*  55 */         HashMap tmp = (HashMap)iterator.next();
/*  56 */         aaa103 = tmp.get("aaa103").toString();
/*  57 */         nCount = Long.valueOf(nCount.longValue() + 1L);
/*     */       } 
/*     */     }
/*     */     
/*  61 */     return nCount.toString();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Acn5DTO> checkInsureInfo(String acn5Data, String aae030) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  74 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  75 */     List<Acn5DTO> batchList = new ArrayList<Acn5DTO>();
/*  76 */     JSONArray acn5List = JSONArray.fromObject(acn5Data);
/*  77 */     for (int i = 0; i < acn5List.size(); i++) {
/*  78 */       JSONObject jObj = acn5List.getJSONObject(i);
/*  79 */       boolean checked = jObj.getBoolean("check");
/*  80 */       if (checked) {
/*     */         
/*  82 */         Acn5DTO dto = new Acn5DTO();
/*  83 */         StringBuffer error = new StringBuffer();
/*  84 */         dto.setCheck(Boolean.valueOf(true));
/*  85 */         if (jObj.containsKey("aac003")) {
/*  86 */           dto.setAac003(jObj.getString("aac003"));
/*     */         } else {
/*  88 */           error.append("濮撳悕涓嶈兘涓虹┖!");
/*  89 */           dto.setCheck(Boolean.valueOf(false));
/*  90 */           dto.setError(error.toString());
/*  91 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/*  94 */         if (jObj.containsKey("aae135")) {
/*  95 */           dto.setAae135(jObj.getString("aae135"));
/*     */         } else {
/*  97 */           error.append("韬唤璇佷笉鑳戒负绌?");
/*  98 */           dto.setCheck(Boolean.valueOf(false));
/*  99 */           dto.setError(error.toString());
/* 100 */           batchList.add(dto);
/*     */           
/*     */           continue;
/*     */         } 
/* 104 */         if (jObj.containsKey("aab301")) {
/* 105 */           dto.setAab301(jObj.getString("aab301"));
/* 106 */           String sCount = getValue(dto.getAab301(), "AAB301");
/* 107 */           if (sCount.equals("0")) {
/* 108 */             error.append("<鍖虹骇琛屾斂鍖哄垝>浠ｇ爜鍊?" + dto.getAab301() + ">涓嶅瓨鍦?");
/* 109 */             dto.setCheck(Boolean.valueOf(false));
/* 110 */             dto.setError(error.toString());
/* 111 */             batchList.add(dto); continue;
/*     */           } 
/* 113 */           if (sCount.equals("1")) {
/* 114 */             String aab301 = dto.getAab301();
/* 115 */             if (!aab301.equals("330402") && !aab301.equals("330403") && !aab301.equals("330411") && !aab301.equals("330404")) {
/* 116 */               error.append("<鍖虹骇琛屾斂鍖哄垝>浠ｇ爜鍊?" + dto.getAab301() + ">涓嶅湪鏈夋晥鑼冨洿鍐?");
/* 117 */               dto.setCheck(Boolean.valueOf(false));
/* 118 */               dto.setError(error.toString());
/* 119 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/*     */           } else {
/* 123 */             error.append("<鍖虹骇琛屾斂鍖哄垝>浠ｇ爜鍊?" + dto.getAab301() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 124 */             dto.setCheck(Boolean.valueOf(false));
/* 125 */             dto.setError(error.toString());
/* 126 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 130 */           dto.setAab301("");
/*     */         } 
/* 132 */         if (jObj.containsKey("eab009")) {
/* 133 */           dto.setEab009(jObj.getString("eab009"));
/* 134 */           String sCount = getValue(dto.getEab009(), "EAB009");
/* 135 */           if (sCount.equals("0")) {
/* 136 */             error.append("<闀囩骇琛屾斂鍖哄垝>浠ｇ爜鍊?" + dto.getEab009() + ">涓嶅瓨鍦?");
/* 137 */             dto.setCheck(Boolean.valueOf(false));
/* 138 */             dto.setError(error.toString());
/* 139 */             batchList.add(dto); continue;
/*     */           } 
/* 141 */           if (!sCount.equals("1")) {
/*     */ 
/*     */             
/* 144 */             error.append("<闀囩骇琛屾斂鍖哄垝>浠ｇ爜鍊?" + dto.getEab009() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 145 */             dto.setCheck(Boolean.valueOf(false));
/* 146 */             dto.setError(error.toString());
/* 147 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 151 */           dto.setEab009("");
/*     */         } 
/* 153 */         if (jObj.containsKey("eab030")) {
/* 154 */           dto.setEab030(jObj.getString("eab030"));
/*     */         } else {
/* 156 */           dto.setEab030("");
/*     */         } 
/* 158 */         if (jObj.containsKey("aac004")) {
/* 159 */           dto.setAac004(jObj.getString("aac004"));
/*     */         } else {
/* 161 */           dto.setAac004("");
/*     */         } 
/* 163 */         if (jObj.containsKey("aae006")) {
/* 164 */           dto.setAae006(jObj.getString("aae006"));
/*     */         } else {
/* 166 */           dto.setAae006("");
/*     */         } 
/* 168 */         if (jObj.containsKey("eac139")) {
/* 169 */           dto.setEac139(jObj.getString("eac139"));
/* 170 */           String sCount = getValue(dto.getEac139(), "EAC139");
/* 171 */           if (sCount.equals("0")) {
/* 172 */             error.append("<灞炲埆>浠ｇ爜鍊?" + dto.getEac139() + ">涓嶅瓨鍦?");
/* 173 */             dto.setCheck(Boolean.valueOf(false));
/* 174 */             dto.setError(error.toString());
/* 175 */             batchList.add(dto); continue;
/*     */           } 
/* 177 */           if (!sCount.equals("1")) {
/*     */ 
/*     */             
/* 180 */             error.append("<灞炲埆>浠ｇ爜鍊?" + dto.getEac139() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 181 */             dto.setCheck(Boolean.valueOf(false));
/* 182 */             dto.setError(error.toString());
/* 183 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 187 */           dto.setEac139("");
/*     */         } 
/* 189 */         if (jObj.containsKey("eac140")) {
/* 190 */           dto.setEac140(jObj.getString("eac140"));
/* 191 */           String sCount = getValue(dto.getEac140(), "EAC140");
/* 192 */           if (sCount.equals("0")) {
/* 193 */             error.append("<灞炰簬鏃舵湡>浠ｇ爜鍊?" + dto.getEac140() + ">涓嶅瓨鍦?");
/* 194 */             dto.setCheck(Boolean.valueOf(false));
/* 195 */             dto.setError(error.toString());
/* 196 */             batchList.add(dto); continue;
/*     */           } 
/* 198 */           if (!sCount.equals("1")) {
/*     */ 
/*     */             
/* 201 */             error.append("<灞炰簬鏃舵湡>浠ｇ爜鍊?" + dto.getEac140() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 202 */             dto.setCheck(Boolean.valueOf(false));
/* 203 */             dto.setError(error.toString());
/* 204 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 208 */           dto.setEac140("");
/*     */         } 
/* 210 */         if (jObj.containsKey("eac141")) {
/* 211 */           dto.setEac141(jObj.getString("eac141"));
/* 212 */           String sCount = getValue(dto.getEac141(), "EAC141");
/* 213 */           if (sCount.equals("0")) {
/* 214 */             error.append("<娈嬬柧绛夌骇>浠ｇ爜鍊?" + dto.getEac141() + ">涓嶅瓨鍦?");
/* 215 */             dto.setCheck(Boolean.valueOf(false));
/* 216 */             dto.setError(error.toString());
/* 217 */             batchList.add(dto); continue;
/*     */           } 
/* 219 */           if (!sCount.equals("1")) {
/*     */ 
/*     */             
/* 222 */             error.append("<娈嬬柧绛夌骇>浠ｇ爜鍊?" + dto.getEac141() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 223 */             dto.setCheck(Boolean.valueOf(false));
/* 224 */             dto.setError(error.toString());
/* 225 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 229 */           dto.setEac141("");
/*     */         } 
/* 231 */         if (jObj.containsKey("eac142")) {
/* 232 */           dto.setEac142(jObj.getString("eac142"));
/* 233 */           String sCount = getValue(dto.getEac142(), "EAC142");
/* 234 */           if (sCount.equals("0")) {
/* 235 */             error.append("<娈嬬柧绫诲埆>浠ｇ爜鍊?" + dto.getEac142() + ">涓嶅瓨鍦?");
/* 236 */             dto.setCheck(Boolean.valueOf(false));
/* 237 */             dto.setError(error.toString());
/* 238 */             batchList.add(dto); continue;
/*     */           } 
/* 240 */           if (!sCount.equals("1")) {
/*     */ 
/*     */             
/* 243 */             error.append("<娈嬬柧绫诲埆>浠ｇ爜鍊?" + dto.getEac142() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 244 */             dto.setCheck(Boolean.valueOf(false));
/* 245 */             dto.setError(error.toString());
/* 246 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 250 */           dto.setEac142("");
/*     */         } 
/* 252 */         if (jObj.containsKey("eac143")) {
/* 253 */           dto.setEac143(jObj.getString("eac143"));
/* 254 */           String sCount = getValue(dto.getEac143(), "EAC143");
/* 255 */           if (sCount.equals("0")) {
/* 256 */             error.append("<鎴峰彛绫诲埆>浠ｇ爜鍊?" + dto.getEac143() + ">涓嶅瓨鍦?");
/* 257 */             dto.setCheck(Boolean.valueOf(false));
/* 258 */             dto.setError(error.toString());
/* 259 */             batchList.add(dto); continue;
/*     */           } 
/* 261 */           if (!sCount.equals("1")) {
/*     */ 
/*     */             
/* 264 */             error.append("<鎴峰彛绫诲埆>浠ｇ爜鍊?" + dto.getEac143() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 265 */             dto.setCheck(Boolean.valueOf(false));
/* 266 */             dto.setError(error.toString());
/* 267 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 271 */           dto.setEac143("");
/*     */         } 
/* 273 */         if (jObj.containsKey("eac144")) {
/* 274 */           dto.setEac144(jObj.getString("eac144"));
/*     */         } else {
/* 276 */           dto.setEac144("");
/*     */         } 
/* 278 */         if (jObj.containsKey("eac146")) {
/*     */           
/*     */           try {
/* 281 */             dto.setEac146(jObj.getString("eac146"));
/* 282 */             int NUMBER_COUNT = 2;
/* 283 */             String line = dto.getEac146();
/* 284 */             Double.valueOf(line);
/* 285 */             int length = line.length() - line.lastIndexOf(".") - 1;
/*     */             
/* 287 */             if (length > NUMBER_COUNT) {
/* 288 */               error.append("<浼樻姎琛ュ姪姣斾緥>灏忔暟瓒呰繃" + NUMBER_COUNT + "浣?");
/* 289 */               dto.setCheck(Boolean.valueOf(false));
/* 290 */               dto.setError(error.toString());
/* 291 */               batchList.add(dto);
/*     */ 
/*     */               
/*     */               continue;
/*     */             } 
/* 296 */           } catch (NumberFormatException ex) {
/* 297 */             error.append("<浼樻姎琛ュ姪姣斾緥>涓嶆槸鏁板瓧!");
/* 298 */             dto.setCheck(Boolean.valueOf(false));
/* 299 */             dto.setError(error.toString());
/* 300 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 304 */           dto.setEac146("");
/*     */         } 
/* 306 */         if (jObj.containsKey("aae013")) {
/* 307 */           dto.setAae013(jObj.getString("aae013"));
/*     */         } else {
/* 309 */           dto.setAae013("");
/*     */         } 
/*     */         
/* 312 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 313 */         if (aae135.equalsIgnoreCase("Error")) {
/* 314 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 315 */           dto.setCheck(Boolean.valueOf(false));
/* 316 */           dto.setError(error.toString());
/* 317 */           batchList.add(dto);
/*     */         } else {
/*     */           
/* 320 */           dto.setAae135(aae135);
/*     */ 
/*     */           
/* 323 */           List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 324 */           if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1)
/* 325 */           { dto.setCheck(Boolean.valueOf(false));
/* 326 */             dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 327 */             batchList.add(dto); }
/*     */           
/* 329 */           else if (ac01Lst == null || ac01Lst.isEmpty())
/* 330 */           { error.append("濮撳悕:<" + dto.getAac003() + ">韬唤璇?<" + dto.getAae135() + ">鍦ㄧ郴缁熶腑涓嶅瓨鍦?");
/* 331 */             dto.setCheck(Boolean.valueOf(false));
/* 332 */             dto.setError(error.toString());
/* 333 */             batchList.add(dto); }
/*     */           else
/*     */           
/* 336 */           { dto.setEac001(((Ac01)ac01Lst.get(0)).getEac001());
/* 337 */             dto.setAac001(((Ac01)ac01Lst.get(0)).getAac001());
/* 338 */             if (!((Ac01)ac01Lst.get(0)).getAac003().equals(dto.getAac003()))
/* 339 */             { error.append("濮撳悕:<" + dto.getAac003() + ">涓庣郴缁熷鍚?<" + ((Ac01)ac01Lst.get(0)).getAac003() + ">涓嶄竴鑷?");
/* 340 */               dto.setCheck(Boolean.valueOf(false));
/* 341 */               dto.setError(error.toString());
/* 342 */               batchList.add(dto);
/*     */                }
/*     */             
/*     */             else
/*     */             
/*     */             { 
/* 348 */               Long aaz001 = null;
/* 349 */               String aae140 = "";
/* 350 */               String eae020 = "";
/* 351 */               CommonQueryBS query = new CommonQueryBS();
/* 352 */               SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 353 */               Long nDate = Long.valueOf(Long.parseLong(sdf.format(HBUtil.getSysdate())));
/* 354 */               Long nCount = Long.valueOf(0L);
/* 355 */               query.setConnection(sess.connection());
/* 356 */               String sql = "select distinct a.aaz001,b.aae140,b.eae020 from ac20 a ,kc51 b where a.aac001 = b.aac001 and a.aae140 = b.aae140 and a.aac001 = " + 
/* 357 */                 dto.getAac001() + " and a.aac031='1' " + 
/* 358 */                 "and nvl(b.aae030,'19900101') <= " + nDate + " and nvl(b.aae031,'99999999') >=" + nDate + " " + 
/* 359 */                 "group by a.aaz001,b.aae140,b.eae020 order by b.aae140 desc ";
/* 360 */               query.setQuerySQL(sql);
/* 361 */               Vector<?> vector = query.query();
/* 362 */               Iterator<?> iterator = vector.iterator();
/* 363 */               if (iterator != null)
/*     */               {
/* 365 */                 while (iterator.hasNext()) {
/* 366 */                   if (nCount.longValue() > 1L) {
/* 367 */                     error.append("鑾峰彇鍗曚綅ID鎴栧弬淇濋櫓绉嶅け璐?瀛樺湪澶氭潯璁板綍!");
/* 368 */                     dto.setCheck(Boolean.valueOf(false));
/* 369 */                     dto.setError(error.toString());
/* 370 */                     batchList.add(dto);
/*     */                     continue;
/*     */                   } 
/* 373 */                   HashMap tmp = (HashMap)iterator.next();
/* 374 */                   aaz001 = Long.valueOf(Long.parseLong(tmp.get("aaz001").toString()));
/* 375 */                   aae140 = tmp.get("aae140").toString();
/* 376 */                   eae020 = tmp.get("eae020").toString();
/* 377 */                   nCount = Long.valueOf(nCount.longValue() + 1L);
/*     */                 } 
/*     */               }
/*     */ 
/*     */               
/* 382 */               if (aae140 != null && !aae140.equals("")) {
/* 383 */                 dto.setAae140(aae140);
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 392 */               if (eae020 != null && !eae020.equals("")) {
/* 393 */                 dto.setEae020(eae020);
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 402 */               if (aaz001 != null) {
/* 403 */                 dto.setAaz001(aaz001);
/*     */               }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 413 */               Long aae030_ks = null;
/* 414 */               Long aae031_js = null;
/*     */               
/* 416 */               if (jObj.containsKey("aae030")) {
/* 417 */                 aae030_ks = Long.valueOf(jObj.getLong("aae030"));
/* 418 */                 dto.setAae030(aae030_ks);
/*     */               } else {
/* 420 */                 dto.setAae030(nDate);
/*     */               } 
/*     */               
/* 423 */               if (jObj.containsKey("aae031"))
/* 424 */               { aae031_js = Long.valueOf(jObj.getLong("aae031"));
/* 425 */                 if (aae030_ks.longValue() > aae031_js.longValue())
/* 426 */                 { dto.setAae031(aae031_js);
/* 427 */                   error.append("寮€濮嬫椂闂村ぇ浜庣粨鏉熸椂闂?");
/* 428 */                   dto.setCheck(Boolean.valueOf(false));
/* 429 */                   dto.setError(error.toString());
/* 430 */                   batchList.add(dto); }
/*     */                 else
/*     */                 
/* 433 */                 { dto.setAae031(aae031_js);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 440 */                   dto.setEka014("10");
/*     */                   
/* 442 */                   batchList.add(dto); }  } else { dto.setAae031(null); dto.setEka014("10"); batchList.add(dto); }  }  } 
/*     */         } 
/*     */       }  continue;
/* 445 */     }  return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Acn5DTO> save(SpecialCareEntryDTO dto) throws AppException {
/* 454 */     HBSession sess = HBUtil.getHBSession();
/* 455 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 456 */     eventDto.setAaz002(dto.getAaz002());
/* 457 */     List<Acn5DTO> acn5Lst = new ArrayList<Acn5DTO>();
/* 458 */     List<Acn5DTO> batchList = new ArrayList<Acn5DTO>();
/* 459 */     JSONArray jList = JSONArray.fromObject(dto.getAcn5Data());
/* 460 */     for (int i = 0; i < jList.size(); i++) {
/* 461 */       JSONObject jo = jList.getJSONObject(i);
/* 462 */       boolean checked = jo.getBoolean("check");
/* 463 */       Acn5DTO acn5Batch = new Acn5DTO();
/* 464 */       if (checked) {
/* 465 */         Acn5DTO acn5 = new Acn5DTO();
/* 466 */         if (jo.containsKey("error"))
/* 467 */         { if (!jo.getString("error").equals(""))
/* 468 */           { acn5Batch.setCheck(Boolean.valueOf(jo.getBoolean("check")));
/* 469 */             acn5Batch.setAac003(jo.getString("aac003"));
/* 470 */             acn5Batch.setAae135(jo.getString("aae135"));
/* 471 */             acn5Batch.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 472 */             acn5Batch.setAaz001(Long.valueOf(jo.getLong("aaz001")));
/* 473 */             acn5Batch.setAae140(jo.getString("aae140"));
/* 474 */             acn5Batch.setEae020(jo.getString("eae020"));
/* 475 */             acn5Batch.setAab301(jo.getString("aab301"));
/* 476 */             acn5Batch.setEab009(jo.getString("eab009"));
/* 477 */             acn5Batch.setEab030(jo.getString("eab030"));
/* 478 */             acn5Batch.setAae006(jo.getString("aae006"));
/* 479 */             acn5Batch.setEac139(jo.getString("eac139"));
/* 480 */             acn5Batch.setEac140(jo.getString("eac140"));
/* 481 */             acn5Batch.setEac141(jo.getString("eac141"));
/* 482 */             acn5Batch.setEac142(jo.getString("eac142"));
/* 483 */             acn5Batch.setEac143(jo.getString("eac143"));
/* 484 */             acn5Batch.setEac144(jo.getString("eac144"));
/* 485 */             acn5Batch.setEac146(jo.getString("eac146"));
/* 486 */             acn5Batch.setEka014(jo.getString("eka014"));
/* 487 */             acn5Batch.setAae030(Long.valueOf(jo.getLong("aae030")));
/* 488 */             acn5Batch.setAae031(Long.valueOf(jo.getLong("aae031")));
/* 489 */             acn5Batch.setError(jo.getString("error"));
/* 490 */             batchList.add(acn5Batch); }
/*     */           else
/*     */           
/* 493 */           { acn5.setError(jo.getString("error"));
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 498 */             acn5.setCheck(Boolean.valueOf(jo.getBoolean("check")));
/* 499 */             acn5.setAac003(jo.getString("aac003"));
/* 500 */             acn5.setAae135(jo.getString("aae135")); }  } else { acn5.setError(""); acn5.setCheck(Boolean.valueOf(jo.getBoolean("check"))); acn5.setAac003(jo.getString("aac003")); acn5.setAae135(jo.getString("aae135"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/*     */            }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 627 */         acn5Batch.setCheck(Boolean.valueOf(jo.getBoolean("check")));
/* 628 */         acn5Batch.setAac003(jo.getString("aac003"));
/* 629 */         acn5Batch.setAae135(jo.getString("aae135"));
/* 630 */         acn5Batch.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 631 */         acn5Batch.setAaz001(Long.valueOf(jo.getLong("aaz001")));
/* 632 */         acn5Batch.setAae140(jo.getString("aae140"));
/* 633 */         acn5Batch.setEae020(jo.getString("eae020"));
/* 634 */         acn5Batch.setAab301(jo.getString("aab301"));
/* 635 */         acn5Batch.setEab009(jo.getString("eab009"));
/* 636 */         acn5Batch.setEab030(jo.getString("eab030"));
/* 637 */         acn5Batch.setAae006(jo.getString("aae006"));
/* 638 */         acn5Batch.setEac139(jo.getString("eac139"));
/* 639 */         acn5Batch.setEac140(jo.getString("eac140"));
/* 640 */         acn5Batch.setEac141(jo.getString("eac141"));
/* 641 */         acn5Batch.setEac142(jo.getString("eac142"));
/* 642 */         acn5Batch.setEac143(jo.getString("eac143"));
/* 643 */         acn5Batch.setEac144(jo.getString("eac144"));
/* 644 */         acn5Batch.setEac146(jo.getString("eac146"));
/* 645 */         acn5Batch.setEka014(jo.getString("eka014"));
/* 646 */         acn5Batch.setAae030(Long.valueOf(jo.getLong("aae030")));
/* 647 */         acn5Batch.setAae031(Long.valueOf(jo.getLong("aae031")));
/* 648 */         if (jo.containsKey("error")) {
/* 649 */           acn5Batch.setError(jo.getString("error"));
/*     */         } else {
/* 651 */           acn5Batch.setError("娌℃湁閫変腑璇ュ垪!");
/*     */         } 
/* 653 */         batchList.add(acn5Batch);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 658 */     Long eCount = Long.valueOf(0L);
/* 659 */     String eError = "";
/* 660 */     for (int j = 0; j < acn5Lst.size(); j++) {
/* 661 */       Acn5DTO acn5Batch = new Acn5DTO();
/* 662 */       if (((Acn5DTO)acn5Lst.get(j)).getCheck().booleanValue()) {
/*     */         try {
/* 664 */           Query queryAcn5 = HBUtil.getHBSession().createQuery("from Acn5 where Aac001=:aac001");
/* 665 */           queryAcn5.setLong("aac001", ((Acn5DTO)acn5Lst.get(j)).getAac001().longValue());
/* 666 */           List<Acn5> acn5LstNow = queryAcn5.list();
/* 667 */           if (acn5LstNow != null && !acn5LstNow.isEmpty())
/* 668 */           { acn5Batch.setCheck(((Acn5DTO)acn5Lst.get(j)).getCheck());
/* 669 */             acn5Batch.setAac003(((Acn5DTO)acn5Lst.get(j)).getAac003());
/* 670 */             acn5Batch.setAae135(((Acn5DTO)acn5Lst.get(j)).getAae135());
/* 671 */             acn5Batch.setAac001(((Acn5DTO)acn5Lst.get(j)).getAac001());
/* 672 */             acn5Batch.setAae030(((Acn5DTO)acn5Lst.get(j)).getAae030());
/* 673 */             acn5Batch.setAae031(((Acn5DTO)acn5Lst.get(j)).getAae031());
/* 674 */             acn5Batch.setAaz001(((Acn5DTO)acn5Lst.get(j)).getAaz001());
/* 675 */             acn5Batch.setAae140(((Acn5DTO)acn5Lst.get(j)).getAae140());
/* 676 */             acn5Batch.setEae020(((Acn5DTO)acn5Lst.get(j)).getEae020());
/* 677 */             acn5Batch.setAab301(((Acn5DTO)acn5Lst.get(j)).getAab301());
/* 678 */             acn5Batch.setEab009(((Acn5DTO)acn5Lst.get(j)).getEab009());
/* 679 */             acn5Batch.setEab030(((Acn5DTO)acn5Lst.get(j)).getEab030());
/* 680 */             acn5Batch.setAae006(((Acn5DTO)acn5Lst.get(j)).getAae006());
/* 681 */             acn5Batch.setEac139(((Acn5DTO)acn5Lst.get(j)).getEac139());
/* 682 */             acn5Batch.setEac140(((Acn5DTO)acn5Lst.get(j)).getEac140());
/* 683 */             acn5Batch.setEac141(((Acn5DTO)acn5Lst.get(j)).getEac141());
/* 684 */             acn5Batch.setEac142(((Acn5DTO)acn5Lst.get(j)).getEac142());
/* 685 */             acn5Batch.setEac143(((Acn5DTO)acn5Lst.get(j)).getEac143());
/* 686 */             acn5Batch.setEac144(((Acn5DTO)acn5Lst.get(j)).getEac144());
/* 687 */             acn5Batch.setEac146(((Acn5DTO)acn5Lst.get(j)).getEac146());
/* 688 */             acn5Batch.setEka014(((Acn5DTO)acn5Lst.get(j)).getEka014());
/* 689 */             acn5Batch.setError("璇ヤ紭鎶氫汉鍛樺凡褰曞叆,璇峰鏍?");
/* 690 */             batchList.add(acn5Batch);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/*     */              }
/*     */           
/*     */           else
/*     */           
/*     */           { 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 728 */             Acn5 acn5 = new Acn5();
/* 729 */             eventDto.setAaz309("ACN5");
/* 730 */             Long aaz308 = null;
/*     */             try {
/* 732 */               aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 733 */             } catch (Exception e) {
/* 734 */               throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */             } 
/* 736 */             Long aac001 = ((Acn5DTO)acn5Lst.get(j)).getAac001();
/* 737 */             acn5.setAaz308(aaz308);
/* 738 */             acn5.setAac001(aac001);
/* 739 */             if (((Acn5DTO)acn5Lst.get(j)).getAae140() != "" && !((Acn5DTO)acn5Lst.get(j)).getAae140().equals("")) {
/* 740 */               acn5.setAae140(((Acn5DTO)acn5Lst.get(j)).getAae140());
/*     */             } else {
/* 742 */               acn5.setAae140("");
/*     */             } 
/* 744 */             if (((Acn5DTO)acn5Lst.get(j)).getEae020() != "" && !((Acn5DTO)acn5Lst.get(j)).getEae020().equals("")) {
/* 745 */               acn5.setEae020(((Acn5DTO)acn5Lst.get(j)).getEae020());
/*     */             } else {
/* 747 */               acn5.setEae020("");
/*     */             } 
/* 749 */             if (((Acn5DTO)acn5Lst.get(j)).getAaz001() != null) {
/* 750 */               acn5.setAaz001(Long.valueOf(((Acn5DTO)acn5Lst.get(j)).getAaz001().longValue()));
/*     */             } else {
/* 752 */               acn5.setAaz001(null);
/*     */             } 
/* 754 */             if (((Acn5DTO)acn5Lst.get(j)).getAab301() != "" && !((Acn5DTO)acn5Lst.get(j)).getAab301().equals("")) {
/* 755 */               acn5.setAab301(((Acn5DTO)acn5Lst.get(j)).getAab301());
/*     */             } else {
/* 757 */               acn5.setAab301("");
/*     */             } 
/* 759 */             if (((Acn5DTO)acn5Lst.get(j)).getEab009() != "" && !((Acn5DTO)acn5Lst.get(j)).getEab009().equals("")) {
/* 760 */               acn5.setEab009(((Acn5DTO)acn5Lst.get(j)).getEab009());
/*     */             } else {
/* 762 */               acn5.setEab009("");
/*     */             } 
/* 764 */             if (((Acn5DTO)acn5Lst.get(j)).getEab030() != "" && !((Acn5DTO)acn5Lst.get(j)).getEab030().equals("")) {
/* 765 */               acn5.setEab030(((Acn5DTO)acn5Lst.get(j)).getEab030());
/*     */             } else {
/* 767 */               acn5.setEab030("");
/*     */             } 
/* 769 */             if (((Acn5DTO)acn5Lst.get(j)).getAae006() != "" && !((Acn5DTO)acn5Lst.get(j)).getAae006().equals("")) {
/* 770 */               acn5.setAae006(((Acn5DTO)acn5Lst.get(j)).getAae006());
/*     */             } else {
/* 772 */               acn5.setAae006("");
/*     */             } 
/* 774 */             if (((Acn5DTO)acn5Lst.get(j)).getEac139() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac139().equals("")) {
/* 775 */               acn5.setEac139(((Acn5DTO)acn5Lst.get(j)).getEac139());
/*     */             } else {
/* 777 */               acn5.setEac139("");
/*     */             } 
/* 779 */             if (((Acn5DTO)acn5Lst.get(j)).getEac140() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac140().equals("")) {
/* 780 */               acn5.setEac140(((Acn5DTO)acn5Lst.get(j)).getEac140());
/*     */             } else {
/* 782 */               acn5.setEac140("");
/*     */             } 
/* 784 */             if (((Acn5DTO)acn5Lst.get(j)).getEac141() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac141().equals("")) {
/* 785 */               acn5.setEac141(((Acn5DTO)acn5Lst.get(j)).getEac141());
/*     */             } else {
/* 787 */               acn5.setEac141("");
/*     */             } 
/* 789 */             if (((Acn5DTO)acn5Lst.get(j)).getEac142() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac142().equals("")) {
/* 790 */               acn5.setEac142(((Acn5DTO)acn5Lst.get(j)).getEac142());
/*     */             } else {
/* 792 */               acn5.setEac142("");
/*     */             } 
/* 794 */             if (((Acn5DTO)acn5Lst.get(j)).getEac143() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac143().equals("")) {
/* 795 */               acn5.setEac143(((Acn5DTO)acn5Lst.get(j)).getEac143());
/*     */             } else {
/* 797 */               acn5.setEac143("");
/*     */             } 
/* 799 */             if (((Acn5DTO)acn5Lst.get(j)).getEac144() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac144().equals("")) {
/* 800 */               acn5.setEac144(((Acn5DTO)acn5Lst.get(j)).getEac144());
/*     */             } else {
/* 802 */               acn5.setEac144("");
/*     */             } 
/* 804 */             if (((Acn5DTO)acn5Lst.get(j)).getEac146() != "" && !((Acn5DTO)acn5Lst.get(j)).getEac146().equals("")) {
/* 805 */               acn5.setEac146(((Acn5DTO)acn5Lst.get(j)).getEac146());
/*     */             } else {
/* 807 */               acn5.setEac146("");
/*     */             } 
/* 809 */             if (((Acn5DTO)acn5Lst.get(j)).getEka014() != "" && !((Acn5DTO)acn5Lst.get(j)).getEka014().equals("")) {
/* 810 */               acn5.setEka014(((Acn5DTO)acn5Lst.get(j)).getEka014());
/*     */             } else {
/* 812 */               acn5.setEka014("");
/*     */             } 
/* 814 */             if (((Acn5DTO)acn5Lst.get(j)).getAae030() != null && !((Acn5DTO)acn5Lst.get(j)).getAae030().equals("")) {
/* 815 */               acn5.setAae030(Long.valueOf(((Acn5DTO)acn5Lst.get(j)).getAae030().longValue()));
/*     */             }
/* 817 */             if (((Acn5DTO)acn5Lst.get(j)).getAae031() != null && !((Acn5DTO)acn5Lst.get(j)).getAae031().equals("")) {
/* 818 */               acn5.setAae031(Long.valueOf(((Acn5DTO)acn5Lst.get(j)).getAae031().longValue()));
/*     */             }
/* 820 */             acn5.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 821 */             acn5.setAae036(HBUtil.getSysdate());
/* 822 */             sess.save(acn5);
/* 823 */             eCount = Long.valueOf(eCount.longValue() + 1L); } 
/* 824 */         } catch (Exception e) {
/* 825 */           acn5Batch.setCheck(((Acn5DTO)acn5Lst.get(j)).getCheck());
/* 826 */           acn5Batch.setAac003(((Acn5DTO)acn5Lst.get(j)).getAac003());
/* 827 */           acn5Batch.setAae135(((Acn5DTO)acn5Lst.get(j)).getAae135());
/* 828 */           acn5Batch.setAac001(((Acn5DTO)acn5Lst.get(j)).getAac001());
/* 829 */           acn5Batch.setAae030(((Acn5DTO)acn5Lst.get(j)).getAae030());
/* 830 */           acn5Batch.setAae031(((Acn5DTO)acn5Lst.get(j)).getAae031());
/* 831 */           acn5Batch.setAaz001(((Acn5DTO)acn5Lst.get(j)).getAaz001());
/* 832 */           acn5Batch.setAae140(((Acn5DTO)acn5Lst.get(j)).getAae140());
/* 833 */           acn5Batch.setEae020(((Acn5DTO)acn5Lst.get(j)).getEae020());
/* 834 */           acn5Batch.setAab301(((Acn5DTO)acn5Lst.get(j)).getAab301());
/* 835 */           acn5Batch.setEab009(((Acn5DTO)acn5Lst.get(j)).getEab009());
/* 836 */           acn5Batch.setEab030(((Acn5DTO)acn5Lst.get(j)).getEab030());
/* 837 */           acn5Batch.setAae006(((Acn5DTO)acn5Lst.get(j)).getAae006());
/* 838 */           acn5Batch.setEac139(((Acn5DTO)acn5Lst.get(j)).getEac139());
/* 839 */           acn5Batch.setEac140(((Acn5DTO)acn5Lst.get(j)).getEac140());
/* 840 */           acn5Batch.setEac141(((Acn5DTO)acn5Lst.get(j)).getEac141());
/* 841 */           acn5Batch.setEac142(((Acn5DTO)acn5Lst.get(j)).getEac142());
/* 842 */           acn5Batch.setEac143(((Acn5DTO)acn5Lst.get(j)).getEac143());
/* 843 */           acn5Batch.setEac144(((Acn5DTO)acn5Lst.get(j)).getEac144());
/* 844 */           acn5Batch.setEac146(((Acn5DTO)acn5Lst.get(j)).getEac146());
/* 845 */           acn5Batch.setEka014(((Acn5DTO)acn5Lst.get(j)).getEka014());
/* 846 */           acn5Batch.setError(e.toString());
/* 847 */           batchList.add(acn5Batch);
/* 848 */           eError = String.valueOf(eError) + "\n濮撳悕:<" + ((Acn5DTO)acn5Lst.get(j)).getAac003() + ">韬唤璇?<" + ((Acn5DTO)acn5Lst.get(j)).getAae135() + ">\n  閿欒淇℃伅:" + e.toString();
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 853 */     if (eCount.longValue() == 0L) {
/* 854 */       throw new AppException("瀵煎叆鏁版嵁0鏉?璇锋鏌ュ鍏ユ暟鎹敊璇俊鎭?" + eError);
/*     */     }
/* 856 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void auditACN5(Long aaz308) throws AppException {
/* 861 */     HBSession session = HBUtil.getHBSession();
/* 862 */     Acn5 acn5 = (Acn5)session.load(Acn5.class, aaz308);
/* 863 */     Acn4 acn4 = new Acn4();
/* 864 */     CopyEventBeanExtends.copy(acn5, acn4);
/* 865 */     acn4.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 866 */     acn4.setAae015(HBUtil.getSysdate());
/* 867 */     session.save(acn4);
/* 868 */     session.delete(acn5);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\SpecialCareEntryBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.civilmedical.civilthreenoorholder;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.civilmedical.entity.Hkm1;
/*     */ import com.insigma.siis.local.business.civilmedical.entity.Hkm1t;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmedical.civilthreenoorholder.CivilThreeNoOrHolderDTO;
/*     */ import com.insigma.siis.local.module.civilmedical.civilthreenoorholder.Hkm1DTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilThreeNoOrHolderBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Hkm1DTO> checkInsureInfo(String hkm1tData, String aae030) throws AppException {
/*  43 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  44 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  45 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/*  46 */     Long nDate = Long.valueOf(Long.parseLong(sdf.format(HBUtil.getSysdate())));
/*  47 */     List<Hkm1DTO> batchList = new ArrayList<Hkm1DTO>();
/*  48 */     JSONArray hkm1tList = JSONArray.fromObject(hkm1tData);
/*  49 */     for (int i = 0; i < hkm1tList.size(); i++) {
/*  50 */       JSONObject jObj = hkm1tList.getJSONObject(i);
/*  51 */       boolean checked = jObj.getBoolean("check");
/*  52 */       if (checked) {
/*     */         
/*  54 */         Hkm1DTO dto = new Hkm1DTO();
/*  55 */         StringBuffer error = new StringBuffer();
/*  56 */         dto.setCheck(Boolean.valueOf(true));
/*  57 */         if (jObj.containsKey("aab301")) {
/*  58 */           dto.setAab301(jObj.getString("aab301"));
/*  59 */           String sCount = getValue(dto.getAab301(), "AAB301");
/*  60 */           if (sCount.equals("0")) {
/*  61 */             error.append("鍖虹骇琛屾斂鍖哄垝浠ｇ爜鍊?" + dto.getAab301() + ">涓嶅瓨鍦?");
/*  62 */             dto.setCheck(Boolean.valueOf(false));
/*  63 */             dto.setError(error.toString());
/*  64 */             batchList.add(dto); continue;
/*     */           } 
/*  66 */           if (sCount.equals("1")) {
/*  67 */             String aab301 = dto.getAab301();
/*  68 */             if (!aab301.equals("330402") && !aab301.equals("330403") && !aab301.equals("330411") && !aab301.equals("330404")) {
/*  69 */               error.append("鍖虹骇琛屾斂鍖哄垝浠ｇ爜鍊?" + dto.getAab301() + ">涓嶅湪鏈夋晥鑼冨洿鍐?");
/*  70 */               dto.setCheck(Boolean.valueOf(false));
/*  71 */               dto.setError(error.toString());
/*  72 */               batchList.add(dto);
/*     */               continue;
/*     */             } 
/*     */           } else {
/*  76 */             error.append("鍖虹骇琛屾斂鍖哄垝浠ｇ爜鍊?" + dto.getAab301() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/*  77 */             dto.setCheck(Boolean.valueOf(false));
/*  78 */             dto.setError(error.toString());
/*  79 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/*  83 */           dto.setAab301(null);
/*     */         } 
/*  85 */         if (jObj.containsKey("eab009")) {
/*  86 */           dto.setEab009(jObj.getString("eab009"));
/*  87 */           String sCount = getValue(dto.getEab009(), "EAB009");
/*  88 */           if (sCount.equals("0")) {
/*  89 */             error.append("闀囩骇琛屾斂鍖哄垝浠ｇ爜鍊?" + dto.getEab009() + ">涓嶅瓨鍦?");
/*  90 */             dto.setCheck(Boolean.valueOf(false));
/*  91 */             dto.setError(error.toString());
/*  92 */             batchList.add(dto); continue;
/*     */           } 
/*  94 */           if (!sCount.equals("1")) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 104 */             error.append("闀囩骇琛屾斂鍖哄垝浠ｇ爜鍊?" + dto.getEab009() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 105 */             dto.setCheck(Boolean.valueOf(false));
/* 106 */             dto.setError(error.toString());
/* 107 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*     */         } else {
/* 111 */           dto.setEab009(null);
/*     */         } 
/* 113 */         if (jObj.containsKey("eab030")) {
/* 114 */           dto.setEab030(jObj.getString("eab030"));
/*     */         } else {
/* 116 */           dto.setEab030(null);
/*     */         } 
/*     */         
/* 119 */         if (jObj.containsKey("aac003")) {
/* 120 */           dto.setAac003(jObj.getString("aac003"));
/*     */         } else {
/* 122 */           error.append("濮撳悕涓嶈兘涓虹┖!");
/* 123 */           dto.setCheck(Boolean.valueOf(false));
/* 124 */           dto.setError(error.toString());
/* 125 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 128 */         if (jObj.containsKey("aae135")) {
/* 129 */           dto.setAae135(jObj.getString("aae135"));
/*     */         } else {
/* 131 */           error.append("韬唤璇佷笉鑳戒负绌?");
/* 132 */           dto.setCheck(Boolean.valueOf(false));
/* 133 */           dto.setError(error.toString());
/* 134 */           batchList.add(dto);
/*     */           
/*     */           continue;
/*     */         } 
/* 138 */         if (jObj.containsKey("aae135")) {
/* 139 */           dto.setAae135(jObj.getString("aae135"));
/*     */         } else {
/* 141 */           error.append("韬唤璇佷笉鑳戒负绌?");
/* 142 */           dto.setCheck(Boolean.valueOf(false));
/* 143 */           dto.setError(error.toString());
/* 144 */           batchList.add(dto);
/*     */           continue;
/*     */         } 
/* 147 */         if (jObj.containsKey("hkc326"))
/* 148 */         { dto.setHkc326(jObj.getString("hkc326"));
/* 149 */           String sCount = getValue(dto.getHkc326(), "HKC326");
/* 150 */           if (sCount.equals("0"))
/* 151 */           { error.append("鏁戝姪澶х被浠ｇ爜鍊?" + dto.getHkc326() + ">涓嶅瓨鍦?");
/* 152 */             dto.setCheck(Boolean.valueOf(false));
/* 153 */             dto.setError(error.toString());
/* 154 */             batchList.add(dto); }
/*     */           else
/* 156 */           { if (sCount.equals("1")) {
/* 157 */               if (dto.getHkc326().equals("4")) {
/* 158 */                 dto.setEka014("13");
/*     */               } else {
/* 160 */                 dto.setEka014("09");
/*     */               } 
/*     */             } else {
/* 163 */               error.append("鏁戝姪澶х被浠ｇ爜鍊?" + dto.getHkc326() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 164 */               dto.setCheck(Boolean.valueOf(false));
/* 165 */               dto.setError(error.toString());
/* 166 */               batchList.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */               
/*     */               continue;
/*     */             } 
/*     */ 
/*     */ 
/*     */             
/* 176 */             if (jObj.containsKey("hkc327"))
/* 177 */             { dto.setHkc327(jObj.getString("hkc327"));
/* 178 */               sCount = getValue(dto.getHkc327(), "HKC327");
/* 179 */               if (sCount.equals("0"))
/* 180 */               { error.append("鏁戝姪灏忕被浠ｇ爜鍊?" + dto.getHkc327() + ">涓嶅瓨鍦?");
/* 181 */                 dto.setCheck(Boolean.valueOf(false));
/* 182 */                 dto.setError(error.toString());
/* 183 */                 batchList.add(dto); }
/*     */               
/* 185 */               else if (!sCount.equals("1"))
/*     */               
/*     */               { 
/* 188 */                 error.append("鏁戝姪灏忕被浠ｇ爜鍊?" + dto.getHkc327() + ">鍦ㄤ唬鐮佽〃涓瓨鍦ㄥ鏉¤褰?");
/* 189 */                 dto.setCheck(Boolean.valueOf(false));
/* 190 */                 dto.setError(error.toString());
/* 191 */                 batchList.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/*     */                  }
/*     */               
/* 201 */               else if (jObj.containsKey("hkc329"))
/*     */               { 
/* 203 */                 try { dto.setHkc329(Double.valueOf(jObj.getString("hkc329")));
/* 204 */                   int NUMBER_COUNT = 2;
/* 205 */                   String line = dto.getHkc329().toString();
/* 206 */                   int length = line.length() - line.lastIndexOf(".") - 1;
/*     */                   
/* 208 */                   if (length > NUMBER_COUNT)
/* 209 */                   { error.append("鎶ラ攢姣斾緥灏忔暟瓒呰繃" + NUMBER_COUNT + "浣?");
/* 210 */                     dto.setCheck(Boolean.valueOf(false));
/* 211 */                     dto.setError(error.toString());
/* 212 */                     batchList.add(dto);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                     
/*     */                      }
/*     */                   
/* 232 */                   else if (!dto.getEka014().equals("09") && !dto.getEka014().equals("13"))
/*     */                   
/*     */                   { 
/* 235 */                     error.append("鍖讳繚鏀粯绫诲瀷涓嶆纭?姘戞斂:<09>锛屾畫鑱?<13>!");
/* 236 */                     dto.setCheck(Boolean.valueOf(false));
/* 237 */                     dto.setError(error.toString());
/* 238 */                     batchList.add(dto); }
/*     */                   else
/*     */                   
/* 241 */                   { String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 242 */                     if (aae135.equalsIgnoreCase("Error"))
/* 243 */                     { error.append("韬唤璇佹牸寮忎笉瀵?");
/* 244 */                       dto.setCheck(Boolean.valueOf(false));
/* 245 */                       dto.setError(error.toString());
/* 246 */                       batchList.add(dto); }
/*     */                     else
/*     */                     
/* 249 */                     { dto.setAae135(aae135);
/*     */ 
/*     */                       
/* 252 */                       List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(aae135);
/* 253 */                       if (ac01Lst != null && !ac01Lst.isEmpty() && ac01Lst.size() > 1)
/* 254 */                       { dto.setCheck(Boolean.valueOf(false));
/* 255 */                         dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 256 */                         batchList.add(dto); }
/*     */                       
/* 258 */                       else if (ac01Lst == null || ac01Lst.isEmpty())
/* 259 */                       { error.append("濮撳悕:<" + dto.getAac003() + ">韬唤璇?<" + dto.getAae135() + ">鍦ㄧ郴缁熶腑涓嶅瓨鍦?");
/* 260 */                         dto.setCheck(Boolean.valueOf(false));
/* 261 */                         dto.setError(error.toString());
/* 262 */                         batchList.add(dto); }
/*     */                       else
/*     */                       
/* 265 */                       { dto.setEac001(((Ac01)ac01Lst.get(0)).getEac001());
/* 266 */                         dto.setAac001(((Ac01)ac01Lst.get(0)).getAac001());
/* 267 */                         if (!((Ac01)ac01Lst.get(0)).getAac003().equals(dto.getAac003()))
/* 268 */                         { error.append("濮撳悕<" + dto.getAac003() + ">涓庣郴缁熷鍚?" + ((Ac01)ac01Lst.get(0)).getAac003() + ">涓嶄竴鑷?");
/* 269 */                           dto.setCheck(Boolean.valueOf(false));
/* 270 */                           dto.setError(error.toString());
/* 271 */                           batchList.add(dto); }
/*     */                         
/*     */                         else
/*     */                         
/* 275 */                         { dto.setAae030(nDate.toString());
/* 276 */                           batchList.add(dto); }  }  }  }  } catch (NumberFormatException ex) { error.append("鎶ラ攢姣斾緥涓嶆槸鏁板瓧!"); dto.setCheck(Boolean.valueOf(false)); dto.setError(error.toString()); batchList.add(dto); }  } else { error.append("鎶ラ攢姣斾緥涓嶈兘涓虹┖!"); dto.setCheck(Boolean.valueOf(false)); dto.setError(error.toString()); batchList.add(dto); }  } else { error.append("鏁戝姪灏忕被涓嶈兘涓虹┖!"); dto.setCheck(Boolean.valueOf(false)); dto.setError(error.toString()); batchList.add(dto); }  }  } else { error.append("鏁戝姪澶х被涓嶈兘涓虹┖!"); dto.setCheck(Boolean.valueOf(false)); dto.setError(error.toString()); batchList.add(dto); }
/*     */       
/*     */       }  continue;
/* 279 */     }  return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getValue(String aaa102, String aaa100) throws AppException {
/* 284 */     HBSession sess = HBUtil.getHBSession();
/* 285 */     CommonQueryBS query = new CommonQueryBS();
/*     */ 
/*     */     
/* 288 */     Long nCount = Long.valueOf(0L);
/* 289 */     String aaa103 = "";
/* 290 */     query.setConnection(sess.connection());
/* 291 */     String sql = "select a.aaa103 from v_aa10 a where a.aaa100 = '" + 
/* 292 */       aaa100 + "' and a.aaa102 = '" + aaa102 + "'";
/* 293 */     query.setQuerySQL(sql);
/* 294 */     Vector<?> vector = query.query();
/* 295 */     Iterator<?> iterator = vector.iterator();
/* 296 */     if (iterator != null)
/*     */     {
/* 298 */       while (iterator.hasNext()) {
/* 299 */         if (nCount.longValue() > 1L) {
/* 300 */           return nCount.toString();
/*     */         }
/* 302 */         HashMap tmp = (HashMap)iterator.next();
/* 303 */         aaa103 = tmp.get("aaa103").toString();
/* 304 */         nCount = Long.valueOf(nCount.longValue() + 1L);
/*     */       } 
/*     */     }
/*     */     
/* 308 */     return nCount.toString();
/*     */   }
/*     */   
/*     */   public String checkDouble(String ckNum) throws AppException {
/* 312 */     int NUMBER_COUNT = 2;
/* 313 */     String line = ckNum;
/*     */     
/* 315 */     if (line.startsWith("0") || line.endsWith(".")) {
/* 316 */       System.out.println("浣犺緭鍏ョ殑鏁版嵁鏍煎紡涓嶆纭紒");
/*     */     } else {
/*     */       
/*     */       try {
/* 320 */         Double.valueOf(line);
/* 321 */         int length = line.length() - line.lastIndexOf(".") - 1;
/*     */         
/* 323 */         if (length > NUMBER_COUNT) {
/* 324 */           System.out.println("灏忔暟鐐硅秴杩? + NUMBER_COUNT + "浣?");
/*     */         } else {
/* 326 */           System.out.println("杈撳叆姝ｇ‘锛?);
/*     */         } 
/* 328 */       } catch (NumberFormatException ex) {
/* 329 */         System.out.println("浣犺緭鍏ョ殑鏁版嵁涓嶆槸鏁板瓧锛?);
/*     */       } 
/*     */     } 
/* 332 */     return "";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Hkm1DTO> save(CivilThreeNoOrHolderDTO dto) throws AppException {
/* 340 */     HBSession sess = HBUtil.getHBSession();
/* 341 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 342 */     eventDto.setAaz002(dto.getAaz002());
/* 343 */     List<Hkm1DTO> hkm1tLst = new ArrayList<Hkm1DTO>();
/* 344 */     List<Hkm1DTO> batchList = new ArrayList<Hkm1DTO>();
/* 345 */     JSONArray jList = JSONArray.fromObject(dto.getHkm1Data());
/* 346 */     for (int i = 0; i < jList.size(); i++) {
/* 347 */       JSONObject jo = jList.getJSONObject(i);
/* 348 */       boolean checked = jo.getBoolean("check");
/* 349 */       Hkm1DTO hkm1tBatch = new Hkm1DTO();
/* 350 */       if (checked) {
/* 351 */         Hkm1DTO hkm1t = new Hkm1DTO();
/* 352 */         if (jo.containsKey("error"))
/* 353 */         { if (!jo.getString("error").equals(""))
/* 354 */           { hkm1tBatch.setCheck(Boolean.valueOf(jo.getBoolean("check")));
/* 355 */             hkm1tBatch.setAac003(jo.getString("aac003"));
/* 356 */             hkm1tBatch.setAae135(jo.getString("aae135"));
/* 357 */             hkm1tBatch.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 358 */             hkm1tBatch.setAab301(jo.getString("aab301"));
/* 359 */             hkm1tBatch.setEab009(jo.getString("eab009"));
/* 360 */             hkm1tBatch.setEab030(jo.getString("eab030"));
/* 361 */             hkm1tBatch.setAae030(jo.getString("aae030"));
/* 362 */             hkm1tBatch.setHkc326(jo.getString("hkc326"));
/* 363 */             hkm1tBatch.setHkc327(jo.getString("hkc327"));
/* 364 */             hkm1tBatch.setHkc328(jo.getString("hkc328"));
/* 365 */             hkm1tBatch.setHkc329(Double.valueOf(jo.getDouble("hkc329")));
/* 366 */             hkm1tBatch.setEka014(jo.getString("eka014"));
/* 367 */             hkm1tBatch.setError(jo.getString("error"));
/* 368 */             batchList.add(hkm1tBatch); }
/*     */           else
/*     */           
/* 371 */           { hkm1t.setError(jo.getString("error"));
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 376 */             hkm1t.setCheck(Boolean.valueOf(jo.getBoolean("check")));
/* 377 */             hkm1t.setAac003(jo.getString("aac003"));
/* 378 */             hkm1t.setAae135(jo.getString("aae135")); }  } else { hkm1t.setError(""); hkm1t.setCheck(Boolean.valueOf(jo.getBoolean("check"))); hkm1t.setAac003(jo.getString("aac003")); hkm1t.setAae135(jo.getString("aae135"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 474 */         hkm1tBatch.setCheck(Boolean.valueOf(jo.getBoolean("check")));
/* 475 */         hkm1tBatch.setAac003(jo.getString("aac003"));
/* 476 */         hkm1tBatch.setAae135(jo.getString("aae135"));
/* 477 */         hkm1tBatch.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 478 */         hkm1tBatch.setAab301(jo.getString("aab301"));
/* 479 */         hkm1tBatch.setEab009(jo.getString("eab009"));
/* 480 */         hkm1tBatch.setEab030(jo.getString("eab030"));
/* 481 */         hkm1tBatch.setAae030(jo.getString("aae030"));
/* 482 */         hkm1tBatch.setHkc326(jo.getString("hkc326"));
/* 483 */         hkm1tBatch.setHkc327(jo.getString("hkc327"));
/* 484 */         hkm1tBatch.setHkc328(jo.getString("hkc328"));
/* 485 */         hkm1tBatch.setHkc329(Double.valueOf(jo.getDouble("hkc329")));
/* 486 */         hkm1tBatch.setEka014(jo.getString("eka014"));
/* 487 */         if (jo.containsKey("error")) {
/* 488 */           hkm1tBatch.setError(jo.getString("error"));
/*     */         } else {
/* 490 */           hkm1tBatch.setError("娌℃湁閫変腑璇ュ垪!");
/*     */         } 
/* 492 */         batchList.add(hkm1tBatch);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 497 */     Long eCount = Long.valueOf(0L);
/* 498 */     String eError = "";
/* 499 */     for (int j = 0; j < hkm1tLst.size(); j++) {
/* 500 */       Hkm1DTO hkm1tBatch = new Hkm1DTO();
/* 501 */       if (((Hkm1DTO)hkm1tLst.get(j)).getCheck().booleanValue()) {
/*     */         try {
/* 503 */           Query queryHkm1 = HBUtil.getHBSession().createQuery("from Hkm1 where aac001=:aac001 and hkc326=:hkc326 and hkc327=:hkc327");
/* 504 */           queryHkm1.setLong("aac001", ((Hkm1DTO)hkm1tLst.get(j)).getAac001().longValue());
/* 505 */           queryHkm1.setString("hkc326", ((Hkm1DTO)hkm1tLst.get(j)).getHkc326());
/* 506 */           queryHkm1.setString("hkc327", ((Hkm1DTO)hkm1tLst.get(j)).getHkc327());
/* 507 */           List<Hkm1> hkm1LstNow = queryHkm1.list();
/* 508 */           if (hkm1LstNow != null) hkm1LstNow.isEmpty();
/*     */ 
/*     */ 
/*     */           
/* 512 */           Query queryHkm1t = HBUtil.getHBSession().createQuery("from Hkm1t where aac001=:aac001 and hkc326=:hkc326 and hkc327=:hkc327");
/* 513 */           queryHkm1t.setLong("aac001", ((Hkm1DTO)hkm1tLst.get(j)).getAac001().longValue());
/* 514 */           queryHkm1t.setString("hkc326", ((Hkm1DTO)hkm1tLst.get(j)).getHkc326());
/* 515 */           queryHkm1t.setString("hkc327", ((Hkm1DTO)hkm1tLst.get(j)).getHkc327());
/* 516 */           List<Hkm1t> hkm1tLstNow = queryHkm1t.list();
/* 517 */           if (hkm1tLstNow != null) hkm1tLstNow.isEmpty();
/*     */ 
/*     */ 
/*     */           
/* 521 */           Hkm1t hkm1t = new Hkm1t();
/* 522 */           eventDto.setAaz309("HKM1T");
/* 523 */           Long aaz308 = null;
/*     */           try {
/* 525 */             aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 526 */           } catch (Exception e) {
/* 527 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 529 */           Long aac001 = ((Hkm1DTO)hkm1tLst.get(j)).getAac001();
/* 530 */           hkm1t.setAaz308(aaz308);
/* 531 */           hkm1t.setAac001(aac001);
/* 532 */           hkm1t.setAae140("");
/* 533 */           hkm1t.setEae020("");
/*     */           
/* 535 */           if (((Hkm1DTO)hkm1tLst.get(j)).getAab301() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getAab301().equals("")) {
/* 536 */             hkm1t.setAab301(((Hkm1DTO)hkm1tLst.get(j)).getAab301());
/*     */           }
/* 538 */           if (((Hkm1DTO)hkm1tLst.get(j)).getEab009() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getEab009().equals("")) {
/* 539 */             hkm1t.setEab009(((Hkm1DTO)hkm1tLst.get(j)).getEab009());
/*     */           }
/* 541 */           if (((Hkm1DTO)hkm1tLst.get(j)).getEab030() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getEab030().equals("")) {
/* 542 */             hkm1t.setEab030(((Hkm1DTO)hkm1tLst.get(j)).getEab030());
/*     */           }
/*     */           
/* 545 */           if (((Hkm1DTO)hkm1tLst.get(j)).getHkc326() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getHkc326().equals("")) {
/* 546 */             hkm1t.setHkc326(((Hkm1DTO)hkm1tLst.get(j)).getHkc326());
/*     */           }
/* 548 */           if (((Hkm1DTO)hkm1tLst.get(j)).getHkc327() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getHkc327().equals("")) {
/* 549 */             hkm1t.setHkc327(((Hkm1DTO)hkm1tLst.get(j)).getHkc327());
/*     */           }
/* 551 */           if (((Hkm1DTO)hkm1tLst.get(j)).getAae030() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getAae030().equals("")) {
/* 552 */             hkm1t.setAae030(Long.valueOf(((Hkm1DTO)hkm1tLst.get(j)).getAae030()));
/*     */           }
/* 554 */           if (((Hkm1DTO)hkm1tLst.get(j)).getAae031() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getAae031().equals("")) {
/* 555 */             hkm1t.setAae031(Long.valueOf(((Hkm1DTO)hkm1tLst.get(j)).getAae031()));
/*     */           }
/* 557 */           if (((Hkm1DTO)hkm1tLst.get(j)).getHkc328() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getHkc328().equals("")) {
/* 558 */             hkm1t.setHkc328(((Hkm1DTO)hkm1tLst.get(j)).getHkc328());
/*     */           }
/* 560 */           if (((Hkm1DTO)hkm1tLst.get(j)).getHkc329() != null && !((Hkm1DTO)hkm1tLst.get(j)).getHkc329().equals(Double.valueOf(Double.parseDouble("0.00")))) {
/* 561 */             hkm1t.setHkc329(((Hkm1DTO)hkm1tLst.get(j)).getHkc329());
/*     */           }
/* 563 */           if (((Hkm1DTO)hkm1tLst.get(j)).getEka014() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getEka014().equals("")) {
/* 564 */             hkm1t.setEka014(((Hkm1DTO)hkm1tLst.get(j)).getEka014());
/*     */           }
/* 566 */           hkm1t.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 567 */           hkm1t.setAae036(HBUtil.getSysdate());
/* 568 */           sess.save(hkm1t);
/* 569 */           eCount = Long.valueOf(eCount.longValue() + 1L);
/* 570 */         } catch (Exception e) {
/* 571 */           hkm1tBatch.setCheck(((Hkm1DTO)hkm1tLst.get(j)).getCheck());
/* 572 */           hkm1tBatch.setAac003(((Hkm1DTO)hkm1tLst.get(j)).getAac003());
/* 573 */           hkm1tBatch.setAae135(((Hkm1DTO)hkm1tLst.get(j)).getAae135());
/* 574 */           hkm1tBatch.setAac001(((Hkm1DTO)hkm1tLst.get(j)).getAac001());
/* 575 */           hkm1tBatch.setAab301(((Hkm1DTO)hkm1tLst.get(j)).getAab301());
/* 576 */           hkm1tBatch.setEab009(((Hkm1DTO)hkm1tLst.get(j)).getEab009());
/* 577 */           hkm1tBatch.setEab030(((Hkm1DTO)hkm1tLst.get(j)).getEab030());
/* 578 */           hkm1tBatch.setAae030(((Hkm1DTO)hkm1tLst.get(j)).getAae030());
/* 579 */           hkm1tBatch.setHkc326(((Hkm1DTO)hkm1tLst.get(j)).getHkc326());
/* 580 */           hkm1tBatch.setHkc327(((Hkm1DTO)hkm1tLst.get(j)).getHkc327());
/* 581 */           hkm1tBatch.setHkc328(((Hkm1DTO)hkm1tLst.get(j)).getHkc328());
/* 582 */           hkm1tBatch.setHkc329(((Hkm1DTO)hkm1tLst.get(j)).getHkc329());
/* 583 */           hkm1tBatch.setEka014(((Hkm1DTO)hkm1tLst.get(j)).getEka014());
/* 584 */           hkm1tBatch.setError(e.toString());
/* 585 */           batchList.add(hkm1tBatch);
/* 586 */           eError = String.valueOf(eError) + "\n濮撳悕:<" + ((Hkm1DTO)hkm1tLst.get(j)).getAac003() + ">韬唤璇?<" + ((Hkm1DTO)hkm1tLst.get(j)).getAae135() + ">\n  閿欒淇℃伅:" + e.toString();
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 591 */     if (eCount.longValue() == 0L) {
/* 592 */       throw new AppException("瀵煎叆鏁版嵁0鏉?璇锋鏌ュ鍏ユ暟鎹敊璇俊鎭?" + eError);
/*     */     }
/* 594 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void auditHKM1T(Long aaz308) throws AppException {
/* 599 */     HBSession session = HBUtil.getHBSession();
/* 600 */     Hkm1t hkm1t = (Hkm1t)session.load(Hkm1t.class, aaz308);
/* 601 */     Hkm1 hkm1 = new Hkm1();
/* 602 */     CopyEventBeanExtends.copy(hkm1t, hkm1);
/* 603 */     hkm1.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 604 */     hkm1.setAae015(HBUtil.getSysdate());
/* 605 */     session.save(hkm1);
/* 606 */     session.delete(hkm1t);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmedical\civilthreenoorholder\CivilThreeNoOrHolderBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

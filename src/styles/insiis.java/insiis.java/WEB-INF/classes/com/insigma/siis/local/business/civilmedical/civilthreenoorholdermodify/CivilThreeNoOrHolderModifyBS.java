/*     */ package WEB.com.insigma.siis.local.business.civilmedical.civilthreenoorholdermodify;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.civilmedical.entity.Hkm1;
/*     */ import com.insigma.siis.local.business.civilmedical.entity.Hkm1t;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.civilmedical.civilthreenoorholdermodify.CivilThreeNoOrHolderModifyDTO;
/*     */ import com.insigma.siis.local.module.civilmedical.civilthreenoorholdermodify.Hkm1DTO;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilThreeNoOrHolderModifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Hkm1DTO> getPersonnelInfos(Long aac001) throws AppException {
/*  33 */     List<Hkm1DTO> hkm1List = new ArrayList<Hkm1DTO>();
/*     */     
/*  35 */     HBSession sess = HBUtil.getHBSession();
/*  36 */     CommonQueryBS query = new CommonQueryBS();
/*  37 */     Long nCount = Long.valueOf(0L);
/*  38 */     query.setConnection(sess.connection());
/*  39 */     String sql = "select a.aaz308,a.aac001,b.eac001,a.aab301,a.eab009,a.eab030,b.aae135,b.aac003,a.aae140,a.eae020,a.hkc326,a.hkc327,a.aae030,a.aae031,a.hkc328,a.hkc329,a.aae011,a.aae036,a.aae014,a.aae015,a.eka014 from hkm1 a,ac01 b where a.aac001=b.aac001 and a.aac001 = " + 
/*     */       
/*  41 */       aac001 + " order by a.aae030 desc";
/*  42 */     query.setQuerySQL(sql);
/*  43 */     Vector<?> vector = query.query();
/*  44 */     Iterator<?> iterator = vector.iterator();
/*  45 */     if (iterator != null)
/*     */     {
/*  47 */       while (iterator.hasNext()) {
/*     */         try {
/*  49 */           Hkm1DTO dto = new Hkm1DTO();
/*  50 */           HashMap tmp = (HashMap)iterator.next();
/*  51 */           dto.setCheck(Boolean.valueOf(true));
/*  52 */           dto.setAaz308(Long.valueOf(tmp.get("aaz308").toString()));
/*  53 */           dto.setAac001(Long.valueOf(tmp.get("aac001").toString()));
/*  54 */           dto.setAac003(tmp.get("aac003").toString());
/*  55 */           dto.setEac001(tmp.get("eac001").toString());
/*  56 */           dto.setAae135(tmp.get("aae135").toString());
/*     */           
/*  58 */           if (tmp.get("aab301") != null && !tmp.get("aab301").equals("")) {
/*  59 */             dto.setAab301(tmp.get("aab301").toString());
/*     */           } else {
/*  61 */             dto.setAab301("");
/*     */           } 
/*  63 */           if (tmp.get("eab009") != null && !tmp.get("eab009").equals("")) {
/*  64 */             dto.setEab009(tmp.get("eab009").toString());
/*     */           } else {
/*  66 */             dto.setEab009("");
/*     */           } 
/*  68 */           if (tmp.get("eab030") != null && !tmp.get("eab030").equals("")) {
/*  69 */             dto.setEab030(tmp.get("eab030").toString());
/*     */           } else {
/*  71 */             dto.setEab030("");
/*     */           } 
/*     */           
/*  74 */           if (tmp.get("aae140") != null && !tmp.get("aae140").equals("")) {
/*  75 */             dto.setAae140(tmp.get("aae140").toString());
/*     */           } else {
/*  77 */             dto.setAae140("");
/*     */           } 
/*  79 */           if (tmp.get("eae020") != null && !tmp.get("eae020").equals("")) {
/*  80 */             dto.setEae020(tmp.get("eae020").toString());
/*     */           } else {
/*  82 */             dto.setEae020("");
/*     */           } 
/*  84 */           if (tmp.get("hkc326") != null && !tmp.get("hkc326").equals("")) {
/*  85 */             dto.setHkc326(tmp.get("hkc326").toString());
/*     */           } else {
/*  87 */             dto.setHkc326("");
/*     */           } 
/*  89 */           if (tmp.get("hkc327") != null && !tmp.get("hkc327").equals("")) {
/*  90 */             dto.setHkc327(tmp.get("hkc327").toString());
/*     */           } else {
/*  92 */             dto.setHkc327("");
/*     */           } 
/*  94 */           if (tmp.get("aae030") != null && !tmp.get("aae030").equals("")) {
/*  95 */             dto.setAae030(tmp.get("aae030").toString());
/*     */           } else {
/*  97 */             dto.setAae030("");
/*     */           } 
/*  99 */           if (tmp.get("aae031") != null && !tmp.get("aae031").equals("")) {
/* 100 */             dto.setAae031(tmp.get("aae031").toString());
/*     */           } else {
/* 102 */             dto.setAae031("");
/*     */           } 
/* 104 */           if (tmp.get("hkc328") != null && !tmp.get("hkc328").equals("")) {
/* 105 */             dto.setHkc328(tmp.get("hkc328").toString());
/*     */           } else {
/* 107 */             dto.setHkc328("");
/*     */           } 
/* 109 */           if (tmp.get("hkc329") != null && !tmp.get("hkc329").equals("")) {
/* 110 */             dto.setHkc329(Double.valueOf(tmp.get("hkc329").toString()));
/*     */           } else {
/* 112 */             dto.setHkc329(null);
/*     */           } 
/* 114 */           if (tmp.get("aae011") != null && !tmp.get("aae011").equals("")) {
/* 115 */             dto.setAae011(tmp.get("aae011").toString());
/*     */           } else {
/* 117 */             dto.setAae011("");
/*     */           } 
/* 119 */           if (tmp.get("aae036") != null && !tmp.get("aae036").equals("")) {
/* 120 */             dto.setAae036(tmp.get("aae036").toString());
/*     */           } else {
/* 122 */             dto.setAae036(null);
/*     */           } 
/* 124 */           if (tmp.get("aae014") != null && !tmp.get("aae014").equals("")) {
/* 125 */             dto.setAae014(tmp.get("aae014").toString());
/*     */           } else {
/* 127 */             dto.setAae014("");
/*     */           } 
/* 129 */           if (tmp.get("aae015") != null && !tmp.get("aae015").equals("")) {
/* 130 */             dto.setAae015(tmp.get("aae015").toString());
/*     */           } else {
/* 132 */             dto.setAae015(null);
/*     */           } 
/* 134 */           if (tmp.get("eka014") != null && !tmp.get("eka014").equals("")) {
/* 135 */             dto.setEka014(tmp.get("eka014").toString());
/*     */           } else {
/* 137 */             dto.setEka014("");
/*     */           } 
/* 139 */           nCount = Long.valueOf(nCount.longValue() + 1L);
/* 140 */           hkm1List.add(dto);
/* 141 */         } catch (Exception e) {
/* 142 */           throw new AppException("鑾峰彇鍖荤枟鏁戝姪浜哄憳淇℃伅鍑洪敊!", e);
/*     */         } 
/*     */       } 
/*     */     }
/*     */     
/* 147 */     return hkm1List;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ac01> getBasicMess(Long aac001) throws AppException {
/* 152 */     HBSession sess = HBUtil.getHBSession();
/* 153 */     Query query = sess.createQuery("from Ac01 a where a.aac001=:aac001");
/* 154 */     query.setLong("aac001", aac001.longValue());
/* 155 */     List<Ac01> list = query.list();
/*     */     
/* 157 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkDate(List<Hkm1DTO> hkm1tLst) throws AppException {
/* 164 */     for (int i = 0; i < hkm1tLst.size() - 1; i++) {
/* 165 */       Long aae031i, hkc327i = Long.valueOf(Long.parseLong(((Hkm1DTO)hkm1tLst.get(i)).getHkc327()));
/* 166 */       Long aae030i = Long.valueOf(Long.parseLong(((Hkm1DTO)hkm1tLst.get(i)).getAae030()));
/*     */       
/* 168 */       if (((Hkm1DTO)hkm1tLst.get(i)).getAae031() != "" && !((Hkm1DTO)hkm1tLst.get(i)).getAae031().equals("")) {
/* 169 */         aae031i = Long.valueOf(Long.parseLong(((Hkm1DTO)hkm1tLst.get(i)).getAae031()));
/*     */       } else {
/* 171 */         aae031i = Long.valueOf(99991231L);
/*     */       } 
/* 173 */       int rowi = i + 1;
/* 174 */       for (int j = i + 1; j < hkm1tLst.size(); j++) {
/* 175 */         Long aae031j, hkc327j = Long.valueOf(Long.parseLong(((Hkm1DTO)hkm1tLst.get(j)).getHkc327()));
/* 176 */         Long aae030j = Long.valueOf(Long.parseLong(((Hkm1DTO)hkm1tLst.get(j)).getAae030()));
/*     */         
/* 178 */         if (((Hkm1DTO)hkm1tLst.get(j)).getAae031() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getAae031().equals("")) {
/* 179 */           aae031j = Long.valueOf(Long.parseLong(((Hkm1DTO)hkm1tLst.get(j)).getAae031()));
/*     */         } else {
/* 181 */           aae031j = Long.valueOf(99991231L);
/*     */         } 
/* 183 */         int rowj = j + 1;
/* 184 */         if (hkc327i == hkc327j && ((
/* 185 */           aae030i.longValue() <= aae030j.longValue() && aae030j.longValue() <= aae031i.longValue()) || (aae030i.longValue() <= aae031j.longValue() && aae031j.longValue() <= aae031i.longValue()) || (aae030j.longValue() <= aae030i.longValue() && aae031i.longValue() <= aae031j.longValue()))) {
/* 186 */           throw new AppException("绗? + rowi + "鏉℃湁鏁堟暟鎹笌绗? + rowj + "鏉℃湁鏁堟暟鎹椂闂撮噸鍙?璇锋鏌?");
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Hkm1DTO> save(CivilThreeNoOrHolderModifyDTO dto) throws AppException {
/* 196 */     HBSession sess = HBUtil.getHBSession();
/* 197 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 198 */     eventDto.setAaz002(dto.getAaz002());
/* 199 */     List<Hkm1DTO> hkm1tLst = new ArrayList<Hkm1DTO>();
/* 200 */     List<Hkm1DTO> batchList = new ArrayList<Hkm1DTO>();
/* 201 */     JSONArray jList = JSONArray.fromObject(dto.getHkm1Data());
/* 202 */     for (int i = 0; i < jList.size(); i++) {
/* 203 */       JSONObject jo = jList.getJSONObject(i);
/* 204 */       int nowI = i + 1;
/* 205 */       boolean checked = jo.getBoolean("check");
/* 206 */       Long aaz308 = Long.valueOf(jo.getLong("aaz308"));
/* 207 */       if (aaz308.longValue() != 0L) {
/* 208 */         checked = true;
/*     */       }
/* 210 */       Hkm1DTO hkm1tBatch = new Hkm1DTO();
/* 211 */       if (checked) {
/* 212 */         Hkm1DTO hkm1t = new Hkm1DTO();
/* 213 */         if (jo.containsKey("error"))
/* 214 */         { if (!jo.getString("error").equals(""))
/* 215 */           { hkm1tBatch.setCheck(Boolean.valueOf(jo.getBoolean("check")));
/* 216 */             hkm1tBatch.setAac003(jo.getString("aac003"));
/* 217 */             hkm1tBatch.setAae135(jo.getString("aae135"));
/* 218 */             hkm1tBatch.setAac001(Long.valueOf(jo.getLong("aac001")));
/* 219 */             hkm1tBatch.setAaz308(Long.valueOf(jo.getLong("aaz308")));
/*     */             
/* 221 */             hkm1tBatch.setAab301(jo.getString("aab301"));
/* 222 */             hkm1tBatch.setEab009(jo.getString("eab009"));
/* 223 */             hkm1tBatch.setEab030(jo.getString("eab030"));
/*     */             
/* 225 */             hkm1tBatch.setAae030(jo.getString("aae030"));
/* 226 */             hkm1tBatch.setHkc326(jo.getString("hkc326"));
/* 227 */             hkm1tBatch.setHkc327(jo.getString("hkc327"));
/* 228 */             hkm1tBatch.setHkc328(jo.getString("hkc328"));
/* 229 */             hkm1tBatch.setHkc329(Double.valueOf(jo.getDouble("hkc329")));
/* 230 */             hkm1tBatch.setEka014(jo.getString("eka014"));
/* 231 */             hkm1tBatch.setError(jo.getString("error"));
/* 232 */             batchList.add(hkm1tBatch); }
/*     */           else
/*     */           
/* 235 */           { hkm1t.setError(jo.getString("error"));
/*     */ 
/*     */ 
/*     */ 
/*     */             
/* 240 */             hkm1t.setCheck(Boolean.valueOf(checked));
/* 241 */             hkm1t.setAac003(jo.getString("aac003"));
/* 242 */             hkm1t.setAae135(jo.getString("aae135")); }  } else { hkm1t.setError(""); hkm1t.setCheck(Boolean.valueOf(checked)); hkm1t.setAac003(jo.getString("aac003")); hkm1t.setAae135(jo.getString("aae135")); }
/*     */       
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 375 */     checkDate(hkm1tLst);
/* 376 */     Long eCount = Long.valueOf(0L);
/* 377 */     String eError = "";
/* 378 */     for (int j = 0; j < hkm1tLst.size(); j++) {
/* 379 */       Hkm1DTO hkm1tBatch = new Hkm1DTO();
/* 380 */       if (((Hkm1DTO)hkm1tLst.get(j)).getCheck().booleanValue()) {
/*     */         try {
/* 382 */           Long hkc327; Query queryHkm1 = HBUtil.getHBSession().createQuery("from Hkm1 where aac001=:aac001 and hkc326=:hkc326 and hkc327=:hkc327");
/* 383 */           queryHkm1.setLong("aac001", ((Hkm1DTO)hkm1tLst.get(j)).getAac001().longValue());
/* 384 */           queryHkm1.setString("hkc326", ((Hkm1DTO)hkm1tLst.get(j)).getHkc326());
/* 385 */           queryHkm1.setString("hkc327", ((Hkm1DTO)hkm1tLst.get(j)).getHkc327());
/* 386 */           List<Hkm1> hkm1LstNow = queryHkm1.list();
/* 387 */           if (hkm1LstNow != null) hkm1LstNow.isEmpty();
/*     */ 
/*     */ 
/*     */           
/* 391 */           Query queryHkm1t = HBUtil.getHBSession().createQuery("from Hkm1t where aac001=:aac001 and hkc326=:hkc326 and hkc327=:hkc327");
/* 392 */           queryHkm1t.setLong("aac001", ((Hkm1DTO)hkm1tLst.get(j)).getAac001().longValue());
/* 393 */           queryHkm1t.setString("hkc326", ((Hkm1DTO)hkm1tLst.get(j)).getHkc326());
/* 394 */           queryHkm1t.setString("hkc327", ((Hkm1DTO)hkm1tLst.get(j)).getHkc327());
/* 395 */           List<Hkm1t> hkm1tLstNow = queryHkm1t.list();
/* 396 */           if (hkm1tLstNow != null) hkm1tLstNow.isEmpty();
/*     */ 
/*     */ 
/*     */           
/* 400 */           Long aaz308 = null;
/* 401 */           Hkm1t hkm1t = new Hkm1t();
/*     */ 
/*     */ 
/*     */           
/* 405 */           eventDto.setAaz309("HKM1T");
/*     */           try {
/* 407 */             hkc327 = BusinessLogBS.initializeBusEvent(eventDto);
/* 408 */           } catch (Exception e) {
/* 409 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/*     */           
/* 412 */           Long aac001 = ((Hkm1DTO)hkm1tLst.get(j)).getAac001();
/* 413 */           hkm1t.setAaz308(hkc327);
/* 414 */           hkm1t.setAac001(aac001);
/* 415 */           hkm1t.setAae140("");
/* 416 */           hkm1t.setEae020("");
/*     */           
/* 418 */           if (((Hkm1DTO)hkm1tLst.get(j)).getAab301() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getAab301().equals("")) {
/* 419 */             hkm1t.setAab301(((Hkm1DTO)hkm1tLst.get(j)).getAab301());
/*     */           }
/* 421 */           if (((Hkm1DTO)hkm1tLst.get(j)).getEab009() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getEab009().equals("")) {
/* 422 */             hkm1t.setEab009(((Hkm1DTO)hkm1tLst.get(j)).getEab009());
/*     */           }
/* 424 */           if (((Hkm1DTO)hkm1tLst.get(j)).getEab030() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getEab030().equals("")) {
/* 425 */             hkm1t.setEab030(((Hkm1DTO)hkm1tLst.get(j)).getEab030());
/*     */           }
/*     */           
/* 428 */           if (((Hkm1DTO)hkm1tLst.get(j)).getHkc326() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getHkc326().equals("")) {
/* 429 */             hkm1t.setHkc326(((Hkm1DTO)hkm1tLst.get(j)).getHkc326());
/*     */           }
/* 431 */           if (((Hkm1DTO)hkm1tLst.get(j)).getHkc327() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getHkc327().equals("")) {
/* 432 */             hkm1t.setHkc327(((Hkm1DTO)hkm1tLst.get(j)).getHkc327());
/*     */           }
/* 434 */           if (((Hkm1DTO)hkm1tLst.get(j)).getAae030() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getAae030().equals("")) {
/* 435 */             hkm1t.setAae030(Long.valueOf(((Hkm1DTO)hkm1tLst.get(j)).getAae030()));
/*     */           }
/* 437 */           if (((Hkm1DTO)hkm1tLst.get(j)).getAae031() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getAae031().equals("")) {
/* 438 */             hkm1t.setAae031(Long.valueOf(((Hkm1DTO)hkm1tLst.get(j)).getAae031()));
/*     */           }
/* 440 */           if (((Hkm1DTO)hkm1tLst.get(j)).getHkc328() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getHkc328().equals("")) {
/* 441 */             hkm1t.setHkc328(((Hkm1DTO)hkm1tLst.get(j)).getHkc328());
/*     */           }
/* 443 */           if (((Hkm1DTO)hkm1tLst.get(j)).getHkc329() != null && !((Hkm1DTO)hkm1tLst.get(j)).getHkc329().equals(Double.valueOf(Double.parseDouble("0.00")))) {
/* 444 */             hkm1t.setHkc329(((Hkm1DTO)hkm1tLst.get(j)).getHkc329());
/*     */           }
/* 446 */           if (((Hkm1DTO)hkm1tLst.get(j)).getEka014() != "" && !((Hkm1DTO)hkm1tLst.get(j)).getEka014().equals("")) {
/* 447 */             hkm1t.setEka014(((Hkm1DTO)hkm1tLst.get(j)).getEka014());
/*     */           }
/* 449 */           hkm1t.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 450 */           hkm1t.setAae036(HBUtil.getSysdate());
/* 451 */           sess.save(hkm1t);
/* 452 */         } catch (Exception e) {
/* 453 */           hkm1tBatch.setCheck(((Hkm1DTO)hkm1tLst.get(j)).getCheck());
/* 454 */           hkm1tBatch.setAac003(((Hkm1DTO)hkm1tLst.get(j)).getAac003());
/* 455 */           hkm1tBatch.setAae135(((Hkm1DTO)hkm1tLst.get(j)).getAae135());
/* 456 */           hkm1tBatch.setAac001(((Hkm1DTO)hkm1tLst.get(j)).getAac001());
/*     */           
/* 458 */           hkm1tBatch.setAab301(((Hkm1DTO)hkm1tLst.get(j)).getAab301());
/* 459 */           hkm1tBatch.setEab009(((Hkm1DTO)hkm1tLst.get(j)).getEab009());
/* 460 */           hkm1tBatch.setEab030(((Hkm1DTO)hkm1tLst.get(j)).getEab030());
/*     */           
/* 462 */           hkm1tBatch.setAae030(((Hkm1DTO)hkm1tLst.get(j)).getAae030());
/* 463 */           hkm1tBatch.setHkc326(((Hkm1DTO)hkm1tLst.get(j)).getHkc326());
/* 464 */           hkm1tBatch.setHkc327(((Hkm1DTO)hkm1tLst.get(j)).getHkc327());
/* 465 */           hkm1tBatch.setHkc328(((Hkm1DTO)hkm1tLst.get(j)).getHkc328());
/* 466 */           hkm1tBatch.setHkc329(((Hkm1DTO)hkm1tLst.get(j)).getHkc329());
/* 467 */           hkm1tBatch.setEka014(((Hkm1DTO)hkm1tLst.get(j)).getEka014());
/* 468 */           hkm1tBatch.setError(e.toString());
/* 469 */           batchList.add(hkm1tBatch);
/* 470 */           eError = String.valueOf(eError) + "\n濮撳悕:<" + ((Hkm1DTO)hkm1tLst.get(j)).getAac003() + ">韬唤璇?<" + ((Hkm1DTO)hkm1tLst.get(j)).getAae135() + ">\n  閿欒淇℃伅:" + e.toString();
/* 471 */           eCount = Long.valueOf(eCount.longValue() + 1L);
/*     */         } 
/*     */       }
/*     */     } 
/*     */     
/* 476 */     if (eCount.longValue() != 0L) {
/* 477 */       throw new AppException(eCount + "鏉℃暟鎹湁閿欒淇℃伅,璇锋鏌?" + eError);
/*     */     }
/*     */     
/* 480 */     return batchList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void auditHKM1T(Long aaz308) throws AppException {
/* 485 */     HBSession session = HBUtil.getHBSession();
/* 486 */     Hkm1t hkm1t = (Hkm1t)session.load(Hkm1t.class, aaz308);
/* 487 */     Hkm1 hkm1 = new Hkm1();
/* 488 */     CopyEventBeanExtends.copy(hkm1t, hkm1);
/* 489 */     hkm1.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 490 */     hkm1.setAae015(HBUtil.getSysdate());
/* 491 */     session.save(hkm1);
/* 492 */     session.delete(hkm1t);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilmedical\civilthreenoorholdermodify\CivilThreeNoOrHolderModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

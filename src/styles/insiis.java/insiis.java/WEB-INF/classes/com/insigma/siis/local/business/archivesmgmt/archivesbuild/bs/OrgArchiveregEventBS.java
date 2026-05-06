/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CodeManager;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab03;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab31;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab59;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae17;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae51;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae53;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaces;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class OrgArchiveregEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   private List<Ae53> ae53Lst;
/*     */   
/*     */   public void save(SaveOrgInsDTO soidto) throws AppException {
/*  49 */     SaveDTO sdto = new SaveDTO();
/*  50 */     CopyEventBeanExtends.copy(soidto, sdto);
/*  51 */     if (sdto.getEab034() != null && !"".equalsIgnoreCase(sdto.getEab034().toString()) && 
/*  52 */       sdto.getEab035() != null && !"".equalsIgnoreCase(sdto.getEab035().toString())) {
/*     */       
/*  54 */       Long eab034_year = Long.valueOf(sdto.getEab034().toString().substring(0, 4));
/*  55 */       Long eab034_month = Long.valueOf(sdto.getEab034().toString().substring(4, 6));
/*  56 */       Long eab035_year = Long.valueOf(sdto.getEab035().toString().substring(0, 4));
/*  57 */       Long eab035_month = Long.valueOf(sdto.getEab035().toString().substring(4, 6));
/*  58 */       Long aab009 = Long.valueOf((eab035_year.longValue() * 12L + eab035_month.longValue() - eab034_year.longValue() * 12L - eab034_month.longValue()) / 12L);
/*  59 */       sdto.setAab009(aab009.toString());
/*     */     } else {
/*     */       
/*  62 */       sdto.setAab009("0");
/*  63 */     }  if ("0".equalsIgnoreCase(soidto.getEab014())) {
/*  64 */       save_Pension(soidto);
/*     */     } else {
/*  66 */       sdto.setAab002("");
/*  67 */     }  save_Org(sdto);
/*  68 */     save_Bank(soidto);
/*  69 */     save_Insure(soidto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void save_Org(SaveDTO sdto) throws AppException {
/*     */     Long aaz308;
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*     */     
/*     */     try {
/*  83 */       aaz308 = getAaz308(sdto.getAaz002(), "AE17");
/*  84 */     } catch (Exception e) {
/*  85 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  95 */     Ae17 ae17 = new Ae17();
/*  96 */     ae17.setAaz308(aaz308);
/*  97 */     ae17.setEaf001("1");
/*  98 */     ae17.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  99 */     ae17.setAae036(HBUtil.getSysdate());
/* 100 */     sess.save(ae17);
/* 101 */     sdto.setAaz001(sdto.getAaz001());
/*     */     
/* 103 */     this.ae53Lst = CopyEventBeanExtends.sidelongToLongitudinal(false, sdto, null, Ae53.class, (CopyEventBeanInterfaces)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 111 */     for (int i = 0; i < this.ae53Lst.size(); i++) {
/* 112 */       ((Ae53)this.ae53Lst.get(i)).setAaz308(aaz308);
/* 113 */       sess.save(this.ae53Lst.get(i));
/*     */     } 
/* 115 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save_Bank(SaveOrgInsDTO soidto) throws AppException {
/* 122 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 124 */     if (soidto.getAe52Data() != null && soidto.getAe52Data() != "") {
/* 125 */       JSONArray jList = JSONArray.fromObject(soidto.getAe52Data());
/* 126 */       List<Ae51> lst_ae51 = new ArrayList<Ae51>();
/* 127 */       lst_ae51 = getBankInfo(jList, soidto.getAaz002());
/* 128 */       for (int i = 0; i < lst_ae51.size(); i++) {
/* 129 */         if (((Ae51)lst_ae51.get(i)).getAaz001().longValue() == 0L) {
/*     */           
/* 131 */           ((Ae51)lst_ae51.get(i)).setAaz311(Long.valueOf(HBUtil.getSequence("SQ_AAZ311")));
/* 132 */           ((Ae51)lst_ae51.get(i)).setAaz001(soidto.getAaz001());
/* 133 */           sess.save(lst_ae51.get(i));
/*     */         }
/*     */         else {
/*     */           
/* 137 */           Ae51 ae51 = new Ae51();
/* 138 */           CopyEventBeanExtends.copy(lst_ae51.get(i), ae51);
/* 139 */           ae51.setEaz132("2");
/* 140 */           sess.save(ae51);
/*     */         } 
/*     */       } 
/*     */       
/* 144 */       if (soidto.getDelData() != null && !soidto.getDelData().equals("")) {
/*     */         
/* 146 */         JSONArray del = JSONArray.fromObject(soidto.getDelData());
/* 147 */         for (int j = 0; j < del.size(); j++) {
/* 148 */           Long aaz311 = Long.valueOf(del.getString(j));
/* 149 */           Query ae51Query = sess.createQuery("from Ae51 a where a.aaz311=:aaz311");
/* 150 */           ae51Query.setLong("aaz311", aaz311.longValue());
/* 151 */           Ae51 ae51 = new Ae51();
/* 152 */           CopyEventBeanExtends.copy(ae51Query.list().get(0), ae51);
/* 153 */           ae51.setAaz308(getAaz308(soidto.getAaz002(), "AE51"));
/* 154 */           ae51.setEaz132("3");
/* 155 */           sess.save(ae51);
/*     */         } 
/*     */       } 
/*     */     } 
/* 159 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save_Insure(SaveOrgInsDTO soidto) throws AppException {
/* 168 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 170 */     if (soidto.getAb02Data() != null && soidto.getAb02Data() != "") {
/*     */       
/* 172 */       JSONArray jList = JSONArray.fromObject(soidto.getAb02Data());
/* 173 */       List<InsureDTO> lst_dto = new ArrayList<InsureDTO>();
/* 174 */       lst_dto = getInsureInfo(jList, soidto.getAaz002(), "AB31", soidto.getEab014(), soidto.getAab019());
/* 175 */       for (int i = 0; i < lst_dto.size(); i++) {
/* 176 */         ((InsureDTO)lst_dto.get(i)).setAaz001(soidto.getAaz001());
/* 177 */         InsureDTO dto = lst_dto.get(i);
/* 178 */         checkInsure(dto);
/* 179 */         if (lst_dto.get(i) != null) {
/*     */           
/* 181 */           Ab31 ab31 = new Ab31();
/* 182 */           CopyEventBeanExtends.copy(lst_dto.get(i), ab31);
/* 183 */           ab31.setAaz001(soidto.getAaz001());
/* 184 */           sess.save(ab31);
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
/* 196 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private void save_Pension(SaveOrgInsDTO soidto) throws AppException {
/* 205 */     Ab59 ab59 = new Ab59();
/* 206 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/* 208 */       ab59.setAaz308(getAaz308(soidto.getAaz002(), "AB59"));
/* 209 */     } catch (Exception e) {
/* 210 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 212 */     CopyEventBeanExtends.copy(soidto, ab59);
/* 213 */     ab59.setAab038(Long.valueOf(Long.parseLong("4")));
/* 214 */     ab59.setAaz001(soidto.getAaz001());
/* 215 */     sess.save(ab59);
/* 216 */     sess.flush();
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
/*     */   public Long audit(Long aaz308) throws AppException {
/* 231 */     HBSession sess = HBUtil.getHBSession();
/* 232 */     Query query_ae53 = sess.createQuery("from Ae53 a where a.aaz308=:aaz308");
/* 233 */     query_ae53.setLong("aaz308", aaz308.longValue());
/* 234 */     this.ae53Lst = query_ae53.list();
/* 235 */     Ab01 ab01 = new Ab01();
/* 236 */     Ae10 ae10 = new Ae10();
/*     */     
/* 238 */     ab01 = (Ab01)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ae53Lst, ab01, "aaz312", "aaz313");
/* 239 */     ae10 = (Ae10)CopyEventBeanExtends.longitudinalsToSidelongTo(this.ae53Lst, ae10, "aaz312", "aaz313");
/* 240 */     for (int i = 0; i < this.ae53Lst.size(); i++) {
/*     */       
/* 242 */       if ("tcq001".equalsIgnoreCase(((Ae53)this.ae53Lst.get(i)).getAaz312())) {
/*     */         
/* 244 */         Ab03 ab03 = new Ab03();
/* 245 */         ab03.setAaz001(ab01.getAaz001());
/* 246 */         ab03.setAaz312(((Ae53)this.ae53Lst.get(i)).getAaz312());
/* 247 */         ab03.setAaz313(((Ae53)this.ae53Lst.get(i)).getAaz313());
/* 248 */         ab03.setEab017(Long.valueOf(HBUtil.getSequence("SQ_EAB017")));
/* 249 */         sess.save(ab03);
/*     */       } 
/*     */     } 
/* 252 */     ab01.setAaz308(aaz308);
/* 253 */     ae10.setAaz308(aaz308);
/* 254 */     sess.save(ab01);
/* 255 */     sess.save(ae10);
/* 256 */     return ab01.getAaz001();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ae51> getBankInfo(JSONArray jList, Long aaz002) throws AppException {
/* 264 */     List<Ae51> lst_ae51 = new ArrayList<Ae51>();
/* 265 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/* 267 */       JSONObject jObj = jList.getJSONObject(i);
/* 268 */       Ae51 ae51 = new Ae51();
/* 269 */       ae51.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 270 */       ae51.setAae036(HBUtil.getSysdate());
/*     */       try {
/* 272 */         ae51.setAaz308(getAaz308(aaz002, "AE51"));
/* 273 */       } catch (Exception ee) {
/* 274 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", ee);
/*     */       } 
/* 276 */       ae51.setAaz311(Long.valueOf(jObj.getLong("aaz311")));
/* 277 */       ae51.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 278 */       ae51.setEaz132(jObj.getString("eaz132"));
/* 279 */       ae51.setAaa082(jObj.getString("aaa082"));
/* 280 */       ae51.setAae008(jObj.getString("aae008"));
/* 281 */       ae51.setAae009(jObj.getString("aae009"));
/* 282 */       ae51.setAae010(jObj.getString("aae010"));
/*     */       
/* 284 */       lst_ae51.add(ae51);
/*     */     } 
/* 286 */     return lst_ae51;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureDTO> getInsureInfo(JSONArray jList, Long aaz002, String aaz309, String eab014, String aab019) throws AppException {
/* 295 */     List<InsureDTO> lst_dto = new ArrayList<InsureDTO>();
/*     */     
/* 297 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/* 299 */       JSONObject jObj = jList.getJSONObject(i);
/* 300 */       boolean checked = jObj.getBoolean("check");
/* 301 */       InsureDTO dto = new InsureDTO();
/* 302 */       if (checked) {
/* 303 */         if (jObj.getLong("aaz040") <= 0L)
/*     */         {
/* 305 */           dto = copyInsure(jObj);
/*     */           try {
/* 307 */             dto.setAaz308(getAaz308(aaz002, aaz309));
/* 308 */           } catch (Exception e) {
/* 309 */             throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */           } 
/* 311 */           lst_dto.add(dto);
/*     */         }
/*     */       
/*     */       }
/* 315 */       else if (jObj.getLong("aaz040") > 0L) {
/*     */         
/* 317 */         dto = copyInsure(jObj);
/* 318 */         dto.setAae030(dto.getAae035());
/* 319 */         dto.setAab051("3");
/* 320 */         lst_dto.add(dto);
/*     */       } 
/*     */     } 
/* 323 */     return lst_dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz308(Long aaz002, String aaz309) throws AppException {
/* 333 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 334 */     eventDto.setAaz002(aaz002);
/* 335 */     eventDto.setAaz309(aaz309);
/* 336 */     return BusinessLogBS.initializeBusEvent(eventDto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void checkInsure(InsureDTO dto) throws AppException {
/* 344 */     HBSession sess = HBUtil.getHBSession();
/* 345 */     if (dto.getEzd001() == "10") {
/* 346 */       Query query = sess.createQuery("from Ab01 a where a.aaz001='" + dto.getAaz001() + "'");
/* 347 */       Ab01 ab01 = query.list().get(0);
/* 348 */       if (ab01.getEab031() == "0") {
/* 349 */         throw new AppException("璇ュ崟浣嶄笉鑳藉弬淇濅綆淇濋櫓绉?);
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean check(InsureDTO dto, String eab014, String aab019) throws AppException {
/* 359 */     HBSession sess = HBUtil.getHBSession();
/* 360 */     Query query = sess.createQuery("from Ea33 a where a.eab014='" + eab014 + "' and a.aab019='" + aab019 + 
/* 361 */         "' and a.aae140='" + dto.getAae140() + "' and a.aaz289='" + dto.getAaz289() + 
/* 362 */         "' and a.aab033='" + dto.getAab033() + "' and a.ezd001='" + dto.getEzd001() + "'");
/* 363 */     if (query.list().size() <= 0) {
/* 364 */       return false;
/*     */     }
/* 366 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public InsureDTO copyInsure(JSONObject jObj) throws AppException {
/* 375 */     InsureDTO dto = new InsureDTO();
/* 376 */     dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */ 
/*     */     
/* 379 */     dto.setAae036(DateUtil.getSqlDate(HBUtil.getSysdate()));
/* 380 */     dto.setAaz040(Long.valueOf(jObj.getLong("aaz040")));
/* 381 */     dto.setAaa027(jObj.getString("aaa027"));
/* 382 */     dto.setEaz132(jObj.getString("eaz132"));
/* 383 */     dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 384 */     dto.setAae140(jObj.getString("aae140"));
/* 385 */     dto.setAab033(jObj.getString("aab033"));
/* 386 */     String date = jObj.getString("aab050");
/* 387 */     dto.setAab050(Long.valueOf(Long.parseLong(date.replace("-", "").trim())));
/* 388 */     String date1 = jObj.getString("aae030");
/* 389 */     dto.setAae030(Long.valueOf(Long.parseLong(date1.replace("-", "").trim())));
/* 390 */     dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/* 391 */     dto.setEzd001(jObj.getString("ezd001"));
/* 392 */     dto.setEaa018(jObj.getString("eaa018"));
/* 393 */     dto.setEac086(jObj.getString("eac086"));
/* 394 */     dto.setAab051(jObj.getString("aab051"));
/* 395 */     String date2 = jObj.getString("aae035");
/* 396 */     if ("".equalsIgnoreCase(date2)) {
/* 397 */       throw new AppException("浠ヤ笅闄╃鐨勫彉鏇存棩鏈熸湭閫夋嫨锛岃閲嶆柊纭---闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", dto.getAae140()) + 
/* 398 */           "锛涘緛鏀舵柟寮忥細" + CodeManager.getValueByCode("AAB033", dto.getAab033()) + 
/* 399 */           "锛涘緛缂磋鍒欏弬鏁扮被鍒細" + CodeManager.getValueByCode("AAZ289", dto.getAaz289().toString()) + 
/* 400 */           "锛涚壒娈婃爣蹇楋細" + CodeManager.getValueByCode("EZD001", dto.getEzd001()));
/*     */     }
/* 402 */     dto.setAae035(Long.valueOf(Long.parseLong(date2.replace("-", "").trim())));
/*     */     
/* 404 */     String aae160 = jObj.getString("aae160");
/* 405 */     if ("".equalsIgnoreCase(aae160)) {
/* 406 */       throw new AppException("浠ヤ笅闄╃鐨勫彉鏇村師鍥犳湭杈撳叆锛岃閲嶆柊纭---闄╃绫诲瀷锛? + CodeManager.getValueByCode("AAE140", dto.getAae140()) + 
/* 407 */           "锛涘緛鏀舵柟寮忥細" + CodeManager.getValueByCode("AAB033", dto.getAab033()) + 
/* 408 */           "锛涘緛缂磋鍒欏弬鏁扮被鍒細" + CodeManager.getValueByCode("AAZ289", dto.getAaz289().toString()) + 
/* 409 */           "锛涚壒娈婃爣蹇楋細" + CodeManager.getValueByCode("EZD001", dto.getEzd001()));
/*     */     }
/* 411 */     dto.setAae160(aae160);
/* 412 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveAb05(SaveOrgInsDTO soidto) throws AppException {
/* 421 */     HBSession sess = HBUtil.getHBSession();
/* 422 */     Ab05 ab05 = new Ab05();
/* 423 */     ab05.setAaz001(soidto.getAaz001());
/* 424 */     ab05.setAae019(Double.valueOf(soidto.getAae019()));
/*     */ 
/*     */     
/* 427 */     ab05.setElb003(Long.valueOf(soidto.getElb003()));
/* 428 */     sess.save(ab05);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OrgArchiveregEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

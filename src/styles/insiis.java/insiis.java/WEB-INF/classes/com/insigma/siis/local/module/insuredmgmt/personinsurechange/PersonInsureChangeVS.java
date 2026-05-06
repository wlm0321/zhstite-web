/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.personinsurechange;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureChangeEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.personinsurechange.PersonInsureChangeDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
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
/*     */ public class PersonInsureChangeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Boolean checkPersonIsRetireOrNot(Long aac001) throws AppException {
/*  56 */     String hql = "from Ac02 a where a.eac070 in ('1','2') and a.aae140 not in ('12','13','14') and a.aac001=" + aac001;
/*  57 */     List<Ac02> ac02Lst = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/*  58 */     if (ac02Lst.size() > 0) {
/*  59 */       return Boolean.valueOf(false);
/*     */     }
/*  61 */     return Boolean.valueOf(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureDTO> checkUnitsInsureState(Long aaz001) throws AppException {
/*  71 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  72 */     List<InsureDTO> lst = bs.getUnitsInfo(aaz001);
/*  73 */     return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> getPersonInfoByAaz001(Long aaz001, String ab02Data) throws AppException {
/*  84 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  85 */     List<InsureDTO> dtoLst = new ArrayList<InsureDTO>();
/*  86 */     JSONArray ab02List = JSONArray.fromObject(ab02Data);
/*  87 */     for (int i = 0; i < ab02List.size(); i++) {
/*  88 */       JSONObject jObj = ab02List.getJSONObject(i);
/*  89 */       boolean checked = jObj.getBoolean("check2");
/*  90 */       if (checked) {
/*  91 */         InsureDTO dto = new InsureDTO();
/*  92 */         if (jObj.containsKey("aae140")) {
/*  93 */           dto.setAae140(jObj.getString("aae140"));
/*     */         }
/*  95 */         if (jObj.containsKey("aaz289")) {
/*  96 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/*     */         }
/*  98 */         if (jObj.containsKey("ezd001")) {
/*  99 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         }
/* 101 */         dtoLst.add(dto);
/*     */       } 
/*     */     } 
/* 104 */     if (dtoLst != null && !dtoLst.isEmpty()) {
/* 105 */       return bs.getPersonInfoByAaz001(aaz001, dtoLst);
/*     */     }
/* 107 */     throw new AppException("鏈嬀閫夎鍙樻洿鐨勫崟浣嶉櫓绉?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureDTO> checkUnitsInsureStatetwo(Long aaz001, String list1Data) throws AppException {
/* 118 */     JSONArray ac01List = JSONArray.fromObject(list1Data);
/* 119 */     List<InsureDTO> insuredto = new ArrayList<InsureDTO>();
/* 120 */     for (int i = 0; i < ac01List.size(); i++) {
/* 121 */       InsureDTO dto = new InsureDTO();
/* 122 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 123 */       boolean checked = jObj.getBoolean("check2");
/* 124 */       if (checked) {
/* 125 */         if (jObj.containsKey("aae140")) {
/* 126 */           dto.setAae140(jObj.getString("aae140"));
/*     */         }
/* 128 */         if (jObj.containsKey("aaz289")) {
/* 129 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/*     */         }
/* 131 */         if (jObj.containsKey("ezd001")) {
/* 132 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         }
/* 134 */         insuredto.add(dto);
/*     */       } 
/*     */     } 
/* 137 */     List<InsureDTO> list = new ArrayList<InsureDTO>();
/* 138 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 139 */     if (insuredto != null && !insuredto.isEmpty()) {
/* 140 */       for (int j = 0; j < insuredto.size(); j++) {
/* 141 */         String aae140 = ((InsureDTO)insuredto.get(j)).getAae140();
/* 142 */         Long aaz289 = ((InsureDTO)insuredto.get(j)).getAaz289();
/* 143 */         String ezd001 = ((InsureDTO)insuredto.get(j)).getEzd001();
/* 144 */         List<InsureDTO> insurelist = bs.getUnitsInfo(aaz001, aae140, aaz289, ezd001);
/* 145 */         if (insurelist != null && !insurelist.isEmpty())
/* 146 */           list.addAll(insurelist); 
/*     */       } 
/*     */     } else {
/* 149 */       throw new AppException("娌℃湁瑕佸彉鏇寸殑闄╃");
/*     */     } 
/* 151 */     if (list != null && !list.isEmpty()) {
/* 152 */       return list;
/*     */     }
/* 154 */     throw new AppException("鍗曚綅鏃犲叾浠栭櫓绉嶇被鍨嬪湪淇濓紒");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data, Long aaz001, String ab02Data) throws AppException {
/* 165 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 166 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*     */     
/* 168 */     PersonInsureChangeEventBS ppbs = new PersonInsureChangeEventBS();
/* 169 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 170 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 171 */     List<InsureDTO> dtoLst = new ArrayList<InsureDTO>();
/* 172 */     JSONArray ab02List = JSONArray.fromObject(ab02Data);
/* 173 */     for (int i = 0; i < ab02List.size(); i++) {
/* 174 */       JSONObject jObj = ab02List.getJSONObject(i);
/* 175 */       boolean checked = jObj.getBoolean("check2");
/* 176 */       if (checked) {
/* 177 */         InsureDTO dto = new InsureDTO();
/* 178 */         if (jObj.containsKey("aae140")) {
/* 179 */           dto.setAae140(jObj.getString("aae140"));
/*     */         }
/* 181 */         if (jObj.containsKey("aaz289")) {
/* 182 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/*     */         }
/* 184 */         if (jObj.containsKey("ezd001")) {
/* 185 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         }
/* 187 */         dtoLst.add(dto);
/*     */       } 
/*     */     } 
/* 190 */     if (dtoLst != null && !dtoLst.isEmpty()) {
/* 191 */       JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 192 */       for (int j = 0; j < ac01List.size(); j++) {
/* 193 */         JSONObject jObj1 = ac01List.getJSONObject(j);
/* 194 */         boolean checked = jObj1.getBoolean("check");
/* 195 */         if (checked) {
/* 196 */           Long aac001 = null;
/* 197 */           String eac001 = null;
/* 198 */           BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 199 */           if (jObj1.containsKey("aac003")) {
/* 200 */             dto.setAac003(jObj1.getString("aac003"));
/*     */           }
/* 202 */           if (jObj1.containsKey("aae135")) {
/* 203 */             dto.setAae135(jObj1.getString("aae135"));
/*     */           }
/*     */           
/* 206 */           dto.setCheck(Boolean.valueOf(true));
/* 207 */           StringBuffer error = new StringBuffer();
/* 208 */           String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 209 */           if (aae135.equalsIgnoreCase("Error")) {
/* 210 */             error.append("韬唤璇佹牸寮忎笉瀵?");
/* 211 */             dto.setCheck(Boolean.valueOf(false));
/* 212 */             dto.setError(error.toString());
/* 213 */             batchList.add(dto);
/*     */           } else {
/*     */             
/* 216 */             dto.setAae135(aae135);
/*     */             
/* 218 */             List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/* 219 */             if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0) {
/* 220 */               dto.setCheck(Boolean.valueOf(false));
/* 221 */               dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/* 222 */               batchList.add(dto);
/*     */             }
/* 224 */             else if (ac01Lst.size() > 1) {
/* 225 */               dto.setCheck(Boolean.valueOf(false));
/* 226 */               dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 227 */               batchList.add(dto);
/*     */             
/*     */             }
/* 230 */             else if (!dto.getAac003().equals(((Ac01)ac01Lst.get(0)).getAac003())) {
/* 231 */               dto.setCheck(Boolean.valueOf(false));
/* 232 */               dto.setError("鏁版嵁搴撲腑鐨勫悕瀛椾负" + ((Ac01)ac01Lst.get(0)).getAac003() + "涓庡鍏ョ殑鍚嶅瓧瀵逛笉涓?");
/* 233 */               batchList.add(dto);
/*     */             } else {
/*     */               
/* 236 */               aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/* 237 */               eac001 = ((Ac01)ac01Lst.get(0)).getEac001();
/*     */ 
/*     */ 
/*     */               
/* 241 */               List<BatchInsureAndTerminateDTO> personLst = upbs.getPersonInfoByAaz001(aac001, aaz001, dtoLst);
/* 242 */               if (personLst == null || personLst.isEmpty())
/* 243 */               { dto.setCheck(Boolean.valueOf(false));
/* 244 */                 dto.setError("璇ヤ汉鍛樺湪璇ュ崟浣嶆病鏈夋墍鍕鹃€夌殑闄╃璐圭巼!");
/* 245 */                 batchList.add(dto); }
/*     */               
/*     */               else
/*     */               
/* 249 */               { int check = 0;
/* 250 */                 for (int k = 0; k < dtoLst.size(); k++) {
/* 251 */                   if (((InsureDTO)dtoLst.get(k)).getAae140().equalsIgnoreCase("20")) {
/* 252 */                     String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 253 */                     if (!flag.equalsIgnoreCase("false")) {
/* 254 */                       check = 1;
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/* 259 */                 if (check == 1)
/* 260 */                 { dto.setCheck(Boolean.valueOf(false));
/* 261 */                   dto.setError("璇ヤ汉鍛樺熀鏈尰鐤楁湁涓柇瓒呰繃3涓湀!");
/* 262 */                   dto.setAac001(aac001);
/* 263 */                   dto.setEac001(eac001);
/* 264 */                   batchList.add(dto); }
/*     */                 
/*     */                 else
/*     */                 
/* 268 */                 { dto.setAac001(aac001);
/* 269 */                   dto.setEac001(eac001);
/* 270 */                   dto.setCheck(Boolean.valueOf(true));
/* 271 */                   batchList.add(dto); }  } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 275 */       }  return batchList;
/*     */     } 
/* 277 */     throw new AppException("鏈嬀閫夎鍙樻洿鐨勫崟浣嶉櫓绉?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getUnitsInfo(Long aac001) throws AppException {
/* 288 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 289 */     return bs.getUnitsInsureInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<InsureDTO> findPersonInsureInfo(Long aac001, Long aaz001) throws AppException {
/* 300 */     PersonInsureChangeEventBS bs = new PersonInsureChangeEventBS();
/*     */     
/* 302 */     List<Ac20DTO> lstp = bs.findAlterInsure(aac001, aaz001);
/*     */     
/* 304 */     UnitsPublicBS bsu = new UnitsPublicBS();
/* 305 */     List<InsureDTO> lst = bsu.getUnitsInfo(aaz001);
/* 306 */     List<InsureDTO> lst2 = new ArrayList<InsureDTO>(); int i;
/* 307 */     for (i = 0; i < lst.size(); i++) {
/* 308 */       InsureDTO dto = new InsureDTO();
/* 309 */       BeanUtil.propertyCopy(lst.get(i), dto);
/* 310 */       lst2.add(dto);
/*     */     } 
/* 312 */     for (i = 0; i < lstp.size(); i++) {
/* 313 */       Ac20DTO dto = new Ac20DTO();
/* 314 */       BeanUtil.propertyCopy(lstp.get(i), dto);
/* 315 */       Long aa2 = dto.getAaz289();
/* 316 */       for (int j = 0; j < lst2.size(); j++) {
/* 317 */         Long aa1 = ((InsureDTO)lst2.get(j)).getAaz289();
/* 318 */         if (aa1.intValue() == aa2.intValue()) {
/* 319 */           ((InsureDTO)lst2.get(j)).setCheck("true");
/*     */         }
/*     */       } 
/*     */     } 
/* 323 */     return lst2;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void Save(PersonInsureChangeDTO savedto) throws AppException {
/* 329 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 330 */     logDto.setAaa121("A90109");
/* 331 */     Long aaz002 = null;
/*     */     try {
/* 333 */       aaz002 = BusinessLogBS.initializeBusLog("A90109", "1");
/* 334 */     } catch (Exception e) {
/* 335 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 337 */     savedto.setAaz002(aaz002);
/* 338 */     PersonInsureChangeEventBS bs = new PersonInsureChangeEventBS();
/* 339 */     bs.save(savedto);
/* 340 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 356 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 358 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 359 */     SysCal syscal = new SysCal();
/* 360 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 361 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/*     */     
/* 363 */     PersonInsureChangeEventBS eventbs = new PersonInsureChangeEventBS();
/* 364 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 365 */     query.setLong("aaz002", aaz002.longValue());
/* 366 */     List<Aa50> listAa50 = query.list();
/* 367 */     if (listAa50.size() <= 0) {
/* 368 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 370 */     for (int i = 0; i < listAa50.size(); i++) {
/* 371 */       Aa50 aa50 = listAa50.get(i);
/* 372 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 373 */         eventbs.load(aa50.getAaz308());
/* 374 */       } else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 375 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 376 */         Ac02DTO ac02 = new Ac02DTO();
/* 377 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 378 */         ac02.setEaz132("1");
/* 379 */         ac02.setAac008("1");
/* 380 */         ac02.setAae031(ac21.getAae030());
/* 381 */         list_ac02.add(ac02);
/* 382 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 383 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 384 */         Ac20DTO ac20 = new Ac20DTO();
/* 385 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 386 */         ac20.setEaz132("1");
/* 387 */         ac20.setAac031("1");
/* 388 */         ac20.setAae031(ac22.getAae030());
/*     */         
/* 390 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/*     */     
/* 394 */     eventbs.audit(aaz002);
/* 395 */     session.flush();
/*     */     
/* 397 */     eventbs.audit(aaz002, list_ac02, list_ac20);
/*     */     
/* 399 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 404 */       CallableStatement proc = session.connection().prepareCall(
/* 405 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 406 */       proc.setLong(1, aaz002.longValue());
/* 407 */       proc.setLong(2, syscal.getOpym().longValue());
/* 408 */       proc.setString(3, "0");
/* 409 */       proc.setString(4, aae011);
/* 410 */       proc.registerOutParameter(5, 4);
/* 411 */       proc.registerOutParameter(6, 12);
/* 412 */       proc.execute();
/* 413 */       int return_ret = proc.getInt(5);
/* 414 */       String return_msg = proc.getString(6);
/* 415 */       proc.close();
/* 416 */       if (return_ret == -1) {
/* 417 */         throw new AppException(return_msg);
/*     */       }
/* 419 */     } catch (Exception e) {
/* 420 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 422 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\personinsurechange\PersonInsureChangeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

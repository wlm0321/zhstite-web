/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.insurealter;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsueAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsInsreAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac21;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurealter.UnitsInsreAlterDTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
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
/*     */ public class UnitsInsreAlterVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<InsureDTO> checkUnitsInsureState(Long aaz001) throws AppException {
/*  50 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  51 */     List<InsureDTO> lst = bs.getUnitsInfo(aaz001);
/*  52 */     return lst;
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
/*  63 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  64 */     List<InsureDTO> dtoLst = new ArrayList<InsureDTO>();
/*  65 */     JSONArray ab02List = JSONArray.fromObject(ab02Data);
/*  66 */     for (int i = 0; i < ab02List.size(); i++) {
/*  67 */       JSONObject jObj = ab02List.getJSONObject(i);
/*  68 */       boolean checked = jObj.getBoolean("check2");
/*  69 */       if (checked) {
/*  70 */         InsureDTO dto = new InsureDTO();
/*  71 */         if (jObj.containsKey("aae140")) {
/*  72 */           dto.setAae140(jObj.getString("aae140"));
/*     */         }
/*  74 */         if (jObj.containsKey("aaz289")) {
/*  75 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/*     */         }
/*  77 */         if (jObj.containsKey("ezd001")) {
/*  78 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         }
/*  80 */         dtoLst.add(dto);
/*     */       } 
/*     */     } 
/*  83 */     if (dtoLst != null && !dtoLst.isEmpty()) {
/*  84 */       return bs.getPersonInfoByAaz001(aaz001, dtoLst);
/*     */     }
/*  86 */     throw new AppException("鏈嬀閫夎鍙樻洿鐨勫崟浣嶉櫓绉?);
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
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data, Long aaz001, String ab02Data) throws AppException {
/*  98 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  99 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 100 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 101 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 102 */     UnitsPublicBS upbs = new UnitsPublicBS();
/* 103 */     List<InsureDTO> dtoLst = new ArrayList<InsureDTO>();
/* 104 */     JSONArray ab02List = JSONArray.fromObject(ab02Data);
/* 105 */     for (int i = 0; i < ab02List.size(); i++) {
/* 106 */       JSONObject jObj = ab02List.getJSONObject(i);
/* 107 */       boolean checked = jObj.getBoolean("check2");
/* 108 */       if (checked) {
/* 109 */         InsureDTO dto = new InsureDTO();
/* 110 */         if (jObj.containsKey("aae140")) {
/* 111 */           dto.setAae140(jObj.getString("aae140"));
/*     */         }
/* 113 */         if (jObj.containsKey("aaz289")) {
/* 114 */           dto.setAaz289(Long.valueOf(jObj.getLong("aaz289")));
/*     */         }
/* 116 */         if (jObj.containsKey("ezd001")) {
/* 117 */           dto.setEzd001(jObj.getString("ezd001"));
/*     */         }
/* 119 */         dtoLst.add(dto);
/*     */       } 
/*     */     } 
/* 122 */     if (dtoLst != null && !dtoLst.isEmpty()) {
/* 123 */       JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 124 */       for (int j = 0; j < ac01List.size(); j++) {
/* 125 */         JSONObject jObj1 = ac01List.getJSONObject(j);
/* 126 */         boolean checked = jObj1.getBoolean("check");
/* 127 */         if (checked) {
/* 128 */           Long aac001 = null;
/* 129 */           String eac001 = null;
/* 130 */           BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 131 */           if (jObj1.containsKey("aac003")) {
/* 132 */             dto.setAac003(jObj1.getString("aac003"));
/*     */           }
/* 134 */           if (jObj1.containsKey("aae135")) {
/* 135 */             dto.setAae135(jObj1.getString("aae135"));
/*     */           }
/*     */           
/* 138 */           dto.setCheck(Boolean.valueOf(true));
/* 139 */           StringBuffer error = new StringBuffer();
/* 140 */           String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 141 */           if (aae135.equalsIgnoreCase("Error")) {
/* 142 */             error.append("韬唤璇佹牸寮忎笉瀵?");
/* 143 */             dto.setCheck(Boolean.valueOf(false));
/* 144 */             dto.setError(error.toString());
/* 145 */             batchList.add(dto);
/*     */           } else {
/*     */             
/* 148 */             dto.setAae135(aae135);
/*     */             
/* 150 */             List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/* 151 */             if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0) {
/* 152 */               dto.setCheck(Boolean.valueOf(false));
/* 153 */               dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/* 154 */               batchList.add(dto);
/*     */             }
/* 156 */             else if (ac01Lst.size() > 1) {
/* 157 */               dto.setCheck(Boolean.valueOf(false));
/* 158 */               dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 159 */               batchList.add(dto);
/*     */             
/*     */             }
/* 162 */             else if (!dto.getAac003().equals(((Ac01)ac01Lst.get(0)).getAac003())) {
/* 163 */               dto.setCheck(Boolean.valueOf(false));
/* 164 */               dto.setError("鏁版嵁搴撲腑鐨勫悕瀛椾负" + ((Ac01)ac01Lst.get(0)).getAac003() + "涓庡鍏ョ殑鍚嶅瓧瀵逛笉涓?");
/* 165 */               batchList.add(dto);
/*     */             } else {
/*     */               
/* 168 */               aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/* 169 */               eac001 = ((Ac01)ac01Lst.get(0)).getEac001();
/*     */ 
/*     */ 
/*     */               
/* 173 */               List<BatchInsureAndTerminateDTO> personLst = upbs.getPersonInfoByAaz001(aac001, aaz001, dtoLst);
/* 174 */               if (personLst == null || personLst.isEmpty())
/* 175 */               { dto.setCheck(Boolean.valueOf(false));
/* 176 */                 dto.setError("璇ヤ汉鍛樺湪璇ュ崟浣嶆病鏈夋墍鍕鹃€夌殑闄╃璐圭巼!");
/* 177 */                 batchList.add(dto); }
/*     */               
/*     */               else
/*     */               
/* 181 */               { int check = 0;
/* 182 */                 for (int k = 0; k < dtoLst.size(); k++) {
/* 183 */                   if (((InsureDTO)dtoLst.get(k)).getAae140().equalsIgnoreCase("20")) {
/* 184 */                     String flag = ppbs.medicalInsuranceInterrupt(aac001, "20");
/* 185 */                     if (!flag.equalsIgnoreCase("false")) {
/* 186 */                       check = 1;
/*     */                       break;
/*     */                     } 
/*     */                   } 
/*     */                 } 
/* 191 */                 if (check == 1)
/* 192 */                 { dto.setCheck(Boolean.valueOf(false));
/* 193 */                   dto.setError("璇ヤ汉鍛樺熀鏈尰鐤楁湁涓柇瓒呰繃3涓湀!");
/* 194 */                   dto.setAac001(aac001);
/* 195 */                   dto.setEac001(eac001);
/* 196 */                   batchList.add(dto); }
/*     */                 
/*     */                 else
/*     */                 
/* 200 */                 { dto.setAac001(aac001);
/* 201 */                   dto.setEac001(eac001);
/* 202 */                   dto.setCheck(Boolean.valueOf(true));
/* 203 */                   batchList.add(dto); }  } 
/*     */             } 
/*     */           } 
/*     */         } 
/* 207 */       }  return batchList;
/*     */     } 
/* 209 */     throw new AppException("鏈嬀閫夎鍙樻洿鐨勫崟浣嶉櫓绉?);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void UnitsAlterSave(UnitsInsreAlterDTO savedto) throws AppException {
/* 216 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 217 */     logDto.setAaa121("A90109");
/* 218 */     Long aaz002 = null;
/*     */     try {
/* 220 */       aaz002 = BusinessLogBS.initializeBusLog("A90109", "1");
/* 221 */     } catch (Exception e) {
/* 222 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 224 */     savedto.setAaz002(aaz002);
/* 225 */     UnitsInsreAlterEventBS bs = new UnitsInsreAlterEventBS();
/* 226 */     bs.save(savedto);
/* 227 */     AuditManager.addAudit(aaz002);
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
/* 243 */     HBSession session = HBUtil.getHBSession();
/* 244 */     ArchivesPublicBS bs = new ArchivesPublicBS();
/* 245 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 246 */     SysCal syscal = new SysCal();
/* 247 */     List<Ac02DTO> list_ac02 = new ArrayList<Ac02DTO>();
/* 248 */     List<Ac20DTO> list_ac20 = new ArrayList<Ac20DTO>();
/* 249 */     PersonInsueAlterEventBS eventbs = new PersonInsueAlterEventBS();
/* 250 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 251 */     query.setLong("aaz002", aaz002.longValue());
/* 252 */     List<Aa50> listAa50 = query.list();
/* 253 */     if (listAa50.size() <= 0) {
/* 254 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 256 */     for (int i = 0; i < listAa50.size(); i++) {
/* 257 */       Aa50 aa50 = listAa50.get(i);
/* 258 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309())) {
/* 259 */         eventbs.load(aa50.getAaz308());
/* 260 */       } else if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 261 */         Ac21 ac21 = (Ac21)session.load(Ac21.class, aa50.getAaz308());
/* 262 */         Ac02DTO ac02 = new Ac02DTO();
/* 263 */         CopyEventBeanExtends.copy(ac21, ac02);
/* 264 */         ac02.setEaz132("1");
/* 265 */         ac02.setAac008("1");
/* 266 */         ac02.setAae031(ac21.getAae030());
/* 267 */         list_ac02.add(ac02);
/* 268 */       } else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 269 */         Ac22 ac22 = (Ac22)session.load(Ac22.class, aa50.getAaz308());
/* 270 */         Ac20DTO ac20 = new Ac20DTO();
/* 271 */         CopyEventBeanExtends.copy(ac22, ac20);
/* 272 */         ac20.setEaz132("1");
/* 273 */         ac20.setAac031("1");
/* 274 */         ac20.setAae031(ac22.getAae030());
/*     */         
/* 276 */         list_ac20.add(ac20);
/*     */       } 
/*     */     } 
/*     */     
/* 280 */     eventbs.audit(aaz002);
/* 281 */     session.flush();
/*     */     
/* 283 */     eventbs.audit(aaz002, list_ac02, list_ac20);
/*     */     
/* 285 */     session.flush();
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 290 */       CallableStatement proc = session.connection().prepareCall(
/* 291 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 292 */       proc.setLong(1, aaz002.longValue());
/* 293 */       proc.setLong(2, syscal.getOpym().longValue());
/* 294 */       proc.setString(3, "0");
/* 295 */       proc.setString(4, aae011);
/* 296 */       proc.registerOutParameter(5, 4);
/* 297 */       proc.registerOutParameter(6, 12);
/* 298 */       proc.execute();
/* 299 */       int return_ret = proc.getInt(5);
/* 300 */       String return_msg = proc.getString(6);
/* 301 */       proc.close();
/* 302 */       if (return_ret == -1) {
/* 303 */         throw new AppException(return_msg);
/*     */       }
/* 305 */     } catch (Exception e) {
/* 306 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
/*     */     } 
/* 308 */     Operationaudit audit = (Operationaudit)session.createQuery("from Operationaudit o where o.seno=:seno").setLong("seno", aaz002.longValue()).uniqueResult();
/* 309 */     audit.setAuopseno(Long.valueOf(OpLogManager.getOpseno()));
/* 310 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insurealter\UnitsInsreAlterVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

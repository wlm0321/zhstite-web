/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.singleterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchCutInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CutInsureEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.singleterminate.SingleterminateBS;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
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
/*     */ public class SingleterminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<InsureDTO> checkUnitsInsureState(Long aaz001) throws AppException {
/*  41 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  42 */     List<InsureDTO> lst = bs.getUnitsInfo(aaz001);
/*  43 */     return lst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> getPersonInfoByAaz001(Long aaz001) throws AppException {
/*  54 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  55 */     return bs.getPersonInfoByAaz001(aaz001);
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
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data, Long aaz001, Long aae030, String ab02Data) throws AppException {
/*  69 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  70 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  71 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  72 */     SysCal syscal = new SysCal();
/*  73 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  74 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/*  75 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  76 */     JSONArray ab02List = JSONArray.fromObject(ab02Data);
/*  77 */     for (int i = 0; i < ac01List.size(); i++) {
/*  78 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  79 */       boolean checked = jObj.getBoolean("check");
/*  80 */       if (checked) {
/*  81 */         Long aac001 = null;
/*  82 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/*  83 */         if (jObj.containsKey("aac003")) {
/*  84 */           dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/*  88 */           if (jObj.containsKey("aae135"))
/*  89 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */             
/*  93 */             if (jObj.containsKey("aae035"))
/*  94 */             { dto.setAae035(Long.valueOf(jObj.getLong("aae035")));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 100 */               dto.setCheck(Boolean.valueOf(true));
/* 101 */               StringBuffer error = new StringBuffer();
/* 102 */               if (dto.getAae035().longValue() > syscal.getOpym().longValue()) {
/* 103 */                 error.append("鍑忓皯鏃堕棿澶т簬褰撳墠涓氬姟鏈?");
/* 104 */                 dto.setCheck(Boolean.valueOf(false));
/* 105 */                 dto.setError(error.toString());
/* 106 */                 batchList.add(dto);
/*     */                 
/*     */                 continue;
/*     */               } 
/*     */               
/* 111 */               String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 112 */               if (aae135.equalsIgnoreCase("Error")) {
/* 113 */                 error.append("韬唤璇佹牸寮忎笉瀵?");
/* 114 */                 dto.setCheck(Boolean.valueOf(false));
/* 115 */                 dto.setError(error.toString());
/* 116 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/* 119 */               dto.setAae135(aae135);
/*     */               
/* 121 */               List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/* 122 */               if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0) {
/* 123 */                 dto.setCheck(Boolean.valueOf(false));
/* 124 */                 dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/* 125 */                 batchList.add(dto); continue;
/*     */               } 
/* 127 */               if (ac01Lst.size() > 1) {
/* 128 */                 dto.setCheck(Boolean.valueOf(false));
/* 129 */                 dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 130 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/* 133 */               if (!dto.getAac003().equals(((Ac01)ac01Lst.get(0)).getAac003())) {
/* 134 */                 dto.setCheck(Boolean.valueOf(false));
/* 135 */                 dto.setError("鏁版嵁搴撲腑鐨勫悕瀛椾负" + ((Ac01)ac01Lst.get(0)).getAac003() + "涓庡鍏ョ殑鍚嶅瓧瀵逛笉涓?");
/* 136 */                 batchList.add(dto);
/*     */                 continue;
/*     */               } 
/* 139 */               aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/*     */ 
/*     */ 
/*     */               
/* 143 */               List<Ac20> insureList = null;
/* 144 */               if (aac001 != null) {
/* 145 */                 insureList = bs.findInsureInfo(aac001, aaz001);
/* 146 */                 if (insureList == null || insureList.isEmpty()) {
/* 147 */                   error.append("鍦ㄦ湰鍗曚綅涓嶆槸鍦ㄨ亴姝ｅ父鐨勫弬淇濈即璐?");
/* 148 */                   dto.setCheck(Boolean.valueOf(false));
/* 149 */                   dto.setError(error.toString());
/* 150 */                   dto.setAac001(aac001);
/* 151 */                   batchList.add(dto);
/*     */                   
/*     */                   continue;
/*     */                 } 
/* 155 */                 Long time = syscal.getOpym();
/* 156 */                 List<Ac02DTO> list = upbs.yltxcheck(aac001);
/* 157 */                 if (list != null && list.isEmpty()) {
/* 158 */                   String aac004 = ((Ac02DTO)list.get(0)).getAac004();
/* 159 */                   Long aac006 = ((Ac02DTO)list.get(0)).getAac006();
/* 160 */                   Long flag1 = Long.valueOf(Long.valueOf(aac006.toString().substring(0, 4)).longValue() * 12L + Long.valueOf(aac006.toString().substring(4, 6)).longValue());
/* 161 */                   Long flag2 = Long.valueOf(Long.valueOf(time.toString().substring(0, 4)).longValue() * 12L + Long.valueOf(time.toString().substring(4, 6)).longValue());
/* 162 */                   Long flag = Long.valueOf(flag2.longValue() - flag1.longValue());
/* 163 */                   if (aac004.equals("1")) {
/* 164 */                     if (flag.longValue() > 720L || flag.longValue() == 720L) {
/* 165 */                       error.append("璇ヤ汉鍛樺凡缁忓埌浜嗛€€浼戝勾榫?");
/* 166 */                       dto.setCheck(Boolean.valueOf(false));
/* 167 */                       dto.setError(error.toString());
/* 168 */                       dto.setAac001(aac001);
/* 169 */                       batchList.add(dto);
/*     */                       continue;
/*     */                     } 
/* 172 */                   } else if (aac004.equals("2") && (
/* 173 */                     flag.longValue() > 660L || flag.longValue() == 660L)) {
/* 174 */                     error.append("璇ヤ汉鍛樺凡缁忓埌浜嗛€€浼戝勾榫?");
/* 175 */                     dto.setCheck(Boolean.valueOf(false));
/* 176 */                     dto.setError(error.toString());
/* 177 */                     dto.setAac001(aac001);
/* 178 */                     batchList.add(dto);
/*     */                     
/*     */                     continue;
/*     */                   } 
/*     */                 } 
/*     */                 
/* 184 */                 int y = 0;
/* 185 */                 List<Long> aae140Lst = new ArrayList<Long>();
/* 186 */                 for (int j = 0; j < ab02List.size(); j++) {
/* 187 */                   JSONObject jObj1 = ab02List.getJSONObject(j);
/* 188 */                   boolean check = jObj1.getBoolean("check");
/* 189 */                   if (check) {
/* 190 */                     Long aaz289 = Long.valueOf(jObj1.getLong("aaz289"));
/* 191 */                     aae140Lst.add(aaz289);
/*     */                   } 
/*     */                 } 
/* 194 */                 if (aae140Lst != null && !aae140Lst.isEmpty()) {
/* 195 */                   List<KeyAndValueDTO<Long, String>> dtoLst = upbs.checkac20Lsttwo(aac001, aae140Lst);
/* 196 */                   if (dtoLst != null && !dtoLst.isEmpty()) {
/* 197 */                     for (int g = 0; g < dtoLst.size(); g++) {
/* 198 */                       if (Long.valueOf(((Long)((KeyAndValueDTO)dtoLst.get(g)).getKey()).toString().substring(0, 6)).longValue() > dto.getAae035().longValue()) {
/* 199 */                         error.append(String.valueOf(((KeyAndValueDTO)dtoLst.get(g)).getValue()) + "鐨勫弬淇濈即璐规椂闂? + ((KeyAndValueDTO)dtoLst.get(g)).getKey() + "澶т簬鍑忓皯鏃堕棿!");
/* 200 */                         y = 1;
/*     */                       } 
/*     */                     } 
/* 203 */                     if (y == 1) {
/* 204 */                       dto.setCheck(Boolean.valueOf(false));
/* 205 */                       dto.setError(error.toString());
/* 206 */                       dto.setAac001(aac001);
/* 207 */                       batchList.add(dto);
/*     */                       continue;
/*     */                     } 
/*     */                   } else {
/* 211 */                     error.append("鍕鹃€夌殑瑕佸噺灏戠殑闄╃姝ゆ椂宸茬粡鍑忓皯鎺変簡!");
/* 212 */                     dto.setCheck(Boolean.valueOf(false));
/* 213 */                     dto.setError(error.toString());
/* 214 */                     dto.setAac001(aac001);
/* 215 */                     batchList.add(dto);
/*     */                     
/*     */                     continue;
/*     */                   } 
/*     */                 } 
/*     */               } 
/* 221 */               dto.setAac001(aac001);
/* 222 */               dto.setCheck(Boolean.valueOf(true));
/* 223 */               batchList.add(dto); continue; }  } 
/*     */         }  break;
/*     */       }  continue;
/* 226 */     }  return batchList;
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
/*     */   public Long save(BatchCutInsureDTO savedto) throws AppException {
/* 242 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 243 */     logDto.setAaa121("A20053");
/* 244 */     Long aaz002 = null;
/*     */     try {
/* 246 */       aaz002 = BusinessLogBS.initializeBusLog("A20053", "1");
/* 247 */     } catch (Exception e) {
/* 248 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 250 */     savedto.setAaz002(aaz002);
/* 251 */     SingleterminateBS bs = new SingleterminateBS();
/* 252 */     bs.save(savedto);
/* 253 */     AuditManager.addAudit(aaz002);
/* 254 */     return aaz002;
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 269 */     HBSession session = HBUtil.getHBSession();
/* 270 */     CutInsureEventBS eventbs = new CutInsureEventBS();
/* 271 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 272 */     query.setLong("aaz002", aaz002.longValue());
/* 273 */     List<Aa50> listAa50 = query.list();
/* 274 */     if (listAa50.size() <= 0) {
/* 275 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 277 */     for (int i = 0; i < listAa50.size(); i++) {
/* 278 */       Aa50 aa50 = listAa50.get(i);
/* 279 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309()))
/* 280 */         eventbs.load(aa50.getAaz308()); 
/* 281 */       if ("AC13".equalsIgnoreCase(aa50.getAaz309())) {
/* 282 */         eventbs.load2(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 285 */     eventbs.audit(aaz002);
/* 286 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\singleterminate\SingleterminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.batchterminate;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.entity.Operationaudit;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchCutInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BatchCutInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.CutInsureEventBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.dxinterface.DxInterfaceBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac02DTO;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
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
/*     */ public class BatchCutInsureVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<InsureDTO> checkUnitsInsureState(Long aaz001) throws AppException {
/*  45 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  46 */     List<InsureDTO> lst = bs.getUnitsInfo(aaz001);
/*  47 */     return lst;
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
/*  58 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  59 */     return bs.getPersonInfoByAaz001(aaz001);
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
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data, Long aaz001, Long aae030) throws AppException {
/*  73 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  74 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  75 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  76 */     SysCal syscal = new SysCal();
/*  77 */     UnitsPublicBS upbs = new UnitsPublicBS();
/*  78 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/*  79 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  80 */     for (int i = 0; i < ac01List.size(); i++) {
/*  81 */       JSONObject jObj = ac01List.getJSONObject(i);
/*  82 */       boolean checked = jObj.getBoolean("check");
/*  83 */       if (checked) {
/*  84 */         Long aac001 = null;
/*  85 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/*  86 */         if (jObj.containsKey("aac003")) {
/*  87 */           dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/*  91 */           if (jObj.containsKey("aae135"))
/*  92 */           { dto.setAae135(jObj.getString("aae135"));
/*     */ 
/*     */ 
/*     */             
/*  96 */             if (jObj.containsKey("aae035"))
/*  97 */             { dto.setAae035(Long.valueOf(jObj.getLong("aae035")));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */               
/* 103 */               if (jObj.containsKey("aae160"))
/* 104 */               { dto.setAae160(jObj.getString("aae160"));
/*     */ 
/*     */ 
/*     */ 
/*     */                 
/* 109 */                 dto.setCheck(Boolean.valueOf(true));
/* 110 */                 StringBuffer error = new StringBuffer();
/* 111 */                 if (dto.getAae035().longValue() > syscal.getOpym().longValue()) {
/* 112 */                   error.append("鍑忓皯鏃堕棿澶т簬涓氬姟鏈?");
/* 113 */                   dto.setCheck(Boolean.valueOf(false));
/* 114 */                   dto.setError(error.toString());
/* 115 */                   batchList.add(dto);
/*     */                   continue;
/*     */                 } 
/* 118 */                 if (dto.getAae035().longValue() < syscal.getOpym().longValue()) {
/* 119 */                   error.append("鍑忓皯鏃堕棿灏忎簬涓氬姟鏈?");
/* 120 */                   dto.setCheck(Boolean.valueOf(false));
/* 121 */                   dto.setError(error.toString());
/* 122 */                   batchList.add(dto);
/*     */                   continue;
/*     */                 } 
/* 125 */                 if (!"1".equals(dto.getAae160().toString()) && !"2".equals(dto.getAae160().toString()) && !"3".equals(dto.getAae160().toString()) && !"4".equals(dto.getAae160().toString()) && 
/* 126 */                   !"5".equals(dto.getAae160().toString()) && !"6".equals(dto.getAae160().toString()) && !"7".equals(dto.getAae160().toString()) && !"8".equals(dto.getAae160().toString())) {
/* 127 */                   error.append("鍑忓皯鍘熷洜浠ｇ爜涓?-8涔嬮棿!");
/* 128 */                   dto.setCheck(Boolean.valueOf(false));
/* 129 */                   dto.setError(error.toString());
/* 130 */                   batchList.add(dto);
/*     */                   
/*     */                   continue;
/*     */                 } 
/*     */                 
/* 135 */                 String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 136 */                 if (aae135.equalsIgnoreCase("Error")) {
/* 137 */                   error.append("韬唤璇佹牸寮忎笉瀵?");
/* 138 */                   dto.setCheck(Boolean.valueOf(false));
/* 139 */                   dto.setError(error.toString());
/* 140 */                   batchList.add(dto);
/*     */                   continue;
/*     */                 } 
/* 143 */                 dto.setAae135(aae135);
/*     */                 
/* 145 */                 List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/* 146 */                 if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0) {
/* 147 */                   dto.setCheck(Boolean.valueOf(false));
/* 148 */                   dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/* 149 */                   batchList.add(dto); continue;
/*     */                 } 
/* 151 */                 if (ac01Lst.size() > 1) {
/* 152 */                   dto.setCheck(Boolean.valueOf(false));
/* 153 */                   dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯!");
/* 154 */                   batchList.add(dto);
/*     */                   continue;
/*     */                 } 
/* 157 */                 if (!dto.getAac003().equals(((Ac01)ac01Lst.get(0)).getAac003())) {
/* 158 */                   dto.setCheck(Boolean.valueOf(false));
/* 159 */                   dto.setError("鏁版嵁搴撲腑鐨勫悕瀛椾负" + ((Ac01)ac01Lst.get(0)).getAac003() + "涓庡鍏ョ殑鍚嶅瓧瀵逛笉涓?");
/* 160 */                   batchList.add(dto);
/*     */                   continue;
/*     */                 } 
/* 163 */                 aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/*     */ 
/*     */ 
/*     */                 
/* 167 */                 List<Ac20> insureList = null;
/* 168 */                 if (aac001 != null) {
/* 169 */                   insureList = bs.findInsureInfo(aac001, aaz001);
/* 170 */                   if (insureList == null || insureList.isEmpty()) {
/* 171 */                     error.append("鍦ㄦ湰鍗曚綅涓嶆槸鍦ㄨ亴姝ｅ父鐨勫弬淇濈即璐?");
/* 172 */                     dto.setCheck(Boolean.valueOf(false));
/* 173 */                     dto.setError(error.toString());
/* 174 */                     dto.setAac001(aac001);
/* 175 */                     batchList.add(dto);
/*     */                     
/*     */                     continue;
/*     */                   } 
/* 179 */                   Long time = syscal.getOpym();
/* 180 */                   List<Ac02DTO> list = upbs.yltxcheck(aac001);
/* 181 */                   if (list != null && list.isEmpty()) {
/* 182 */                     String aac004 = ((Ac02DTO)list.get(0)).getAac004();
/* 183 */                     Long aac006 = ((Ac02DTO)list.get(0)).getAac006();
/* 184 */                     Long flag1 = Long.valueOf(Long.valueOf(aac006.toString().substring(0, 4)).longValue() * 12L + Long.valueOf(aac006.toString().substring(4, 6)).longValue());
/* 185 */                     Long flag2 = Long.valueOf(Long.valueOf(time.toString().substring(0, 4)).longValue() * 12L + Long.valueOf(time.toString().substring(4, 6)).longValue());
/* 186 */                     Long long_1 = Long.valueOf(flag2.longValue() - flag1.longValue());
/* 187 */                     if (aac004.equals("1")) {
/* 188 */                       if (long_1.longValue() > 720L || long_1.longValue() == 720L) {
/* 189 */                         error.append("璇ヤ汉鍛樺凡缁忓埌浜嗛€€浼戝勾榫?");
/* 190 */                         dto.setCheck(Boolean.valueOf(false));
/* 191 */                         dto.setError(error.toString());
/* 192 */                         dto.setAac001(aac001);
/* 193 */                         batchList.add(dto);
/*     */                         continue;
/*     */                       } 
/* 196 */                     } else if (aac004.equals("2") && (
/* 197 */                       long_1.longValue() > 660L || long_1.longValue() == 660L)) {
/* 198 */                       error.append("璇ヤ汉鍛樺凡缁忓埌浜嗛€€浼戝勾榫?");
/* 199 */                       dto.setCheck(Boolean.valueOf(false));
/* 200 */                       dto.setError(error.toString());
/* 201 */                       dto.setAac001(aac001);
/* 202 */                       batchList.add(dto);
/*     */ 
/*     */                       
/*     */                       continue;
/*     */                     } 
/*     */                   } 
/*     */                   
/* 209 */                   int y = 0;
/* 210 */                   List<KeyAndValueDTO<Long, String>> dtoLst = upbs.checkac20LstThree(aac001);
/* 211 */                   if (dtoLst != null && !dtoLst.isEmpty()) {
/* 212 */                     for (int g = 0; g < dtoLst.size(); g++) {
/* 213 */                       if (Long.valueOf(((Long)((KeyAndValueDTO)dtoLst.get(g)).getKey()).toString().substring(0, 6)).longValue() > dto.getAae035().longValue()) {
/* 214 */                         error.append(String.valueOf(((KeyAndValueDTO)dtoLst.get(g)).getValue()) + "鐨勭即璐规椂闂? + ((KeyAndValueDTO)dtoLst.get(g)).getKey() + "澶т簬鍑忓皯鏃堕棿!");
/* 215 */                         y = 1;
/*     */                       } 
/*     */                     } 
/* 218 */                     if (y == 1) {
/* 219 */                       dto.setCheck(Boolean.valueOf(false));
/* 220 */                       dto.setError(error.toString());
/* 221 */                       dto.setAac001(aac001);
/* 222 */                       batchList.add(dto);
/*     */                       
/*     */                       continue;
/*     */                     } 
/*     */                   } 
/* 227 */                   boolean flag = upbs.checkAac001(aac001, aaz001, syscal.getOpym());
/* 228 */                   if (!flag) {
/* 229 */                     error.append("鍦ㄥ悓涓€涓笟鍔℃湡鍚屼竴涓崟浣嶅仛杩囧鍑忓彉鍔紒");
/* 230 */                     dto.setCheck(Boolean.valueOf(false));
/*     */                   } 
/*     */                 } 
/*     */                 
/* 234 */                 dto.setAac001(aac001);
/* 235 */                 dto.setCheck(Boolean.valueOf(true));
/* 236 */                 batchList.add(dto); continue; }  }  } 
/*     */         }  break;
/*     */       }  continue;
/* 239 */     }  return batchList;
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
/* 255 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 256 */     logDto.setAaa121("A20053");
/* 257 */     Long aaz002 = null;
/*     */     try {
/* 259 */       aaz002 = BusinessLogBS.initializeBusLog("A20053", "1");
/* 260 */     } catch (Exception e) {
/* 261 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 263 */     savedto.setAaz002(aaz002);
/* 264 */     BatchCutInsureEventBS bs = new BatchCutInsureEventBS();
/* 265 */     bs.save(savedto);
/* 266 */     AuditManager.addAudit(aaz002);
/* 267 */     return aaz002;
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
/* 282 */     HBSession session = HBUtil.getHBSession();
/* 283 */     CutInsureEventBS eventbs = new CutInsureEventBS();
/* 284 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 285 */     query.setLong("aaz002", aaz002.longValue());
/* 286 */     List<Aa50> listAa50 = query.list();
/* 287 */     if (listAa50.size() <= 0) {
/* 288 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 290 */     for (int i = 0; i < listAa50.size(); i++) {
/* 291 */       Aa50 aa50 = listAa50.get(i);
/* 292 */       if ("AC05".equalsIgnoreCase(aa50.getAaz309()))
/* 293 */         eventbs.load(aa50.getAaz308()); 
/* 294 */       if ("AC13".equalsIgnoreCase(aa50.getAaz309())) {
/* 295 */         eventbs.load2(aa50.getAaz308());
/*     */       }
/*     */     } 
/* 298 */     eventbs.audit(aaz002);
/*     */     
/* 300 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 301 */     Operationaudit audit = (Operationaudit)session.createQuery("from Operationaudit o where o.seno=:seno").setLong("seno", aaz002.longValue()).uniqueResult();
/* 302 */     audit.setAuopseno(Long.valueOf(OpLogManager.getOpseno()));
/* 303 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
/*     */     try {
/* 305 */       DxInterfaceBS.pltbdx_server(aaz002);
/* 306 */     } catch (Exception e) {
/*     */       
/* 308 */       throw new AppException("浜哄憳鍙傚姞淇濊皟鐢ㄧ煭鎭帴鍙ｅけ璐?);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\batchterminate\BatchCutInsureVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

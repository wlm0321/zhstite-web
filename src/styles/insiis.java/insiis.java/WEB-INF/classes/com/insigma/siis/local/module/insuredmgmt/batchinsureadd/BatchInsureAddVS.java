/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.batchinsureadd;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayBaseControlBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonCollectionRelationEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsuRegEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonInsureCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BatchInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BatchInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.BatchCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.EventInsureSaveBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.IEventInsureSave;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Batchcheck;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BatchInsureAddVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO> getInsureType(Long aaz001) throws AppException {
/*  58 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  59 */     return bs.getAae140KeyAndValue(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureDTO> getPersonInfo(String aae140, Long aaz001) throws AppException {
/*  65 */     BatchInsureBS bs = new BatchInsureBS();
/*  66 */     return bs.getPersonInfoAdd(aae140, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureDTO> getAac001FromExcuteExcel(String ab02Data) throws AppException {
/*  76 */     BatchInsureBS bs = new BatchInsureBS();
/*  77 */     return bs.getAac001FromExcuteExcel(ab02Data);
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
/*     */   public List<InsureDTO> getAae180ByPayBaseControl(String ab02Data, Double aae180) throws AppException {
/*  89 */     PayBaseControlBS bs = new PayBaseControlBS();
/*  90 */     Double aae180_final = aae180;
/*  91 */     JSONArray jList = JSONArray.fromObject(ab02Data);
/*  92 */     List<InsureDTO> insureList = EventInsureSaveBS.eventPersonnelInsureSave(jList, null, false, false, (IEventInsureSave)new Object(this, bs, aae180_final));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 100 */     return insureList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data, String aae140, String payBaseFlag) throws AppException {
/* 111 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/* 112 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/* 113 */     PersonInsureCheckBS personInsureCheckBS = new PersonInsureCheckBS();
/* 114 */     PersonnelInsuranceBS personInsureBs = new PersonnelInsuranceBS();
/* 115 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 116 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/* 117 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 118 */     for (int i = 0; i < ac01List.size(); i++) {
/* 119 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 120 */       boolean checked = jObj.getBoolean("check");
/* 121 */       if (checked) {
/* 122 */         Long aac001 = null;
/* 123 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 124 */         dto.setAac003(jObj.getString("aac003"));
/* 125 */         dto.setAae135(jObj.getString("aae135"));
/* 126 */         dto.setCheck(Boolean.valueOf(true));
/* 127 */         StringBuffer error = new StringBuffer();
/* 128 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 129 */         if (aae135.equalsIgnoreCase("Error")) {
/* 130 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 131 */           dto.setCheck(Boolean.valueOf(false));
/* 132 */           dto.setError(error.toString());
/* 133 */           batchList.add(dto);
/* 134 */           dto.setCheckid(i);
/* 135 */           dto.setSno(sno);
/* 136 */           dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 137 */           BatchCheckBS.save(dto, Batchcheck.class);
/*     */         } else {
/*     */           
/* 140 */           dto.setAae135(aae135);
/*     */           
/* 142 */           String sex = String.valueOf(idCardManageBS.getSexFromIdCard(dto.getAae135()));
/* 143 */           String birthday = idCardManageBS.getBirthdayFromIdCard(dto.getAae135());
/* 144 */           PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 145 */           if (personPubDto == null)
/* 146 */           { Long sysdate = DateUtil.sysDateToNum();
/* 147 */             Long age = Long.valueOf(sysdate.longValue() - DateUtil.strDateToNum(birthday).longValue());
/* 148 */             if ((age.longValue() > 160000L || age.longValue() < 600000L) && sex.equals("1")) {
/* 149 */               error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 150 */               dto.setCheck(Boolean.valueOf(false));
/* 151 */               dto.setError(error.toString());
/* 152 */               batchList.add(dto);
/* 153 */               dto.setCheckid(i);
/* 154 */               dto.setSno(sno);
/* 155 */               dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 156 */               BatchCheckBS.save(dto, Batchcheck.class);
/*     */             
/*     */             }
/* 159 */             else if ((age.longValue() > 160000L || age.longValue() < 500000L) && sex.equals("2")) {
/* 160 */               error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 161 */               dto.setCheck(Boolean.valueOf(false));
/* 162 */               dto.setError(error.toString());
/* 163 */               batchList.add(dto);
/* 164 */               dto.setCheckid(i);
/* 165 */               dto.setSno(sno);
/* 166 */               dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 167 */               BatchCheckBS.save(dto, Batchcheck.class);
/*     */             } else {
/*     */               
/* 170 */               error.append("杩樻病鐧昏鏃犳硶鍋氶櫓绉嶅鍔?");
/* 171 */               dto.setCheck(Boolean.valueOf(false));
/* 172 */               dto.setError(error.toString());
/* 173 */               batchList.add(dto);
/* 174 */               dto.setCheckid(i);
/* 175 */               dto.setSno(sno);
/* 176 */               dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 177 */               BatchCheckBS.save(dto, Batchcheck.class);
/*     */             }  }
/*     */           else
/* 180 */           { aac001 = personPubDto.getAac001();
/* 181 */             if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("1"))
/* 182 */             { error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 183 */               dto.setCheck(Boolean.valueOf(false));
/* 184 */               dto.setError(error.toString());
/* 185 */               batchList.add(dto);
/* 186 */               dto.setCheckid(i);
/* 187 */               dto.setSno(sno);
/* 188 */               dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 189 */               BatchCheckBS.save(dto, Batchcheck.class);
/*     */                }
/*     */             
/* 192 */             else if (!personInsureCheckBS.insureAgeCheck(aac001) && sex.equals("2"))
/* 193 */             { error.append("鍙備繚鐨勫勾榫勪笉鍦?6锛?0鍛ㄥ瞾涔嬮棿 ");
/* 194 */               dto.setCheck(Boolean.valueOf(false));
/* 195 */               dto.setError(error.toString());
/* 196 */               batchList.add(dto);
/* 197 */               dto.setCheckid(i);
/* 198 */               dto.setSno(sno);
/* 199 */               dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 200 */               BatchCheckBS.save(dto, Batchcheck.class);
/*     */                }
/*     */             
/* 203 */             else if (personInsureCheckBS.checkPersonInsureState(aac001))
/* 204 */             { error.append("渚涘吇鐘舵€佷笉鍏佽鍙備繚,璇峰厛缁堟渚涘吇 ");
/* 205 */               dto.setCheck(Boolean.valueOf(false));
/* 206 */               dto.setError(error.toString());
/* 207 */               batchList.add(dto);
/* 208 */               dto.setCheckid(i);
/* 209 */               dto.setSno(sno);
/* 210 */               dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 211 */               BatchCheckBS.save(dto, Batchcheck.class); }
/*     */             else
/*     */             
/* 214 */             { List<ArchiveregDTO.ArchiveInsurePara> pLst = personInsureBs.getPersonnelInsuranceInfo(aac001, "1", "1", aae140);
/* 215 */               if (pLst.size() > 0)
/*     */               
/* 217 */               { error.append("宸茬粡鍜屽崟浣嶅缓绔嬭繃濮旀墭鍏崇郴,鏃犳硶鍙備繚 ");
/* 218 */                 dto.setCheck(Boolean.valueOf(false));
/* 219 */                 dto.setError(error.toString());
/* 220 */                 batchList.add(dto);
/* 221 */                 dto.setCheckid(i);
/* 222 */                 dto.setSno(sno);
/* 223 */                 dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 224 */                 BatchCheckBS.save(dto, Batchcheck.class); }
/*     */               else
/*     */               
/* 227 */               { pLst = personInsureBs.getPersonnelInsuranceInfo(aac001, "1", "4", aae140);
/* 228 */                 if (pLst.size() > 0)
/* 229 */                 { error.append("宸茬粡鍜屽崟浣嶅缓绔嬭繃濮旀墭鍏崇郴,鏃犳硶鍙備繚 ");
/* 230 */                   dto.setCheck(Boolean.valueOf(false));
/* 231 */                   dto.setError(error.toString());
/* 232 */                   batchList.add(dto);
/* 233 */                   dto.setCheckid(i);
/* 234 */                   dto.setSno(sno);
/* 235 */                   dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 236 */                   BatchCheckBS.save(dto, Batchcheck.class); }
/*     */                 
/*     */                 else
/*     */                 
/* 240 */                 { dto.setAac001(aac001);
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */                   
/* 248 */                   dto.setError(error.toString());
/* 249 */                   batchList.add(dto);
/* 250 */                   dto.setCheckid(i);
/* 251 */                   dto.setSno(sno);
/* 252 */                   dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 253 */                   BatchCheckBS.save(dto, Batchcheck.class); }  }  }  } 
/*     */         } 
/*     */       } 
/* 256 */     }  batchList = BatchCheckBS.PersonBatchImportCheck(batchList, sno);
/* 257 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Double getAae180ByAaz001(Long aaz001) throws AppException {
/* 267 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 268 */     PayBaseControlBS payBs = new PayBaseControlBS();
/*     */     
/* 270 */     Double aae180 = Double.valueOf(0.0D);
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 275 */     return aae180;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ArchiveregDTO archiveregDto, String payBaseFlag) throws AppException {
/* 282 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 283 */     logDto.setAaa121("A20100");
/* 284 */     Long aaz002 = null;
/*     */     try {
/* 286 */       aaz002 = BusinessLogBS.initializeBusLog("A20002", "1");
/* 287 */     } catch (Exception e) {
/* 288 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 290 */     archiveregDto.setAaz002(aaz002);
/* 291 */     PersonInsuRegEventBS insuBs = new PersonInsuRegEventBS();
/* 292 */     PersonPublicBS personBs = new PersonPublicBS();
/* 293 */     PersonCollectionRelationEventBS relationBs = new PersonCollectionRelationEventBS();
/* 294 */     PersonnelInsuranceBS personInsureBs = new PersonnelInsuranceBS();
/*     */     
/* 296 */     JSONArray jList = JSONArray.fromObject(archiveregDto.getAb02Data());
/* 297 */     String aac050 = "12";
/* 298 */     for (int i = 0; i < jList.size(); i++) {
/* 299 */       JSONObject jObj = jList.getJSONObject(i);
/* 300 */       boolean checked = jObj.getBoolean("check");
/* 301 */       if (checked) {
/* 302 */         InsureDTO dto = new InsureDTO();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 309 */         archiveregDto.setAac001(jObj.getString("aac001"));
/*     */         
/* 311 */         Long aaz159 = personBs.getAaz159(Long.valueOf(archiveregDto.getAac001()), dto.getAae140());
/* 312 */         Long aaz157 = personBs.getAaz157(Long.valueOf(archiveregDto.getAac001()), dto.getAae140());
/* 313 */         archiveregDto.setAaz159(aaz159.toString());
/* 314 */         archiveregDto.setAaz157(aaz157.toString());
/* 315 */         archiveregDto.setAac050("30");
/*     */ 
/*     */         
/* 318 */         dto.setAaz289(Long.valueOf(jObj.getString("aaz289")));
/* 319 */         archiveregDto.setAac050("30");
/*     */         
/* 321 */         List<ArchiveregDTO.ArchiveInsurePara> pLst = personInsureBs.getPersonnelInsuranceInfo(Long.valueOf(archiveregDto.getAac001()), "1", "3", dto.getAae140());
/* 322 */         if (pLst.size() == 0) {
/* 323 */           pLst = personInsureBs.getPersonnelInsuranceInfo(Long.valueOf(archiveregDto.getAac001()), "4", "3", dto.getAae140());
/*     */         }
/* 325 */         archiveregDto.setAae200("0");
/* 326 */         if (pLst.size() > 0) {
/* 327 */           ArchiveregDTO.ArchiveInsurePara p = pLst.get(0);
/* 328 */           if (p.getAac013() != null) {
/* 329 */             archiveregDto.setAac013(p.getAac013());
/*     */           } else {
/* 331 */             archiveregDto.setAac013("9");
/*     */           } 
/* 333 */           if (p.getAae200() != null && !p.getAae200().toString().equalsIgnoreCase("")) {
/* 334 */             archiveregDto.setAae200(p.getAae200().toString());
/*     */           }
/*     */         } else {
/* 337 */           archiveregDto.setAac013(jObj.getString("aac013"));
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 342 */         if (dto.getAae140().equals("20")) {
/* 343 */           if (personInsureBs.checkIsInsured(Long.valueOf(jObj.getString("aac001")), "20")) {
/* 344 */             archiveregDto.setAac050("12");
/*     */           } else {
/* 346 */             archiveregDto.setAac050("11");
/*     */           } 
/* 348 */         } else if (!dto.getAae140().equalsIgnoreCase("21") && 
/* 349 */           !dto.getAae140().equalsIgnoreCase("22") && !dto.getAae140().equalsIgnoreCase("23")) {
/* 350 */           archiveregDto.setAac050("12");
/*     */         } 
/* 352 */         insuBs.setInsureDto(dto);
/* 353 */         insuBs.setArchiveregDto(archiveregDto);
/* 354 */         relationBs.setArchiveregDto(archiveregDto);
/* 355 */         relationBs.setAb02Dto(dto);
/* 356 */         insuBs.setEventFlag("1");
/* 357 */         insuBs.save();
/* 358 */         relationBs.save();
/*     */       } 
/*     */     } 
/* 361 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 372 */     PersonInsuRegEventBS insureBs = new PersonInsuRegEventBS();
/* 373 */     PersonCollectionRelationEventBS collectionBs = new PersonCollectionRelationEventBS();
/* 374 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, insureBs, collectionBs));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 408 */     String sql = "select distinct aac001,aae140,aae030 from Ac21 a where a.aae140 in ('20','22','23') and a.aaz308 in (select b.aaz308 from Aa50 b where b.aaz002=" + aaz002 + " and b.aaz309='AC21')";
/* 409 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 410 */     for (int i = 0; i < hmLst.size(); i++) {
/* 411 */       HashMap hp = hmLst.get(i);
/* 412 */       Long aac001 = Long.valueOf(hp.get("aac001").toString());
/* 413 */       Long long_1 = Long.valueOf(hp.get("aae030").toString());
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 421 */     (new PersonCollectionRelationEventBS()).batchInsureExtends(aaz002, "batchInsureadd");
/*     */     
/* 423 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\batchinsureadd\BatchInsureAddVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.batchinsureterminate;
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
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BatchInsureBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.BatchInsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInsuAlterEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.BatchCheckBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Batchcheck;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.BackEventDetailsDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundBackBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.FundBackEventBS;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class BatchInsureTerminateVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<KeyAndValueDTO> getInsureType(Long aaz001) throws AppException {
/*  65 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/*  66 */     return bs.getAae140KeyAndValue(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureDTO> getPersonInfo(String aae140, Long aaz001) throws AppException {
/*  74 */     BatchInsureBS bs = new BatchInsureBS();
/*  75 */     return bs.getPersonInfoTerm(aae140, aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureDTO> getAac001FromExcuteExcel(String ab02Data, String aae140) throws AppException {
/*  85 */     BatchInsureBS bs = new BatchInsureBS();
/*  86 */     return bs.getAac001FromExcuteExcel(ab02Data, aae140);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ab02Data, String aae140, Long aaz001) throws AppException {
/*  97 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  98 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  99 */     PersonnelInsuranceBS personInsureBs = new PersonnelInsuranceBS();
/* 100 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/* 101 */     JSONArray ac01List = JSONArray.fromObject(ab02Data);
/* 102 */     Long sno = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 103 */     for (int i = 0; i < ac01List.size(); i++) {
/* 104 */       JSONObject jObj = ac01List.getJSONObject(i);
/* 105 */       boolean checked = jObj.getBoolean("check");
/* 106 */       if (checked) {
/* 107 */         Long aac001 = null;
/* 108 */         BatchInsureAndTerminateDTO dto = new BatchInsureAndTerminateDTO();
/* 109 */         dto.setAac003(jObj.getString("aac003"));
/* 110 */         dto.setAae135(jObj.getString("aae135"));
/* 111 */         dto.setCheck(Boolean.valueOf(true));
/* 112 */         StringBuffer error = new StringBuffer();
/* 113 */         String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/* 114 */         if (aae135.equalsIgnoreCase("Error")) {
/* 115 */           error.append("韬唤璇佹牸寮忎笉瀵?");
/* 116 */           dto.setCheck(Boolean.valueOf(false));
/* 117 */           dto.setError(error.toString());
/* 118 */           batchList.add(dto);
/* 119 */           dto.setCheckid(i);
/* 120 */           dto.setSno(sno);
/* 121 */           dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 122 */           BatchCheckBS.save(dto, Batchcheck.class);
/*     */         } else {
/*     */           
/* 125 */           dto.setAae135(aae135);
/*     */           
/* 127 */           PersonPublicDTO personPubDto = personPublicBS.findPersonInfoByIdCard(dto.getAae135());
/* 128 */           if (personPubDto == null)
/* 129 */           { error.append("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/* 130 */             dto.setCheck(Boolean.valueOf(false));
/* 131 */             dto.setError(error.toString());
/* 132 */             batchList.add(dto);
/* 133 */             dto.setCheckid(i);
/* 134 */             dto.setSno(sno);
/* 135 */             dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 136 */             BatchCheckBS.save(dto, Batchcheck.class); }
/*     */           else
/*     */           
/* 139 */           { aac001 = personPubDto.getAac001();
/*     */             
/* 141 */             List<ArchiveregDTO.ArchiveInsurePara> pLst = personInsureBs.getPersonnelInsuranceInfo(aac001, "1", "1", aae140);
/* 142 */             if (pLst.size() <= 0)
/*     */             
/* 144 */             { error.append("娌℃湁鍜屽崟浣嶅缓绔嬭闄╃鐨勫鎵樺叧绯?鏃犳硶鍑忓皯");
/* 145 */               dto.setCheck(Boolean.valueOf(false));
/* 146 */               dto.setError(error.toString());
/* 147 */               batchList.add(dto);
/* 148 */               dto.setCheckid(i);
/* 149 */               dto.setSno(sno);
/* 150 */               dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 151 */               BatchCheckBS.save(dto, Batchcheck.class); }
/*     */             else
/*     */             
/* 154 */             { ArchiveregDTO.ArchiveInsurePara p = pLst.get(0);
/* 155 */               if (p.getAaz001() != null && !p.getAaz001().toString().equalsIgnoreCase(aaz001.toString()))
/* 156 */               { error.append("娌″湪鏈崟浣嶅弬淇濅絾鍦ㄥ叾瀹冨崟浣嶆湁鍙備繚淇℃伅,涓嶈兘鍋氬噺灏?");
/* 157 */                 dto.setCheck(Boolean.valueOf(false));
/* 158 */                 dto.setError(error.toString());
/* 159 */                 batchList.add(dto);
/* 160 */                 dto.setCheckid(i);
/* 161 */                 dto.setSno(sno);
/* 162 */                 dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 163 */                 BatchCheckBS.save(dto, Batchcheck.class); }
/*     */               else
/*     */               
/* 166 */               { String hql = "from Ac02 a where a.aac001=" + aac001 + " and a.aac008='1' and a.aae140='" + aae140 + "' and a.eac070 in ('1','2')";
/* 167 */                 List<Ac02> ac02List = ArchivesCommonBS.getQueryInfoByManulHQL(hql);
/* 168 */                 if (ac02List.size() > 0)
/* 169 */                 { dto.setCheck(Boolean.valueOf(false));
/* 170 */                   error.append("璇ヤ汉鍛樺凡缁忛€€浼?");
/* 171 */                   dto.setError(error.toString());
/* 172 */                   batchList.add(dto);
/* 173 */                   dto.setCheckid(i);
/* 174 */                   dto.setSno(sno);
/* 175 */                   dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 176 */                   BatchCheckBS.save(dto, Batchcheck.class); }
/*     */                 
/*     */                 else
/*     */                 
/* 180 */                 { dto.setAab033(p.getAab033());
/* 181 */                   dto.setAaz289(p.getAaz289());
/* 182 */                   dto.setAaz157(p.getAaz157());
/* 183 */                   dto.setAae030(p.getAae030().toString());
/*     */                   
/* 185 */                   dto.setAac001(aac001);
/* 186 */                   dto.setError(error.toString());
/* 187 */                   batchList.add(dto);
/* 188 */                   dto.setCheckid(i);
/* 189 */                   dto.setSno(sno);
/* 190 */                   dto.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 191 */                   BatchCheckBS.save(dto, Batchcheck.class); }  }  }  } 
/*     */         } 
/*     */       } 
/* 194 */     }  batchList = BatchCheckBS.PersonBatchImportCheck(batchList, sno);
/* 195 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(ArchiveregDTO archiveregDto) throws AppException {
/* 202 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 203 */     logDto.setAaa121("A20007");
/* 204 */     Long aaz002 = null;
/*     */     try {
/* 206 */       aaz002 = BusinessLogBS.initializeBusLog("A20007", "1");
/* 207 */     } catch (Exception e) {
/* 208 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 210 */     PersonnelInsuranceBS countBs = new PersonnelInsuranceBS();
/* 211 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/* 212 */     JSONArray jList = JSONArray.fromObject(archiveregDto.getAb02Data());
/*     */     
/* 214 */     for (int i = 0; i < jList.size(); i++) {
/* 215 */       JSONObject jObj = jList.getJSONObject(i);
/* 216 */       boolean checked = jObj.getBoolean("check");
/* 217 */       if (checked) {
/* 218 */         InsureDTO insureDto = new InsureDTO();
/* 219 */         insureDto.setAae140(jObj.getString("aae140"));
/* 220 */         insureDto.setAaz289(Long.valueOf(jObj.getString("aaz289")));
/*     */         
/* 222 */         insureDto.setAab033(jObj.getString("aab033"));
/* 223 */         archiveregDto.setAac001(jObj.getString("aac001"));
/* 224 */         archiveregDto.setAaz157(jObj.getString("aaz157"));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 234 */         alterBs.setInsureDto(insureDto);
/* 235 */         alterBs.setArchiveregDto(archiveregDto);
/* 236 */         alterBs.setFlag("A20007");
/* 237 */         int count = countBs.countPersonnelInsuranceInfo(Long.valueOf(jObj.getString("aac001")), "count");
/* 238 */         if (count <= 1) {
/* 239 */           throw new AppException(String.valueOf(jObj.getString("aac003")) + "鍙弬淇濅竴涓櫓绉嶄笉鍏佽鍐嶅噺");
/*     */         }
/*     */         
/* 242 */         alterBs.save();
/* 243 */         if (archiveregDto.isCheck()) {
/* 244 */           FundBackEventBS bs = new FundBackEventBS();
/* 245 */           FundBackBS backBs = new FundBackBS();
/*     */           
/* 247 */           List<BackEventDetailsDTO> backeventdetailsDTOList = new ArrayList<BackEventDetailsDTO>();
/* 248 */           SysCal syscal = new SysCal();
/* 249 */           Long long_ = syscal.getOpym();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 282 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 291 */     PersonInsuAlterEventBS alterBs = new PersonInsuAlterEventBS();
/* 292 */     FundBackEventBS fundBackBs = new FundBackEventBS();
/* 293 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this, alterBs, fundBackBs));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 328 */       (new PersonInsuAlterEventBS()).batchInsureTerminateExtends(aaz002, "batchinsureterminate");
/* 329 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 330 */     } catch (Exception e) {
/* 331 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\batchinsureterminate\BatchInsureTerminateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

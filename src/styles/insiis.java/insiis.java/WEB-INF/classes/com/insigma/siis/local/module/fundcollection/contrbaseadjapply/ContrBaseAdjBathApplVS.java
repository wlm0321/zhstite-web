/*     */ package WEB.com.insigma.siis.local.module.fundcollection.contrbaseadjapply;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.IdCardManageBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseAdjBathApplEventBS;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.Ab02DataDTO;
/*     */ import com.insigma.siis.local.module.fundcollection.contrbaseadjapply.ContrBaseAdjBathApplDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*     */ public class ContrBaseAdjBathApplVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<InsureDTO> checkUnitsInsureState(Long aaz001) throws AppException {
/*  37 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  38 */     List<InsureDTO> lst = bs.getUnitsInfotwo(aaz001);
/*  39 */     return lst;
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
/*  50 */     UnitsPublicBS bs = new UnitsPublicBS();
/*  51 */     return bs.findPersonInfoByAaz001(aaz001);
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
/*     */   public List<BatchInsureAndTerminateDTO> checkPersonBatchInsure(String ac01Data, Long aaz001) throws AppException {
/*  67 */     IdCardManageBS idCardManageBS = new IdCardManageBS();
/*  68 */     PersonPublicBS personPublicBS = new PersonPublicBS();
/*  69 */     ShuXingAlterBS bs = new ShuXingAlterBS();
/*  70 */     List<BatchInsureAndTerminateDTO> batchList = new ArrayList<BatchInsureAndTerminateDTO>();
/*  71 */     JSONArray ac01List = JSONArray.fromObject(ac01Data);
/*  72 */     for (int i = 0; i < ac01List.size(); i++) {
/*  73 */       BatchInsureAndTerminateDTO dto; JSONObject jObj = ac01List.getJSONObject(i);
/*  74 */       boolean checked = jObj.getBoolean("check");
/*  75 */       if (checked)
/*  76 */       { Long aac001 = null;
/*  77 */         dto = new BatchInsureAndTerminateDTO();
/*  78 */         if (jObj.containsKey("aac003"))
/*  79 */         { dto.setAac003(jObj.getString("aac003"));
/*     */ 
/*     */ 
/*     */           
/*  83 */           dto.setAae135(jObj.getString("aae135"));
/*  84 */           dto.setCheck(Boolean.valueOf(true));
/*  85 */           StringBuffer error = new StringBuffer();
/*  86 */           String aae135 = idCardManageBS.checkIdCard(dto.getAae135());
/*  87 */           if (aae135.equalsIgnoreCase("Error")) {
/*  88 */             error.append("韬唤璇佹牸寮忎笉瀵?");
/*  89 */             dto.setCheck(Boolean.valueOf(false));
/*  90 */             dto.setError(error.toString());
/*  91 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/*  94 */           dto.setAae135(aae135);
/*     */           
/*  96 */           List<Ac01> ac01Lst = personPublicBS.findcheckPersonInfoByIdCard(dto.getAae135());
/*  97 */           if (ac01Lst == null || ac01Lst.isEmpty() || ac01Lst.size() <= 0) {
/*  98 */             dto.setCheck(Boolean.valueOf(false));
/*  99 */             dto.setError("浜哄憳杩樻湭鍋氬熀鏈俊鎭櫥璁?");
/* 100 */             batchList.add(dto); continue;
/*     */           } 
/* 102 */           if (ac01Lst.size() > 1) {
/* 103 */             dto.setCheck(Boolean.valueOf(false));
/* 104 */             dto.setError("浜哄憳鍩烘湰淇℃伅鐧昏瀛樺湪澶氭潯 ");
/* 105 */             batchList.add(dto);
/*     */             continue;
/*     */           } 
/* 108 */           aac001 = ((Ac01)ac01Lst.get(0)).getAac001();
/*     */ 
/*     */           
/* 111 */           List<Ac20> insureList = null;
/* 112 */           if (aac001 != null)
/* 113 */           { insureList = bs.findInsureBathApplyInfo(aac001, aaz001);
/* 114 */             if (insureList == null || insureList.isEmpty())
/* 115 */             { error.append("鍦ㄦ湰鍗曚綅涓嶆槸姝ｅ父鐨勫弬淇濈即璐?);
/* 116 */               dto.setCheck(Boolean.valueOf(false));
/* 117 */               dto.setError(error.toString());
/* 118 */               dto.setAac001(aac001);
/* 119 */               batchList.add(dto); }
/*     */             else
/*     */             
/* 122 */             { dto.setAac001(aac001);
/* 123 */               dto.setCheck(Boolean.valueOf(true));
/* 124 */               dto.setEac066(((Ac20)insureList.get(0)).getEac066());
/*     */               
/* 126 */               batchList.add(dto); }  continue; }  } else { break; }  } else { continue; }  batchList.add(dto);
/*     */     } 
/*     */     
/* 129 */     return batchList;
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
/*     */   public void save(ContrBaseAdjBathApplDTO dto) throws AppException {
/* 143 */     Long aaz002 = null;
/*     */     try {
/* 145 */       aaz002 = BusinessLogBS.initializeBusLog("A20013", "1");
/* 146 */     } catch (Exception e) {
/* 147 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 149 */     dto.setAaz002(aaz002);
/* 150 */     ContrBaseAdjBathApplEventBS eventbs = new ContrBaseAdjBathApplEventBS();
/* 151 */     List<Ab02DataDTO> ab02Lstnew = new ArrayList<Ab02DataDTO>();
/* 152 */     List<Ab02DataDTO> ab02List = dto.getAb02DataList();
/* 153 */     for (int p = 0; p < ab02List.size(); p++) {
/* 154 */       Ab02DataDTO ab02s = ab02List.get(p);
/* 155 */       if (ab02Lstnew == null || ab02Lstnew.isEmpty()) {
/* 156 */         Ab02DataDTO ab02 = new Ab02DataDTO();
/* 157 */         CopyIgnoreProperty.copy(ab02s, ab02);
/* 158 */         ab02Lstnew.add(ab02);
/*     */       } else {
/* 160 */         int jj = 0;
/* 161 */         String aae140 = ab02s.getAae140();
/* 162 */         for (int j = 0; j < ab02Lstnew.size(); j++) {
/* 163 */           if (((Ab02DataDTO)ab02Lstnew.get(j)).getAae140().equalsIgnoreCase(aae140)) {
/* 164 */             jj = 1;
/*     */             break;
/*     */           } 
/*     */         } 
/* 168 */         if (jj == 0) {
/* 169 */           Ab02DataDTO ab02 = new Ab02DataDTO();
/* 170 */           CopyIgnoreProperty.copy(ab02s, ab02);
/* 171 */           ab02Lstnew.add(ab02);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 177 */     if (ab02Lstnew != null && !ab02Lstnew.isEmpty()) {
/* 178 */       dto.setAb02DataList(ab02Lstnew);
/*     */     } else {
/* 180 */       throw new AppException("璇ュ崟浣嶆病鏈夎璋冩暣鍩烘暟鐨勯櫓绉?);
/*     */     } 
/*     */     
/* 183 */     eventbs.save(dto);
/* 184 */     AuditManager.addAudit(aaz002);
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
/* 200 */     HBSession session = HBUtil.getHBSession();
/* 201 */     ContrBaseAdjBathApplEventBS eventbs = new ContrBaseAdjBathApplEventBS();
/* 202 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 203 */     query.setLong("aaz002", aaz002.longValue());
/* 204 */     List<Aa50> listAa50 = query.list();
/* 205 */     if (listAa50.size() <= 0) {
/*     */       return;
/*     */     }
/*     */     
/* 209 */     for (int i = 0; i < listAa50.size(); i++) {
/* 210 */       Aa50 aa50 = listAa50.get(i);
/* 211 */       if ("AC36".equalsIgnoreCase(aa50.getAaz309()))
/*     */         try {
/* 213 */           eventbs.audit(aa50.getAaz308());
/* 214 */         } catch (Exception e) {
/* 215 */           throw new AppException("淇濆瓨浜哄憳缂磋垂宸ヨ祫鍙樻洿浜嬩欢鍑洪敊", e);
/*     */         }  
/*     */     } 
/* 218 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\contrbaseadjapply\ContrBaseAdjBathApplVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

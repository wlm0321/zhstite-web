/*     */ package WEB.com.insigma.siis.local.module.insuredmgmt.mergeemployee;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonnelInsuranceDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.MergeEmployeeBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.MergeEmployeeDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.AuditingBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MergeEmployeeVS
/*     */   extends VSSupport
/*     */ {
/*     */   public Boolean checkEac001IsMainEac001OrNot(String eac001) throws AppException {
/*  62 */     return Boolean.valueOf(true);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PersonPublicDTO findPersonInfo(String eac001, String aae135) throws AppException {
/*  73 */     PersonPublicBS bs = new PersonPublicBS();
/*  74 */     PersonPublicDTO dto = new PersonPublicDTO();
/*  75 */     if (eac001 != null && !eac001.equalsIgnoreCase("")) {
/*  76 */       PersonInfoDTO infoDto = bs.getPersonInfo(eac001);
/*  77 */       if (!AuditingBS.checkPersonAuditing(infoDto.getAac001(), "A20074").booleanValue()) {
/*  78 */         throw new AppException("璇ヤ汉鍛樺凡缁忓仛杩囦汉鍛樺悎骞讹紝浣嗘湭瀹℃牳锛岃鍘诲鏍哥獥鍙ｏ紒");
/*     */       }
/*  80 */       dto.setAac001(infoDto.getAac001());
/*  81 */       dto.setAae135(infoDto.getAae135());
/*  82 */       dto.setAac003(infoDto.getAac003());
/*  83 */       dto.setEac001(eac001);
/*  84 */       dto.setAac007(infoDto.getAac007());
/*     */     } 
/*  86 */     if (dto.getAac001() == null && aae135 != null && !aae135.equalsIgnoreCase("")) {
/*  87 */       dto = bs.findPersonInfoByIdCard(aae135);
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
/*  98 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonnelInsuranceDTO> getPersonnelInsuranceInfo(Long aac001) throws AppException {
/* 108 */     PersonnelInsuranceBS bs = new PersonnelInsuranceBS();
/* 109 */     List<PersonnelInsuranceDTO> dtoLst = bs.getPersonnelInfo(aac001);
/* 110 */     return dtoLst;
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
/*     */   public void save(MergeEmployeeDTO dto) throws AppException {
/* 122 */     Long aaz002 = null;
/*     */     try {
/* 124 */       aaz002 = BusinessLogBS.initializeBusLog("A20074", "1");
/* 125 */     } catch (Exception e) {
/* 126 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 128 */     dto.setAaz002(aaz002);
/*     */     
/* 130 */     MergeEmployeeBS bs = new MergeEmployeeBS();
/* 131 */     bs.saveMergeEmployee(dto);
/* 132 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 139 */     MergeEmployeeBS bs = new MergeEmployeeBS();
/* 140 */     bs.auditMergeEmployee(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateInsure(String grid2Data) throws AppException {
/* 149 */     HBSession sess = HBUtil.getHBSession();
/* 150 */     JSONArray jList = JSONArray.fromObject(grid2Data);
/* 151 */     for (int i = 0; i < jList.size(); i++) {
/* 152 */       JSONObject jObj = jList.getJSONObject(i);
/* 153 */       if (jObj.containsKey("aaz159") && !jObj.getString("aaz159").equalsIgnoreCase("") && 
/* 154 */         jObj.containsKey("aac008") && !jObj.getString("aac008").equalsIgnoreCase("")) {
/* 155 */         Ac02 ac02 = (Ac02)sess.get(Ac02.class, Long.valueOf(jObj.getString("aaz159")));
/* 156 */         if (ac02 != null && ac02.getAaz159() != null) {
/* 157 */           ac02.setAac008(jObj.getString("aac008"));
/* 158 */           sess.update(ac02);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\mergeemployee\MergeEmployeeVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

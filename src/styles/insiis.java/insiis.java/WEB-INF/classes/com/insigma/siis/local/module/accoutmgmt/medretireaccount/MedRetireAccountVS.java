/*     */ package WEB.com.insigma.siis.local.module.accoutmgmt.medretireaccount;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedRetireAccountBS;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedRetireAccountDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindOrgInfoRtnDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrganizationPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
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
/*     */ public class MedRetireAccountVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<PersonInfoDTO> findPersonInfo(Long aac001) throws AppException {
/*  33 */     return (new PersonPublicBS()).getPersonInfo(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public FindOrgInfoRtnDTO getPerOrgInfo(Long aac001) throws AppException {
/*  43 */     return (new OrganizationPublicBS()).getPerOrgInfoByAac001(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MedRetireAccountDTO medRetireAccountDTO) throws AppException {
/*     */     Long aaz002, aaz308;
/*     */     try {
/*  53 */       aaz002 = BusinessLogBS.initializeBusLog("A20133", "1");
/*     */     }
/*  55 */     catch (Exception e) {
/*  56 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*  58 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  59 */     eventDto.setAaz002(aaz002);
/*  60 */     eventDto.setAaz309("Aca2");
/*     */     
/*     */     try {
/*  63 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  64 */     } catch (Exception e) {
/*  65 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  67 */     MedRetireAccountBS bs = new MedRetireAccountBS();
/*  68 */     JSONArray jList = JSONArray.fromObject(medRetireAccountDTO.getGridData());
/*  69 */     for (int i = 0; i < jList.size(); i++) {
/*  70 */       JSONObject jObj = jList.getJSONObject(i);
/*  71 */       if (jObj.containsKey("check") && !jObj.getString("check").equalsIgnoreCase("")) {
/*  72 */         boolean checked = jObj.getBoolean("check");
/*  73 */         if (checked) {
/*  74 */           MedRetireAccountDTO dto = new MedRetireAccountDTO();
/*  75 */           dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  76 */           dto.setAae041(Long.valueOf(jObj.getLong("aae041")));
/*  77 */           dto.setAae042(Long.valueOf(jObj.getLong("aae042")));
/*  78 */           dto.setAae180(Double.valueOf(jObj.getDouble("aae180")));
/*  79 */           dto.setAaz308(aaz308);
/*  80 */           dto.setAaz001(medRetireAccountDTO.getAaz001());
/*  81 */           dto.setFlag(medRetireAccountDTO.getFlag());
/*  82 */           bs.setMedAccountDto(dto);
/*  83 */           bs.save();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/*  88 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/*  98 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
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
/* 119 */       BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 120 */     } catch (Exception e) {
/* 121 */       throw new AppException("瀹℃牳浜嬩欢鍑洪敊", e);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\medretireaccount\MedRetireAccountVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

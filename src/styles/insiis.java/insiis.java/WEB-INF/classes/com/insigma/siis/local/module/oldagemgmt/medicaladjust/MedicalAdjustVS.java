/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.medicaladjust;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.MedicalAdjustBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.MedicalAdjustDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.medicaladjust.MedicalAdjustFormDTO;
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
/*     */ public class MedicalAdjustVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<PersonInfoDTO> checkAccountInfoIsRight(String info) throws AppException {
/*  32 */     List<PersonInfoDTO> items = new ArrayList<PersonInfoDTO>();
/*  33 */     JSONArray jList = JSONArray.fromObject(info);
/*     */     
/*  35 */     for (int i = 0; i < jList.size(); i++) {
/*  36 */       JSONObject jObj = jList.getJSONObject(i);
/*  37 */       PersonInfoDTO personInfoDTO = new PersonInfoDTO();
/*  38 */       personInfoDTO.setAac003(jObj.getString("aac003"));
/*  39 */       personInfoDTO.setAae135(jObj.getString("aae135"));
/*  40 */       personInfoDTO.setAae019(Double.valueOf(jObj.getDouble("aae019")));
/*  41 */       items.add(personInfoDTO);
/*     */     } 
/*     */     
/*  44 */     MedicalAdjustBS medicalAdjustBS = new MedicalAdjustBS();
/*  45 */     return medicalAdjustBS.checkAccountInfoIsRight(items);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> searchPersonInfo(String aac001, String aaz001) throws AppException {
/*  56 */     return (new MedicalAdjustBS()).searchPersonInfo(aac001, aaz001);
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
/*     */   public void save(MedicalAdjustFormDTO medicalAdjustFormDTO) throws AppException {
/*  71 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10016", "2");
/*     */     
/*  73 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA3");
/*     */ 
/*     */     
/*  76 */     SysCal syscal = new SysCal();
/*     */ 
/*     */     
/*  79 */     List<MedicalAdjustDTO> items = new ArrayList<MedicalAdjustDTO>();
/*  80 */     JSONArray jList = JSONArray.fromObject(medicalAdjustFormDTO.getItemsData());
/*     */     
/*  82 */     for (int i = 0; i < jList.size(); i++) {
/*  83 */       JSONObject jObj = jList.getJSONObject(i);
/*  84 */       MedicalAdjustDTO dto = new MedicalAdjustDTO();
/*  85 */       dto.setAaz308(aaz308);
/*  86 */       dto.setAaz002(aaz002);
/*  87 */       dto.setAae002(syscal.getPyym());
/*  88 */       dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*  89 */       dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*  90 */       dto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*  91 */       dto.setEkc008(Double.valueOf(jObj.getDouble("aae019")));
/*  92 */       items.add(dto);
/*     */     } 
/*     */     
/*  95 */     MedicalAdjustBS medicalAdjustBS = new MedicalAdjustBS();
/*  96 */     medicalAdjustBS.setItems(items);
/*     */ 
/*     */ 
/*     */     
/* 100 */     medicalAdjustBS.save();
/*     */     
/* 102 */     AuditManager.addAudit(aaz002);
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 115 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 123 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\medicaladjust\MedicalAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

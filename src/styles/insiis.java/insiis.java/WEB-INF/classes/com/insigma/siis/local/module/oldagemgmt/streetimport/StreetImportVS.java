/*     */ package WEB.com.insigma.siis.local.module.oldagemgmt.streetimport;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*     */ import com.insigma.siis.local.business.oldage.bs.StreetImportBS;
/*     */ import com.insigma.siis.local.business.oldage.bs.StreetImportDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.StreetImportSaveDTO;
/*     */ import com.insigma.siis.local.module.oldagemgmt.streetimport.StreetImportFormDTO;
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
/*     */ public class StreetImportVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<StreetImportDTO> checkInfoIsRight(String info) throws AppException {
/*  29 */     List<StreetImportDTO> items = new ArrayList<StreetImportDTO>();
/*  30 */     JSONArray jList = JSONArray.fromObject(info);
/*     */     
/*  32 */     for (int i = 0; i < jList.size(); i++) {
/*  33 */       JSONObject jObj = jList.getJSONObject(i);
/*  34 */       StreetImportDTO dto = new StreetImportDTO();
/*     */       
/*  36 */       if (jObj.containsKey("eac001")) {
/*  37 */         dto.setEac001(jObj.getString("eac001"));
/*     */       }
/*  39 */       if (jObj.containsKey("aac003")) {
/*  40 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/*  42 */       if (jObj.containsKey("aae135")) {
/*  43 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/*     */ 
/*     */ 
/*     */       
/*  48 */       items.add(dto);
/*     */     } 
/*  50 */     StreetImportBS streetImportBS = new StreetImportBS();
/*  51 */     return streetImportBS.checkInfoIsRight(items);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(StreetImportFormDTO streetImportFormDTO) throws AppException {
/*  58 */     Long aaz002 = BusinessLogBS.initializeBusLog("I10019", "2");
/*     */     
/*  60 */     Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "ICA9");
/*     */     
/*  62 */     SysCal syscal = new SysCal();
/*  63 */     StreetImportSaveDTO savedto = new StreetImportSaveDTO();
/*  64 */     savedto.setAaz308(aaz308);
/*  65 */     savedto.setAae002(syscal.getPyym());
/*  66 */     savedto.setAaz002(aaz002);
/*  67 */     savedto.setEab009(streetImportFormDTO.getEab009());
/*  68 */     savedto.setEab030(streetImportFormDTO.getEab030());
/*  69 */     savedto.setAae013(streetImportFormDTO.getAae013());
/*     */     
/*  71 */     StreetImportBS streetImportBS = new StreetImportBS();
/*  72 */     streetImportBS.setSavedto(savedto);
/*     */ 
/*     */     
/*  75 */     List<StreetImportDTO> items = new ArrayList<StreetImportDTO>();
/*  76 */     JSONArray jList = JSONArray.fromObject(streetImportFormDTO.getSaveData());
/*     */     
/*  78 */     for (int i = 0; i < jList.size(); i++) {
/*  79 */       JSONObject jObj = jList.getJSONObject(i);
/*  80 */       StreetImportDTO dto = new StreetImportDTO();
/*     */       
/*  82 */       if (jObj.containsKey("eac001")) {
/*  83 */         dto.setEac001(jObj.getString("eac001"));
/*     */       }
/*  85 */       if (jObj.containsKey("aae135")) {
/*  86 */         dto.setAae135(jObj.getString("aae135"));
/*     */       }
/*  88 */       if (jObj.containsKey("aac003")) {
/*  89 */         dto.setAac003(jObj.getString("aac003"));
/*     */       }
/*  91 */       if (jObj.containsKey("aaz159")) {
/*  92 */         dto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/*     */       }
/*  94 */       if (jObj.containsKey("aac001")) {
/*  95 */         dto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/*     */       }
/*  97 */       if (jObj.containsKey("aaz001")) {
/*  98 */         dto.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/*     */       }
/* 100 */       items.add(dto);
/*     */     } 
/*     */     
/* 103 */     streetImportBS.setItems(items);
/* 104 */     streetImportBS.save();
/*     */ 
/*     */     
/* 107 */     AuditManager.addAudit(aaz002);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 112 */     BusinessLogBS.eventAudit(aaz002, (IEventAudit)new Object(this));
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
/* 125 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\streetimport\StreetImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

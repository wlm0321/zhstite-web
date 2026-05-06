/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.IEventInsureSave;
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
/*     */ public class EventInsureSaveBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static <entityName> List<InsureDTO> eventPersonnelInsureSave(JSONArray jList, entityName entity, boolean checkFlag, boolean eaz036Check, IEventInsureSave iEventInsureSave) throws AppException {
/*  37 */     List<InsureDTO> insureLst = new ArrayList<InsureDTO>();
/*  38 */     SysCal syscal = new SysCal();
/*  39 */     for (int i = 0; i < jList.size(); i++) {
/*  40 */       JSONObject jObj = jList.getJSONObject(i);
/*  41 */       boolean checked = jObj.getBoolean("check");
/*     */       
/*  43 */       if (checked);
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
/*  72 */       if (checked && checkFlag) {
/*  73 */         StringBuffer errmsg = new StringBuffer();
/*  74 */         InsureDTO dto = new InsureDTO();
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
/*     */ 
/*     */         
/* 114 */         InsureDTO insureDto = iEventInsureSave.eventInsureSave(dto, entity);
/* 115 */         insureLst.add(insureDto);
/*     */       } 
/*     */     } 
/* 118 */     return insureLst;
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
/*     */ 
/*     */   
/*     */   public static <entityName> List<InsureDTO> eventPersonnelInsureBatchSave(JSONArray jList, entityName entity, boolean checkFlag, boolean eaz036Check, IEventInsureSave iEventInsureSave) throws AppException {
/* 136 */     List<InsureDTO> insureLst = new ArrayList<InsureDTO>();
/* 137 */     for (int i = 0; i < jList.size(); i++) {
/* 138 */       JSONObject jObj = jList.getJSONObject(i);
/* 139 */       boolean checked = jObj.getBoolean("check");
/* 140 */       if (checked && checkFlag) {
/* 141 */         StringBuffer errmsg = new StringBuffer();
/* 142 */         InsureDTO dto = new InsureDTO();
/* 143 */         if (jObj.containsKey("aab033") && !jObj.getString("aab033").equalsIgnoreCase("")) {
/* 144 */           dto.setAab033(jObj.getString("aab033"));
/*     */         } else {
/*     */           
/* 147 */           errmsg.append("寰佺即鏂瑰紡涓嶈兘涓虹┖锛?);
/*     */         } 
/* 149 */         if (jObj.containsKey("aaz289") && !jObj.getString("aaz289").equalsIgnoreCase("")) {
/* 150 */           dto.setAaz289(Long.valueOf(jObj.getString("aaz289")));
/*     */         } else {
/*     */           
/* 153 */           errmsg.append("寰佺即璐圭巼涓嶈兘涓虹┖锛岃纭鍚庨噸杈撱€?);
/*     */         } 
/*     */ 
/*     */ 
/*     */         
/* 158 */         dto.setAae140(jObj.getString("aae140"));
/* 159 */         if (!errmsg.toString().equals("")) {
/* 160 */           throw new AppException(errmsg.toString());
/*     */         }
/* 162 */         InsureDTO insureDto = iEventInsureSave.eventInsureSave(dto, entity);
/* 163 */         insureLst.add(insureDto);
/*     */       } 
/*     */     } 
/* 166 */     return insureLst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\EventInsureSaveBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

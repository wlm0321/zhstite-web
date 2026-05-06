/*     */ package WEB.com.insigma.siis.local.module.medicalmgmt.medorgmgmt;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kb01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kf04;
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
/*     */ public class MedOrgMgmtVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Kb01> query(MedOrgMgmtDTO momdto) {
/*  28 */     MedOrgMgmtBS mombs = new MedOrgMgmtBS();
/*  29 */     return mombs.query(momdto);
/*     */   }
/*     */   public List<Kf04> getPersonTypeInfo() throws AppException {
/*  32 */     return (new MedOrgMgmtBS()).getPersonTypeInfo();
/*     */   }
/*     */   public List<Kf04> findPersonTypeInfo(Long aaz107) throws AppException {
/*  35 */     return (new MedOrgMgmtBS()).findPersonTypeInfo(aaz107);
/*     */   }
/*     */   
/*     */   public MedOrgMgmtDTO getAaz107(String aaa027) throws AppException {
/*  39 */     return (new MedOrgMgmtBS()).getAaz107(aaa027);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MedOrgMgmtDTO momdto) throws AppException {
/*  47 */     String ekf005 = momdto.getEkf005();
/*  48 */     ekf005 = ekf005.substring(ekf005.indexOf("-") + 1, ekf005.length());
/*  49 */     momdto.setEkf005(ekf005);
/*  50 */     (new MedOrgMgmtBS()).save(momdto);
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
/*     */   public void modifyMed(MedOrgMgmtDTO momdto) throws AppException {
/*  85 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*  86 */     MedOrgMgmtBS mombs = new MedOrgMgmtBS();
/*  87 */     logDto.setAaa121("K10049");
/*     */     try {
/*  89 */       Long aaz002 = BusinessLogBS.initializeBusLog("K10049", "2");
/*  90 */       Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KZ02");
/*  91 */     } catch (Exception e) {
/*  92 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*     */     } 
/*     */ 
/*     */     
/*  96 */     mombs.modifyMed(momdto);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void stopMed(MedOrgMgmtDTO momdto) {
/* 105 */     MedOrgMgmtBS mombs = new MedOrgMgmtBS();
/* 106 */     JSONArray jList = JSONArray.fromObject(momdto.getGrid1Data());
/* 107 */     if (momdto.getFlag().equals("1")) {
/* 108 */       for (int i = 0; i < jList.size(); i++) {
/* 109 */         JSONObject jObj = jList.getJSONObject(i);
/*     */         
/* 111 */         if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/* 112 */           Long aaz107 = Long.valueOf(jObj.getLong("aaz107"));
/* 113 */           mombs.doNew(aaz107);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 117 */       for (int i = 0; i < jList.size(); i++) {
/* 118 */         JSONObject jObj = jList.getJSONObject(i);
/*     */         
/* 120 */         if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/* 121 */           Long aaz107 = Long.valueOf(jObj.getLong("aaz107"));
/* 122 */           mombs.stopMed(aaz107);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Kf04> queryKf04(MedOrgMgmtDTO momdto) {
/* 131 */     MedOrgMgmtBS mombs = new MedOrgMgmtBS();
/* 132 */     return mombs.queryKf04(momdto);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medorgmgmt\MedOrgMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

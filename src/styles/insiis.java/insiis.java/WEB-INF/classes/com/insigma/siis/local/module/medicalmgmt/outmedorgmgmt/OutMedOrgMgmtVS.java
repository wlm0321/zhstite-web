/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.outmedorgmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseCategoryDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.diseasecatalogmgmt.bs.DiseaseMgmtEventBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.MedOrgMgmtDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OutMedOrgMgmtBS;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ public class OutMedOrgMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(MedOrgMgmtDTO momdto) throws AppException {
/* 20 */     BusinessLogDTO logDto = new BusinessLogDTO();
/*    */ 
/*    */     
/* 23 */     if (momdto.getFlag() != null) {
/* 24 */       JSONArray jList = JSONArray.fromObject(momdto.getGrid1Data());
/* 25 */       for (int i = 0; i < jList.size(); i++) {
/* 26 */         JSONObject jObj = jList.getJSONObject(i);
/*    */         
/* 28 */         if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/* 29 */           Long aaz107 = Long.valueOf(jObj.getLong("aaz107"));
/* 30 */           (new OutMedOrgMgmtBS()).invalid(aaz107);
/*    */         } 
/*    */       } 
/*    */     } else {
/*    */       
/*    */       try {
/* 36 */         if (momdto.getAaz107() == null) {
/* 37 */           Long aaz002 = BusinessLogBS.initializeBusLog("K10048", "2");
/* 38 */           Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KB01");
/*    */         } else {
/* 40 */           Long aaz002 = BusinessLogBS.initializeBusLog("K10049", "2");
/* 41 */           Long aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KB01");
/*    */         }
/*    */       
/* 44 */       } catch (Exception e) {
/* 45 */         throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */       } 
/* 47 */       (new OutMedOrgMgmtBS()).save(momdto);
/*    */     } 
/*    */   }
/*    */   public MedOrgMgmtDTO getAkb020(String aaa027) throws AppException {
/* 51 */     return (new OutMedOrgMgmtBS()).getAkb020(aaa027);
/*    */   }
/*    */   public DiseaseCategoryDTO getIme(String ekz021) throws AppException {
/* 54 */     return (new DiseaseMgmtEventBS()).getIme(ekz021);
/*    */   }
/*    */   public MedOrgMgmtDTO getAaz107(String aaa027) throws AppException {
/* 57 */     return (new MedOrgMgmtBS()).getAaz107(aaa027);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\outmedorgmgmt\OutMedOrgMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

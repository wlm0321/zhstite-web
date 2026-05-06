/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.treatmentcatalog;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryListVerifyBS;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryMedCatalogDTO;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryMedDTO;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ public class InjuryListVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public InjuryMedCatalogDTO findAcountInfo(InjuryMedDTO medDTO) throws AppException {
/* 18 */     if (medDTO.getAke003().equals("1")) {
/* 19 */       return (new InjuryListVerifyBS()).findAcountInfoYP(medDTO);
/*    */     }
/*    */     
/* 22 */     return (new InjuryListVerifyBS()).findAcountInfoZL(medDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InjuryMedCatalogDTO qemDTO) throws AppException {
/* 29 */     JSONArray jList = JSONArray.fromObject(qemDTO.getGrid1Data());
/* 30 */     for (int i = 0; i < jList.size(); i++) {
/* 31 */       JSONObject jObj = jList.getJSONObject(i);
/*    */       
/* 33 */       HBSession sess = HBUtil.getHBSession();
/* 34 */       InjuryListVerifyBS bs = new InjuryListVerifyBS();
/* 35 */       if (!jObj.get("check").equals("") && jObj.getBoolean("check"))
/* 36 */         if (jObj.get("ake003").equals("1")) {
/* 37 */           bs.saveMedicine(jObj.getString("ake001"));
/* 38 */         } else if (jObj.get("ake003").equals("2")) {
/* 39 */           bs.saveTreatment(jObj.getString("ake001"));
/*    */         } else {
/* 41 */           throw new AppException(" 鏈煡鐩綍绫诲埆 ake003");
/*    */         }  
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\treatmentcatalog\InjuryListVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

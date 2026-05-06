/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.listverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.ListVerifyBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedCatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ListVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public MedCatalogDTO findAcountInfo(MedDTO medDTO) throws AppException {
/* 20 */     if (medDTO.getAke003().equals("1")) {
/* 21 */       return (new ListVerifyBS()).findAcountInfoYP(medDTO);
/*    */     }
/*    */     
/* 24 */     return (new ListVerifyBS()).findAcountInfoZL(medDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MedCatalogDTO qemDTO) throws AppException {
/* 31 */     HBSession sess = HBUtil.getHBSession();
/* 32 */     JSONArray jList = JSONArray.fromObject(qemDTO.getGrid1Data());
/* 33 */     if (qemDTO.getFlag().equals("1")) {
/* 34 */       for (int i = 0; i < jList.size(); i++) {
/* 35 */         JSONObject jObj = jList.getJSONObject(i);
/*    */ 
/*    */         
/* 38 */         ListVerifyBS bs = new ListVerifyBS();
/* 39 */         if (!jObj.get("check").equals("") && jObj.getBoolean("check")) {
/* 40 */           if (jObj.get("ake003").equals("1")) {
/* 41 */             bs.saveMedicine(jObj.getString("ake001"));
/* 42 */           } else if (jObj.get("ake003").equals("2")) {
/* 43 */             bs.saveTreatment(jObj.getString("ake001"));
/*    */           } 
/*    */         }
/*    */       } 
/*    */     }
/*    */ 
/*    */ 
/*    */     
/* 51 */     if (qemDTO.getFlag().equals("-1"))
/* 52 */       for (int i = 0; i < jList.size(); i++) {
/* 53 */         JSONObject jObj = jList.getJSONObject(i);
/*    */ 
/*    */         
/* 56 */         ListVerifyBS bs = new ListVerifyBS();
/* 57 */         if (!jObj.get("check").equals("") && jObj.getBoolean("check"))
/*    */         {
/* 59 */           bs.saveNo(jObj.getString("ake001"), jObj.getString("ake003"));
/*    */         }
/*    */       }  
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\listverify\ListVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.dependantparammgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.dependant.bs.DependantParamBS;
/*    */ import com.insigma.siis.local.business.dependant.bs.DependantParamDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class DependantParamVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<DependantParamDTO> retriveDependantParam() throws AppException {
/* 25 */     return (new DependantParamBS()).retriveDependantParam();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(DependantParamDTO dependantParamDTO) throws AppException {
/* 36 */     String delData = dependantParamDTO.getDelData();
/* 37 */     List<String> delLst = new ArrayList<String>();
/* 38 */     if (delData != null && !delData.equals("")) {
/* 39 */       JSONArray jsonDelArray = JSONArray.fromObject(delData);
/* 40 */       for (int j = 0; j < jsonDelArray.size(); j++) {
/* 41 */         String eac049 = jsonDelArray.getString(j);
/* 42 */         delLst.add(eac049);
/*    */       } 
/*    */     } 
/*    */     
/* 46 */     String jsonstr = dependantParamDTO.getGridItemData();
/* 47 */     JSONArray jsonArray = JSONArray.fromObject(jsonstr);
/* 48 */     List<DependantParamDTO> iaa5Lst = new ArrayList<DependantParamDTO>();
/* 49 */     for (int i = 0; i < jsonArray.size(); i++) {
/* 50 */       JSONObject jObj = jsonArray.getJSONObject(i);
/* 51 */       DependantParamDTO newDependantParamDTO = new DependantParamDTO();
/* 52 */       String eac049 = jObj.getString("eac049");
/* 53 */       Double aae019 = Double.valueOf(jObj.getString("aae019"));
/* 54 */       newDependantParamDTO.setEac049(eac049);
/* 55 */       newDependantParamDTO.setAae019(aae019);
/* 56 */       iaa5Lst.add(newDependantParamDTO);
/*    */     } 
/*    */     
/* 59 */     DependantParamBS dependantParamBS = new DependantParamBS();
/* 60 */     dependantParamBS.setDependantParamLst(iaa5Lst);
/* 61 */     dependantParamBS.setDelLst(delLst);
/* 62 */     dependantParamBS.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\dependantparammgmt\DependantParamVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.module.civiladmin.batchciviladminreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.CivilAdminBS;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.CivilAdminDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BatchCivilAdminRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void saveExcelToKl61(String grid) throws AppException {
/* 19 */     JSONArray jList = JSONArray.fromObject(grid);
/* 20 */     List<CivilAdminDTO> list = new ArrayList<CivilAdminDTO>();
/* 21 */     for (int i = 0; i < jList.size(); i++) {
/* 22 */       JSONObject jObj = jList.getJSONObject(i);
/* 23 */       boolean checked = jObj.getBoolean("check");
/* 24 */       if (checked) {
/* 25 */         CivilAdminDTO dto = new CivilAdminDTO();
/* 26 */         dto.setAac003(jObj.getString("aac003"));
/* 27 */         dto.setAae135(jObj.getString("aae135"));
/* 28 */         dto.setAkc021(jObj.getString("akc021"));
/* 29 */         dto.setEae020(jObj.getString("eae020"));
/* 30 */         dto.setAae030(Long.valueOf(jObj.getLong("aae030")));
/* 31 */         if (jObj.get("aae031") != null) {
/* 32 */           dto.setAae031(Long.valueOf(jObj.getLong("aae031")));
/*    */         }
/* 34 */         list.add(dto);
/*    */       } 
/*    */     } 
/*    */     
/* 38 */     CivilAdminBS bs = new CivilAdminBS();
/* 39 */     bs.saveInfoToKl61(list);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveInfoToKc61() throws AppException {
/* 47 */     CivilAdminBS bs = new CivilAdminBS();
/* 48 */     bs.saveFromKl61ToKc61();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civiladmin\batchciviladminreg\BatchCivilAdminRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.yearclear;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.YearClearBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.yearclear.YearClearDTO;
/*    */ import java.sql.SQLException;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class YearClearVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(YearClearDTO amdto) throws AppException {
/* 19 */     YearClearBS ambs = new YearClearBS();
/* 20 */     return ambs.query(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(YearClearDTO dto) throws AppException, SQLException {
/* 28 */     YearClearBS bs = new YearClearBS();
/*    */     
/* 30 */     if (dto.getAka028() == null || dto.getAka028().equals("")) {
/* 31 */       dto.setAka028("0");
/*    */     }
/* 33 */     String aaa121 = "K10095";
/* 34 */     Long aaz002 = BusinessLogBS.initializeBusLog(aaa121, "2");
/*    */     
/* 36 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 37 */     for (int i = 0; i < jList.size(); i++) {
/* 38 */       JSONObject jObj = jList.getJSONObject(i);
/* 39 */       boolean checked = jObj.getBoolean("check");
/* 40 */       if (checked) {
/*    */         Long aaz308; try {
/* 42 */           aaz308 = BusinessLogBS.initializeBusEvent(aaz002, "KF25");
/* 43 */         } catch (Exception e) {
/* 44 */           throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */         } 
/* 46 */         dto.setAaz107(Long.valueOf(jObj.getLong("aaz107")));
/* 47 */         dto.setAae044(jObj.getString("aae044"));
/* 48 */         dto.setAaz002(aaz002);
/* 49 */         dto.setAaz308(aaz308);
/* 50 */         dto.setEke108(jObj.getString("eae020"));
/* 51 */         bs.save(dto);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void saveTiaoZhen(YearClearDTO dto) throws Exception {
/* 57 */     (new YearClearBS()).saveTiaoZhen(dto);
/*    */   }
/*    */   
/*    */   public void saveToAll(String grid1Data) throws AppException {
/* 61 */     (new YearClearBS()).saveToAll(grid1Data);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\yearclear\YearClearVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.yearclearverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.YearClearVerifyBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.yearclearverify.YearClearVerifyDTO;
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
/*    */ public class YearClearVerifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(YearClearVerifyDTO amdto) throws AppException {
/* 23 */     YearClearVerifyBS bs = new YearClearVerifyBS();
/* 24 */     return bs.query(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveToAll(YearClearVerifyDTO dto) throws Exception {
/* 32 */     YearClearVerifyBS bs = new YearClearVerifyBS();
/* 33 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 34 */     YearClearVerifyDTO dto1 = new YearClearVerifyDTO();
/* 35 */     for (int i = 0; i < jList.size(); i++) {
/* 36 */       JSONObject jObj = jList.getJSONObject(i);
/* 37 */       boolean checked = jObj.getBoolean("check");
/* 38 */       String aae016 = jObj.getString("aae016");
/* 39 */       if (checked && aae016.equals("0")) {
/* 40 */         dto1.setAaz272(Long.valueOf(jObj.getLong("aaz272")));
/* 41 */         bs.save(dto1);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(YearClearVerifyDTO amdto) throws Exception {
/* 51 */     YearClearVerifyBS bs = new YearClearVerifyBS();
/* 52 */     if (amdto.getFlag().equals("3")) {
/* 53 */       saveToAll(amdto);
/*    */     }
/* 55 */     if (amdto.getFlag().equals("1")) {
/* 56 */       bs.save(amdto);
/*    */     }
/* 58 */     if (amdto.getFlag().equals("2"))
/* 59 */       bs.saveNoPass(amdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\yearclearverify\YearClearVerifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

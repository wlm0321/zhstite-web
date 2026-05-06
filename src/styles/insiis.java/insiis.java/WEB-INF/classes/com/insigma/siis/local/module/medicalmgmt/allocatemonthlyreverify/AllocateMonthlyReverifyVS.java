/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthlyreverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyReverifyBS;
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
/*    */ 
/*    */ 
/*    */ public class AllocateMonthlyReverifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/* 26 */     AllocateMonthlyReverifyBS amvbs = new AllocateMonthlyReverifyBS();
/* 27 */     return amvbs.query(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AllocateMonthlyDTO queryItem(AllocateMonthlyDTO amdto) {
/* 35 */     return (new AllocateMonthlyReverifyBS()).queryItem(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveToAll(AllocateMonthlyDTO amdto) throws Exception {
/* 43 */     AllocateMonthlyReverifyBS amvbs = new AllocateMonthlyReverifyBS();
/* 44 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 45 */     AllocateMonthlyDTO amdto1 = new AllocateMonthlyDTO();
/* 46 */     for (int i = 0; i < jList.size(); i++) {
/* 47 */       JSONObject jObj = jList.getJSONObject(i);
/* 48 */       boolean checked = jObj.getBoolean("check");
/* 49 */       String aae016 = jObj.getString("aae016");
/* 50 */       if (checked && aae016.equals("0")) {
/* 51 */         amdto1.setAaz272(Long.valueOf(jObj.getLong("aaz272")));
/* 52 */         amvbs.save(amdto1);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void save(AllocateMonthlyDTO amdto) throws Exception {
/* 58 */     AllocateMonthlyReverifyBS amvbs = new AllocateMonthlyReverifyBS();
/* 59 */     if (amdto.getFlag().equals("3")) {
/* 60 */       saveToAll(amdto);
/*    */     }
/* 62 */     if (amdto.getFlag().equals("1")) {
/* 63 */       amvbs.save(amdto);
/*    */     }
/* 65 */     if (amdto.getFlag().equals("2"))
/* 66 */       amvbs.saveNoPass(amdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthlyreverify\AllocateMonthlyReverifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

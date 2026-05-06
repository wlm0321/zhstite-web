/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsreverify;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsreverify.AllocateMonthlyDrgsDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.allocatemonthlydrgsreverify.AllocateMonthlyDrgsReverifyBS;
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
/*    */ public class AllocateMonthlyDrgsReverifyVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(AllocateMonthlyDrgsDTO amdto) throws AppException {
/* 25 */     AllocateMonthlyDrgsReverifyBS amvbs = new AllocateMonthlyDrgsReverifyBS();
/* 26 */     return amvbs.query(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public AllocateMonthlyDrgsDTO queryItem(AllocateMonthlyDrgsDTO amdto) {
/* 34 */     return (new AllocateMonthlyDrgsReverifyBS()).queryItem(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveToAll(AllocateMonthlyDrgsDTO amdto) throws Exception {
/* 42 */     AllocateMonthlyDrgsReverifyBS amvbs = new AllocateMonthlyDrgsReverifyBS();
/* 43 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 44 */     AllocateMonthlyDrgsDTO amdto1 = new AllocateMonthlyDrgsDTO();
/* 45 */     for (int i = 0; i < jList.size(); i++) {
/* 46 */       JSONObject jObj = jList.getJSONObject(i);
/* 47 */       boolean checked = jObj.getBoolean("check");
/* 48 */       String aae016 = jObj.getString("aae016");
/* 49 */       if (checked && aae016.equals("0")) {
/* 50 */         amdto1.setAaz272(Long.valueOf(jObj.getLong("aaz272")));
/* 51 */         amvbs.save(amdto1);
/*    */       } 
/*    */     } 
/*    */   }
/*    */   
/*    */   public void save(AllocateMonthlyDrgsDTO amdto) throws Exception {
/* 57 */     AllocateMonthlyDrgsReverifyBS amvbs = new AllocateMonthlyDrgsReverifyBS();
/* 58 */     if (amdto.getFlag().equals("3")) {
/* 59 */       saveToAll(amdto);
/*    */     }
/* 61 */     if (amdto.getFlag().equals("1")) {
/* 62 */       amvbs.save(amdto);
/*    */     }
/* 64 */     if (amdto.getFlag().equals("2"))
/* 65 */       amvbs.saveNoPass(amdto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthlydrgsreverify\AllocateMonthlyDrgsReverifyVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

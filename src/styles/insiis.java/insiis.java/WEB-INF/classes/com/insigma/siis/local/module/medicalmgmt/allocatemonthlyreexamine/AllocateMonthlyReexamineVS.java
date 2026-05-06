/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.allocatemonthlyreexamine;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateMonthlyReexamineBS;
/*    */ import java.sql.SQLException;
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
/*    */ public class AllocateMonthlyReexamineVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> query(AllocateMonthlyDTO amdto) throws AppException {
/* 26 */     AllocateMonthlyReexamineBS amrbs = new AllocateMonthlyReexamineBS();
/* 27 */     return amrbs.query(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(AllocateMonthlyDTO amdto) throws AppException, SQLException {
/* 36 */     AllocateMonthlyReexamineBS amrbs = new AllocateMonthlyReexamineBS();
/* 37 */     JSONArray jList = JSONArray.fromObject(amdto.getGrid1Data());
/* 38 */     for (int i = 0; i < jList.size(); i++) {
/* 39 */       JSONObject jObj = jList.getJSONObject(i);
/* 40 */       boolean checked = jObj.getBoolean("check");
/* 41 */       if (checked) {
/* 42 */         AllocateMonthlyDTO bsdto = new AllocateMonthlyDTO();
/* 43 */         bsdto.setAaz272(Long.valueOf(jObj.getLong("aaz272")));
/* 44 */         bsdto.setFlag(amdto.getFlag());
/* 45 */         amrbs.audit(bsdto);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\allocatemonthlyreexamine\AllocateMonthlyReexamineVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

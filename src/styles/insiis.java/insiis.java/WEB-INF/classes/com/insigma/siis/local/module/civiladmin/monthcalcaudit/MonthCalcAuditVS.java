/*    */ package WEB.com.insigma.siis.local.module.civiladmin.monthcalcaudit;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.MonthCalcAuditBS;
/*    */ import com.insigma.siis.local.business.civiladmin.bs.MonthlyDTO;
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
/*    */ public class MonthCalcAuditVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> getauditinfo(MonthlyDTO amdto) throws AppException {
/* 26 */     MonthCalcAuditBS auditbs = new MonthCalcAuditBS();
/* 27 */     return auditbs.queryAuditInfo(amdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(MonthlyDTO dto) throws AppException, SQLException {
/* 37 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 38 */     for (int i = 0; i < jList.size(); i++) {
/* 39 */       JSONObject jObj = jList.getJSONObject(i);
/* 40 */       boolean checked = jObj.getBoolean("check");
/* 41 */       if (checked) {
/* 42 */         MonthlyDTO monthlydto = new MonthlyDTO();
/* 43 */         monthlydto.setAaz272(Long.valueOf(jObj.getLong("aaz272")));
/* 44 */         MonthCalcAuditBS bs = new MonthCalcAuditBS();
/* 45 */         bs.save(monthlydto);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civiladmin\monthcalcaudit\MonthCalcAuditVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

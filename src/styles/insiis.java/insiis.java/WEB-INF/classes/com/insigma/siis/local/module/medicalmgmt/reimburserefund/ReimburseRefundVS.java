/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.reimburserefund;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.print.PrintManager;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.ApplyEspecialItemDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ExpenseMasterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.QueryExpMasterDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReimburseRefundBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.ReimburseRefundDTO;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ReimburseRefundVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<ExpenseMasterDTO> queryExpMaster(QueryExpMasterDTO qemDTO) throws AppException {
/* 34 */     return (new ReimburseRefundBS()).queryExpMaster(qemDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Long refund(ReimburseRefundDTO rrdto) throws AppException, SQLException {
/* 45 */     JSONArray jList = JSONArray.fromObject(rrdto.getKc24ListData());
/* 46 */     Long ezd001 = Long.valueOf(0L);
/* 47 */     for (int i = 0; i < jList.size(); i++) {
/* 48 */       JSONObject jObj = jList.getJSONObject(i);
/* 49 */       boolean checked = jObj.getBoolean("check");
/* 50 */       if (checked) {
/* 51 */         QueryExpMasterDTO qemDTO = new QueryExpMasterDTO();
/* 52 */         Long aaz216 = Long.valueOf(jObj.getLong("aaz216"));
/* 53 */         Long aae283 = Long.valueOf(jObj.getLong("aae283"));
/* 54 */         qemDTO.setAaz216(aaz216);
/* 55 */         qemDTO.setAae283(aae283);
/* 56 */         ezd001 = (new ReimburseRefundBS()).refund(qemDTO);
/*    */         
/* 58 */         PrintManager.addBillPrint("JX1021021", "", "ezd001 " + ezd001, true, 1);
/*    */       } 
/*    */     } 
/* 61 */     return ezd001;
/*    */   }
/*    */   
/*    */   public ApplyEspecialItemDTO queryItem(Long aaz216) throws AppException {
/* 65 */     return (new ReimburseRefundBS()).queryItem(aaz216);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\reimburserefund\ReimburseRefundVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

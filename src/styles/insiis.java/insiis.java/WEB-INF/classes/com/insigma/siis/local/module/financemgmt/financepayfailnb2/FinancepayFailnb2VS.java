/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financepayfailnb2;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancePayDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinancepayFailnb2BS;
/*    */ import com.insigma.siis.local.module.financemgmt.financepayfail2.FinancePayFail2DTO;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinancepayFailnb2VS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(FinancePayFail2DTO dto) throws AppException {
/* 19 */     JSONArray jList = JSONArray.fromObject(dto.getListData());
/* 20 */     FinancepayFailnb2BS bs = new FinancepayFailnb2BS();
/* 21 */     for (int i = 0; i < jList.size(); i++) {
/* 22 */       JSONObject jObj = jList.getJSONObject(i);
/* 23 */       String vouno = jObj.getString("vouno");
/* 24 */       List<FinancePayDTO> list = bs.queryPayInfo(vouno);
/* 25 */       bs.save(((FinancePayDTO)list.get(0)).getEzd001(), dto.getEad185());
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit(Long aaz002) throws AppException {
/* 35 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financepayfailnb2\FinancepayFailnb2VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

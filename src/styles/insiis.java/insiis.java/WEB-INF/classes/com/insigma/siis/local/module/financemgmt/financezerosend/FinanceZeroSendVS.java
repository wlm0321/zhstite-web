/*    */ package WEB.com.insigma.siis.local.module.financemgmt.financezerosend;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceSendDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceZeroSendBS;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class FinanceZeroSendVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<FinanceSendDTO> querySendInfo(Long aac001, Long begin, Long end) throws AppException {
/* 20 */     FinanceZeroSendBS bs = new FinanceZeroSendBS();
/* 21 */     return bs.querySendInfo(aac001, begin, end);
/*    */   }
/*    */   
/*    */   public void save(FinanceSendDTO dto) throws AppException {
/* 25 */     FinanceZeroSendBS bs = new FinanceZeroSendBS();
/* 26 */     JSONArray jList = JSONArray.fromObject(dto.getAdf2listData());
/* 27 */     for (int i = 0; i < jList.size(); i++) {
/* 28 */       JSONObject jObj = jList.getJSONObject(i);
/* 29 */       boolean checked = jObj.getBoolean("check");
/* 30 */       if (checked) {
/* 31 */         Long ezd001 = Long.valueOf(jObj.getLong("ezd001"));
/* 32 */         bs.save(ezd001);
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\financezerosend\FinanceZeroSendVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

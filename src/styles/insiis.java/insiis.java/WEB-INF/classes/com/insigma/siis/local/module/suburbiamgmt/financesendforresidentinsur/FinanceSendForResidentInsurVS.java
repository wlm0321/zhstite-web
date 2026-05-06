/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*    */ import com.insigma.siis.local.business.finance.bs.FinanceSendDTO;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur.FinanceSendForResidentDTO;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.financesendforresidentinsur.FinanceSendForResidentInsurBS;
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
/*    */ public class FinanceSendForResidentInsurVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PageQueryData querySendInfo(Long begin, Long end, String EAB009, int flag, int start, int limit) throws AppException {
/* 25 */     FinanceSendForResidentInsurBS bs = new FinanceSendForResidentInsurBS();
/*    */     
/* 27 */     return bs.querySendResideInfo(begin, end, EAB009, flag, start, limit);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FinanceSendDTO> getSendInfo(Long begin, Long end, String EAB009, int flag) throws AppException {
/* 34 */     FinanceSendForResidentInsurBS bs = new FinanceSendForResidentInsurBS();
/* 35 */     return bs.getSendResideInfo(begin, end, EAB009, flag);
/*    */   }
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
/*    */   public void delete(FinanceSendForResidentDTO dto) throws AppException {
/* 52 */     FinanceSendForResidentInsurBS bs = new FinanceSendForResidentInsurBS();
/*    */     
/* 54 */     JSONArray jList = JSONArray.fromObject(dto.getAdf2listData());
/* 55 */     for (int i = 0; i < jList.size(); i++) {
/* 56 */       JSONObject jObj = jList.getJSONObject(i);
/* 57 */       boolean checked = jObj.getBoolean("check");
/* 58 */       if (checked) {
/* 59 */         Long ezd001 = Long.valueOf(jObj.getLong("ezd001"));
/* 60 */         bs.deleteSendData(ezd001.longValue());
/*    */       } 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\financesendforresidentinsur\FinanceSendForResidentInsurVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

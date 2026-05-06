/*    */ package WEB.com.insigma.siis.local.module.financemgmt.perbankaccountmgmt;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.PerBankAccountDTO;
/*    */ import com.insigma.siis.local.business.finance.bs.PerBankAccountMgmtBS;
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
/*    */ public class PerBankAccountMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<PerBankAccountDTO> search(Long aac001) throws AppException {
/* 25 */     PerBankAccountMgmtBS bs = new PerBankAccountMgmtBS();
/* 26 */     return bs.search(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(PerBankAccountDTO BackAccDTO) throws AppException {
/* 34 */     PerBankAccountMgmtBS bs = new PerBankAccountMgmtBS();
/* 35 */     JSONArray jList = JSONArray.fromObject(BackAccDTO.getAc11Data());
/* 36 */     for (int i = 0; i < jList.size(); i++) {
/* 37 */       JSONObject jObj = jList.getJSONObject(i);
/* 38 */       PerBankAccountDTO dto = new PerBankAccountDTO();
/* 39 */       dto.setAaz304(Long.valueOf(jObj.getString("aaz304")));
/* 40 */       dto.setAac001(Long.valueOf(jObj.getString("aac001")));
/* 41 */       dto.setAae008(jObj.getString("aae008"));
/* 42 */       dto.setAae009(jObj.getString("aae009"));
/* 43 */       dto.setAae010(jObj.getString("aae010"));
/* 44 */       dto.setAaa082(jObj.getString("aaa082"));
/* 45 */       bs.save(dto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\perbankaccountmgmt\PerBankAccountMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

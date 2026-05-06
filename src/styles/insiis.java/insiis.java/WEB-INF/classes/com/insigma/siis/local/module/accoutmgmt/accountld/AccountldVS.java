/*    */ package WEB.com.insigma.siis.local.module.accoutmgmt.accountld;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.accountmanage.bs.AccountldBS;
/*    */ import com.insigma.siis.local.module.accoutmgmt.accountld.AccountldDTO;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class AccountldVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<AccountldDTO> checkPeople(Long aac001) throws AppException {
/* 18 */     List<AccountldDTO> list = (new AccountldBS()).checkpeople(aac001);
/* 19 */     return list;
/*    */   }
/*    */   
/*    */   public List<AccountldDTO> checkAccount(String queryData) throws AppException {
/* 23 */     List<AccountldDTO> items = new ArrayList<AccountldDTO>();
/* 24 */     JSONArray jList = JSONArray.fromObject(queryData);
/* 25 */     for (int i = 0; i < jList.size(); i++) {
/* 26 */       JSONObject jObj = jList.getJSONObject(i);
/* 27 */       AccountldDTO dto = new AccountldDTO();
/* 28 */       if (jObj.containsKey("aac003")) {
/* 29 */         dto.setAac003(jObj.getString("aac003"));
/*    */       }
/* 31 */       if (jObj.containsKey("aae135")) {
/* 32 */         dto.setAae135(jObj.getString("aae135"));
/*    */       }
/*    */ 
/*    */ 
/*    */ 
/*    */       
/* 38 */       items.add(dto);
/*    */     } 
/* 40 */     AccountldBS bs = new AccountldBS();
/* 41 */     return bs.checkAccount(items);
/*    */   }
/*    */   public void save(AccountldDTO dto) throws AppException {
/* 44 */     AccountldBS bs = new AccountldBS();
/* 45 */     if (dto.getFlag().equals("0")) {
/* 46 */       bs.save(dto);
/*    */     }
/* 48 */     if (dto.getFlag().equals("1"))
/* 49 */       bs.update(dto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\accoutmgmt\accountld\AccountldVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

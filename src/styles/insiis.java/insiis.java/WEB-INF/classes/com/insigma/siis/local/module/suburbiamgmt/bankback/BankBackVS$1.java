/*    */ package WEB.com.insigma.siis.local.module.suburbiamgmt.bankback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.siis.local.business.common.bs.Aa1aBS;
/*    */ import com.insigma.siis.local.business.common.bs.IEventAudit;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.BankBackBS;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.bankback.BankBackForm;
/*    */ import com.insigma.siis.local.module.suburbiamgmt.bankback.BankBackVS;
/*    */ import java.util.ArrayList;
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
/*    */ final class null
/*    */   implements IEventAudit
/*    */ {
/*    */   public void eventAudit(Long aaz308, String aaz309) throws AppException {
/* 58 */     String jsonStr = Aa1aBS.getForm(aaz002, aaz308).getJson();
/* 59 */     BankBackForm formdto = (BankBackForm)JSONObject.toBean(JSONObject.fromObject(jsonStr), BankBackForm.class);
/* 60 */     BankBackBS bs = new BankBackBS();
/*    */     
/* 62 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 63 */     JSONArray jList = JSONArray.fromObject(formdto.getSaveData());
/* 64 */     for (int i = 0; i < jList.size(); i++) {
/* 65 */       JSONObject jObj = jList.getJSONObject(i);
/* 66 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/* 67 */       if (jObj.containsKey("aae002")) {
/* 68 */         dto.setAae002(Long.valueOf(jObj.getLong("aae002")));
/*    */       }
/* 70 */       if (jObj.containsKey("eaz047")) {
/* 71 */         dto.setEaz047(Long.valueOf(jObj.getLong("eaz047")));
/*    */       }
/* 73 */       dto.setAac001(formdto.getAac001());
/* 74 */       items.add(dto);
/*    */     } 
/* 76 */     bs.setItems(items);
/* 77 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\bankback\BankBackVS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

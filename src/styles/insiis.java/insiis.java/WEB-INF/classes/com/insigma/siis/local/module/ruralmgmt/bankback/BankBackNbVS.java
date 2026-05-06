/*    */ package WEB.com.insigma.siis.local.module.ruralmgmt.bankback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BankAccountInfoDTO;
/*    */ import com.insigma.siis.local.business.ruralmgmt.bs.BankBackNbBS;
/*    */ import com.insigma.siis.local.business.suburbiamgmt.bs.AllAroundQueryDTO;
/*    */ import com.insigma.siis.local.module.ruralmgmt.bankback.BankBackNbForm;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class BankBackNbVS
/*    */   extends VSSupport {
/*    */   public AllAroundQueryDTO loadBasicMessage(Long aac001) throws AppException {
/* 17 */     BankBackNbBS bs = new BankBackNbBS();
/* 18 */     return bs.loadBasicMessage(aac001);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(BankBackNbForm formdto) throws AppException {
/* 23 */     BankBackNbBS bs = new BankBackNbBS();
/*    */     
/* 25 */     List<BankAccountInfoDTO> items = new ArrayList<BankAccountInfoDTO>();
/* 26 */     JSONArray jList = JSONArray.fromObject(formdto.getSaveData());
/* 27 */     for (int i = 0; i < jList.size(); i++) {
/* 28 */       JSONObject jObj = jList.getJSONObject(i);
/* 29 */       BankAccountInfoDTO dto = new BankAccountInfoDTO();
/* 30 */       if (jObj.containsKey("aae002")) {
/* 31 */         dto.setAae002(Long.valueOf(jObj.getLong("aae002")));
/*    */       }
/* 33 */       if (jObj.containsKey("eaz047")) {
/* 34 */         dto.setEaz047(Long.valueOf(jObj.getLong("eaz047")));
/*    */       }
/* 36 */       dto.setAac001(formdto.getAac001());
/* 37 */       items.add(dto);
/*    */     } 
/* 39 */     bs.setItems(items);
/* 40 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmgmt\bankback\BankBackNbVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

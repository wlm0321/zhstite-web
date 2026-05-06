/*    */ package WEB.com.insigma.siis.local.module.dependantmgmt.bankback;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.dependant.bs.BankBackBS;
/*    */ import com.insigma.siis.local.business.dependant.bs.BankBackDTO;
/*    */ import com.insigma.siis.local.business.oldage.bs.ArchivesQueryPayDTO;
/*    */ import com.insigma.siis.local.module.dependantmgmt.bankback.BankBackForm;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import net.sf.json.JSONArray;
/*    */ import net.sf.json.JSONObject;
/*    */ 
/*    */ public class BankBackVS
/*    */   extends VSSupport {
/*    */   public BankBackDTO loadPayInfo(Long aac001) throws AppException {
/* 17 */     BankBackBS bs = new BankBackBS();
/* 18 */     return bs.loadPayInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(BankBackForm formdto) throws AppException {
/* 24 */     BankBackBS bs = new BankBackBS();
/*    */     
/* 26 */     List<ArchivesQueryPayDTO> items = new ArrayList<ArchivesQueryPayDTO>();
/* 27 */     JSONArray jList = JSONArray.fromObject(formdto.getSaveData());
/* 28 */     BankBackDTO dto = new BankBackDTO();
/* 29 */     dto.setAac001(formdto.getAac001());
/* 30 */     List<ArchivesQueryPayDTO> list = new ArrayList<ArchivesQueryPayDTO>();
/* 31 */     for (int i = 0; i < jList.size(); i++) {
/* 32 */       JSONObject jObj = jList.getJSONObject(i);
/* 33 */       ArchivesQueryPayDTO Paydto = new ArchivesQueryPayDTO();
/* 34 */       if (jObj.containsKey("aae002")) {
/* 35 */         Paydto.setAae002(Long.valueOf(jObj.getLong("aae002")));
/*    */       }
/* 37 */       if (jObj.containsKey("eaz047")) {
/* 38 */         Paydto.setEaz047(Long.valueOf(jObj.getLong("eaz047")));
/*    */       }
/* 40 */       if (jObj.containsKey("eae003")) {
/* 41 */         Paydto.setEae003(jObj.getString("eae003"));
/*    */       }
/* 43 */       list.add(Paydto);
/*    */     } 
/* 45 */     dto.setList(list);
/* 46 */     bs.setBankBackDTO(dto);
/* 47 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\dependantmgmt\bankback\BankBackVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.module.financemgmt.founditem;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.finance.bs.FoundItemBS;
/*    */ import com.insigma.siis.local.business.finance.bs.FoundItemDTO;
/*    */ import java.util.List;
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
/*    */ public class FoundItemVS
/*    */   extends VSSupport
/*    */ {
/*    */   public Object saveAndUpdate(FoundItemDTO dto) throws AppException {
/* 25 */     FoundItemBS bs = new FoundItemBS();
/* 26 */     if (dto.getAaa007() != null && dto.getAaa007().trim().equals(""))
/* 27 */       dto.setAaa007(null); 
/* 28 */     if (bs.gemination(dto.getAaa157(), dto.getAad006())) {
/* 29 */       throw new AppException("宸插瓨鍦ㄨ鍩洪噾娆鹃」");
/*    */     }
/* 31 */     if (dto.getFlag() == 0) {
/* 32 */       bs.save(dto);
/*    */     } else {
/*    */       
/* 35 */       bs.update(dto);
/*    */     } 
/*    */     
/* 38 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<FoundItemDTO> query(String aaa007) throws AppException {
/* 49 */     return (new FoundItemBS()).query(aaa007);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public FoundItemDTO load(String aaa157) throws AppException {
/* 59 */     return (new FoundItemBS()).load(aaa157);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\financemgmt\founditem\FoundItemVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

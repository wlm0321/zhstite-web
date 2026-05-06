/*    */ package WEB.com.insigma.siis.local.module.civilrelief.troubledchildren;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilrelief.troubledchildren.TroubledchildrenBS;
/*    */ import com.insigma.siis.local.module.civilrelief.troubledchildren.HXK1DTO;
/*    */ import com.insigma.siis.local.module.civilrelief.troubledchildren.TroubledchildrenDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TroubledchildrenVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<HXK1DTO> takehxk1(Long aac001) throws AppException {
/* 18 */     TroubledchildrenBS bs = new TroubledchildrenBS();
/* 19 */     return bs.takeHXK1();
/*    */   }
/*    */ 
/*    */   
/*    */   public HXK1DTO checkPerson(HXK1DTO dto) throws AppException {
/* 24 */     return (new TroubledchildrenBS()).checkPerson(dto);
/*    */   }
/*    */ 
/*    */   
/*    */   public void save(TroubledchildrenDTO dto) throws Exception {
/* 29 */     TroubledchildrenBS bs = new TroubledchildrenBS();
/* 30 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilrelief\troubledchildren\TroubledchildrenVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

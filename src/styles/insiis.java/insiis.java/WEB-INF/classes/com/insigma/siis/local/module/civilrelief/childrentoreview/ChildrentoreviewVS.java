/*    */ package WEB.com.insigma.siis.local.module.civilrelief.childrentoreview;
/*    */ 
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilrelief.childrentoreview.ChildrentoreviewBS;
/*    */ import com.insigma.siis.local.module.civilrelief.childrentoreview.ChildrentoreviewDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ChildrentoreviewVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ChildrentoreviewDTO checkPerson(String aac001) throws Exception {
/* 13 */     return (new ChildrentoreviewBS()).checkPerson(aac001);
/*    */   }
/*    */   
/*    */   public void save(ChildrentoreviewDTO dto) throws Exception {
/* 17 */     ChildrentoreviewBS bs = new ChildrentoreviewBS();
/* 18 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilrelief\childrentoreview\ChildrentoreviewVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

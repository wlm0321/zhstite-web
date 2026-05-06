/*    */ package WEB.com.insigma.siis.local.module.civilrelief.childrendifficulties;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilrelief.childrendifficulties.ChildrendifficultiesBS;
/*    */ import com.insigma.siis.local.module.civilrelief.childrendifficulties.ChildrendifficultieDTO;
/*    */ import java.text.ParseException;
/*    */ 
/*    */ public class ChildrendifficultiesVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ChildrendifficultieDTO checkPerson(String aac001) throws Exception {
/* 13 */     return (new ChildrendifficultiesBS()).checkPerson(aac001);
/*    */   }
/*    */   
/*    */   public ChildrendifficultieDTO getSalvage(String hxk002, String hkc001, String aac001) throws Exception {
/* 17 */     return (new ChildrendifficultiesBS()).getSalvage(hxk002, hkc001, aac001);
/*    */   }
/*    */   
/*    */   public void save(ChildrendifficultieDTO dto) throws AppException, ParseException {
/* 21 */     ChildrendifficultiesBS bs = new ChildrendifficultiesBS();
/* 22 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilrelief\childrendifficulties\ChildrendifficultiesVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

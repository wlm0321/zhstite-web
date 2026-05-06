/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.publicprint;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilmgmt.publicprint.PublicPrintBS;
/*    */ import com.insigma.siis.local.business.civilmgmt.villagecheck.ArchiveQueryDTO;
/*    */ import com.insigma.siis.local.module.civilmgmt.publicprint.PublicPrintDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class PublicPrintVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ArchiveQueryDTO getPeopleArchiveQuery(Long aac001) throws AppException {
/* 21 */     PublicPrintBS bs = new PublicPrintBS();
/* 22 */     return bs.getPersonArchiveQuery(aac001, "change");
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(PublicPrintDTO dto) throws AppException {
/* 33 */     (new PublicPrintBS()).save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\publicprint\PublicPrintVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

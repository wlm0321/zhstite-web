/*    */ package WEB.com.insigma.siis.local.module.fundcollection.collectionparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.entity.Aa05;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.CollectionParaDTO;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.CollectionParaMaintainBS;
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
/*    */ public class CollectionParaMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<Aa05> getCollectionPara(String aae140) throws AppException {
/* 24 */     CollectionParaMaintainBS bs = new CollectionParaMaintainBS();
/* 25 */     return bs.getCollectionPara(aae140);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CollectionParaDTO dto) throws AppException {
/* 33 */     CollectionParaMaintainBS bs = new CollectionParaMaintainBS();
/* 34 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\collectionparamaintain\CollectionParaMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

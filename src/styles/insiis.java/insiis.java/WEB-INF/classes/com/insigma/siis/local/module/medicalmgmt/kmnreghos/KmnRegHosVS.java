/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.kmnreghos;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.KmnRegDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.KmnRegHosBS;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KmnRegHosVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(KmnRegDTO kmndto) throws AppException {
/* 15 */     KmnRegHosBS krbs = new KmnRegHosBS();
/*    */     
/* 17 */     if (kmndto.getFlag().equals("1")) {
/* 18 */       krbs.save(kmndto);
/*    */     }
/*    */     
/* 21 */     if (kmndto.getFlag().equals("2"))
/* 22 */       krbs.delete(kmndto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\kmnreghos\KmnRegHosVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

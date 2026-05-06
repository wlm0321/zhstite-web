/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.kmnreg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.KmnRegBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.KmnRegDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class KmnRegVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(KmnRegDTO kmndto) throws AppException {
/* 15 */     KmnRegBS krbs = new KmnRegBS();
/*    */     
/* 17 */     if (kmndto.getFlag().equals("1")) {
/* 18 */       krbs.save(kmndto);
/*    */     }
/*    */     
/* 21 */     if (kmndto.getFlag().equals("2"))
/* 22 */       krbs.delete(kmndto); 
/*    */   }
/*    */   
/*    */   public void save2(KmnRegDTO kmndto) throws Exception {
/* 26 */     KmnRegBS krbs = new KmnRegBS();
/*    */     
/* 28 */     krbs.save2(kmndto);
/*    */   }
/*    */   public void save3(KmnRegDTO kmndto) throws Exception {
/* 31 */     KmnRegBS krbs = new KmnRegBS();
/*    */     
/* 33 */     if (kmndto.getFlag().equals("1")) {
/* 34 */       krbs.save3(kmndto);
/*    */     }
/*    */     
/* 37 */     if (kmndto.getFlag().equals("2"))
/* 38 */       krbs.delete(kmndto); 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\kmnreg\KmnRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

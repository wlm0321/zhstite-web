/*    */ package WEB.com.insigma.siis.local.module.cardmgmt.repaircard;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.PersonInfoDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.cardmgmt.bs.CardInfoDTO;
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
/*    */ public class RepairCardVS
/*    */   extends VSSupport
/*    */ {
/*    */   public PersonInfoDTO getPersonInfo(String eac001) throws AppException {
/* 23 */     PersonPublicBS bs = new PersonPublicBS();
/* 24 */     return bs.getPersonInfo(eac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CardInfoDTO getRepairCardInfo(Long aac001) throws AppException {
/* 31 */     CardInfoBS bs = new CardInfoBS();
/* 32 */     return bs.repairCardInfo(aac001);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CardInfoDTO dto) throws AppException {
/* 39 */     (new CardInfoBS()).save(dto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void producecard() throws AppException {
/* 46 */     CardInfoBS bs = new CardInfoBS();
/* 47 */     bs.producecard();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cardmgmt\repaircard\RepairCardVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

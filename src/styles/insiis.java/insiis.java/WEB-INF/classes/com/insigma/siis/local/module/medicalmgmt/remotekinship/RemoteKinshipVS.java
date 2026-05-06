/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.remotekinship;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.medicalmgmt.kinship.bs.RemoteKinshipBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.remotekinship.RemoteKinshipDTO;
/*    */ 
/*    */ public class RemoteKinshipVS
/*    */   extends VSSupport {
/*    */   public RemoteKinshipDTO queryBoundInfo(String aae135, String aac003, String aae100) throws AppException {
/* 12 */     RemoteKinshipBS bs = new RemoteKinshipBS();
/* 13 */     return bs.queryBoundInfo(aae135, aac003, aae100);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public Ac01 checkBoundPeople(String aae135, String aac003, Long aac002) throws AppException {
/* 22 */     RemoteKinshipBS bs = new RemoteKinshipBS();
/* 23 */     return bs.checkBoundPeople(aae135, aac003, aac002);
/*    */   }
/*    */   
/*    */   public void save(RemoteKinshipDTO dto) throws AppException {
/* 27 */     if (dto.getFlag().equals("1")) {
/* 28 */       (new RemoteKinshipBS()).saveAffirm(dto);
/* 29 */     } else if (dto.getFlag().equals("2")) {
/* 30 */       (new RemoteKinshipBS()).cancelAffirm(dto);
/*    */     } else {
/* 32 */       (new RemoteKinshipBS()).updateAffirm(dto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\remotekinship\RemoteKinshipVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

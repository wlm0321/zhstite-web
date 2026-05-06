/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.kinship;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.business.medicalmgmt.kinship.bs.KinshipBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.kinship.KinshipDTO;
/*    */ 
/*    */ public class KinshipVS extends VSSupport {
/*    */   public KinshipDTO queryBoundInfo(Long aac001, String aae100) throws AppException {
/* 11 */     KinshipBS bs = new KinshipBS();
/* 12 */     return bs.queryBoundInfo(aac001, aae100);
/*    */   }
/*    */   
/*    */   public KinshipDTO queryBoundInfo1(Long aac002, String aae100) throws AppException {
/* 16 */     KinshipBS bs = new KinshipBS();
/* 17 */     return bs.queryBoundInfo1(aac002, aae100);
/*    */   }
/*    */   
/*    */   public Ac01 checkBeBoundPeople(Long aac001) throws AppException {
/* 21 */     KinshipBS bs = new KinshipBS();
/* 22 */     return bs.checkBeBoundPeople(aac001);
/*    */   }
/*    */   
/*    */   public Ac01 checkBoundPeople(Long aac001, Long aac002) throws AppException {
/* 26 */     KinshipBS bs = new KinshipBS();
/* 27 */     return bs.checkBoundPeople(aac001, aac002);
/*    */   }
/*    */   
/*    */   public void save(KinshipDTO dto) throws AppException {
/* 31 */     if (dto.getFlag().equals("1")) {
/* 32 */       (new KinshipBS()).saveAffirm(dto);
/* 33 */     } else if (dto.getFlag().equals("2")) {
/* 34 */       (new KinshipBS()).cancelAffirm(dto);
/*    */     } else {
/* 36 */       (new KinshipBS()).updateAffirm(dto);
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\kinship\KinshipVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

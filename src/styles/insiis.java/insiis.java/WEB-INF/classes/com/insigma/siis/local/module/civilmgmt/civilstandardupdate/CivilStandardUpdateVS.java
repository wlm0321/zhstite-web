/*    */ package WEB.com.insigma.siis.local.module.civilmgmt.civilstandardupdate;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.civilmgmt.civilstandardupdate.CivilStandardUpdateBS;
/*    */ import com.insigma.siis.local.module.civilmgmt.civilstandardupdate.CivilStandardUpdateDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CivilStandardUpdateVS
/*    */   extends VSSupport
/*    */ {
/*    */   public CivilStandardUpdateDTO getStandard() throws AppException {
/* 18 */     CivilStandardUpdateBS bs = new CivilStandardUpdateBS();
/* 19 */     return bs.getStandard();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(CivilStandardUpdateDTO dto) throws AppException {
/* 28 */     CivilStandardUpdateBS bs = new CivilStandardUpdateBS();
/* 29 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\civilmgmt\civilstandardupdate\CivilStandardUpdateVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

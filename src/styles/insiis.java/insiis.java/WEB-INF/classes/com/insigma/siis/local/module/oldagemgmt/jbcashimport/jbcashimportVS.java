/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbcashimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.jbcashimportBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbcashimport.jbcashimportDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class jbcashimportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<jbcashimportDTO> getyear(Long eaa021) throws AppException {
/* 14 */     jbcashimportBS bs = new jbcashimportBS();
/* 15 */     return bs.getyear(eaa021);
/*    */   }
/*    */   
/*    */   public void save(jbcashimportDTO dto) throws AppException {
/* 19 */     jbcashimportBS bs = new jbcashimportBS();
/* 20 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbcashimport\jbcashimportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

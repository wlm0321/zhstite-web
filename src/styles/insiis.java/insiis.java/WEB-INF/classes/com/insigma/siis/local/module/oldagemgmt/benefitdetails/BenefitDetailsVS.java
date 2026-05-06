/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitdetails;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitDetailsBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.BenefitDetailsDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class BenefitDetailsVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void checkperson(Long aac001) throws AppException {
/* 14 */     BenefitDetailsBS bs = new BenefitDetailsBS();
/* 15 */     bs.checkperson(aac001);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<BenefitDetailsDTO> findInfo(Long aac001, String aac007) throws AppException {
/* 20 */     return (new BenefitDetailsBS()).findInfo(aac001, aac007);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitdetails\BenefitDetailsVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

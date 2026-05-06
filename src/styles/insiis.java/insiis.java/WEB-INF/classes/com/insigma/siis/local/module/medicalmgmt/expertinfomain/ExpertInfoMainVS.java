/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.expertinfomain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.ExpertInfoMainBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.ExpertInfoMainDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.ExpertInfoMainQueryDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ExpertInfoMainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public ExpertInfoMainDTO getInfo(ExpertInfoMainQueryDTO eimqDTO) throws AppException {
/* 17 */     return (new ExpertInfoMainBS()).getInfo(eimqDTO);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(ExpertInfoMainDTO eimDTO) throws AppException {
/* 25 */     ExpertInfoMainBS eimBS = new ExpertInfoMainBS();
/* 26 */     eimBS.save(eimDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\expertinfomain\ExpertInfoMainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

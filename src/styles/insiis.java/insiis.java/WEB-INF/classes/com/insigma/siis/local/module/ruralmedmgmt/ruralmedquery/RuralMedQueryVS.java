/*    */ package WEB.com.insigma.siis.local.module.ruralmedmgmt.ruralmedquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.BasicInfoDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedInsureDTO;
/*    */ import com.insigma.siis.local.business.ruralmedmgmt.bs.RuralMedQueryBS;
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
/*    */ 
/*    */ public class RuralMedQueryVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<BasicInfoDTO> queryBasicInfo(String aac003, String aae135) throws AppException {
/* 25 */     RuralMedQueryBS bs = new RuralMedQueryBS();
/* 26 */     return bs.queryBasicInfo(aac003, aae135);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<RuralMedInsureDTO> getPoliceData(String aae135) throws AppException {
/* 36 */     return (new RuralMedQueryBS()).getPoliceData(aae135);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<RuralMedInsureDTO> getRuralMedInsInfo(Long aac001) throws AppException {
/* 46 */     return (new RuralMedQueryBS()).getRuralMedInsInfo(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\ruralmedmgmt\ruralmedquery\RuralMedQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

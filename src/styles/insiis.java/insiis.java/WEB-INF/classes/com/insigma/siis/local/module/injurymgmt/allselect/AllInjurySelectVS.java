/*    */ package WEB.com.insigma.siis.local.module.injurymgmt.allselect;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.injury.bs.AllInjurySelectBS;
/*    */ import com.insigma.siis.local.business.injury.bs.AllInjurySelectDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class AllInjurySelectVS
/*    */   extends VSSupport {
/*    */   public List<AllInjurySelectDTO> doCount(Long aac001) throws AppException {
/* 12 */     return (new AllInjurySelectBS()).doCount(aac001);
/*    */   }
/*    */   public List<AllInjurySelectDTO> selectChange(Long aac001, Long aaz127) throws AppException {
/* 15 */     return (new AllInjurySelectBS()).selectChange(aac001, aaz127);
/*    */   }
/*    */   public List<AllInjurySelectDTO> selectAAE002(Long aac001, Long aaz127, Long aae002) throws AppException {
/* 18 */     return (new AllInjurySelectBS()).selectLc(aac001, aaz127, aae002);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\injurymgmt\allselect\AllInjurySelectVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

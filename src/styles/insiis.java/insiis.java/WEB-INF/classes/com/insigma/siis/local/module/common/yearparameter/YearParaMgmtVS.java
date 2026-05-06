/*    */ package WEB.com.insigma.siis.local.module.common.yearparameter;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.YearParaBS;
/*    */ import com.insigma.siis.local.business.common.bs.YearParaDTO;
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
/*    */ public class YearParaMgmtVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<YearParaDTO> getYear(String eaa024) throws AppException {
/* 22 */     YearParaBS ypbs = new YearParaBS();
/* 23 */     return ypbs.getYearPara(eaa024);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(YearParaDTO ypdto) throws AppException {
/* 31 */     YearParaBS ypbs = new YearParaBS();
/* 32 */     ypbs.save(ypdto);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public YearParaDTO getYearOne(Long eaz074) throws AppException {
/* 41 */     YearParaBS ypbs = new YearParaBS();
/* 42 */     return ypbs.getYearOne(eaz074);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\common\yearparameter\YearParaMgmtVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

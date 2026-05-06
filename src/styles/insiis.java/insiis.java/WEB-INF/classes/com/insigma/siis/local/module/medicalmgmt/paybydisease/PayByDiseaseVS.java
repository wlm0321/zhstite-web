/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.paybydisease;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.paybydisease.bs.PayByDiseaseBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.paybydisease.DiseasesDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.paybydisease.StandardDTO;
/*    */ 
/*    */ public class PayByDiseaseVS extends VSSupport {
/*    */   public DiseasesDTO getPaidDiseases(Long aaz308) throws AppException {
/* 10 */     return (new PayByDiseaseBS()).getPaidDiseases(aaz308);
/*    */   }
/*    */   
/*    */   public StandardDTO getKa27(String aka120, String ake001) throws AppException {
/* 14 */     return (new PayByDiseaseBS()).getKa27(aka120, ake001);
/*    */   }
/*    */   
/*    */   public void save(DiseasesDTO dto) throws AppException {
/* 18 */     (new PayByDiseaseBS()).save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\paybydisease\PayByDiseaseVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

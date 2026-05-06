/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.chronicdiseasereg;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.ChronicDiseaseRegBS;
/*    */ import com.insigma.siis.local.module.medicalmgmt.chronicdiseasereg.ChronicDiseaseDTO;
/*    */ 
/*    */ public class ChronicDiseaseRegVS extends VSSupport {
/*    */   public ChronicDiseaseDTO queryHistory(Long aac001) throws AppException {
/* 10 */     ChronicDiseaseRegBS chrBS = new ChronicDiseaseRegBS();
/* 11 */     return chrBS.queryHistory(aac001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\chronicdiseasereg\ChronicDiseaseRegVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

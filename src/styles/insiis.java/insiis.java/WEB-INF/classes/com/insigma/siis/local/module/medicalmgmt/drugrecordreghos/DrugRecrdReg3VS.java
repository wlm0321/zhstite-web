/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.drugrecordreghos;
/*    */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreghos.DrugRecordRegDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreghos.DrugRecordRegForm;
/*    */ import com.insigma.siis.local.module.medicalmgmt.drugrecordreghos.DrugRecordRegVS;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ public class DrugRecrdReg3VS extends VSSupport {
/*    */   public void save3(DrugRecordRegForm form) throws Exception {
/*  9 */     DrugRecordRegDTO dto = new DrugRecordRegDTO();
/* 10 */     CopyIgnoreProperty.copy(form, dto);
/* 11 */     (new DrugRecordRegVS()).save3(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\drugrecordreghos\DrugRecrdReg3VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

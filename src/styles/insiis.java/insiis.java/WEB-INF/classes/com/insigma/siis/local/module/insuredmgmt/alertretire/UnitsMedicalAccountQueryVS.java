/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.alertretire;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*    */ import com.insigma.siis.local.module.insuredmgmt.alertretire.MedicalAccountDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ public class UnitsMedicalAccountQueryVS extends VSSupport {
/*    */   public List<MedicalAccountDTO> getMedicalAccountQuery(String aac001, String aaz001, Long aae001) throws AppException {
/* 11 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 12 */     return bs.getMedicalAccountQueryNew(aac001, aaz001, aae001);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\alertretire\UnitsMedicalAccountQueryVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

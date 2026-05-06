/*    */ package WEB.com.insigma.siis.local.module.organizationmgmt.injuryfloatadjust;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InjuryFloatAdjustBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.oldagemedadjust.OldageMedAdjustDTO;
/*    */ 
/*    */ public class InjuryFloatAdjustVS extends VSSupport {
/*    */   public void save(OldageMedAdjustDTO dto) throws AppException {
/* 10 */     InjuryFloatAdjustBS bs = new InjuryFloatAdjustBS();
/* 11 */     bs.setInjuryAdjustDto(dto);
/* 12 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\organizationmgmt\injuryfloatadjust\InjuryFloatAdjustVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.instituquota;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.InstituQuotaBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.InstituQuotaDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ public class InstituQuotaVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List query(SearchDTO dto) throws AppException {
/* 16 */     return (new InstituQuotaBS()).query(dto);
/*    */   }
/*    */   
/*    */   public void save(InstituQuotaDTO dto) throws AppException {
/* 20 */     Long aaz002 = null;
/*    */     try {
/* 22 */       aaz002 = BusinessLogBS.initializeBusLog("K10050", "2");
/*    */     }
/* 24 */     catch (Exception e) {
/* 25 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/*    */ 
/*    */     
/* 29 */     InstituQuotaBS bs = new InstituQuotaBS();
/* 30 */     dto.setAaz002(aaz002);
/* 31 */     bs.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\instituquota\InstituQuotaVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

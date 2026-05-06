/*    */ package WEB.com.insigma.siis.local.module.medicalmgmt.medtijiancal;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijiancalBS;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijiancalBSDTO;
/*    */ import com.insigma.siis.local.module.medicalmgmt.medtijiancal.MedtijiancalVSDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class MedtijiancalVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<?> queryByYear(MedtijiancalBSDTO dto) throws AppException {
/* 19 */     List<?> list = (new MedtijiancalBS()).queryByYear(dto);
/* 20 */     return list;
/*    */   }
/*    */   
/*    */   public void save(MedtijiancalVSDTO vsdto) throws AppException {
/* 24 */     Long aaz002 = new Long(0L);
/*    */     try {
/* 26 */       aaz002 = BusinessLogBS.initializeBusLog("K10060", "2");
/*    */     }
/* 28 */     catch (Exception e) {
/* 29 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!");
/*    */     } 
/* 31 */     MedtijiancalBSDTO bsdto = new MedtijiancalBSDTO();
/* 32 */     CopyIgnoreProperty.copy(vsdto, bsdto);
/*    */     
/* 34 */     (new MedtijiancalBS()).save(bsdto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\medicalmgmt\medtijiancal\MedtijiancalVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

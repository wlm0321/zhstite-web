/*    */ package WEB.com.insigma.siis.local.module.unemploymentmgmt.enterprisealert;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.unemployment.bs.EnterpriseAlertBS;
/*    */ import com.insigma.siis.local.business.unemployment.bs.EnterpriseAlertDTO;
/*    */ import com.insigma.siis.local.business.unemployment.bs.EnterpriseAlertSaveDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ 
/*    */ 
/*    */ public class EnterpriseAlertVS
/*    */   extends VSSupport
/*    */ {
/*    */   public void save(EnterpriseAlertDTO dto) throws AppException {
/* 15 */     EnterpriseAlertSaveDTO savedto = new EnterpriseAlertSaveDTO();
/*    */     
/* 17 */     CopyIgnoreProperty.copy(dto, savedto);
/* 18 */     savedto.setAae002(Long.valueOf(String.valueOf(dto.getAae002().substring(0, 4)) + dto.getAae002().substring(5, 7)));
/* 19 */     savedto.setAae002_1(Long.valueOf(String.valueOf(dto.getAae002_1().substring(0, 4)) + dto.getAae002_1().substring(5, 7)));
/*    */ 
/*    */     
/* 22 */     System.out.println(Long.valueOf(String.valueOf(dto.getAae002().substring(0, 4)) + dto.getAae002().substring(5, 7)));
/* 23 */     EnterpriseAlertBS bs = new EnterpriseAlertBS();
/*    */ 
/*    */     
/* 26 */     bs.setSavedto(savedto);
/* 27 */     bs.save();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\modul\\unemploymentmgmt\enterprisealert\EnterpriseAlertVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

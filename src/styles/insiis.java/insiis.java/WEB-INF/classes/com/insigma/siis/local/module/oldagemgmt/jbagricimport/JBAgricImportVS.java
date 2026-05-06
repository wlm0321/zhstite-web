/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.jbagricimport;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.oldage.bs.JBAgricImportBS;
/*    */ import com.insigma.siis.local.module.oldagemgmt.jbagricimport.JBAgricImportDTO;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class JBAgricImportVS
/*    */   extends VSSupport
/*    */ {
/*    */   public JBAgricImportDTO Ac02Info(Long aac001) throws AppException {
/* 16 */     JBAgricImportBS bs = new JBAgricImportBS();
/* 17 */     return bs.getAc02Info(aac001);
/*    */   }
/*    */   public JBAgricImportDTO Ac20Info(Long aac001) throws AppException {
/* 20 */     JBAgricImportBS bs = new JBAgricImportBS();
/* 21 */     return bs.getAc20Info(aac001);
/*    */   }
/*    */   public void save(JBAgricImportDTO dto) throws AppException {
/* 24 */     JBAgricImportBS BS = new JBAgricImportBS();
/*    */     
/* 26 */     Long aaz002 = null;
/*    */     try {
/* 28 */       aaz002 = BusinessLogBS.initializeBusLog("T30014", "1");
/* 29 */     } catch (Exception e) {
/* 30 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/*    */ 
/*    */     
/* 34 */     dto.setAaz002(aaz002);
/* 35 */     BS.save(dto);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\jbagricimport\JBAgricImportVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

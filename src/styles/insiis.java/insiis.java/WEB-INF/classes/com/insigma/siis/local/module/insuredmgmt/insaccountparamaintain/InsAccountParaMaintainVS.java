/*    */ package WEB.com.insigma.siis.local.module.insuredmgmt.insaccountparamaintain;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsAccountParaDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.InsAccountParaMaintainBS;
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
/*    */ 
/*    */ 
/*    */ public class InsAccountParaMaintainVS
/*    */   extends VSSupport
/*    */ {
/*    */   public List<InsAccountParaDTO> getInsAccInfo() throws AppException {
/* 24 */     InsAccountParaMaintainBS bs = new InsAccountParaMaintainBS();
/* 25 */     return bs.getInsAccPara();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(InsAccountParaDTO icDTO) throws AppException {
/* 33 */     InsAccountParaMaintainBS bs = new InsAccountParaMaintainBS();
/* 34 */     bs.save(icDTO);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\insuredmgmt\insaccountparamaintain\InsAccountParaMaintainVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae51;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ae52;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ import java.util.List;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class BankBS
/*    */ {
/*    */   public void audit(List<Ae51> list_ae51) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     for (int i = 0; i < list_ae51.size(); i++) {
/*    */       
/* 23 */       Ae51 ae51 = list_ae51.get(i);
/* 24 */       Ae52 ae52 = new Ae52();
/* 25 */       CopyEventBeanExtends.copy(ae51, ae52);
/* 26 */       if ("1".equalsIgnoreCase(ae51.getEaz132()))
/* 27 */         sess.save(ae52); 
/* 28 */       if ("2".equalsIgnoreCase(ae51.getEaz132()))
/* 29 */         sess.update(ae52); 
/* 30 */       if ("3".equalsIgnoreCase(ae51.getEaz132()))
/* 31 */         sess.delete(ae52); 
/*    */     } 
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\BankBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

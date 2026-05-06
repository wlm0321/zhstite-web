/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PropertyBathAlterBS;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac31;
/*    */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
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
/*    */ 
/*    */ final class null
/*    */   implements CopyEventBeanInterfaceTwo<Ac31>
/*    */ {
/*    */   public Ac31 copy(String tableName, String tableComments, String propertieName, String colComments, Object value, Object newValue, Ac31 obj) throws AppException {
/* 61 */     if (!propertieName.equalsIgnoreCase("aac001") && 
/*    */       
/* 63 */       !propertieName.equalsIgnoreCase("aaz002")) {
/* 64 */       obj.setAaz308(aaz308_final);
/* 65 */       String aaz205 = HBUtil.getSequence("SQ_AAZ205");
/* 66 */       obj.setAaz205(Long.valueOf(aaz205));
/* 67 */       obj.setAae122(propertieName.toUpperCase());
/* 68 */       obj.setAae123(value.toString());
/* 69 */       obj.setAae124(newValue.toString());
/*    */     } 
/* 71 */     return obj;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PropertyBathAlterBS$1.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

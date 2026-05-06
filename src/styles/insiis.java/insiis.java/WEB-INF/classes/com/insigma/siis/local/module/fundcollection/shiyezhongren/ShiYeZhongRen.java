/*    */ package WEB.com.insigma.siis.local.module.fundcollection.shiyezhongren;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*    */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*    */ import com.insigma.siis.local.business.fundcollect.shiyezhongren.ShiYeZhongRenBS;
/*    */ import com.insigma.siis.local.module.fundcollection.shiyezhongren.ShiYeZhongRenFrom;
/*    */ import java.util.List;
/*    */ 
/*    */ public class ShiYeZhongRen
/*    */   extends VSSupport {
/*    */   public List<Ac20> getAc20(Long aac001, String aae140) {
/* 15 */     return (new ShiYeZhongRenBS()).getAc20(aac001, aae140);
/*    */   }
/*    */   public void save(ShiYeZhongRenFrom from) throws AppException {
/* 18 */     Long aaz002 = null;
/*    */     try {
/* 20 */       aaz002 = BusinessLogBS.initializeBusLog("A90110", "1");
/* 21 */     } catch (Exception e) {
/* 22 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*    */     } 
/* 24 */     from.setAaz002(aaz002);
/* 25 */     (new ShiYeZhongRenBS()).save(from);
/* 26 */     AuditManager.addAudit(aaz002);
/*    */   }
/*    */   public void audit(Long aaz002) throws AppException {
/* 29 */     (new ShiYeZhongRenBS()).audit(aaz002);
/* 30 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\fundcollection\shiyezhongren\ShiYeZhongRen.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

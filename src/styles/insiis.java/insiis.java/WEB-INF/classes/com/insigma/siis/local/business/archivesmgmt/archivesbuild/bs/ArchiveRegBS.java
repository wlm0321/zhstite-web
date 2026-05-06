/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*    */ import com.insigma.siis.local.module.insuredmgmt.archivereg.ArchiveRegVSDTO;
/*    */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ArchiveRegBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void save(ArchiveRegVSDTO dto) throws AppException {
/* 20 */     HBSession sess = HBUtil.getHBSession();
/* 21 */     if (dto == null) {
/* 22 */       throw new AppException("鏁版嵁鏈夎");
/*    */     }
/* 24 */     Ac17 ac17 = new Ac17();
/* 25 */     CopyEventBeanExtends.copy(dto, ac17);
/* 26 */     ac17.setAac001(Long.valueOf(HBUtil.getSequence("SQ_AAC001")));
/* 27 */     ac17.setAac028("0");
/* 28 */     sess.save(ac17);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\ArchiveRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

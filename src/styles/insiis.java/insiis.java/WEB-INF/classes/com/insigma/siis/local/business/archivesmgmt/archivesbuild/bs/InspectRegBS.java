/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InspectRegDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab58;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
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
/*    */ public class InspectRegBS
/*    */ {
/*    */   public InspectRegDTO getAb58Info(Long aaz001) throws AppException {
/* 26 */     HBSession session = HBUtil.getHBSession();
/* 27 */     Query query = session.createQuery("from Ab58 a where a.aaz001=:aaz001");
/* 28 */     query.setLong("aaz001", aaz001.longValue());
/* 29 */     List<?> ab58Lst = query.list();
/* 30 */     if (ab58Lst.size() <= 0) {
/* 31 */       throw new AppException("鏃犵ぞ淇濈櫥璁拌瘉淇℃伅");
/*    */     }
/* 33 */     Ab58 ab58 = new Ab58();
/* 34 */     ab58 = (Ab58)ab58Lst.get(0);
/* 35 */     InspectRegDTO dto = new InspectRegDTO();
/* 36 */     dto.setAab004(ab58.getAab004());
/* 37 */     dto.setAae006(ab58.getAae006());
/* 38 */     dto.setAab019(ab58.getAab019());
/* 39 */     dto.setAae045(ab58.getAae045());
/* 40 */     dto.setAab003(ab58.getAab003());
/* 41 */     dto.setAab452(ab58.getAab452());
/* 42 */     dto.setAaz198(ab58.getAaz198());
/* 43 */     dto.setAab036(ab58.getAab036());
/* 44 */     dto.setAab038(ab58.getAab038());
/* 45 */     dto.setAab002(ab58.getAab002());
/* 46 */     dto.setAaz306(ab58.getAaz306());
/* 47 */     return dto;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\InspectRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

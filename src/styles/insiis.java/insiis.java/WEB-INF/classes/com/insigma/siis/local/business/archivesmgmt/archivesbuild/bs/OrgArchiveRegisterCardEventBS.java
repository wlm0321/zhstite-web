/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveRegisterCardDTO;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab58;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab59;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.DateUtil;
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
/*    */ public class OrgArchiveRegisterCardEventBS
/*    */   implements IEvent
/*    */ {
/*    */   private OrgArchiveRegisterCardDTO orgArchiveRegisterCardDTO;
/*    */   private Ab59 ab59;
/*    */   
/*    */   public void audit() throws AppException {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     Ab58 ab58 = new Ab58();
/* 32 */     if (this.ab59 != null) {
/* 33 */       CopyIgnoreProperty.copy(this.ab59, ab58);
/* 34 */       ab58.setAaz306(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ306"))));
/* 35 */       ab58.setAaz198(null);
/* 36 */       ab58.setAab452("1");
/* 37 */       ab58.setAab036(DateUtil.sysDateToNum());
/* 38 */       sess.save(ab58);
/* 39 */       sess.flush();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 50 */     Query query = HBUtil.getHBSession().createQuery(
/* 51 */         "from Ab59 a where a.aaz308=:aaz308");
/* 52 */     query.setLong("aaz308", aaz308.longValue());
/* 53 */     List<Ab59> ab59Lst = query.list();
/* 54 */     if (ab59Lst.size() > 0) {
/* 55 */       this.ab59 = ab59Lst.get(0);
/*    */     }
/*    */   }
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
/*    */   public Object save() throws AppException {
/* 85 */     return null;
/*    */   }
/*    */ 
/*    */   
/*    */   public OrgArchiveRegisterCardDTO getOrgArchiveRegisterCardDTO() {
/* 90 */     return this.orgArchiveRegisterCardDTO;
/*    */   }
/*    */ 
/*    */   
/*    */   public void setOrgArchiveRegisterCardDTO(OrgArchiveRegisterCardDTO orgArchiveRegisterCardDTO) {
/* 95 */     this.orgArchiveRegisterCardDTO = orgArchiveRegisterCardDTO;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OrgArchiveRegisterCardEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

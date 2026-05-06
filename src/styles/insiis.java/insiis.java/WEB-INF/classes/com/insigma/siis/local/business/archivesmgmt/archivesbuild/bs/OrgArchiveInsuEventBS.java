/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab31;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class OrgArchiveInsuEventBS
/*    */   implements IEvent
/*    */ {
/*    */   private Ab31 ab31;
/*    */   
/*    */   public void audit() throws AppException {
/* 34 */     Ab02 ab02 = new Ab02();
/*    */     try {
/* 36 */       ab02.setAaz040(Long.valueOf(HBUtil.getSequence("SQ_AAZ040")));
/* 37 */     } catch (Exception e) {
/* 38 */       throw new AppException("鐢熸垚鍗曚綅鍙備繚鎯呭喌ID鍑洪敊!", e);
/*    */     } 
/* 40 */     if (this.ab31 != null) {
/* 41 */       CopyIgnoreProperty.copy(this.ab31, ab02);
/* 42 */       ab02.setAab051("1");
/* 43 */       ab02.setAaz040(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ040"))));
/* 44 */       ab02.setAae030(this.ab31.getAab050());
/* 45 */       HBSession sess = HBUtil.getHBSession();
/* 46 */       sess.save(ab02);
/* 47 */       sess.flush();
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 57 */     Query ab31Query = HBUtil.getHBSession().createQuery(
/* 58 */         "from Ab31 a where a.aaz308=:aaz308");
/* 59 */     ab31Query.setLong("aaz308", aaz308.longValue());
/* 60 */     if (ab31Query.list().size() > 0) {
/* 61 */       this.ab31 = ab31Query.list().get(0);
/*    */     }
/*    */   }
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 67 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\OrgArchiveInsuEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*    */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac17;
/*    */ import com.insigma.siis.local.business.common.entity.Ac01;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import com.insigma.siis.local.module.insuredmgmt.archivereg.ArchiveRegVSDTO;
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
/*    */ public class PersonArchiveregEventBS
/*    */   extends BSSupport
/*    */   implements IEvent
/*    */ {
/*    */   private Ac17 ac17;
/*    */   private ArchiveRegVSDTO archiveregSaveDTO;
/*    */   
/*    */   public Object save() throws AppException {
/* 33 */     this.ac17 = new Ac17();
/*    */     try {
/* 35 */       CopyIgnoreProperty.copy(this.archiveregSaveDTO, this.ac17);
/*    */       
/* 37 */       this.ac17.setAac028("0");
/* 38 */     } catch (Exception e) {
/* 39 */       throw new AppException("浠嶥TO鍒癆c17澶嶅埗灞炴€уけ璐?, e);
/*    */     } 
/* 41 */     HBUtil.getHBSession().save(this.ac17);
/* 42 */     return null;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {
/* 52 */     Query query = HBUtil.getHBSession().createQuery(
/* 53 */         "from Ac17 a where a.aaz308=:aaz308");
/* 54 */     query.setLong("aaz308", aaz308.longValue());
/* 55 */     this.ac17 = query.list().get(0);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {
/* 64 */     Ac01 ac01 = new Ac01();
/*    */     
/* 66 */     HBSession sess = HBUtil.getHBSession();
/* 67 */     BeanUtil.propertyCopy(this.ac17, ac01);
/* 68 */     sess.save(ac01);
/*    */   }
/*    */ 
/*    */   
/*    */   public ArchiveRegVSDTO getArchiveregSaveDTO() {
/* 73 */     return this.archiveregSaveDTO;
/*    */   }
/*    */   
/*    */   public void setArchiveregSaveDTO(ArchiveRegVSDTO archiveregSaveDTO) {
/* 77 */     this.archiveregSaveDTO = archiveregSaveDTO;
/*    */   }
/*    */   
/*    */   public Ac17 getAc17() {
/* 81 */     return this.ac17;
/*    */   }
/*    */   
/*    */   public void setAc17(Ac17 ac17) {
/* 85 */     this.ac17 = ac17;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonArchiveregEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

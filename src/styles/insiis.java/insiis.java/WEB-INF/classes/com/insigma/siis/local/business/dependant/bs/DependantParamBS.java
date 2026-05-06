/*    */ package WEB.com.insigma.siis.local.business.dependant.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.dependant.bs.DependantParamDTO;
/*    */ import com.insigma.siis.local.business.dependant.entity.Iaa5;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class DependantParamBS
/*    */   extends BSSupport
/*    */   implements IEvent {
/*    */   List<DependantParamDTO> dependantParamLst;
/*    */   List<String> delLst;
/*    */   
/*    */   public List<String> getDelLst() {
/* 21 */     return this.delLst;
/*    */   }
/*    */   public void setDelLst(List<String> delLst) {
/* 24 */     this.delLst = delLst;
/*    */   }
/*    */   
/*    */   public List<DependantParamDTO> getDependantParamLst() {
/* 28 */     return this.dependantParamLst;
/*    */   }
/*    */   public void setDependantParamLst(List<DependantParamDTO> dependantParamLst) {
/* 31 */     this.dependantParamLst = dependantParamLst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<DependantParamDTO> retriveDependantParam() throws AppException {
/* 40 */     List<DependantParamDTO> iaa5Lst = new ArrayList<DependantParamDTO>();
/* 41 */     List<Iaa5> ma01Data = HBUtil.getHBSession().createQuery("from Iaa5 t order by t.eac049").list();
/* 42 */     for (int i = 0; i < ma01Data.size(); i++) {
/* 43 */       DependantParamDTO maternityParamDTO = new DependantParamDTO();
/* 44 */       BeanUtil.propertyCopy(ma01Data.get(i), maternityParamDTO);
/* 45 */       iaa5Lst.add(maternityParamDTO);
/*    */     } 
/* 47 */     return iaa5Lst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void audit() throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public void load(Long aaz308) throws AppException {}
/*    */ 
/*    */ 
/*    */   
/*    */   public Object save() throws AppException {
/* 62 */     HBSession sess = HBUtil.getHBSession();
/* 63 */     List<String> eac049Lst = sess.createQuery("select t.eac049 from Iaa5 t").list();
/*    */     
/* 65 */     for (int i = 0; i < this.dependantParamLst.size(); i++) {
/* 66 */       if (((DependantParamDTO)this.dependantParamLst.get(i)).getEac049() == null || ((DependantParamDTO)this.dependantParamLst.get(i)).getEac049().equals("")) {
/* 67 */         Long eaz049 = Long.valueOf(String.valueOf(sess.createQuery("select max(t.eac049) from Iaa5 t").list().get(0)));
/* 68 */         Iaa5 iaa5 = new Iaa5();
/* 69 */         BeanUtil.propertyCopy(this.dependantParamLst.get(i), iaa5);
/* 70 */         iaa5.setEac049(String.valueOf(eaz049.longValue() + 1L));
/* 71 */         sess.save(iaa5);
/*    */       } 
/*    */       
/* 74 */       for (int j = 0; j < eac049Lst.size(); j++) {
/* 75 */         if (((DependantParamDTO)this.dependantParamLst.get(i)).getEac049() != null && ((DependantParamDTO)this.dependantParamLst.get(i)).getEac049().equals(eac049Lst.get(j))) {
/* 76 */           Iaa5 iaa5 = (Iaa5)sess.load(Iaa5.class, eac049Lst.get(j));
/* 77 */           iaa5.setEac049(((DependantParamDTO)this.dependantParamLst.get(i)).getEac049());
/* 78 */           sess.update(iaa5);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 84 */     if (this.delLst.size() > 0) {
/* 85 */       for (int m = 0; m < this.delLst.size(); m++) {
/* 86 */         Iaa5 ma01 = (Iaa5)sess.load(Iaa5.class, this.delLst.get(m));
/* 87 */         sess.delete(ma01);
/*    */       } 
/*    */     }
/* 90 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\dependant\bs\DependantParamBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

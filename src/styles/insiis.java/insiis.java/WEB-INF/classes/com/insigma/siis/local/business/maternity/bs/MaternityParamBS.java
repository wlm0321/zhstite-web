/*    */ package WEB.com.insigma.siis.local.business.maternity.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.maternity.bs.MaternityParamDTO;
/*    */ import com.insigma.siis.local.business.maternity.entity.Ma01;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class MaternityParamBS
/*    */   extends BSSupport
/*    */   implements IEvent {
/*    */   List<MaternityParamDTO> ma01ParamLst;
/*    */   List<Long> delLst;
/*    */   
/*    */   public List<Long> getDelLst() {
/* 21 */     return this.delLst;
/*    */   }
/*    */   public void setDelLst(List<Long> delLst) {
/* 24 */     this.delLst = delLst;
/*    */   }
/*    */   public List<MaternityParamDTO> getMa01ParamLst() {
/* 27 */     return this.ma01ParamLst;
/*    */   }
/*    */   public void setMa01ParamLst(List<MaternityParamDTO> ma01ParamLst) {
/* 30 */     this.ma01ParamLst = ma01ParamLst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<MaternityParamDTO> retriveMaternityParam() throws AppException {
/* 39 */     List<MaternityParamDTO> ma01Lst = new ArrayList<MaternityParamDTO>();
/* 40 */     List<Ma01> ma01Data = HBUtil.getHBSession().createQuery("from Ma01 t order by t.amc026,t.aae041,t.aaa036").list();
/* 41 */     for (int i = 0; i < ma01Data.size(); i++) {
/* 42 */       MaternityParamDTO maternityParamDTO = new MaternityParamDTO();
/* 43 */       BeanUtil.propertyCopy(ma01Data.get(i), maternityParamDTO);
/* 44 */       ma01Lst.add(maternityParamDTO);
/*    */     } 
/* 46 */     return ma01Lst;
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
/* 61 */     HBSession sess = HBUtil.getHBSession();
/* 62 */     List<String> eaz046Lst = sess.createQuery("select t.eaz046 from Ma01 t").list();
/*    */     
/* 64 */     for (int i = 0; i < this.ma01ParamLst.size(); i++) {
/* 65 */       if (((MaternityParamDTO)this.ma01ParamLst.get(i)).getEaz046() == null) {
/* 66 */         Long eaz046 = Long.valueOf(String.valueOf(sess.createQuery("select max(t.eaz046) from Ma01 t").list().get(0)));
/* 67 */         Ma01 ma01 = new Ma01();
/* 68 */         BeanUtil.propertyCopy(this.ma01ParamLst.get(i), ma01);
/* 69 */         ma01.setEaz046(Long.valueOf(eaz046.longValue() + 1L));
/* 70 */         sess.save(ma01);
/*    */       } 
/*    */       
/* 73 */       for (int j = 0; j < eaz046Lst.size(); j++) {
/* 74 */         if (((MaternityParamDTO)this.ma01ParamLst.get(i)).getEaz046() != null && ((MaternityParamDTO)this.ma01ParamLst.get(i)).getEaz046().equals(eaz046Lst.get(j))) {
/* 75 */           Ma01 ma01 = (Ma01)sess.load(Ma01.class, eaz046Lst.get(j));
/* 76 */           ma01.setEaz046(((MaternityParamDTO)this.ma01ParamLst.get(i)).getEaz046());
/* 77 */           ma01.setAaa036(((MaternityParamDTO)this.ma01ParamLst.get(i)).getAaa036());
/* 78 */           ma01.setAae041(((MaternityParamDTO)this.ma01ParamLst.get(i)).getAae041());
/* 79 */           ma01.setAae042(((MaternityParamDTO)this.ma01ParamLst.get(i)).getAae042());
/* 80 */           ma01.setAmc026(((MaternityParamDTO)this.ma01ParamLst.get(i)).getAmc026());
/* 81 */           ma01.setAmc028(((MaternityParamDTO)this.ma01ParamLst.get(i)).getAmc028());
/* 82 */           ma01.setEae010(((MaternityParamDTO)this.ma01ParamLst.get(i)).getEae010());
/* 83 */           ma01.setEae011(((MaternityParamDTO)this.ma01ParamLst.get(i)).getEae011());
/* 84 */           ma01.setEae012(((MaternityParamDTO)this.ma01ParamLst.get(i)).getEae012());
/* 85 */           sess.update(ma01);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 91 */     if (this.delLst.size() > 0) {
/* 92 */       for (int m = 0; m < this.delLst.size(); m++) {
/* 93 */         Ma01 ma01 = (Ma01)sess.load(Ma01.class, this.delLst.get(m));
/* 94 */         sess.delete(ma01);
/*    */       } 
/*    */     }
/* 97 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\maternity\bs\MaternityParamBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

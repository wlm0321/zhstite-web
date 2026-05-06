/*    */ package WEB.com.insigma.siis.local.business.injury.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.odin.framework.util.BeanUtil;
/*    */ import com.insigma.siis.local.business.injury.bs.InjuryparamDTO;
/*    */ import com.insigma.siis.local.business.injury.entity.La03;
/*    */ import com.insigma.siis.local.common.IEvent;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class InjuryparamBS
/*    */   extends BSSupport
/*    */   implements IEvent {
/*    */   List<InjuryparamDTO> la03ParamLst;
/*    */   List<Long> delLst;
/*    */   
/*    */   public List<InjuryparamDTO> getLa03ParamLst() {
/* 21 */     return this.la03ParamLst;
/*    */   }
/*    */   public void setLa03ParamLst(List<InjuryparamDTO> la03ParamLst) {
/* 24 */     this.la03ParamLst = la03ParamLst;
/*    */   }
/*    */   public List<Long> getDelLst() {
/* 27 */     return this.delLst;
/*    */   }
/*    */   public void setDelLst(List<Long> delLst) {
/* 30 */     this.delLst = delLst;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<InjuryparamDTO> retriveInjuryParam() throws AppException {
/* 39 */     List<InjuryparamDTO> la03Lst = new ArrayList<InjuryparamDTO>();
/* 40 */     List<La03> la03Data = HBUtil.getHBSession().createQuery("from La03 t order by t.ala041,t.ala040,t.aae041,t.aaa036").list();
/* 41 */     for (int i = 0; i < la03Data.size(); i++) {
/* 42 */       InjuryparamDTO injuryparamDTO = new InjuryparamDTO();
/* 43 */       BeanUtil.propertyCopy(la03Data.get(i), injuryparamDTO);
/* 44 */       la03Lst.add(injuryparamDTO);
/*    */     } 
/* 46 */     return la03Lst;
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
/* 62 */     List<String> eaz046Lst = sess.createQuery("select t.eaz046 from La03 t").list();
/*    */     
/* 64 */     for (int i = 0; i < this.la03ParamLst.size(); i++) {
/* 65 */       if (((InjuryparamDTO)this.la03ParamLst.get(i)).getEaz046() == null) {
/* 66 */         Long eaz046 = Long.valueOf(String.valueOf(sess.createQuery("select max(t.eaz046) from La03 t").list().get(0)));
/* 67 */         La03 la03 = new La03();
/* 68 */         BeanUtil.propertyCopy(this.la03ParamLst.get(i), la03);
/* 69 */         la03.setEaz046(Long.valueOf(eaz046.longValue() + 1L));
/* 70 */         sess.save(la03);
/*    */       } 
/*    */       
/* 73 */       for (int j = 0; j < eaz046Lst.size(); j++) {
/* 74 */         if (((InjuryparamDTO)this.la03ParamLst.get(i)).getEaz046() != null && ((InjuryparamDTO)this.la03ParamLst.get(i)).getEaz046().equals(eaz046Lst.get(j))) {
/* 75 */           La03 la03 = (La03)sess.load(La03.class, eaz046Lst.get(j));
/* 76 */           la03.setEaz046(((InjuryparamDTO)this.la03ParamLst.get(i)).getEaz046());
/* 77 */           la03.setAaa036(((InjuryparamDTO)this.la03ParamLst.get(i)).getAaa036());
/* 78 */           la03.setAae041(((InjuryparamDTO)this.la03ParamLst.get(i)).getAae041());
/* 79 */           la03.setAae042(((InjuryparamDTO)this.la03ParamLst.get(i)).getAae042());
/* 80 */           la03.setAla041(((InjuryparamDTO)this.la03ParamLst.get(i)).getAla041());
/* 81 */           la03.setAla040(((InjuryparamDTO)this.la03ParamLst.get(i)).getAla040());
/* 82 */           la03.setEae010(((InjuryparamDTO)this.la03ParamLst.get(i)).getEae010());
/* 83 */           la03.setEae011(((InjuryparamDTO)this.la03ParamLst.get(i)).getEae011());
/* 84 */           la03.setAlc060(((InjuryparamDTO)this.la03ParamLst.get(i)).getAlc060());
/* 85 */           sess.update(la03);
/*    */         } 
/*    */       } 
/*    */     } 
/*    */ 
/*    */     
/* 91 */     if (this.delLst.size() > 0) {
/* 92 */       for (int m = 0; m < this.delLst.size(); m++) {
/* 93 */         La03 la03 = (La03)sess.load(La03.class, this.delLst.get(m));
/* 94 */         sess.delete(la03);
/*    */       } 
/*    */     }
/* 97 */     return null;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\InjuryparamBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

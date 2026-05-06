/*    */ package WEB.com.insigma.siis.local.module.oldagemgmt.benefitoncepayXG;
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.oldage.entity.Ic05;
/*    */ import com.insigma.siis.local.business.transfer.util.DateFactory;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepayXG.BenefitOncePayXGDTO;
/*    */ import com.insigma.siis.local.module.oldagemgmt.benefitoncepayXG.BenefitOncePayXGForm;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ 
/*    */ public class BenefitOncePayXGVS extends VSSupport {
/*    */   public List<BenefitOncePayXGDTO> getIc05(Long aac001, String aae140) {
/* 16 */     HBSession sess = HBUtil.getHBSession();
/* 17 */     String sql = "from Ic05 where aac001=" + aac001;
/* 18 */     if (aae140 != null && !aae140.equals("")) {
/* 19 */       sql = String.valueOf(sql) + " and aae140='" + aae140 + "'";
/*    */     }
/* 21 */     List<Ic05> li = sess.createQuery(sql).list();
/* 22 */     List<BenefitOncePayXGDTO> li_ = 
/*    */       
/* 24 */       new ArrayList<BenefitOncePayXGDTO>();
/* 25 */     for (int i = 0; i < li.size(); i++) {
/* 26 */       BenefitOncePayXGDTO dto = new BenefitOncePayXGDTO();
/*    */       
/*    */       try {
/* 29 */         CopyIgnoreProperty.copy(li.get(i), dto);
/* 30 */         if (((Ic05)li.get(i)).getEac157() != null) {
/* 31 */           dto.setAae157f(DateFactory.DateTranString(((Ic05)li.get(i)).getEac157(), "yyyy-MM-dd"));
/*    */         }
/*    */       }
/* 34 */       catch (AppException e) {
/*    */         
/* 36 */         e.printStackTrace();
/*    */       } 
/* 38 */       li_.add(dto);
/*    */     } 
/* 40 */     return li_;
/*    */   }
/*    */   
/*    */   public void Save(BenefitOncePayXGForm form) {
/* 44 */     HBSession sess = HBUtil.getHBSession();
/* 45 */     String sql = "from Ic05 where aac001=" + form.getAac001();
/* 46 */     sql = String.valueOf(sql) + " and eac044='05' and aaz308=" + form.getAaz308();
/* 47 */     List<Ic05> li = sess.createQuery(sql).list();
/*    */     try {
/* 49 */       ((Ic05)li.get(0)).setEac157(DateFactory.tranDate(form.getEac157()));
/* 50 */       if (form.getAac042() != null && form.getAac042().longValue() > 190000L) {
/* 51 */         ((Ic05)li.get(0)).setAae042(form.getAac042());
/*    */       }
/* 53 */     } catch (Exception e) {
/*    */       
/* 55 */       e.printStackTrace();
/*    */     } 
/* 57 */     sess.update(li.get(0));
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\oldagemgmt\benefitoncepayXG\BenefitOncePayXGVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

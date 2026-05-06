/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalquery;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalquery.entity.Kc80;
/*    */ import com.insigma.siis.local.module.medicalmgmt.drugagreementreg.DrugAgreementRegDTO;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.ArrayList;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class DrugAgreementRegBS
/*    */   extends BSSupport {
/*    */   private List<Kc80> kc80List;
/*    */   
/*    */   public List<DrugAgreementRegDTO> checkDrug(Long aaz107) throws AppException {
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     List<DrugAgreementRegDTO> insureLst = new ArrayList<DrugAgreementRegDTO>();
/* 23 */     Query query = sess.createQuery("from Kc80 a where a.aaz107=:aaz107");
/* 24 */     query.setLong("aaz107", aaz107.longValue());
/* 25 */     List<Kc80> list = query.list();
/* 26 */     for (int i = 0; i < list.size(); i++) {
/* 27 */       DrugAgreementRegDTO dto = new DrugAgreementRegDTO();
/* 28 */       CopyIgnoreProperty.copy(list.get(i), dto);
/* 29 */       insureLst.add(dto);
/*    */     } 
/* 31 */     return insureLst;
/*    */   }
/*    */   public void save(DrugAgreementRegDTO dto) throws AppException {
/* 34 */     HBSession sess = HBUtil.getHBSession();
/* 35 */     Kc80 kc80 = new Kc80();
/* 36 */     CopyIgnoreProperty.copy(dto, kc80);
/* 37 */     kc80.setAae030(DateUtil.strDateToNum(dto.getAae030()));
/* 38 */     kc80.setAae031(DateUtil.strDateToNum(dto.getAae031()));
/* 39 */     kc80.setEkb067(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_ekb067"))));
/* 40 */     kc80.setAae036(HBUtil.getSysdate());
/* 41 */     kc80.setAae011(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 42 */     sess.save(kc80);
/*    */   }
/*    */   public void audit() throws AppException {
/* 45 */     HBSession sess = HBUtil.getHBSession();
/* 46 */     if (this.kc80List.size() <= 0) {
/* 47 */       throw new AppException("鏃犲熀鏈壒娈婄梾鐧昏浜嬩欢!");
/*    */     }
/* 49 */     Kc80 kc80 = this.kc80List.get(0);
/* 50 */     kc80.setAae014(SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 51 */     kc80.setAae015(HBUtil.getSysdate());
/* 52 */     kc80.setAae016("1");
/* 53 */     kc80.setAae100("1");
/* 54 */     sess.update(kc80);
/*    */   }
/*    */   public List<Kc80> getKc80List() {
/* 57 */     return this.kc80List;
/*    */   }
/*    */   public void setKc80List(List<Kc80> kc80List) {
/* 60 */     this.kc80List = kc80List;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalquery\DrugAgreementRegBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

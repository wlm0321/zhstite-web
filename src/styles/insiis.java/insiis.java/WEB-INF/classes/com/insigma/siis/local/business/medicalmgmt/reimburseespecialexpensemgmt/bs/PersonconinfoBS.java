/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.VSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Kc54;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PersonconinfoBSDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc55;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ public class PersonconinfoBS
/*    */   extends VSSupport
/*    */ {
/*    */   public Kc55 checkRetrieAdminAudit(PersonconinfoBSDTO bsdto) throws AppException {
/* 19 */     HBSession sess = HBUtil.getHBSession();
/* 20 */     Kc55 kc551 = null;
/* 21 */     List<Kc55> kc55list = sess.createQuery(" from Kc55 where aac001= " + bsdto.getAac001()).list();
/* 22 */     if (kc55list.size() > 0) {
/* 23 */       kc551 = kc55list.get(0);
/*    */     }
/* 25 */     return kc551;
/*    */   }
/*    */ 
/*    */   
/*    */   public Kc55 save(PersonconinfoBSDTO bsdto) throws AppException {
/* 30 */     HBSession sess = HBUtil.getHBSession();
/* 31 */     com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PersonconinfoBS bs = new com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.PersonconinfoBS();
/* 32 */     Kc55 kc55 = new Kc55();
/* 33 */     if (bsdto.getFlag().equals("1")) {
/* 34 */       bs.goback(bsdto);
/*    */     } else {
/*    */       
/* 37 */       if (bsdto.getEkz041() != null && !bsdto.getEkz041().equals("")) {
/* 38 */         List<Kc55> kc55list = sess.createQuery(" from Kc55   where aac001= " + bsdto.getAac001()).list();
/* 39 */         kc55 = kc55list.get(0);
/* 40 */         sess.delete(kc55);
/*    */       } 
/* 42 */       CopyIgnoreProperty.copy(bsdto, kc55);
/* 43 */       kc55.setEac101(bsdto.getEac101yb());
/* 44 */       kc55.setAae014(bsdto.getAae014yb());
/* 45 */       kc55.setEkz041(Long.valueOf(HBUtil.getSequence("SQ_EKZ041")));
/* 46 */       sess.save(kc55);
/*    */ 
/*    */       
/* 49 */       if ((bsdto.getEac014() != null && !"".equals(bsdto.getEac014())) || (bsdto.getEac015() != null && !"".equals(bsdto.getEac015())) || (bsdto.getEac016() != null && !"".equals(bsdto.getEac016()))) {
/*    */         
/* 51 */         Query query = sess.createQuery("from Kc54 where aac001=:aac001 and aae100='1' and aae145='12' ");
/* 52 */         query.setLong("aac001", bsdto.getAac001());
/* 53 */         List<Kc54> kc54List = query.list();
/* 54 */         if (kc54List.size() > 0) {
/* 55 */           ((Kc54)kc54List.get(0)).setAae100("0");
/* 56 */           ((Kc54)kc54List.get(0)).setAae036_2(HBUtil.getSysdate());
/* 57 */           sess.update(kc54List.get(0));
/*    */         } 
/* 59 */         Kc54 kc54 = new Kc54();
/* 60 */         kc54.setEke100(Long.valueOf(HBUtil.getSequence("SQ_EKE100")));
/* 61 */         kc54.setAac001(Long.valueOf(bsdto.getAac001()));
/* 62 */         kc54.setAae145("12");
/* 63 */         if (bsdto.getEac014() != null && !"".equals(bsdto.getEac014())) {
/* 64 */           kc54.setEac014(bsdto.getEac014());
/*    */         }
/* 66 */         if (bsdto.getEac015() != null && !"".equals(bsdto.getEac015())) {
/* 67 */           kc54.setEac015(bsdto.getEac015());
/*    */         }
/* 69 */         if (bsdto.getEac016() != null && !"".equals(bsdto.getEac016())) {
/* 70 */           kc54.setEac016(bsdto.getEac016());
/*    */         }
/* 72 */         kc54.setAae100("1");
/* 73 */         kc54.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 74 */         kc54.setAae036(HBUtil.getSysdate());
/* 75 */         sess.save(kc54);
/*    */       } 
/*    */     } 
/*    */ 
/*    */ 
/*    */ 
/*    */     
/* 82 */     return kc55;
/*    */   }
/*    */ 
/*    */   
/*    */   public Kc55 goback(PersonconinfoBSDTO bsdto) throws AppException {
/* 87 */     HBSession sess = HBUtil.getHBSession();
/* 88 */     Kc55 kc55 = new Kc55();
/* 89 */     List<Kc55> kc55list = sess.createQuery(" from Kc55 where aac001= " + bsdto.getAac001()).list();
/* 90 */     kc55 = kc55list.get(0);
/* 91 */     sess.delete(kc55);
/*    */     
/* 93 */     return kc55;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\PersonconinfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

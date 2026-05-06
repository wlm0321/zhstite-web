/*    */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*    */ import com.insigma.siis.local.business.common.entity.Ab01;
/*    */ import com.insigma.siis.local.business.fundcollect.bs.TAXService;
/*    */ import com.insigma.siis.local.business.fundcollect.entity.TaxDb03;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class TaxInterface4205SingleBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<TaxDb03> queryTaxDb03(Long aae002, String aab001) throws AppException {
/* 24 */     HBSession sess = HBUtil.getHBSession();
/* 25 */     Query query = sess.createQuery("from TaxDb03 a where a.sbbm=(select b.aab030 from Ab01 b where b.aab001=:aab001) and a.sbcsyzsyf=:aae002");
/* 26 */     query.setString("aae002", aae002.toString());
/* 27 */     query.setString("aab001", aab001);
/* 28 */     List<TaxDb03> list = query.list();
/* 29 */     return list;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void save(Long id, Long linkid) throws AppException {
/* 40 */     HBSession sess = HBUtil.getHBSession();
/* 41 */     Query query = sess.createQuery("from TaxDb03 a where a.id=:id").setLong("id", id.longValue());
/* 42 */     TaxDb03 taxdb03 = query.list().get(0);
/* 43 */     taxdb03.setTemplsh(linkid);
/* 44 */     sess.update(taxdb03);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void send(Long linkid) throws AppException {
/* 54 */     HBSession sess = HBUtil.getHBSession();
/* 55 */     sess.flush();
/* 56 */     TAXService taxservice = new TAXService();
/* 57 */     taxservice.sTAX4205_single(linkid);
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public String getDsqybm(Long id, String flag) throws AppException {
/* 68 */     HBSession sess = HBUtil.getHBSession();
/* 69 */     String dsqybm = "";
/*    */     
/* 71 */     if (flag.equals("1")) {
/* 72 */       Query query = sess.createQuery("from Ac10 a where a.aac001=:aac001 and a.aac155='EAC151'").setLong("aac001", id.longValue());
/* 73 */       List<Ac10> list_Ac10 = query.list();
/* 74 */       if (list_Ac10.size() < 1) {
/* 75 */         throw new AppException("鏈壘鍒颁汉鍛樼殑鍦扮◣缂栫爜锛?);
/*    */       }
/* 77 */       dsqybm = ((Ac10)list_Ac10.get(0)).getAac156();
/*    */     } 
/*    */     
/* 80 */     if (flag.equals("2")) {
/* 81 */       Ab01 ab01 = (Ab01)sess.load(Ab01.class, id);
/* 82 */       dsqybm = ab01.getAab030();
/*    */     } 
/* 84 */     return dsqybm;
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\TaxInterface4205SingleBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

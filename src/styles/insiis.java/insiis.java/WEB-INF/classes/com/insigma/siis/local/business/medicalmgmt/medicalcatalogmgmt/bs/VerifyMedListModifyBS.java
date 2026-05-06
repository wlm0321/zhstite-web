/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.CatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Ke11;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Ke12;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.insigma.siis.local.util.DateUtil;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ public class VerifyMedListModifyBS
/*    */   extends BSSupport
/*    */ {
/*    */   public void saveNO(CatalogDTO cdto) throws AppException {
/* 21 */     HBSession sess = HBUtil.getHBSession();
/* 22 */     Query query = sess
/* 23 */       .createQuery("from Ke12 a where a.aaz278=:aaz278");
/* 24 */     query.setLong("aaz278", cdto.getAaz278().longValue());
/* 25 */     List<Ke12> ke12Lst = query.list();
/* 26 */     Ke12 ke12 = ke12Lst.get(0);
/* 27 */     Ke11 ke11 = new Ke11();
/* 28 */     CopyIgnoreProperty.copy(ke12, ke11);
/*    */     
/* 30 */     query = sess
/* 31 */       .createQuery("from Ke11 a where a.aaz278=:aaz278");
/* 32 */     query.setLong("aaz278", cdto.getAaz278().longValue());
/* 33 */     List<Ke11> ke11Lst = query.list();
/* 34 */     if (ke11Lst.isEmpty()) {
/* 35 */       ke11.setAae016("2");
/* 36 */       ke11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 37 */       ke11.setAae015(HBUtil.getSysdate());
/* 38 */       sess.save(ke11);
/*    */     } else {
/* 40 */       ke11 = ke11Lst.get(0);
/* 41 */       ke11.setAae016("2");
/* 42 */       ke11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 43 */       ke11.setAae015(HBUtil.getSysdate());
/* 44 */       sess.update(ke11);
/*    */     } 
/* 46 */     sess.delete(ke12); sess.flush();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void saveToDate(CatalogDTO cdto) throws AppException {
/* 53 */     HBSession sess = HBUtil.getHBSession();
/* 54 */     Query query = sess
/* 55 */       .createQuery("from Ke12 a where a.aaz278=:aaz278");
/* 56 */     query.setLong("aaz278", cdto.getAaz278().longValue());
/* 57 */     List<Ke12> ke12Lst = query.list();
/* 58 */     Ke12 ke12 = ke12Lst.get(0);
/* 59 */     ke12.setAae030(DateUtil.strDateToNum(cdto.getAae030()));
/* 60 */     if (!cdto.getAae031().equals("")) {
/* 61 */       ke12.setAae031(DateUtil.strDateToNum(cdto.getAae031()));
/*    */     }
/* 63 */     ke12.setAae013(cdto.getAae013());
/* 64 */     ke12.setAae035(HBUtil.getSysdate());
/* 65 */     ke12.setEke110(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*    */     
/* 67 */     ke12.getAke001(); ke12.getAaz107();
/* 68 */     if (cdto.getAae031() == null || cdto.getAae031().equals("")) {
/* 69 */       cdto.setAae031("99999999");
/*    */     }
/* 71 */     String dd = "select count(1) from Ke12 a where a.aaz107=" + ke12.getAaz107() + " and a.ake005='" + ke12.getAke005() + "' " + 
/* 72 */       " and(  " + 
/*    */       
/* 74 */       "  ( aae030<=" + DateUtil.strDateToNum(cdto.getAae030()) + 
/* 75 */       " and nvl(aae031,99999999)>=" + DateUtil.strDateToNum(cdto.getAae030()) + " ) or( " + 
/* 76 */       "   aae030<=" + DateUtil.strDateToNum(cdto.getAae031()) + 
/* 77 */       " and nvl(aae031,99999999)>=" + DateUtil.strDateToNum(cdto.getAae031()) + " ) or( " + 
/* 78 */       "   aae030>=" + DateUtil.strDateToNum(cdto.getAae030()) + 
/* 79 */       " and nvl(aae031,99999999)<=" + DateUtil.strDateToNum(cdto.getAae031()) + 
/*    */ 
/*    */ 
/*    */       
/* 83 */       " )" + 
/*    */ 
/*    */       
/* 86 */       " )" + 
/* 87 */       " and aaz278<>" + cdto.getAaz278() + 
/* 88 */       " and ake003='" + cdto.getAke003() + "'";
/* 89 */     SQLQuery sQLQuery = sess
/* 90 */       .createSQLQuery(dd);
/* 91 */     if (!sQLQuery.list().get(0).toString().equals("0")) {
/* 92 */       throw new AppException("璇ユ椂闂存璇ョ洰褰曞凡瀛樺湪鏈夋晥璁板綍锛?);
/*    */     }
/*    */ 
/*    */     
/* 96 */     sess.update(ke12);
/* 97 */     sess.flush();
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\VerifyMedListModifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

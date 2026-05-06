/*    */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*    */ 
/*    */ import com.insigma.odin.framework.AppException;
/*    */ import com.insigma.odin.framework.BSSupport;
/*    */ import com.insigma.odin.framework.persistence.HBSession;
/*    */ import com.insigma.odin.framework.persistence.HBUtil;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.CatalogDTO;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*    */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka21;
/*    */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*    */ import com.lbs.leaf.cp.util.SysUtil;
/*    */ import java.util.List;
/*    */ import org.hibernate.Query;
/*    */ import org.hibernate.SQLQuery;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class ImportItemProtectBS
/*    */   extends BSSupport
/*    */ {
/*    */   public List<?> startQuery() {
/* 26 */     StringBuffer sql = new StringBuffer();
/* 27 */     sql.append("select a.aaz231,a.ake001,a.ake002,b.aae030,b.aae031,b.aka057,b.eke006,a.aae100,a.aae013,a.aka031,a.ake003 from Ka02 a,Ka21 b");
/* 28 */     sql.append(" where a.aaz231 = b.aaz231 and a.aae100 = '1' and a.aka031 = '1' and b.eka018='10' and b.aae100='1' ");
/* 29 */     HBSession sess = HBUtil.getHBSession();
/* 30 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 31 */     List<?> return_List = sQLQuery.list();
/* 32 */     return return_List;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public CatalogDTO queryCatalog(CatalogDTO cdto) throws AppException {
/* 41 */     CatalogDTO returnDto = new CatalogDTO();
/* 42 */     StringBuffer sql = new StringBuffer();
/* 43 */     sql.append("select a.aaz231,a.ake001,b.aka057,b.eke006,a.aae030,a.aae031,a.aka031,b.aae013 from Ka02 a,Ka21 b where 1=1 and a.aaz231 = b.aaz231 ");
/* 44 */     sql.append(" and a.aae100 = '1' and b.eka018='10' and b.aae100='1'");
/* 45 */     sql.append(" and a.aaz231 = " + cdto.getAaz231());
/* 46 */     HBSession sess = HBUtil.getHBSession();
/* 47 */     Query query = sess.createQuery(sql.toString());
/* 48 */     List<?> list = query.list();
/* 49 */     returnDto.setAaz231((Long)((Object[])list.get(0))[0]);
/* 50 */     returnDto.setAke001((String)((Object[])list.get(0))[1]);
/* 51 */     returnDto.setAka057((Double)((Object[])list.get(0))[2]);
/* 52 */     returnDto.setEke006((Double)((Object[])list.get(0))[3]);
/* 53 */     returnDto.setAae030(((Long)((Object[])list.get(0))[4]).toString());
/* 54 */     return returnDto;
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public void updateCatalog(CatalogDTO cdto) throws AppException {
/* 63 */     HBSession sess = HBUtil.getHBSession();
/* 64 */     Ka02 ka02 = (Ka02)sess.load(Ka02.class, cdto.getAaz231());
/* 65 */     ka02.setAka031("1");
/* 66 */     ka02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 67 */     ka02.setAae036(HBUtil.getSysdate());
/* 68 */     sess.update(ka02);
/* 69 */     StringBuffer sql = new StringBuffer();
/* 70 */     sql.append("from Ka21 a where 1=1 ");
/* 71 */     sql.append(" and a.aaz231 = " + cdto.getAaz231());
/* 72 */     sql.append(" and a.eka018 = '10' and a.aae100 = '1'");
/* 73 */     HBSession sess1 = HBUtil.getHBSession();
/* 74 */     Query query = sess1.createQuery(sql.toString());
/* 75 */     List<Ka21> list = query.list();
/* 76 */     Ka21 ka21 = list.get(0);
/*    */ 
/*    */     
/* 79 */     ka21.setAae031(Long.valueOf(Long.parseLong(cdto.getAae030().replace("-", ""))));
/* 80 */     ka21.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 81 */     ka21.setAae036(HBUtil.getSysdate());
/* 82 */     ka21.setAae100("0");
/* 83 */     sess1.update(ka21);
/* 84 */     HBSession sess2 = HBUtil.getHBSession();
/* 85 */     Ka21 ka21_New = new Ka21();
/* 86 */     cdto.setAae030(cdto.getAae030().replace("-", ""));
/* 87 */     if (cdto.getAae031() == null || cdto.getAae031() == "") {
/* 88 */       cdto.setAae031(null);
/*    */     } else {
/* 90 */       cdto.setAae031(cdto.getAae031().replace("-", ""));
/*    */     } 
/* 92 */     CopyIgnoreProperty.copy(cdto, ka21_New);
/* 93 */     ka21_New.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 94 */     ka21_New.setAae036(HBUtil.getSysdate());
/* 95 */     ka21_New.setEka018("10");
/* 96 */     ka21_New.setAae016("1");
/* 97 */     ka21_New.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/* 98 */     sess2.save(ka21_New);
/*    */   }
/*    */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\ImportItemProtectBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

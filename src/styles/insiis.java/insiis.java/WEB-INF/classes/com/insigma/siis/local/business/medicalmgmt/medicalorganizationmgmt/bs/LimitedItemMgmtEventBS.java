/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka02;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Ka03;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.HospLimitedItemDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.OrgInstitusectionDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Ka23;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class LimitedItemMgmtEventBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(OrgInstitusectionDTO oiDTO) throws AppException {
/*  50 */     StringBuffer sql = new StringBuffer();
/*  51 */     sql.append("select a.aaz235 ,a.ake001 ,b.ake002,a.eae020,a.eka018,a.aae030,a.aae031,a.aka057 ,a.aae100,a.aae013 ,b.eke039,b.eke040 ,b.eke013 from ka23 a  , ka02 b where a.ake001=b.ake001 union all select a.aaz235 ,a.ake001,b.ake002, a.eae020,a.eka018,a.aae030,a.aae031,a.aka057,a.aae100,a.aae013 ,b.eke039,b.eke040 ,b.eke013  from  ka23 a ,  ka03 b where a.ake001=b.ake001");
/*     */ 
/*     */     
/*  54 */     HBSession sess = HBUtil.getHBSession();
/*  55 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  56 */     List<?> return_List = sQLQuery.list();
/*  57 */     return return_List;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(HospLimitedItemDTO hliDTO) throws AppException {
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     String sql = "from Ka23 where ake001='" + hliDTO.getAke001() + "' and eae020='" + hliDTO.getEae020() + "' and eka018='" + hliDTO.getEka018() + "' ";
/*  68 */     if (hliDTO.getAaz235() != null) {
/*  69 */       sql = String.valueOf(sql) + " and aaz235<>'" + hliDTO.getAaz235() + "'";
/*     */     }
/*     */     
/*  72 */     sql = String.valueOf(sql) + " and  nvl(aae031,99999999)>" + new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd"));
/*  73 */     List<Ka23> ka23l = sess.createQuery(sql).list();
/*  74 */     if (ka23l.size() > 0) {
/*  75 */       throw new AppException(" 璇ョ洰褰?璇ラ櫓绉嶏紝璇ヤ汉缇ゅ凡瀛樺湪浠婂ぉ鏈夋晥鐨勭櫥璁拌褰曪紝鍙兘淇敼涓嶈兘鏂板");
/*     */     }
/*     */ 
/*     */     
/*  79 */     if (hliDTO.getAaz235() != null) {
/*  80 */       List<Ka23> ka23List = sess.createQuery("from Ka23 where aaz235=:aaz235").setLong("aaz235", hliDTO.getAaz235().longValue()).list();
/*  81 */       Ka23 ka23 = ka23List.get(0);
/*  82 */       CopyIgnoreProperty.copy(hliDTO, ka23);
/*  83 */       ka23.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  84 */       ka23.setAae036(HBUtil.getSysdate());
/*  85 */       ka23.setAae016("1");
/*  86 */       sess.save(ka23);
/*  87 */       List<Ka02> ka02List = sess.createQuery("from Ka02 a where a.ake001=:ake001").setString("ake001", hliDTO.getAke001()).list();
/*  88 */       if (ka02List.size() <= 0) {
/*  89 */         List<Ka03> ka03List = sess.createQuery("from Ka03 a where a.ake001=:ake001").setString("ake001", hliDTO.getAke001()).list();
/*  90 */         Ka03 ka03 = ka03List.get(0);
/*  91 */         ka03.setAka032("1");
/*  92 */         sess.update(ka03);
/*     */       } else {
/*  94 */         Ka02 ka02 = ka02List.get(0);
/*  95 */         ka02.setAka032("1");
/*  96 */         sess.update(ka02);
/*     */       } 
/*     */     } else {
/*     */       
/* 100 */       Ka23 ka23 = new Ka23();
/* 101 */       CopyIgnoreProperty.copy(hliDTO, ka23);
/* 102 */       ka23.setAaz235(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ235"))));
/*     */       
/* 104 */       List<Ka02> ka02List = sess.createQuery("from Ka02 a where a.ake001=:ake001").setString("ake001", hliDTO.getAke001()).list();
/* 105 */       if (ka02List.size() <= 0) {
/* 106 */         List<Ka03> ka03List = sess.createQuery("from Ka03 a where a.ake001=:ake001").setString("ake001", hliDTO.getAke001()).list();
/* 107 */         Ka03 ka03 = ka03List.get(0);
/* 108 */         ka03.setAka032("1");
/* 109 */         sess.update(ka03);
/*     */       } else {
/* 111 */         Ka02 ka02 = ka02List.get(0);
/* 112 */         ka02.setAka032("1");
/* 113 */         sess.update(ka02);
/*     */       } 
/* 115 */       ka23.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 116 */       ka23.setAae036(HBUtil.getSysdate());
/* 117 */       ka23.setAae016("1");
/* 118 */       sess.save(ka23);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalorganizationmgmt\bs\LimitedItemMgmtEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

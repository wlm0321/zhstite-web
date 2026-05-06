/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kf11;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.bs.InstituQuotaDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs.SearchDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ 
/*     */ public class InstituQuotaBS extends BSSupport {
/*     */   public List query(SearchDTO dto) throws AppException {
/*  16 */     HBSession sess = HBUtil.getHBSession();
/*  17 */     String sql = "", sql1 = "";
/*  18 */     if (!dto.getAae041().equals("")) {
/*  19 */       sql = String.valueOf(sql) + " and  (b.aae041>=" + dto.getAae041() + "or( b.aae042 >=" + dto.getAae041() + " and b.aae041 <=" + dto.getAae041() + "))";
/*     */     }
/*  21 */     if (!dto.getAae042().equals("")) {
/*  22 */       sql = String.valueOf(sql) + " and  (b.aae042<=" + dto.getAae042() + " or (b.aae041<=" + dto.getAae042() + " and b.aae042>=" + dto.getAae042() + "))";
/*     */     }
/*  24 */     if (!dto.getAaz107().equals("")) {
/*  25 */       sql = String.valueOf(sql) + " and  a.aaz107=" + dto.getAaz107();
/*     */     }
/*  27 */     if (!dto.getAka101().equals(""))
/*  28 */       sql = String.valueOf(sql) + " and a.aka101 =" + dto.getAka101(); 
/*  29 */     if (!dto.getAkb023().equals(""))
/*  30 */       sql = String.valueOf(sql) + " and a.akb023 ='" + dto.getAkb023() + "'"; 
/*  31 */     if (!dto.getAae100().equals(""))
/*  32 */       sql = String.valueOf(sql) + " and a.aae100 =" + dto.getAae100(); 
/*  33 */     if (!dto.getEkf004().equals("")) {
/*  34 */       sql = String.valueOf(sql) + " and a.ekf004 =" + dto.getEkf004();
/*     */     }
/*  36 */     String tt = 
/*  37 */       "select b.aaz274,  b.aaz107, b.akb020, b.aae140,b.aaa027, b.aae001,b.aae041,b.aae042,b.akb082,b.aae011,b.aae013 , a.aae044 , b.akb083 from kb01 a,kf11 b where a.aaz107=b.aaz107 " + 
/*  38 */       sql + " order by b.aae036";
/*     */     
/*  40 */     List list = sess.createSQLQuery(tt).list();
/*     */ 
/*     */ 
/*     */     
/*  44 */     return list;
/*     */   }
/*     */   
/*     */   public void save(InstituQuotaDTO dto) throws AppException {
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     String s = "";
/*  50 */     if (!"".equals(dto.getAaz274())) {
/*  51 */       s = " and aaz274<>" + dto.getAaz274();
/*     */     }
/*  53 */     s = "select  1   from kf11 t where aaz107=" + dto.getAaz107() + " and aae041<=" + dto.getAae041() + " and aae042>=" + dto.getAae041() + s + 
/*  54 */       " union all " + 
/*  55 */       "select  1   from kf11 t where aaz107=" + dto.getAaz107() + " and aae041<=" + dto.getAae042() + " and aae042>=" + dto.getAae042() + s + 
/*  56 */       " union all " + 
/*  57 */       "select  1   from kf11 t where aaz107=" + dto.getAaz107() + " and aae041>=" + dto.getAae041() + " and aae042<=" + dto.getAae042() + s;
/*  58 */     List l = sess.createSQLQuery(s).list();
/*  59 */     if (l.size() > 0) {
/*  60 */       throw new AppException("璇ユ鏃堕棿宸插瓨鍦ㄧ櫥璁?);
/*     */     }
/*     */     
/*  63 */     if ("".equals(dto.getAaz274())) {
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  68 */       Kf11 kf11 = new Kf11();
/*     */       
/*  70 */       List<E> list = sess.createSQLQuery("select akb020 from kb01 where aaz107=" + dto.getAaz107()).list();
/*  71 */       if (list.size() == 0) {
/*  72 */         throw new AppException("鍖婚櫌缂栫爜涓嶅瓨鍦紒 kb01");
/*     */       }
/*  74 */       kf11.setAkb020(list.get(0).toString());
/*  75 */       CopyIgnoreProperty.copy(dto, kf11);
/*     */       
/*  77 */       kf11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */       
/*  79 */       kf11.setAae036(HBUtil.getSysdate());
/*  80 */       kf11.setAae001(Long.valueOf(dto.getAae041().toString().substring(0, 4)));
/*  81 */       kf11.setAae140("20");
/*  82 */       kf11.setAaz274(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ274"))));
/*  83 */       kf11.setAaa027("330400");
/*  84 */       sess.save(kf11);
/*     */     } else {
/*  86 */       List<Kf11> kf11List = sess.createQuery("from Kf11 where aaz274=" + dto.getAaz274()).list();
/*  87 */       Kf11 kf11 = kf11List.get(0);
/*  88 */       kf11.setAae041(dto.getAae041());
/*  89 */       kf11.setAae042(dto.getAae042());
/*  90 */       kf11.setAae001(Long.valueOf(dto.getAae041().toString().substring(0, 4)));
/*  91 */       kf11.setAkb082(new Double(dto.getAkb082()));
/*  92 */       if (!"".equals(dto.getAkb083()) && dto.getAkb083() != null) {
/*  93 */         kf11.setAkb083(new Double(dto.getAkb083()));
/*     */       } else {
/*     */         
/*  96 */         kf11.setAkb083(null);
/*     */       } 
/*  98 */       kf11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*     */       
/* 100 */       kf11.setAae036(HBUtil.getSysdate());
/* 101 */       sess.update(kf11);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalorganizationmgmt\bs\InstituQuotaBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

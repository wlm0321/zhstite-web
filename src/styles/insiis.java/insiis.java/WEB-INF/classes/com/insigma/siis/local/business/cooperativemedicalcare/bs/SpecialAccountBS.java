/*     */ package WEB.com.insigma.siis.local.business.cooperativemedicalcare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.comm.CommQueryBS;
/*     */ import com.insigma.odin.framework.comm.query.PageQueryData;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.search.SearchDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.entity.Acne;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class SpecialAccountBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long aaz002;
/*     */   
/*     */   public Long getAaz002() {
/*  41 */     return this.aaz002;
/*     */   }
/*     */   
/*     */   public void setAaz002(Long aaz002) {
/*  45 */     this.aaz002 = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String checkPersonNowTreatment(Long aac001) throws AppException {
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     Query query = sess.createQuery("From Kc51 Where aac001=:aac001 And aae140='25' And aae100='1' And aae030 <= to_number(trim(to_char(Sysdate,'yyyymmdd'))) And aae031 >= to_number(trim(to_char(Sysdate,'yyyymmdd')))");
/*  57 */     query.setLong("aac001", aac001.longValue());
/*  58 */     List<Ac43> list = query.list();
/*     */     
/*  60 */     if (list.size() == 1) {
/*  61 */       return "1";
/*     */     }
/*  63 */     return "0";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public PageQueryData searchPersonInfo(SearchDTO searchDTO) throws AppException {
/*  74 */     String sql = searchDTO.getSearchText();
/*     */     
/*  76 */     CommQueryBS bs = new CommQueryBS();
/*  77 */     return bs.query(sql, "SQL", (Integer.valueOf(searchDTO.getStart()) == null) ? 0 : searchDTO.getStart(), searchDTO.getLimit());
/*     */   }
/*     */   
/*     */   public void save(Long aac001) throws AppException {
/*  81 */     HBSession sess = HBUtil.getHBSession();
/*  82 */     Long ezd001 = null;
/*  83 */     String aaa121 = null;
/*  84 */     Long aaz289 = null;
/*     */     
/*  86 */     Long aaz308 = null;
/*     */     try {
/*  88 */       aaz308 = BusinessLogBS.initializeBusEvent(this.aaz002, "acne");
/*  89 */     } catch (Exception exception) {}
/*     */ 
/*     */     
/*  92 */     String sql = "Select e.ezd001,a.aaa121,a.aaz289  From Ac43 a,ab10 b,adf3 c,adf2 e  Where a.Aac001 = " + 
/*     */       
/*  94 */       aac001 + " " + 
/*  95 */       " And a.Aae140 = '25' " + 
/*  96 */       " And Substr(To_Char(a.Aae003), 0, 4) = Trim(To_Char(Sysdate, 'yyyy')) " + 
/*  97 */       " And a.eaz035 = b.eaz035 " + 
/*  98 */       " And b.ead001 = c.ead001 " + 
/*  99 */       " And c.ezd001 = e.ezd001 " + 
/* 100 */       " and a.eac002='0' ";
/*     */     
/* 102 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 103 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 104 */     while (ite.hasNext()) {
/* 105 */       Object[] obj = ite.next();
/* 106 */       if (obj[0] != null)
/* 107 */         ezd001 = Long.valueOf(obj[0].toString().trim()); 
/* 108 */       if (obj[1] != null)
/* 109 */         aaa121 = obj[1].toString().trim(); 
/* 110 */       if (obj[2] != null) {
/* 111 */         aaz289 = Long.valueOf(obj[2].toString().trim());
/*     */       }
/*     */     } 
/* 114 */     if (!"N20004".equals(aaa121)) {
/* 115 */       throw new AppException("鍙湁鍦?鍗曚釜浜哄憳缂磋垂鏍稿畾 涓仛鐨勭壒娈婁汉鍛樻墠鑳藉湪璇ユā鍧椾腑鍒拌处");
/*     */     }
/* 117 */     if (aaz289.longValue() - 2504L != 0L) {
/* 118 */       throw new AppException("璇ユā鍧楀彧鏈夌壒娈婁汉鍛樻墠鑳藉仛鍒拌处");
/*     */     }
/* 120 */     Acne acne = new Acne();
/* 121 */     acne.setAaz308(aaz308);
/* 122 */     acne.setAac001(aac001);
/* 123 */     acne.setEzd001(ezd001);
/* 124 */     sess.save(acne);
/*     */   }
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 129 */     HBSession sess = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 132 */     Query query_aa50 = sess.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 133 */     query_aa50.setLong("aaz002", aaz002.longValue());
/* 134 */     List<Aa50> list_aa50 = query_aa50.list();
/* 135 */     long ezd001 = 0L;
/* 136 */     for (int i = 0; i < list_aa50.size(); i++) {
/*     */       
/* 138 */       Aa50 aa50 = list_aa50.get(i);
/* 139 */       if ("acne".equalsIgnoreCase(aa50.getAaz309())) {
/*     */         
/* 141 */         Query query_acne = sess.createQuery("from Acne a where a.aaz308=:aaz308");
/* 142 */         query_acne.setLong("aaz308", aa50.getAaz308().longValue());
/* 143 */         if (query_acne.list().size() < 0)
/* 144 */           throw new AppException("鑾峰彇浜哄憳淇℃伅澶辫触"); 
/* 145 */         Acne acne = (Acne)query_acne.uniqueResult();
/* 146 */         ezd001 = acne.getEzd001().longValue();
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */     
/* 152 */     if (ezd001 != 0.0D) {
/* 153 */       CallableStatement proc = null;
/*     */       try {
/* 155 */         proc = sess
/* 156 */           .connection()
/* 157 */           .prepareCall(
/* 158 */             "{ call Sbp_Denizenmedicaremgmt.p_HZYLDZ(?,?,?) }");
/*     */         
/* 160 */         proc.setLong(1, ezd001);
/* 161 */         proc.registerOutParameter(2, 4);
/* 162 */         proc.registerOutParameter(3, 12);
/* 163 */         proc.execute();
/* 164 */         Integer ret = Integer.valueOf(proc.getInt(2));
/* 165 */         String msg = proc.getString(3);
/* 166 */         if (ret.intValue() == -1) {
/* 167 */           throw new AppException(msg);
/*     */         }
/* 169 */         sess.flush();
/*     */       }
/* 171 */       catch (SQLException e) {
/* 172 */         throw new AppException("鍒拌处澶辫触", e);
/*     */       } finally {
/*     */         try {
/* 175 */           if (proc != null)
/* 176 */             proc.close(); 
/* 177 */         } catch (SQLException ex) {
/* 178 */           throw new AppException("", ex);
/*     */         } 
/*     */       } 
/*     */     } else {
/* 182 */       throw new AppException("鑾峰彇浜哄憳淇℃伅澶辫触");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\cooperativemedicalcare\bs\SpecialAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

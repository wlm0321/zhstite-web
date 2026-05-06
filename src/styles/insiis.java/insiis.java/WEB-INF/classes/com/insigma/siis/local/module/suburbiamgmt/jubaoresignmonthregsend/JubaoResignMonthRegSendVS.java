/*     */ package WEB.com.insigma.siis.local.module.suburbiamgmt.jubaoresignmonthregsend;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.oldage.bs.ChengxiangjubaoBS;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.IcncDTO;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.bs.JubaoResignMonthRegBS;
/*     */ import com.insigma.siis.local.module.oldagemgmt.chengxiangjubao.Icn8DTO;
/*     */ import com.insigma.siis.local.module.suburbiamgmt.jubaoresignmonthregsend.JubaoResignMonthRegSendDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Date;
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
/*     */ public class JubaoResignMonthRegSendVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Icn8DTO> geticn8(Long aac001) throws AppException {
/*  40 */     ChengxiangjubaoBS cxjb = new ChengxiangjubaoBS();
/*  41 */     return cxjb.geticn8(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<IcncDTO> geticnc(Long aac001) throws AppException {
/*  50 */     JubaoResignMonthRegBS bs = new JubaoResignMonthRegBS();
/*  51 */     return bs.geticnc(aac001);
/*     */   }
/*     */   
/*     */   public void save(JubaoResignMonthRegSendDTO dto) throws AppException {
/*  55 */     Long aac001 = dto.getAac001();
/*  56 */     HBSession sess = HBUtil.getHBSession();
/*  57 */     Long eaz035 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ223")));
/*  58 */     String sql = "select ceil(sum(a.aae009)/12)*500 From Icnc a, Ac43 b Where a.aac001 = b.aac001 and b.aae140='12'  and b.aaa121='T20033'  And To_Char(a.aae036, 'yyyymm') = b.aae003  And a.aac001=" + 
/*     */       
/*  60 */       aac001;
/*  61 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  62 */     if (sQLQuery == null) {
/*  63 */       throw new AppException("璇ヤ汉鍛樼敓鎴怉C43鏁版嵁");
/*     */     }
/*  65 */     String je = sQLQuery.uniqueResult().toString();
/*  66 */     String ac43_sql_12 = "select Distinct b.aaz223 From Icnc a, Ac43 b Where a.Aac001 = b.Aac001 and b.aae140='12' and b.aaa121='T20033'  And To_Char(Aae036, 'yyyymm') = b.Aae003  And a.aac001=" + 
/*     */       
/*  68 */       aac001;
/*  69 */     String aaz223_12 = sess.createSQLQuery(ac43_sql_12).uniqueResult().toString();
/*  70 */     String ac43_sql_17 = "select Distinct b.aaz223 From Icnc a, Ac43 b Where a.Aac001 = b.Aac001 and b.aae140='17' and b.aaa121='T20033'  And To_Char(Aae036, 'yyyymm') = b.Aae003  And a.aac001=" + 
/*     */       
/*  72 */       aac001;
/*  73 */     String aaz223_17 = sess.createSQLQuery(ac43_sql_17).uniqueResult().toString();
/*  74 */     Ac43 ac43_12 = new Ac43();
/*  75 */     ac43_12 = (Ac43)sess.load(Ac43.class, Long.valueOf(Long.parseLong(aaz223_12)));
/*  76 */     if (ac43_12.getAae022().doubleValue() != Double.valueOf(je).doubleValue()) {
/*  77 */       throw new AppException("涓汉搴旂即閲戦涓嶅尮閰?);
/*     */     }
/*  79 */     ac43_12.setEaz035(eaz035);
/*  80 */     sess.update(ac43_12);
/*  81 */     Ac43 ac43_17 = new Ac43();
/*  82 */     ac43_17 = (Ac43)sess.load(Ac43.class, Long.valueOf(Long.parseLong(aaz223_17)));
/*  83 */     ac43_17.setEaz035(eaz035);
/*  84 */     sess.update(ac43_17);
/*  85 */     sess.flush();
/*  86 */     CallableStatement proc = null;
/*     */     try {
/*  88 */       proc = sess
/*  89 */         .connection()
/*  90 */         .prepareCall(
/*  91 */           "{ call Sbp_Denizenoldmgmt.p_Jubaocollection(?,?,?,?,?,?) }");
/*     */       
/*  93 */       proc.setLong(1, eaz035.longValue());
/*  94 */       proc.setString(2, DateUtil.dateToString(new Date(), "yyyyMM"));
/*  95 */       proc.setString(3, "T20090");
/*  96 */       proc.setString(4, SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  97 */       proc.registerOutParameter(5, 4);
/*  98 */       proc.registerOutParameter(6, 12);
/*  99 */       proc.execute();
/* 100 */       Integer ret = Integer.valueOf(proc.getInt(5));
/* 101 */       String msg = proc.getString(6);
/* 102 */       if (ret.intValue() == -1) {
/* 103 */         throw new AppException(msg);
/*     */       }
/* 105 */       sess.flush();
/* 106 */     } catch (SQLException e) {
/* 107 */       throw new AppException("鐢熸垚ab10澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 110 */         if (proc != null)
/* 111 */           proc.close(); 
/* 112 */       } catch (SQLException ex) {
/* 113 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */     
/* 117 */     CallableStatement proc1 = null;
/*     */     try {
/* 119 */       proc1 = sess
/* 120 */         .connection()
/* 121 */         .prepareCall(
/* 122 */           "{ call Sbp_Denizenoldmgmt.p_Patifycollect_Peson(?,?,?,?) }");
/*     */       
/* 124 */       proc1.setLong(1, eaz035.longValue());
/* 125 */       proc1.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 126 */       proc1.registerOutParameter(3, 4);
/* 127 */       proc1.registerOutParameter(4, 12);
/* 128 */       proc1.execute();
/* 129 */       Integer ret = Integer.valueOf(proc1.getInt(3));
/* 130 */       String msg = proc1.getString(4);
/* 131 */       if (ret.intValue() == -1) {
/* 132 */         throw new AppException(msg);
/*     */       }
/* 134 */       sess.flush();
/* 135 */     } catch (SQLException e) {
/* 136 */       throw new AppException("鐢熸垚ad10澶辫触", e);
/*     */     } finally {
/*     */       try {
/* 139 */         if (proc1 != null)
/* 140 */           proc1.close(); 
/* 141 */       } catch (SQLException ex) {
/* 142 */         throw new AppException("", ex);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\suburbiamgmt\jubaoresignmonthregsend\JubaoResignMonthRegSendVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

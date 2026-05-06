/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.DateUtil;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentSearchDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class UnemploymentSearchBS
/*     */ {
/*     */   public List<UnemploymentSearchDTO> retrivePerson(String eab009, String eab030, String zzz999, String eae008) throws AppException {
/*  24 */     List<UnemploymentSearchDTO> list1111 = new ArrayList<UnemploymentSearchDTO>();
/*  25 */     String aae002 = String.valueOf(eae008.substring(0, 4)) + eae008.substring(5, 7);
/*     */     
/*  27 */     if (zzz999.equals("1")) {
/*     */       
/*  29 */       String sql = "select distinct x.eac001,x.aac003,a.eae007,a.eae008,x.aac001,a.ejc004,a.ejc001,x.aac004,x.aae135,a.ajc151,a.ajc076 from Jcb1 a,Ac01 x where a.aae002=" + 
/*     */         
/*  31 */         aae002 + " and a.aac001=x.aac001";
/*     */       
/*  33 */       if (eab009 != null && !eab009.trim().equals("")) {
/*  34 */         sql = String.valueOf(sql) + " and a.eab036='" + eab009 + "'";
/*     */       }
/*  36 */       if (eab030 != null && !eab030.trim().equals("")) {
/*  37 */         sql = String.valueOf(sql) + " and a.eab037='" + eab030 + "'";
/*     */       }
/*     */       
/*  40 */       sql = String.valueOf(sql) + " order by a.ejc004,a.ejc001";
/*     */       
/*  42 */       SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/*  43 */       List<?> list = sQLQuery.list();
/*  44 */       for (int i = 0; i < list.size(); i++) {
/*  45 */         UnemploymentSearchDTO dto = new UnemploymentSearchDTO();
/*  46 */         dto.setEac001(String.valueOf(((Object[])list.get(i))[0]));
/*  47 */         dto.setAac003(String.valueOf(((Object[])list.get(i))[1]));
/*  48 */         dto.setEae007(String.valueOf(((Object[])list.get(i))[2]));
/*  49 */         dto.setEae008(String.valueOf(((Object[])list.get(i))[3]));
/*  50 */         dto.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/*  51 */         dto.setEjc004(String.valueOf(((Object[])list.get(i))[5]));
/*  52 */         dto.setEjc001(String.valueOf(((Object[])list.get(i))[6]));
/*  53 */         dto.setAac004(String.valueOf(((Object[])list.get(i))[7]));
/*  54 */         dto.setAae135(String.valueOf(((Object[])list.get(i))[8]));
/*  55 */         dto.setAjc151(Long.valueOf(String.valueOf(((Object[])list.get(i))[9])));
/*  56 */         dto.setAjc076(Double.valueOf(String.valueOf(((Object[])list.get(i))[10])));
/*  57 */         dto.setEjc016("01");
/*  58 */         list1111.add(dto);
/*     */       } 
/*  60 */     } else if (zzz999.equals("2")) {
/*     */       
/*  62 */       String sql = "select  distinct   x.eac001,x.aac003,a.eae007,a.eae008,x.aac001,a.ejc004,a.ejc001,x.aac004,x.aae135,a.ajc151,a.ajc076 from Jcb1 a,Ac01 x where a.aae002=" + 
/*     */         
/*  64 */         aae002 + " and a.aac001=x.aac001";
/*     */       
/*  66 */       if (eab009 != null && !eab009.trim().equals("")) {
/*  67 */         sql = String.valueOf(sql) + " and a.eab036='" + eab009 + "'";
/*     */       }
/*  69 */       if (eab030 != null && !eab030.trim().equals("")) {
/*  70 */         sql = String.valueOf(sql) + " and a.eab037='" + eab030 + "'";
/*     */       }
/*     */       
/*  73 */       sql = String.valueOf(sql) + " and a.aac001 not in (select m.aac001 from Jca4 m where m.aae002=" + aae002 + " and m.aae100='1' ) order by a.ejc004,a.ejc001";
/*     */       
/*  75 */       SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/*  76 */       List<?> list = sQLQuery.list();
/*  77 */       for (int i = 0; i < list.size(); i++) {
/*  78 */         UnemploymentSearchDTO dto = new UnemploymentSearchDTO();
/*  79 */         dto.setEac001(String.valueOf(((Object[])list.get(i))[0]));
/*  80 */         dto.setAac003(String.valueOf(((Object[])list.get(i))[1]));
/*  81 */         dto.setEae007(String.valueOf(((Object[])list.get(i))[2]));
/*  82 */         dto.setEae008(String.valueOf(((Object[])list.get(i))[3]));
/*  83 */         dto.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/*  84 */         dto.setEjc004(String.valueOf(((Object[])list.get(i))[5]));
/*  85 */         dto.setEjc001(String.valueOf(((Object[])list.get(i))[6]));
/*  86 */         dto.setAac004(String.valueOf(((Object[])list.get(i))[7]));
/*  87 */         dto.setAae135(String.valueOf(((Object[])list.get(i))[8]));
/*  88 */         dto.setAjc151(Long.valueOf(String.valueOf(((Object[])list.get(i))[9])));
/*  89 */         dto.setAjc076(Double.valueOf(String.valueOf(((Object[])list.get(i))[10])));
/*  90 */         dto.setEjc016("01");
/*  91 */         list1111.add(dto);
/*     */       }
/*     */     
/*  94 */     } else if (zzz999.equals("3")) {
/*     */       
/*  96 */       String sql = "select distinct x.eac001,x.aac003,a.eae007,a.eae008,x.aac001,a.ejc004,a.ejc001,x.aac004,x.aae135,a.ajc151,a.ajc076,b.ejc016 from Jcb1 a,Ac01 x,Jca4 b where a.aae002=" + 
/*     */         
/*  98 */         aae002 + " and a.aac001=x.aac001" + 
/*  99 */         " and b.aae002=" + aae002 + " and b.aae100='1' and b.aac001=a.aac001";
/*     */       
/* 101 */       if (eab009 != null && !eab009.trim().equals("")) {
/* 102 */         sql = String.valueOf(sql) + " and a.eab036='" + eab009 + "'";
/*     */       }
/* 104 */       if (eab030 != null && !eab030.trim().equals("")) {
/* 105 */         sql = String.valueOf(sql) + " and a.eab037='" + eab030 + "'";
/*     */       }
/*     */       
/* 108 */       sql = String.valueOf(sql) + " order by a.ejc004,a.ejc001";
/*     */       
/* 110 */       SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 111 */       List<?> list = sQLQuery.list();
/* 112 */       for (int i = 0; i < list.size(); i++) {
/* 113 */         UnemploymentSearchDTO dto = new UnemploymentSearchDTO();
/* 114 */         dto.setEac001(String.valueOf(((Object[])list.get(i))[0]));
/* 115 */         dto.setAac003(String.valueOf(((Object[])list.get(i))[1]));
/* 116 */         dto.setEae007(String.valueOf(((Object[])list.get(i))[2]));
/* 117 */         dto.setEae008(String.valueOf(((Object[])list.get(i))[3]));
/* 118 */         dto.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[4])));
/* 119 */         dto.setEjc004(String.valueOf(((Object[])list.get(i))[5]));
/* 120 */         dto.setEjc001(String.valueOf(((Object[])list.get(i))[6]));
/* 121 */         dto.setAac004(String.valueOf(((Object[])list.get(i))[7]));
/* 122 */         dto.setAae135(String.valueOf(((Object[])list.get(i))[8]));
/* 123 */         dto.setAjc151(Long.valueOf(String.valueOf(((Object[])list.get(i))[9])));
/* 124 */         dto.setAjc076(Double.valueOf(String.valueOf(((Object[])list.get(i))[10])));
/* 125 */         dto.setEjc016(String.valueOf(((Object[])list.get(i))[11]));
/* 126 */         list1111.add(dto);
/*     */       } 
/*     */     } 
/* 129 */     return list1111;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dochanges(Long aae002, String eab036) throws AppException {
/* 136 */     if (aae002.longValue() < (new Long(DateUtil.getYM((new SysCal()).getSysdate()).intValue())).longValue()) {
/* 137 */       throw new AppException("涓嶈兘鐢熸垚灏忎簬褰撳墠骞存湀鐨勫簲鍙戝悕鍐岋紒");
/*     */     }
/*     */ 
/*     */     
/* 141 */     String sql = "select a.aac001 from Ac82 a where a.aae002=" + aae002 + " and a.eae003='50' and a.aac001 in (select b.aac001 from Jcb1 b where b.aae002=" + 
/* 142 */       aae002 + " and b.eab036='" + eab036 + "')";
/*     */     
/* 144 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 145 */     List<?> list = sQLQuery.list();
/*     */     
/* 147 */     if (list.size() > 0) {
/* 148 */       throw new AppException("璇ラ晣/琛楅亾宸茬粡璁板笎锛屼笉鑳界敓鎴愬簲鍙戝悕鍐岋紒");
/*     */     }
/* 150 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */ 
/*     */ 
/*     */     
/* 154 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 156 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_UnemploymentJcb1(?,?,?) }");
/* 157 */       proc.setLong(1, aae002.longValue());
/* 158 */       proc.setString(2, eab036);
/* 159 */       proc.setString(3, aae011);
/* 160 */       proc.execute();
/* 161 */     } catch (Exception e) {
/* 162 */       e.printStackTrace();
/* 163 */       throw new AppException("搴斿彂鍚嶅唽鐢熸垚澶辫触锛?);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void payBalance(Long aae002, String eab036) throws AppException {
/* 175 */     String sql = "select a.aac001 from Ac82 a where a.aae002=" + aae002 + " and a.eae003='50' and a.aac001 in (select b.aac001 from Jcb1 b where b.aae002=" + 
/* 176 */       aae002 + " and b.eab036='" + eab036 + "')";
/*     */     
/* 178 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 179 */     List<?> list = sQLQuery.list();
/*     */     
/* 181 */     if (list.size() > 0) {
/* 182 */       throw new AppException("璇ラ晣/琛楅亾宸茬粡璁板笎锛?);
/*     */     }
/*     */     
/* 185 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 188 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_PayUnemployment(?,?) }");
/* 189 */       proc.setLong(1, aae002.longValue());
/* 190 */       proc.setString(2, eab036);
/* 191 */       proc.execute();
/* 192 */     } catch (Exception e) {
/* 193 */       e.printStackTrace();
/* 194 */       throw new AppException("璁板笎澶辫触锛?);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void rollback(Long aae002, String eab036) throws AppException {
/* 205 */     String sql = "select a.aac001 from Ac82 a where a.aae002=" + aae002 + " and a.eae003='50' and a.aac001 in (select b.aac001 from Jcb1 b where b.aae002=" + 
/* 206 */       aae002 + " and b.eab036='" + eab036 + "')";
/*     */     
/* 208 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 209 */     List<?> list = sQLQuery.list();
/*     */     
/* 211 */     if (list.size() == 0) {
/* 212 */       throw new AppException("璇ラ晣/琛楅亾杩樻湭璁板笎,涓嶇敤鍥為€€锛?);
/*     */     }
/*     */     
/* 215 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 218 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_PayUnemployment_Rollback(?,?) }");
/* 219 */       proc.setLong(1, aae002.longValue());
/* 220 */       proc.setString(2, eab036);
/* 221 */       proc.execute();
/* 222 */     } catch (Exception e) {
/* 223 */       e.printStackTrace();
/* 224 */       throw new AppException("璁板笎鍥為€€澶辫触锛?);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\UnemploymentSearchBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.unemployment.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentPriceSubsidyDTO;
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
/*     */ public class UnemploymentPriceSubsidyBS
/*     */ {
/*     */   public List<UnemploymentPriceSubsidyDTO> retrivePerson(String eab009, String eab030, String zzz999, String eae008) throws AppException {
/*  22 */     List<UnemploymentPriceSubsidyDTO> list_DTO = new ArrayList<UnemploymentPriceSubsidyDTO>();
/*  23 */     String aae002 = String.valueOf(eae008.substring(0, 4)) + eae008.substring(5, 7);
/*     */     
/*  25 */     if (zzz999.equals("1")) {
/*  26 */       String sql = "select distinct x.eac001,x.aac003,x.aac001,a.ejc004,a.ejc001,x.aac004,x.aae135,a.ajc151,a.ejc018*100 ejc018,a.ejc019 from Jcb5 a,Ac01 x where a.aae002=" + 
/*     */         
/*  28 */         aae002 + " and a.aac001=x.aac001";
/*     */       
/*  30 */       if (eab009 != null && !eab009.trim().equals("")) {
/*  31 */         sql = String.valueOf(sql) + " and a.eab036='" + eab009 + "'";
/*     */       }
/*  33 */       if (eab030 != null && !eab030.trim().equals("")) {
/*  34 */         sql = String.valueOf(sql) + " and a.eab037='" + eab030 + "'";
/*     */       }
/*     */       
/*  37 */       sql = String.valueOf(sql) + " order by a.ejc004,a.ejc001";
/*     */       
/*  39 */       SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/*  40 */       List<?> list = sQLQuery.list();
/*  41 */       for (int i = 0; i < list.size(); i++) {
/*  42 */         UnemploymentPriceSubsidyDTO dto = new UnemploymentPriceSubsidyDTO();
/*  43 */         dto.setEac001(String.valueOf(((Object[])list.get(i))[0]));
/*  44 */         dto.setAac003(String.valueOf(((Object[])list.get(i))[1]));
/*  45 */         dto.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/*  46 */         dto.setEjc004(String.valueOf(((Object[])list.get(i))[3]));
/*  47 */         dto.setEjc001(String.valueOf(((Object[])list.get(i))[4]));
/*  48 */         dto.setAac004(String.valueOf(((Object[])list.get(i))[5]));
/*  49 */         dto.setAae135(String.valueOf(((Object[])list.get(i))[6]));
/*  50 */         dto.setAjc151(Long.valueOf(String.valueOf(((Object[])list.get(i))[7])));
/*  51 */         dto.setEjc018(Double.valueOf(String.valueOf(((Object[])list.get(i))[8])));
/*     */         
/*  53 */         dto.setEjc019(Double.valueOf(String.valueOf(((Object[])list.get(i))[9])));
/*  54 */         dto.setEjc016("01");
/*  55 */         list_DTO.add(dto);
/*     */       } 
/*  57 */     } else if (zzz999.equals("2")) {
/*     */       
/*  59 */       String sql = "select  distinct   x.eac001,x.aac003,x.aac001,a.ejc004,a.ejc001,x.aac004,x.aae135,a.ajc151,a.ejc018*100 ejc018,a.ejc019 from Jcb5 a,Ac01 x where a.aae002=" + 
/*     */         
/*  61 */         aae002 + " and a.aac001=x.aac001";
/*     */       
/*  63 */       if (eab009 != null && !eab009.trim().equals("")) {
/*  64 */         sql = String.valueOf(sql) + " and a.eab036='" + eab009 + "'";
/*     */       }
/*  66 */       if (eab030 != null && !eab030.trim().equals("")) {
/*  67 */         sql = String.valueOf(sql) + " and a.eab037='" + eab030 + "'";
/*     */       }
/*     */       
/*  70 */       sql = String.valueOf(sql) + " and a.aac001 not in (select m.aac001 from Jcb6 m where m.aae002=" + aae002 + " and m.aae100='1' ) order by a.ejc004,a.ejc001";
/*     */       
/*  72 */       SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/*  73 */       List<?> list = sQLQuery.list();
/*  74 */       for (int i = 0; i < list.size(); i++) {
/*  75 */         UnemploymentPriceSubsidyDTO dto = new UnemploymentPriceSubsidyDTO();
/*  76 */         dto.setEac001(String.valueOf(((Object[])list.get(i))[0]));
/*  77 */         dto.setAac003(String.valueOf(((Object[])list.get(i))[1]));
/*  78 */         dto.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/*  79 */         dto.setEjc004(String.valueOf(((Object[])list.get(i))[3]));
/*  80 */         dto.setEjc001(String.valueOf(((Object[])list.get(i))[4]));
/*  81 */         dto.setAac004(String.valueOf(((Object[])list.get(i))[5]));
/*  82 */         dto.setAae135(String.valueOf(((Object[])list.get(i))[6]));
/*  83 */         dto.setAjc151(Long.valueOf(String.valueOf(((Object[])list.get(i))[7])));
/*  84 */         dto.setEjc018(Double.valueOf(String.valueOf(((Object[])list.get(i))[8])));
/*  85 */         dto.setEjc019(Double.valueOf(String.valueOf(((Object[])list.get(i))[9])));
/*  86 */         dto.setEjc016("01");
/*  87 */         list_DTO.add(dto);
/*     */       }
/*     */     
/*  90 */     } else if (zzz999.equals("3")) {
/*     */       
/*  92 */       String sql = "select distinct x.eac001,x.aac003,x.aac001,a.ejc004,a.ejc001,x.aac004,x.aae135,a.ajc151,a.ejc018*100 ejc018,a.ejc019,b.ejc016  from Jcb5 a,Ac01 x,Jcb6 b where a.aae002=" + 
/*     */         
/*  94 */         aae002 + " and a.aac001=x.aac001" + 
/*  95 */         " and a.aac001=b.aac001 and a.aae002=b.aae002";
/*  96 */       if (eab009 != null && !eab009.trim().equals("")) {
/*  97 */         sql = String.valueOf(sql) + " and a.eab036='" + eab009 + "'";
/*     */       }
/*  99 */       if (eab030 != null && !eab030.trim().equals("")) {
/* 100 */         sql = String.valueOf(sql) + " and a.eab037='" + eab030 + "'";
/*     */       }
/* 102 */       sql = String.valueOf(sql) + " order by a.ejc004,a.ejc001";
/*     */       
/* 104 */       SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 105 */       List<?> list = sQLQuery.list();
/* 106 */       for (int i = 0; i < list.size(); i++) {
/* 107 */         UnemploymentPriceSubsidyDTO dto = new UnemploymentPriceSubsidyDTO();
/* 108 */         dto.setEac001(String.valueOf(((Object[])list.get(i))[0]));
/* 109 */         dto.setAac003(String.valueOf(((Object[])list.get(i))[1]));
/* 110 */         dto.setAac001(Long.valueOf(String.valueOf(((Object[])list.get(i))[2])));
/* 111 */         dto.setEjc004(String.valueOf(((Object[])list.get(i))[3]));
/* 112 */         dto.setEjc001(String.valueOf(((Object[])list.get(i))[4]));
/* 113 */         dto.setAac004(String.valueOf(((Object[])list.get(i))[5]));
/* 114 */         dto.setAae135(String.valueOf(((Object[])list.get(i))[6]));
/* 115 */         dto.setAjc151(Long.valueOf(String.valueOf(((Object[])list.get(i))[7])));
/* 116 */         dto.setEjc018(Double.valueOf(String.valueOf(((Object[])list.get(i))[8])));
/* 117 */         dto.setEjc019(Double.valueOf(String.valueOf(((Object[])list.get(i))[9])));
/* 118 */         dto.setEjc016(String.valueOf(((Object[])list.get(i))[10]));
/* 119 */         list_DTO.add(dto);
/*     */       } 
/*     */     } 
/* 122 */     return list_DTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void dochanges(Long aae002, String eab036) throws AppException {
/* 130 */     String sql = "select a.aac001 from Ac82 a,Ac83 b where a.aae002=" + aae002 + " and a.eaz047=b.eaz047 and b.aaa036='500006' and a.eae003='50' and a.aac001 in (select b.aac001 from Jcb5 b where b.aae002=" + 
/* 131 */       aae002 + " and b.eab036='" + eab036 + "')";
/*     */     
/* 133 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 134 */     List<?> list = sQLQuery.list();
/*     */     
/* 136 */     if (list.size() > 0) {
/* 137 */       throw new AppException("璇ラ晣/琛楅亾宸茬粡璁板笎锛屼笉鑳界敓鎴愬簲鍙戝悕鍐岋紒");
/*     */     }
/* 139 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */ 
/*     */ 
/*     */     
/* 143 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 145 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_UnemploymentJcb5(?,?,?) }");
/* 146 */       proc.setLong(1, aae002.longValue());
/* 147 */       proc.setString(2, eab036);
/* 148 */       proc.setString(3, aae011);
/* 149 */       proc.execute();
/* 150 */     } catch (Exception e) {
/* 151 */       e.printStackTrace();
/* 152 */       throw new AppException("搴斿彂鍚嶅唽鐢熸垚澶辫触锛?);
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
/* 164 */     String sql = "select a.aac001 from Ac82 a,Ac83 b where a.aae002=" + aae002 + " and a.eaz047=b.eaz047 and b.aaa036='500006' and a.eae003='50' and a.aac001 in (select b.aac001 from Jcb5 b where b.aae002=" + 
/* 165 */       aae002 + " and b.eab036='" + eab036 + "')";
/*     */     
/* 167 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 168 */     List<?> list = sQLQuery.list();
/*     */     
/* 170 */     if (list.size() > 0) {
/* 171 */       throw new AppException("璇ラ晣/琛楅亾宸茬粡璁板笎锛?);
/*     */     }
/*     */     
/* 174 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 177 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_PayUnemployPrice(?,?) }");
/* 178 */       proc.setLong(1, aae002.longValue());
/* 179 */       proc.setString(2, eab036);
/* 180 */       proc.execute();
/* 181 */     } catch (Exception e) {
/* 182 */       e.printStackTrace();
/* 183 */       throw new AppException("璁板笎澶辫触锛?);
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
/* 194 */     String sql = "select a.aac001 from Ac82 a,Ac83 b where a.aae002=" + aae002 + " and a.eaz047=b.eaz047 and b.aaa036='500006' and a.eae003='50' and a.aac001 in (select b.aac001 from Jcb5 b where b.aae002=" + 
/* 195 */       aae002 + " and b.eab036='" + eab036 + "')";
/*     */     
/* 197 */     SQLQuery sQLQuery = HBUtil.getHBSession().createSQLQuery(sql);
/* 198 */     List<?> list = sQLQuery.list();
/*     */     
/* 200 */     if (list.size() == 0) {
/* 201 */       throw new AppException("璇ラ晣/琛楅亾杩樻湭璁板笎,涓嶇敤鍥為€€锛?);
/*     */     }
/*     */     
/* 204 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     
/*     */     try {
/* 207 */       CallableStatement proc = conn.prepareCall("{ call SBP_BENEFITPAYBALA.P_PayUnemployPrice_Rollback(?,?) }");
/* 208 */       proc.setLong(1, aae002.longValue());
/* 209 */       proc.setString(2, eab036);
/* 210 */       proc.execute();
/* 211 */     } catch (Exception e) {
/* 212 */       e.printStackTrace();
/* 213 */       throw new AppException("璁板笎鍥為€€澶辫触锛?);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\busines\\unemployment\bs\UnemploymentPriceSubsidyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

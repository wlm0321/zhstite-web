/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.entity.Kc25Dz;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.bs.TransactionCheckDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalinterfacemgmt.entity.Kl01;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TransactionCheckBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void loadKl01(Kl01 kl01) {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     sess.save(kl01);
/*     */   }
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
/*     */   public TransactionCheckDTO query(TransactionCheckDTO tcdto) throws SQLException, AppException {
/*  48 */     Long aaz107 = tcdto.getAaz107();
/*  49 */     Long ake010bg = Long.valueOf(Long.parseLong(tcdto.getAke010bg().replace("-", "")));
/*  50 */     Long ake010ed = Long.valueOf(Long.parseLong(tcdto.getAke010ed().replace("-", "")));
/*  51 */     String aka078 = null;
/*  52 */     if (tcdto.getAka078().equals("1")) {
/*  53 */       aka078 = "1";
/*  54 */     } else if (tcdto.getAka078().equals("2")) {
/*  55 */       aka078 = "2";
/*     */     } else {
/*  57 */       aka078 = "1,2";
/*     */     } 
/*  59 */     String eka024 = tcdto.getEka024();
/*  60 */     String eae020 = null;
/*  61 */     if (eka024.equals("1")) {
/*  62 */       eae020 = "20";
/*  63 */     } else if (eka024.equals("2")) {
/*  64 */       eae020 = "25,26";
/*     */     } 
/*  66 */     Connection conn = HBUtil.getHBSession().connection();
/*  67 */     CallableStatement proc = conn.prepareCall("{ call Sim_Medicare.p_TransactionCheck(?,?,?,?,?,?,?,?) }");
/*  68 */     proc.setString(1, tcdto.getEke044());
/*  69 */     proc.setString(2, aka078);
/*  70 */     proc.setString(3, eka024);
/*  71 */     proc.setLong(4, aaz107.longValue());
/*  72 */     proc.setLong(5, ake010bg.longValue());
/*  73 */     proc.setLong(6, ake010ed.longValue());
/*  74 */     proc.registerOutParameter(7, 4);
/*  75 */     proc.registerOutParameter(8, 12);
/*  76 */     proc.execute();
/*  77 */     if (proc.getInt(7) == -1) {
/*  78 */       throw new AppException(proc.getString(8));
/*     */     }
/*  80 */     if (proc != null) {
/*  81 */       proc.close();
/*     */     }
/*     */     
/*  84 */     StringBuffer sql_yykf = new StringBuffer();
/*  85 */     sql_yykf.append("select sum(a.ake034) from Kl01 a  where (a.aka080 <> '2' or a.aka080 is null)");
/*  86 */     sql_yykf.append(" and a.aaz107 = " + aaz107);
/*  87 */     sql_yykf.append(" and to_char(a.aae036,'yyyymmdd') >= " + ake010bg);
/*  88 */     sql_yykf.append(" and to_char(a.aae036,'yyyymmdd') <= " + ake010ed);
/*  89 */     sql_yykf.append(" and a.aka078 like '" + aka078 + "'");
/*  90 */     sql_yykf.append(" and a.eae020 in (" + eae020 + ")");
/*  91 */     HBSession sess_yykf = HBUtil.getHBSession();
/*  92 */     Query query_yykf = sess_yykf.createQuery(sql_yykf.toString());
/*  93 */     tcdto.setYykf(query_yykf.list().get(0));
/*     */     
/*  95 */     StringBuffer sql_ybkf = new StringBuffer();
/*  96 */     sql_ybkf.append("select sum(a.ake034) from Kc24 a where a.aka030 = '2' and a.aaz107 = " + aaz107);
/*  97 */     sql_ybkf.append(" and a.ake010 >= " + ake010bg);
/*  98 */     sql_ybkf.append(" and a.ake010 <= " + ake010ed);
/*  99 */     sql_ybkf.append(" and a.aka078 like '" + aka078 + "'");
/* 100 */     sql_ybkf.append(" and a.eae020 in (" + eae020 + ")");
/* 101 */     if (tcdto.getEke044().equals("0")) {
/* 102 */       sql_ybkf.append(" and a.eke044 ='0'");
/*     */     }
/* 104 */     HBSession sess_ybkf = HBUtil.getHBSession();
/* 105 */     Query query_ybkf = sess_ybkf.createQuery(sql_ybkf.toString());
/* 106 */     tcdto.setYbkf(query_ybkf.list().get(0));
/*     */ 
/*     */     
/* 109 */     StringBuffer sql_zxd = new StringBuffer();
/* 110 */     sql_zxd.append("from Kl01 a where a.aka080 = '2' and a.aaz107 = " + aaz107);
/* 111 */     sql_zxd.append(" and to_char(a.aae036,'yyyymmdd') >= " + ake010bg);
/* 112 */     sql_zxd.append(" and to_char(a.aae036,'yyyymmdd') <= " + ake010ed);
/* 113 */     sql_zxd.append(" and a.aka078 like '" + aka078 + "'");
/* 114 */     sql_zxd.append(" and a.eae020 in (" + eae020 + ")");
/* 115 */     HBSession sess_zxd = HBUtil.getHBSession();
/* 116 */     Query query_zxd = sess_zxd.createQuery(sql_zxd.toString());
/* 117 */     tcdto.setList_zxd(query_zxd.list());
/*     */     
/* 119 */     StringBuffer sql_yyd = new StringBuffer();
/* 120 */     sql_yyd.append("from Kl01 a where a.aka080 = '3' and a.aaz107 = " + aaz107);
/* 121 */     sql_yyd.append(" and to_char(a.aae036,'yyyymmdd') >= " + ake010bg);
/* 122 */     sql_yyd.append(" and to_char(a.aae036,'yyyymmdd') <= " + ake010ed);
/* 123 */     sql_yyd.append(" and a.aka078 like '" + aka078 + "'");
/* 124 */     sql_yyd.append(" and a.eae020 in (" + eae020 + ")");
/* 125 */     HBSession sess_yyd = HBUtil.getHBSession();
/* 126 */     Query query_yyd = sess_yyd.createQuery(sql_yyd.toString());
/* 127 */     tcdto.setList_yyd(query_yyd.list());
/*     */     
/* 129 */     StringBuffer sql_btq = new StringBuffer();
/* 130 */     sql_btq.append("from Kl01 a where a.aka080 = '4' and a.aaz107 = " + aaz107);
/* 131 */     sql_btq.append(" and to_char(a.aae036,'yyyymmdd') >= " + ake010bg);
/* 132 */     sql_btq.append(" and to_char(a.aae036,'yyyymmdd') <= " + ake010ed);
/* 133 */     sql_btq.append(" and a.aka078 like '" + aka078 + "'");
/* 134 */     sql_btq.append(" and a.eae020 in (" + eae020 + ")");
/* 135 */     HBSession sess_btq = HBUtil.getHBSession();
/* 136 */     Query query_btq = sess_btq.createQuery(sql_btq.toString());
/* 137 */     tcdto.setList_btq(query_btq.list());
/* 138 */     return tcdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void emptyKl01() throws SQLException, AppException {
/* 146 */     Connection conn = HBUtil.getHBSession().connection();
/* 147 */     CallableStatement proc = conn.prepareCall("{ call Sim_Medicare.p_EmptyKl01(?,?) }");
/* 148 */     proc.registerOutParameter(1, 4);
/* 149 */     proc.registerOutParameter(2, 12);
/* 150 */     proc.execute();
/* 151 */     if (proc.getInt(1) == -1) {
/* 152 */       throw new AppException(proc.getString(2));
/*     */     }
/* 154 */     if (proc != null) {
/* 155 */       proc.close();
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void transactionInvalid(Long aaz308) throws SQLException, AppException {
/* 166 */     HBSession sess = HBUtil.getHBSession();
/* 167 */     Query query = sess.createQuery("from Kc25Dz a where a.aaz308 = " + aaz308);
/* 168 */     Kc25Dz kc25dz = query.list().get(0);
/* 169 */     kc25dz.setEke048("1");
/* 170 */     kc25dz.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 171 */     kc25dz.setAae036(HBUtil.getSysdate());
/* 172 */     sess.update(kc25dz);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalinterfacemgmt\bs\TransactionCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

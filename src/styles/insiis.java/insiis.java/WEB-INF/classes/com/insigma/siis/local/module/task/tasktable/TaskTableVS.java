/*     */ package WEB.com.insigma.siis.local.module.task.tasktable;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedInfoDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedInfotBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.task.tasktable.TaskTableBS;
/*     */ import com.insigma.siis.local.business.task.tasktable.SuccDTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.TaskTableDTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.DriverManager;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.ResultSet;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import oracle.sql.CLOB;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class TaskTableVS
/*     */   extends VSSupport
/*     */ {
/*     */   public SuccDTO downjy(Long aaz308, String jy) throws AppException {
/*  32 */     oracle_jdbc jdbc = new oracle_jdbc();
/*  33 */     jdbc.getConnection();
/*  34 */     CallableStatement proc = null;
/*  35 */     SuccDTO sudto = new SuccDTO();
/*     */     try {
/*  37 */       if (jy.equals("7102")) {
/*  38 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7102(?,?,?)}");
/*  39 */       } else if (jy.equals("7104")) {
/*  40 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7104(?,?,?)}");
/*  41 */       } else if (jy.equals("7106")) {
/*  42 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7106(?,?,?)}");
/*  43 */       } else if (jy.equals("7200")) {
/*  44 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7200(?,?,?)}");
/*  45 */       } else if (jy.equals("7201")) {
/*  46 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7201(?,?,?)}");
/*     */       } 
/*     */       
/*  49 */       proc.setLong(1, aaz308.longValue());
/*  50 */       proc.registerOutParameter(2, 4);
/*  51 */       proc.registerOutParameter(3, 12);
/*  52 */       proc.execute();
/*     */       
/*  54 */       int ret = proc.getInt(2);
/*  55 */       String msg = proc.getString(3);
/*     */       
/*  57 */       if ((jy.equals("7200") || jy.equals("7201")) && ret == 0) {
/*  58 */         proc = jdbc.getConn().prepareCall("{call pkg_trans.pro_7202(?,?,?)}");
/*     */         
/*  60 */         proc.setLong(1, aaz308.longValue());
/*  61 */         proc.registerOutParameter(2, 4);
/*  62 */         proc.registerOutParameter(3, 12);
/*  63 */         proc.execute();
/*     */         
/*  65 */         ret = proc.getInt(2);
/*  66 */         msg = proc.getString(3);
/*     */       } 
/*     */       
/*  69 */       sudto.setRet(ret);
/*  70 */       sudto.setMsg(msg);
/*     */       
/*  72 */       if (jdbc.getConn() != null) {
/*  73 */         jdbc.getConn().close();
/*     */       }
/*  75 */       if (proc != null) {
/*  76 */         proc.close();
/*  77 */         proc = null;
/*     */       } 
/*     */       
/*  80 */       return sudto;
/*  81 */     } catch (Exception e) {
/*  82 */       e.printStackTrace();
/*     */     } finally {
/*     */       
/*     */       try {
/*  86 */         if (jdbc.getConn() != null) {
/*  87 */           jdbc.getConn().close();
/*     */         }
/*  89 */         if (proc != null) {
/*  90 */           proc.close();
/*  91 */           proc = null;
/*     */         }
/*     */       
/*  94 */       } catch (Exception e) {
/*  95 */         System.out.println(e);
/*     */       } 
/*     */     } 
/*  98 */     return sudto;
/*     */   }
/*     */   
/*     */   public SuccDTO Ybdzjspz_Pro_4004(Long aac001) throws AppException {
/* 102 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 103 */     jdbc.getConnection();
/* 104 */     CallableStatement proc = null;
/* 105 */     SuccDTO sudto = new SuccDTO();
/*     */     try {
/* 107 */       proc = jdbc.getConn().prepareCall("{call Pkg_Ybdzjspz.Pro_4004(?,?,?,?,?)}");
/* 108 */       proc.setLong(1, aac001.longValue());
/* 109 */       proc.setString(2, "");
/* 110 */       proc.setString(3, "");
/* 111 */       proc.registerOutParameter(4, 4);
/* 112 */       proc.registerOutParameter(5, 12);
/* 113 */       proc.execute();
/*     */       
/* 115 */       int ret = proc.getInt(4);
/* 116 */       String msg = proc.getString(5);
/* 117 */       sudto.setRet(ret);
/* 118 */       sudto.setMsg(msg);
/*     */       
/* 120 */       if (jdbc.getConn() != null) {
/* 121 */         jdbc.getConn().close();
/*     */       }
/* 123 */       if (proc != null) {
/* 124 */         proc.close();
/* 125 */         proc = null;
/*     */       } 
/*     */       
/* 128 */       return sudto;
/* 129 */     } catch (Exception e) {
/* 130 */       e.printStackTrace();
/*     */     } finally {
/*     */       
/*     */       try {
/* 134 */         if (jdbc.getConn() != null) {
/* 135 */           jdbc.getConn().close();
/*     */         }
/* 137 */         if (proc != null) {
/* 138 */           proc.close();
/* 139 */           proc = null;
/*     */         }
/*     */       
/* 142 */       } catch (Exception e) {
/* 143 */         System.out.println(e);
/*     */       } 
/*     */     } 
/* 146 */     return sudto;
/*     */   }
/*     */ 
/*     */   
/*     */   public TaskTableDTO getaac001(Long aaz308, String jy, String aga001) throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/* 152 */     String sql = "";
/* 153 */     StringBuffer sql1 = new StringBuffer();
/* 154 */     if (jy.equals("7102")) {
/* 155 */       sql = "select b.aac001,a.aga001,a.aaz308 from ZY_7102 a,Ac01 b where a.aac002=b.aae135 and a.aac003=b.aac003 and a.aaz308=:aaz308 ";
/* 156 */     } else if (jy.equals("7104")) {
/* 157 */       sql = "select b.aac001,a.aga001,a.aaz308 from ZY_7104 a,Ac01 b where a.aac002=b.aae135 and a.aac003=b.aac003 and a.aaz308=:aaz308 ";
/* 158 */     } else if (jy.equals("7106")) {
/* 159 */       sql = "select b.aac001,'" + aga001 + "' aga001,a.aaz308 from ZY_7106 a,Ac01 b where a.aac002=b.aae135 and a.aac003=b.aac003 and a.aaz308=:aaz308 ";
/* 160 */     } else if (jy.equals("7200")) {
/* 161 */       sql = "select b.aac001,'" + aga001 + "' aga001,a.aaz308,to_char(To_date(Nvl(a.Aae031, a.Aae030), 'yyyy-mm-dd hh24:mi:ss'),'yyyymmdd') aae031,a.akc190 from ZF_D04 a,Ac01 b " + 
/* 162 */         " where a.aac002=b.aae135 and a.aac003=b.aac003 and a.aaz308=:aaz308 " + 
/* 163 */         " and not exists(select 1 from kci2 c,kci5 d where c.aaz217=d.aaz217 and c.akc190=a.akc190 and c.aac001= b.aac001) " + 
/* 164 */         " and not exists(select 1 from kc29 c,kc25 d where c.aaz217=d.aaz217 and c.akc190=a.akc190 and c.aac001= b.aac001) " + 
/* 165 */         " and rownum=1 ";
/*     */     } 
/* 167 */     SQLQuery query = sess.createSQLQuery(sql);
/* 168 */     query.setLong("aaz308", aaz308.longValue());
/*     */ 
/*     */     
/* 171 */     TaskTableDTO tskdto = new TaskTableDTO();
/* 172 */     Iterator<Object[]> ite = query.list().iterator();
/* 173 */     while (ite.hasNext()) {
/* 174 */       Object[] obj = ite.next();
/* 175 */       tskdto.setAac001(obj[0].toString());
/* 176 */       if (jy.equals("7106") || jy.equals("7200")) {
/* 177 */         tskdto.setAga001(aga001);
/*     */       } else {
/* 179 */         tskdto.setAga001(obj[1].toString());
/*     */       } 
/* 181 */       tskdto.setAaz308(Long.valueOf(Long.parseLong(obj[2].toString())));
/* 182 */       if (jy.equals("7200")) {
/* 183 */         MedInfoDTO dto = MedInfotBS.getLatestQualification(Long.valueOf(Long.parseLong(obj[0].toString())), "0", obj[3].toString());
/* 184 */         tskdto.setAae140(dto.getAae140());
/* 185 */         tskdto.setAkc190(obj[4].toString());
/*     */       } 
/*     */     } 
/* 188 */     if (jy.equals("7200") && 
/* 189 */       tskdto.getAac001() == null) {
/* 190 */       sql1.append("select a.aac001 from ac01 a,zf_7200 z where a.aae135=z.aac002 and a.aac003=z.aac003 and rownum = 1 and  z.aga001='" + aga001 + "'");
/*     */       
/* 192 */       SQLQuery sQLQuery = sess.createSQLQuery(sql1.toString());
/* 193 */       List<Object[]> ww = sQLQuery.list();
/* 194 */       for (int i = 0; i < ww.size(); i++) {
/* 195 */         Object ha = ww.get(i);
/* 196 */         tskdto.setAac001(ha.toString());
/*     */       } 
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 204 */     return tskdto;
/*     */   }
/*     */   
/* 207 */   public static List<String> cloblist = new ArrayList<String>();
/*     */ 
/*     */   
/*     */   public List<String> query1(String obj) {
/* 211 */     List<String> list = new ArrayList<String>();
/* 212 */     Connection con = null;
/* 213 */     PreparedStatement pre = null;
/* 214 */     ResultSet result = null;
/*     */     try {
/* 216 */       Class.forName("oracle.jdbc.driver.OracleDriver");
/* 217 */       System.out.println("寮€濮嬪皾璇曡繛鎺ユ暟鎹簱锛?);
/* 218 */       String url = "jdbc:oracle:thin:@10.82.10.11:1521:jxsbdb1";
/* 219 */       String user = "jxsi";
/* 220 */       String password = "jxsitemp";
/* 221 */       con = DriverManager.getConnection(url, user, password);
/*     */       
/* 223 */       String sql = "Select b.Content  From Ba_File a, Ba_Content b,task_jx c Where a.Content = b.Contentid  And a.projid = c.projid  And a.Filetype In ('JPG', 'PNG', 'GIF', 'JPEG', 'BMP') And c.aaz308  = '" + obj + "'";
/* 224 */       pre = con.prepareStatement(sql);
/* 225 */       System.out.println(sql);
/* 226 */       result = pre.executeQuery();
/* 227 */       while (result.next()) {
/* 228 */         String clobStr = "";
/* 229 */         CLOB clob = (CLOB)result.getClob("CONTENT");
/* 230 */         if (clob != null) {
/* 231 */           clobStr = clob.getSubString(1L, (int)clob.length());
/*     */         }
/* 233 */         list.add(clobStr);
/*     */       } 
/* 235 */       result.close();
/* 236 */       System.out.println(cloblist.size());
/* 237 */     } catch (Exception e) {
/* 238 */       e.printStackTrace();
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/* 244 */         if (result != null)
/* 245 */           result.close(); 
/* 246 */         if (pre != null)
/* 247 */           pre.close(); 
/* 248 */         if (con != null)
/* 249 */           con.close(); 
/* 250 */         System.out.println("鏁版嵁搴撹繛鎺ュ凡鍏抽棴锛?);
/* 251 */       } catch (Exception e) {
/* 252 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/* 255 */     return list;
/*     */   }
/*     */   public List<String> getCloblist() {
/* 258 */     return cloblist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void SendBack(Long aaz308, String aab301) throws AppException {
/* 266 */     (new TaskTableBS()).SendBack(aaz308, aab301);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\task\tasktable\TaskTableVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.module.xianshangylzy.updatezyyl;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.task.taskdto.ZYD01DTO;
/*     */ import com.insigma.siis.local.business.task.tasktable.TaskTableBS;
/*     */ import com.insigma.siis.local.business.task.tasktable.moneyToChineseDemo;
/*     */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*     */ import com.insigma.siis.local.module.xianshangylzy.updatezyyl.UpdatezyylForm;
/*     */ import com.insigma.siis.local.module.xianshangylzy.updatezyyl.YLCHPZqkbDTO;
/*     */ import com.insigma.siis.local.module.xianshangylzy.updatezyyl.YlchpzDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class UpdatezyylVS
/*     */   extends VSSupport
/*     */ {
/*     */   public List<Object> getaaz308(String aga001, String aaz002) throws AppException {
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  45 */     String sql = "SELECT aaz308 from upload_table a,ae02 b WHERE a.aaz002=b.aaz002 and jyh='7105' and clzt='0' and aga001='" + aga001 + "'";
/*  46 */     if (!"".equals(aaz002) && aaz002 != null && !"null".equals(aaz002)) {
/*  47 */       sql = String.valueOf(sql) + " and a.aaz002='" + aaz002 + "'";
/*     */     }
/*  49 */     List<Object> quert = sess.createSQLQuery(sql).list();
/*  50 */     if (quert.size() > 1) {
/*  51 */       throw new AppException("璇ユ祦姘村彿鏈夊娆¤浆鍑烘搷浣滐紒");
/*     */     }
/*     */     
/*  54 */     return quert;
/*     */   }
/*     */   
/*     */   public List<YLCHPZqkbDTO> getYLCHPZqkb(String aaz308) throws AppException {
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  60 */     aaz308 = aaz308.replaceAll("[\\[\\]]", "");
/*  61 */     String sql = "select * from YLCHPZQKB where aaz308=" + aaz308;
/*     */     
/*  63 */     CommonQueryBS query = new CommonQueryBS();
/*  64 */     query.setConnection(sess.connection());
/*  65 */     query.setQuerySQL(sql.toString());
/*  66 */     Vector<?> vector = query.query();
/*  67 */     Iterator<?> iterator = vector.iterator();
/*  68 */     List<YLCHPZqkbDTO> list = new ArrayList<YLCHPZqkbDTO>();
/*  69 */     while (iterator.hasNext()) {
/*  70 */       HashMap tmp = (HashMap)iterator.next();
/*  71 */       YLCHPZqkbDTO dto = new YLCHPZqkbDTO();
/*  72 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  73 */       list.add(dto);
/*     */     } 
/*     */ 
/*     */     
/*  77 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public YlchpzDTO gethy(String aaz308) throws AppException {
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     aaz308 = aaz308.replaceAll("[\\[\\]]", "");
/*  84 */     String sql = "SELECT * FROM YLCHPZ WHERE aaz308=" + aaz308;
/*     */     
/*  86 */     CommonQueryBS query = new CommonQueryBS();
/*  87 */     query.setConnection(sess.connection());
/*  88 */     query.setQuerySQL(sql.toString());
/*  89 */     Vector<?> vector = query.query();
/*  90 */     Iterator<?> iterator = vector.iterator();
/*  91 */     List<YlchpzDTO> list = new ArrayList<YlchpzDTO>();
/*  92 */     while (iterator.hasNext()) {
/*  93 */       HashMap tmp = (HashMap)iterator.next();
/*  94 */       YlchpzDTO dto = new YlchpzDTO();
/*  95 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  96 */       list.add(dto);
/*     */     } 
/*  98 */     if (list.size() > 0) {
/*  99 */       return list.get(0);
/*     */     }
/* 101 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(UpdatezyylForm from) throws AppException {
/* 106 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 107 */     PreparedStatement pre = null;
/* 108 */     String sql_YLCHPZ = "update YLCHPZ set chqssj=?,chjssj=?,sjjfys=?,gzye=?,jgmc=?,dz=?,xzqhdm=?,yzbm=?,lxr=?,lxdh=?,gzyedx=? WHERE aaz308=?";
/* 109 */     String sql_deleteqbk = "DELETE YLCHPZQKB where aaz308=?";
/* 110 */     String sql_deleted01 = "DELETE zy_d01 where aaz308=?";
/* 111 */     String sql_insertqbk = "INSERT into YLCHPZQKB values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
/*     */     try {
/* 113 */       jdbc.getConnection();
/* 114 */       pre = jdbc.getConn().prepareStatement(sql_YLCHPZ);
/* 115 */       String chqssj = String.valueOf(from.getChqssj().substring(0, 4)) + "骞? + from.getChqssj().substring(4, 6) + "鏈?;
/* 116 */       String chjssj = String.valueOf(from.getChjssj().substring(0, 4)) + "骞? + from.getChjssj().substring(4, 6) + "鏈?;
/* 117 */       pre.setString(1, chqssj);
/* 118 */       pre.setString(2, chjssj);
/* 119 */       pre.setString(3, from.getSjjfys());
/* 120 */       pre.setString(4, from.getGzye());
/* 121 */       pre.setString(5, from.getJgmc());
/* 122 */       pre.setString(6, from.getDz());
/* 123 */       pre.setString(7, from.getXzqhdm());
/* 124 */       pre.setString(8, from.getYzbm());
/* 125 */       pre.setString(9, from.getLxr());
/* 126 */       pre.setString(10, from.getLxdh());
/* 127 */       moneyToChineseDemo mbs = new moneyToChineseDemo();
/* 128 */       BigDecimal monney = new BigDecimal(from.getGzye());
/* 129 */       pre.setString(11, moneyToChineseDemo.moneyToChinese(monney));
/* 130 */       pre.setInt(12, from.getAaz308());
/* 131 */       pre.executeUpdate();
/*     */ 
/*     */       
/* 134 */       pre = jdbc.getConn().prepareStatement(sql_deleteqbk);
/* 135 */       pre.setInt(1, from.getAaz308());
/* 136 */       pre.executeUpdate();
/*     */ 
/*     */       
/* 139 */       pre = jdbc.getConn().prepareStatement(sql_deleted01);
/* 140 */       pre.setInt(1, from.getAaz308());
/* 141 */       pre.executeUpdate();
/* 142 */       TaskTableBS tbs = new TaskTableBS();
/* 143 */       JSONArray jList = JSONArray.fromObject(from.getSaveData());
/* 144 */       int xh = 1;
/* 145 */       for (int i = 0; i < jList.size(); i++) {
/* 146 */         JSONObject jObj = jList.getJSONObject(i);
/* 147 */         String chqssj1 = String.valueOf(jObj.getString("time").substring(1, 5)) + jObj.getString("time").substring(6, 8);
/* 148 */         String chjssj1 = String.valueOf(jObj.getString("time").substring(10, 14)) + jObj.getString("time").substring(15, 17);
/* 149 */         pre = jdbc.getConn().prepareStatement(sql_insertqbk);
/* 150 */         pre.setInt(1, from.getAaz308());
/* 151 */         pre.setString(2, String.valueOf(xh));
/* 152 */         pre.setString(3, jObj.getString("time"));
/* 153 */         pre.setString(4, "鑱屽伐鍖讳繚");
/* 154 */         pre.setString(5, jObj.getString("ys"));
/* 155 */         pre.setString(6, from.getYlbzh());
/* 156 */         pre.setString(7, jObj.getString("wzgzye"));
/* 157 */         pre.setString(8, "330499");
/* 158 */         pre.setString(9, "鍢夊叴甯傚尰鐤椾繚闄╂湇鍔′腑蹇?);
/* 159 */         pre.setString(10, jObj.getString("yzgzye"));
/* 160 */         BigDecimal monney2 = new BigDecimal(jObj.getString("yzgzye"));
/* 161 */         pre.setString(11, moneyToChineseDemo.moneyToChinese(monney2));
/* 162 */         pre.setString(12, chqssj1);
/* 163 */         pre.setString(13, chjssj1);
/* 164 */         pre.executeUpdate();
/* 165 */         ZYD01DTO dto = new ZYD01DTO();
/* 166 */         dto.setAaz308(Long.valueOf(from.getAaz308()));
/* 167 */         dto.setAab301("鍢夊叴甯傚尰鐤椾繚闄╂湇鍔′腑蹇?);
/* 168 */         dto.setAae140("310");
/* 169 */         dto.setBac213(jObj.getString("ys"));
/* 170 */         dto.setAae030(chqssj1);
/* 171 */         dto.setAae031(chjssj1);
/* 172 */         tbs.SaveZy_D01(dto);
/* 173 */         xh++;
/*     */       
/*     */       }
/*     */     
/*     */     }
/* 178 */     catch (SQLException e) {
/*     */       
/* 180 */       e.printStackTrace();
/*     */       
/* 182 */       throw new AppException("淇濆瓨YLCHPZ鎶ラ敊!");
/*     */     } finally {
/*     */       try {
/* 185 */         if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 186 */         if (pre != null) pre.close(); 
/* 187 */       } catch (SQLException e) {
/*     */         
/* 189 */         e.printStackTrace();
/* 190 */         throw new AppException("淇濆瓨YLCHPZ鎶ラ敊!");
/*     */       } 
/*     */     } 
/* 193 */     PrintManager.addBillPrint("JX0101002A", "", "aaz308 " + from.getAaz308(), true, 1);
/* 194 */     PrintManager.addBillPrint("JX1107220B", "", "aaz308 " + from.getAaz308(), true, 2);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save3(String savedate, int aaz308) throws AppException {
/* 202 */     JSONArray jList = JSONArray.fromObject(savedate);
/* 203 */     CallableStatement proc = null;
/* 204 */     for (int i = 0; i < jList.size(); i++) {
/* 205 */       JSONObject jObj = jList.getJSONObject(i);
/* 206 */       oracle_jdbc jdbc = new oracle_jdbc();
/* 207 */       PreparedStatement pre = null;
/* 208 */       String sql_D02 = "update YLCHPZqkb set time=?,ys=?,wzgzye=?,yzgzye=?,yzgzyedx=? where aaz308=? and xh=?";
/*     */       try {
/* 210 */         jdbc.getConnection();
/* 211 */         pre = jdbc.getConn().prepareStatement(sql_D02);
/* 212 */         pre.setString(1, jObj.getString("time"));
/* 213 */         pre.setString(2, jObj.getString("ys"));
/* 214 */         pre.setString(3, jObj.getString("wzgzye"));
/* 215 */         pre.setString(4, jObj.getString("yzgzye"));
/* 216 */         moneyToChineseDemo mbs = new moneyToChineseDemo();
/* 217 */         BigDecimal monney = new BigDecimal(jObj.getString("yzgzye"));
/* 218 */         pre.setString(5, moneyToChineseDemo.moneyToChinese(monney));
/* 219 */         pre.setInt(6, aaz308);
/* 220 */         pre.setString(7, jObj.getString("xh"));
/*     */ 
/*     */         
/* 223 */         pre.executeUpdate();
/* 224 */         pre.close();
/* 225 */       } catch (SQLException e) {
/*     */         
/* 227 */         e.printStackTrace();
/* 228 */         throw new AppException("淇濆瓨YLCHPZ鎶ラ敊!");
/*     */       } finally {
/*     */         try {
/* 231 */           if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 232 */           if (pre != null) pre.close(); 
/* 233 */         } catch (SQLException e) {
/*     */           
/* 235 */           e.printStackTrace();
/* 236 */           throw new AppException("淇濆瓨YLCHPZ鎶ラ敊!");
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\xianshangylz\\updatezyyl\UpdatezyylVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

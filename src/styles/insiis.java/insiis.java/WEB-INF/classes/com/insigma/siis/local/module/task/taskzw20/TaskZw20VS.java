/*     */ package WEB.com.insigma.siis.local.module.task.taskzw20;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.module.task.taskzw20.TaskZw20DTO;
/*     */ import com.insigma.siis.local.module.task.taskzw20.oracle_jdbc;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class TaskZw20VS
/*     */   extends VSSupport
/*     */ {
/*     */   public TaskZw20DTO getaac001(Long aaz308, String jy, String aga001) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     String sql = "";
/*  40 */     StringBuffer sql1 = new StringBuffer();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  50 */     sql = "select c.aac001,a.projid,a.aaz308 From Zw_8043 a,Jy_Zw20 b,ac01 c  Where a.Projid = b.Projid and b.aac003 =c.aac003 and b.aac002 = c.aae135 and a.bjzt='0' and a.projid=:projid ";
/*     */     
/*  52 */     SQLQuery query = sess.createSQLQuery(sql);
/*  53 */     query.setString("projid", aga001);
/*     */     
/*  55 */     TaskZw20DTO tskdto = new TaskZw20DTO();
/*  56 */     Iterator<Object[]> ite = query.list().iterator();
/*  57 */     while (ite.hasNext()) {
/*  58 */       Object[] obj = ite.next();
/*  59 */       tskdto.setAac001(obj[0].toString());
/*  60 */       tskdto.setProjid(obj[1].toString());
/*  61 */       tskdto.setAaz308(Long.valueOf(Long.parseLong(obj[2].toString())));
/*     */     } 
/*     */     
/*  64 */     return tskdto;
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
/*     */   public List<HashMap> getprojid(String projid) throws AppException {
/*  76 */     String Mattercode = null;
/*  77 */     String sql1 = null;
/*  78 */     List list = new ArrayList();
/*  79 */     List<HashMap> hpLst = new ArrayList<HashMap>();
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     if (projid != null && !"".equals(projid)) {
/*  82 */       String sql = "select mattercode from zw_8043 where projid = '" + 
/*  83 */         projid + "'";
/*  84 */       CommonQueryBS query = new CommonQueryBS();
/*  85 */       query.setConnection(sess.connection());
/*  86 */       query.setQuerySQL(sql);
/*  87 */       Vector<?> vector = query.query();
/*  88 */       Iterator<?> vectoriterator = vector.iterator();
/*  89 */       if (vectoriterator.hasNext()) {
/*  90 */         HashMap map = (HashMap)vectoriterator.next();
/*  91 */         Mattercode = map.get("mattercode").toString();
/*     */       } 
/*     */       
/*  94 */       if ("纭-00253-001".equals(Mattercode)) {
/*     */         
/*  96 */         sql1 = "select Aaz308 ,Projid, Aab301, Aac002, Aac003, Aka120 ,Aka121, Akb020, Aae030, Aae031 ,Bke260 ,Bke261 from Zw_D07  where  1=1  ";
/*  97 */         if (projid != null && !"".equals(projid)) {
/*  98 */           sql1 = String.valueOf(sql1) + "and projid = '" + projid + "'";
/*     */         }
/* 100 */       } else if ("纭-00253-007".equals(Mattercode)) {
/*     */         
/* 102 */         sql1 = "Select a.Aaz308,a.Projid,a.Aab301,a.Aac002,a.Aac003,a.Aae030, a.Aae031,a.Akb020,a.Aka120,a.Aka121,a.Bke020,a.Bke021,b.aae044,b.akb022  From Zw_D14 a, Kb01 b Where a.Akb020 = b.Akb020  ";
/*     */ 
/*     */         
/* 105 */         if (projid != null && !"".equals(projid)) {
/* 106 */           sql1 = String.valueOf(sql1) + "and projid = '" + projid + "'";
/*     */         }
/* 108 */       } else if ("纭-00253-002".equals(Mattercode)) {
/*     */         
/* 110 */         sql1 = "Select a.Aaz308,a.Projid ,a.Aab301 ,a.Aac002, a.Aac003, a.Aae030 ,a.Aae031,  a.Aaa027 ,a.Aka120 ,a.Aka121 ,a.Bke255 ,a.Akb020,b.aae044  from  Zw_D08 a,kb01 b Where a.akb020 = b.akb020(+)";
/*     */ 
/*     */         
/* 113 */         if (projid != null && !"".equals(projid)) {
/* 114 */           sql1 = String.valueOf(sql1) + "and a.projid = '" + projid + "'";
/*     */         }
/* 116 */       } else if ("纭-00253-005".equals(Mattercode)) {
/*     */         
/* 118 */         sql1 = "Select Aaz308, Projid ,Aab301, Aac002 ,Aac003, Aae030 ,Aae031 ,Aaa027 ,Akc030 ,Aae004 ,Aae005, Aae006  From Zw_D12 a where 1=1 ";
/* 119 */         if (projid != null && !"".equals(projid)) {
/* 120 */           sql1 = String.valueOf(sql1) + "and a.projid = '" + projid + "'";
/*     */         }
/* 122 */       } else if ("纭-00253-004".equals(Mattercode)) {
/*     */         
/* 124 */         sql1 = "Select Aaz308 ,Projid ,Aab301, Aac002, Aac003, Bka034, Aka035, Aka120, Aae030  From Zw_D10 a where 1=1 ";
/* 125 */         if (projid != null && !"".equals(projid)) {
/* 126 */           sql1 = String.valueOf(sql1) + "and a.projid = '" + projid + "'";
/*     */         }
/*     */       } 
/* 129 */       hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql1);
/*     */     } 
/* 131 */     return hpLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getcailiao(String projid) throws AppException {
/* 142 */     String Mattercode = null;
/* 143 */     String aae013 = "     ";
/* 144 */     String aaa103 = "";
/* 145 */     String Table_Name = null;
/* 146 */     List list = new ArrayList();
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     if (projid != null && !"".equals(projid)) {
/* 149 */       String sql = "select mattercode from zw_8043 where projid = '" + 
/* 150 */         projid + "'";
/* 151 */       CommonQueryBS query = new CommonQueryBS();
/* 152 */       query.setConnection(sess.connection());
/* 153 */       query.setQuerySQL(sql);
/* 154 */       Vector<?> vector = query.query();
/* 155 */       Iterator<?> vectoriterator = vector.iterator();
/* 156 */       if (vectoriterator.hasNext()) {
/* 157 */         HashMap map = (HashMap)vectoriterator.next();
/* 158 */         Mattercode = map.get("mattercode").toString();
/*     */       } 
/*     */       
/* 161 */       String sql1 = "Select Table_Name from Zw_Matter_Def Where MATTER_CODE = '" + Mattercode + "'";
/* 162 */       query.setQuerySQL(sql1);
/* 163 */       Vector<?> vector1 = query.query();
/* 164 */       Iterator<?> vectoriterator1 = vector1.iterator();
/* 165 */       if (vectoriterator1.hasNext()) {
/* 166 */         HashMap map = (HashMap)vectoriterator1.next();
/* 167 */         Table_Name = map.get("table_name").toString();
/*     */       } 
/*     */       
/* 170 */       String sql2 = "Select * from task.ZW_DZ t Where table_name ='" + Table_Name + "' Order by 5";
/* 171 */       String sql3 = "Select * from task." + Table_Name + "   Where 1=1 and projid='" + projid + "'";
/* 172 */       List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql2);
/* 173 */       List<HashMap> hpLst1 = ArchivesCommonBS.getQueryInfoByManulSQL(sql3);
/* 174 */       for (int i = 0; i < hpLst.size(); i++) {
/* 175 */         if (((HashMap)hpLst1.get(0)).get(((HashMap)hpLst.get(i)).get("column_name")) != null && !"".equals(((HashMap)hpLst1.get(0)).get(((HashMap)hpLst.get(i)).get("column_name"))) && !"null".equals(((HashMap)hpLst1.get(0)).get(((HashMap)hpLst.get(i)).get("column_name")))) {
/* 176 */           if (((HashMap)hpLst.get(i)).get("type") != null && "1".equals(((HashMap)hpLst.get(i)).get("type").toString())) {
/* 177 */             String sql4 = "Select aaa103 from task.aa10 Where aaa100 = Upper('" + ((HashMap)hpLst.get(i)).get("column_name") + "') and aaa102 ='" + ((HashMap)hpLst1.get(0)).get(((HashMap)hpLst.get(i)).get("column_name")) + "' and aae100 ='1'";
/* 178 */             query.setQuerySQL(sql4);
/* 179 */             Vector<?> vector2 = query.query();
/* 180 */             Iterator<?> vectoriterator2 = vector2.iterator();
/* 181 */             if (vectoriterator2.hasNext()) {
/* 182 */               HashMap map = (HashMap)vectoriterator2.next();
/* 183 */               aaa103 = map.get("aaa103").toString();
/*     */             } 
/* 185 */             aae013 = String.valueOf(aae013) + ((HashMap)hpLst.get(i)).get("comments").toString() + ": " + aaa103 + " ; ";
/*     */           } else {
/* 187 */             aae013 = String.valueOf(aae013) + ((HashMap)hpLst.get(i)).get("comments").toString() + ": " + ((HashMap)hpLst1.get(0)).get(((HashMap)hpLst.get(i)).get("column_name")) + " ; ";
/*     */           } 
/*     */         } else {
/* 190 */           aae013 = String.valueOf(aae013) + ((HashMap)hpLst.get(i)).get("comments").toString() + ": " + " " + " ; ";
/*     */         } 
/*     */       } 
/*     */     } 
/* 194 */     return aae013;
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
/*     */   public void Bjzw8006(String aae011, String projid) throws AppException {
/* 206 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 207 */     jdbc.getConnection();
/* 208 */     CallableStatement proc = null;
/*     */     try {
/* 210 */       proc = jdbc.getConn().prepareCall(
/* 211 */           "{ call Pkg_Callback_ZW20.Pro_Bjzw8006(?,?,?,?) }");
/* 212 */       proc.setString(1, aae011);
/* 213 */       proc.setString(2, projid);
/* 214 */       proc.registerOutParameter(3, 4);
/* 215 */       proc.registerOutParameter(4, 12);
/* 216 */       proc.execute();
/* 217 */       int ret = proc.getInt(3);
/* 218 */       String msg = proc.getString(4);
/* 219 */       if (jdbc.getConn() != null) {
/* 220 */         jdbc.getConn().close();
/*     */       }
/* 222 */       if (proc != null) {
/* 223 */         proc.close();
/* 224 */         proc = null;
/*     */       } 
/* 226 */       if (ret < 0) {
/* 227 */         throw new AppException(msg);
/*     */       }
/* 229 */     } catch (SQLException e) {
/* 230 */       e.printStackTrace();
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
/*     */ 
/*     */ 
/*     */   
/*     */   public void Bjzw8008(String aae011, String projid, String result) throws AppException {
/* 245 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 246 */     jdbc.getConnection();
/* 247 */     CallableStatement proc = null;
/*     */     try {
/* 249 */       proc = jdbc.getConn().prepareCall(
/* 250 */           "{ call Pkg_Callback_ZW20.Pro_Bjzw8008(?,?,?,?,?) }");
/* 251 */       proc.setString(1, aae011);
/* 252 */       proc.setString(2, projid);
/* 253 */       proc.setString(3, result);
/* 254 */       proc.registerOutParameter(4, 4);
/* 255 */       proc.registerOutParameter(5, 12);
/* 256 */       proc.execute();
/* 257 */       int ret = proc.getInt(4);
/* 258 */       String msg = proc.getString(5);
/* 259 */       if (jdbc.getConn() != null) {
/* 260 */         jdbc.getConn().close();
/*     */       }
/* 262 */       if (proc != null) {
/* 263 */         proc.close();
/* 264 */         proc = null;
/*     */       } 
/* 266 */       if (ret < 0) {
/* 267 */         throw new AppException(msg);
/*     */       }
/* 269 */     } catch (SQLException e) {
/* 270 */       e.printStackTrace();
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
/*     */   public List<HashMap> querycailiao(String aaz308) throws AppException {
/* 282 */     List list = new ArrayList();
/* 283 */     List<HashMap> hpLst = new ArrayList<HashMap>();
/* 284 */     HBSession sess = HBUtil.getHBSession();
/* 285 */     String sql = " Select b.Attachpath From Zw_8043 a, Suffinfolist b Where a.Projid = b.Projid and b.ATTACHPATH is not null And a.Aaz308 = '" + 
/* 286 */       aaz308 + "'";
/* 287 */     hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 288 */     return hpLst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void doSave(TaskZw20DTO dto) throws AppException {
/* 297 */     HBSession sess = HBUtil.getHBSession();
/* 298 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*     */     
/* 300 */     if ("1".equals(dto.getFlag())) {
/* 301 */       for (int i = 0; i < jList.size(); i++) {
/* 302 */         JSONObject jo = jList.getJSONObject(i);
/* 303 */         if ("2".equals(jo.getString("bjzt"))) {
/* 304 */           throw new AppException("缁熶竴鍔炰欢缂栫爜:" + jo.getString("projid") + 
/* 305 */               "宸插姙缁擄紝璇峰嬁閲嶅鎿嶄綔");
/*     */         }
/*     */ 
/*     */         
/* 309 */         String sql = "select count(*) from Task.Main_Matter where MATTERCODE ='" + jo.getString("mattercode") + "' and Affairtype = '3' and aae100 ='1'";
/* 310 */         String count = sess.createSQLQuery(sql).uniqueResult().toString();
/*     */         
/* 312 */         if ("07".equals(dto.getBjjg()) && !"1".equals(count)) {
/* 313 */           throw new AppException("涓嶄簣鍙楃悊浠呴檺浜庢壙璇轰欢浜嬮」");
/*     */         }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */         
/* 320 */         if ("1".equals(count) && !"1".equals(jo.getString("bjzt")) && !"07".equals(dto.getBjjg())) {
/* 321 */           throw new AppException("璇ョ瑪鍔炰欢涓烘壙璇轰欢澶勪簬鏈彈鐞嗙姸鎬?璇峰厛鍙楃悊鍚庡姙缁?);
/*     */         }
/* 323 */         Bjzw8008(
/* 324 */             SysUtil.getCacheCurrentUser().getUser().getUsername(), jo.getString("projid"), 
/* 325 */             dto.getBjjg());
/*     */       }
/*     */     
/* 328 */     } else if ("2".equals(dto.getFlag())) {
/* 329 */       for (int i = 0; i < jList.size(); i++) {
/* 330 */         JSONObject jo = jList.getJSONObject(i);
/* 331 */         if (!"0".equals(jo.getString("bjzt"))) {
/* 332 */           throw new AppException("缁熶竴鍔炰欢缂栫爜:" + jo.getString("projid") + 
/* 333 */               "涓嶆槸鏈彈鐞嗙姸鎬侊紝鏃犳硶鎿嶄綔鍙楃悊");
/*     */         }
/*     */         
/* 336 */         String sql = "select count(*) from Task.Main_Matter where MATTERCODE ='" + jo.getString("mattercode") + "' and Affairtype <> '3' and aae100 ='1'";
/* 337 */         String count = sess.createSQLQuery(sql).uniqueResult().toString();
/* 338 */         if (!"0".equals(count)) {
/* 339 */           throw new AppException("璇ョ瑪鍔炰欢涓洪潪鎵胯浠舵棤闇€鎿嶄綔鍙楃悊");
/*     */         }
/* 341 */         Bjzw8006(
/* 342 */             SysUtil.getCacheCurrentUser().getUser().getUsername(), jo.getString("projid"));
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\task\taskzw20\TaskZw20VS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

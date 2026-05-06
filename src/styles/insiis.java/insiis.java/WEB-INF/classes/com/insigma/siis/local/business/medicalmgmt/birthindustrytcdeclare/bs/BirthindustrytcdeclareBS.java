/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.birthindustrytcdeclare.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.birthindustrytcdeclare.entity.Ba18002;
/*     */ import com.insigma.siis.local.business.task.tasktable.oracle_jdbc;
/*     */ import com.insigma.siis.local.module.maternitymgmt.birthindustrytcdeclare.birthindustrytcdeclareDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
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
/*     */ public class BirthindustrytcdeclareBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void save(birthindustrytcdeclareDTO savedto) throws AppException {
/*  28 */     boolean bool = false;
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     Long aae002 = (new SysCal()).getOpym();
/*  31 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  32 */     JSONArray list = JSONArray.fromObject(savedto.getGrid1Data());
/*  33 */     if (list != null && !list.isEmpty()) {
/*  34 */       for (int i = 0; i < list.size(); i++) {
/*  35 */         JSONObject jObj = list.getJSONObject(i);
/*  36 */         bool = jObj.getBoolean("check");
/*  37 */         if (bool) {
/*  38 */           Ba18002 ba18 = new Ba18002();
/*  39 */           ba18.setAae111(jObj.getString("aae111"));
/*  40 */           ba18.setAae006(jObj.getString("aae006"));
/*  41 */           ba18.setAab004a(jObj.getString("aab004a"));
/*  42 */           ba18.setEae281(jObj.getString("eae281"));
/*  43 */           ba18.setEae283(jObj.getString("eae283"));
/*  44 */           ba18.setAae18001(Double.valueOf(jObj.getDouble("aae18001")));
/*  45 */           ba18.setEac09001(Long.valueOf(jObj.getLong("eac09001")));
/*  46 */           ba18.setAae18002(Double.valueOf(jObj.getDouble("aae18002")));
/*  47 */           ba18.setEac09002(Long.valueOf(jObj.getLong("eac09002")));
/*  48 */           ba18.setAae18003(Double.valueOf(jObj.getDouble("aae18003")));
/*  49 */           ba18.setEac09003(Long.valueOf(jObj.getLong("eac09003")));
/*  50 */           ba18.setAae18004(Double.valueOf(jObj.getDouble("aae18004")));
/*  51 */           ba18.setEac09004(Long.valueOf(jObj.getLong("eac09004")));
/*  52 */           ba18.setAae18005(Double.valueOf(jObj.getDouble("aae18005")));
/*  53 */           ba18.setEac09005(Long.valueOf(jObj.getLong("eac09005")));
/*  54 */           ba18.setAae18006(Double.valueOf(jObj.getDouble("aae18006")));
/*  55 */           ba18.setEac09006(Long.valueOf(jObj.getLong("eac09006")));
/*  56 */           ba18.setAae18007(Double.valueOf(jObj.getDouble("aae18007")));
/*  57 */           ba18.setEac09007(Long.valueOf(jObj.getLong("eac09007")));
/*  58 */           ba18.setAae18008(Double.valueOf(jObj.getDouble("aae18008")));
/*  59 */           ba18.setEac09008(Long.valueOf(jObj.getLong("eac09008")));
/*  60 */           ba18.setAae18009(Double.valueOf(jObj.getDouble("aae18009")));
/*  61 */           ba18.setEac09009(Long.valueOf(jObj.getLong("eac09009")));
/*  62 */           ba18.setAae18010(Double.valueOf(jObj.getDouble("aae18010")));
/*  63 */           ba18.setEac09010(Long.valueOf(jObj.getLong("eac09010")));
/*  64 */           ba18.setAae18011(Double.valueOf(jObj.getDouble("aae18011")));
/*  65 */           ba18.setEac09011(Long.valueOf(jObj.getLong("eac09011")));
/*  66 */           ba18.setAae18012(Double.valueOf(jObj.getDouble("aae18012")));
/*  67 */           ba18.setEac09012(Long.valueOf(jObj.getLong("eac09012")));
/*  68 */           ba18.setAae016("1");
/*  69 */           ba18.setAae014(aae011);
/*  70 */           ba18.setAae015(HBUtil.getSysdate());
/*  71 */           ba18.setAae013("");
/*  72 */           sess.save(ba18);
/*     */         } 
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveFail(birthindustrytcdeclareDTO savedto) throws AppException {
/*  80 */     JSONArray list = JSONArray.fromObject(savedto.getGrid1Data());
/*  81 */     boolean bool = false;
/*  82 */     HBSession sess = HBUtil.getHBSession();
/*  83 */     PreparedStatement pre = null;
/*  84 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  85 */     if (list != null && !list.isEmpty())
/*  86 */       for (int i = 0; i < list.size(); i++) {
/*  87 */         JSONObject jObj = list.getJSONObject(i);
/*  88 */         bool = jObj.getBoolean("check");
/*  89 */         String aae111 = jObj.getString("aae111");
/*  90 */         if (bool) {
/*  91 */           String sql_ba_18002 = "update ba_18002 a set a.aae016='2',a.aae014=?,a.aae015=sysdate where a.aae016 is null and a.aae111=?";
/*  92 */           oracle_jdbc jdbc = new oracle_jdbc();
/*     */           try {
/*  94 */             jdbc.getConnection();
/*  95 */             pre = jdbc.getConn().prepareStatement(sql_ba_18002);
/*  96 */             pre.setString(1, aae011);
/*  97 */             pre.setString(2, aae111);
/*  98 */             pre.executeUpdate();
/*  99 */             pre.close();
/* 100 */           } catch (SQLException e) {
/*     */             
/* 102 */             e.printStackTrace();
/* 103 */             throw new AppException("鏇存柊BA_18002鎶ラ敊!");
/*     */           } finally {
/*     */             try {
/* 106 */               if (jdbc.getConn() != null) jdbc.getConn().close(); 
/* 107 */               if (pre != null) pre.close(); 
/* 108 */             } catch (SQLException e) {
/*     */               
/* 110 */               e.printStackTrace();
/* 111 */               throw new AppException("淇濆瓨BA_18002鎶ラ敊!");
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       }  
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\birthindustrytcdeclare\bs\BirthindustrytcdeclareBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.common.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.RetiredFeeReleaseCalBSDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kcic;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.MedDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.util.List;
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
/*     */ public class RetiredFeeReleaseCalBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> queryByRetire(MedDTO dto) throws AppException {
/*  33 */     String eke054 = dto.getEke054();
/*     */     
/*     */     try {
/*  36 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */       
/*  38 */       Connection conn = HBUtil.getHBSession().connection();
/*  39 */       CallableStatement proc = conn
/*  40 */         .prepareCall("{ call sim_medicare.p_feereleasecount(?,?,?,?,?) }");
/*  41 */       proc.setString(1, eke054);
/*  42 */       proc.setString(2, Long.toString(2L));
/*  43 */       proc.setString(3, aae011);
/*  44 */       proc.registerOutParameter(4, 4);
/*  45 */       proc.registerOutParameter(5, 12);
/*  46 */       proc.execute();
/*  47 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/*  48 */       if (retcode.intValue() < 0) {
/*  49 */         throw new AppException(proc.getString(5));
/*     */       }
/*  51 */       HBSession sess = HBUtil.getHBSession();
/*  52 */       StringBuffer sql = new StringBuffer();
/*  53 */       sql.append("select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.eaz002,x.aae044 ,x.aab004 aab0041   from Ac01 a,Ae10 b,Kcic k ,ke10_lx x where a.aac001=x.aac001 and  a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 = '31' ");
/*     */       
/*  55 */       if (!eke054.equals("")) {
/*  56 */         sql.append("  and k.eke054 = '" + eke054 + "'");
/*     */       }
/*  58 */       if (!dto.getEke084().equals("")) {
/*  59 */         sql.append("  and k.eke084 = '" + dto.getEke084() + "'");
/*     */       }
/*  61 */       if (!dto.getEac001().equals("")) {
/*  62 */         sql.append("  and a.eac001 = '" + dto.getEac001() + "'");
/*     */       }
/*  64 */       SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  65 */       List<?> queryList = sQLQuery.list();
/*  66 */       if (queryList.size() < 0) {
/*  67 */         throw new AppException("娌℃湁璇ュ勾浠斤紒");
/*     */       }
/*  69 */       return queryList;
/*     */     }
/*  71 */     catch (Exception e) {
/*  72 */       if (e instanceof AppException) {
/*  73 */         throw (AppException)e;
/*     */       }
/*  75 */       throw new AppException("鑾峰彇浜哄憳鍖呭共璐逛俊鎭け璐?, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveRetire(RetiredFeeReleaseCalBSDTO bsdto) throws AppException {
/*  80 */     HBSession sess = HBUtil.getHBSession();
/*  81 */     JSONArray jList = JSONArray.fromObject(bsdto.getGrid1Data());
/*  82 */     for (int i = 0; i < jList.size(); i++) {
/*  83 */       JSONObject jo = jList.getJSONObject(i);
/*  84 */       if (jo.get("check").equals("1") || (jo.get("check") != null && jo.getBoolean("check"))) {
/*  85 */         Kcic kcic = new Kcic();
/*     */ 
/*     */         
/*  88 */         kcic = (Kcic)sess.load(Kcic.class, Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/*     */         
/*  90 */         Double eke083 = Double.valueOf(jList.getJSONObject(i).getDouble("eke083"));
/*  91 */         kcic.setEke083(eke083);
/*  92 */         kcic.setAaz002(bsdto.getAaz002());
/*  93 */         if (kcic.getEaz002() == null || !kcic.getEaz002().equals("1"))
/*     */         {
/*     */           
/*  96 */           kcic.setEaz002("0");
/*     */         }
/*  98 */         if (!kcic.getEaz002().equals("1"))
/*     */         {
/*     */           
/* 101 */           sess.update(kcic);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<?> retiredQuery(String eke054, String eke084, String eac001) throws AppException {
/* 110 */     HBSession sess = HBUtil.getHBSession();
/* 111 */     StringBuffer sql = new StringBuffer();
/* 112 */     sql.append("select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.aac001,k.aaz159 ,k.aaz002 ,x.aae044 ,x.aab004 aab0041 from Ac01 a,Ae10 b,Kcic k,ke10_lx x where  a.aac001=x.aac001 and a.aac001 = k.aac001 and k.aaz001 = b.aaz001 and k.akc021 = '31'");
/*     */     
/* 114 */     if (!eke054.equals("")) {
/* 115 */       sql.append("  and k.eke054 = '" + eke054 + "'");
/*     */     }
/* 117 */     if (!eke084.equals("")) {
/* 118 */       sql.append("  and k.eke084 = '" + eke084 + "'");
/*     */     }
/* 120 */     if (!eac001.equals("")) {
/* 121 */       sql.append("  and a.eac001 = '" + eac001 + "'");
/*     */     }
/* 123 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/* 124 */     List<?> queryList = sQLQuery.list();
/* 125 */     if (queryList.size() < 0) {
/* 126 */       throw new AppException("娌℃湁淇℃伅锛?);
/*     */     }
/* 128 */     return queryList;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\common\bs\RetiredFeeReleaseCalBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

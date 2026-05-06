/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalcatalogmgmt.bs.ChangHaiPiPeiDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Ke12_ch;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ChangHaiYiYuanMuLuPiPeiBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void saveallpass(ChangHaiPiPeiDTO cdto) throws AppException {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*  25 */     JSONArray jList = JSONArray.fromObject(cdto.getGrid1Data());
/*  26 */     for (int i = 0; i < jList.size(); i++) {
/*  27 */       JSONObject jObj = jList.getJSONObject(i);
/*  28 */       if (jObj.getBoolean("check")) {
/*  29 */         String ake001 = null;
/*  30 */         String aaz279 = jObj.getString("aaz279");
/*  31 */         String ake006 = jObj.getString("ake006");
/*  32 */         String ake003 = jObj.getString("ake003");
/*  33 */         String aka074 = jObj.getString("aka074");
/*  34 */         String aka052 = jObj.getString("aka052");
/*  35 */         String aka070 = jObj.getString("aka070");
/*  36 */         String eke001 = jObj.getString("eke001");
/*  37 */         String sql = "select * from ke12_ch where prseno = (select max(prseno) from ke12_ch  where ake001 is not null and  eaz002='1' and ake003 ='" + 
/*  38 */           ake003 + "' and ake006 ='" + ake006 + "'";
/*  39 */         if (!aka074.equals("") && aka074 != null && !aka074.equals(null) && !aka074.equals("null")) {
/*  40 */           sql = String.valueOf(sql) + " and aka074= '" + aka074 + "' ";
/*     */         }
/*  42 */         if (!aka052.equals("") && aka052 != null && !aka052.equals(null) && !aka052.equals("null")) {
/*  43 */           sql = String.valueOf(sql) + " and aka052= '" + aka052 + "' ";
/*     */         }
/*  45 */         if (!aka070.equals("") && aka070 != null && !aka070.equals(null) && !aka070.equals("null")) {
/*  46 */           sql = String.valueOf(sql) + " and aka070= '" + aka070 + "' ";
/*     */         }
/*  48 */         if (!eke001.equals("") && eke001 != null && !eke001.equals(null) && !eke001.equals("null")) {
/*  49 */           sql = String.valueOf(sql) + " and eke001= '" + eke001 + "' ";
/*     */         }
/*  51 */         sql = String.valueOf(sql) + ")";
/*  52 */         SQLQuery sQLQuery = sess.createSQLQuery(sql);
/*  53 */         Iterator<Object[]> it = sQLQuery.list().iterator();
/*  54 */         if (it.hasNext()) {
/*     */ 
/*     */           
/*  57 */           while (it.hasNext()) {
/*  58 */             Object[] obj = it.next();
/*  59 */             ake001 = obj[18].toString();
/*     */           } 
/*  61 */           Query query = sess.createQuery("from Ke12_ch a where a.aaz279=:aaz279");
/*  62 */           query.setLong("aaz279", Long.valueOf(aaz279).longValue());
/*  63 */           Ke12_ch ke12_ch = (Ke12_ch)query.uniqueResult();
/*  64 */           ke12_ch.setEaz002("1");
/*  65 */           ke12_ch.setAke001(ake001);
/*  66 */           ke12_ch.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  67 */           ke12_ch.setAae015(HBUtil.getSysdate());
/*  68 */           sess.update(ke12_ch);
/*  69 */           sess.flush();
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveNO(ChangHaiPiPeiDTO cdto) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     Query query = sess
/*  81 */       .createQuery("from Ke12_ch a where a.aaz279=:aaz279");
/*  82 */     query.setLong("aaz279", cdto.getAaz279().longValue());
/*  83 */     List<Ke12_ch> ke12Lst = query.list();
/*  84 */     Ke12_ch ke12_ch = ke12Lst.get(0);
/*  85 */     ke12_ch.setAae030(DateUtil.strDateToNum(cdto.getAae030()));
/*  86 */     if (!cdto.getAae031().equals("")) {
/*  87 */       ke12_ch.setAae031(DateUtil.strDateToNum(cdto.getAae031()));
/*     */     }
/*  89 */     if (cdto.getAae031() == null || cdto.getAae031().equals("")) {
/*  90 */       cdto.setAae031("99999999");
/*     */     }
/*  92 */     ke12_ch.setEaz002("2");
/*  93 */     ke12_ch.setAke001(cdto.getAke001());
/*  94 */     ke12_ch.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  95 */     ke12_ch.setAae015(HBUtil.getSysdate());
/*  96 */     sess.update(ke12_ch);
/*  97 */     sess.flush();
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToDate(ChangHaiPiPeiDTO cdto) throws AppException {
/* 102 */     HBSession sess = HBUtil.getHBSession();
/* 103 */     Query query = sess
/* 104 */       .createQuery("from Ke12_ch a where a.aaz279=:aaz279");
/* 105 */     query.setLong("aaz279", cdto.getAaz279().longValue());
/* 106 */     List<Ke12_ch> ke12Lst = query.list();
/* 107 */     Ke12_ch ke12_ch = ke12Lst.get(0);
/* 108 */     ke12_ch.setAae030(DateUtil.strDateToNum(cdto.getAae030()));
/* 109 */     if (!cdto.getAae031().equals("")) {
/* 110 */       ke12_ch.setAae031(DateUtil.strDateToNum(cdto.getAae031()));
/*     */     }
/* 112 */     if (cdto.getAae031() == null || cdto.getAae031().equals("")) {
/* 113 */       cdto.setAae031("99999999");
/*     */     }
/* 115 */     ke12_ch.setEaz002("1");
/*     */     
/* 117 */     List<E> q = sess.createSQLQuery("select count(1) from v_ka02ka03list where ake001='" + cdto.getAke001() + 
/* 118 */         "' and ake003= '" + ke12_ch.getAke003() + "'")
/*     */       
/* 120 */       .list();
/* 121 */     if ((new Long(q.get(0).toString())).longValue() == 0L) {
/* 122 */       throw new AppException("璇ョ洰褰曚笉鏄湁鏁堢洰褰曪紝璇峰厛鏍稿疄銆?);
/*     */     }
/*     */ 
/*     */     
/* 126 */     ke12_ch.setAke001(cdto.getAke001());
/* 127 */     ke12_ch.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 128 */     ke12_ch.setAae015(HBUtil.getSysdate());
/* 129 */     sess.update(ke12_ch);
/* 130 */     sess.flush();
/*     */   }
/*     */   
/*     */   public void save(ChangHaiPiPeiDTO dto) throws AppException {
/* 134 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/* 135 */     for (int i = 0; i < jList.size(); i++) {
/* 136 */       JSONObject jObj = jList.getJSONObject(i);
/* 137 */       if (jObj.getBoolean("check")) {
/* 138 */         String aaz279 = jObj.getString("aaz279");
/* 139 */         save2(Long.valueOf(Long.parseLong(aaz279)));
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void save2(Long aaz279) throws AppException {
/* 145 */     HBSession sess = HBUtil.getHBSession();
/* 146 */     Query query = sess
/* 147 */       .createQuery("from Ke12_ch a where a.aaz279=:aaz279");
/* 148 */     query.setLong("aaz279", aaz279.longValue());
/* 149 */     List<Ke12_ch> ke12Lst = query.list();
/* 150 */     Ke12_ch ke12_ch = ke12Lst.get(0);
/* 151 */     ke12_ch.setEaz002("2");
/* 152 */     ke12_ch.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 153 */     ke12_ch.setAae015(HBUtil.getSysdate());
/* 154 */     sess.update(ke12_ch);
/* 155 */     sess.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalcatalogmgmt\bs\ChangHaiYiYuanMuLuPiPeiBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

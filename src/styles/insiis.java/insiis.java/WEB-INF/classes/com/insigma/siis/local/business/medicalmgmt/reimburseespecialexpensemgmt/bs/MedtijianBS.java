/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs.MedtijianBSDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcid;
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
/*     */ 
/*     */ public class MedtijianBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> queryByRetire(MedtijianBSDTO dto) throws AppException {
/*  33 */     String eke054 = dto.getEke054();
/*     */ 
/*     */     
/*     */     try {
/*  37 */       String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */       
/*  39 */       Connection conn = HBUtil.getHBSession().connection();
/*  40 */       CallableStatement proc = conn
/*  41 */         .prepareCall("{ call sim_medicare.p_FeeExaminationcount(?,?,?,?,?) }");
/*  42 */       proc.setString(1, eke054);
/*  43 */       proc.setString(2, Long.toString(2L));
/*  44 */       proc.setString(3, aae011);
/*  45 */       proc.registerOutParameter(4, 4);
/*  46 */       proc.registerOutParameter(5, 12);
/*  47 */       proc.execute();
/*  48 */       Integer retcode = Integer.valueOf(proc.getInt(4));
/*  49 */       if (retcode.intValue() < 0) {
/*  50 */         throw new AppException(proc.getString(5));
/*     */       }
/*  52 */       HBSession sess = HBUtil.getHBSession();
/*  53 */       StringBuffer sql = new StringBuffer();
/*  54 */       sql.append("select a.eac001,a.aac003,b.aab004,k.akc021,k.eke083,k.eke084,k.aaz308,k.eaz002,to_char(k.eaz004,'yyyy-mm-dd hh12:mi:ss') from Ac01 a,Ae10 b,Kcid k  where  a.aac001 = k.aac001 and k.aaz001 = b.aaz001   and (k.akc021 not like '4%' and  akc021 not in ('32','33'))  ");
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  59 */       if (!eke054.equals("")) {
/*  60 */         sql.append("  and k.eke054 = '" + eke054 + "'");
/*     */       }
/*  62 */       if (!dto.getEaz002().equals("")) {
/*  63 */         if (dto.getEaz002().equals("9")) {
/*  64 */           sql.append(" and k.eaz002 is null ");
/*     */         } else {
/*  66 */           sql.append(" and k.eaz002 ='" + dto.getEaz002() + "'");
/*     */         } 
/*     */       }
/*  69 */       if (!dto.getAac001().equals(""))
/*     */       {
/*  71 */         sql.append(" and k.aac001 = '" + dto.getAac001() + "'");
/*     */       }
/*  73 */       if (!dto.getAkc021().equals(""))
/*     */       {
/*  75 */         sql.append(" and k.akc021 = '" + dto.getAkc021() + "'");
/*     */       }
/*  77 */       if (!dto.getEaz004beg().equals("")) {
/*  78 */         sql.append(" and substr(to_char(k.eaz004,'yyyymmdd'),1,8) >= '" + dto.getEaz004beg() + "'");
/*     */       }
/*  80 */       if (!dto.getEaz004end().equals("")) {
/*  81 */         sql.append(" and substr(to_char(k.eaz004,'yyyymmdd'),1,8) <= '" + dto.getEaz004end() + "'");
/*     */       }
/*     */       
/*  84 */       SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  85 */       List<?> queryList = sQLQuery.list();
/*  86 */       if (queryList.size() < 0) {
/*  87 */         throw new AppException("娌℃湁璇ュ勾浠斤紒");
/*     */       }
/*  89 */       return queryList;
/*     */     }
/*  91 */     catch (Exception e) {
/*  92 */       if (e instanceof AppException) {
/*  93 */         throw (AppException)e;
/*     */       }
/*  95 */       throw new AppException("鑾峰彇浜哄憳浣撴璐逛俊鎭け璐?, e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveRetire(MedtijianBSDTO bsdto) throws AppException {
/* 100 */     HBSession sess = HBUtil.getHBSession();
/* 101 */     JSONArray jList = JSONArray.fromObject(bsdto.getGrid1Data());
/* 102 */     for (int i = 0; i < jList.size(); i++) {
/* 103 */       JSONObject jo = jList.getJSONObject(i);
/* 104 */       if (jo.get("check").equals("1") || (jo.get("check") != null && jo.getBoolean("check"))) {
/* 105 */         Kcid kcid = new Kcid();
/*     */         
/* 107 */         kcid = (Kcid)sess.load(Kcid.class, Long.valueOf(jList.getJSONObject(i).getLong("aaz308")));
/*     */         
/* 109 */         Double eke083 = Double.valueOf(jList.getJSONObject(i).getDouble("eke083"));
/* 110 */         kcid.setEke083(eke083);
/* 111 */         kcid.setEaz003(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 112 */         kcid.setEaz004(HBUtil.getSysdate());
/* 113 */         kcid.setAaz002(new Long(bsdto.getAaz002()));
/* 114 */         if (kcid.getEaz002() == null || !kcid.getEaz002().equals("1"))
/*     */         {
/*     */           
/* 117 */           kcid.setEaz002("0");
/*     */         }
/* 119 */         if (!kcid.getEaz002().equals("1"))
/*     */         {
/*     */           
/* 122 */           sess.update(kcid);
/*     */         }
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\MedtijianBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.prematchdirectoryaudit.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Ke12Temp2010;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalorganizationmgmt.entity.Ke12Temp2010Id;
/*     */ import com.insigma.siis.local.module.medicalmgmt.prematchdirectoryaudit.PrematchDirectoryauditDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ 
/*     */ public class prematchdirectoryauditBS
/*     */   extends BSSupport
/*     */ {
/*     */   public void pass(PrematchDirectoryauditDTO cdto) throws AppException {
/*  29 */     HBSession sess = HBUtil.getHBSession();
/*  30 */     JSONArray jList = JSONArray.fromObject(cdto.getgrid1Data());
/*  31 */     Ke12Temp2010Id ke12id = new Ke12Temp2010Id();
/*  32 */     Ke12Temp2010 ke12Temp2010 = new Ke12Temp2010();
/*  33 */     for (int i = 0; i < jList.size(); i++) {
/*  34 */       JSONObject jObj = jList.getJSONObject(i);
/*  35 */       if (jObj.getBoolean("check")) {
/*  36 */         String j = jObj.getString("aaz107");
/*     */ 
/*     */ 
/*     */         
/*  40 */         Query query = sess.createQuery("from Ke12Temp2010 a where a.id.aaz107='" + j + "' and a.id.ake005='" + jObj.getString("ake005") + "' ");
/*  41 */         ke12Temp2010 = query.list().get(0);
/*     */         
/*  43 */         ke12Temp2010.setAae016("1");
/*  44 */         ke12Temp2010.setAae0301(DateUtil.strDateToNum(cdto.getAae0301()));
/*     */ 
/*     */         
/*  47 */         sess.update(ke12Temp2010);
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public void unpass(PrematchDirectoryauditDTO cdto) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     JSONArray jList = JSONArray.fromObject(cdto.getgrid1Data());
/*  55 */     Ke12Temp2010Id ke12id = new Ke12Temp2010Id();
/*  56 */     Ke12Temp2010 ke12Temp2010 = new Ke12Temp2010();
/*  57 */     for (int i = 0; i < jList.size(); i++) {
/*  58 */       JSONObject jObj = jList.getJSONObject(i);
/*  59 */       if (jObj.getBoolean("check")) {
/*  60 */         String j = jObj.getString("aaz107");
/*     */ 
/*     */ 
/*     */         
/*  64 */         Query query = sess.createQuery("from Ke12Temp2010 a where a.id.aaz107='" + j + "' and a.id.ake005='" + jObj.getString("ake005") + "' ");
/*  65 */         ke12Temp2010 = query.list().get(0);
/*     */         
/*  67 */         ke12Temp2010.setAae016("2");
/*     */         
/*  69 */         sess.update(ke12Temp2010);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveToAll(PrematchDirectoryauditDTO cdto) throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     String sql = "from  Ka02Temp2010 c, Ke12Temp2010 d,Kb01 a where a.aaz107=d.id.aaz107 and c.ake001=d.ake001 and d.aae016='0'";
/*  78 */     if (cdto.getAae044() != null && !cdto.getAae044().equals("")) {
/*  79 */       sql = String.valueOf(sql) + "  and a.aaz107='" + cdto.getAae044() + "'";
/*     */     }
/*  81 */     if (cdto.getAae127_str() != null && !cdto.getAae127_str().equals("")) {
/*  82 */       sql = String.valueOf(sql) + "  and d.aae030>= nvl( " + cdto.getAae127_str() + " ,0)";
/*     */     }
/*     */     
/*  85 */     if (cdto.getAae127_end() != null && !cdto.getAae127_end().equals("")) {
/*  86 */       sql = String.valueOf(sql) + "   and d.aae030<= nvl(" + cdto.getAae127_end() + " ,99999999)";
/*     */     }
/*  88 */     if (cdto.getAke003() != null && !cdto.getAke003().equals("")) {
/*  89 */       sql = String.valueOf(sql) + " and    c.ake003  = '" + cdto.getAke003() + "' ";
/*     */     }
/*  91 */     if (cdto.getAkb023() != null && !cdto.getAkb023().equals("")) {
/*  92 */       sql = String.valueOf(sql) + " and    a.akb023 = '" + cdto.getAkb023() + "' ";
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     Query query = sess.createQuery(sql);
/* 100 */     if (query.list().size() == 0) {
/* 101 */       throw new AppException("鏃犲彲鎵归噺鏇存柊璁板綍");
/*     */     }
/* 103 */     List l = query.list();
/*     */ 
/*     */ 
/*     */     
/* 107 */     for (int i = 0; i < l.size(); i++) {
/* 108 */       Object o = ((Object[])l.get(i))[1];
/* 109 */       Ke12Temp2010 ke12t = (Ke12Temp2010)o;
/*     */ 
/*     */       
/* 112 */       Query query1 = sess.createQuery("from Ke12Temp2010 a where a.id.aaz107='" + ke12t.getId().getAaz107() + "' and a.id.ake005='" + ke12t.getId().getAke005() + "' ");
/* 113 */       Ke12Temp2010 ke12 = new Ke12Temp2010();
/* 114 */       ke12 = query1.list().get(0);
/*     */       
/* 116 */       ke12.setAae016("1");
/* 117 */       ke12.setAae0301(DateUtil.strDateToNum(cdto.getAae0301()));
/*     */       
/* 119 */       sess.update(ke12);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\prematchdirectoryaudit\bs\prematchdirectoryauditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

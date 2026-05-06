/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Cbzm;
/*     */ import java.io.FileInputStream;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.net.URL;
/*     */ import java.net.URLDecoder;
/*     */ import java.sql.Blob;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import org.hibernate.Hibernate;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class personQueryInfoBS extends BSSupport {
/*     */   public boolean personQueryInfo(String aac001) throws AppException {
/*  22 */     HBSession sess = HBUtil.getHBSession();
/*  23 */     String sql = "select * from ac20 where  '1'='1' and aae140 in (10,11) and aaz159 in (select aaz159 from ac02 where eac070='0' and aac008='1'and aac001=" + 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  28 */       aac001 + ")";
/*  29 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  30 */     List list = sQLQuery.list();
/*  31 */     if (list.size() <= 0) {
/*  32 */       return false;
/*     */     }
/*  34 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String saveErweima(String path, Long aac001) throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  47 */     String jym = HBUtil.getSequence("SQ_JYM");
/*  48 */     byte[] data = (byte[])null;
/*  49 */     InputStream in = null;
/*  50 */     FileOutputStream fs = null;
/*     */     try {
/*  52 */       String gPath = URLDecoder.decode(path, "utf-8");
/*     */ 
/*     */       
/*  55 */       URL u = new URL(gPath);
/*  56 */       in = u.openStream();
/*  57 */       fs = new FileOutputStream("yy.jpg");
/*  58 */       byte[] buf = new byte[1024];
/*     */       int r;
/*  60 */       while ((r = in.read(buf)) > 0) {
/*  61 */         fs.write(buf, 0, r);
/*     */       }
/*  63 */       FileInputStream fis = new FileInputStream("yy.jpg");
/*  64 */       int i = fis.available();
/*  65 */       data = new byte[i];
/*  66 */       fis.read(data);
/*  67 */       fis.close();
/*  68 */       in.close();
/*  69 */       fs.close();
/*     */       
/*  71 */       Blob erweima = null;
/*  72 */       erweima = Hibernate.createBlob(data);
/*  73 */       Cbzm cc = new Cbzm();
/*  74 */       cc.setJym(jym);
/*  75 */       cc.setErweima(erweima);
/*  76 */       sess.save(cc);
/*     */     }
/*  78 */     catch (IOException e) {
/*  79 */       e.printStackTrace();
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */         
/*  85 */         CallableStatement proc = sess.connection().prepareCall("{call cbzm.P_GRZY(?,?)}");
/*  86 */         proc.setLong(1, aac001.longValue());
/*  87 */         proc.setString(2, jym);
/*  88 */         proc.execute();
/*  89 */         proc.close();
/*     */       }
/*  91 */       catch (SQLException e) {
/*  92 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/*  95 */     return jym;
/*     */   }
/*     */   
/*     */   public String saveLn(Long aac001, String path) throws AppException {
/*  99 */     HBSession sess = HBUtil.getHBSession();
/* 100 */     String jym = HBUtil.getSequence("SQ_JYM");
/* 101 */     byte[] data = (byte[])null;
/* 102 */     InputStream in = null;
/* 103 */     FileOutputStream fs = null;
/*     */     try {
/* 105 */       String gPath = URLDecoder.decode(path, "GBK");
/*     */ 
/*     */       
/* 108 */       URL u = new URL(gPath);
/* 109 */       in = u.openStream();
/* 110 */       fs = new FileOutputStream("yy.jpg");
/* 111 */       byte[] buf = new byte[1024];
/*     */       int r;
/* 113 */       while ((r = in.read(buf)) > 0) {
/* 114 */         fs.write(buf, 0, r);
/*     */       }
/* 116 */       FileInputStream fis = new FileInputStream("yy.jpg");
/* 117 */       int i = fis.available();
/* 118 */       data = new byte[i];
/* 119 */       fis.read(data);
/* 120 */       fis.close();
/* 121 */       in.close();
/* 122 */       fs.close();
/*     */       
/* 124 */       Blob erweima = Hibernate.createBlob(data);
/*     */       
/* 126 */       Cbzm cc = new Cbzm();
/* 127 */       cc.setJym(jym);
/* 128 */       cc.setErweima(erweima);
/* 129 */       sess.save(cc);
/*     */     }
/* 131 */     catch (IOException e) {
/*     */       
/* 133 */       e.printStackTrace();
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */ 
/*     */         
/* 140 */         CallableStatement proc = sess.connection().prepareCall("{call cbzm.p_lnzm(?,?)}");
/* 141 */         proc.setLong(1, aac001.longValue());
/* 142 */         proc.setString(2, jym);
/* 143 */         proc.execute();
/* 144 */         proc.close();
/* 145 */       } catch (SQLException e) {
/* 146 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/* 149 */     return jym;
/*     */   }
/*     */   
/*     */   public String saveybLn(Long aac001, String path) throws AppException {
/* 153 */     HBSession sess = HBUtil.getHBSession();
/* 154 */     String jym = HBUtil.getSequence("SQ_JYM");
/* 155 */     byte[] data = (byte[])null;
/* 156 */     InputStream in = null;
/* 157 */     FileOutputStream fs = null;
/*     */     try {
/* 159 */       String gPath = URLDecoder.decode(path, "GBK");
/*     */ 
/*     */       
/* 162 */       URL u = new URL(gPath);
/* 163 */       in = u.openStream();
/* 164 */       fs = new FileOutputStream("yy.jpg");
/* 165 */       byte[] buf = new byte[1024];
/*     */       int r;
/* 167 */       while ((r = in.read(buf)) > 0) {
/* 168 */         fs.write(buf, 0, r);
/*     */       }
/* 170 */       FileInputStream fis = new FileInputStream("yy.jpg");
/* 171 */       int i = fis.available();
/* 172 */       data = new byte[i];
/* 173 */       fis.read(data);
/* 174 */       fis.close();
/* 175 */       in.close();
/* 176 */       fs.close();
/*     */       
/* 178 */       Blob erweima = Hibernate.createBlob(data);
/*     */       
/* 180 */       Cbzm cc = new Cbzm();
/* 181 */       cc.setJym(jym);
/* 182 */       cc.setErweima(erweima);
/* 183 */       sess.save(cc);
/*     */     }
/* 185 */     catch (IOException e) {
/*     */       
/* 187 */       e.printStackTrace();
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/*     */ 
/*     */         
/* 194 */         CallableStatement proc = sess.connection().prepareCall("{call cbzm.p_lnzmyb(?,?)}");
/* 195 */         proc.setLong(1, aac001.longValue());
/* 196 */         proc.setString(2, jym);
/* 197 */         proc.execute();
/* 198 */         proc.close();
/* 199 */       } catch (SQLException e) {
/* 200 */         e.printStackTrace();
/*     */       } 
/*     */     } 
/* 203 */     return jym;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\personQueryInfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

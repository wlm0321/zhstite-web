/*     */ package WEB.com.insigma.siis.local.business.shujujiaohuan;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.shujujiaohuan.CompressBook;
/*     */ import com.insigma.siis.local.business.shujujiaohuan.Ftp;
/*     */ import com.insigma.siis.local.business.shujujiaohuan.Toxml;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Sr_detail_da_x;
/*     */ import com.insigma.siis.local.business.suburbiamgmt.entity.Sr_main_da_x;
/*     */ import java.io.BufferedWriter;
/*     */ import java.io.File;
/*     */ import java.io.FileNotFoundException;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.OutputStreamWriter;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ShujujiaohuanVS
/*     */   extends VSSupport
/*     */ {
/*     */   public static String shujujiaohuan(String aab301, String aab302, String aae042) throws Exception {
/*  42 */     Toxml bs = new Toxml();
/*     */ 
/*     */     
/*  45 */     SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmmss");
/*  46 */     String date = df.format(new Date());
/*     */     
/*  48 */     String m = "/home/weblogic/mzdata/1-db_jz-" + aab301 + "-" + aae042 + "-" + aab302 + "-" + date.substring(2);
/*  49 */     File file = new File(m);
/*  50 */     file.mkdirs();
/*     */ 
/*     */     
/*  53 */     HBSession session = HBUtil.getHBSession();
/*  54 */     String hql = "from Sr_main_da_x a where a.s_ny =" + aae042 + " and a.s_qxbm = " + aab301;
/*  55 */     Query query = session.createQuery(hql);
/*     */     
/*  57 */     List<Sr_main_da_x> lie = query.list();
/*     */     
/*  59 */     if (lie.isEmpty()) {
/*  60 */       throw new AppException("鏌ヤ笉鍒版暟鎹俊鎭?);
/*     */     }
/*     */     
/*  63 */     for (int i = 0; i < lie.size(); i++) {
/*     */       
/*  65 */       Sr_main_da_x sr_main_da_x = lie.get(i);
/*  66 */       String hql1 = "from Sr_detail_da_x a where a.s_ny =" + aae042 + " and a.old_fkid = :old_fkid";
/*  67 */       Query query1 = session.createQuery(hql1);
/*  68 */       query1.setString("old_fkid", sr_main_da_x.getOld_pkid());
/*  69 */       List<Sr_detail_da_x> lit = query1.list();
/*  70 */       if (lit.isEmpty()) {
/*  71 */         throw new AppException("鏌ヤ笉鍒版暟鎹俊鎭?);
/*     */       }
/*  73 */       String str1 = String.valueOf(m) + "//" + sr_main_da_x.getMsqrsfz() + ".xml";
/*  74 */       Boolean b = bs.loadXml(sr_main_da_x, lit, str1);
/*  75 */       if (!b.booleanValue()) {
/*  76 */         throw new AppException("xml鏂囦欢鐢熸垚澶辫触!");
/*     */       }
/*     */     } 
/*     */     
/*  80 */     CompressBook cb = new CompressBook();
/*  81 */     String str2 = String.valueOf(m) + ".zip";
/*  82 */     Boolean a = cb.yasuo(m, str2);
/*  83 */     if (!a.booleanValue()) {
/*  84 */       throw new AppException("鍘嬬缉澶辫触锛?);
/*     */     }
/*     */     
/*  87 */     Ftp fu = new Ftp();
/*     */ 
/*     */ 
/*     */     
/*  91 */     fu.connectServer("172.17.13.140", 5600, aab301, "1", "/accept");
/*     */     
/*  93 */     String localfile = str2;
/*  94 */     String remotefile = str2.substring(22);
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/*  99 */       fu.upload(localfile, remotefile);
/* 100 */     } catch (Exception e) {
/* 101 */       throw new AppException("涓婁紶鏂囦欢澶辫触锛?);
/*     */     } 
/*     */     
/* 104 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public static String createRemoteFile(String str, String eaz111) {
/* 110 */     String fileName = new String();
/* 111 */     fileName = String.valueOf(eaz111) + ".txt";
/*     */     try {
/* 113 */       File f = new File(fileName);
/* 114 */       if (!f.exists()) {
/* 115 */         f.createNewFile();
/*     */       }
/* 117 */       OutputStreamWriter write = new OutputStreamWriter(new FileOutputStream(f), "utf-8");
/* 118 */       BufferedWriter writer = new BufferedWriter(write);
/* 119 */       writer.write(str);
/* 120 */       writer.close();
/* 121 */       write.close();
/* 122 */     } catch (FileNotFoundException fileNotFoundException) {
/*     */     
/* 124 */     } catch (Exception e) {
/* 125 */       e.printStackTrace();
/*     */     } 
/* 127 */     return fileName;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\shujujiaohuan\ShujujiaohuanVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

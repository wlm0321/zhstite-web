/*     */ package WEB.com.insigma.siis.local.business.civilcheckmgmt.InterfaceData;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.civilmgmt.entity.Hk30;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.InterfaceData.InterfaceDataImportDTO;
/*     */ import com.insigma.siis.local.module.civilcheckmgmt.InterfaceData.InterfaceDataImportInfoDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.sql.Connection;
/*     */ import java.sql.PreparedStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.text.ParsePosition;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.Iterator;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class InterfaceDataImportBS
/*     */ {
/*     */   private InterfaceDataImportInfoDTO ImportInfodto;
/*     */   
/*     */   public InterfaceDataImportInfoDTO getImportInfodto() {
/*  30 */     return this.ImportInfodto;
/*     */   }
/*     */   
/*     */   public void setImportInfodto(InterfaceDataImportInfoDTO importInfodto) {
/*  34 */     this.ImportInfodto = importInfodto;
/*     */   }
/*     */   
/*     */   public Object save() throws AppException {
/*  38 */     Date date = new Date();
/*  39 */     SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/*  40 */     String taday = df.format(Long.valueOf(date.getTime()));
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     for (InterfaceDataImportDTO dto : this.ImportInfodto.getItems()) {
/*     */       
/*  44 */       Long hkc198 = null;
/*  45 */       if (IsInHk29(dto.getAae135(), dto.getHkc199()) == null) {
/*  46 */         hkc198 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC198")));
/*  47 */         Long hkc001 = dto.getHkc001();
/*  48 */         String aae135 = dto.getAae135();
/*  49 */         Long hkc197 = Long.valueOf(0L);
/*  50 */         String hkc199 = dto.getHkc199();
/*  51 */         String sql_hk29 = "insert into hk29 (hkc198,hkc199,hkc197,hkc001,aae135) values('" + 
/*  52 */           hkc198 + "','" + hkc199 + "','" + hkc197 + "','" + hkc001 + "','" + aae135 + "')";
/*     */         
/*  54 */         PreparedStatement pstmt = null;
/*  55 */         Connection conn = sess.connection();
/*     */         try {
/*  57 */           pstmt = conn.prepareStatement(sql_hk29);
/*  58 */           pstmt.execute();
/*  59 */         } catch (SQLException e) {
/*  60 */           throw new AppException(e.getMessage());
/*     */         } finally {
/*     */           try {
/*  63 */             if (pstmt != null) {
/*  64 */               pstmt.close();
/*     */             }
/*  66 */           } catch (Exception exception) {}
/*     */         }
/*     */       
/*     */       } else {
/*     */         
/*  71 */         hkc198 = IsInHk29(dto.getAae135(), dto.getHkc199());
/*     */       } 
/*  73 */       Hk30 hk30 = new Hk30();
/*  74 */       CopyIgnoreProperty.copy(dto, hk30);
/*  75 */       Long hkc330 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_HKC330")));
/*     */       
/*  77 */       ParsePosition pos = new ParsePosition(0);
/*  78 */       Date aae217 = df.parse(taday, pos);
/*  79 */       String aae100 = "1";
/*  80 */       hk30.setAae217(aae217);
/*  81 */       hk30.setAae100(aae100);
/*  82 */       hk30.setHkc330(hkc330);
/*  83 */       hk30.setHkc198(hkc198);
/*  84 */       hk30.setHkc250("1");
/*  85 */       sess.save(hk30);
/*     */     } 
/*  87 */     return null;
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
/*     */ 
/*     */   
/*     */   public Long IsInHk29(String aae135, String hkc199) throws AppException {
/* 103 */     Long hkc198 = null;
/* 104 */     String sql = "select hkc198 ,hkc199 from hk29 where hkc199='" + hkc199 + "' and aae135='" + aae135 + "'";
/* 105 */     HBSession sess = HBUtil.getHBSession();
/* 106 */     SQLQuery sQLQuery = sess.createSQLQuery(sql);
/* 107 */     Iterator<Object[]> ite = sQLQuery.list().iterator();
/* 108 */     if (ite.hasNext()) {
/* 109 */       while (ite.hasNext()) {
/* 110 */         Object[] obj = ite.next();
/* 111 */         if (obj[0] != null && !obj[0].equals("")) {
/* 112 */           hkc198 = Long.valueOf(Long.parseLong(obj[0].toString()));
/*     */         }
/*     */       } 
/*     */     }
/* 116 */     return hkc198;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civilcheckmgmt\InterfaceData\InterfaceDataImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kf25;
/*     */ import com.insigma.siis.local.module.medicalmgmt.yearclearverify.YearClearVerifyDTO;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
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
/*     */ public class YearClearVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(YearClearVerifyDTO dto) throws AppException {
/*  31 */     StringBuffer sql = new StringBuffer();
/*  32 */     sql.append("from Kf25 a,Kb01 b where a.aaz107 = b.aaz107  and a.aka018 in('2','3')  and a.eaz002 = '1' and b.akb022 = '1' ");
/*     */     
/*  34 */     if (dto.getEke108().equals("100")) {
/*  35 */       sql.append(" and a.eke108 in ('20','25','27') ");
/*     */     } else {
/*  37 */       sql.append(" and a.eke108='" + dto.getEke108() + "' ");
/*     */     } 
/*  39 */     if (dto.getAae030() != null && !dto.getAae030().equals("")) {
/*  40 */       sql.append(" and a.ake056 >= " + DateUtil.strDateToNum(dto.getAae030()));
/*     */     }
/*  42 */     if (dto.getAae031() != null && !dto.getAae031().equals("")) {
/*  43 */       sql.append(" and a.ake056 <= " + DateUtil.strDateToNum(dto.getAae031()));
/*     */     }
/*  45 */     if ("4".equals(dto.getAka018())) {
/*  46 */       sql.append(" and a.aka018 = '2' and a.aae016='0'");
/*     */     }
/*  48 */     if ("5".equals(dto.getAka018())) {
/*  49 */       sql.append(" and a.aka018 = '3' and a.aae016='1'");
/*     */     }
/*  51 */     if (dto.getAka028() != null && !dto.getAka028().equals("")) {
/*  52 */       sql.append(" and a.aka028 = " + dto.getAka028());
/*     */     }
/*  54 */     if (dto.getAaz107() != null && !dto.getAaz107().equals("")) {
/*  55 */       sql.append(" and a.aaz107 = " + dto.getAaz107());
/*     */     }
/*  57 */     if (dto.getEkf004() != null && !dto.getEkf004().equals("")) {
/*  58 */       sql.append(" and b.ekf004= " + dto.getEkf004() + " ");
/*     */     }
/*  60 */     HBSession sess = HBUtil.getHBSession();
/*  61 */     Query query = sess.createQuery(sql.toString());
/*  62 */     List<?> queryList = query.list();
/*  63 */     if (queryList.size() == 0) {
/*  64 */       return queryList;
/*     */     }
/*  66 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(YearClearVerifyDTO dto) throws Exception {
/*  75 */     StringBuffer sql = new StringBuffer();
/*  76 */     sql.append("from Kf25 a where a.aaz272 = " + dto.getAaz272());
/*  77 */     HBSession sess = HBUtil.getHBSession();
/*  78 */     Query query = sess.createQuery(sql.toString());
/*  79 */     List<Kf25> queryList = query.list();
/*  80 */     Kf25 kf25 = new Kf25();
/*  81 */     kf25 = queryList.get(0);
/*  82 */     kf25.setAka018("3");
/*  83 */     kf25.setAae016("1");
/*  84 */     kf25.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  85 */     kf25.setAae015(HBUtil.getSysdate());
/*     */     
/*  87 */     if (kf25.getAkc264().doubleValue() > 0.0D) {
/*     */       
/*  89 */       Long ead001 = null;
/*  90 */       Connection conn = HBUtil.getHBSession().connection();
/*     */ 
/*     */       
/*     */       try {
/*  94 */         CallableStatement proc = conn.prepareCall("{ call Sim_Medbigcare_Drgs.p_Monthverify_Yc(?,?,?,?) }");
/*  95 */         proc.setLong(1, kf25.getAaz272().longValue());
/*  96 */         proc.registerOutParameter(2, 12);
/*  97 */         proc.registerOutParameter(3, 4);
/*  98 */         proc.registerOutParameter(4, 12);
/*  99 */         proc.execute();
/* 100 */         Integer retcode = Integer.valueOf(proc.getInt(3));
/* 101 */         ead001 = Long.valueOf(proc.getLong(2));
/* 102 */         if (retcode.intValue() < 0) {
/* 103 */           throw new AppException(proc.getString(4));
/*     */         }
/* 105 */       } catch (SQLException e) {
/* 106 */         e.printStackTrace();
/*     */       } 
/*     */       
/* 109 */       kf25.setEad001(ead001);
/*     */     } 
/* 111 */     sess.update(kf25);
/* 112 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveNoPass(YearClearVerifyDTO dto) throws AppException {
/* 121 */     StringBuffer sql = new StringBuffer();
/* 122 */     sql.append("from Kf25 a where a.aaz272 = " + dto.getAaz272());
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     Query query = sess.createQuery(sql.toString());
/* 125 */     List<Kf25> queryList = query.list();
/* 126 */     Kf25 kf25 = new Kf25();
/* 127 */     kf25 = queryList.get(0);
/* 128 */     kf25.setAae016("2");
/* 129 */     kf25.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 130 */     kf25.setAae015(HBUtil.getSysdate());
/* 131 */     sess.update(kf25);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\YearClearVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.MedSubMaintainDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalmaintainmgmt.bs.MedSubMaintainQueryDTO;
/*     */ import java.util.List;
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
/*     */ public class MedSubMaintainBS
/*     */   extends BSSupport
/*     */ {
/*     */   public MedSubMaintainDTO medSubQuery1(MedSubMaintainQueryDTO msmqDTO) throws AppException {
/*  25 */     HBSession sess = HBUtil.getHBSession();
/*  26 */     String sql = "from Ka03 a,Ka23 b where a.aaz231=b.aaz231 ";
/*  27 */     if (!msmqDTO.getAke001_1().equals("")) {
/*  28 */       sql = String.valueOf(sql) + " and a.ake001='" + msmqDTO.getAke001_1() + "'";
/*     */     }
/*  30 */     if (!msmqDTO.getAke002_1().equals("")) {
/*  31 */       sql = String.valueOf(sql) + " and a.ake002 like '%" + msmqDTO.getAke002_1() + "%'";
/*     */     }
/*  33 */     if (!msmqDTO.getAka020_1().equals("")) {
/*  34 */       sql = String.valueOf(sql) + " and a.aka020 like '%" + msmqDTO.getAka020_1().toUpperCase() + "%'";
/*     */     }
/*  36 */     if (!msmqDTO.getAka021_1().equals("")) {
/*  37 */       sql = String.valueOf(sql) + " and a.aka021 like '%" + msmqDTO.getAka021_1().toUpperCase() + "%'";
/*     */     }
/*  39 */     sql = String.valueOf(sql) + " order by a.ake001";
/*  40 */     List<?> list1 = sess.createQuery(sql).list();
/*  41 */     if (list1.isEmpty()) {
/*  42 */       throw new AppException("娌℃湁鎵惧埌璁板綍!");
/*     */     }
/*  44 */     MedSubMaintainDTO msmDTO = new MedSubMaintainDTO();
/*  45 */     msmDTO.setList1(list1);
/*  46 */     return msmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedSubMaintainDTO medSubQuery2(MedSubMaintainQueryDTO msmqDTO) throws AppException {
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     String sql = "from Ka02 a,Ka23 b where a.aaz231=b.aaz231 ";
/*  57 */     if (!msmqDTO.getAke001_2().equals("")) {
/*  58 */       sql = String.valueOf(sql) + " and a.ake001='" + msmqDTO.getAke001_2() + "'";
/*     */     }
/*  60 */     if (!msmqDTO.getAke002_2().equals("")) {
/*  61 */       sql = String.valueOf(sql) + " and a.ake002 like '%" + msmqDTO.getAke002_2() + "%'";
/*     */     }
/*  63 */     if (!msmqDTO.getAka020_2().equals("")) {
/*  64 */       sql = String.valueOf(sql) + " and a.aka020 like '%" + msmqDTO.getAka020_2().toUpperCase() + "%'";
/*     */     }
/*  66 */     if (!msmqDTO.getAka021_2().equals("")) {
/*  67 */       sql = String.valueOf(sql) + " and a.aka021 like '%" + msmqDTO.getAka021_2().toUpperCase() + "%'";
/*     */     }
/*  69 */     sql = String.valueOf(sql) + " order by a.ake001";
/*  70 */     List<?> list2 = sess.createQuery(sql).list();
/*  71 */     if (list2.isEmpty()) {
/*  72 */       throw new AppException("娌℃湁鎵惧埌璁板綍!");
/*     */     }
/*  74 */     MedSubMaintainDTO msmDTO = new MedSubMaintainDTO();
/*  75 */     msmDTO.setList2(list2);
/*  76 */     return msmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedSubMaintainDTO medSubQuery3(MedSubMaintainQueryDTO msmqDTO) throws AppException {
/*  85 */     HBSession sess = HBUtil.getHBSession();
/*  86 */     String sql = "from Ka23 where aaz231<1000 ";
/*  87 */     List<?> list3 = sess.createQuery(sql).list();
/*  88 */     if (list3.isEmpty()) {
/*  89 */       throw new AppException("娌℃湁鎵惧埌璁板綍!");
/*     */     }
/*  91 */     MedSubMaintainDTO msmDTO = new MedSubMaintainDTO();
/*  92 */     msmDTO.setList3(list3);
/*  93 */     return msmDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(MedSubMaintainDTO msmDTO) throws AppException {
/* 101 */     HBSession session = HBUtil.getHBSession();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalmaintainmgmt\bs\MedSubMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

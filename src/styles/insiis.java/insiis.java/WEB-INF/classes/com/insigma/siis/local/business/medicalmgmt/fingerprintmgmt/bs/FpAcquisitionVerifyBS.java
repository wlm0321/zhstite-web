/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.FpAcquisitionVerifyDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.bs.QueryFingerAlterDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.fingerprintmgmt.entity.Kc11;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpenseverifymgmt.bs.MedDetListDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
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
/*     */ public class FpAcquisitionVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> applyQuery(QueryFingerAlterDTO qfadto) {
/*  27 */     StringBuffer sql = new StringBuffer();
/*  28 */     sql.append("select a.id.aac001,a.id.aac003,a.id.akc190,a.id.ake023,a.id.ekc004,a.id.aae030,a.id.ake020,a.id.ekc006,a.id.bdjg,a.id.eke067,a.id.eke068,a.id.eke069,a.id.aaz217,a.id.aaz107,a.id.ekz022,a.id.aae013,a.id.aae016 from VZyzwxx a where 1=1");
/*  29 */     if (qfadto.getAac001() != null && !qfadto.getAac001().equals("")) {
/*  30 */       sql.append(" and a.id.aac001 = " + qfadto.getAac001());
/*     */     }
/*  32 */     if (qfadto.getAaz107() != null && !qfadto.getAaz107().equals("")) {
/*  33 */       sql.append(" and a.id.aaz107 = " + qfadto.getAaz107());
/*     */     }
/*  35 */     if (qfadto.getAkc190() != null && !qfadto.getAkc190().equals("")) {
/*  36 */       sql.append(" and a.id.akc190 = '" + qfadto.getAkc190() + "'");
/*     */     }
/*  38 */     if (qfadto.getEke066() != null && !qfadto.getEke066().equals("")) {
/*  39 */       sql.append(" and a.id.bdjg = '" + qfadto.getEke066() + "'");
/*     */     }
/*  41 */     HBSession sess = HBUtil.getHBSession();
/*  42 */     Query query = sess.createQuery(sql.toString());
/*  43 */     List<?> queryList = query.list();
/*  44 */     return queryList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public MedDetListDTO queryItem(Long aaz217) {
/*  52 */     StringBuffer sql_yp = new StringBuffer();
/*  53 */     StringBuffer sql_zl = new StringBuffer();
/*  54 */     sql_yp.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210 from Kci4 a,Ka02 b where a.aaz231 = b.aaz231 and a.ake003 = '1'");
/*  55 */     sql_yp.append(" and a.aaz217 = " + aaz217);
/*  56 */     sql_zl.append("select a.eke057,b.ake001,b.ake002,a.aka067,a.aka068,a.akc226,a.aae019,a.aka069,a.akc228,a.aac001,a.aaz107,a.aaz216,a.aaz217,a.aaz213,a.aaz210 from Kci4 a,Ka03 b where a.aaz231 = b.aaz231 and (a.ake003 = '2' or a.ake003 = '3')");
/*  57 */     sql_zl.append(" and a.aaz217 = " + aaz217);
/*  58 */     HBSession sess = HBUtil.getHBSession();
/*  59 */     Query query_yp = sess.createQuery(sql_yp.toString());
/*  60 */     Query query_zl = sess.createQuery(sql_zl.toString());
/*  61 */     List<?> queryList_yp = query_yp.list();
/*  62 */     List<?> queryList_zl = query_zl.list();
/*  63 */     MedDetListDTO mdldto = new MedDetListDTO();
/*  64 */     mdldto.setQueryList_yp(queryList_yp);
/*  65 */     mdldto.setQueryList_zl(queryList_zl);
/*  66 */     return mdldto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long ekz022) throws AppException {
/*  74 */     HBSession sess = HBUtil.getHBSession();
/*  75 */     Kc11 kc11 = new Kc11();
/*  76 */     kc11 = (Kc11)sess.load(Kc11.class, ekz022);
/*  77 */     kc11.setAae016("1");
/*  78 */     kc11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  79 */     kc11.setAae015(HBUtil.getSysdate());
/*  80 */     sess.update(kc11);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unAudit(FpAcquisitionVerifyDTO favdto) throws AppException {
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     Kc11 kc11 = new Kc11();
/*  90 */     kc11 = (Kc11)sess.load(Kc11.class, favdto.getEkz022());
/*  91 */     kc11.setEke066(favdto.getEke066());
/*  92 */     kc11.setEke067(favdto.getEke067());
/*  93 */     kc11.setEke068(favdto.getEke068());
/*  94 */     kc11.setEke069(favdto.getEke069());
/*  95 */     kc11.setAae013(favdto.getAae013());
/*  96 */     kc11.setAae016("2");
/*  97 */     kc11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  98 */     kc11.setAae015(HBUtil.getSysdate());
/*  99 */     sess.update(kc11);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void addKc11(FpAcquisitionVerifyDTO favdto) throws AppException {
/* 107 */     HBSession sess = HBUtil.getHBSession();
/* 108 */     Kc11 kc11 = new Kc11();
/* 109 */     CopyIgnoreProperty.copy(favdto, kc11);
/* 110 */     kc11.setEkc006(new Long(0L));
/* 111 */     kc11.setEkz022(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ022"))));
/* 112 */     kc11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 113 */     kc11.setAae016("2");
/* 114 */     kc11.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 115 */     kc11.setAae015(HBUtil.getSysdate());
/* 116 */     kc11.setAae036(HBUtil.getSysdate());
/* 117 */     sess.save(kc11);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\fingerprintmgmt\bs\FpAcquisitionVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.CheckRegDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.TakemedicneabroadrecordDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc68;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.HashMap;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class TakemedicneabroadrecordBS extends BSSupport {
/*     */   private Long aaz308;
/*     */   private Long aaz267;
/*     */   
/*     */   public void doSave(TakemedicneabroadrecordDTO tmrdto) throws AppException {
/*  24 */     HBSession sess = HBUtil.getHBSession();
/*  25 */     this.aaz267 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ267")));
/*  26 */     String sql = "select count(*) from Kc41 a,Kc68 b where a.aaz267=b.aaz267 and a.aac001=" + tmrdto.getAac001() + " and a.aae030<=" + 
/*  27 */       tmrdto.getAae030().replaceAll("-", "").trim() + " and nvl(aae031,20991231)>=" + tmrdto.getAae030().replaceAll("-", "").trim();
/*  28 */     String count = sess.createSQLQuery(sql).uniqueResult().toString();
/*  29 */     if (!count.equals("0")) {
/*  30 */       throw new AppException("璇ヤ汉鍛樺湪璇ユ椂娈靛凡鏈夊嚭鍥藉甫鑽妗?);
/*     */     }
/*  32 */     Kc41 kc41 = new Kc41();
/*  33 */     HashMap<Object, Object> tmp = new HashMap<Object, Object>();
/*     */     try {
/*  35 */       tmp = MedicalCommonBS.getQualification1(tmrdto.getAac001(), 
/*  36 */           DateUtil.stringToDate(tmrdto.getAae030(), 
/*  37 */             "yyyy-MM-dd"));
/*  38 */     } catch (Exception e) {
/*  39 */       throw (AppException)e;
/*     */     } 
/*  41 */     kc41.setAae140((String)tmp.get(Integer.valueOf(1)));
/*  42 */     kc41.setEae020((String)tmp.get(Integer.valueOf(2)));
/*  43 */     tmrdto.setAae140(kc41.getAae140());
/*  44 */     tmrdto.setEae020(kc41.getEae020());
/*  45 */     CopyIgnoreProperty.copy(tmrdto, kc41);
/*  46 */     if (kc41.getAae031() == null) {
/*  47 */       kc41.setAae031(new Long(99999999L));
/*     */     }
/*  49 */     kc41.setAka083("46");
/*  50 */     kc41.setAaa027("330400");
/*  51 */     kc41.setAae127(new Long(
/*  52 */           DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  53 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  54 */     kc41.setAae036(HBUtil.getSysdate());
/*  55 */     kc41.setAae016("1");
/*  56 */     kc41.setEka010("0");
/*  57 */     kc41.setAka084("0");
/*  58 */     this.aaz308 = kc41.getAaz308();
/*  59 */     kc41.setAaz267(this.aaz267);
/*  60 */     kc41.setAaz308(tmrdto.getAaz308());
/*  61 */     kc41.setAaz002(tmrdto.getAaz002());
/*  62 */     sess.save(kc41);
/*     */     
/*  64 */     Kc68 kc68 = new Kc68();
/*  65 */     CopyIgnoreProperty.copy(tmrdto, kc68);
/*  66 */     kc68.setAaz267(this.aaz267);
/*  67 */     sess.save(kc68);
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void update(TakemedicneabroadrecordDTO tmrdto) throws AppException {
/*  73 */     HBSession sess = HBUtil.getHBSession();
/*  74 */     Kc41 kc41 = (Kc41)sess.createQuery("from Kc41 where aaz267=" + tmrdto.getAaz267()).uniqueResult();
/*  75 */     CopyIgnoreProperty.copy(tmrdto, kc41);
/*  76 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  77 */     kc41.setAae036(HBUtil.getSysdate());
/*  78 */     sess.update(kc41);
/*  79 */     Kc68 kc68 = (Kc68)sess.createQuery("from Kc68 where aaz267=" + tmrdto.getAaz267()).uniqueResult();
/*  80 */     CopyIgnoreProperty.copy(tmrdto, kc68);
/*  81 */     sess.update(kc68);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public TakemedicneabroadrecordDTO query(CheckRegDTO chrDTO) throws AppException {
/*  90 */     TakemedicneabroadrecordDTO outdto = new TakemedicneabroadrecordDTO();
/*     */     try {
/*  92 */       MedicalCommonBS.getQualification1(chrDTO.getAac001(), 
/*  93 */           HBUtil.getSysdate());
/*  94 */     } catch (Exception e) {
/*  95 */       if (e instanceof AppException) {
/*  96 */         outdto.setFlag("-1");
/*     */       }
/*     */     } 
/*     */     
/* 100 */     String sql = "from Kc41 a,Kc68 b where a.aaz267=b.aaz267 and a.aac001=" + chrDTO.getAac001();
/* 101 */     HBSession sess = HBUtil.getHBSession();
/* 102 */     Query query = sess.createQuery(sql);
/* 103 */     List<?> queryList = query.list();
/* 104 */     if (queryList.size() != 0)
/*     */     {
/* 106 */       outdto.setList(queryList);
/*     */     }
/* 108 */     return outdto;
/*     */   }
/*     */ 
/*     */   
/*     */   public void deleteinfo(TakemedicneabroadrecordDTO tmrdto) throws AppException {
/* 113 */     HBSession sess = HBUtil.getHBSession();
/* 114 */     Kc41 kc41 = (Kc41)sess.createQuery("from Kc41 where aaz267=" + tmrdto.getAaz267()).uniqueResult();
/* 115 */     kc41.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 116 */     kc41.setAae036(HBUtil.getSysdate());
/* 117 */     kc41.setAae016("2");
/* 118 */     sess.update(kc41);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\TakemedicneabroadrecordBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.common.bs.YearPolicyParaBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac43DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.ContrBaseAdjEventBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgPayBaseDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.OrgPerInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Aa06;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class OrgContrBaseAdjApplyBS extends BSSupport {
/*     */   public List<OrgPerInfoDTO> getPersonnelInsuranceInfo(Long aaz001) throws AppException {
/*  20 */     HBSession sess = HBUtil.getHBSession();
/*  21 */     Query queryAc20 = sess
/*  22 */       .createQuery("select a.aaz157, a.aac001, a.aae140, b.aac003, b.eac001, a.aae180, a.aab033 from Ac20 a, Ac01 b where a.aaz001=:aaz001 and a.aac031=:aac031 and a.aac001=b.aac001 and a.aae140 in ('10','11','20','22','23','30','40','50') order by b.aac003");
/*     */     
/*  24 */     queryAc20.setLong("aaz001", aaz001.longValue());
/*  25 */     queryAc20.setString("aac031", "1");
/*  26 */     List<OrgPerInfoDTO> list = new ArrayList<OrgPerInfoDTO>();
/*  27 */     Iterator<?> iterator = queryAc20.iterate();
/*     */     
/*  29 */     if (iterator.hasNext()) {
/*  30 */       while (iterator.hasNext()) {
/*  31 */         Object[] obj = (Object[])iterator.next();
/*  32 */         OrgPerInfoDTO dto = new OrgPerInfoDTO();
/*  33 */         dto.setAaz157((Long)obj[0]);
/*  34 */         dto.setAac001((Long)obj[1]);
/*  35 */         dto.setAae140((String)obj[2]);
/*  36 */         dto.setAac003((String)obj[3]);
/*  37 */         dto.setEac001((String)obj[4]);
/*  38 */         dto.setAae180((Double)obj[5]);
/*  39 */         dto.setAab033((String)obj[6]);
/*  40 */         list.add(dto);
/*     */       } 
/*     */     } else {
/*  43 */       throw new AppException("鏈壘鍒颁汉鍛樹俊鎭紒");
/*     */     } 
/*  45 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac43DTO> calculate(Long aaz001, Long aac001, Double aae180, String aae140, Long begin, Long end, String aab033) throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     Query queryAc43 = sess
/*  54 */       .createQuery("select a.aaz223 from Ac43 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae140=:aae140 and a.aae003>=:begin and a.aae003<=:end and a.aaa115 in ('1','8')");
/*     */     
/*  56 */     queryAc43.setLong("aaz001", aaz001.longValue());
/*  57 */     queryAc43.setLong("aac001", aac001.longValue());
/*  58 */     queryAc43.setString("aae140", aae140);
/*  59 */     queryAc43.setLong("begin", begin.longValue());
/*  60 */     queryAc43.setLong("end", end.longValue());
/*  61 */     List<Long> listAaz223 = queryAc43.list();
/*  62 */     if (listAaz223.size() <= 0) {
/*  63 */       return null;
/*     */     }
/*  65 */     String aaz223_s = "";
/*  66 */     for (Long i : listAaz223) {
/*  67 */       aaz223_s = String.valueOf(aaz223_s) + i.toString() + ",";
/*     */     }
/*  69 */     ContrBaseAdjEventBS bs = new ContrBaseAdjEventBS();
/*     */     
/*  71 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<OrgPayBaseDTO> getMax_Min(Long aaz001) throws AppException {
/*  76 */     HBSession sess = HBUtil.getHBSession();
/*  77 */     Query query = sess.createQuery("from Ab02 a where a.aaz001=:aaz001 and aab051='1'");
/*  78 */     query.setLong("aaz001", aaz001.longValue());
/*  79 */     List<Ab02> Ab02list = query.list();
/*  80 */     List<OrgPayBaseDTO> list = new ArrayList<OrgPayBaseDTO>();
/*  81 */     for (Ab02 i : Ab02list) {
/*  82 */       Query queryAa05 = sess.createQuery("select a.aaz136 from Aa05 a where a.aaz289=:aaz289 and aae100=:aae100");
/*  83 */       queryAa05.setLong("aaz289", i.getAaz289().longValue());
/*  84 */       queryAa05.setString("aae100", "1");
/*  85 */       List<Long> aaz136list = queryAa05.list();
/*  86 */       if (aaz136list.size() <= 0) {
/*  87 */         throw new AppException("鏈壘鍒拌鍗曚綅鐨勭即璐瑰熀鏁?);
/*     */       }
/*  89 */       if (aaz136list.get(0) == null || ((Long)aaz136list.get(0)).longValue() == 0L) {
/*  90 */         throw new AppException("缂磋垂鍩烘暟涓虹┖");
/*     */       }
/*  92 */       Aa06 aa06 = (Aa06)sess.load(Aa06.class, aaz136list.get(0));
/*  93 */       YearPolicyParaBS bs = new YearPolicyParaBS();
/*  94 */       SysCal syscal = new SysCal();
/*  95 */       Long aae003 = syscal.getOpym();
/*  96 */       OrgPayBaseDTO dto = new OrgPayBaseDTO();
/*  97 */       Double max = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa015(), aae003));
/*  98 */       Double min = Double.valueOf(bs.getYearPolicyPara(aa06.getEaa016(), aae003));
/*  99 */       dto.setAae140(i.getAae140());
/* 100 */       dto.setMax(max);
/* 101 */       dto.setMin(min);
/* 102 */       list.add(dto);
/*     */     } 
/* 104 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getOrgKind(Long aaz001) throws AppException {
/* 109 */     HBSession sess = HBUtil.getHBSession();
/* 110 */     Query query = sess.createQuery("select a.aab019 from Ab01 a where a.aaz001=:aaz001");
/* 111 */     query.setLong("aaz001", aaz001.longValue());
/* 112 */     List<String> list = query.list();
/* 113 */     if (list.size() <= 0) {
/* 114 */       throw new AppException("鏈壘鍒拌鍗曚綅鐨勫崟浣嶆€ц川锛?);
/*     */     }
/* 116 */     String aab019 = list.get(0);
/* 117 */     return aab019;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\OrgContrBaseAdjApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

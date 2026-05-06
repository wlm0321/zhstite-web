/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.injury.bs.ExaminationaidsDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc43;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class ExaminationaidsBS
/*     */   extends BSSupport {
/*     */   public List<?> queryTreatment(ExaminationaidsDTO vtdto) throws AppException {
/*  20 */     StringBuffer sql = new StringBuffer();
/*  21 */     StringBuffer sql1 = new StringBuffer();
/*  22 */     sql.append("select b.eac001,b.aac003,c.ake001,c.akc226,c.eke066 ,c.aae127 ,c.aaz107,a.aaz267,a.aaz308,c.akc030 ,c.eke072,c.aka121,c.aka120,c.aae127 ,to_char(d.eke130,'yyyymmdd') from Kc41 a,Ac01 b ,Kc43 c ,Kci2 d  where  a.aae140='30' and d.aaz217=c.aaz217 and c.aaz267=a.aaz267    and a.aac001=b.aac001    and a.aka083='42' ");
/*  23 */     sql1.append("select b.eac001,b.aac003,c.ake001,c.akc226,c.eke066 ,c.aae127 ,c.aaz107,a.aaz267,a.aaz308,c.akc030 ,c.eke072,c.aka121,c.aka120,c.aae127 ,to_char(d.eke130,'yyyymmdd') from Kc41 a,Ac01 b ,Kc43 c ,Kc29 d  where   a.aae140='30'  and  d.aaz217=c.aaz217 and c.aaz267=a.aaz267    and a.aac001=b.aac001    and a.aka083='42' ");
/*     */     
/*  25 */     if (vtdto.getAke010_str() != null && !vtdto.getAke010_str().equals("")) {
/*  26 */       Long ake010_str = DateUtil.strDateToNum1(vtdto.getAke010_str());
/*  27 */       sql.append(" and a.aae127 >= " + ake010_str);
/*  28 */       sql1.append(" and a.aae127 >= " + ake010_str);
/*     */     } 
/*  30 */     if (vtdto.getAke010_end() != null && !vtdto.getAke010_end().equals("")) {
/*  31 */       Long ake010_end = DateUtil.strDateToNum1(vtdto.getAke010_end());
/*  32 */       sql.append(" and a.aae127 <= " + ake010_end);
/*  33 */       sql1.append(" and a.aae127 <= " + ake010_end);
/*     */     } 
/*  35 */     if (vtdto.getAaz107() != null) {
/*  36 */       sql.append(" and c.aaz107=" + vtdto.getAaz107().toString());
/*  37 */       sql1.append(" and c.aaz107=" + vtdto.getAaz107().toString());
/*     */     } 
/*  39 */     sql.append(" and a.aae016='" + vtdto.getAae016() + "'");
/*  40 */     sql1.append(" and a.aae016='" + vtdto.getAae016() + "'");
/*  41 */     sql.append(" union all " + sql1);
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  44 */     List<?> queryList = sQLQuery.list();
/*  45 */     if (queryList.isEmpty()) {
/*  46 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*  48 */     List<ExaminationaidsDTO> dtolist = new ArrayList<ExaminationaidsDTO>();
/*  49 */     for (int i = 0; i < queryList.size(); i++) {
/*  50 */       ExaminationaidsDTO dto = new ExaminationaidsDTO();
/*  51 */       dto.setEac001((String)((Object[])queryList.get(i))[0]);
/*  52 */       dto.setAac003((String)((Object[])queryList.get(i))[1]);
/*  53 */       dto.setAke001((String)((Object[])queryList.get(i))[2]);
/*  54 */       ((BigDecimal)((Object[])queryList.get(i))[3]).doubleValue();
/*  55 */       dto.setAkc226(Double.valueOf(((BigDecimal)((Object[])queryList.get(i))[3]).doubleValue()));
/*  56 */       dto.setEke066(Double.valueOf(((BigDecimal)((Object[])queryList.get(i))[4]).doubleValue()));
/*  57 */       dto.setAae127(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[5]).longValue()));
/*  58 */       dto.setAaz107(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[6]).longValue()));
/*  59 */       dto.setAaz267(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[7]).longValue()));
/*  60 */       dto.setAaz308(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[8]).longValue()));
/*  61 */       dto.setAkc030((String)((Object[])queryList.get(i))[9]);
/*  62 */       dto.setEke072((String)((Object[])queryList.get(i))[10]);
/*  63 */       dto.setAka121((String)((Object[])queryList.get(i))[11]);
/*  64 */       dto.setAka120((String)((Object[])queryList.get(i))[12]);
/*  65 */       dto.setAae127(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[13]).longValue()));
/*  66 */       dto.setEke130((String)((Object[])queryList.get(i))[14]);
/*     */       
/*  68 */       String j = (String)sess.createQuery("select a.ake002 from Ka02 a  where a.ake001='" + dto.getAke001() + "'").uniqueResult();
/*  69 */       String s = (String)sess.createQuery("select a.ake002 from Ka03 a  where  a.ake001='" + dto.getAke001() + "'").uniqueResult();
/*  70 */       if (j != null) {
/*  71 */         dto.setAke002(j);
/*     */       } else {
/*  73 */         dto.setAke002(s);
/*     */       } 
/*  75 */       dtolist.add(dto);
/*  76 */     }  return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTreatment(long aaz267, Double eke066) throws AppException {
/*  86 */     Kc41 kc41 = new Kc41();
/*  87 */     HBSession sess = HBUtil.getHBSession();
/*  88 */     List<Kc41> Kc41List = sess.createQuery("from Kc41 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/*  89 */     kc41 = Kc41List.get(0);
/*  90 */     kc41.setAae016("1");
/*     */     
/*  92 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  93 */     kc41.setAae015(HBUtil.getSysdate());
/*  94 */     sess.update(kc41);
/*  95 */     List<Kc43> Kc43List = sess.createQuery("from Kc43 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/*  96 */     Kc43 kc43 = new Kc43();
/*  97 */     kc43 = Kc43List.get(0);
/*  98 */     kc43.setEke066(eke066);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unSaveTreatment(long aaz267) throws AppException {
/* 107 */     Kc41 kc41 = new Kc41();
/* 108 */     HBSession sess = HBUtil.getHBSession();
/* 109 */     List<Kc41> Kc41List = sess.createQuery("from Kc41 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/* 110 */     kc41 = Kc41List.get(0);
/* 111 */     kc41.setAae016("2");
/* 112 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 113 */     kc41.setAae015(HBUtil.getSysdate());
/* 114 */     sess.update(kc41);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\ExaminationaidsBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

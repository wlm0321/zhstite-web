/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.VerifyTreatmentDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc43;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ public class EspecialListRegVerifyBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> queryTreatment(VerifyTreatmentDTO vtdto) throws AppException {
/*  21 */     StringBuffer sql = new StringBuffer();
/*  22 */     StringBuffer sql1 = new StringBuffer();
/*  23 */     sql.append("select b.eac001,b.aac003,c.ake001,c.akc226,c.eke066 ,c.aae127 ,c.aaz107,a.aaz267,a.aaz308,c.akc030 ,c.eke072,c.aka121,c.aka120,c.aae127 ,to_char(d.eke130,'yyyymmdd'),c.ake005,a.aae014 from Kc41 a,Ac01 b ,Kc43 c ,Kci2 d  where  a.aae140='20' and d.aaz217=c.aaz217 and c.aaz267=a.aaz267    and a.aac001=b.aac001    and a.aka083='42' ");
/*  24 */     sql1.append("select b.eac001,b.aac003,c.ake001,c.akc226,c.eke066 ,c.aae127 ,c.aaz107,a.aaz267,a.aaz308,c.akc030 ,c.eke072,c.aka121,c.aka120,c.aae127 ,to_char(d.eke130,'yyyymmdd'),c.ake005,a.aae014  from Kc41 a,Ac01 b ,Kc43 c ,Kc29 d  where   a.aae140='20'  and  d.aaz217=c.aaz217 and c.aaz267=a.aaz267    and a.aac001=b.aac001    and a.aka083='42' ");
/*     */     
/*  26 */     if (vtdto.getAke010_str() != null && !vtdto.getAke010_str().equals("")) {
/*  27 */       Long ake010_str = DateUtil.strDateToNum1(vtdto.getAke010_str());
/*  28 */       sql.append(" and a.aae127 >= " + ake010_str);
/*  29 */       sql1.append(" and a.aae127 >= " + ake010_str);
/*     */     } 
/*  31 */     if (vtdto.getAke010_end() != null && !vtdto.getAke010_end().equals("")) {
/*  32 */       Long ake010_end = DateUtil.strDateToNum1(vtdto.getAke010_end());
/*  33 */       sql.append(" and a.aae127 <= " + ake010_end);
/*  34 */       sql1.append(" and a.aae127 <= " + ake010_end);
/*     */     } 
/*  36 */     if (vtdto.getAaz107() != null) {
/*  37 */       sql.append(" and c.aaz107=" + vtdto.getAaz107().toString());
/*  38 */       sql1.append(" and c.aaz107=" + vtdto.getAaz107().toString());
/*     */     } 
/*  40 */     sql.append(" and a.aae016='" + vtdto.getAae016() + "'");
/*  41 */     sql1.append(" and a.aae016='" + vtdto.getAae016() + "'");
/*  42 */     sql.append(" union all " + sql1);
/*  43 */     HBSession sess = HBUtil.getHBSession();
/*  44 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  45 */     List<?> queryList = sQLQuery.list();
/*  46 */     if (queryList.isEmpty()) {
/*  47 */       throw new AppException("鎵句笉鍒扮浉鍏宠褰?);
/*     */     }
/*  49 */     List<VerifyTreatmentDTO> dtolist = new ArrayList<VerifyTreatmentDTO>();
/*  50 */     for (int i = 0; i < queryList.size(); i++) {
/*  51 */       VerifyTreatmentDTO dto = new VerifyTreatmentDTO();
/*     */       
/*  53 */       dto.setEac001((String)((Object[])queryList.get(i))[0]);
/*  54 */       dto.setAac003((String)((Object[])queryList.get(i))[1]);
/*  55 */       dto.setAke001((String)((Object[])queryList.get(i))[2]);
/*     */ 
/*     */       
/*  58 */       ((BigDecimal)((Object[])queryList.get(i))[3]).doubleValue();
/*  59 */       dto.setAkc226(Double.valueOf(((BigDecimal)((Object[])queryList.get(i))[3]).doubleValue()));
/*  60 */       dto.setEke066(Double.valueOf(((BigDecimal)((Object[])queryList.get(i))[4]).doubleValue()));
/*     */       
/*  62 */       dto.setAae127(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[5]).longValue()));
/*  63 */       dto.setAaz107(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[6]).longValue()));
/*  64 */       dto.setAaz267(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[7]).longValue()));
/*  65 */       dto.setAaz308(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[8]).longValue()));
/*  66 */       dto.setAkc030((String)((Object[])queryList.get(i))[9]);
/*  67 */       dto.setEke072((String)((Object[])queryList.get(i))[10]);
/*  68 */       dto.setAka121((String)((Object[])queryList.get(i))[11]);
/*  69 */       dto.setAka120((String)((Object[])queryList.get(i))[12]);
/*  70 */       dto.setAae127(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[13]).longValue()));
/*  71 */       dto.setEke130((String)((Object[])queryList.get(i))[14]);
/*  72 */       dto.setAke005((String)((Object[])queryList.get(i))[15]);
/*  73 */       dto.setAae014((String)((Object[])queryList.get(i))[16]);
/*     */       
/*  75 */       String j = (String)sess.createQuery("select a.ake002 from Ka02 a  where a.ake001='" + dto.getAke001() + "'").uniqueResult();
/*  76 */       String s = (String)sess.createQuery("select a.ake002 from Ka03 a  where  a.ake001='" + dto.getAke001() + "'").uniqueResult();
/*  77 */       if (j != null) {
/*  78 */         dto.setAke002(j);
/*     */       } else {
/*  80 */         dto.setAke002(s);
/*     */       } 
/*  82 */       String d = "select a.ake006 from Ke12 a  where a.ake005='" + dto.getAke005() + "' and aae030<=" + dto.getAae127() + " and nvl(aae031, 99999999 )>=" + dto.getAae127() + " and aaz107=" + dto.getAaz107();
/*  83 */       d = (String)sess.createQuery(d).uniqueResult();
/*  84 */       if (d != null) {
/*  85 */         dto.setAke006(d);
/*     */       }
/*  87 */       dtolist.add(dto);
/*     */     } 
/*     */     
/*  90 */     return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTreatment(long aaz267, Double eke066) throws AppException {
/* 100 */     Kc41 kc41 = new Kc41();
/* 101 */     HBSession sess = HBUtil.getHBSession();
/* 102 */     List<Kc41> Kc41List = sess.createQuery("from Kc41 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/* 103 */     kc41 = Kc41List.get(0);
/* 104 */     kc41.setAae016("1");
/*     */     
/* 106 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 107 */     kc41.setAae015(HBUtil.getSysdate());
/* 108 */     sess.update(kc41);
/* 109 */     List<Kc43> Kc43List = sess.createQuery("from Kc43 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/* 110 */     Kc43 kc43 = new Kc43();
/* 111 */     kc43 = Kc43List.get(0);
/* 112 */     kc43.setEke066(eke066);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unSaveTreatment(long aaz267) throws AppException {
/* 121 */     Kc41 kc41 = new Kc41();
/* 122 */     HBSession sess = HBUtil.getHBSession();
/* 123 */     List<Kc41> Kc41List = sess.createQuery("from Kc41 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/* 124 */     kc41 = Kc41List.get(0);
/* 125 */     kc41.setAae016("2");
/* 126 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 127 */     kc41.setAae015(HBUtil.getSysdate());
/* 128 */     sess.update(kc41);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\EspecialListRegVerifyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

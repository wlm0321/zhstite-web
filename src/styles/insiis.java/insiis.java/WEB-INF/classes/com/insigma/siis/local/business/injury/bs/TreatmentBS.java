/*     */ package WEB.com.insigma.siis.local.business.injury.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.injury.bs.TreatmentDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class TreatmentBS
/*     */   extends BSSupport {
/*     */   public List<?> queryTreatment(TreatmentDTO vtdto) throws AppException {
/*  19 */     StringBuffer sql = new StringBuffer();
/*     */     
/*  21 */     sql.append("select a.aaz267,b.eac001,b.aac003,b.aac004,a.aae140,a.aka083,a.aae030,a.aae031,a.aae011,a.aae036,a.aae016 from Kc41 a,Ac01 b  where a.aac001=b.aac001 ");
/*  22 */     if (!vtdto.getEac001().equals("")) {
/*  23 */       sql.append(" and b.eac001='" + vtdto.getEac001().toString() + "'");
/*     */     }
/*  25 */     if (!vtdto.getAka083().equals("")) {
/*  26 */       sql.append(" and a.aka083='" + vtdto.getAka083().toString() + "'");
/*     */     }
/*     */     
/*  29 */     if (vtdto.getAke010_str() != null && !vtdto.getAke010_str().equals("")) {
/*  30 */       Long ake010_str = DateUtil.strDateToNum1(vtdto.getAke010_str());
/*  31 */       sql.append(" and a.aae127 >= " + ake010_str);
/*     */     } 
/*  33 */     if (vtdto.getAke010_end() != null && !vtdto.getAke010_end().equals("")) {
/*  34 */       Long ake010_end = DateUtil.strDateToNum1(vtdto.getAke010_end());
/*  35 */       sql.append(" and a.aae127 <= " + ake010_end);
/*     */     } 
/*  37 */     if (vtdto.getAac001() != null) {
/*  38 */       sql.append(" and a.aac001=" + vtdto.getAac001().toString());
/*     */     }
/*  40 */     sql.append(" and a.aae016='" + vtdto.getAae016() + "'");
/*     */     
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     Query query = sess.createQuery(sql.toString());
/*  44 */     System.out.println(query);
/*  45 */     List<?> queryList = query.list();
/*  46 */     List<TreatmentDTO> dtolist = new ArrayList<TreatmentDTO>();
/*  47 */     if (queryList.isEmpty()) {
/*  48 */       return dtolist;
/*     */     }
/*     */     
/*  51 */     for (int i = 0; i < queryList.size(); i++) {
/*  52 */       TreatmentDTO dto = new TreatmentDTO();
/*  53 */       dto.setAaz267((Long)((Object[])queryList.get(i))[0]);
/*  54 */       dto.setAka083((String)((Object[])queryList.get(i))[5]);
/*  55 */       if (dto.getAka083().equals("41")) {
/*  56 */         List<?> beizhu1 = sess.createQuery("select b.aae044,a.aka121 from Kc46 a,Kb01 b where a.aaz107=b.aaz107 and aaz267=" + dto.getAaz267()).list();
/*  57 */         dto.setBeizhu("鐢宠鍖婚櫌:" + ((Object[])beizhu1.get(0))[0] + ",鐤剧梾:" + ((Object[])beizhu1.get(0))[1]);
/*     */       } 
/*  59 */       if (dto.getAka083().equals("33")) {
/*  60 */         List<?> beizhu1 = sess.createQuery("select b.aae044,a.aka121 from Kc47 a,Kb01 b where a.aaz107=b.aaz107 and aaz267=" + dto.getAaz267()).list();
/*  61 */         dto.setBeizhu("灏辫瘖鍖婚櫌:" + ((Object[])beizhu1.get(0))[0] + ",瑙勫畾鐥?" + ((Object[])beizhu1.get(0))[1]);
/*     */       } 
/*  63 */       if (dto.getAka083().equals("32")) {
/*  64 */         List<?> beizhu1 = sess.createQuery("select a.akc172,b.aae044,a.aka121 from Kc42 a,Kb01 b where a.aaz286=b.aaz107 and aaz267=" + dto.getAaz267()).list();
/*  65 */         dto.setBeizhu("杞嚭鍖婚櫌:" + ((Object[])beizhu1.get(0))[0] + ",杞叆鍖婚櫌:" + ((Object[])beizhu1.get(0))[1] + ",鐤剧梾:" + ((Object[])beizhu1.get(0))[2]);
/*     */       } 
/*  67 */       dto.setEac001((String)((Object[])queryList.get(i))[1]);
/*  68 */       dto.setAac003((String)((Object[])queryList.get(i))[2]);
/*  69 */       dto.setAac004((String)((Object[])queryList.get(i))[3]);
/*  70 */       dto.setAae140((String)((Object[])queryList.get(i))[4]);
/*  71 */       dto.setAae030((Long)((Object[])queryList.get(i))[6]);
/*  72 */       dto.setAae031((Long)((Object[])queryList.get(i))[7]);
/*  73 */       dto.setOperatorname((String)((Object[])queryList.get(i))[8]);
/*  74 */       dto.setAae036((Date)((Object[])queryList.get(i))[9]);
/*  75 */       dto.setAae016((String)((Object[])queryList.get(i))[10]);
/*  76 */       dtolist.add(dto);
/*     */     } 
/*  78 */     return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTreatment(long aaz267) throws AppException {
/*  87 */     Kc41 kc41 = new Kc41();
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     List<Kc41> Kc41List = sess.createQuery("from Kc41 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/*  90 */     kc41 = Kc41List.get(0);
/*  91 */     kc41.setAae016("1");
/*  92 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  93 */     kc41.setAae015(HBUtil.getSysdate());
/*  94 */     sess.update(kc41);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unSaveTreatment(long aaz267) throws AppException {
/* 103 */     Kc41 kc41 = new Kc41();
/* 104 */     HBSession sess = HBUtil.getHBSession();
/* 105 */     List<Kc41> Kc41List = sess.createQuery("from Kc41 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/* 106 */     kc41 = Kc41List.get(0);
/* 107 */     kc41.setAae016("2");
/* 108 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 109 */     kc41.setAae015(HBUtil.getSysdate());
/* 110 */     sess.update(kc41);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\injury\bs\TreatmentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

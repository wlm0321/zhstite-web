/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.bs.VerifyTreatmentDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalbenefitapplymgmt.entity.Kc41;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class VerifyTreatmentBS
/*     */   extends BSSupport {
/*     */   public List<?> queryTreatment(VerifyTreatmentDTO vtdto) throws AppException {
/*  20 */     StringBuffer sql = new StringBuffer();
/*     */     
/*  22 */     sql.append("select a.aaz267,b.eac001,b.aac003,b.aac004,a.aae140,a.aka083,a.aae030,a.aae031, a.aae011,a.aae036,a.aae016,a.eae020,c.eae020,d.eae020 from Kc41 a,Ac01 b,Kc51 c,Kc51 d  where a.aac001=b.aac001 and a.aae140!='30' and eka010='1'  and c.aac001(+)=a.aac001 and c.aae030(+)<=a.aae030 and nvl(c.aae031,99999999)>=a.aae030  and d.aac001(+) = a.aac001 and d.aae030<=to_char(sysdate,'yyyymmdd') and nvl(d.aae031,99999999)>=to_char(sysdate,'yyyymmdd') ");
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  28 */     if (!vtdto.getEac001().equals("")) {
/*  29 */       sql.append(" and b.eac001='" + vtdto.getEac001().toString() + "'");
/*     */     }
/*  31 */     if (!vtdto.getAka083().equals("")) {
/*  32 */       sql.append(" and a.aka083='" + vtdto.getAka083().toString() + "'");
/*     */     }
/*  34 */     if (vtdto.getAke010_str() != null && !vtdto.getAke010_str().equals("")) {
/*  35 */       Long ake010_str = DateUtil.strDateToNum1(vtdto.getAke010_str());
/*  36 */       sql.append(" and a.aae127 >= " + ake010_str);
/*     */     } 
/*  38 */     if (vtdto.getAke010_end() != null && !vtdto.getAke010_end().equals("")) {
/*  39 */       Long ake010_end = DateUtil.strDateToNum1(vtdto.getAke010_end());
/*  40 */       sql.append(" and a.aae127 <= " + ake010_end);
/*     */     } 
/*  42 */     if (vtdto.getAac001() != null) {
/*  43 */       sql.append(" and a.aac001=" + vtdto.getAac001().toString());
/*     */     }
/*  45 */     sql.append(" and a.aae016='" + vtdto.getAae016() + "'");
/*     */     
/*  47 */     HBSession sess = HBUtil.getHBSession();
/*  48 */     Query query = sess.createQuery(sql.toString());
/*  49 */     List<?> queryList = query.list();
/*  50 */     List<VerifyTreatmentDTO> dtolist = new ArrayList<VerifyTreatmentDTO>();
/*  51 */     if (queryList.isEmpty()) {
/*  52 */       return dtolist;
/*     */     }
/*  54 */     String s = "";
/*  55 */     if (vtdto.getAaz107() != null && !vtdto.getAaz107().equals("")) {
/*  56 */       s = " and a.aaz107=" + vtdto.getAaz107() + " ";
/*     */     }
/*  58 */     for (int i = 0; i < queryList.size(); i++) {
/*  59 */       VerifyTreatmentDTO dto = new VerifyTreatmentDTO();
/*  60 */       dto.setAaz267((Long)((Object[])queryList.get(i))[0]);
/*  61 */       dto.setAka083((String)((Object[])queryList.get(i))[5]);
/*     */       
/*  63 */       if (dto.getAka083().equals("41")) {
/*  64 */         List<?> beizhu1 = sess.createQuery("select b.aae044,a.aka121 from Kc46 a,Kb01 b where a.aaz107=b.aaz107 and aaz267=" + dto.getAaz267() + s).list();
/*     */         
/*  66 */         if (beizhu1.size() > 0) {
/*  67 */           dto.setBeizhu("灏辫瘖鍖婚櫌:" + ((Object[])beizhu1.get(0))[0] + ",涓村簥璇婃柇:" + ((Object[])beizhu1.get(0))[1]);
/*     */         }
/*     */       } 
/*  70 */       if (dto.getAka083().equals("33")) {
/*     */         
/*  72 */         List<?> beizhu1 = sess.createQuery("select b.aae044,a.aka121 from Kc47 a,Kb01 b where a.aaz107=b.aaz107 and aaz267=" + dto.getAaz267() + s).list();
/*  73 */         if (beizhu1.size() > 0) {
/*  74 */           dto.setBeizhu("灏辫瘖鍖婚櫌:" + ((Object[])beizhu1.get(0))[0] + ",瑙勫畾鐥呭悕绉?" + ((Object[])beizhu1.get(0))[1]);
/*     */         }
/*     */       } 
/*  77 */       String s1 = "";
/*  78 */       if (dto.getAka083().equals("32")) {
/*  79 */         if (vtdto.getAaz107() != null && !vtdto.getAaz107().equals("")) {
/*  80 */           s1 = " and (  a.aaz286=" + vtdto.getAaz107() + " or a.aaz294=" + vtdto.getAaz107() + " )";
/*     */         }
/*  82 */         List<?> beizhu1 = sess.createQuery("select c.aae044,b.aae044,a.aka121 from Kc42 a,Kb01 b,Kb01 c  where a.aaz286=b.aaz107 and c.aaz107(+)=a.aaz294 and aaz267=" + 
/*  83 */             dto.getAaz267() + s1).list();
/*  84 */         if (beizhu1.size() > 0) {
/*  85 */           dto.setBeizhu("杞叆鍖婚櫌:" + ((Object[])beizhu1.get(0))[0] + ",杞嚭鍖婚櫌:" + ((Object[])beizhu1.get(0))[1] + ",涓村簥璇婃柇:" + ((Object[])beizhu1.get(0))[2]);
/*     */         }
/*     */       } 
/*     */       
/*  89 */       if (dto.getBeizhu() != null) {
/*  90 */         dto.setEac001((String)((Object[])queryList.get(i))[1]);
/*  91 */         dto.setAac003((String)((Object[])queryList.get(i))[2]);
/*  92 */         dto.setAac004((String)((Object[])queryList.get(i))[3]);
/*  93 */         dto.setAae140((String)((Object[])queryList.get(i))[4]);
/*  94 */         dto.setAae030((Long)((Object[])queryList.get(i))[6]);
/*  95 */         dto.setAae031((Long)((Object[])queryList.get(i))[7]);
/*  96 */         dto.setOperatorname((String)((Object[])queryList.get(i))[8]);
/*  97 */         dto.setAae036((Date)((Object[])queryList.get(i))[9]);
/*  98 */         dto.setAae016((String)((Object[])queryList.get(i))[10]);
/*  99 */         dto.setEae020((String)((Object[])queryList.get(i))[11]);
/* 100 */         dto.setEae0201((String)((Object[])queryList.get(i))[12]);
/* 101 */         dto.setEae0202((String)((Object[])queryList.get(i))[13]);
/* 102 */         dtolist.add(dto);
/*     */       } 
/*     */     } 
/*     */     
/* 106 */     return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveTreatment(long aaz267) throws AppException {
/* 115 */     Kc41 kc41 = new Kc41();
/* 116 */     HBSession sess = HBUtil.getHBSession();
/* 117 */     List<Kc41> Kc41List = sess.createQuery("from Kc41 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/* 118 */     kc41 = Kc41List.get(0);
/*     */     
/* 120 */     if (kc41.getAka083().equals("41")) {
/* 121 */       Long s = BusinessLogBS.initializeBusLog("K10012", "2");
/* 122 */       kc41.setAaz002(s);
/*     */     } 
/* 124 */     if (kc41.getAka083().equals("33")) {
/* 125 */       Long s = BusinessLogBS.initializeBusLog("K10011", "2");
/* 126 */       kc41.setAaz002(s);
/*     */     } 
/* 128 */     if (kc41.getAka083().equals("32")) {
/* 129 */       Long s = BusinessLogBS.initializeBusLog("K10014", "2");
/* 130 */       kc41.setAaz002(s);
/*     */     } 
/*     */ 
/*     */     
/* 134 */     kc41.setAae016("1");
/* 135 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 136 */     kc41.setAae015(HBUtil.getSysdate());
/* 137 */     sess.update(kc41);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void unSaveTreatment(long aaz267) throws AppException {
/* 146 */     Kc41 kc41 = new Kc41();
/* 147 */     HBSession sess = HBUtil.getHBSession();
/* 148 */     List<Kc41> Kc41List = sess.createQuery("from Kc41 where aaz267=:aaz267 ").setLong("aaz267", aaz267).list();
/* 149 */     kc41 = Kc41List.get(0);
/*     */     
/* 151 */     if (kc41.getAka083().equals("41")) {
/* 152 */       Long s = BusinessLogBS.initializeBusLog("K10012", "2");
/* 153 */       kc41.setAaz002(s);
/*     */     } 
/* 155 */     if (kc41.getAka083().equals("33")) {
/* 156 */       Long s = BusinessLogBS.initializeBusLog("K10011", "2");
/* 157 */       kc41.setAaz002(s);
/*     */     } 
/* 159 */     if (kc41.getAka083().equals("32")) {
/* 160 */       Long s = BusinessLogBS.initializeBusLog("K10014", "2");
/* 161 */       kc41.setAaz002(s);
/*     */     } 
/* 163 */     kc41.setAae016("2");
/* 164 */     kc41.setAae014(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 165 */     kc41.setAae015(HBUtil.getSysdate());
/* 166 */     sess.update(kc41);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalbenefitapplymgmt\bs\VerifyTreatmentBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

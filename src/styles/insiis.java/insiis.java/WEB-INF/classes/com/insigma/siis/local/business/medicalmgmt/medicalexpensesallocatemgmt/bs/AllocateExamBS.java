/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.bs.AllocateExamDTO;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kct1;
/*     */ import com.insigma.siis.local.business.medicalmgmt.medicalexpensesallocatemgmt.entity.Kct4;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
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
/*     */ public class AllocateExamBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<?> query(AllocateExamDTO aedto) throws AppException {
/*  31 */     List<AllocateExamDTO> return_List = new ArrayList<AllocateExamDTO>();
/*  32 */     StringBuffer sql = new StringBuffer();
/*  33 */     Long aae001 = aedto.getAae001();
/*  34 */     sql.append("select a.aaz107,c.aae044,count(a.ekz012) rc,b.ekz044,a.aae001 from Kct1 a,Kct2 b,Kb01 c");
/*  35 */     sql.append(" where 1=1 and aka018='0' and a.ekz033 = b.ekz033 and a.aaz107=c.aaz107");
/*  36 */     sql.append(" and a.aae001 = " + aae001);
/*  37 */     if (aedto.getAke010bg() != null && !aedto.getAke010bg().equals("")) {
/*  38 */       Long ake010bg = DateUtil.strDateToNum1(aedto.getAke010bg());
/*  39 */       sql.append(" and a.ake010 >= " + ake010bg);
/*     */     } 
/*  41 */     if (aedto.getAke010ed() != null && !aedto.getAke010ed().equals("")) {
/*  42 */       Long ake010ed = DateUtil.strDateToNum1(aedto.getAke010ed());
/*  43 */       sql.append(" and a.ake010 <= " + ake010ed);
/*     */     } 
/*  45 */     if (aedto.getAaz107() != null && !aedto.getAaz107().equals("")) {
/*  46 */       sql.append(" and a.aaz107 = " + aedto.getAaz107());
/*     */     }
/*  48 */     sql.append(" group by a.aaz107,c.aae044,b.ekz044,a.aae001");
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  51 */     List<?> queryList = sQLQuery.list();
/*  52 */     int size = queryList.size();
/*  53 */     for (int i = 0; i < size; i++) {
/*  54 */       AllocateExamDTO allmondto = new AllocateExamDTO();
/*  55 */       Long eke087 = Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[2]).longValue());
/*  56 */       Double eke090 = Double.valueOf(((BigDecimal)((Object[])queryList.get(i))[3]).doubleValue());
/*  57 */       allmondto.setAaz107(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[0]).longValue()));
/*  58 */       allmondto.setAae044((String)((Object[])queryList.get(i))[1]);
/*  59 */       allmondto.setEke087(eke087);
/*  60 */       allmondto.setEke090(eke090);
/*  61 */       allmondto.setEke088(Double.valueOf(eke087.longValue() * eke090.doubleValue()));
/*  62 */       allmondto.setAae001(Long.valueOf(((BigDecimal)((Object[])queryList.get(i))[4]).longValue()));
/*  63 */       return_List.add(allmondto);
/*     */     } 
/*  65 */     return return_List;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(AllocateExamDTO aedto) throws AppException {
/*  75 */     HBSession sess = HBUtil.getHBSession();
/*  76 */     Kct4 kct4 = new Kct4();
/*  77 */     kct4.setAaz002(aedto.getAaz002());
/*  78 */     kct4.setAaz308(aedto.getAaz308());
/*  79 */     kct4.setEkz036(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ036"))));
/*  80 */     kct4.setAaz107(aedto.getAaz107());
/*  81 */     kct4.setAae001(aedto.getAae001());
/*  82 */     kct4.setAae030(Long.valueOf(Long.parseLong(aedto.getAke010bg())));
/*  83 */     kct4.setAae031(Long.valueOf(Long.parseLong(aedto.getAke010ed())));
/*  84 */     kct4.setAae209(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyymm")));
/*  85 */     kct4.setAke056(new Long(DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd")));
/*  86 */     kct4.setEke087(aedto.getEke087());
/*  87 */     kct4.setEke088(aedto.getEke088());
/*  88 */     kct4.setEke089(aedto.getEke089());
/*  89 */     kct4.setEke090(aedto.getEke090());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  99 */     kct4.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 100 */     kct4.setAae036(HBUtil.getSysdate());
/* 101 */     kct4.setAae016("0");
/* 102 */     sess.save(kct4);
/*     */ 
/*     */ 
/*     */     
/* 106 */     StringBuffer sql = new StringBuffer();
/* 107 */     sql.append("from Kct1 a where 1=1 ");
/* 108 */     sql.append(" and a.aka018='0' and a.aae001=" + aedto.getAae001());
/* 109 */     sql.append(" and a.ake010>=" + aedto.getAke010bg());
/* 110 */     sql.append(" and a.ake010<=" + aedto.getAke010ed());
/* 111 */     sql.append(" and a.aaz107=" + aedto.getAaz107());
/* 112 */     HBSession sess1 = HBUtil.getHBSession();
/* 113 */     Query query = sess1.createQuery(sql.toString());
/* 114 */     List<Kct1> queryList = query.list();
/* 115 */     for (Kct1 kct1 : queryList) {
/* 116 */       kct1.setAka018("1");
/* 117 */       sess.update(kct1);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\medicalexpensesallocatemgmt\bs\AllocateExamBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

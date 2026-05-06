/*     */ package WEB.com.insigma.siis.local.business.civiladmin.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.civiladmin.bs.CivilAdminDTO;
/*     */ import com.insigma.siis.local.business.civiladmin.entity.Kc61;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.entity.Kc40;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class CivilAuditBS
/*     */ {
/*     */   public List<CivilAdminDTO> getInfoForAudit(String aac001, String aae030, String aae100) throws AppException {
/*  30 */     HBSession session = HBUtil.getHBSession();
/*  31 */     List<CivilAdminDTO> list = new ArrayList<CivilAdminDTO>();
/*  32 */     CommonQueryBS query = new CommonQueryBS();
/*  33 */     query.setConnection(session.connection());
/*  34 */     String sql1 = "select a.aac003,a.aae135,b.ekz004,b.aac001,b.akc021,b.aae030,b.eae020,b.aae100,b.aae036 from  ac01 a,kc61 b where a.aac001=b.aac001 and b.aae100 in ('0','3')";
/*     */     
/*  36 */     if (aac001 != null && !aac001.toString().equalsIgnoreCase("")) {
/*  37 */       sql1 = String.valueOf(sql1) + " and b.aac001=" + aac001;
/*     */     }
/*  39 */     if (aae030 != null && !aae030.toString().equalsIgnoreCase("")) {
/*  40 */       sql1 = String.valueOf(sql1) + " and b.aae030=" + aae030;
/*     */     }
/*  42 */     if (aae100 != null && !aae100.toString().equalsIgnoreCase("")) {
/*  43 */       sql1 = String.valueOf(sql1) + " and b.aae100=" + aae100;
/*     */     }
/*  45 */     String sql = String.valueOf(sql1) + " order by b.aae036 desc";
/*  46 */     query.setQuerySQL(sql);
/*  47 */     Vector<?> vector = query.query();
/*  48 */     Iterator<?> iterator = vector.iterator();
/*  49 */     if (iterator.hasNext()) {
/*  50 */       while (iterator.hasNext()) {
/*  51 */         CivilAdminDTO dto = new CivilAdminDTO();
/*  52 */         HashMap tmp = (HashMap)iterator.next();
/*  53 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  54 */         list.add(dto);
/*     */       } 
/*     */     }
/*  57 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(List<CivilAdminDTO> dtolist) throws AppException {
/*  66 */     HBSession session = HBUtil.getHBSession();
/*  67 */     for (int i = 0; i < dtolist.size(); i++) {
/*  68 */       if (((CivilAdminDTO)dtolist.get(i)).getAae100().equalsIgnoreCase("3")) {
/*  69 */         Query kc61Query1 = session.createQuery("from Kc61 a where a.ekz004=:ekz004 and a.aae100='3'");
/*  70 */         kc61Query1.setLong("ekz004", ((CivilAdminDTO)dtolist.get(i)).getEkz004().longValue());
/*  71 */         List<Kc61> kc61list1 = kc61Query1.list();
/*  72 */         if (kc61list1.size() > 0) {
/*  73 */           Kc61 kc61 = kc61list1.get(0);
/*  74 */           kc61.setAae100("2");
/*  75 */           session.update(kc61);
/*     */         } 
/*     */       } else {
/*  78 */         Query kc61Query = session.createQuery("from Kc61 a where a.ekz004=:ekz004 and a.aae100='0'");
/*  79 */         kc61Query.setLong("ekz004", ((CivilAdminDTO)dtolist.get(i)).getEkz004().longValue());
/*  80 */         List<Kc61> kc61list = kc61Query.list();
/*  81 */         if (kc61list.size() > 0) {
/*  82 */           Kc61 kc61 = kc61list.get(0);
/*  83 */           kc61.setAae100("1");
/*  84 */           session.update(kc61);
/*  85 */           MedicalCommonBS bs = new MedicalCommonBS();
/*  86 */           Long aae001 = MedicalCommonBS.getMedND(DateUtil.sysDateToNum());
/*  87 */           Query kc40query = session.createQuery("from Kc40 a where a.aac001=:aac001 and a.aae001=:aae001 and a.aka037='601'");
/*  88 */           kc40query.setLong("aac001", kc61.getAac001().longValue());
/*  89 */           kc40query.setLong("aae001", aae001.longValue());
/*  90 */           List<Kc40> kc40list = kc40query.list();
/*  91 */           if (kc40list.size() <= 0) {
/*  92 */             Query kc40query2 = session.createQuery("select distinct a.aaz159 from Kc40 a where a.aac001=" + kc61.getAac001() + " and a.aae001=" + aae001);
/*  93 */             List<?> kc40list2 = kc40query2.list();
/*  94 */             if (kc40list2.size() > 0)
/*  95 */               for (int j = 0; j < kc40list2.size(); j++) {
/*  96 */                 Long aaz159 = (Long)kc40list2.get(j);
/*  97 */                 Kc40 kc40 = new Kc40();
/*  98 */                 kc40.setAac001(kc61.getAac001());
/*  99 */                 kc40.setAae001(aae001);
/* 100 */                 kc40.setAaz159(aaz159);
/* 101 */                 kc40.setAaz193(Long.valueOf(HBUtil.getSequence("SQ_AAZ193")));
/*     */ 
/*     */                 
/* 104 */                 session.save(kc40);
/* 105 */                 Kc40 kc40new = new Kc40();
/* 106 */                 kc40new.setAac001(kc61.getAac001());
/* 107 */                 kc40new.setAae001(aae001);
/* 108 */                 kc40new.setAaz159(aaz159);
/* 109 */                 kc40new.setAaz193(Long.valueOf(HBUtil.getSequence("SQ_AAZ193")));
/*     */ 
/*     */                 
/* 112 */                 session.save(kc40new);
/*     */               }  
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\civiladmin\bs\CivilAuditBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

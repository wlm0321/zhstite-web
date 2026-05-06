/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.comm.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchInsureAndTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.BatchTerminateDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.entity.Batchcheck;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.module.fundcollection.paymentwageimport.PaymentWageImportDTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.HashMap;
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
/*     */ 
/*     */ public class BatchCheckBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static <entityName> void save(Object obj1, Class<entityName> entity) throws AppException {
/*  33 */     HBSession sess = HBUtil.getHBSession();
/*     */     try {
/*  35 */       entityName toObj = entity.newInstance();
/*  36 */       CopyIgnoreProperty.copy(obj1, toObj);
/*  37 */       sess.save(toObj);
/*  38 */       sess.flush();
/*  39 */     } catch (Exception e) {
/*  40 */       throw new AppException("淇濆瓨鏁版嵁鍑洪敊", e);
/*     */     } 
/*     */   }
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
/*     */   public static List<BatchInsureAndTerminateDTO> PersonBatchImportCheck(List<BatchInsureAndTerminateDTO> batchList, Long sno) throws AppException {
/*  54 */     String sql = "select aae135 from batchcheck where sno=" + sno + " group by aae135 having count(aae135)>1";
/*  55 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  56 */     List<HashMap> hpLst2 = null;
/*  57 */     Long sno2 = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/*  58 */     for (int i = 0; i < hpLst.size(); i++) {
/*  59 */       HashMap hp = hpLst.get(i);
/*  60 */       String aae135 = hp.get("aae135").toString();
/*  61 */       sql = "select checkid from batchcheck where aae135='" + aae135 + "' and sno=" + sno + " order by checkid desc";
/*  62 */       hpLst2 = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*     */       try {
/*  64 */         for (int k = 0; k < hpLst2.size() - 1; k++) {
/*  65 */           HashMap hp2 = hpLst2.get(k);
/*  66 */           Batchcheck check = new Batchcheck();
/*  67 */           check.setSno(sno2);
/*  68 */           check.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/*  69 */           check.setCheckid(Long.valueOf(hp2.get("checkid").toString()));
/*  70 */           save(check, Batchcheck.class);
/*     */         } 
/*  72 */       } catch (Exception e) {
/*  73 */         sql = "delete from batchcheck where sno in (" + sno + "," + sno2 + ")";
/*  74 */         HBUtil.executeUpdate(sql);
/*  75 */         throw new AppException("鏍￠獙鍑洪敊", e);
/*     */       } 
/*     */     } 
/*  78 */     sql = "select checkid from batchcheck where  sno=" + sno2 + " order by checkid desc";
/*  79 */     List<HashMap> hpLst3 = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*  80 */     for (int j = 0; j < hpLst3.size(); j++) {
/*  81 */       HashMap hp = hpLst3.get(j);
/*  82 */       batchList.remove(Integer.parseInt(hp.get("checkid").toString()));
/*     */     } 
/*     */     
/*  85 */     sql = "delete from batchcheck where sno in (" + sno + "," + sno2 + ")";
/*  86 */     HBUtil.executeUpdate(sql);
/*  87 */     return batchList;
/*     */   }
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
/*     */   public static List<BatchTerminateDTO> OrgBatchImportCheck(List<BatchTerminateDTO> batchList, Long sno) throws AppException {
/* 100 */     String sql = "select aab030 from batchcheck where sno=" + sno + " group by aab030 having count(aab030)>1";
/* 101 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 102 */     List<HashMap> hpLst2 = null;
/* 103 */     Long sno2 = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 104 */     for (int i = 0; i < hpLst.size(); i++) {
/* 105 */       HashMap hp = hpLst.get(i);
/* 106 */       String aab030 = hp.get("aab030").toString();
/* 107 */       sql = "select checkid from batchcheck where aab030='" + aab030 + "' and sno=" + sno + " order by checkid desc";
/* 108 */       hpLst2 = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*     */       try {
/* 110 */         for (int k = 0; k < hpLst2.size() - 1; k++) {
/* 111 */           HashMap hp2 = hpLst2.get(k);
/* 112 */           Batchcheck check = new Batchcheck();
/* 113 */           check.setSno(sno2);
/* 114 */           check.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 115 */           check.setCheckid(Long.valueOf(hp2.get("checkid").toString()));
/* 116 */           save(check, Batchcheck.class);
/*     */         } 
/* 118 */       } catch (Exception e) {
/* 119 */         sql = "delete from batchcheck where sno in (" + sno + "," + sno2 + ")";
/* 120 */         HBUtil.executeUpdate(sql);
/* 121 */         throw new AppException("鏍￠獙鍑洪敊", e);
/*     */       } 
/*     */     } 
/* 124 */     sql = "select checkid from batchcheck where  sno=" + sno2 + " order by checkid desc";
/* 125 */     List<HashMap> hpLst3 = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 126 */     for (int j = 0; j < hpLst3.size(); j++) {
/* 127 */       HashMap hp = hpLst3.get(j);
/* 128 */       batchList.remove(Integer.parseInt(hp.get("checkid").toString()));
/*     */     } 
/*     */     
/* 131 */     sql = "delete from batchcheck where sno in (" + sno + "," + sno2 + ")";
/* 132 */     HBUtil.executeUpdate(sql);
/* 133 */     return batchList;
/*     */   }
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
/*     */   public static List<PaymentWageImportDTO> PaymentBatchImportCheck(List<PaymentWageImportDTO> batchList, Long sno) throws AppException {
/* 146 */     String sql = "select aac001 from batchcheck where sno=" + sno + " group by aac001 having count(aac001)>1";
/* 147 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 148 */     List<HashMap> hpLst2 = null;
/* 149 */     Long sno2 = Long.valueOf(HBUtil.getSequence("SQ_SNO"));
/* 150 */     for (int i = 0; i < hpLst.size(); i++) {
/* 151 */       HashMap hp = hpLst.get(i);
/* 152 */       String aac001 = hp.get("aac001").toString();
/* 153 */       sql = "select checkid from batchcheck where aac001='" + aac001 + "' and sno=" + sno + " order by checkid desc";
/* 154 */       hpLst2 = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*     */       try {
/* 156 */         for (int k = 0; k < hpLst2.size() - 1; k++) {
/* 157 */           HashMap hp2 = hpLst2.get(k);
/* 158 */           Batchcheck check = new Batchcheck();
/* 159 */           check.setSno(sno2);
/* 160 */           check.setId(Long.valueOf(HBUtil.getSequence("SQ_BATCHCHECKID")));
/* 161 */           check.setCheckid(Long.valueOf(hp2.get("checkid").toString()));
/* 162 */           save(check, Batchcheck.class);
/*     */         } 
/* 164 */       } catch (Exception e) {
/* 165 */         sql = "delete from batchcheck where sno in (" + sno + "," + sno2 + ")";
/* 166 */         HBUtil.executeUpdate(sql);
/* 167 */         throw new AppException("鏍￠獙鍑洪敊", e);
/*     */       } 
/*     */     } 
/* 170 */     sql = "select checkid from batchcheck where  sno=" + sno2 + " order by checkid desc";
/* 171 */     List<HashMap> hpLst3 = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 172 */     for (int j = 0; j < hpLst3.size(); j++) {
/* 173 */       HashMap hp = hpLst3.get(j);
/* 174 */       batchList.remove(Integer.parseInt(hp.get("checkid").toString()));
/*     */     } 
/*     */     
/* 177 */     sql = "delete from batchcheck where sno in (" + sno + "," + sno2 + ")";
/* 178 */     HBUtil.executeUpdate(sql);
/* 179 */     return batchList;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac01 findPersonBasicInfo(String aae135, String aac003) throws AppException {
/* 191 */     String sql = "select * from Ac01 c where c.aae135='" + aae135 + "' and c.aac003='" + aac003 + "'";
/* 192 */     List<HashMap> hpLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/* 193 */     Ac01 ac01 = new Ac01();
/* 194 */     if (hpLst.size() > 0) {
/* 195 */       HashMap hp = hpLst.get(0);
/* 196 */       CopyEventBeanExtends.copyHashMap(hp, ac01);
/*     */     } 
/*     */     
/* 199 */     return ac01;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\comm\bs\BatchCheckBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

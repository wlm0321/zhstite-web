/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseexpensemgmt.entity.Kf10;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medicalinsurancePaymentImport.medicalinsurancePaymentImportDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medicalinsurancePaymentImport.medicalinsurancePaymentImportinfoDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Calendar;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class medicalinsurancePaymentImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<medicalinsurancePaymentImportinfoDTO> checkmedcainfo(List<medicalinsurancePaymentImportinfoDTO> items) throws AppException {
/*  25 */     HBSession session = HBUtil.getHBSession();
/*  26 */     for (medicalinsurancePaymentImportinfoDTO dto : items) {
/*  27 */       StringBuffer error = new StringBuffer();
/*     */       
/*  29 */       if (dto.getAaz107() == null || dto.getAaz107().equals("")) {
/*  30 */         error.append("鍖荤枟鏈烘瀯缂栫爜涓嶈兘涓虹┖");
/*  31 */         dto.setError(error.toString());
/*  32 */         dto.setFlag("0");
/*     */       
/*     */       }
/*     */       else {
/*     */ 
/*     */         
/*  38 */         String sql = " from Kf10 where aka016='0' and aaz107= " + 
/*  39 */           dto.getAaz107();
/*     */ 
/*     */ 
/*     */         
/*  43 */         List<Kf10> kf10lst = session.createQuery(sql).list();
/*  44 */         if (kf10lst.size() > 0) {
/*  45 */           error.append("璇ュ尰鐤楁満鏋勬湁鏈粨绠楃殑鎵ｆ鏁版嵁锛屼笉鍏佽鍐嶅鍏ワ紒");
/*  46 */           dto.setError(error.toString());
/*  47 */           dto.setFlag("0");
/*     */         } 
/*     */       } 
/*     */       
/*  51 */       if (dto.getAae044() == null || dto.getAae044().equals("")) {
/*  52 */         error.append("鍖荤枟鏈嶅姟鏈烘瀯鍚嶇О涓嶈兘涓虹┖");
/*  53 */         dto.setError(error.toString());
/*  54 */         dto.setFlag("0");
/*     */       } 
/*  56 */       if (dto.getEkb020() == null || dto.getEkb020().equals("")) {
/*  57 */         error.append("瀹℃牳鎵ｆ閲戦涓嶈兘涓虹┖");
/*  58 */         dto.setError(error.toString());
/*  59 */         dto.setFlag("0");
/*     */       } 
/*     */       
/*  62 */       if (dto.getAkb071() == null || dto.getAkb071().equals("")) {
/*  63 */         error.append("闃冲厜鍖讳繚瀹℃牳鎵ｆ閲戦涓嶈兘涓虹┖");
/*  64 */         dto.setError(error.toString());
/*  65 */         dto.setFlag("0");
/*     */       } 
/*     */       
/*  68 */       if (dto.getAkb070() == null || dto.getAkb070().equals("")) {
/*  69 */         error.append("璇氫俊閲戞墸娆鹃噾棰濅笉鑳戒负绌?);
/*  70 */         dto.setError(error.toString());
/*  71 */         dto.setFlag("0");
/*     */       } 
/*     */       
/*  74 */       if (dto.getEkb027() == null || dto.getEkb027().equals("")) {
/*  75 */         error.append("璋冩暣閲戦涓嶈兘涓虹┖");
/*  76 */         dto.setError(error.toString());
/*  77 */         dto.setFlag("0");
/*     */       } 
/*  79 */       if (dto.getAae002() == null || dto.getAae002().equals("")) {
/*  80 */         error.append("涓氬姟骞存湀涓嶈兘涓虹┖");
/*  81 */         dto.setError(error.toString());
/*  82 */         dto.setFlag("0");
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  87 */     return items;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save(medicalinsurancePaymentImportDTO info) throws AppException {
/*  93 */     HBSession session = HBUtil.getHBSession();
/*  94 */     for (medicalinsurancePaymentImportinfoDTO dto : info.getItems()) {
/*     */       
/*  96 */       Kf10 kf10 = new Kf10();
/*     */       
/*  98 */       CopyIgnoreProperty.copy(dto, kf10);
/*     */       
/* 100 */       kf10.setAaz273(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_Aaz273"))));
/* 101 */       kf10.setAaz107(dto.getAaz107());
/* 102 */       kf10.setAkb020(String.valueOf(dto.getAaz107()));
/* 103 */       kf10.setAae140("20");
/* 104 */       kf10.setEae020("20");
/* 105 */       kf10.setAaa027("0");
/* 106 */       SimpleDateFormat sf = new SimpleDateFormat("yyyyMM");
/* 107 */       kf10.setAae002(new Long(dto.getAae002().longValue()));
/* 108 */       Calendar calendar1 = Calendar.getInstance();
/* 109 */       SimpleDateFormat sf2 = new SimpleDateFormat("yyyyMMdd");
/* 110 */       calendar1.add(2, 0);
/* 111 */       calendar1.set(5, 1);
/* 112 */       kf10.setAae030(new Long(sf2.format(calendar1.getTime())));
/* 113 */       Calendar ca = Calendar.getInstance();
/* 114 */       ca.set(5, 
/* 115 */           ca.getActualMaximum(5));
/* 116 */       kf10.setAae031(new Long(sf2.format(ca.getTime())));
/* 117 */       kf10.setEkb020(dto.getEkb020());
/* 118 */       kf10.setAkb071(dto.getAkb071());
/* 119 */       kf10.setAkb070(dto.getAkb070());
/* 120 */       kf10.setEkb027(dto.getEkb027());
/* 121 */       kf10.setAka016("0");
/* 122 */       kf10.setAae100("1");
/* 123 */       kf10.setAae011(
/* 124 */           SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 125 */       kf10.setAae036(HBUtil.getSysdate());
/* 126 */       kf10.setAae013(dto.getAae013());
/* 127 */       session.save(kf10);
/*     */     } 
/*     */ 
/*     */     
/* 131 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseexpensemgmt\bs\medicalinsurancePaymentImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

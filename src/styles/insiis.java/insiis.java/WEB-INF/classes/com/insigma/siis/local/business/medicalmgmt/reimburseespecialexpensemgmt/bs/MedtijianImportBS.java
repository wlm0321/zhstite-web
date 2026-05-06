/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcid;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medtijianimport.MedtijianImportDTO;
/*     */ import com.insigma.siis.local.module.medicalmgmt.medtijianimport.MedtijianImportinfoDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MedtijianImportBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<MedtijianImportinfoDTO> checkmedinfo(Long eke054, List<MedtijianImportinfoDTO> items) throws AppException {
/*  25 */     HBSession session = HBUtil.getHBSession();
/*  26 */     for (MedtijianImportinfoDTO dto : items) {
/*  27 */       StringBuffer error = new StringBuffer();
/*     */       
/*  29 */       if (dto.getAac003() == null || dto.getAac003().equals("")) {
/*  30 */         error.append("濮撳悕涓嶈兘涓虹┖");
/*  31 */         dto.setError(error.toString());
/*  32 */         dto.setFlag("0");
/*     */       } 
/*     */       
/*  35 */       if (dto.getAae135() == null || dto.getAae135().equals("")) {
/*  36 */         error.append("韬唤璇佸彿涓嶈兘涓虹┖");
/*  37 */         dto.setError(error.toString());
/*  38 */         dto.setFlag("0");
/*     */       } 
/*     */       
/*  41 */       if (dto.getAac003() != null && !dto.getAac003().equals("") && 
/*  42 */         dto.getAae135() != null && !dto.getAae135().equals("")) {
/*  43 */         String sql = " from Ac01 where aac003='" + dto.getAac003() + 
/*  44 */           "' and aae135= '" + dto.getAae135() + "'";
/*  45 */         List<Ac01> ac01list = session.createQuery(sql).list();
/*  46 */         if (ac01list.size() == 0) {
/*  47 */           error.append("璇ヤ汉鍛樺湪绯荤粺涓笉瀛樺湪锛?);
/*  48 */           dto.setError(error.toString());
/*  49 */           dto.setFlag("0");
/*     */         } else {
/*  51 */           String sql1 = new String();
/*  52 */           Ac01 ac01 = ac01list.get(0);
/*  53 */           Long aac001 = ac01.getAac001();
/*  54 */           sql1 = "select min(aae140) aae140,akc021 from kc51 where aac001=" + 
/*  55 */             aac001 + 
/*  56 */             " and aae030 <= " + 
/*  57 */             eke054 + 
/*  58 */             "1231 and (aae031 >= " + 
/*  59 */             eke054 + 
/*  60 */             "1231 or aae031 is null) group by akc021";
/*  61 */           List<?> queryList = session.createSQLQuery(sql1).list();
/*  62 */           if (queryList.isEmpty()) {
/*  63 */             error.append("璇ヤ汉鍛? + eke054 + "骞村簳涓嶄韩鍙楀尰鐤楀緟閬?");
/*  64 */             dto.setError(error.toString());
/*  65 */             dto.setFlag("0");
/*     */           } 
/*     */         } 
/*     */       } 
/*     */ 
/*     */       
/*  71 */       if (dto.getEke083() == null || dto.getEke083().equals("")) {
/*  72 */         error.append("鍙戞斁閲戦涓嶈兘涓虹┖");
/*  73 */         dto.setError(error.toString());
/*  74 */         dto.setFlag("0");
/*     */       } 
/*     */     } 
/*     */     
/*  78 */     return items;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(MedtijianImportDTO bsdto) throws AppException {
/*  83 */     HBSession session = HBUtil.getHBSession();
/*  84 */     for (MedtijianImportinfoDTO dto : bsdto.getItems()) {
/*  85 */       HBSession sess = HBUtil.getHBSession();
/*     */       
/*  87 */       Kcid kcid = new Kcid();
/*     */       
/*  89 */       kcid.setAaz002(bsdto.getAaz002());
/*  90 */       kcid.setAaz308(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ308"))));
/*  91 */       kcid.setEkz031(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EKZ031"))));
/*     */       
/*  93 */       Query query = sess.createQuery("from Ac01 a where a.aac003='" + 
/*  94 */           dto.getAac003() + "' and a.aae135='" + dto.getAae135() + 
/*  95 */           "'");
/*  96 */       List<Ac01> ac01Lst = query.list();
/*  97 */       Ac01 ac01 = ac01Lst.get(0);
/*  98 */       Long aac001 = ac01.getAac001();
/*  99 */       Long eke054 = bsdto.getEke054();
/*     */       
/* 101 */       String sql = new String();
/* 102 */       sql = "select min(aae140) aae140,akc021 from kc51 where aac001=" + 
/* 103 */         aac001 + " and aae030 <= " + eke054 + 
/* 104 */         "1231 and (aae031 >= " + eke054 + 
/* 105 */         "1231 or aae031 is null) group by akc021";
/* 106 */       List<?> queryList = sess.createSQLQuery(sql).list();
/* 107 */       if (queryList.isEmpty()) {
/* 108 */         throw new AppException(String.valueOf(dto.getAac003()) + eke054 + 
/* 109 */             "骞村簳涓嶄韩鍙楀尰鐤楀緟閬?");
/*     */       }
/* 111 */       String aae140 = ((Object[])queryList.get(0))[0].toString();
/* 112 */       String akc021 = ((Object[])queryList.get(0))[1].toString();
/*     */       
/* 114 */       String sql1 = new String();
/* 115 */       sql1 = "select aaz001,aaz159 from ac20 where aac001=" + aac001 + 
/* 116 */         " and aae140='" + aae140 + "'";
/* 117 */       List<?> aaz001List = sess.createSQLQuery(sql1).list();
/* 118 */       if (aaz001List.isEmpty()) {
/* 119 */         sql1 = "select aaz001,aaz159 from ac25 where aac001=" + aac001 + 
/* 120 */           " and aae140='" + aae140 + "'";
/* 121 */         aaz001List = sess.createSQLQuery(sql1).list();
/*     */       } 
/* 123 */       Long aaz001 = Long.valueOf(Long.parseLong(((Object[])aaz001List.get(0))[0]
/* 124 */             .toString()));
/* 125 */       Long aaz159 = Long.valueOf(Long.parseLong(((Object[])aaz001List.get(0))[1]
/* 126 */             .toString()));
/*     */       
/* 128 */       kcid.setAaz159(aaz159);
/* 129 */       kcid.setAaa027("0");
/* 130 */       kcid.setEke054(eke054);
/* 131 */       kcid.setAaz001(aaz001);
/* 132 */       kcid.setAac001(aac001);
/* 133 */       kcid.setAkc021(akc021);
/* 134 */       kcid.setEke083(dto.getEke083());
/* 135 */       kcid.setEke084("1");
/* 136 */       kcid.setAae011(
/* 137 */           SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 138 */       kcid.setAae036(HBUtil.getSysdate());
/* 139 */       kcid.setEaz002("1");
/* 140 */       kcid.setEaz003(
/* 141 */           SysUtil.getCacheCurrentUser().getUser().getOperatorname());
/* 142 */       kcid.setEaz004(HBUtil.getSysdate());
/* 143 */       kcid.setAae016("0");
/* 144 */       kcid.setAae013(dto.getAae013());
/* 145 */       session.save(kcid);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\MedtijianImportBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

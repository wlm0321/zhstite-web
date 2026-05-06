/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.kinship.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.kinship.entity.Kd11;
/*     */ import com.insigma.siis.local.module.medicalmgmt.kinship.KinshipDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class KinshipBS
/*     */   extends VSSupport
/*     */ {
/*     */   public KinshipDTO queryBoundInfo(Long aac001, String aae100) throws AppException {
/*  23 */     HBSession sess = HBUtil.getHBSession();
/*  24 */     KinshipDTO dto = null;
/*  25 */     if (aac001 != null && !"".equals(aac001)) {
/*  26 */       String sql = new String();
/*  27 */       sql = "from Kd11 as a, Ac01 as b, Ac01 as c where a.aac001 = b.aac001  and a.aac002 = c.aac001 and a.aac001= " + 
/*  28 */         aac001 + " and aae100= " + aae100;
/*  29 */       List kd11 = sess.createQuery(sql).list();
/*  30 */       dto = new KinshipDTO();
/*  31 */       dto.setKd01(kd11);
/*     */     } 
/*  33 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public KinshipDTO queryBoundInfo1(Long aac002, String aae100) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     KinshipDTO dto = null;
/*  40 */     if (aac002 != null && !"".equals(aac002)) {
/*  41 */       String sql = new String();
/*  42 */       sql = "from Kd11 as a, Ac01 as b, Ac01 as c where a.aac001 = b.aac001  and a.aac002 = c.aac001 and a.aac002= " + 
/*  43 */         aac002 + " and aae100= " + aae100;
/*  44 */       List kd11 = sess.createQuery(sql).list();
/*  45 */       dto = new KinshipDTO();
/*  46 */       dto.setKd01(kd11);
/*     */     } 
/*  48 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Ac01 checkBeBoundPeople(Long aac001) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     Ac01 ac01 = null;
/*  55 */     if (aac001 != null && !"".equals(aac001)) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  61 */       String sql1 = "from Kc51 where aae140 in ('20','25') and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */         
/*  65 */         aac001;
/*  66 */       List kc51list = sess.createQuery(sql1).list();
/*  67 */       if (kc51list.size() > 0) {
/*  68 */         ac01 = sess.createQuery(" from Ac01 where aac001= " + aac001).list().get(0);
/*     */       } else {
/*  70 */         throw new AppException("璇ヨ璁ゅ畾浜烘病鏈夊尰淇濆緟閬囨垨寰呴亣涓嶆甯?");
/*     */       } 
/*     */     } 
/*  73 */     return ac01;
/*     */   }
/*     */ 
/*     */   
/*     */   public Ac01 checkBoundPeople(Long aac001, Long aac002) throws AppException {
/*  78 */     HBSession sess = HBUtil.getHBSession();
/*  79 */     Ac01 ac01 = null;
/*  80 */     if (aac001 != null && !"".equals(aac001) && aac002 != null && !"".equals(aac002)) {
/*  81 */       String sql = "from Kd11 where aae100 = '1' and aac001 = " + aac002 + 
/*  82 */         " and aac002 = " + aac001;
/*  83 */       List kd11list = sess.createQuery(sql).list();
/*  84 */       if (kd11list.size() > 0) {
/*  85 */         throw new AppException("璇ヨ瀹氫汉宸茬粡涓庤璁ゅ畾瀛樺湪璁ゅ畾鍏崇郴锛屼笉鍏佽浜ゅ弶璁ゅ畾!");
/*     */       }
/*     */     } 
/*  88 */     if (aac002 != null && !"".equals(aac002)) {
/*  89 */       String sql = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */         
/*  93 */         aac002;
/*  94 */       List kc51list = sess.createQuery(sql).list();
/*  95 */       if (kc51list.size() > 0) {
/*  96 */         ac01 = sess.createQuery(" from Ac01 where aac001= " + aac002).list().get(0);
/*     */       } else {
/*  98 */         throw new AppException("璇ヨ瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */       } 
/*     */     } 
/* 101 */     return ac01;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveAffirm(KinshipDTO dto) throws AppException {
/* 106 */     HBSession sess = HBUtil.getHBSession();
/* 107 */     Long aac001 = dto.getAac001();
/* 108 */     Long aac002 = dto.getAac002();
/* 109 */     String sql1 = "from Kc51 where aae140 in ('20','25') and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 113 */       aac001;
/* 114 */     List kc51list = sess.createQuery(sql1).list();
/* 115 */     if (kc51list.size() == 0) {
/* 116 */       throw new AppException("璇ヨ璁ゅ畾浜烘病鏈夊尰淇濆緟閬囨垨寰呴亣涓嶆甯?");
/*     */     }
/* 118 */     String sql2 = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 122 */       aac002;
/* 123 */     List kc51list2 = sess.createQuery(sql2).list();
/* 124 */     if (kc51list2.size() == 0) {
/* 125 */       throw new AppException("璇ヨ瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */     }
/* 127 */     String sql = "from Kd11 where aae100 = '1' and aac001 = " + aac001;
/* 128 */     List kd11list = sess.createQuery(sql).list();
/* 129 */     if (kd11list.size() > 0) {
/* 130 */       throw new AppException("璇ヨ璁ゅ畾浜哄凡瀛樺湪璁ゅ畾璁板綍锛屼笉鑳芥柊澧?);
/*     */     }
/* 132 */     Kd11 kd11 = new Kd11();
/* 133 */     kd11.setAaz221(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ221"))));
/* 134 */     kd11.setAac001(dto.getAac001());
/* 135 */     kd11.setAac002(dto.getAac002());
/* 136 */     kd11.setAae100("1");
/* 137 */     kd11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 138 */     kd11.setAae036(HBUtil.getSysdate());
/* 139 */     kd11.setAae013(dto.getAae013());
/* 140 */     kd11.setAaa170(dto.getAaa170());
/* 141 */     kd11.setAae005(dto.getAae005());
/* 142 */     sess.save(kd11);
/*     */ 
/*     */     
/* 145 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateAffirm(KinshipDTO dto) throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/* 152 */     Long aac001 = dto.getAac001();
/* 153 */     Long aac002 = dto.getAac002();
/* 154 */     String sql1 = "from Kc51 where aae140 in ('20','25') and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 158 */       aac001;
/* 159 */     List kc51list = sess.createQuery(sql1).list();
/* 160 */     if (kc51list.size() == 0) {
/* 161 */       throw new AppException("璇ヨ璁ゅ畾浜烘病鏈夊尰淇濆緟閬囨垨寰呴亣涓嶆甯?");
/*     */     }
/* 163 */     String sql2 = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 167 */       aac002;
/* 168 */     List kc51list2 = sess.createQuery(sql2).list();
/* 169 */     if (kc51list2.size() == 0) {
/* 170 */       throw new AppException("璇ヨ瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */     }
/* 172 */     String sql = "from Kd11 where aae100 = '1' and aac001 = " + aac001;
/* 173 */     List kd11list = sess.createQuery(sql).list();
/* 174 */     if (kd11list.size() > 0) {
/* 175 */       Kd11 kd11 = (Kd11)sess.createQuery("from Kd11 where aae100 = '1' and aac001 = " + 
/* 176 */           aac001).uniqueResult();
/* 177 */       kd11.setAac002(aac002);
/* 178 */       kd11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 179 */       kd11.setAae036(HBUtil.getSysdate());
/* 180 */       kd11.setAae013(dto.getAae013());
/* 181 */       kd11.setAaa170(dto.getAaa170());
/* 182 */       kd11.setAae005(dto.getAae005());
/* 183 */       sess.update(kd11);
/*     */     } else {
/* 185 */       throw new AppException("璇ヨ璁ゅ畾浜烘棤璁ゅ畾璁板綍锛屾棤娉曚慨鏀?);
/*     */     } 
/*     */     
/* 188 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelAffirm(KinshipDTO dto) throws AppException {
/* 194 */     HBSession sess = HBUtil.getHBSession();
/* 195 */     Long aac001 = dto.getAac001();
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 215 */     String sql = "from Kd11 where aae100 = '1' and aac001 = " + aac001;
/* 216 */     List kd11list = sess.createQuery(sql).list();
/* 217 */     if (kd11list.size() > 0) {
/* 218 */       Kd11 kd11 = (Kd11)sess.createQuery("from Kd11 where aae100 = '1' and aac001 = " + 
/* 219 */           aac001).uniqueResult();
/*     */       
/* 221 */       kd11.setAae100("0");
/* 222 */       kd11.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 223 */       kd11.setAae036(HBUtil.getSysdate());
/* 224 */       kd11.setAae013(dto.getAae013());
/* 225 */       kd11.setAaa170(dto.getAaa170());
/* 226 */       kd11.setAae005(dto.getAae005());
/* 227 */       sess.update(kd11);
/*     */     } else {
/* 229 */       throw new AppException("璇ヨ璁ゅ畾浜烘棤璁ゅ畾璁板綍锛屾棤娉曞彇娑?);
/*     */     } 
/*     */     
/* 232 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 238 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\kinship\bs\KinshipBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

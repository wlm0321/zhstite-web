/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.familyaccountaffirm.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.familyaccountaffirm.entity.Kd01;
/*     */ import com.insigma.siis.local.module.medicalmgmt.familyaccountaffirm.FamilyAccountAffirmDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ public class FamilyAccountAffirmBS
/*     */   extends VSSupport
/*     */ {
/*     */   public FamilyAccountAffirmDTO queryBoundInfo(Long aac001, String aae100) throws AppException {
/*  22 */     HBSession sess = HBUtil.getHBSession();
/*  23 */     FamilyAccountAffirmDTO dto = null;
/*  24 */     if (aac001 != null && !"".equals(aac001)) {
/*  25 */       String sql = new String();
/*  26 */       sql = "from Kd01 as a, Ac01 as b, Ac01 as c where a.aac001 = b.aac001  and a.aac002 = c.aac001 and a.aac001= " + 
/*  27 */         aac001 + " and aae100= " + aae100;
/*  28 */       List kd01 = sess.createQuery(sql).list();
/*  29 */       dto = new FamilyAccountAffirmDTO();
/*  30 */       dto.setKd01(kd01);
/*     */     } 
/*  32 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public FamilyAccountAffirmDTO queryBoundInfo2(Long aac001, String aae100, String aae016) throws AppException {
/*  37 */     HBSession sess = HBUtil.getHBSession();
/*  38 */     FamilyAccountAffirmDTO dto = null;
/*  39 */     if (aac001 != null && !"".equals(aac001)) {
/*  40 */       String sql = new String();
/*  41 */       sql = "from Kd01 as a, Ac01 as b, Ac01 as c where a.aac001 = b.aac001  and a.aac002 = c.aac001 and a.aac001= " + 
/*  42 */         aac001 + " and aae100= " + aae100 + 
/*  43 */         " and aae016='" + aae016 + "'";
/*  44 */       List kd01 = sess.createQuery(sql).list();
/*  45 */       dto = new FamilyAccountAffirmDTO();
/*  46 */       dto.setKd01(kd01);
/*     */     } 
/*  48 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public FamilyAccountAffirmDTO queryBoundInfo2verify(Long aac001) throws AppException {
/*  53 */     HBSession sess = HBUtil.getHBSession();
/*  54 */     FamilyAccountAffirmDTO dto = null;
/*  55 */     if (aac001 != null && !"".equals(aac001)) {
/*  56 */       String sql = new String();
/*  57 */       sql = "from Kd01 as a, Ac01 as b, Ac01 as c where a.aac001 = b.aac001  and a.aac002 = c.aac001 ";
/*     */       
/*  59 */       if (aac001 != null && aac001.longValue() != -1L) {
/*  60 */         sql = String.valueOf(sql) + " and a.aac001=" + aac001;
/*     */       }
/*  62 */       sql = String.valueOf(sql) + "  and aae016 in ('0','4','5')";
/*  63 */       List kd01 = sess.createQuery(sql).list();
/*  64 */       dto = new FamilyAccountAffirmDTO();
/*  65 */       dto.setKd01(kd01);
/*     */     } 
/*  67 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public FamilyAccountAffirmDTO queryBoundInfo1(Long aac002, String aae100) throws AppException {
/*  72 */     HBSession sess = HBUtil.getHBSession();
/*  73 */     FamilyAccountAffirmDTO dto = null;
/*  74 */     if (aac002 != null && !"".equals(aac002)) {
/*  75 */       String sql = new String();
/*  76 */       sql = "from Kd01 as a, Ac01 as b, Ac01 as c where a.aac001 = b.aac001  and a.aac002 = c.aac001 and a.aac002= " + 
/*  77 */         aac002 + " and aae100= " + aae100;
/*     */       
/*  79 */       List kd01 = sess.createQuery(sql).list();
/*  80 */       dto = new FamilyAccountAffirmDTO();
/*  81 */       dto.setKd01(kd01);
/*     */     } 
/*  83 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public Ac01 checkBeBoundPeople(Long aac001) throws AppException {
/*  88 */     HBSession sess = HBUtil.getHBSession();
/*  89 */     Ac01 ac01 = null;
/*  90 */     if (aac001 != null && !"".equals(aac001)) {
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  96 */       String sql1 = "from Kc51 where aae140 in ('20','25') and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */         
/* 100 */         aac001;
/* 101 */       List kc51list = sess.createQuery(sql1).list();
/* 102 */       if (kc51list.size() > 0) {
/* 103 */         ac01 = sess.createQuery(" from Ac01 where aac001= " + aac001).list().get(0);
/*     */       } else {
/* 105 */         throw new AppException("璇ヨ缁戝畾浜烘病鏈夊尰淇濆緟閬囨垨寰呴亣涓嶆甯?");
/*     */       } 
/*     */     } 
/* 108 */     return ac01;
/*     */   }
/*     */ 
/*     */   
/*     */   public Ac01 checkBoundPeople(Long aac001, Long aac002) throws AppException {
/* 113 */     HBSession sess = HBUtil.getHBSession();
/* 114 */     Ac01 ac01 = null;
/* 115 */     if (aac001 != null && !"".equals(aac001) && aac002 != null && !"".equals(aac002)) {
/* 116 */       String sql = "from Kd01 where aae100 = '1' and aac001 = " + aac002 + 
/* 117 */         " and aac002 = " + aac001;
/* 118 */       List kd01list = sess.createQuery(sql).list();
/* 119 */       if (kd01list.size() > 0) {
/* 120 */         throw new AppException("璇ョ粦瀹氫汉宸茬粡涓庤缁戝畾瀛樺湪缁戝畾鍏崇郴锛屼笉鍏佽浜ゅ弶缁戝畾!");
/*     */       }
/*     */     } 
/* 123 */     if (aac002 != null && !"".equals(aac002)) {
/* 124 */       String sql = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */         
/* 128 */         aac002;
/* 129 */       List kc51list = sess.createQuery(sql).list();
/* 130 */       if (kc51list.size() > 0) {
/* 131 */         ac01 = sess.createQuery(" from Ac01 where aac001= " + aac002).list().get(0);
/*     */       } else {
/* 133 */         throw new AppException("璇ョ粦瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */       } 
/*     */     } 
/* 136 */     return ac01;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveAffirm(FamilyAccountAffirmDTO dto) throws AppException {
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     Long aac001 = dto.getAac001();
/* 143 */     Long aac002 = dto.getAac002();
/* 144 */     String sql1 = "from Kc51 where aae140 in ('20','25') and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 148 */       aac001;
/* 149 */     List kc51list = sess.createQuery(sql1).list();
/* 150 */     if (kc51list.size() == 0) {
/* 151 */       throw new AppException("璇ヨ缁戝畾浜烘病鏈夊尰淇濆緟閬囨垨寰呴亣涓嶆甯?");
/*     */     }
/* 153 */     String sql2 = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 157 */       aac002;
/* 158 */     List kc51list2 = sess.createQuery(sql2).list();
/* 159 */     if (kc51list2.size() == 0) {
/* 160 */       throw new AppException("璇ョ粦瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */     }
/* 162 */     String sql = "from Kd01 where aae100 = '1' and aac001 = " + aac001;
/* 163 */     List kd01list = sess.createQuery(sql).list();
/* 164 */     if (kd01list.size() > 0) {
/* 165 */       throw new AppException("璇ヨ缁戝畾浜哄凡瀛樺湪缁戝畾璁板綍锛屼笉鑳芥柊澧?);
/*     */     }
/* 167 */     Kd01 kd01 = new Kd01();
/* 168 */     kd01.setAaz220(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ220"))));
/* 169 */     kd01.setAac001(dto.getAac001());
/* 170 */     kd01.setAac002(dto.getAac002());
/* 171 */     kd01.setAae100("0");
/* 172 */     kd01.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 173 */     kd01.setAae036(HBUtil.getSysdate());
/* 174 */     kd01.setAae013(dto.getAae013());
/* 175 */     kd01.setAaa170(dto.getAaa170());
/* 176 */     kd01.setAae005(dto.getAae005());
/* 177 */     kd01.setAae016("0");
/* 178 */     sess.save(kd01);
/*     */ 
/*     */     
/* 181 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateAffirm(FamilyAccountAffirmDTO dto) throws AppException {
/* 187 */     HBSession sess = HBUtil.getHBSession();
/* 188 */     Long aac001 = dto.getAac001();
/* 189 */     Long aac002 = dto.getAac002();
/* 190 */     String sql1 = "from Kc51 where aae140 in ('20','25') and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 194 */       aac001;
/* 195 */     List kc51list = sess.createQuery(sql1).list();
/* 196 */     if (kc51list.size() == 0) {
/* 197 */       throw new AppException("璇ヨ缁戝畾浜烘病鏈夊尰淇濆緟閬囨垨寰呴亣涓嶆甯?");
/*     */     }
/* 199 */     String sql2 = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 203 */       aac002;
/* 204 */     List kc51list2 = sess.createQuery(sql2).list();
/* 205 */     if (kc51list2.size() == 0) {
/* 206 */       throw new AppException("璇ョ粦瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */     }
/* 208 */     String sql = "from Kd01 where aae100 = '1' and aac001 = " + aac001;
/* 209 */     List kd01list = sess.createQuery(sql).list();
/* 210 */     if (kd01list.size() > 0) {
/* 211 */       Kd01 kd01 = (Kd01)sess.createQuery("from Kd01 where aae100 = '1' and aae016='1' and aac001 = " + 
/* 212 */           aac001).uniqueResult();
/* 213 */       Kd01 kd01_n = new Kd01();
/* 214 */       CopyIgnoreProperty.copy(kd01, kd01_n);
/*     */       
/* 216 */       kd01.setAae016("6");
/* 217 */       kd01.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 218 */       kd01.setAae036(HBUtil.getSysdate());
/* 219 */       sess.update(kd01);
/*     */       
/* 221 */       kd01_n.setAaz220(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ220"))));
/* 222 */       kd01_n.setAac002(aac002);
/* 223 */       kd01_n.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 224 */       kd01_n.setAae036(HBUtil.getSysdate());
/* 225 */       kd01_n.setAae013(dto.getAae013());
/* 226 */       kd01_n.setAaa170(dto.getAaa170());
/* 227 */       kd01_n.setAae005(dto.getAae005());
/* 228 */       kd01_n.setAae016("4");
/* 229 */       kd01_n.setAae100("0");
/* 230 */       sess.save(kd01_n);
/*     */     } else {
/* 232 */       throw new AppException("璇ヨ缁戝畾浜烘棤缁戝畾璁板綍锛屾棤娉曚慨鏀?);
/*     */     } 
/*     */     
/* 235 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelAffirm(FamilyAccountAffirmDTO dto) throws AppException {
/* 241 */     HBSession sess = HBUtil.getHBSession();
/* 242 */     Long aac001 = dto.getAac001();
/* 243 */     Long aaz220 = dto.getAaz220();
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
/* 263 */     String sql = "from Kd01 where aae100 = '1' and aaz220 = " + aaz220;
/* 264 */     List kd01list = sess.createQuery(sql).list();
/* 265 */     if (kd01list.size() > 0) {
/* 266 */       Kd01 kd01 = (Kd01)sess.createQuery("from Kd01 where aae100 = '1' and aaz220 = " + 
/* 267 */           aaz220).uniqueResult();
/*     */       
/* 269 */       kd01.setAae100("1");
/* 270 */       kd01.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 271 */       kd01.setAae036(HBUtil.getSysdate());
/* 272 */       kd01.setAae013(dto.getAae013());
/* 273 */       kd01.setAaa170(dto.getAaa170());
/* 274 */       kd01.setAae005(dto.getAae005());
/* 275 */       kd01.setAae016("5");
/* 276 */       sess.update(kd01);
/*     */     } else {
/* 278 */       throw new AppException("璇ヨ缁戝畾浜烘棤缁戝畾璁板綍锛屾棤娉曞彇娑?);
/*     */     } 
/*     */     
/* 281 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 287 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\familyaccountaffirm\bs\FamilyAccountAffirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

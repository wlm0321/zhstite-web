/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.remotefamilyaccountaffirm;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.medicalmgmt.remotefamilyaccountaffirm.entity.Kd02;
/*     */ import com.insigma.siis.local.module.medicalmgmt.remotefamilyaccountaffirm.RemoteFamilyAccountAffirmDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RemoteFamilyAccountAffirmBS
/*     */   extends VSSupport
/*     */ {
/*     */   public RemoteFamilyAccountAffirmDTO queryBoundInfo(String aae135, String aac003, String aae100) throws AppException {
/*  23 */     HBSession sess = HBUtil.getHBSession();
/*  24 */     RemoteFamilyAccountAffirmDTO dto = null;
/*  25 */     if (aae135 != null && !"".equals(aae135) && aac003 != null && !"".equals(aac003)) {
/*  26 */       String sql = new String();
/*  27 */       sql = "from Kd02 as a, Ac01 as c where  a.aac002 = c.aac001 and a.aac003= '" + 
/*  28 */         aac003 + "' and a.aae135='" + aae135 + "' and aae100= " + aae100;
/*  29 */       List kd02 = sess.createQuery(sql).list();
/*  30 */       dto = new RemoteFamilyAccountAffirmDTO();
/*  31 */       dto.setKd02(kd02);
/*     */     } 
/*  33 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public RemoteFamilyAccountAffirmDTO queryBoundInfo1verify(String aae135, String aac003) throws AppException {
/*  38 */     HBSession sess = HBUtil.getHBSession();
/*  39 */     RemoteFamilyAccountAffirmDTO dto = null;
/*     */     
/*  41 */     String sql = new String();
/*  42 */     sql = "from Kd02 as a, Ac01 as c where  a.aac002 = c.aac001 and a.aae016 in('0','4','5')";
/*     */     
/*  44 */     if (aae135 != null && !"".equals(aae135)) {
/*  45 */       sql = String.valueOf(sql) + " and a.aae135='" + aae135 + "' ";
/*     */     }
/*  47 */     if (aac003 != null && !"".equals(aac003)) {
/*  48 */       sql = String.valueOf(sql) + " and a.aac003='" + aac003 + "' ";
/*     */     }
/*  50 */     List kd02 = sess.createQuery(sql).list();
/*  51 */     dto = new RemoteFamilyAccountAffirmDTO();
/*  52 */     dto.setKd02(kd02);
/*     */     
/*  54 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public RemoteFamilyAccountAffirmDTO queryBoundInfo1(String aae135, String aac003, String aae100, String aae016) throws AppException {
/*  59 */     HBSession sess = HBUtil.getHBSession();
/*  60 */     RemoteFamilyAccountAffirmDTO dto = null;
/*  61 */     if (aae135 != null && !"".equals(aae135) && aac003 != null && !"".equals(aac003)) {
/*  62 */       String sql = new String();
/*  63 */       sql = "from Kd02 as a, Ac01 as c where  a.aac002 = c.aac001 and a.aac003= '" + 
/*  64 */         aac003 + "' and a.aae135='" + 
/*  65 */         aae135 + "' and aae100= " + aae100 + " and a.aae016 = '" + aae016 + "'";
/*  66 */       List kd02 = sess.createQuery(sql).list();
/*  67 */       dto = new RemoteFamilyAccountAffirmDTO();
/*  68 */       dto.setKd02(kd02);
/*     */     } 
/*  70 */     return dto;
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
/*     */   public Ac01 checkBoundPeople(String aae135, String aac003, Long aac002) throws AppException {
/* 100 */     HBSession sess = HBUtil.getHBSession();
/* 101 */     Ac01 ac01 = null;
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
/*     */     
/* 122 */     if (aac002 != null && !"".equals(aac002)) {
/* 123 */       String sql = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */         
/* 127 */         aac002;
/* 128 */       List kc51list = sess.createQuery(sql).list();
/* 129 */       if (kc51list.size() > 0) {
/* 130 */         ac01 = sess.createQuery(" from Ac01 where aac001= " + aac002).list().get(0);
/*     */       } else {
/* 132 */         throw new AppException("璇ョ粦瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */       } 
/*     */     } 
/* 135 */     return ac01;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveAffirm(RemoteFamilyAccountAffirmDTO dto) throws AppException {
/* 140 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 142 */     Long aac002 = dto.getAac002();
/* 143 */     String aac003 = dto.getAac003();
/* 144 */     String aae135 = dto.getAae135();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 154 */     String sql2 = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 158 */       aac002;
/* 159 */     List kc51list2 = sess.createQuery(sql2).list();
/* 160 */     if (kc51list2.size() == 0) {
/* 161 */       throw new AppException("璇ョ粦瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */     }
/* 163 */     String sql = "from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'";
/* 164 */     List kd02list = sess.createQuery(sql).list();
/* 165 */     if (kd02list.size() > 0) {
/* 166 */       throw new AppException("璇ヨ缁戝畾浜哄凡瀛樺湪缁戝畾璁板綍锛屼笉鑳芥柊澧?);
/*     */     }
/* 168 */     Kd02 kd02 = new Kd02();
/* 169 */     kd02.setAaz220(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ220"))));
/* 170 */     kd02.setAae135(dto.getAae135());
/* 171 */     kd02.setAac003(dto.getAac003());
/* 172 */     kd02.setAac002(dto.getAac002());
/* 173 */     kd02.setAae100("0");
/* 174 */     kd02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 175 */     kd02.setAae036(HBUtil.getSysdate());
/* 176 */     kd02.setAae013(dto.getAae013());
/* 177 */     kd02.setAaa170(dto.getAaa170());
/* 178 */     kd02.setAae005(dto.getAae005());
/* 179 */     kd02.setAae016("0");
/* 180 */     sess.save(kd02);
/*     */ 
/*     */     
/* 183 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateAffirm(RemoteFamilyAccountAffirmDTO dto) throws AppException {
/* 189 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 191 */     Long aac002 = dto.getAac002();
/* 192 */     String aac003 = dto.getAac003();
/* 193 */     String aae135 = dto.getAae135();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 203 */     String sql2 = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 207 */       aac002;
/* 208 */     List kc51list2 = sess.createQuery(sql2).list();
/* 209 */     if (kc51list2.size() == 0) {
/* 210 */       throw new AppException("璇ョ粦瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */     }
/* 212 */     String sql = "from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'";
/* 213 */     List kd02list = sess.createQuery(sql).list();
/* 214 */     if (kd02list.size() > 0) {
/* 215 */       Kd02 kd02 = (Kd02)sess.createQuery("from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'").uniqueResult();
/* 216 */       Kd02 kd02_n = new Kd02();
/* 217 */       CopyIgnoreProperty.copy(kd02, kd02_n);
/* 218 */       kd02.setAae016("6");
/* 219 */       sess.update(kd02);
/* 220 */       kd02_n.setAac002(aac002);
/* 221 */       kd02_n.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 222 */       kd02_n.setAaz220(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ220"))));
/* 223 */       kd02_n.setAae036(HBUtil.getSysdate());
/* 224 */       kd02_n.setAae013(dto.getAae013());
/* 225 */       kd02_n.setAaa170(dto.getAaa170());
/* 226 */       kd02_n.setAae005(dto.getAae005());
/* 227 */       kd02_n.setAae016("4");
/* 228 */       kd02_n.setAae100("0");
/* 229 */       sess.save(kd02_n);
/*     */     } else {
/* 231 */       throw new AppException("璇ヨ缁戝畾浜烘棤缁戝畾璁板綍锛屾棤娉曚慨鏀?);
/*     */     } 
/*     */     
/* 234 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelAffirm(RemoteFamilyAccountAffirmDTO dto) throws AppException {
/* 240 */     HBSession sess = HBUtil.getHBSession();
/* 241 */     String aac003 = dto.getAac003();
/* 242 */     String aae135 = dto.getAae135();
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
/* 262 */     String sql = "from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'";
/* 263 */     List kd02list = sess.createQuery(sql).list();
/* 264 */     if (kd02list.size() > 0) {
/* 265 */       Kd02 kd02 = (Kd02)sess.createQuery("from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'").uniqueResult();
/*     */       
/* 267 */       kd02.setAae100("1");
/* 268 */       kd02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 269 */       kd02.setAae036(HBUtil.getSysdate());
/* 270 */       kd02.setAae013(dto.getAae013());
/* 271 */       kd02.setAaa170(dto.getAaa170());
/* 272 */       kd02.setAae005(dto.getAae005());
/* 273 */       kd02.setAae016("5");
/* 274 */       sess.update(kd02);
/*     */     } else {
/* 276 */       throw new AppException("璇ヨ缁戝畾浜烘棤缁戝畾璁板綍锛屾棤娉曞彇娑?);
/*     */     } 
/*     */     
/* 279 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 285 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\remotefamilyaccountaffirm\RemoteFamilyAccountAffirmBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

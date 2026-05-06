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
/*     */ import com.insigma.siis.local.business.medicalmgmt.remotefamilyaccountaffirm.entity.Kd02;
/*     */ import com.insigma.siis.local.module.medicalmgmt.remotekinship.RemoteKinshipDTO;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.List;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class RemoteKinshipBS
/*     */   extends VSSupport
/*     */ {
/*     */   public RemoteKinshipDTO queryBoundInfo(String aae135, String aac003, String aae100) throws AppException {
/*  23 */     HBSession sess = HBUtil.getHBSession();
/*  24 */     RemoteKinshipDTO dto = null;
/*  25 */     if (aae135 != null && !"".equals(aae135) && aac003 != null && !"".equals(aac003)) {
/*  26 */       String sql = new String();
/*  27 */       sql = "from Kd02 as a, Ac01 as c where  a.aac002 = c.aac001 and a.aac003= '" + 
/*  28 */         aac003 + "' and a.aae135='" + aae135 + "' and aae100= " + aae100;
/*  29 */       List kd02 = sess.createQuery(sql).list();
/*  30 */       dto = new RemoteKinshipDTO();
/*  31 */       dto.setKd02(kd02);
/*     */     } 
/*  33 */     return dto;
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
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     Ac01 ac01 = null;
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
/*  85 */     if (aac002 != null && !"".equals(aac002)) {
/*  86 */       String sql = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */         
/*  90 */         aac002;
/*  91 */       List kc51list = sess.createQuery(sql).list();
/*  92 */       if (kc51list.size() > 0) {
/*  93 */         ac01 = sess.createQuery(" from Ac01 where aac001= " + aac002).list().get(0);
/*     */       } else {
/*  95 */         throw new AppException("璇ヨ瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */       } 
/*     */     } 
/*  98 */     return ac01;
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveAffirm(RemoteKinshipDTO dto) throws AppException {
/* 103 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 105 */     Long aac002 = dto.getAac002();
/* 106 */     String aac003 = dto.getAac003();
/* 107 */     String aae135 = dto.getAae135();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 117 */     String sql2 = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 121 */       aac002;
/* 122 */     List kc51list2 = sess.createQuery(sql2).list();
/* 123 */     if (kc51list2.size() == 0) {
/* 124 */       throw new AppException("璇ヨ瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */     }
/* 126 */     String sql = "from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'";
/* 127 */     List kd02list = sess.createQuery(sql).list();
/* 128 */     if (kd02list.size() > 0) {
/* 129 */       throw new AppException("璇ヨ璁ゅ畾浜哄凡瀛樺湪璁ゅ畾璁板綍锛屼笉鑳芥柊澧?);
/*     */     }
/* 131 */     Kd02 kd02 = new Kd02();
/* 132 */     kd02.setAaz220(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ220"))));
/* 133 */     kd02.setAae135(dto.getAae135());
/* 134 */     kd02.setAac003(dto.getAac003());
/* 135 */     kd02.setAac002(dto.getAac002());
/* 136 */     kd02.setAae100("1");
/* 137 */     kd02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 138 */     kd02.setAae036(HBUtil.getSysdate());
/* 139 */     kd02.setAae013(dto.getAae013());
/* 140 */     kd02.setAaa170(dto.getAaa170());
/* 141 */     kd02.setAae005(dto.getAae005());
/* 142 */     sess.save(kd02);
/*     */ 
/*     */     
/* 145 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateAffirm(RemoteKinshipDTO dto) throws AppException {
/* 151 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 153 */     Long aac002 = dto.getAac002();
/* 154 */     String aac003 = dto.getAac003();
/* 155 */     String aae135 = dto.getAae135();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 165 */     String sql2 = "from Kc51 where aae140 = '20' and akc021 <> '31'  and akc021 not like '4%'  and to_number(to_char(sysdate,'yyyyMMdd')) >= aae030  and (to_number(to_char(sysdate,'yyyyMMdd')) <= aae031 or aae031 is null) and aae100='1' and aac001 = " + 
/*     */ 
/*     */ 
/*     */       
/* 169 */       aac002;
/* 170 */     List kc51list2 = sess.createQuery(sql2).list();
/* 171 */     if (kc51list2.size() == 0) {
/* 172 */       throw new AppException("璇ヨ瀹氫汉娌℃湁鑱屽伐鍖讳繚寰呴亣鎴栧緟閬囦笉姝ｅ父!");
/*     */     }
/* 174 */     String sql = "from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'";
/* 175 */     List kd02list = sess.createQuery(sql).list();
/* 176 */     if (kd02list.size() > 0) {
/* 177 */       Kd02 kd02 = (Kd02)sess.createQuery("from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'").uniqueResult();
/* 178 */       kd02.setAac002(aac002);
/* 179 */       kd02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 180 */       kd02.setAae036(HBUtil.getSysdate());
/* 181 */       kd02.setAae013(dto.getAae013());
/* 182 */       kd02.setAaa170(dto.getAaa170());
/* 183 */       kd02.setAae005(dto.getAae005());
/* 184 */       sess.update(kd02);
/*     */     } else {
/* 186 */       throw new AppException("璇ヨ璁ゅ畾浜烘棤璁ゅ畾璁板綍锛屾棤娉曚慨鏀?);
/*     */     } 
/*     */     
/* 189 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void cancelAffirm(RemoteKinshipDTO dto) throws AppException {
/* 195 */     HBSession sess = HBUtil.getHBSession();
/* 196 */     String aac003 = dto.getAac003();
/* 197 */     String aae135 = dto.getAae135();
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
/* 217 */     String sql = "from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'";
/* 218 */     List kd02list = sess.createQuery(sql).list();
/* 219 */     if (kd02list.size() > 0) {
/* 220 */       Kd02 kd02 = (Kd02)sess.createQuery("from Kd02 where aae100 = '1' and aac003 = '" + aac003 + "' and aae135='" + aae135 + "'").uniqueResult();
/*     */       
/* 222 */       kd02.setAae100("0");
/* 223 */       kd02.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 224 */       kd02.setAae036(HBUtil.getSysdate());
/* 225 */       kd02.setAae013(dto.getAae013());
/* 226 */       kd02.setAaa170(dto.getAaa170());
/* 227 */       kd02.setAae005(dto.getAae005());
/* 228 */       sess.update(kd02);
/*     */     } else {
/* 230 */       throw new AppException("璇ヨ璁ゅ畾浜烘棤璁ゅ畾璁板綍锛屾棤娉曞彇娑?);
/*     */     } 
/*     */     
/* 233 */     AuditManager.addAudit(Long.valueOf(OpLogManager.getOpseno()));
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 239 */     BusinessLogBS.auditBusLog(aaz002, "1", "2");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\kinship\bs\RemoteKinshipBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

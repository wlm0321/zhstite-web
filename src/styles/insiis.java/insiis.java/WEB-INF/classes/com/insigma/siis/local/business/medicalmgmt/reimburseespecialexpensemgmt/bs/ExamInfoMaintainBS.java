/*     */ package WEB.com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Ac50;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc74;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kc77;
/*     */ import com.insigma.siis.local.business.medicalmgmt.reimburseespecialexpensemgmt.entity.Kcid;
/*     */ import com.insigma.siis.local.module.medicalmgmt.examinfomaintain.ExamInfoMaintainDTO;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
/*     */ import java.sql.SQLException;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ public class ExamInfoMaintainBS
/*     */   extends BSSupport
/*     */ {
/*     */   public String checkAae040(Long aac001, Long aae001, String aae040) throws AppException {
/*     */     String flag;
/*  27 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/*  29 */     if (aae040.equals("1")) {
/*  30 */       Query query = sess.createQuery("from Kcid where aac001=:aac001 and eke054=:aae001 and aae016 in ('0','1')");
/*  31 */       query.setLong("aac001", aac001.longValue());
/*  32 */       query.setLong("aae001", aae001.longValue());
/*  33 */       List<Kcid> kcidList = query.list();
/*  34 */       if (kcidList.size() > 0) {
/*  35 */         flag = "1";
/*     */       } else {
/*  37 */         flag = "0";
/*     */       } 
/*     */     } else {
/*  40 */       Query query = sess.createQuery("from Kc77 where aac001=:aac001 and aae001=:aae001 and aka077='0'");
/*  41 */       query.setLong("aac001", aac001.longValue());
/*  42 */       query.setLong("aae001", aae001.longValue());
/*  43 */       List<Kc77> kc77List = query.list();
/*  44 */       if (kc77List.size() > 0) {
/*  45 */         flag = "1";
/*     */       } else {
/*  47 */         flag = "0";
/*     */       } 
/*     */     } 
/*  50 */     return flag;
/*     */   }
/*     */ 
/*     */   
/*     */   public void goBack(ExamInfoMaintainDTO dto) throws AppException {
/*  55 */     HBSession sess = HBUtil.getHBSession();
/*  56 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */     
/*  58 */     if (dto.getAae040().equals("1")) {
/*  59 */       Query query = sess.createQuery("from Kc77 where aac001=:aac001 and aae001=:aae001 and aka077='0'");
/*  60 */       query.setLong("aac001", dto.getAac001().longValue());
/*  61 */       query.setLong("aae001", dto.getAae001().longValue());
/*  62 */       List<Kc77> kc77List = query.list();
/*  63 */       if (kc77List.size() > 0) {
/*  64 */         throw new AppException("璇ヤ汉鍛樺凡瀛樺湪鏈湴浣撴缁撶畻鏁版嵁锛屼笉鍏佽鍒犻櫎!");
/*     */       }
/*     */     } else {
/*  67 */       Query query = sess.createQuery("from Kcid where aac001=:aac001 and eke054=:aae001 and aae016 in ('0','1')");
/*  68 */       query.setLong("aac001", dto.getAac001().longValue());
/*  69 */       query.setLong("aae001", dto.getAae001().longValue());
/*  70 */       List<Kcid> kcidList = query.list();
/*  71 */       if (kcidList.size() > 0) {
/*  72 */         throw new AppException("璇ヤ汉鍛樺凡瀛樺湪寮傚湴浣撴璐规暟鎹紝涓嶅厑璁稿垹闄?");
/*     */       }
/*     */     } 
/*     */     
/*  76 */     Query query1 = sess.createQuery("from Kc74 where aaz326=:aaz326");
/*  77 */     query1.setLong("aaz326", dto.getAaz326().longValue());
/*  78 */     List<Kc74> kc74List = query1.list();
/*  79 */     Kc74 kc74 = kc74List.get(0);
/*     */ 
/*     */     
/*  82 */     if (dto.getAae040().equals("1")) {
/*     */       
/*     */       try {
/*  85 */         Connection conn = sess.connection();
/*  86 */         CallableStatement proc = conn.prepareCall("{ call Sim_Examaccount.p_Examaccountcancel(?,?,?,?) }");
/*  87 */         proc.setLong(1, kc74.getAaz326().longValue());
/*  88 */         proc.setString(2, aae011);
/*  89 */         proc.registerOutParameter(3, 4);
/*  90 */         proc.registerOutParameter(4, 12);
/*  91 */         proc.execute();
/*  92 */         Integer retcode = Integer.valueOf(proc.getInt(3));
/*  93 */         if (retcode.intValue() < 0) {
/*  94 */           throw new AppException(proc.getString(4));
/*     */         }
/*  96 */       } catch (SQLException e) {
/*  97 */         e.printStackTrace();
/*  98 */       } catch (Exception e) {
/*  99 */         if (e instanceof AppException) {
/* 100 */           throw (AppException)e;
/*     */         }
/* 102 */         throw new AppException("浣撴璐︽埛閫€鍥炲け璐?, e);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 107 */     kc74.setAae100("0");
/* 108 */     kc74.setAae011(aae011);
/* 109 */     kc74.setAae036(HBUtil.getSysdate());
/* 110 */     sess.update(kc74);
/*     */   }
/*     */ 
/*     */   
/*     */   public void doSave(ExamInfoMaintainDTO dto) throws AppException {
/* 115 */     HBSession sess = HBUtil.getHBSession();
/* 116 */     Kc74 kc74 = new Kc74();
/* 117 */     CopyIgnoreProperty.copy(dto, kc74);
/* 118 */     kc74.setAaz326(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ326"))));
/* 119 */     kc74.setAae100("1");
/* 120 */     kc74.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 121 */     kc74.setAae036(HBUtil.getSysdate());
/* 122 */     sess.save(kc74);
/* 123 */     sess.flush();
/*     */ 
/*     */     
/* 126 */     if (kc74.getAae040().equals("1")) {
/*     */       
/*     */       try {
/* 129 */         Connection conn = sess.connection();
/* 130 */         CallableStatement proc = conn.prepareCall("{ call Sim_Examaccount.p_Examaccountenter(?,?,?,?) }");
/* 131 */         proc.setLong(1, kc74.getAaz326().longValue());
/* 132 */         proc.setString(2, kc74.getAae011());
/* 133 */         proc.registerOutParameter(3, 4);
/* 134 */         proc.registerOutParameter(4, 12);
/* 135 */         proc.execute();
/* 136 */         Integer retcode = Integer.valueOf(proc.getInt(3));
/* 137 */         if (retcode.intValue() < 0) {
/* 138 */           throw new AppException(proc.getString(4));
/*     */         }
/* 140 */       } catch (SQLException e) {
/* 141 */         e.printStackTrace();
/* 142 */       } catch (Exception e) {
/* 143 */         if (e instanceof AppException) {
/* 144 */           throw (AppException)e;
/*     */         }
/* 146 */         throw new AppException("浣撴璐︽埛鍒掑叆澶辫触", e);
/*     */       } 
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void doUpdate(ExamInfoMaintainDTO dto) throws AppException {
/* 154 */     HBSession sess = HBUtil.getHBSession();
/* 155 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*     */ 
/*     */     
/* 158 */     if (dto.getAae040_old().equals("2") && dto.getAae040().equals("1")) {
/* 159 */       Query query1 = sess.createQuery("from Kcid where aac001=:aac001 and eke054=:aae001 and aae016 in ('0','1')");
/* 160 */       query1.setLong("aac001", dto.getAac001().longValue());
/* 161 */       query1.setLong("aae001", dto.getAae001().longValue());
/* 162 */       List<Kcid> kcidList = query1.list();
/* 163 */       if (kcidList.size() > 0) {
/* 164 */         throw new AppException("璇ヤ汉鍛樺凡瀛樺湪寮傚湴浣撴璐规暟鎹紝涓嶈兘鏀规垚鏈湴浣撴!");
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 169 */     if (dto.getAae040_old().equals("1") && dto.getAae040().equals("2")) {
/* 170 */       Query query1 = sess.createQuery("from Kc77 where aac001=:aac001 and aae001=:aae001 and aka077='0'");
/* 171 */       query1.setLong("aac001", dto.getAac001().longValue());
/* 172 */       query1.setLong("aae001", dto.getAae001().longValue());
/* 173 */       List<Kc77> kc77List = query1.list();
/* 174 */       if (kc77List.size() > 0) {
/* 175 */         throw new AppException("璇ヤ汉鍛樺凡瀛樺湪鏈湴浣撴缁撶畻鏁版嵁锛屼笉鑳芥敼鎴愬紓鍦颁綋妫€!");
/*     */       }
/*     */     } 
/*     */     
/* 179 */     Query query = sess.createQuery("from Kc74 where aaz326=:aaz326");
/* 180 */     query.setLong("aaz326", dto.getAaz326().longValue());
/* 181 */     List<Kc74> kc74List = query.list();
/* 182 */     Kc74 kc74 = kc74List.get(0);
/*     */ 
/*     */     
/* 185 */     if (dto.getAae040_old().equals("2") && dto.getAae040().equals("1")) {
/*     */       
/*     */       try {
/* 188 */         Connection conn = sess.connection();
/* 189 */         CallableStatement proc = conn.prepareCall("{ call Sim_Examaccount.p_Examaccountenter(?,?,?,?) }");
/* 190 */         proc.setLong(1, kc74.getAaz326().longValue());
/* 191 */         proc.setString(2, aae011);
/* 192 */         proc.registerOutParameter(3, 4);
/* 193 */         proc.registerOutParameter(4, 12);
/* 194 */         proc.execute();
/* 195 */         Integer retcode = Integer.valueOf(proc.getInt(3));
/* 196 */         if (retcode.intValue() < 0) {
/* 197 */           throw new AppException(proc.getString(4));
/*     */         }
/* 199 */       } catch (SQLException e) {
/* 200 */         e.printStackTrace();
/* 201 */       } catch (Exception e) {
/* 202 */         if (e instanceof AppException) {
/* 203 */           throw (AppException)e;
/*     */         }
/* 205 */         throw new AppException("浣撴璐︽埛鍒掑叆澶辫触", e);
/*     */       } 
/*     */     }
/*     */ 
/*     */ 
/*     */     
/* 211 */     if (dto.getAae040_old().equals("1") && dto.getAae040().equals("2")) {
/*     */       
/*     */       try {
/* 214 */         Connection conn = sess.connection();
/* 215 */         CallableStatement proc = conn.prepareCall("{ call Sim_Examaccount.p_Examaccountcancel(?,?,?,?) }");
/* 216 */         proc.setLong(1, kc74.getAaz326().longValue());
/* 217 */         proc.setString(2, aae011);
/* 218 */         proc.registerOutParameter(3, 4);
/* 219 */         proc.registerOutParameter(4, 12);
/* 220 */         proc.execute();
/* 221 */         Integer retcode = Integer.valueOf(proc.getInt(3));
/* 222 */         if (retcode.intValue() < 0) {
/* 223 */           throw new AppException(proc.getString(4));
/*     */         }
/* 225 */       } catch (SQLException e) {
/* 226 */         e.printStackTrace();
/* 227 */       } catch (Exception e) {
/* 228 */         if (e instanceof AppException) {
/* 229 */           throw (AppException)e;
/*     */         }
/* 231 */         throw new AppException("浣撴璐︽埛閫€鍥炲け璐?, e);
/*     */       } 
/*     */     }
/*     */ 
/*     */     
/* 236 */     CopyIgnoreProperty.copy(dto, kc74);
/* 237 */     kc74.setAae011(aae011);
/* 238 */     kc74.setAae036(HBUtil.getSysdate());
/* 239 */     sess.update(kc74);
/*     */   }
/*     */ 
/*     */   
/*     */   public void saveAc50(ExamInfoMaintainDTO dto) throws AppException {
/* 244 */     HBSession sess = HBUtil.getHBSession();
/* 245 */     Query query = sess.createQuery("from Ac50 where aac001=:aac001");
/* 246 */     query.setLong("aac001", dto.getAac001().longValue());
/* 247 */     List<Ac50> ac50List = query.list();
/* 248 */     if (ac50List.size() > 0) {
/* 249 */       Ac50 ac50 = ac50List.get(0);
/* 250 */       ac50.setAab301(dto.getAab301());
/* 251 */       ac50.setEab009(dto.getEab009());
/* 252 */       ac50.setEab030(dto.getEab030());
/* 253 */       ac50.setAae006(dto.getAae006());
/* 254 */       sess.update(ac50);
/*     */     } else {
/* 256 */       Ac50 ac50 = new Ac50();
/* 257 */       ac50.setAac001(dto.getAac001());
/* 258 */       ac50.setAab301(dto.getAab301());
/* 259 */       ac50.setEab009(dto.getEab009());
/* 260 */       ac50.setEab030(dto.getEab030());
/* 261 */       ac50.setAae006(dto.getAae006());
/* 262 */       sess.save(ac50);
/*     */     } 
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\medicalmgmt\reimburseespecialexpensemgmt\bs\ExamInfoMaintainBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

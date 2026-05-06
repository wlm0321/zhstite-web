/*     */ package WEB.com.insigma.siis.local.module.cooperativemedicalcare.singleinsured;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.VSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.audit.AuditManager;
/*     */ import com.insigma.odin.framework.sys.oplog.OpLogManager;
/*     */ import com.insigma.odin.framework.sys.print.PrintManager;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.FindJBPeopleDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogDTO;
/*     */ import com.insigma.siis.local.business.common.entity.Aa10;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ac01;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLBackDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLSaveDTO;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.HZYLnewpeopleBS;
/*     */ import com.insigma.siis.local.business.cooperativemedicalcare.bs.ZhenAndCunDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.JBnewpeopleBS;
/*     */ import com.insigma.siis.local.business.savehzyljfhd.bs.HzyljfhdBS;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.task.taskzw20.oracle_jdbc;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.List;
/*     */ import org.hibernate.Query;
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
/*     */ public class NewPeopleVS
/*     */   extends VSSupport
/*     */ {
/*     */   public ZhenAndCunDTO zhenAndCunByAaz001(Long aaz001) throws AppException {
/*  48 */     return (new HZYLnewpeopleBS()).zhenAndCunByAaz001(aaz001);
/*     */   }
/*     */   
/*     */   public Ac01 aac001_find(String eac001) throws AppException {
/*  52 */     HBSession sess = HBUtil.getHBSession();
/*  53 */     Query queryAc01 = sess.createQuery("from Ac01 where eac001=:eac001");
/*  54 */     queryAc01.setString("eac001", eac001);
/*  55 */     List<Ac01> ac01List = queryAc01.list();
/*  56 */     if (ac01List.size() > 0) {
/*  57 */       return ac01List.get(0);
/*     */     }
/*  59 */     return null;
/*     */   }
/*     */   
/*     */   public Ab01 cheakEab026(Long aaz001, String aab001) {
/*  63 */     HBSession sess = HBUtil.getHBSession();
/*  64 */     Query query = sess.createQuery("from Ab01 where aaz001=:aaz001 and aab001=:aab001");
/*  65 */     query.setLong("aaz001", aaz001.longValue());
/*  66 */     query.setString("aab001", aab001);
/*  67 */     List<Ab01> li = query.list();
/*  68 */     if (li.size() > 0)
/*  69 */       return li.get(0); 
/*  70 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public HZYLBackDTO getACN2(Long aac001) throws AppException {
/*  79 */     HBSession sess = HBUtil.getHBSession();
/*  80 */     Query queryAc20 = sess.createQuery("from Ac20 where aae140='25' and aac001=:aac001 and aac031='1'");
/*  81 */     queryAc20.setLong("aac001", aac001.longValue());
/*  82 */     List<Ac20> ac20List = queryAc20.list();
/*  83 */     if (ac20List.size() > 0) {
/*  84 */       throw new AppException("璇ヤ汉鍛樺凡缁忓弬淇濅簡灞呮皯鍖讳繚浜?);
/*     */     }
/*     */ 
/*     */ 
/*     */     
/*  89 */     return (new HZYLnewpeopleBS()).getACN2(aac001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean opinionHZYL(Long aaz001) throws AppException {
/*  97 */     return (new HZYLnewpeopleBS()).opinionHZYL(aaz001);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean getJBdjcx(Long aac001) throws AppException {
/* 108 */     JBnewpeopleBS bs = new JBnewpeopleBS();
/* 109 */     List<FindJBPeopleDTO> dtoLst = bs.getJBdjcx(aac001);
/* 110 */     if (dtoLst != null && !dtoLst.isEmpty()) {
/* 111 */       return false;
/*     */     }
/* 113 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long save(HZYLSaveDTO dto) throws AppException {
/* 122 */     BusinessLogDTO logDto = new BusinessLogDTO();
/* 123 */     Long aaz002 = null;
/*     */     try {
/* 125 */       aaz002 = BusinessLogBS.initializeBusLog("N20001", "1");
/* 126 */     } catch (Exception e) {
/* 127 */       throw new AppException("鐢熸垚涓氬姟鏃ュ織淇℃伅锛岃繑鍥炰笟鍔℃棩蹇桰D鍑洪敊!", e);
/*     */     } 
/* 129 */     dto.setAaz002(aaz002);
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     List<Aa10> li_aa10 = sess.createQuery("from Aa10 where aaa100='EAC167' and aaa102=" + dto.getEac167()).list();
/* 132 */     if (li_aa10.size() > 0) {
/* 133 */       dto.setAaa105(((Aa10)li_aa10.get(0)).getAaa105());
/*     */     } else {
/* 135 */       throw new AppException("璇烽€夋嫨姝ｇ‘鐨勫弬淇濈被鍨?);
/*     */     } 
/*     */     
/* 138 */     if (dto.getAaa105().equals("2")) {
/* 139 */       String aac006 = dto.getAae135().substring(6, 14);
/* 140 */       String joinDate = DateUtil.dateToString(HBUtil.getSysdate(), "yyyyMMdd");
/* 141 */       Long aac006Year = Long.valueOf(aac006.trim().substring(0, 4).trim());
/* 142 */       Long aac006Month = Long.valueOf(aac006.trim().substring(4, 6).trim());
/* 143 */       Long aac006Day = Long.valueOf(aac006.trim().substring(6, 8).trim());
/*     */       
/* 145 */       Long joinDateYear = Long.valueOf(joinDate.trim().substring(0, 4).trim());
/* 146 */       Long joinDateMonth = Long.valueOf(joinDate.trim().substring(4, 6).trim());
/* 147 */       Long joinDateDay = Long.valueOf(joinDate.trim().substring(6, 8).trim());
/*     */       
/* 149 */       if (joinDateYear.longValue() < aac006Year.longValue())
/* 150 */         throw new AppException("鍑虹敓鏃ユ湡鏈夎"); 
/* 151 */       if (joinDateYear.longValue() - aac006Year.longValue() == 0L) {
/* 152 */         if (Long.valueOf(joinDate.trim()).longValue() - Long.valueOf(aac006.trim()).longValue() > 300L) {
/* 153 */           throw new AppException("璇ユ柊鐢熷効鍙備繚鏃堕棿澶т簬3涓湀浜?);
/*     */         }
/* 155 */       } else if (joinDateYear.longValue() - aac006Year.longValue() == 1L) {
/* 156 */         if (joinDateMonth.longValue() - aac006Month.longValue() >= -9L)
/*     */         {
/* 158 */           if (joinDateMonth.longValue() - aac006Month.longValue() == -9L) {
/* 159 */             if (joinDateDay.longValue() > aac006Day.longValue()) {
/* 160 */               throw new AppException("璇ユ柊鐢熷効鍙備繚鏃堕棿澶т簬3涓湀浜?);
/*     */             }
/*     */           } else {
/* 163 */             throw new AppException("璇ユ柊鐢熷効鍙備繚鏃堕棿澶т簬3涓湀浜?);
/*     */           }  } 
/*     */       } else {
/* 166 */         throw new AppException("璇ユ柊鐢熷効鍙備繚鏃堕棿澶т簬3涓湀浜?);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 171 */     HZYLnewpeopleBS bs = new HZYLnewpeopleBS();
/* 172 */     bs.save(dto);
/* 173 */     AuditManager.addAudit(aaz002);
/* 174 */     PrintManager.addBillPrint("JX02000190", "", " aac001 " + dto.getAac001(), true, 1);
/*     */     
/* 176 */     return dto.getAac001();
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
/*     */   public void audit(Long aaz002) throws AppException {
/* 191 */     HBSession session = HBUtil.getHBSession();
/*     */     
/* 193 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 194 */     query.setLong("aaz002", aaz002.longValue());
/* 195 */     List<Aa50> listAa50 = query.list();
/*     */     
/* 197 */     if (listAa50.size() <= 0) {
/* 198 */       throw new AppException("鎵句笉鍒颁笟鍔′簨浠朵俊鎭?");
/*     */     }
/* 200 */     HZYLnewpeopleBS bs = new HZYLnewpeopleBS();
/* 201 */     for (int i = 0; i < listAa50.size(); i++) {
/* 202 */       Aa50 aa50 = listAa50.get(i);
/*     */       
/* 204 */       if ("AC21".equalsIgnoreCase(aa50.getAaz309())) {
/* 205 */         bs.audit1(aa50.getAaz308());
/*     */       }
/* 207 */       else if ("AC22".equalsIgnoreCase(aa50.getAaz309())) {
/* 208 */         bs.audit2(aa50.getAaz308());
/*     */       } 
/*     */     } 
/*     */     
/* 212 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/* 213 */     (new HzyljfhdBS()).save_ac43jf(aaz002);
/* 214 */     (new QmcbService()).qmcb_send(Long.valueOf(OpLogManager.getOpseno()));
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
/*     */   public String ybcbxy(Long aac001, Long aae140, Long flag) throws AppException {
/* 226 */     String aae011 = null;
/*     */     try {
/* 228 */       aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 229 */     } catch (Exception e) {
/* 230 */       aae011 = "admin";
/*     */     } 
/*     */ 
/*     */     
/* 234 */     oracle_jdbc jdbc = new oracle_jdbc();
/* 235 */     jdbc.getConnection();
/* 236 */     CallableStatement proc = null;
/* 237 */     String msg = "";
/*     */     try {
/* 239 */       proc = jdbc.getConn().prepareCall("{call ybcbxy(?,?,?,?,?)}");
/* 240 */       proc.setLong(1, aac001.longValue());
/* 241 */       proc.setLong(2, aae140.longValue());
/* 242 */       proc.setLong(3, flag.longValue());
/* 243 */       proc.registerOutParameter(4, 4);
/* 244 */       proc.registerOutParameter(5, 12);
/* 245 */       proc.execute();
/* 246 */       int ret = proc.getInt(4);
/* 247 */       msg = proc.getString(5);
/*     */       
/* 249 */       if (ret < 0) {
/* 250 */         throw new AppException(msg);
/*     */       }
/*     */ 
/*     */       
/* 254 */       if (jdbc.getConn() != null) {
/* 255 */         jdbc.getConn().close();
/*     */       }
/* 257 */       if (proc != null) {
/* 258 */         proc.close();
/* 259 */         proc = null;
/*     */       }
/*     */     
/*     */     }
/* 263 */     catch (Exception e) {
/* 264 */       throw new AppException(e.getMessage());
/*     */     } finally {
/*     */ 
/*     */       
/*     */       try {
/* 269 */         if (jdbc.getConn() != null) {
/* 270 */           jdbc.getConn().close();
/*     */         }
/* 272 */         if (proc != null) {
/* 273 */           proc.close();
/* 274 */           proc = null;
/*     */         }
/*     */       
/* 277 */       } catch (Exception e) {
/* 278 */         System.out.println(e);
/*     */       } 
/*     */     } 
/*     */     
/* 282 */     return msg;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\module\cooperativemedicalcare\singleinsured\NewPeopleVS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

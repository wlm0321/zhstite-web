/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Mergeperson;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.MergeEmployeeDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.common.entity.CommonAudit;
/*     */ import com.insigma.siis.local.common.qmcb.QmcbService;
/*     */ import com.insigma.siis.local.module.accoutmgmt.mergeoldageaccount.MergeOldageAccountDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MergeEmployeeBS
/*     */   extends BSSupport
/*     */ {
/*     */   public static void mergeEmployee(Long aaz002, Long aaz308) throws AppException {
/*  32 */     HBSession sess = HBUtil.getHBSession();
/*  33 */     sess.flush();
/*  34 */     Mergeperson mergeperson = (Mergeperson)sess.load(Mergeperson.class, aaz308);
/*  35 */     QmcbService qmcb = new QmcbService();
/*     */ 
/*     */ 
/*     */     
/*  39 */     CallableStatement proc = null;
/*     */     try {
/*  41 */       proc = sess.connection().prepareCall("{ call sbp_mergeperson.p_mergepersonmain(?,?,?,?) }");
/*  42 */       proc.setLong(1, aaz002.longValue());
/*  43 */       proc.setLong(2, aaz308.longValue());
/*  44 */       proc.registerOutParameter(3, 4);
/*  45 */       proc.registerOutParameter(4, 12);
/*  46 */       proc.execute();
/*  47 */       if (proc.getInt(3) < 0) {
/*  48 */         throw new AppException("鍚堝苟浜哄憳澶辫触:" + proc.getString(4));
/*     */       }
/*  50 */     } catch (Exception e) {
/*  51 */       if (e instanceof AppException) {
/*  52 */         throw (AppException)e;
/*     */       }
/*  54 */       throw new AppException("鍚堝苟浜哄憳澶辫触!", e);
/*     */     } finally {
/*     */       try {
/*  57 */         proc.close();
/*  58 */       } catch (Exception e) {
/*  59 */         throw new AppException("", e);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  64 */     qmcb.qmcb_6030(mergeperson.getFirstId());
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
/*     */   public static void mergeOldAgeAccount(Long aaz159_ma, Long aaz159_sc) throws AppException {
/*     */     try {
/*  77 */       HBSession sess = HBUtil.getHBSession();
/*  78 */       sess.flush();
/*  79 */       CallableStatement proc = sess.connection().prepareCall("{ call p_Mergeoldage(?,?,?,?) }");
/*  80 */       proc.setLong(1, aaz159_ma.longValue());
/*  81 */       proc.setLong(2, aaz159_sc.longValue());
/*  82 */       proc.registerOutParameter(3, 4);
/*  83 */       proc.registerOutParameter(4, 12);
/*  84 */       proc.execute();
/*  85 */       if (proc.getInt(3) < 0) {
/*  86 */         throw new AppException("鍚堝苟鍏昏€佽处鎴峰け璐?" + proc.getString(4));
/*     */       }
/*  88 */     } catch (Exception e) {
/*  89 */       if (e instanceof AppException) {
/*  90 */         throw (AppException)e;
/*     */       }
/*  92 */       throw new AppException("鍚堝苟鍏昏€佽处鎴峰け璐?", e);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveMergeEmployee(MergeEmployeeDTO dto) throws AppException {
/*     */     Long aaz308;
/* 102 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 103 */     eventDto.setAaz002(dto.getAaz002());
/* 104 */     eventDto.setAaz309("MERGE");
/*     */     
/*     */     try {
/* 107 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 108 */     } catch (Exception e) {
/* 109 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 111 */     HBSession sess = HBUtil.getHBSession();
/* 112 */     Mergeperson son = new Mergeperson();
/* 113 */     son.setAaz002(dto.getAaz002());
/* 114 */     son.setAaz308(aaz308);
/* 115 */     son.setFirstId(dto.getAac001_zhu());
/* 116 */     son.setSecondId(dto.getAac001_cong());
/* 117 */     son.setMedId(dto.getAac001_med());
/* 118 */     son.setAae002((new SysCal()).getOpym());
/* 119 */     son.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 120 */     son.setAae036(new Date());
/* 121 */     sess.save(son);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void auditMergeEmployee(Long aaz002) throws AppException {
/* 130 */     HBSession sess = HBUtil.getHBSession();
/* 131 */     Query query = sess.createQuery("select a from Aa50 a where a.aaz002 =:aaz002 and a.aaz309='MERGE'");
/* 132 */     query.setLong("aaz002", aaz002.longValue());
/* 133 */     List<Aa50> list = query.list();
/* 134 */     Aa50 aa50 = list.get(0);
/* 135 */     mergeEmployee(aa50.getAaz002(), aa50.getAaz308());
/* 136 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveMergeOldage(MergeOldageAccountDTO dto) throws AppException {
/*     */     Long aaz308;
/* 145 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 146 */     eventDto.setAaz002(dto.getAaz002());
/* 147 */     eventDto.setAaz309("MERGE2");
/*     */     
/*     */     try {
/* 150 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 151 */     } catch (Exception e) {
/* 152 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/* 154 */     HBSession sess = HBUtil.getHBSession();
/* 155 */     CommonAudit audit = new CommonAudit();
/* 156 */     String jsonchan = "{'aaz159_ma':" + dto.getAaz159_ma() + ",'aaz159_sc':" + dto.getAaz159_sc() + "}";
/* 157 */     audit.setAaz308(aaz308);
/* 158 */     audit.setAac001(dto.getAac001());
/* 159 */     audit.setJsonchan(jsonchan);
/* 160 */     sess.save(audit);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void auditMergeOldage(Long aaz002) throws AppException {
/* 169 */     HBSession sess = HBUtil.getHBSession();
/* 170 */     Query query = sess.createQuery("from CommonAudit b where b.aaz308 = (select a.aaz308 from Aa50 a where a.aaz002 =:aaz002 and a.aaz309='MERGE2')");
/* 171 */     query.setLong("aaz002", aaz002.longValue());
/* 172 */     CommonAudit audit = (CommonAudit)query.uniqueResult();
/* 173 */     JSONObject obj = JSONObject.fromObject(audit.getJsonchan().replaceAll("'", "\""));
/* 174 */     mergeOldAgeAccount(Long.valueOf(obj.getLong("aaz159_ma")), Long.valueOf(obj.getLong("aaz159_sc")));
/* 175 */     BusinessLogBS.auditBusLog(aaz002, "1", "1");
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesmaintenance\bs\MergeEmployeeBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

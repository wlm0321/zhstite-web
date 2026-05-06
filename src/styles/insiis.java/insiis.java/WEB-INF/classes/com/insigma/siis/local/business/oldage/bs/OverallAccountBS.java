/*     */ package WEB.com.insigma.siis.local.business.oldage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.oldage.bs.Ica4BSDTO;
/*     */ import com.insigma.siis.local.business.oldage.bs.OverallAccountBSDTO;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica4;
/*     */ import com.insigma.siis.local.business.oldage.entity.Ica5;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
/*     */ import org.hibernate.Query;
/*     */ import org.hibernate.SQLQuery;
/*     */ 
/*     */ 
/*     */ public class OverallAccountBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<Ica5> findById(Long aac001) throws AppException {
/*  28 */     HBSession sess = HBUtil.getHBSession();
/*  29 */     StringBuffer sql = new StringBuffer();
/*  30 */     sql.append("select t.aaz129,b.aab001,a.aab004,t.aae001,t.aac001,t.aaz001,t.aae140,t.aic079,t.aic080,t.aic020 from Ica5 t,ab01 b,ae10 a  ");
/*  31 */     if (!aac001.equals("")) {
/*  32 */       sql.append(" where t.aac001 = '" + aac001 + "' and t.aaz001 = b.aaz001 and t.aaz001 = a.aaz001 and a.aaz001 = b.aaz001");
/*     */     }
/*  34 */     sql.append(" order by aae001 desc");
/*  35 */     SQLQuery sQLQuery = sess.createSQLQuery(sql.toString());
/*  36 */     List<Ica5> queryList = sQLQuery.list();
/*  37 */     if (queryList.size() <= 0) {
/*  38 */       throw new AppException("鏌ヨ鏃犺褰曪紒");
/*     */     }
/*  40 */     return queryList;
/*     */   }
/*     */ 
/*     */   
/*     */   public void save(OverallAccountBSDTO dto, Ica4BSDTO ica4dto) throws AppException {
/*  45 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  46 */     eventDto.setAaz002(ica4dto.getAaz002());
/*  47 */     eventDto.setAaz309("CAudit");
/*  48 */     HBSession sess = HBUtil.getHBSession();
/*  49 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/*  50 */     Date aae036 = HBUtil.getSysdate();
/*  51 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  52 */     for (int i = 0; i < jList.size(); i++) {
/*  53 */       Long aaz308 = null;
/*     */       try {
/*  55 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  56 */       } catch (Exception e) {
/*  57 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/*  59 */       Ica4 ica4 = new Ica4();
/*  60 */       JSONObject jObj = jList.getJSONObject(i);
/*  61 */       ica4.setAaz002(ica4dto.getAaz002());
/*  62 */       ica4.setAaz308(aaz308);
/*  63 */       boolean checked = jObj.getBoolean("check");
/*     */       
/*  65 */       ica4.setAae011(aae011);
/*  66 */       ica4.setAae036(aae036);
/*  67 */       Long aae001 = Long.valueOf(jObj.getLong("aae001"));
/*     */       
/*  69 */       Long aac001 = dto.getAac001();
/*  70 */       String aab001 = jObj.getString("aab001");
/*     */       
/*  72 */       Long aaz001 = findByAab001(aab001);
/*  73 */       double eae026 = jObj.getDouble("aic080");
/*  74 */       Long eac003 = Long.valueOf(jObj.getLong("aic079"));
/*  75 */       double aic020 = jObj.getDouble("aic020");
/*  76 */       ica4.setAac001(aac001);
/*  77 */       ica4.setAae001(aae001);
/*  78 */       ica4.setAaz001(aaz001);
/*  79 */       ica4.setAae140("10");
/*  80 */       ica4.setEae026(Double.valueOf(eae026));
/*  81 */       ica4.setEac003(eac003);
/*  82 */       ica4.setAic020(Double.valueOf(aic020));
/*  83 */       sess.save(ica4);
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
/*     */   public void audit(Long aaz002) throws AppException {
/*  97 */     HBSession sess = HBUtil.getHBSession();
/*  98 */     SQLQuery sQLQuery = sess.createSQLQuery("select aac001 from Ica4 where aaz002 =:aaz002 and rownum = 1");
/*  99 */     sQLQuery.setLong("aaz002", aaz002.longValue());
/* 100 */     Long aac001 = Long.valueOf(Long.parseLong(sQLQuery.list().get(0).toString()));
/*     */     
/* 102 */     Query queryIca5 = sess.createQuery(" from Ica5 where aac001 =:aac001");
/* 103 */     queryIca5.setLong("aac001", aac001.longValue());
/* 104 */     List<Ica5> auditLstIca5 = queryIca5.list();
/* 105 */     for (int i = 0; i < auditLstIca5.size(); i++) {
/* 106 */       sess.delete(auditLstIca5.get(i));
/*     */     }
/*     */     
/* 109 */     Query query = sess.createQuery("from Ica4 b where b.aaz308 in (select a.aaz308 from Aa50 a where a.aaz002 =:aaz002 and a.aaz309='CAudit') order by b.aaz308 asc");
/*     */     
/* 111 */     query.setLong("aaz002", aaz002.longValue());
/* 112 */     com.insigma.siis.local.business.oldage.bs.OverallAccountBS bs = new com.insigma.siis.local.business.oldage.bs.OverallAccountBS();
/* 113 */     Ica4BSDTO ica4dto = new Ica4BSDTO();
/* 114 */     List<Ica4> auditLst = query.list();
/* 115 */     for (int j = 0; j < auditLst.size(); j++) {
/* 116 */       Ica4 ica4 = auditLst.get(j);
/* 117 */       CopyIgnoreProperty.copy(ica4, ica4dto);
/* 118 */       bs.saveOverallAccount(ica4dto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public void saveOverallAccount(Ica4BSDTO ica4dto) throws AppException {
/* 123 */     HBSession sess = HBUtil.getHBSession();
/* 124 */     Long aaz129 = Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ129")));
/* 125 */     Ica5 ica5 = new Ica5();
/* 126 */     ica5.setAaz129(aaz129);
/* 127 */     ica5.setAac001(ica4dto.getAac001());
/* 128 */     ica5.setAaz001(ica4dto.getAaz001());
/* 129 */     ica5.setAae001(ica4dto.getAae001());
/* 130 */     ica5.setAae011(ica4dto.getAae011());
/* 131 */     ica5.setAae036(ica4dto.getAae036());
/* 132 */     ica5.setAae140(ica4dto.getAae140());
/* 133 */     ica5.setAic080(ica4dto.getEae026());
/* 134 */     ica5.setAic079(ica4dto.getEac003());
/* 135 */     ica5.setAic020(ica4dto.getAic020());
/* 136 */     sess.save(ica5);
/*     */   }
/*     */ 
/*     */   
/*     */   public Long findByAab001(String aab001) throws AppException {
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     Query query = sess.createQuery("from Ab01 a where a.aab001 = '" + aab001 + "'");
/*     */     
/* 144 */     List<Ab01> list = query.list();
/* 145 */     if (list.size() <= 0) {
/* 146 */       throw new AppException("鍗曚綅缂栫爜鍑洪敊");
/*     */     }
/* 148 */     Ab01 ab01 = new Ab01();
/* 149 */     ab01 = list.get(0);
/* 150 */     Long aaz001 = ab01.getAaz001();
/* 151 */     return aaz001;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\oldage\bs\OverallAccountBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

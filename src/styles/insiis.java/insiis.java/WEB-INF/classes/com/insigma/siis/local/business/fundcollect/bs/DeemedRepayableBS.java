/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgArchiveregEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ab02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.CommonAudit;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.DeemedRepayableDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ab10;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyEventBeanInterfaceTwo;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import net.sf.json.JSONArray;
/*     */ import net.sf.json.JSONObject;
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
/*     */ public class DeemedRepayableBS
/*     */   extends BSSupport
/*     */ {
/*     */   public List<PersonInfoDTO> getOrgPerson(Long aaz001, Long aac001) throws AppException {
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     CommonQueryBS query = new CommonQueryBS();
/*  51 */     query.setConnection(sess.connection());
/*  52 */     String sql = "select distinct c.aaz159,a.aac001,a.eac001,a.aac003,a.aac007,a.aaa029,a.aae135,c.aic001 from ac01 a,ac02 c where a.aac001=c.aac001 and c.aae140 in ('10','11') and a.aac001 in (select distinct b.aac001 from ac20 b where b.aaz001=" + 
/*     */       
/*  54 */       aaz001 + ") order by a.eac001";
/*  55 */     query.setQuerySQL(sql);
/*  56 */     Vector<?> vector = query.query();
/*  57 */     Iterator<?> iterator = vector.iterator();
/*  58 */     List<PersonInfoDTO> dtolist = null;
/*  59 */     if (iterator.hasNext()) {
/*     */       
/*  61 */       dtolist = new ArrayList<PersonInfoDTO>();
/*  62 */       while (iterator.hasNext()) {
/*     */         
/*  64 */         HashMap tmp = (HashMap)iterator.next();
/*  65 */         PersonInfoDTO dto = new PersonInfoDTO();
/*  66 */         CopyIgnoreProperty.copyHashMap(tmp, dto);
/*  67 */         dtolist.add(dto);
/*     */       } 
/*     */     } 
/*  70 */     return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void save(DeemedRepayableDTO dto) throws AppException {
/*  79 */     OrgArchiveregEventBS bs = new OrgArchiveregEventBS();
/*     */     try {
/*  81 */       dto.setAaz308(bs.getAaz308(dto.getAaz002(), "CAudit"));
/*  82 */     } catch (Exception e) {
/*  83 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*  85 */     List<PersonInfoDTO> dtolist = new ArrayList<PersonInfoDTO>();
/*  86 */     JSONArray jList = JSONArray.fromObject(dto.getGrid1Data());
/*  87 */     Long k = Long.valueOf(0L);
/*  88 */     for (int i = 0; i < jList.size(); i++) {
/*     */       
/*  90 */       JSONObject jObj = jList.getJSONObject(i);
/*  91 */       boolean checked = jObj.getBoolean("check");
/*  92 */       if (checked) {
/*     */         
/*  94 */         PersonInfoDTO pidto = new PersonInfoDTO();
/*     */         try {
/*  96 */           pidto.setAaz308(bs.getAaz308(dto.getAaz002(), "AC05"));
/*  97 */         } catch (Exception e) {
/*  98 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */         } 
/* 100 */         pidto.setAac001(Long.valueOf(jObj.getLong("aac001")));
/* 101 */         pidto.setAaa029(jObj.getString("aaa029"));
/* 102 */         pidto.setAac003(jObj.getString("aac003"));
/* 103 */         pidto.setAae135(jObj.getString("aae135"));
/* 104 */         pidto.setEac001(jObj.getString("eac001"));
/* 105 */         pidto.setAac007(Long.valueOf(jObj.getLong("aac007")));
/* 106 */         pidto.setAaz159(Long.valueOf(jObj.getLong("aaz159")));
/* 107 */         pidto.setAaz001(dto.getAaz001());
/* 108 */         pidto.setAic001(Long.valueOf(jObj.getLong("aic001")));
/* 109 */         pidto.setAaz001(dto.getAaz001());
/* 110 */         dtolist.add(pidto);
/* 111 */         k = Long.valueOf(k.longValue() + 1L);
/*     */       } 
/*     */     } 
/* 114 */     dto.setAab119(k);
/* 115 */     saveToCommonaudit(dto);
/* 116 */     savePersonChangedInfo(dtolist);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveToCommonaudit(DeemedRepayableDTO dto) throws AppException {
/* 124 */     HBSession sess = HBUtil.getHBSession();
/* 125 */     dto.setGrid1Data(null);
/* 126 */     JSONObject jObj = JSONObject.fromObject(dto);
/* 127 */     CommonAudit audit = new CommonAudit();
/* 128 */     audit.setAaz308(dto.getAaz308());
/* 129 */     audit.setAac001(null);
/* 130 */     audit.setJsonchan(jObj.toString());
/* 131 */     sess.save(audit);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savePersonChangedInfo(List<PersonInfoDTO> newlist) throws AppException {
/* 141 */     HBSession sess = HBUtil.getHBSession();
/* 142 */     Date date = HBUtil.getSysdate();
/* 143 */     for (int i = 0; i < newlist.size(); i++) {
/*     */       
/* 145 */       PersonInfoDTO newdto = newlist.get(i);
/* 146 */       Ac02 ac02old = (Ac02)sess.get(Ac02.class, newdto.getAaz159());
/* 147 */       Ac05 ac05 = new Ac05();
/* 148 */       ac05.setAac050("26");
/* 149 */       ac05.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 150 */       SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
/* 151 */       ac05.setAae035(Long.valueOf(sdf.format(date)));
/* 152 */       ac05.setAae036(date);
/* 153 */       ac05.setAae160("鍗曚綅瑙嗗悓骞撮檺琛ョ即");
/* 154 */       ac05.setAaz159(newdto.getAaz159());
/* 155 */       ac05.setAaz308(newdto.getAaz308());
/* 156 */       sess.save(ac05);
/*     */       
/* 158 */       Ac02DTO ac02new = new Ac02DTO();
/* 159 */       CopyEventBeanExtends.copy(ac02old, ac02new);
/* 160 */       CopyEventBeanExtends.copy(newdto, ac02new);
/*     */       
/* 162 */       List<Ac24> ac24Lst = CopyEventBeanExtends.sidelongToLongitudinals(true, ac02old, ac02new, Ac24.class, (CopyEventBeanInterfaceTwo)new Object(this));
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 172 */       if (ac24Lst.size() > 0)
/*     */       {
/* 174 */         for (int j = 0; j < ac24Lst.size(); j++) {
/* 175 */           ((Ac24)ac24Lst.get(j)).setAaz162(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_AAZ162"))));
/* 176 */           ((Ac24)ac24Lst.get(j)).setAaz308(newdto.getAaz308());
/* 177 */           sess.save(ac24Lst.get(j));
/* 178 */           sess.flush();
/*     */         } 
/*     */       }
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void saveOrgRepayInfo(Long aaz308) throws AppException {
/* 189 */     HBSession sess = HBUtil.getHBSession();
/* 190 */     Date date = HBUtil.getSysdate();
/* 191 */     Query query = sess.createQuery("from CommonAudit c where c.aaz308=:aaz308");
/* 192 */     query.setLong("aaz308", aaz308.longValue());
/* 193 */     if (query.list().size() < 0)
/* 194 */       throw new AppException("鑾峰彇鍗曚綅瑙嗗悓缂磋垂淇℃伅澶辫触"); 
/* 195 */     CommonAudit audit = query.list().get(0);
/* 196 */     JSONObject jObj = JSONObject.fromObject(audit.getJsonchan());
/* 197 */     Ab01 ab01 = (Ab01)sess.get(Ab01.class, Long.valueOf(jObj.getLong("aaz001")));
/* 198 */     OrgInfoPublicBS bs = new OrgInfoPublicBS();
/* 199 */     List<Ab02> list_ab02 = bs.getOrgInsureInfo(ab01.getAaz001(), null);
/* 200 */     Ab10 ab10 = new Ab10();
/* 201 */     ab10.setEaz058(Long.valueOf(HBUtil.getSequence("SQ_EAZ058")));
/* 202 */     ab10.setEaz035(Long.valueOf(0L));
/* 203 */     ab10.setAaa027(null);
/* 204 */     ab10.setAaa121("A10061");
/* 205 */     ab10.setAaz001(Long.valueOf(jObj.getLong("aaz001")));
/* 206 */     ab10.setAac001(null);
/* 207 */     ab10.setAae140(((Ab02)list_ab02.get(0)).getAae140());
/* 208 */     SimpleDateFormat sdf = new SimpleDateFormat("yyyyMM");
/* 209 */     ab10.setAae002(Long.valueOf(sdf.format(date)));
/* 210 */     ab10.setAab033(jObj.getString("aab033"));
/* 211 */     ab10.setEaa035(jObj.getString("eaa035"));
/* 212 */     ab10.setAab119(Long.valueOf(jObj.getLong("aab119")));
/* 213 */     ab10.setAae020(Double.valueOf(jObj.getDouble("aae020")));
/* 214 */     ab10.setAae021(Double.valueOf(0.0D));
/* 215 */     ab10.setAae022(Double.valueOf(0.0D));
/* 216 */     ab10.setAae023(Double.valueOf(0.0D));
/* 217 */     ab10.setAae024(Double.valueOf(0.0D));
/* 218 */     ab10.setAae025(Double.valueOf(0.0D));
/* 219 */     ab10.setAae026(Double.valueOf(0.0D));
/* 220 */     ab10.setAae027(Double.valueOf(0.0D));
/* 221 */     ab10.setAae028(Double.valueOf(0.0D));
/* 222 */     ab10.setAae029(Double.valueOf(0.0D));
/* 223 */     ab10.setAae078("0");
/* 224 */     ab10.setAae079(Long.valueOf(0L));
/* 225 */     ab10.setAae017("0");
/* 226 */     ab10.setAab019(ab01.getAab019());
/* 227 */     ab10.setAab020(ab01.getAab020());
/* 228 */     ab10.setAaz308(Long.valueOf(jObj.getLong("aaz308")));
/* 229 */     ab10.setEzd001(null);
/* 230 */     ab10.setEad001(Long.valueOf(HBUtil.getSequence("SQ_EAD001")));
/* 231 */     ab10.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 232 */     ab10.setAae036(date);
/* 233 */     sess.save(ab10);
/* 234 */     sess.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Ac02DTO saveToAc02(Long aaz308) throws AppException {
/* 244 */     HBSession sess = HBUtil.getHBSession();
/* 245 */     Query query_ac05 = sess.createQuery("from Ac05 a where a.aaz308=:aaz308");
/* 246 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 247 */     if (query_ac05.list().size() < 0)
/* 248 */       throw new AppException("鑾峰彇瑙嗗悓缂磋垂浜哄憳鏇存柊淇℃伅澶辫触"); 
/* 249 */     Ac05 ac05 = (Ac05)query_ac05.uniqueResult();
/* 250 */     Query query_ac02 = sess.createQuery("from Ac02 a where a.aaz159=:aaz159");
/* 251 */     query_ac02.setLong("aaz159", ac05.getAaz159().longValue());
/* 252 */     if (query_ac02.list().size() < 0)
/* 253 */       throw new AppException("鑾峰彇瑙嗗悓缂磋垂浜哄憳鍘熸湁淇℃伅澶辫触"); 
/* 254 */     Ac02 ac02 = query_ac02.list().get(0);
/* 255 */     Ac02DTO ac02dto = new Ac02DTO();
/* 256 */     CopyEventBeanExtends.copy(ac02, ac02dto);
/* 257 */     Query query_ac24 = sess.createQuery("from Ac24 a where a.aaz308=:aaz308");
/* 258 */     query_ac24.setLong("aaz308", aaz308.longValue());
/* 259 */     if (query_ac24.list().size() < 0)
/* 260 */       throw new AppException("鑾峰彇瑙嗗悓缂磋垂浜哄憳鏇存柊淇℃伅澶辫触"); 
/* 261 */     List<Ac24> list_ac24 = query_ac24.list();
/* 262 */     ac02dto = (Ac02DTO)CopyEventBeanExtends.longitudinalsToSidelongTo(list_ac24, ac02dto, "aae122", "aae124");
/* 263 */     ac02dto.setAae031(ac05.getAae035());
/* 264 */     ac02dto.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 265 */     ac02dto.setAae036(HBUtil.getSysdate());
/* 266 */     return ac02dto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\DeemedRepayableBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

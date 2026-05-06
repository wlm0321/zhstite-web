/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.Ab02DataDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PayCutDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PeopertyDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ShuXingAlterBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.UnitsPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac05;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac10;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac24;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.medicalmgmt.common.bs.MedicalCommonBS;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class PayCutBS
/*     */   extends BSSupport {
/*     */   private List<Ac05> ac05List;
/*     */   private Long aaz308_all;
/*     */   private List<Long> aaz308Lst;
/*     */   
/*     */   public PayCutBS() {
/*  42 */     if (this.ac05List == null)
/*  43 */       this.ac05List = new ArrayList<Ac05>(); 
/*  44 */     if (this.aaz308Lst == null) {
/*  45 */       this.aaz308Lst = new ArrayList<Long>();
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
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getUnitsInsureInfo(Long aac001) throws AppException {
/*  62 */     StringBuffer sql = new StringBuffer();
/*  63 */     sql
/*  64 */       .append("select distinct a.aaz001,b.aab004 from ac25 a,ae10 b,ac02 c where a.aaz001=b.aaz001 and a.aae140 like '2%' and a.aaz159=c.aaz159 and a.aac031 in ('1','2') and c.aac008='1'  and a.aac001=" + 
/*  65 */         aac001);
/*  66 */     HBSession sess = HBUtil.getHBSession();
/*  67 */     CommonQueryBS query = new CommonQueryBS();
/*  68 */     query.setConnection(sess.connection());
/*  69 */     query.setQuerySQL(sql.toString());
/*  70 */     Vector<?> vector = query.query();
/*  71 */     if (vector.size() <= 0) {
/*  72 */       throw new AppException("鎵句笉鍒颁汉鍛樺崟浣嶄俊鎭紒");
/*     */     }
/*  74 */     Iterator<?> iterator = vector.iterator();
/*  75 */     List<KeyAndValueDTO<Long, String>> list = new ArrayList<KeyAndValueDTO<Long, String>>();
/*  76 */     while (iterator.hasNext()) {
/*  77 */       HashMap tmp = (HashMap)iterator.next();
/*  78 */       KeyAndValueDTO<Long, String> dto = new KeyAndValueDTO();
/*  79 */       if (tmp.containsKey("aaz001"))
/*  80 */         dto.setKey(Long.valueOf(tmp.get("aaz001").toString())); 
/*  81 */       if (tmp.containsKey("aab004"))
/*  82 */         dto.setValue(tmp.get("aab004").toString()); 
/*  83 */       list.add(dto);
/*     */     } 
/*  85 */     return list;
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
/*     */   public List<Ac25> findInsureInfo(Long aac001, Long aaz001) throws AppException {
/*  98 */     Query query = 
/*  99 */       HBUtil.getHBSession()
/* 100 */       .createQuery(
/* 101 */         "Select a from Ac25 a,Ac02 b where a.aaz159=b.aaz159  and  a.aaz001=:aaz001 and a.aae140 like '2%' and a.aac031 ='1' and  a.aac001=:aac001 ");
/* 102 */     query.setLong("aac001", aac001.longValue());
/* 103 */     query.setLong("aaz001", aaz001.longValue());
/* 104 */     List<Ac25> ac25Lst = query.list();
/* 105 */     if (ac25Lst == null || ac25Lst.isEmpty()) {
/* 106 */       return null;
/*     */     }
/* 108 */     return ac25Lst;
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
/*     */   public boolean checkybinsure(Long aac001, Long aaz001) throws AppException {
/* 122 */     StringBuffer sql = new StringBuffer();
/* 123 */     sql
/* 124 */       .append("select a.* from Ac02 a,Ac25 b where a.aaz159=b.aaz159 and a.aac001=" + 
/* 125 */         aac001 + 
/* 126 */         " and b.aaz001=" + 
/* 127 */         aaz001 + 
/* 128 */         " and a.eac070!='0' and b.aae140 like '2%'");
/* 129 */     HBSession sess = HBUtil.getHBSession();
/* 130 */     CommonQueryBS query = new CommonQueryBS();
/* 131 */     query.setConnection(sess.connection());
/* 132 */     query.setQuerySQL(sql.toString());
/* 133 */     Vector<?> vector = query.query();
/* 134 */     Iterator<?> iterator = vector.iterator();
/* 135 */     if (iterator.hasNext()) {
/* 136 */       return false;
/*     */     }
/* 138 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit(Long aaz002) throws AppException {
/* 145 */     HBSession session = HBUtil.getHBSession();
/* 146 */     String aae011 = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 147 */     SysCal syscal = new SysCal();
/* 148 */     Long aac001 = Long.valueOf(0L);
/* 149 */     for (int i = 0; i < this.ac05List.size(); i++) {
/* 150 */       Long aaz157 = ((Ac05)this.ac05List.get(i)).getAaz157();
/* 151 */       Query query_ac25 = session
/* 152 */         .createQuery("from Ac25 a where a.aaz157=:aaz157");
/* 153 */       query_ac25.setLong("aaz157", aaz157.longValue());
/* 154 */       List<Ac25> ac25Lst = query_ac25.list();
/* 155 */       if (ac25Lst != null && !ac25Lst.isEmpty()) {
/* 156 */         Ac25 ac25 = ac25Lst.get(0);
/* 157 */         aac001 = ac25.getAac001();
/* 158 */         Ea31 ea31 = new Ea31();
/* 159 */         CopyEventBeanExtends.copy(ac25, ea31);
/* 160 */         ea31.setEac123(Long.valueOf(HBUtil.getSequence("SQ_EAC123")));
/* 161 */         ea31.setAae031(((Ac05)this.ac05List.get(i)).getAae035());
/* 162 */         ea31.setAae002(syscal.getOpym());
/* 163 */         session.save(ea31);
/* 164 */         ac25.setAac031("3");
/* 165 */         ac25.setAae002(syscal.getOpym());
/* 166 */         session.update(ac25);
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 171 */     Ac10 ac10 = new Ac10();
/* 172 */     if (aac001.longValue() != 0L) {
/* 173 */       Query query_ac10 = session.createQuery("from Ac10 a where a.aac001 =:aac001 and a.aac155='EAC201'");
/* 174 */       query_ac10.setLong("aac001", aac001.longValue());
/* 175 */       List<Ac10> ac10Lst = query_ac10.list();
/* 176 */       if (ac10Lst != null && !ac10Lst.isEmpty()) {
/* 177 */         ac10 = ac10Lst.get(0);
/* 178 */         ac10.setAac156("0");
/* 179 */         session.update(ac10);
/*     */       } else {
/* 181 */         ac10.setAaz305(
/* 182 */             Long.valueOf(HBUtil.getSequence("SQ_AAZ305")));
/* 183 */         ac10.setAac001(aac001);
/* 184 */         ac10.setAac155("EAC201");
/* 185 */         ac10.setAac156("0");
/* 186 */         session.save(ac10);
/*     */       } 
/*     */ 
/*     */       
/* 190 */       ShuXingAlterBS sxAlter = new ShuXingAlterBS();
/* 191 */       PeopertyDTO dto_old = sxAlter.getPeopertyDTO(aac001);
/* 192 */       Date aae035 = DateUtil.compactStringToDate(
/* 193 */           String.valueOf(syscal.getOpym() + "01"));
/*     */       try {
/* 195 */         String akc021 = MedicalCommonBS.getChangeQualification(
/* 196 */             String.valueOf(aac001), "2", dto_old.getEac076(), 
/* 197 */             dto_old.getEac078(), dto_old.getEac077(), "0", 
/* 198 */             aae035, 
/* 199 */             SysUtil.getCacheCurrentUser().getUser().getUsername(), Long.valueOf(0L));
/* 200 */       } catch (Exception e) {
/* 201 */         throw new AppException("鑾峰彇鍖荤枟绫诲埆鍑洪敊", e);
/*     */       } 
/*     */     } 
/* 204 */     session.flush();
/*     */ 
/*     */     
/*     */     try {
/* 208 */       CallableStatement proc = session
/* 209 */         .connection()
/* 210 */         .prepareCall(
/* 211 */           "{call SBP_FUNDCOLLECT.p_Personmedaccounthandle(?,?,?,?,?,?)}");
/* 212 */       proc.setLong(1, aaz002.longValue());
/* 213 */       proc.setLong(2, syscal.getOpym().longValue());
/* 214 */       proc.setString(3, "1");
/* 215 */       proc.setString(4, aae011);
/* 216 */       proc.registerOutParameter(5, 4);
/* 217 */       proc.registerOutParameter(6, 12);
/* 218 */       proc.execute();
/* 219 */       int return_ret = proc.getInt(5);
/* 220 */       String return_msg = proc.getString(6);
/* 221 */       proc.close();
/* 222 */       if (return_ret == -1) {
/* 223 */         throw new AppException(return_msg);
/*     */       }
/* 225 */     } catch (Exception e) {
/* 226 */       throw new AppException("璋冪敤鍖讳繚涓笎棰勫垝娓呴€€瀛樺偍杩囩▼寮傚父", e);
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
/*     */   public void load(Long aaz308) throws AppException {
/* 239 */     Query query_ac05 = HBUtil.getHBSession().createQuery(
/* 240 */         "from Ac05 a where a.aaz308=:aaz308");
/* 241 */     query_ac05.setLong("aaz308", aaz308.longValue());
/* 242 */     List<Ac05> ac05Lst = query_ac05.list();
/* 243 */     if (ac05Lst != null && !ac05Lst.isEmpty()) {
/* 244 */       this.ac05List.addAll(ac05Lst);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void load1(Long aaz308) throws AppException {
/* 251 */     if (this.aaz308_all == null) {
/* 252 */       this.aaz308_all = new Long(aaz308.longValue());
/*     */     }
/*     */   }
/*     */ 
/*     */   
/*     */   public void load2(Long aaz308) throws AppException {
/* 258 */     List<Long> list = new ArrayList<Long>();
/* 259 */     list.add(aaz308);
/* 260 */     this.aaz308Lst.addAll(list);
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
/*     */   public Object save(PayCutDTO dto) throws AppException {
/* 273 */     HBSession sess = HBUtil.getHBSession();
/* 274 */     UnitsPublicBS bs = new UnitsPublicBS();
/* 275 */     SysCal syscal = new SysCal();
/* 276 */     String name = SysUtil.getCacheCurrentUser().getUser().getUsername();
/* 277 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 278 */     eventDto.setAaz002(dto.getAaz002());
/* 279 */     eventDto.setAaz309("AC05");
/* 280 */     Long aaz308 = null;
/* 281 */     for (int i = 0; i < dto.getAb02List().size(); i++) {
/* 282 */       if (((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equals("20") || (
/* 283 */         (Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equals("21")) {
/* 284 */         KeyAndValueDTO<Long, String> kvdto = bs.checkac20(
/* 285 */             dto.getAac001(), ((Ab02DataDTO)dto.getAb02List().get(i)).getAae140());
/* 286 */         if (Long.valueOf(((Long)kvdto.getKey()).toString().substring(0, 6)).longValue() > 
/* 287 */           Long.valueOf(dto.getAae035()).longValue()) {
/* 288 */           throw new AppException(String.valueOf((String)kvdto.getValue()) + "鐨勫弬淇濈即璐圭殑寮€濮嬫椂闂? + 
/* 289 */               kvdto.getKey() + "澶т簬瑕佸噺灏戞椂闂?);
/*     */         }
/*     */       } 
/*     */       
/*     */       try {
/* 294 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*     */       }
/* 296 */       catch (Exception e) {
/* 297 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */       } 
/* 299 */       Ac05 ac05 = new Ac05();
/* 300 */       ac05.setAaz308(aaz308);
/* 301 */       ac05.setAac050(dto.getAac050());
/* 302 */       ac05.setAaz159(Long.valueOf(((Ab02DataDTO)dto.getAb02List().get(i)).getAaz159()));
/* 303 */       ac05.setAaz157(Long.valueOf(((Ab02DataDTO)dto.getAb02List().get(i)).getAaz157()));
/* 304 */       if (((Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase("20") || (
/* 305 */         (Ab02DataDTO)dto.getAb02List().get(i)).getAae140().equalsIgnoreCase(
/* 306 */           "21")) {
/* 307 */         ac05.setAae035(Long.valueOf(dto.getAae035()));
/*     */       } else {
/* 309 */         ac05.setAae035(syscal.getOpym());
/*     */       } 
/* 311 */       ac05.setAae160(dto.getAae160());
/* 312 */       ac05.setAae036(HBUtil.getSysdate());
/* 313 */       ac05.setAae011(name);
/* 314 */       sess.save(ac05);
/*     */       
/* 316 */       Ac24 ac24 = new Ac24();
/* 317 */       ac24.setAaz308(aaz308);
/* 318 */       ac24.setEae001("AC25");
/* 319 */       ac24.setAaz162(Long.valueOf(HBUtil.getSequence("SQ_AAZ162")));
/* 320 */       ac24.setAae122("AAC031");
/* 321 */       ac24.setAae123(((Ab02DataDTO)dto.getAb02List().get(i)).getAac031());
/* 322 */       ac24.setAae124("3");
/* 323 */       ac24.setAae121("涓汉缂磋垂鐘舵€?);
/* 324 */       sess.save(ac24);
/*     */     } 
/*     */     
/* 327 */     ShuXingAlterBS ppbs = new ShuXingAlterBS();
/* 328 */     if (ppbs.getEab014(((Ab02DataDTO)dto.getAb02List().get(0)).getAaz001())
/* 329 */       .equalsIgnoreCase("0") && 
/* 330 */       dto.getChecked().equals("1")) {
/*     */       
/* 332 */       UnitsPublicBS upbs = new UnitsPublicBS();
/*     */       
/* 334 */       for (int j = 0; j < dto.getAb02List().size(); j++) {
/* 335 */         if (!((Ab02DataDTO)dto.getAb02List().get(j)).getAae140().equals("20")) {
/* 336 */           ((Ab02DataDTO)dto.getAb02List().get(j)).getAae140()
/* 337 */             .equals("21");
/*     */         }
/*     */       } 
/*     */     } 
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
/* 378 */     return null;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PayCutBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

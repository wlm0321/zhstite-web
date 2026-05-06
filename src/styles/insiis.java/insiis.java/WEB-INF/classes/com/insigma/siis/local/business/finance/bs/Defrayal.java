/*     */ package WEB.com.insigma.siis.local.business.finance.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.util.BeanUtil;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad11DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad12DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad52DTO;
/*     */ import com.insigma.siis.local.business.finance.bs.Ad53DTO;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad12;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad13;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad52;
/*     */ import com.insigma.siis.local.business.finance.entity.Ad53;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.SQLException;
/*     */ import java.util.Date;
/*     */ import java.util.LinkedList;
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
/*     */ public abstract class Defrayal
/*     */   implements IEvent
/*     */ {
/*     */   private Ad52DTO ad52dto;
/*     */   private Long aaz308;
/*     */   
/*     */   public List<Ad52DTO> getDefrayal(Long ead014, Date ead131, String ead040, String aae008, String aae009, String aae010, String eaz052, String eaz052s, List<Ad11DTO> list, boolean flag, boolean status, String aae013) throws AppException {
/*  62 */     List<Ad11DTO> listad11dto = summary(list, flag);
/*  63 */     List<Ad52DTO> listad52dto = null;
/*  64 */     if (flag) {
/*     */       
/*  66 */       listad52dto = getDefrayalSummary(ead014, ead131, ead040, aae008, aae009, aae010, eaz052, eaz052s, listad11dto.get(0), list, aae013);
/*     */     } else {
/*  68 */       listad52dto = getDefrayalSimple(ead014, ead131, ead040, aae008, aae009, aae010, eaz052, eaz052s, listad11dto, status, aae013);
/*     */     } 
/*  70 */     return listad52dto;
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
/*     */   private List<Ad52DTO> getDefrayalSummary(Long ead014, Date ead131, String ead040, String aae008, String aae009, String aae010, String eaz052, String eaz052s, Ad11DTO dto, List<Ad11DTO> listad11dto, String aae013) throws AppException {
/*  89 */     List<Ad52DTO> list = new LinkedList<Ad52DTO>();
/*  90 */     Ad52DTO ad52dto = new Ad52DTO();
/*  91 */     ad52dto.setAaa121(dto.getAaa121());
/*  92 */     ad52dto.setEad041(dto.getEad031());
/*  93 */     ad52dto.setEad131(ead131);
/*  94 */     ad52dto.setEad040(ead040);
/*  95 */     ad52dto.setAae008(aae008);
/*  96 */     ad52dto.setAae009(aae009);
/*  97 */     ad52dto.setAae010(aae010);
/*  98 */     ad52dto.setEaz052(eaz052);
/*  99 */     ad52dto.setEaz052s(eaz052s);
/* 100 */     ad52dto.setEad014(ead014);
/* 101 */     ad52dto.setEad165("1");
/* 102 */     ad52dto.setAae013(aae013);
/* 103 */     if (listad11dto != null && listad11dto.size() > 0) {
/* 104 */       List<Ad53DTO> ad53dtoList = new LinkedList<Ad53DTO>();
/* 105 */       for (Ad11DTO ad11dto : listad11dto) {
/* 106 */         Ad53DTO ad53dto = new Ad53DTO();
/* 107 */         ad53dto.setEad001(ad11dto.getEad001());
/* 108 */         ad53dtoList.add(ad53dto);
/*     */       } 
/* 110 */       ad52dto.setList(ad53dtoList);
/*     */     } 
/* 112 */     list.add(ad52dto);
/* 113 */     return list;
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
/*     */   private List<Ad52DTO> getDefrayalSimple(Long ead014, Date ead131, String ead040, String aae008, String aae009, String aae010, String eaz052, String eaz052s, List<Ad11DTO> list, boolean status, String aae013) throws AppException {
/* 135 */     List<Ad52DTO> listad52dto = new LinkedList<Ad52DTO>();
/* 136 */     List<Ad53DTO> listad53dto = null;
/* 137 */     for (Ad11DTO ad11dto : list) {
/* 138 */       Ad52DTO ad52dto = new Ad52DTO();
/* 139 */       ad52dto.setAaa121(ad11dto.getAaa121());
/* 140 */       ad52dto.setEad041(ad11dto.getEad031());
/* 141 */       ad52dto.setEad131(ead131);
/* 142 */       ad52dto.setEad040(ead040);
/* 143 */       ad52dto.setEaz052(eaz052);
/* 144 */       ad52dto.setEaz052s(eaz052s);
/* 145 */       ad52dto.setEad014(ead014);
/* 146 */       ad52dto.setEad165("0");
/* 147 */       ad52dto.setAae013(aae013);
/* 148 */       if (status) {
/* 149 */         ad52dto.setAae008(aae008);
/* 150 */         ad52dto.setAae009(aae009);
/* 151 */         ad52dto.setAae010(aae010);
/*     */       } else {
/* 153 */         ad52dto.setAae008(ad11dto.getAae008());
/* 154 */         ad52dto.setAae009(ad11dto.getAae009());
/* 155 */         ad52dto.setAae010(ad11dto.getAae010());
/*     */       } 
/* 157 */       listad53dto = new LinkedList<Ad53DTO>();
/* 158 */       Ad53DTO ad53dto = new Ad53DTO();
/* 159 */       ad53dto.setEad001(ad11dto.getEad001());
/* 160 */       listad53dto.add(ad53dto);
/* 161 */       ad52dto.setList(listad53dto);
/* 162 */       listad52dto.add(ad52dto);
/*     */     } 
/* 164 */     return listad52dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Ad11DTO> summary(List<Ad11DTO> list, boolean flag) throws AppException {
/* 174 */     List<Ad11DTO> listdto = new LinkedList<Ad11DTO>();
/* 175 */     if (flag) {
/*     */ 
/*     */ 
/*     */       
/* 179 */       Ad11DTO ad11dto = new Ad11DTO();
/* 180 */       double total = 0.0D;
/* 181 */       ad11dto.setAd12dto(null);
/* 182 */       for (Ad11DTO dto : list) {
/* 183 */         total += dto.getEad031().doubleValue();
/*     */       }
/* 185 */       ad11dto.setAaa121(((Ad11DTO)list.get(0)).getAaa121());
/* 186 */       ad11dto.setEad031(Double.valueOf(total));
/* 187 */       listdto.add(ad11dto);
/*     */     }
/*     */     else {
/*     */       
/* 191 */       for (Ad11DTO dto : list) {
/* 192 */         listdto.add(dto);
/*     */       }
/*     */     } 
/* 195 */     return listdto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   private List<Ad12DTO> getListAd12DTO(Long ead001) throws AppException {
/* 206 */     HBSession sess = HBUtil.getHBSession();
/* 207 */     Query query = sess.createQuery("select a from Ad12 a where a.ead001=:ead001");
/* 208 */     query.setLong("ead001", ead001.longValue());
/* 209 */     List<Ad12> list = query.list();
/* 210 */     List<Ad12DTO> listad12dto = null;
/* 211 */     if (list.size() > 0) {
/* 212 */       listad12dto = new LinkedList<Ad12DTO>();
/* 213 */       for (Ad12 ad12 : list) {
/* 214 */         Ad12DTO ad12dto = new Ad12DTO();
/* 215 */         BeanUtil.propertyCopy(ad12, ad12dto);
/* 216 */         listad12dto.add(ad12dto);
/*     */       } 
/*     */     } 
/* 219 */     return listad12dto;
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
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 251 */     HBSession session = HBUtil.getHBSession();
/* 252 */     Ad52 ad52 = new Ad52();
/*     */     
/* 254 */     BeanUtil.propertyCopy(this.ad52dto, ad52);
/* 255 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 256 */     eventDto.setAaz002(this.ad52dto.getSno());
/* 257 */     eventDto.setAaz309("AD52");
/*     */     try {
/* 259 */       this.aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 260 */     } catch (Exception e) {
/* 261 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */     } 
/* 263 */     ad52.setAaz308(this.aaz308);
/* 264 */     session.save(ad52);
/* 265 */     if (this.ad52dto.getList() != null && this.ad52dto.getList().size() > 0) {
/* 266 */       for (Ad53DTO ad53dto : this.ad52dto.getList()) {
/* 267 */         Ad53 ad53 = new Ad53();
/* 268 */         BeanUtil.propertyCopy(ad53dto, ad53);
/* 269 */         String ead135 = HBUtil.getSequence("SQ_EAD135");
/* 270 */         ad53.setAaz308(this.aaz308);
/* 271 */         ad53.setEad135(Long.valueOf(ead135));
/* 272 */         session.save(ad53);
/*     */       } 
/*     */     }
/* 275 */     session.flush();
/* 276 */     return this.aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {}
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getAaz308() {
/* 292 */     return this.aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAaz308(Long newVal) {
/* 301 */     this.aaz308 = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setAd52dto(Ad52DTO newVal) {
/* 310 */     this.ad52dto = newVal;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 318 */     HBSession session = HBUtil.getHBSession();
/* 319 */     CallableStatement proc = null;
/*     */ 
/*     */ 
/*     */     
/*     */     try {
/* 324 */       proc = session
/* 325 */         .connection()
/* 326 */         .prepareCall(
/* 327 */           "{ call SBP_FINANCE.p_Financepay(?,?,?,?) }");
/*     */       
/* 329 */       proc.setLong(1, this.aaz308.longValue());
/* 330 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 331 */       proc.registerOutParameter(3, 4);
/* 332 */       proc.registerOutParameter(4, 12);
/* 333 */       proc.execute();
/* 334 */       Integer ret = Integer.valueOf(proc.getInt(3));
/* 335 */       String msg = proc.getString(4);
/* 336 */       if (ret.intValue() == -1)
/*     */       {
/* 338 */         throw new AppException(msg);
/*     */       }
/*     */       
/* 341 */       session.flush();
/* 342 */     } catch (SQLException e) {
/*     */       
/* 344 */       throw new AppException("璐㈠姟鏀粯寮傚父", e);
/*     */     } finally {
/*     */       try {
/* 347 */         if (proc != null)
/* 348 */           proc.close(); 
/* 349 */       } catch (SQLException ex) {
/* 350 */         throw new AppException("", ex);
/*     */       } 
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
/*     */   public List<Ad13> getAd13(Long businessID) throws AppException {
/* 364 */     HBSession session = HBUtil.getHBSession();
/* 365 */     Query query = session.createQuery("select a from Ad13 a where a.aaz308 in (select b.aaz308 from Aa50 b where b.aaz002 =:aaz002)");
/* 366 */     query.setLong("aaz002", businessID.longValue());
/* 367 */     List<Ad13> list = query.list();
/* 368 */     return list;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\finance\bs\Defrayal.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

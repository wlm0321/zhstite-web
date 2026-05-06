/*     */ package WEB.com.insigma.siis.local.business.fundcollect.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.SaveOrgInsDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.Ac45DTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonInfoDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffFill;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffRetireCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.StaffSubsequentCollectionBS;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionCalculateIntFace;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.SubsequentCollectionDTO;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac45;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class DeferredContrApplyBS
/*     */   extends BSSupport
/*     */ {
/*     */   private Long sno;
/*     */   
/*     */   public DeferredContrApplyBS() {}
/*     */   
/*     */   public DeferredContrApplyBS(Long aaz002) {
/*  42 */     this.sno = aaz002;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void updateEab009(Long sno, String eab009) throws AppException {
/*  50 */     HBSession session = HBUtil.getHBSession();
/*  51 */     Query query = session.createQuery("from Ac45 a where a.aaz308 in (select b.aaz308 from Aa50 b where b.aaz002=:sno)");
/*  52 */     query.setLong("sno", sno.longValue());
/*  53 */     List<Ac45> listAc45 = query.list();
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/*  59 */     for (Ac45 ac45 : listAc45) {
/*  60 */       ac45.setEab009(eab009);
/*  61 */       session.update(ac45);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac45DTO> save(Long aaz002, SubsequentCollectionDTO dto) throws AppException {
/*  71 */     List<Ac45DTO> list = (new StaffFill()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffSubsequentCollectionBS(), true);
/*  72 */     this.sno = aaz002;
/*  73 */     save(list);
/*  74 */     return list;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public String getPersondiscontinue(Long aac001) throws AppException {
/*  80 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac45DTO> saveRetire(Long aaz002, SubsequentCollectionDTO dto) throws AppException {
/*  89 */     List<Ac45DTO> list = (new StaffFill()).calculate(dto, (SubsequentCollectionCalculateIntFace)new StaffRetireCollectionBS(), true);
/*  90 */     this.sno = aaz002;
/*  91 */     save(list);
/*  92 */     return list;
/*     */   }
/*     */   
/*     */   public void save(List<Ac45DTO> list) throws AppException {
/*  96 */     HBSession session = HBUtil.getHBSession();
/*  97 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  98 */     Long aaz308 = null;
/*  99 */     if (list == null || list.isEmpty())
/*     */       return; 
/* 101 */     for (int i = 0; i < list.size(); i++) {
/* 102 */       eventDto.setAaz002(this.sno);
/* 103 */       eventDto.setAaz309("AC45");
/* 104 */       Ac45 ac45 = new Ac45();
/* 105 */       if (((Ac45DTO)list.get(i)).getAab033().equalsIgnoreCase("2") && ((Ac45DTO)list.get(i)).getEzd001().equalsIgnoreCase("29") && (((Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20030") || (
/* 106 */         (Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20094") || ((Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20095") || ((Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20096") || (
/* 107 */         (Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20097"))) {
/* 108 */         ((Ac45DTO)list.get(i)).setEzd001("20");
/*     */       }
/*     */       try {
/* 111 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 112 */       } catch (Exception e) {
/* 113 */         if (((Ac45DTO)list.get(i)).getAaa121().equals("A20107")) {
/* 114 */           aaz308 = Long.valueOf(HBUtil.getSequence("SQ_AAZ308"));
/* 115 */           Aa50 aa50 = new Aa50();
/* 116 */           aa50.setAaz308(aaz308);
/* 117 */           aa50.setAaz309("AC45");
/* 118 */           aa50.setAaz002(this.sno);
/* 119 */           aa50.setAae011("hzzdsh");
/* 120 */           aa50.setAae036(HBUtil.getSysdate());
/* 121 */           aa50.setAae016("0");
/* 122 */           HBUtil.getHBSession().save(aa50);
/*     */         } else {
/* 124 */           throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */         } 
/*     */       } 
/*     */       
/* 128 */       ((Ac45DTO)list.get(i)).setAaz308(aaz308);
/* 129 */       CopyEventBeanExtends.copy(list.get(i), ac45);
/* 130 */       session.save(ac45);
/*     */     } 
/* 132 */     session.flush();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ac45> audit(SubsequentCollectionCalculateIntFace ifs) throws AppException {
/* 139 */     Query query = HBUtil.getHBSession().createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 140 */     query.setLong("aaz002", this.sno.longValue());
/* 141 */     List<Aa50> listAa50 = query.list();
/* 142 */     if (listAa50.size() <= 0) {
/* 143 */       return null;
/*     */     }
/* 145 */     List<Ac45> list = new ArrayList<Ac45>();
/* 146 */     for (int i = 0; i < listAa50.size(); i++) {
/* 147 */       Aa50 aa50 = listAa50.get(i);
/* 148 */       if (aa50.getAaz309().equalsIgnoreCase("AC45"))
/* 149 */         list.addAll(getAc45(aa50.getAaz308())); 
/*     */     } 
/* 151 */     (new StaffFill()).audit(list, ifs);
/* 152 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public void auditRetire(Long aae228) throws AppException {
/* 157 */     HBSession session = HBUtil.getHBSession();
/*     */ 
/*     */     
/* 160 */     Query query = session.createQuery(" from Aa50 a where a.aaz002 =:aaz002 order by a.aaz308 asc");
/* 161 */     query.setLong("aaz002", this.sno.longValue());
/* 162 */     List<Aa50> listAa50 = query.list();
/* 163 */     if (listAa50.size() <= 0) {
/*     */       return;
/*     */     }
/* 166 */     List<Ac45> list = new ArrayList<Ac45>();
/* 167 */     for (int i = 0; i < listAa50.size(); i++) {
/* 168 */       Aa50 aa50 = listAa50.get(i);
/* 169 */       if (aa50.getAaz309().equalsIgnoreCase("AC45")) {
/* 170 */         list.addAll(getAc45(aa50.getAaz308()));
/*     */       }
/*     */     } 
/* 173 */     Long eaz035 = (new StaffFill()).audit(list, (SubsequentCollectionCalculateIntFace)new StaffRetireCollectionBS());
/* 174 */     session.flush();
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
/*     */   public List<Ac45> getAc45(Long aaz308) throws AppException {
/* 195 */     HBSession session = HBUtil.getHBSession();
/* 196 */     Query query = session.createQuery("from Ac45 where aaz308=:aaz308");
/* 197 */     query.setLong("aaz308", aaz308.longValue());
/* 198 */     List<Ac45> list = new ArrayList<Ac45>();
/* 199 */     list = query.list();
/* 200 */     return list;
/*     */   }
/*     */ 
/*     */   
/*     */   public Long getSno() {
/* 205 */     return this.sno;
/*     */   }
/*     */   
/*     */   public void setSno(Long sno) {
/* 209 */     this.sno = sno;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<SaveOrgInsDTO> getOrgInfo(Long aac001) throws AppException {
/* 216 */     List<SaveOrgInsDTO> list_dto = new ArrayList<SaveOrgInsDTO>();
/* 217 */     HBSession session = HBUtil.getHBSession();
/* 218 */     CommonQueryBS query = new CommonQueryBS();
/* 219 */     StringBuffer buffer = new StringBuffer();
/* 220 */     buffer.append("select distinct b.aab001 aab001, a.aaz001 aaz001,a.aab004 aab004 from Ae10 a,Ab01 b,Ac20 c where a.aaz001 = b.aaz001 and b.aaz001 = c.aaz001 and c.aac001= ");
/*     */     
/* 222 */     buffer.append(aac001);
/* 223 */     buffer.append(" and c.aac031 = '1'");
/* 224 */     query.setConnection(session.connection());
/* 225 */     query.setQuerySQL(buffer.toString());
/* 226 */     Vector<?> vector = query.query();
/* 227 */     Iterator<?> iterator = vector.iterator();
/* 228 */     if (iterator.hasNext()) {
/* 229 */       while (iterator.hasNext()) {
/*     */         
/* 231 */         SaveOrgInsDTO dto = new SaveOrgInsDTO();
/* 232 */         HashMap tmp = (HashMap)iterator.next();
/* 233 */         dto.setAab001(tmp.get("aab001").toString());
/* 234 */         dto.setAaz001(Long.valueOf(tmp.get("aaz001").toString()));
/* 235 */         dto.setAab004(tmp.get("aab004").toString());
/* 236 */         list_dto.add(dto);
/*     */       } 
/*     */     }
/* 239 */     return list_dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<PersonInfoDTO> getOrgPerson(Long aaz001) throws AppException {
/* 250 */     HBSession sess = HBUtil.getHBSession();
/* 251 */     CommonQueryBS query = new CommonQueryBS();
/* 252 */     query.setConnection(sess.connection());
/* 253 */     String sql = "select b.aaz157,b.aaz159,a.aac001,a.eac001,a.aac003,a.aae135,a.aac004,c.aic001 from ac01 a,ac20 b,ac02 c where a.aac001=b.aac001 and c.aaz159=b.aaz159 and b.aaz001='" + 
/* 254 */       aaz001 + "'";
/* 255 */     sql = String.valueOf(sql) + " order by aaz157 desc";
/* 256 */     query.setQuerySQL(sql);
/* 257 */     Vector<?> vector = query.query();
/* 258 */     Iterator<?> iterator = vector.iterator();
/* 259 */     List<PersonInfoDTO> dtolist = new ArrayList<PersonInfoDTO>();
/* 260 */     while (iterator.hasNext()) {
/*     */       
/* 262 */       HashMap tmp = (HashMap)iterator.next();
/* 263 */       PersonInfoDTO dto = new PersonInfoDTO();
/* 264 */       CopyIgnoreProperty.copyHashMap(tmp, dto);
/* 265 */       dtolist.add(dto);
/*     */     } 
/* 267 */     return dtolist;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void savesp(List<Ac45DTO> list, String aab034) throws AppException {
/* 274 */     HBSession session = HBUtil.getHBSession();
/* 275 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 276 */     Long aaz308 = null;
/* 277 */     if (list == null || list.isEmpty())
/*     */       return; 
/* 279 */     for (int i = 0; i < list.size(); i++) {
/* 280 */       eventDto.setAaz002(this.sno);
/* 281 */       eventDto.setAaz309("AC45");
/* 282 */       Ac45 ac45 = new Ac45();
/* 283 */       if (((Ac45DTO)list.get(i)).getAab033().equalsIgnoreCase("2") && ((Ac45DTO)list.get(i)).getEzd001().equalsIgnoreCase("29") && (((Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20030") || (
/* 284 */         (Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20094") || ((Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20095") || ((Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20096") || (
/* 285 */         (Ac45DTO)list.get(i)).getAaa121().equalsIgnoreCase("A20097"))) {
/* 286 */         ((Ac45DTO)list.get(i)).setEzd001("20");
/*     */       }
/*     */       try {
/* 289 */         aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 290 */       } catch (Exception e) {
/* 291 */         throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!");
/*     */       } 
/* 293 */       ((Ac45DTO)list.get(i)).setAaz308(aaz308);
/* 294 */       CopyEventBeanExtends.copy(list.get(i), ac45);
/* 295 */       ac45.setAae160(aab034);
/* 296 */       session.save(ac45);
/*     */     } 
/* 298 */     session.flush();
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\fundcollect\bs\DeferredContrApplyBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

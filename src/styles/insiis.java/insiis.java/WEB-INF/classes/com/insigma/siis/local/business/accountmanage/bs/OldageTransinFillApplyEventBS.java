/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.OldageTransinApplyDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic53;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Ic54;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac29;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ac27;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyIgnoreProperty;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import java.util.List;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ public class OldageTransinFillApplyEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private OldageTransinApplyDTO oldageTransinApplyDTO;
/*     */   private List<Ic54> ic54Lst;
/*     */   private Ac29 ac29;
/*     */   
/*     */   public void audit() throws AppException {
/*  45 */     HBSession sess = HBUtil.getHBSession();
/*  46 */     Query query = sess.createQuery("from Ac02 a where a.aaz159=:aaz159");
/*  47 */     query.setLong("aaz159", this.ac29.getAaz159().longValue());
/*  48 */     Ac02 ac02 = (Ac02)query.uniqueResult();
/*     */     
/*  50 */     String aae140 = null;
/*  51 */     Long eaz058 = new Long(HBUtil.getSequence("SQ_EAZ058"));
/*  52 */     if (aae140 == null) {
/*  53 */       aae140 = "10";
/*     */     }
/*  55 */     if (ac02 != null) {
/*  56 */       Query query_aa50 = sess.createQuery("from Aa50 a where a.aaz308=:aaz308");
/*  57 */       query_aa50.setLong("aaz308", this.ac29.getAaz308().longValue());
/*  58 */       Aa50 aa50 = (Aa50)query_aa50.uniqueResult();
/*  59 */       for (int i = 0; i < this.ic54Lst.size(); i++) {
/*  60 */         Ic54 ic54 = this.ic54Lst.get(i);
/*  61 */         Long aaz223 = new Long(HBUtil.getSequence("SQ_AAZ223"));
/*     */         
/*  63 */         Ac43 ac43 = new Ac43();
/*  64 */         ac43.setAaz223(aaz223);
/*  65 */         ac43.setEaz058(eaz058);
/*  66 */         ac43.setEaz035(Long.valueOf(0L));
/*  67 */         ac43.setAae002(Long.valueOf(String.valueOf(ic54.getAae001().toString()) + "02"));
/*  68 */         ac43.setAae003(Long.valueOf(String.valueOf(ic54.getAae001().toString()) + "02"));
/*  69 */         ac43.setAab033("2");
/*  70 */         ac43.setAac001(ac02.getAac001());
/*  71 */         ac43.setAae140(ac02.getAae140());
/*  72 */         ac43.setEac002("0");
/*  73 */         ac43.setEac003(ic54.getEac003());
/*  74 */         ac43.setAic020(ic54.getAae180());
/*  75 */         ac43.setAaz001(Long.valueOf(0L));
/*  76 */         ac43.setAae020(Double.valueOf(0.0D));
/*  77 */         ac43.setAae021(Double.valueOf(0.0D));
/*  78 */         ac43.setAae022(Double.valueOf(0.0D));
/*  79 */         ac43.setAae023(Double.valueOf(0.0D));
/*  80 */         ac43.setAae024(Double.valueOf(0.0D));
/*  81 */         ac43.setAae025(Double.valueOf(0.0D));
/*  82 */         ac43.setAae026(Double.valueOf(0.0D));
/*  83 */         ac43.setAae027(Double.valueOf(0.0D));
/*  84 */         ac43.setAae028(Double.valueOf(0.0D));
/*  85 */         ac43.setAae029(Double.valueOf(0.0D));
/*  86 */         ac43.setAae058(Double.valueOf(0.0D));
/*  87 */         ac43.setEac066("");
/*  88 */         ac43.setAac013("");
/*  89 */         ac43.setAaz157(Long.valueOf(0L));
/*  90 */         ac43.setAaz159(ac02.getAaz159());
/*  91 */         ac43.setAaz289(Long.valueOf(0L));
/*  92 */         ac43.setAaz308(ic54.getAaz308());
/*  93 */         ac43.setAae078("1");
/*  94 */         ac43.setAae079(HBUtil.getSysdate());
/*  95 */         ac43.setAaa115("009");
/*  96 */         ac43.setAae017("0");
/*  97 */         ac43.setEzd001("00");
/*  98 */         sess.save(ac43);
/*     */ 
/*     */         
/* 101 */         Ic53 ic53 = new Ic53();
/* 102 */         Long aaz118 = new Long(HBUtil.getSequence("SQ_AAZ118"));
/* 103 */         ic53.setAaz118(aaz118);
/* 104 */         ic53.setAaa119(aae140);
/* 105 */         ic53.setAaz117(Long.valueOf(0L));
/* 106 */         ic53.setAaz159(ac02.getAaz159());
/* 107 */         ic53.setAac001(ac02.getAac001());
/* 108 */         ic53.setAae058(Double.valueOf(0.0D));
/* 109 */         ic53.setAae021(Double.valueOf(0.0D));
/* 110 */         ic53.setAae023(Double.valueOf(0.0D));
/* 111 */         ic53.setAae025(Double.valueOf(0.0D));
/* 112 */         ic53.setAae027(Double.valueOf(0.0D));
/* 113 */         ic53.setAae029(Double.valueOf(0.0D));
/* 114 */         ic53.setAae228(DateUtil.sysDateToNum());
/* 115 */         ic53.setAaz223(aaz223);
/* 116 */         ic53.setEaz058(Long.valueOf(0L));
/* 117 */         ic53.setAae003(Long.valueOf(String.valueOf(ic54.getAae001().toString()) + "02"));
/* 118 */         ic53.setAic020(ic54.getAae180());
/* 119 */         ic53.setEac003(ic54.getEac003());
/* 120 */         ic53.setEic004(ic54.getEic004());
/* 121 */         ic53.setAaa097("009");
/* 122 */         ic53.setAaz002(aa50.getAaz002());
/* 123 */         ic53.setAaz116(Long.valueOf(0L));
/* 124 */         ic53.setEac074("1");
/* 125 */         sess.save(ic53);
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
/*     */   public void load(Long aaz308) throws AppException {
/* 137 */     HBSession sess = HBUtil.getHBSession();
/* 138 */     Query query = sess.createQuery("from Ac29 a where a.aaz308=:aaz308");
/* 139 */     query.setLong("aaz308", aaz308.longValue());
/* 140 */     this.ac29 = (Ac29)query.uniqueResult();
/*     */     
/* 142 */     Query query_ic54 = sess.createQuery("from Ic54 i where i.aaz308=:aaz308 order by i.aae001 asc");
/* 143 */     query_ic54.setLong("aaz308", aaz308.longValue());
/* 144 */     this.ic54Lst = query_ic54.list();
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
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/* 157 */     HBSession sess = HBUtil.getHBSession();
/* 158 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 159 */     eventDto.setAaz002(this.oldageTransinApplyDTO.getAaz002());
/* 160 */     eventDto.setAaz309("AC27");
/*     */ 
/*     */     
/*     */     try {
/* 164 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 165 */     } catch (Exception e) {
/* 166 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!", e);
/*     */     } 
/*     */     
/* 169 */     Ac27 ac27 = new Ac27();
/* 170 */     CopyIgnoreProperty.copy(this.oldageTransinApplyDTO, ac27);
/* 171 */     if (ac27.getAae160() == null || ac27.getAae160().equalsIgnoreCase("")) {
/* 172 */       ac27.setAae160(this.oldageTransinApplyDTO.getAae160());
/*     */     }
/* 174 */     ac27.setAaz308(aaz308);
/* 175 */     ac27.setAae035(DateUtil.sysDateToNum());
/* 176 */     sess.save(ac27);
/*     */     
/* 178 */     sess.flush();
/* 179 */     JSONArray jList = JSONArray.fromObject(this.oldageTransinApplyDTO.getAccountin2Data());
/* 180 */     for (int i = 0; i < jList.size(); i++) {
/* 181 */       JSONObject jObj = jList.getJSONObject(i);
/* 182 */       Long eaz097 = new Long(HBUtil.getSequence("SQ_EAZ097"));
/* 183 */       Ic54 ic54 = new Ic54();
/* 184 */       ic54.setAae001(Long.valueOf(jObj.getString("year")));
/* 185 */       ic54.setAae180(Double.valueOf(jObj.getString("aae058")));
/* 186 */       ic54.setAae180(Double.valueOf(jObj.getString("aae180")));
/* 187 */       ic54.setAaz308(aaz308);
/* 188 */       ic54.setEac003(Long.valueOf(jObj.getString("eac003")));
/* 189 */       ic54.setEaz097(eaz097);
/* 190 */       ic54.setEae026(Double.valueOf(jObj.getString("eae026")));
/* 191 */       ic54.setEic004(Double.valueOf(jObj.getString("eic004")));
/* 192 */       sess.save(ic54);
/*     */     } 
/* 194 */     return null;
/*     */   }
/*     */   
/*     */   public OldageTransinApplyDTO getOldageTransinApplyDTO() {
/* 198 */     return this.oldageTransinApplyDTO;
/*     */   }
/*     */   
/*     */   public void setOldageTransinApplyDTO(OldageTransinApplyDTO oldageTransinApplyDTO) {
/* 202 */     this.oldageTransinApplyDTO = oldageTransinApplyDTO;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\OldageTransinFillApplyEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

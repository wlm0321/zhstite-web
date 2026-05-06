/*     */ package WEB.com.insigma.siis.local.business.accountmanage.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.accountmanage.bs.MedAccountAdjustDTO;
/*     */ import com.insigma.siis.local.business.accountmanage.entity.Aca3;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac43;
/*     */ import com.insigma.siis.local.business.fundcollect.entity.Ac52;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.sql.CallableStatement;
/*     */ import java.sql.Connection;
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
/*     */ public class MedAccountAdjustEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private MedAccountAdjustDTO medAccountDTO;
/*     */   private List<Aca3> aca3List;
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  40 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  41 */     eventDto.setAaz002(this.medAccountDTO.getAaz002());
/*  42 */     eventDto.setAaz309("ACA3");
/*     */     
/*     */     try {
/*  45 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  46 */     } catch (Exception e) {
/*  47 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  49 */     HBSession sess = HBUtil.getHBSession();
/*  50 */     Aca3 aca3 = new Aca3();
/*  51 */     aca3.setAaz001(this.medAccountDTO.getAaz001());
/*  52 */     aca3.setAac001(this.medAccountDTO.getAac001());
/*  53 */     aca3.setAae002(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/*  54 */     aca3.setAaz159(Long.valueOf(0L));
/*  55 */     aca3.setAaz308(aaz308);
/*  56 */     aca3.setAaz002(this.medAccountDTO.getAaz002());
/*  57 */     aca3.setEke094(this.medAccountDTO.getEke094());
/*  58 */     aca3.setEke095(this.medAccountDTO.getEke095());
/*  59 */     aca3.setEke096(this.medAccountDTO.getEke096());
/*  60 */     aca3.setAae013(this.medAccountDTO.getAae013());
/*  61 */     sess.save(aca3);
/*  62 */     return null;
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
/*  74 */     Query query_aca3 = HBUtil.getHBSession().createQuery(
/*  75 */         "from Aca3 a where a.aaz308=:aaz308");
/*  76 */     query_aca3.setLong("aaz308", aaz308.longValue());
/*  77 */     this.aca3List = query_aca3.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/*  86 */     HBSession sess = HBUtil.getHBSession();
/*  87 */     Long aaz223 = null;
/*  88 */     Long aaz118 = null;
/*  89 */     Long eaz058 = Long.valueOf(HBUtil.getSequence("SQ_EAZ058"));
/*  90 */     Long eaz035 = Long.valueOf(HBUtil.getSequence("SQ_EAZ035"));
/*  91 */     Aca3 aca3 = this.aca3List.get(0);
/*  92 */     if (aca3.getEke094().doubleValue() != 0.0D && !aca3.getEke094().toString().equalsIgnoreCase("")) {
/*  93 */       Ac43 ac43 = new Ac43();
/*  94 */       aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/*  95 */       ac43.setAaz223(aaz223);
/*  96 */       ac43.setEaz058(eaz058);
/*  97 */       ac43.setEaz035(eaz035);
/*  98 */       ac43.setAae003(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/*  99 */       ac43.setAac001(aca3.getAac001());
/* 100 */       ac43.setAaz001(aca3.getAaz001());
/* 101 */       ac43.setAae140("20");
/* 102 */       ac43.setEac002("0");
/* 103 */       ac43.setEac003(Long.valueOf(0L));
/* 104 */       ac43.setAae020(Double.valueOf(0.0D));
/* 105 */       ac43.setAae021(aca3.getEke094());
/* 106 */       ac43.setAae022(Double.valueOf(0.0D));
/* 107 */       ac43.setAae023(Double.valueOf(0.0D));
/* 108 */       ac43.setAae024(Double.valueOf(0.0D));
/* 109 */       ac43.setAae025(Double.valueOf(0.0D));
/* 110 */       ac43.setAae026(Double.valueOf(0.0D));
/* 111 */       ac43.setAae027(Double.valueOf(0.0D));
/* 112 */       ac43.setAae028(Double.valueOf(0.0D));
/* 113 */       ac43.setAae029(Double.valueOf(0.0D));
/* 114 */       ac43.setAae058(aca3.getEke094());
/* 115 */       ac43.setAaz308(aca3.getAaz308());
/* 116 */       ac43.setAae078("1");
/* 117 */       Query ac20Query = sess.createQuery("from Ac20 a where a.aae140=:aae140 and a.aac001=:aac001");
/* 118 */       ac20Query.setLong("aac001", aca3.getAac001().longValue());
/*     */       
/* 120 */       ac20Query.setString("aae140", "20");
/* 121 */       List<Ac20> ac20List = ac20Query.list();
/* 122 */       if (ac20List.size() > 0) {
/* 123 */         ac43.setAab033(((Ac20)ac20List.get(0)).getAab033());
/* 124 */         ac43.setAaz157(((Ac20)ac20List.get(0)).getAaz157());
/* 125 */         ac43.setAaz159(((Ac20)ac20List.get(0)).getAaz159());
/* 126 */         ac43.setAaz289(((Ac20)ac20List.get(0)).getAaz289());
/* 127 */         ac43.setAic020(((Ac20)ac20List.get(0)).getAic020());
/*     */       } 
/* 129 */       sess.save(ac43);
/* 130 */       Ac52 ac52 = new Ac52();
/* 131 */       aaz118 = Long.valueOf(HBUtil.getSequence("SQ_AAZ118"));
/* 132 */       ac52.setAaz118(aaz118);
/* 133 */       ac52.setAaz223(aaz223);
/* 134 */       ac52.setAaa119("20");
/* 135 */       ac52.setAae140("20");
/* 136 */       ac52.setAac001(aca3.getAac001());
/* 137 */       ac52.setAaz159(((Ac20)ac20List.get(0)).getAaz159());
/* 138 */       ac52.setAae058(aca3.getEke094());
/* 139 */       ac52.setAae021(aca3.getEke094());
/* 140 */       ac52.setAae023(Double.valueOf(0.0D));
/* 141 */       ac52.setAae025(Double.valueOf(0.0D));
/* 142 */       ac52.setEaz058(eaz058);
/* 143 */       ac52.setAae228(DateUtil.sysDateToNum());
/* 144 */       ac52.setAae003(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 145 */       ac52.setAic020(Double.valueOf(0.0D));
/* 146 */       ac52.setEac003(Long.valueOf(0L));
/* 147 */       ac52.setEac074(Long.valueOf(0L));
/* 148 */       sess.save(ac52);
/*     */     } 
/* 150 */     if (aca3.getEke095().doubleValue() != 0.0D && !aca3.getEke095().toString().equalsIgnoreCase("")) {
/* 151 */       Ac43 ac43 = new Ac43();
/* 152 */       aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 153 */       ac43.setAaz223(aaz223);
/* 154 */       ac43.setEaz058(eaz058);
/* 155 */       ac43.setEaz035(eaz035);
/* 156 */       ac43.setAae003(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 157 */       ac43.setAac001(aca3.getAac001());
/* 158 */       ac43.setAaz001(aca3.getAaz001());
/* 159 */       ac43.setAae140("22");
/* 160 */       ac43.setEac002("0");
/* 161 */       ac43.setEac003(Long.valueOf(0L));
/* 162 */       ac43.setAic020(Double.valueOf(0.0D));
/* 163 */       ac43.setAae020(Double.valueOf(0.0D));
/* 164 */       ac43.setAae021(aca3.getEke095());
/* 165 */       ac43.setAae022(Double.valueOf(0.0D));
/* 166 */       ac43.setAae023(Double.valueOf(0.0D));
/* 167 */       ac43.setAae024(Double.valueOf(0.0D));
/* 168 */       ac43.setAae025(Double.valueOf(0.0D));
/* 169 */       ac43.setAae026(Double.valueOf(0.0D));
/* 170 */       ac43.setAae027(Double.valueOf(0.0D));
/* 171 */       ac43.setAae028(Double.valueOf(0.0D));
/* 172 */       ac43.setAae029(Double.valueOf(0.0D));
/* 173 */       ac43.setAae058(aca3.getEke095());
/* 174 */       ac43.setAaz308(aca3.getAaz308());
/* 175 */       ac43.setAae078("1");
/* 176 */       Query ac20Query = sess.createQuery("from Ac20 a where  a.aae140=:aae140 and a.aac001=:aac001");
/* 177 */       ac20Query.setLong("aac001", aca3.getAac001().longValue());
/*     */       
/* 179 */       ac20Query.setString("aae140", "22");
/* 180 */       List<Ac20> ac20List = ac20Query.list();
/* 181 */       if (ac20List.size() > 0) {
/* 182 */         ac43.setAab033(((Ac20)ac20List.get(0)).getAab033());
/* 183 */         ac43.setAaz157(((Ac20)ac20List.get(0)).getAaz157());
/* 184 */         ac43.setAaz159(((Ac20)ac20List.get(0)).getAaz159());
/* 185 */         ac43.setAaz289(((Ac20)ac20List.get(0)).getAaz289());
/*     */       } 
/* 187 */       sess.save(ac43);
/* 188 */       Ac52 ac52 = new Ac52();
/* 189 */       aaz118 = Long.valueOf(HBUtil.getSequence("SQ_AAZ118"));
/* 190 */       ac52.setAaz118(aaz118);
/* 191 */       ac52.setAaz223(aaz223);
/* 192 */       ac52.setAaa119("20");
/* 193 */       ac52.setAae140("22");
/* 194 */       ac52.setAac001(aca3.getAac001());
/* 195 */       ac52.setAaz159(((Ac20)ac20List.get(0)).getAaz159());
/* 196 */       ac52.setAae058(aca3.getEke095());
/* 197 */       ac52.setAae021(aca3.getEke095());
/* 198 */       ac52.setAae023(Double.valueOf(0.0D));
/* 199 */       ac52.setAae025(Double.valueOf(0.0D));
/* 200 */       ac52.setEaz058(eaz058);
/* 201 */       ac52.setAae228(DateUtil.sysDateToNum());
/* 202 */       ac52.setAae003(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 203 */       ac52.setAic020(Double.valueOf(0.0D));
/* 204 */       ac52.setEac003(Long.valueOf(0L));
/* 205 */       ac52.setEac074(Long.valueOf(0L));
/* 206 */       sess.save(ac52);
/*     */     } 
/* 208 */     if (aca3.getEke096().doubleValue() != 0.0D && !aca3.getEke096().toString().equalsIgnoreCase("")) {
/* 209 */       Ac43 ac43 = new Ac43();
/* 210 */       aaz223 = Long.valueOf(HBUtil.getSequence("SQ_AAZ223"));
/* 211 */       ac43.setAaz223(aaz223);
/* 212 */       ac43.setEaz058(eaz058);
/* 213 */       ac43.setEaz035(eaz035);
/* 214 */       ac43.setAae003(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 215 */       ac43.setAac001(aca3.getAac001());
/* 216 */       ac43.setAaz001(aca3.getAaz001());
/* 217 */       ac43.setAae140("23");
/* 218 */       ac43.setEac002("0");
/* 219 */       ac43.setEac003(Long.valueOf(0L));
/* 220 */       ac43.setAic020(Double.valueOf(0.0D));
/* 221 */       ac43.setAae020(Double.valueOf(0.0D));
/* 222 */       ac43.setAae021(aca3.getEke096());
/* 223 */       ac43.setAae022(Double.valueOf(0.0D));
/* 224 */       ac43.setAae023(Double.valueOf(0.0D));
/* 225 */       ac43.setAae024(Double.valueOf(0.0D));
/* 226 */       ac43.setAae025(Double.valueOf(0.0D));
/* 227 */       ac43.setAae026(Double.valueOf(0.0D));
/* 228 */       ac43.setAae027(Double.valueOf(0.0D));
/* 229 */       ac43.setAae028(Double.valueOf(0.0D));
/* 230 */       ac43.setAae029(Double.valueOf(0.0D));
/* 231 */       ac43.setAae058(aca3.getEke096());
/* 232 */       ac43.setAaz308(aca3.getAaz308());
/* 233 */       ac43.setAae078("1");
/* 234 */       Query ac20Query = sess.createQuery("from Ac20 a where a.aae140=:aae140 and a.aac001=:aac001");
/* 235 */       ac20Query.setLong("aac001", aca3.getAac001().longValue());
/*     */       
/* 237 */       ac20Query.setString("aae140", "23");
/* 238 */       List<Ac20> ac20List = ac20Query.list();
/* 239 */       if (ac20List.size() > 0) {
/* 240 */         ac43.setAab033(((Ac20)ac20List.get(0)).getAab033());
/* 241 */         ac43.setAaz157(((Ac20)ac20List.get(0)).getAaz157());
/* 242 */         ac43.setAaz159(((Ac20)ac20List.get(0)).getAaz159());
/* 243 */         ac43.setAaz289(((Ac20)ac20List.get(0)).getAaz289());
/*     */       } 
/* 245 */       sess.save(ac43);
/* 246 */       Ac52 ac52 = new Ac52();
/* 247 */       aaz118 = Long.valueOf(HBUtil.getSequence("SQ_AAZ118"));
/* 248 */       ac52.setAaz118(aaz118);
/* 249 */       ac52.setAaz223(aaz223);
/* 250 */       ac52.setAaa119("20");
/* 251 */       ac52.setAae140("23");
/* 252 */       ac52.setAac001(aca3.getAac001());
/* 253 */       ac52.setAaz159(((Ac20)ac20List.get(0)).getAaz159());
/* 254 */       ac52.setAae058(aca3.getEke096());
/* 255 */       ac52.setAae021(aca3.getEke096());
/* 256 */       ac52.setAae023(Double.valueOf(0.0D));
/* 257 */       ac52.setAae025(Double.valueOf(0.0D));
/* 258 */       ac52.setEaz058(eaz058);
/* 259 */       ac52.setAae228(DateUtil.sysDateToNum());
/* 260 */       ac52.setAae003(Long.valueOf(DateUtil.sysDateToNum().toString().substring(0, 6)));
/* 261 */       ac52.setAic020(Double.valueOf(0.0D));
/* 262 */       ac52.setEac003(Long.valueOf(0L));
/* 263 */       ac52.setEac074(Long.valueOf(0L));
/* 264 */       sess.save(ac52);
/*     */     } 
/* 266 */     Connection conn = HBUtil.getHBSession().connection();
/*     */     try {
/* 268 */       sess.flush();
/* 269 */       CallableStatement proc = conn.prepareCall("{ call SBP_ACCOUNT.p_Medbalanceenteraccount(?,?,?,?) }");
/* 270 */       proc.setLong(1, eaz058.longValue());
/* 271 */       proc.setString(2, SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 272 */       proc.registerOutParameter(3, 4);
/* 273 */       proc.registerOutParameter(4, 12);
/* 274 */       proc.execute();
/* 275 */       Integer retcode = Integer.valueOf(proc.getInt(3));
/* 276 */       String errmsg = proc.getString(4);
/* 277 */       if (retcode.intValue() != 0) {
/* 278 */         throw new AppException(errmsg);
/*     */       }
/* 280 */     } catch (Exception e) {
/* 281 */       if (e instanceof AppException) {
/* 282 */         throw (AppException)e;
/*     */       }
/* 284 */       throw new AppException("鍩烘湰鍖荤枟淇濋櫓鍖荤枟浜哄憳绫诲埆鍙樻洿澶辫触", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public MedAccountAdjustDTO getMedAccountDTO() {
/* 289 */     return this.medAccountDTO;
/*     */   }
/*     */   
/*     */   public void setMedAccountDTO(MedAccountAdjustDTO medAccountDTO) {
/* 293 */     this.medAccountDTO = medAccountDTO;
/*     */   }
/*     */   public List<Aca3> getAca3List() {
/* 296 */     return this.aca3List;
/*     */   }
/*     */   public void setAca3List(List<Aca3> aca3List) {
/* 299 */     this.aca3List = aca3List;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\accountmanage\bs\MedAccountAdjustEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

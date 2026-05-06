/*     */ package WEB.com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.odin.framework.sys.entity.SbdsUserlog;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.ArchiveregDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.InsureDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.OrgInfoPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.bs.PersonPublicDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac22;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesCommonBS;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.entity.Aa50;
/*     */ import com.insigma.siis.local.business.unemployment.bs.UnemploymentBS;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.HashMap;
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
/*     */ public class PersonCollectionRelationEventBS
/*     */   implements IEvent
/*     */ {
/*     */   private ArchiveregDTO archiveregDto;
/*     */   private InsureDTO insureDto;
/*     */   private List<Ac22> ac22List;
/*     */   
/*     */   public void audit() throws AppException {
/*  42 */     HBSession sess = HBUtil.getHBSession();
/*  43 */     if (this.ac22List.size() > 0) {
/*  44 */       Ac22 ac22 = this.ac22List.get(0);
/*  45 */       Ac20 ac20 = new Ac20();
/*  46 */       ac20.setAaz157(ac22.getAaz157());
/*  47 */       ac20.setEac066(ac22.getEac066());
/*  48 */       ac20.setAaz001(ac22.getAaz001());
/*  49 */       ac20.setAac001(ac22.getAac001());
/*  50 */       ac20.setAae140(ac22.getAae140());
/*  51 */       ac20.setAac013(ac22.getAac013());
/*  52 */       ac20.setAae030(ac22.getAae030());
/*  53 */       ac20.setAaz159(ac22.getAaz159());
/*  54 */       ac20.setAaz308(ac22.getAaz308());
/*  55 */       ac20.setAaz289(ac22.getAaz289());
/*  56 */       ac20.setAab033(ac22.getAab033());
/*  57 */       ac20.setAac031("1");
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
/*  74 */       Query query_check = sess.createQuery("from Ac20 a where a.aac001=:aac001 and a.aaz001=:aaz001 and a.aae140=:aae140 and a.aac031='1'");
/*  75 */       query_check.setLong("aac001", ac22.getAac001().longValue());
/*  76 */       query_check.setLong("aaz001", ac22.getAaz001().longValue());
/*  77 */       query_check.setString("aae140", ac22.getAae140());
/*  78 */       List<Ac20> checkLst = query_check.list();
/*  79 */       if (checkLst.size() > 0) {
/*  80 */         PersonPublicBS personBs = new PersonPublicBS();
/*  81 */         PersonPublicDTO personDto = personBs.findPersonInfo(ac22.getAac001());
/*  82 */         throw new AppException("浜哄憳ID锛? + ac22.getAac001() + "濮撳悕锛? + personDto.getAac003() + "韬唤璇侊細" + personDto.getAae135() + "闄╃閲嶅鍙備繚锛? + 
/*  83 */             "鐢变簬澶氭鐐瑰嚮淇濆瓨鎴栬€呯洏鐗囦腑閲嶅鍑虹幇璇ヤ汉鍛樺鑷寸殑銆?);
/*     */       } 
/*     */       
/*  86 */       Aa50 aa50 = (Aa50)sess.load(Aa50.class, ac22.getAaz308());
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
/*  97 */       sess.save(ac20);
/*  98 */       sess.flush();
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
/* 111 */       if (ac22.getAae140().equalsIgnoreCase("20")) {
/*     */         try {
/* 113 */           ArchivesCommonBS.addBlacklist(null, ac22.getAac050(), ac22.getAac001(), 
/* 114 */               ac22.getAaz159(), ac22.getAae140(), 
/* 115 */               Long.valueOf("0"), Long.valueOf("0"), ac22.getAae030(), null);
/* 116 */         } catch (Exception e) {
/* 117 */           if (e.getMessage().equalsIgnoreCase("-2000")) {
/* 118 */             ArchivesCommonBS.handMadeAddBlacklist(ac22.getAac001());
/*     */             try {
/* 120 */               ArchivesCommonBS.addBlacklist(null, 
/* 121 */                   ac22.getAac050(), ac22.getAac001(), 
/* 122 */                   ac22.getAaz159(), ac22.getAae140(), 
/* 123 */                   Long.valueOf("0"), Long.valueOf("0"), 
/* 124 */                   ac22.getAae030(), null);
/* 125 */             } catch (Exception ee) {
/* 126 */               throw new AppException("榛戝悕鍗曞鐞唟" + ee.getMessage() + "}");
/*     */             } 
/*     */           } else {
/* 129 */             throw new AppException("榛戝悕鍗曞鐞唟" + e.getMessage() + "}");
/*     */           } 
/*     */         } 
/*     */       }
/* 133 */       if (ac22.getAae140().equalsIgnoreCase("50")) {
/* 134 */         UnemploymentBS unemployBs = new UnemploymentBS();
/* 135 */         unemployBs.terminate(aa50.getAaz002(), ac22.getAac001());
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
/*     */   public void load(Long aaz308) throws AppException {
/* 148 */     Query query = HBUtil.getHBSession().createQuery(
/* 149 */         "from Ac22 a where a.aaz308=:aaz308");
/* 150 */     query.setLong("aaz308", aaz308.longValue());
/* 151 */     this.ac22List = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/* 161 */     HBSession sess = HBUtil.getHBSession();
/* 162 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/* 163 */     eventDto.setAaz002(this.archiveregDto.getAaz002());
/* 164 */     eventDto.setAaz309("AC22");
/*     */     
/* 166 */     Long aaz308 = null;
/*     */     try {
/* 168 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/* 169 */     } catch (Exception e) {
/* 170 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!!", e);
/*     */     } 
/*     */     
/* 173 */     Ac22 ac22 = new Ac22();
/* 174 */     ac22.setAaz308(aaz308);
/* 175 */     ac22.setAaz157(Long.valueOf(this.archiveregDto.getAaz157()));
/* 176 */     ac22.setAaz001(Long.valueOf(this.archiveregDto.getAaz001()));
/* 177 */     ac22.setAae140(this.insureDto.getAae140());
/* 178 */     ac22.setAac001(Long.valueOf(this.archiveregDto.getAac001()));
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
/* 209 */     ac22.setAae036(this.archiveregDto.getAae036());
/* 210 */     sess.save(ac22);
/* 211 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void batchInsureExtends(Long aaz002, String functionid) throws AppException {
/* 222 */     HBSession sess = HBUtil.getHBSession();
/* 223 */     OrgInfoPublicBS orgBs = new OrgInfoPublicBS();
/* 224 */     String sql = "select distinct a.aac001,a.aaz001 from Ac22 a where a.aaz308 in (select b.aaz308 from Aa50 b where b.aaz002=" + aaz002 + " and b.aaz309='AC22')";
/* 225 */     List<HashMap> hmLst = ArchivesCommonBS.getQueryInfoByManulSQL(sql);
/*     */     
/* 227 */     if (hmLst.size() > 0) {
/* 228 */       HashMap hp = hmLst.get(0);
/* 229 */       String str = hp.get("aaz001").toString();
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 235 */     for (int i = 0; i < hmLst.size(); i++) {
/* 236 */       HashMap hp = hmLst.get(i);
/* 237 */       String aac001 = hp.get("aac001").toString();
/* 238 */       Long opseno = Long.valueOf(HBUtil.getSequence("SB_OPSENO"));
/* 239 */       SbdsUserlog log = new SbdsUserlog();
/* 240 */       log.setOpseno(opseno);
/* 241 */       log.setAac001(aac001);
/* 242 */       log.setFunctionid(functionid);
/* 243 */       log.setAae002(Integer.valueOf(Integer.parseInt(DateUtil.sysDateToNum().toString().substring(0, 6))));
/* 244 */       log.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 245 */       log.setAae036(HBUtil.getSysdate());
/* 246 */       log.setEae024("0");
/* 247 */       log.setAae013(aaz002.toString());
/* 248 */       sess.save(log);
/*     */     } 
/*     */   }
/*     */   
/*     */   public ArchiveregDTO getArchiveregDto() {
/* 253 */     return this.archiveregDto;
/*     */   }
/*     */   
/*     */   public void setArchiveregDto(ArchiveregDTO archiveregDto) {
/* 257 */     this.archiveregDto = archiveregDto;
/*     */   }
/*     */   
/*     */   public InsureDTO getAb02Dto() {
/* 261 */     return this.insureDto;
/*     */   }
/*     */   
/*     */   public void setAb02Dto(InsureDTO insureDto) {
/* 265 */     this.insureDto = insureDto;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\archivesmgmt\archivesbuild\bs\PersonCollectionRelationEventBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.landtransmgmt.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae18;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.entity.Ae19;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessEventDTO;
/*     */ import com.insigma.siis.local.business.common.bs.BusinessLogBS;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ab01;
/*     */ import com.insigma.siis.local.business.common.entity.Ae10;
/*     */ import com.insigma.siis.local.business.landtransmgmt.bs.LandtransOrgInfoDTO;
/*     */ import com.insigma.siis.local.common.IEvent;
/*     */ import com.insigma.siis.local.util.CopyEventBean;
/*     */ import com.insigma.siis.local.util.DateUtil;
/*     */ import com.insigma.siis.local.util.KeyAndValueDTO;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.LinkedList;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class LandtransOrgInfoAlterBS implements IEvent {
/*     */   private LandtransOrgInfoDTO orgDto;
/*     */   
/*     */   public List<Ae19> getAe19Lst() {
/*  30 */     return this.ae19Lst;
/*     */   } private List<Ae19> ae19Lst; private Long aaz308;
/*     */   public void setAe19Lst(List<Ae19> ae19Lst) {
/*  33 */     this.ae19Lst = ae19Lst;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Object save() throws AppException {
/*     */     Long aaz308;
/*  40 */     HBSession sess = HBUtil.getHBSession();
/*  41 */     BusinessEventDTO eventDto = new BusinessEventDTO();
/*  42 */     eventDto.setAaz002(this.orgDto.getAaz002());
/*  43 */     eventDto.setAaz309("AE18");
/*     */     
/*     */     try {
/*  46 */       aaz308 = BusinessLogBS.initializeBusEvent(eventDto);
/*  47 */     } catch (Exception e) {
/*  48 */       throw new AppException("鐢熸垚浜嬩欢鏃ュ織淇℃伅锛岃繑鍥炰簨浠禝D鍑洪敊!");
/*     */     } 
/*  50 */     Query ae10Query = sess.createQuery("from Ae10 a where a.aaz001=" + this.orgDto.getAaz001());
/*  51 */     List<Ae10> ae10List = ae10Query.list();
/*  52 */     if (ae10List.size() <= 0) {
/*  53 */       throw new AppException("璇ュ崟浣嶆棤鑱旂郴浜轰俊鎭?);
/*     */     }
/*  55 */     Ae10 ae10 = ae10List.get(0);
/*  56 */     Ae19 ae19 = new Ae19();
/*  57 */     List<Ae19> ae10Lst = new ArrayList<Ae19>();
/*  58 */     if (this.orgDto.getAae004() != null && 
/*  59 */       !this.orgDto.getAae004().equalsIgnoreCase(ae10.getAae004())) {
/*  60 */       ae19 = new Ae19();
/*  61 */       ae19.setAaz308(aaz308);
/*  62 */       ae19.setAae121("鑱旂郴浜?);
/*  63 */       ae19.setAae122("AAE004");
/*  64 */       ae19.setAae123(ae10.getAae004());
/*  65 */       ae19.setAae124(this.orgDto.getAae004());
/*  66 */       ae19.setAaz019(Long.valueOf(HBUtil.getSequence("SQ_AAZ019")));
/*  67 */       ae19.setEae001("AE10");
/*  68 */       ae10Lst.add(ae19);
/*     */     } 
/*  70 */     if (this.orgDto.getAae005() != null && 
/*  71 */       !this.orgDto.getAae005().equalsIgnoreCase(ae10.getAae005())) {
/*  72 */       ae19 = new Ae19();
/*  73 */       ae19.setAaz308(aaz308);
/*  74 */       ae19.setAae121("鑱旂郴鏂瑰紡");
/*  75 */       ae19.setAae122("AAE005");
/*  76 */       ae19.setAae123(ae10.getAae005());
/*  77 */       ae19.setAae124(this.orgDto.getAae005());
/*  78 */       ae19.setAaz019(Long.valueOf(HBUtil.getSequence("SQ_AAZ019")));
/*  79 */       ae19.setEae001("AE10");
/*  80 */       ae10Lst.add(ae19);
/*     */     } 
/*  82 */     if (ae10Lst.size() > 0) {
/*  83 */       for (int i = 0; i < ae10Lst.size(); i++) {
/*  84 */         Ae19 ae19new = new Ae19();
/*  85 */         ae19new = ae10Lst.get(i);
/*  86 */         sess.save(ae19new);
/*     */       } 
/*     */       
/*  89 */       Ae18 ae18 = new Ae18();
/*  90 */       ae18.setAaz308(aaz308);
/*  91 */       ae18.setAaa058("2");
/*  92 */       ae18.setAaz001(this.orgDto.getAaz001());
/*  93 */       ae18.setAae035(DateUtil.sysDateToNum());
/*  94 */       sess.save(ae18);
/*     */     } 
/*     */     
/*  97 */     return null;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void load(Long aaz308) throws AppException {
/* 104 */     Query query = HBUtil.getHBSession().createQuery(
/* 105 */         "from Ae19 a where a.aaz308=:aaz308");
/* 106 */     query.setLong("aaz308", aaz308.longValue());
/* 107 */     this.ae19Lst = query.list();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void audit() throws AppException {
/* 114 */     Ae10 ae10 = new Ae10();
/* 115 */     HBSession sess = HBUtil.getHBSession();
/* 116 */     for (int i = 0; i < this.ae19Lst.size(); i++) {
/* 117 */       CopyEventBean.eventCopyToBasicFinally(ae10, (
/* 118 */           (Ae19)this.ae19Lst.get(i)).getAae122(), (
/* 119 */           (Ae19)this.ae19Lst.get(i)).getAae124());
/*     */     }
/* 121 */     Query query = sess.createQuery("from Ae18 a where a.aaz308=:aaz308");
/* 122 */     query.setLong("aaz308", getAaz308().longValue());
/* 123 */     List<?> ae18Lst = query.list();
/* 124 */     List<Ae10> ae10Lst = null;
/* 125 */     if (ae18Lst.size() > 0) {
/* 126 */       Query query_ae10 = sess
/* 127 */         .createQuery("from Ae10 a where a.aaz001=:aaz001");
/* 128 */       query_ae10.setLong("aaz001", ((Ae18)ae18Lst.get(0)).getAaz001().longValue());
/* 129 */       ae10Lst = query_ae10.list();
/*     */     } 
/* 131 */     CopyEventBean.copy(ae10, ae10Lst.get(0));
/* 132 */     sess.update(ae10Lst.get(0));
/*     */   }
/*     */   
/*     */   public LandtransOrgInfoDTO getOrgDto() {
/* 136 */     return this.orgDto;
/*     */   }
/*     */   public void setOrgDto(LandtransOrgInfoDTO orgDto) {
/* 139 */     this.orgDto = orgDto;
/*     */   }
/*     */   public Long getAaz308() {
/* 142 */     return this.aaz308;
/*     */   }
/*     */   public void setAaz308(Long aaz308) {
/* 145 */     this.aaz308 = aaz308;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrg(String eab009) throws AppException {
/* 155 */     HBSession session = HBUtil.getHBSession();
/* 156 */     CommonQueryBS query = new CommonQueryBS();
/* 157 */     query.setConnection(session.connection());
/* 158 */     String sql = "select b.aaz001,b.aae044 from ab01 a, ae10 b, ab03 c where a.aaz001=b.aaz001 and a.aab019 = '87'  and c.aaz001=b.aaz001 and c.aaz312='EAB009' and c.aaz313='" + 
/* 159 */       eab009 + "'";
/* 160 */     query.setQuerySQL(sql);
/* 161 */     Vector<?> vector = query.query();
/* 162 */     Iterator<?> iterator = vector.iterator();
/* 163 */     List<KeyAndValueDTO<Long, String>> companylst = new LinkedList<KeyAndValueDTO<Long, String>>();
/* 164 */     if (iterator.hasNext()) {
/* 165 */       while (iterator.hasNext()) {
/* 166 */         KeyAndValueDTO<Long, String> companydto = new KeyAndValueDTO();
/* 167 */         HashMap tmp = (HashMap)iterator.next();
/* 168 */         companydto.setKey(Long.valueOf(tmp.get("aaz001").toString()));
/* 169 */         companydto.setValue(tmp.get("aae044").toString());
/* 170 */         companylst.add(companydto);
/*     */       } 
/*     */     }
/* 173 */     return companylst;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LandtransOrgInfoDTO getOrgBasic(Long aaz001) throws AppException {
/* 184 */     HBSession sess = HBUtil.getHBSession();
/*     */     
/* 186 */     Ab01 ab01 = (Ab01)sess.load(Ab01.class, aaz001);
/* 187 */     if (ab01 == null) {
/* 188 */       throw new AppException("鏈壘鍒拌鍗曚綅淇℃伅");
/*     */     }
/* 190 */     LandtransOrgInfoDTO orgDTO = new LandtransOrgInfoDTO();
/* 191 */     orgDTO.setAaz001(aaz001);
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
/* 202 */     Query query = sess.createQuery("select a.aae041 from Ab02 a where a.aaz001=:aaz001 and a.aae140='15'");
/* 203 */     query.setLong("aaz001", aaz001.longValue());
/* 204 */     List<Long> list = query.list();
/* 205 */     if (list.size() > 0) {
/* 206 */       orgDTO.setAae041(Long.valueOf(((Long)list.get(0)).toString()));
/*     */     }
/*     */     
/* 209 */     return orgDTO;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<KeyAndValueDTO<Long, String>> getOrglist(String eab009) throws AppException {
/* 220 */     HBSession session = HBUtil.getHBSession();
/* 221 */     CommonQueryBS query = new CommonQueryBS();
/* 222 */     query.setConnection(session.connection());
/* 223 */     String sql = "select b.aaz001,b.aae044 from ab01 a, ae10 b, ab03 c where a.aaz001=b.aaz001 and a.aab019='87'  and c.aaz001=b.aaz001 and c.aaz312='EAB009' and c.aaz313='" + 
/* 224 */       eab009 + "'";
/* 225 */     query.setQuerySQL(sql);
/* 226 */     Vector<?> vector = query.query();
/* 227 */     Iterator<?> iterator = vector.iterator();
/* 228 */     List<KeyAndValueDTO<Long, String>> companylst = new LinkedList<KeyAndValueDTO<Long, String>>();
/* 229 */     if (iterator.hasNext()) {
/* 230 */       while (iterator.hasNext()) {
/* 231 */         KeyAndValueDTO<Long, String> companydto = new KeyAndValueDTO();
/* 232 */         HashMap tmp = (HashMap)iterator.next();
/* 233 */         companydto.setKey(Long.valueOf(tmp.get("aaz001").toString()));
/* 234 */         companydto.setValue(tmp.get("aae044").toString());
/* 235 */         companylst.add(companydto);
/*     */       } 
/*     */     }
/* 238 */     return companylst;
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\landtransmgmt\bs\LandtransOrgInfoAlterBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */

/*     */ package WEB.com.insigma.siis.local.business.benefitpay.bs;
/*     */ 
/*     */ import com.insigma.odin.framework.AppException;
/*     */ import com.insigma.odin.framework.BSSupport;
/*     */ import com.insigma.odin.framework.persistence.HBSession;
/*     */ import com.insigma.odin.framework.persistence.HBUtil;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac02;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac20;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesbuild.entity.Ac25;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.EndInsureEventBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.archivesmaintenance.bs.OrgAccountDTO;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.ArchivesPublicBS;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelation;
/*     */ import com.insigma.siis.local.business.archivesmgmt.comm.bs.InsuranceRelationInterFace;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.BankAccountInfoDTO;
/*     */ import com.insigma.siis.local.business.benefitpay.bs.LandlessInfoDTO;
/*     */ import com.insigma.siis.local.business.common.bs.CommonQueryBS;
/*     */ import com.insigma.siis.local.business.common.entity.Ea31;
/*     */ import com.insigma.siis.local.business.fundcollect.bs.PersonnelCollectBS;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac02DTO;
/*     */ import com.insigma.siis.local.module.insuredmgmt.insurereg.Ac20DTO;
/*     */ import com.insigma.siis.local.util.CopyEventBeanExtends;
/*     */ import com.insigma.siis.local.util.SysCal;
/*     */ import com.lbs.leaf.cp.util.SysUtil;
/*     */ import java.util.ArrayList;
/*     */ import java.util.HashMap;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.Vector;
/*     */ import org.hibernate.Query;
/*     */ 
/*     */ public class BankAccountInfoBS
/*     */   extends BSSupport {
/*     */   public static BankAccountInfoDTO getBankAccountInfo(Long aaz001, String aaa082) throws AppException {
/*  35 */     List<OrgAccountDTO> list = PersonnelCollectBS.getBankAccountInfo(aaz001, aaa082);
/*  36 */     if (list.isEmpty()) {
/*  37 */       throw new AppException("鏃犵浉鍏崇殑閾惰甯愬彿淇℃伅锛?);
/*     */     }
/*  39 */     OrgAccountDTO orgAccountDTO = list.get(0);
/*  40 */     BankAccountInfoDTO dto = new BankAccountInfoDTO();
/*  41 */     dto.setAae009(orgAccountDTO.getAae009());
/*  42 */     dto.setAae010(orgAccountDTO.getAae010());
/*  43 */     dto.setEaz049(orgAccountDTO.getAae008());
/*  44 */     return dto;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setTreatmentIsRetire(Long aaz159, Long aaz308) throws AppException {
/*  51 */     HBSession sess = HBUtil.getHBSession();
/*  52 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, aaz159);
/*  53 */     if (ac02 == null) {
/*  54 */       throw new AppException("璇ヤ汉鍛樻棤姝ゅ弬淇濆叧绯伙紒");
/*     */     }
/*  56 */     Ac02DTO ac02_new = new Ac02DTO();
/*  57 */     CopyEventBeanExtends.copy(ac02, ac02_new);
/*  58 */     ac02_new.setEac070("2");
/*  59 */     ac02_new.setAaz308(aaz308);
/*  60 */     ac02_new.setEaz132("2");
/*  61 */     ac02_new.setAae031((new SysCal()).getOpym());
/*  62 */     ac02_new.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  63 */     ac02_new.setAae036((new SysCal()).getSysdate());
/*  64 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/*  65 */     list.add(ac02_new);
/*  66 */     (new ArchivesPublicBS()).insuredRelationMaintain(list, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     
/*  68 */     String hql = "from Ac20 a where a.aaz159=:aaz159";
/*  69 */     Query query = sess.createQuery(hql);
/*  70 */     query.setLong("aaz159", aaz159.longValue());
/*  71 */     List<Ac20> list_ac20 = query.list();
/*  72 */     if (list_ac20.isEmpty()) {
/*  73 */       throw new AppException("璇ヤ汉鍛樻棤濮旀墭鍏崇郴锛?);
/*     */     }
/*  75 */     List<Ac20DTO> list_dto = new ArrayList<Ac20DTO>();
/*  76 */     for (Ac20 ac20 : list_ac20) {
/*  77 */       Ac20DTO ac20DTO = new Ac20DTO();
/*  78 */       CopyEventBeanExtends.copy(ac20, ac20DTO);
/*  79 */       ac20DTO.setAac031("3");
/*  80 */       ac20DTO.setAaz308(aaz308);
/*  81 */       ac20DTO.setEaz132("2");
/*  82 */       ac20DTO.setAae031((new SysCal()).getOpym());
/*  83 */       ac20DTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/*  84 */       ac20DTO.setAae036((new SysCal()).getSysdate());
/*  85 */       list_dto.add(ac20DTO);
/*     */     } 
/*  87 */     (new ArchivesPublicBS()).entrustRelationMaintain(list_dto, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setInsureStateIsTerminate(Long aaz159, Long aaz308) throws AppException {
/*  94 */     HBSession sess = HBUtil.getHBSession();
/*  95 */     Ac02 ac02 = (Ac02)sess.load(Ac02.class, aaz159);
/*  96 */     if (ac02 == null) {
/*  97 */       throw new AppException("璇ヤ汉鍛樻棤姝ゅ弬淇濆叧绯伙紒");
/*     */     }
/*  99 */     Ac02DTO ac02_new = new Ac02DTO();
/* 100 */     CopyEventBeanExtends.copy(ac02, ac02_new);
/* 101 */     ac02_new.setAac008("4");
/* 102 */     ac02_new.setAaz308(aaz308);
/* 103 */     ac02_new.setEaz132("2");
/* 104 */     ac02_new.setAae031((new SysCal()).getOpym());
/* 105 */     ac02_new.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 106 */     ac02_new.setAae036((new SysCal()).getSysdate());
/* 107 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 108 */     list.add(ac02_new);
/*     */ 
/*     */     
/* 111 */     (new ArchivesPublicBS()).insuredRelationMaintain(list, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */     
/* 113 */     String hql = "from Ac20 a where a.aaz159=:aaz159";
/* 114 */     Query query = sess.createQuery(hql);
/* 115 */     query.setLong("aaz159", aaz159.longValue());
/* 116 */     List<Ac20> list_ac20 = query.list();
/* 117 */     if (list_ac20.isEmpty()) {
/* 118 */       throw new AppException("璇ヤ汉鍛樻棤濮旀墭鍏崇郴锛?);
/*     */     }
/* 120 */     List<Ac20DTO> list_dto = new ArrayList<Ac20DTO>();
/* 121 */     for (Ac20 ac20 : list_ac20) {
/* 122 */       Ac20DTO ac20DTO = new Ac20DTO();
/* 123 */       CopyEventBeanExtends.copy(ac20, ac20DTO);
/* 124 */       ac20DTO.setAac031("3");
/* 125 */       ac20DTO.setAaz308(aaz308);
/* 126 */       ac20DTO.setEaz132("2");
/* 127 */       ac20DTO.setAae031((new SysCal()).getOpym());
/* 128 */       ac20DTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 129 */       ac20DTO.setAae036((new SysCal()).getSysdate());
/* 130 */       list_dto.add(ac20DTO);
/*     */     } 
/* 132 */     (new ArchivesPublicBS()).entrustRelationMaintain(list_dto, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void setInsureStateIsTerminate1(Long aac001, Long aaz308, Long aaz002) throws AppException {
/* 140 */     HBSession sess = HBUtil.getHBSession();
/* 141 */     String hql_ac02 = "from Ac02 a where a.aac001=:aac001";
/* 142 */     Query query_ac02 = sess.createQuery(hql_ac02);
/* 143 */     query_ac02.setLong("aac001", aac001.longValue());
/* 144 */     List<Ac02> list_ac02 = query_ac02.list();
/*     */     
/* 146 */     if (list_ac02.isEmpty()) {
/* 147 */       throw new AppException("璇ヤ汉鍛樻棤姝ゅ弬淇濋櫓绉嶏紒");
/*     */     }
/* 149 */     int glof = 0;
/* 150 */     List<Ac02DTO> list = new ArrayList<Ac02DTO>();
/* 151 */     for (Ac02 ac02 : list_ac02) {
/* 152 */       Ac02DTO ac02_new = new Ac02DTO();
/* 153 */       CopyEventBeanExtends.copy(ac02, ac02_new);
/* 154 */       ac02_new.setAac008("4");
/* 155 */       ac02_new.setAaz308(aaz308);
/* 156 */       ac02_new.setEaz132("2");
/* 157 */       ac02_new.setAae031((new SysCal()).getOpym());
/* 158 */       ac02_new.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 159 */       ac02_new.setAae036((new SysCal()).getSysdate());
/* 160 */       list.add(ac02_new);
/*     */     } 
/* 162 */     (new ArchivesPublicBS()).insuredRelationMaintain(list, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */ 
/*     */     
/* 165 */     String hql = "from Ac20 a where a.aac001=:aac001";
/* 166 */     Query query = sess.createQuery(hql);
/* 167 */     query.setLong("aac001", aac001.longValue());
/* 168 */     List<Ac20> list_ac20 = query.list();
/* 169 */     if (list_ac20.isEmpty()) {
/* 170 */       throw new AppException("璇ヤ汉鍛樻棤濮旀墭鍏崇郴锛?);
/*     */     }
/* 172 */     List<Ac20DTO> list_dto = new ArrayList<Ac20DTO>();
/* 173 */     for (Ac20 ac20 : list_ac20) {
/* 174 */       Ac20DTO ac20DTO = new Ac20DTO();
/* 175 */       CopyEventBeanExtends.copy(ac20, ac20DTO);
/* 176 */       ac20DTO.setAac031("3");
/* 177 */       ac20DTO.setAaz308(aaz308);
/* 178 */       ac20DTO.setEaz132("2");
/* 179 */       ac20DTO.setAae031((new SysCal()).getOpym());
/* 180 */       ac20DTO.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 181 */       ac20DTO.setAae036((new SysCal()).getSysdate());
/* 182 */       list_dto.add(ac20DTO);
/*     */     } 
/* 184 */     (new ArchivesPublicBS()).entrustRelationMaintain(list_dto, null, (InsuranceRelationInterFace)new InsuranceRelation());
/*     */ 
/*     */     
/* 187 */     String hql_ac25 = "from Ac25 a where a.aac001=:aac001";
/* 188 */     Query query_ac25 = sess.createQuery(hql_ac25);
/* 189 */     query_ac25.setLong("aac001", aac001.longValue());
/* 190 */     List<Ac25> list_ac25 = query_ac25.list();
/*     */     
/* 192 */     for (Ac25 ac25 : list_ac25) {
/* 193 */       Ea31 ea31 = new Ea31();
/* 194 */       CopyEventBeanExtends.copy(ac25, ea31);
/* 195 */       ea31.setAae031((new SysCal()).getOpym());
/* 196 */       ea31.setEac123(Long.valueOf(Long.parseLong(HBUtil.getSequence("SQ_EAC123"))));
/* 197 */       sess.save(ea31);
/*     */       
/* 199 */       if (ac25.getAae140().equals("20") && ac25.getAac031().equals("1")) {
/* 200 */         glof = 1;
/* 201 */         if (ac25.getEzd001().equals("24")) {
/* 202 */           glof = 0;
/*     */         }
/* 204 */         if (ac25.getAaz001().equals("6406") || ac25.getAaz001().equals("20505") || ac25.getAaz001().equals("40374") || ac25.getAaz001().equals("125701") || 
/* 205 */           ac25.getAaz001().equals("125741") || ac25.getAaz001().equals("216876") || ac25.getAaz001().equals("129902") || ac25.getAaz001().equals("226201") || 
/* 206 */           ac25.getAaz001().equals("243461") || ac25.getAaz001().equals("178862") || ac25.getAaz001().equals("206921") || ac25.getAaz001().equals("129881") || 
/* 207 */           ac25.getAaz001().equals("130441") || ac25.getAaz001().equals("129901") || ac25.getAaz001().equals("216877") || 
/* 208 */           ac25.getAaz001().longValue() == 6406L || ac25.getAaz001().longValue() == 20505L || ac25.getAaz001().longValue() == 40374L || ac25.getAaz001().longValue() == 125701L || 
/* 209 */           ac25.getAaz001().longValue() == 125741L || ac25.getAaz001().longValue() == 216876L || ac25.getAaz001().longValue() == 129902L || ac25.getAaz001().longValue() == 226201L || 
/* 210 */           ac25.getAaz001().longValue() == 243461L || ac25.getAaz001().longValue() == 178862L || ac25.getAaz001().longValue() == 206921L || ac25.getAaz001().longValue() == 129881L || 
/* 211 */           ac25.getAaz001().longValue() == 130441L || ac25.getAaz001().longValue() == 129901L || ac25.getAaz001().longValue() == 216877L)
/*     */         {
/* 213 */           glof = 0;
/*     */         }
/*     */       } 
/*     */       
/* 217 */       ac25.setAac031("3");
/* 218 */       ac25.setAaz308(aaz308);
/* 219 */       ac25.setEaz132("2");
/* 220 */       ac25.setAae030((new SysCal()).getOpym());
/* 221 */       ac25.setAae011(SysUtil.getCacheCurrentUser().getUser().getUsername());
/* 222 */       ac25.setAae036((new SysCal()).getSysdate());
/* 223 */       sess.update(ac25);
/*     */     } 
/*     */ 
/*     */     
/* 227 */     sess.flush();
/*     */     
/* 229 */     if (glof == 0) {
/* 230 */       (new EndInsureEventBS()).Personmedaccounthandle(aaz002);
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public LandlessInfoDTO loadLandFeeList(Long aac001) throws AppException {
/* 240 */     LandlessInfoDTO dto = new LandlessInfoDTO();
/* 241 */     HBSession session = HBUtil.getHBSession();
/* 242 */     StringBuffer sql = new StringBuffer();
/* 243 */     sql.append("select a.aaz289,nvl(SUM(a.eac003),0) eic020,nvl(min(a.aae003),'') aae030,nvl(max(a.aae003),'') aae031,nvl(sum(a.aae022),0) aae022 from ac43 a,ac02 b WHERE a.aac001=" + aac001 + " and a.aaz159=b.aaz159 and a.aae140='13' and a.aae078<>'0' and a.aae017='0' and a.aaz289 like '13%' group by a.aaz289");
/* 244 */     CommonQueryBS query1 = new CommonQueryBS();
/* 245 */     query1.setConnection(session.connection());
/* 246 */     query1.setQuerySQL(sql.toString());
/* 247 */     Vector<?> vector = query1.query();
/* 248 */     Iterator<?> iterator = vector.iterator();
/* 249 */     if (iterator.hasNext()) {
/* 250 */       HashMap tmp = (HashMap)iterator.next();
/* 251 */       dto.setEic019(tmp.get("aaz289").toString());
/* 252 */       dto.setEic020(Long.valueOf(tmp.get("eic020").toString()));
/* 253 */       dto.setAae030(tmp.get("aae030").toString());
/* 254 */       dto.setAae031(tmp.get("aae031").toString());
/* 255 */       dto.setAae022(Double.valueOf(tmp.get("aae022").toString()));
/*     */     } else {
/* 257 */       dto.setEic020(new Long(0L));
/*     */     } 
/*     */     
/* 260 */     return dto;
/*     */   }
/*     */ 
/*     */   
/*     */   public static Long loadSJSBMonth(Long aac001) throws AppException {
/* 265 */     HBSession session = HBUtil.getHBSession();
/* 266 */     StringBuffer sql = new StringBuffer();
/* 267 */     sql.append("SELECT nvl(sum(eac003),0) eac003 FROM ac43 WHERE eac002='0' and aac001=" + aac001 + " and aae140='10' AND aae017='0' AND aaa121='A20079'");
/* 268 */     CommonQueryBS query1 = new CommonQueryBS();
/* 269 */     query1.setConnection(session.connection());
/* 270 */     query1.setQuerySQL(sql.toString());
/* 271 */     Vector<?> vector = query1.query();
/* 272 */     Iterator<?> iterator = vector.iterator();
/* 273 */     if (iterator.hasNext()) {
/* 274 */       HashMap tmp = (HashMap)iterator.next();
/* 275 */       return Long.valueOf(tmp.get("eac003").toString());
/*     */     } 
/* 277 */     return new Long(0L);
/*     */   }
/*     */ }


/* Location:              E:\鏂囦欢\鍏徃\浜虹ぞ\鍢夊叴浜虹ぞ\鍢夊叴浜虹ぞ鑰佺郴缁熼」鐩叏鍛ㄦ湡鏂囨。-鍢夊叴甯備紒涓氳亴宸ュ吇鑰佷繚闄╀俊鎭郴缁熷師鐢熸暟鎹埄鐢ㄤ笌褰掓。绠＄悊绯荤粺椤圭洰\鏂囦欢\insiis.zip!\WEB-INF\classes\com\insigma\siis\local\business\benefitpay\bs\BankAccountInfoBS.class
 * Java compiler version: 5 (49.0)
 * JD-Core Version:       1.1.3
 */
